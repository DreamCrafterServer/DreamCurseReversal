package dev.jack4444.DreamCurseReversal;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class AnvilListener implements Listener {

    @EventHandler
    public void onPrepareAnvil(PrepareAnvilEvent event) {

        ItemStack left = event.getInventory().getFirstItem();
        ItemStack right = event.getInventory().getSecondItem();

        if(left==null || right==null)
            return;

        if(left.getType() == Material.AIR || right.getType() == Material.AIR)
            return;

        if(right.getType() != Material.ENCHANTED_BOOK)
            return;

        if(!(right.getItemMeta() instanceof EnchantmentStorageMeta bookMeta))
            return;


        ItemMeta leftMeta = left.getItemMeta();

        if(leftMeta == null)
            return;

        boolean itemHasBinding = leftMeta.hasEnchant(Enchantment.BINDING_CURSE);
        boolean itemHasVanishing = leftMeta.hasEnchant(Enchantment.VANISHING_CURSE);

        boolean bookHasBinding = bookMeta.hasStoredEnchant(Enchantment.BINDING_CURSE);
        boolean bookHasVanishing = bookMeta.hasStoredEnchant(Enchantment.VANISHING_CURSE);

        if (event.getInventory().getResult() == null)
            return;
        ItemStack result = event.getInventory().getResult().clone();
        ItemMeta resultMeta = result.getItemMeta();

        if (resultMeta == null) return;

        if (itemHasBinding && bookHasVanishing) {
            resultMeta.removeEnchant(Enchantment.BINDING_CURSE);
            resultMeta.removeEnchant(Enchantment.VANISHING_CURSE);

            List<Component> lore = resultMeta.lore();
            if (lore == null) {
                lore = new ArrayList<>();
            } else {
                lore = new ArrayList<>(lore);
            }
            lore.add(0, Component.translatable("enchantment.minecraft.binding_curse")
                        .color(TextColor.fromHexString("#FF5555"))
                        .decoration(TextDecoration.ITALIC, false)
                        .decorate(TextDecoration.STRIKETHROUGH)
            );

            resultMeta.lore(lore);
            result.setItemMeta(resultMeta);
            event.setResult(result);
            return;
        }

        if (itemHasVanishing && bookHasBinding) {
            resultMeta.removeEnchant(Enchantment.VANISHING_CURSE);
            resultMeta.removeEnchant(Enchantment.BINDING_CURSE);

            List<Component> lore = resultMeta.lore();
            if (lore == null) {
                lore = new ArrayList<>();
            } else {
                lore = new ArrayList<>(lore);
            }

            lore.add(0, Component.translatable("enchantment.minecraft.vanishing_curse")
                        .color(TextColor.fromHexString("#FF5555"))
                        .decoration(TextDecoration.ITALIC, false)
                        .decorate(TextDecoration.STRIKETHROUGH)
            );

            resultMeta.lore(lore);
            result.setItemMeta(resultMeta);
            event.setResult(result);
            return;
        }

    }


}


