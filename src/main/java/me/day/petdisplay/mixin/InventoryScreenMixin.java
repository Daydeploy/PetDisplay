package me.day.petdisplay.mixin;

import me.day.petdisplay.PetManager;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import tech.thatgravyboat.skyblockapi.api.events.render.RenderScreenForegroundEvent;
import tech.thatgravyboat.skyblockapi.api.events.screen.ScreenMouseClickEvent;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin extends AbstractRecipeBookScreen<InventoryMenu> {
    public InventoryScreenMixin(InventoryMenu recipeBookMenu, RecipeBookComponent<?> recipeBookComponent, Inventory inventory, Component component) {
        super(recipeBookMenu, recipeBookComponent, inventory, component);
    }

    @Inject(at = @At("TAIL"), method = "extractBackground")
    private void renderBg(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci) {
        PetManager.INSTANCE.renderPetSlot(graphics, this.leftPos, this.topPos, mouseX, mouseY);
    }

    @Inject(at = @At("RETURN"), method = "extractLabels")
    private void render(GuiGraphicsExtractor graphics, int xm, int ym, CallbackInfo ci) {
        RenderScreenForegroundEvent event = new RenderScreenForegroundEvent((InventoryScreen) (Object) this, graphics);
        PetManager.INSTANCE.renderForeground(event, this.leftPos, this.topPos);
    }

    @Inject(at = @At("HEAD"), method = "mouseReleased")
    private void mouseReleased(MouseButtonEvent event, CallbackInfoReturnable<Boolean> cir) {
        ScreenMouseClickEvent.Pre mouse = new ScreenMouseClickEvent.Pre((InventoryScreen) (Object) this, event);
        PetManager.INSTANCE.onMouseClick(mouse, this.leftPos, this.topPos);
    }
}
