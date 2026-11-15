package com.cerbon.bosses_of_mass_destruction.mixin.multipart_entities.client;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.client.PlayerInteractMultipartEntity;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.entity.MultipartAwareEntity;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network.Dispatcher;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.packet.MultipartEntityInteractionC2SPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public abstract class MultiplayerGameModeMixin {
    @Shadow
    private GameType localPlayerMode;

    @Shadow
    protected abstract void ensureHasSentCarriedItem();

    @Inject(method = "attack", at = @At("HEAD"), cancellable = true)
    private void bmd_attackMultipart(Player player, Entity target, CallbackInfo ci) {
        if (target instanceof MultipartAwareEntity multipartAwareEntity) {
            ensureHasSentCarriedItem();
            Minecraft client = Minecraft.getInstance();
            Entity cameraEntity = client.getCameraEntity();
            if (cameraEntity == null || client.player == null) {
                return;
            }
            float partialTicks = client.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            Vec3 pos = cameraEntity.getEyePosition(partialTicks);
            Vec3 dir = cameraEntity.getViewVector(partialTicks);
            double reach = client.player.entityInteractionRange();
            String part = multipartAwareEntity.getBounds().raycast(pos, pos.add(dir.scale(reach)));
            if (part == null) {
                return;
            }

            Dispatcher.sendToServer(new MultipartEntityInteractionC2SPacket(
                    target.getId(),
                    part,
                    InteractionHand.MAIN_HAND,
                    cameraEntity.isShiftKeyDown(),
                    PlayerInteractMultipartEntity.InteractionType.ATTACK,
                    Vec3.ZERO
            ));

            if (localPlayerMode == GameType.SPECTATOR) {
                ci.cancel();
                return;
            }
            multipartAwareEntity.setNextDamagedPart(part);
            player.attack(target);
            player.resetAttackStrengthTicker();
            ci.cancel();
        }
    }

    @Inject(method = "interact", at = @At("HEAD"), cancellable = true)
    private void bmd_interactMultipart(Player player, Entity entity, EntityHitResult hitResult, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        if (entity instanceof MultipartAwareEntity multipartAwareEntity) {
            ensureHasSentCarriedItem();
            Minecraft client = Minecraft.getInstance();
            Entity cameraEntity = client.getCameraEntity();
            if (cameraEntity == null || client.player == null) {
                return;
            }
            float partialTicks = client.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            Vec3 pos = cameraEntity.getEyePosition(partialTicks);
            Vec3 dir = cameraEntity.getViewVector(partialTicks);
            double reach = client.player.entityInteractionRange();
            String part = multipartAwareEntity.getBounds().raycast(pos, pos.add(dir.scale(reach)));
            if (part == null) {
                return;
            }

            Vec3 location = hitResult.getLocation().subtract(entity.getX(), entity.getY(), entity.getZ());
            Dispatcher.sendToServer(new MultipartEntityInteractionC2SPacket(
                    entity.getId(),
                    part,
                    hand,
                    cameraEntity.isShiftKeyDown(),
                    PlayerInteractMultipartEntity.InteractionType.INTERACT,
                    location
            ));

            if (localPlayerMode != GameType.SPECTATOR) {
                InteractionResult result = multipartAwareEntity.interact(player, hand, part);
                if (result != InteractionResult.PASS) {
                    cir.setReturnValue(result);
                    return;
                }
                cir.setReturnValue(player.interactOn(entity, hand, location));
                return;
            }
            cir.setReturnValue(InteractionResult.PASS);
        }
    }
}
