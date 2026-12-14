package com.euphony.book_scroll.mixin;

import com.euphony.book_scroll.service.BookScrollHelper;
import com.euphony.book_scroll.utils.mc.KeyUtils;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.BookEditScreen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

import static com.euphony.book_scroll.BookScroll.config;

@Mixin(BookEditScreen.class)
public abstract class BookEditScreenMixin extends Screen {
    @Shadow
    protected abstract void pageBack();

    @Shadow
    protected abstract void pageForward();

    @Shadow
    private int currentPage;

    @Shadow
    protected abstract int getNumPages();

    @Unique
    private final BookScrollHelper book_scroll$scroll = new BookScrollHelper();

    protected BookEditScreenMixin(Component component) {
        super(component);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        int turns = book_scroll$scroll.turns(
                verticalAmount + horizontalAmount,
                KeyUtils.hasControlDown() ? config.ctrlSpeedMultiplier : 1,
                currentPage,
                getNumPages());
        int before = currentPage;
        for (int i = 0; i < turns; i++) pageBack();
        for (int i = 0; i > turns; i--) pageForward();

        if (currentPage != before && config.enablePageTurnSound) {
            this.minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BOOK_PAGE_TURN, 1.0F));
        }
        return true;
    }
}
