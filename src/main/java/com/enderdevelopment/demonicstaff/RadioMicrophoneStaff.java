package com.enderdevelopment.demonicstaff;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomModelData;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class RadioMicrophoneStaff extends Item {
    private static final String[] ABILITIES = {"Green Fireball", "Shadow Teleport", "Radio Static", "Soul Chains", "Shadow Minions", "Tentacle Surge", "Shadow Barrier", "Demon Transformation", "Soul Deal"};
    private static final String SELECTED = "DemonicAbility";
    private static final int COOLDOWN = 20;

    public RadioMicrophoneStaff(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        int selected = selectedAbility(stack);
        if (player.isShiftKeyDown()) {
            selected = (selected + 1) % ABILITIES.length;
            stack.set(net.minecraft.core.component.DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(List.of(), List.of(), List.of(), List.of(selected)));
            if (!level.isClientSide) player.displayClientMessage(Component.translatable("message.demonicstaff.selected", ABILITIES[selected]).withStyle(ChatFormatting.DARK_RED), true);
            return InteractionResultHolder.success(stack);
        }
        if (!level.isClientSide && !player.getCooldowns().isOnCooldown(this)) {
            cast((ServerLevel) level, player, stack, selected);
            player.getCooldowns().addCooldown(this, COOLDOWN);
        }
        return InteractionResultHolder.success(stack);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, net.minecraft.world.item.TooltipFlag flag) {
        int selected = selectedAbility(stack);
        tooltip.add(Component.translatable("message.demonicstaff.ability", ABILITIES[Math.min(selected, ABILITIES.length - 1)]).withStyle(ChatFormatting.DARK_RED));
        tooltip.add(Component.literal("Sneak + right-click to cycle abilities").withStyle(ChatFormatting.GRAY));
    }

    private static int selectedAbility(ItemStack stack) {
        CustomModelData data = stack.getOrDefault(net.minecraft.core.component.DataComponents.CUSTOM_MODEL_DATA, CustomModelData.EMPTY);
        Integer color = data.getColor(0);
        return color == null ? 0 : Math.floorMod(color, ABILITIES.length);
    }

    private static void cast(ServerLevel level, Player player, ItemStack stack, int ability) {
        Vec3 look = player.getLookAngle();
        Vec3 origin = player.getEyePosition();
        switch (ability) {
            case 0 -> { SmallFireball fireball = new SmallFireball(level, player, look); fireball.setPos(origin); level.addFreshEntity(fireball); }
            case 1 -> { Vec3 destination = player.position().add(look.scale(12)); player.teleportTo(destination.x, destination.y, destination.z); burst(level, player, ParticleTypes.PORTAL, 32); }
            case 2 -> { burst(level, player, ParticleTypes.SQUID_INK, 50); hurtNearby(level, player, 5, 4); }
            case 3 -> { hurtNearby(level, player, 8, 6); burst(level, player, ParticleTypes.SOUL, 40); }
            case 4 -> { for (int i = 0; i < 3; i++) { Zombie minion = new Zombie(level); minion.moveTo(player.getX() + i - 1, player.getY(), player.getZ() + 1, player.getYRot(), 0); minion.setTarget(null); level.addFreshEntity(minion); } burst(level, player, ParticleTypes.SOUL_FIRE_FLAME, 30); }
            case 5 -> { hurtNearby(level, player, 6, 8); level.sendParticles(ParticleTypes.CRIT, player.getX(), player.getY() + 1, player.getZ(), 80, 3, 1, 3, .2); }
            case 6 -> { player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.RESISTANCE, 160, 2)); player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.GLOWING, 160, 0)); burst(level, player, ParticleTypes.DRAGON_BREATH, 60); }
            case 7 -> { player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.STRENGTH, 300, 2)); player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.SPEED, 300, 1)); player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.FIRE_RESISTANCE, 300, 0)); burst(level, player, ParticleTypes.FLAME, 80); }
            case 8 -> { player.hurt(level.damageSources().magic(), 2); player.heal(8); player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.LUCK, 400, 1)); burst(level, player, ParticleTypes.WITCH, 50); }
        }
    }

    private static void hurtNearby(ServerLevel level, Player player, double radius, float damage) {
        for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, new AABB(player.blockPosition()).inflate(radius), e -> e != player)) target.hurt(level.damageSources().indirectMagic(player, player), damage);
    }

    private static void burst(ServerLevel level, Entity entity, net.minecraft.core.particles.ParticleOptions particle, int count) {
        level.sendParticles(particle, entity.getX(), entity.getY() + 1, entity.getZ(), count, 1.5, 1, 1.5, .08);
    }
}
