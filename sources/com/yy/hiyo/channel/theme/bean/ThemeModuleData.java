package com.yy.hiyo.channel.theme.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ThemeModuleData extends e {

    @KvoFieldAnnotation(name = "kvp_current_theme_id")
    private int curThemeId;

    @KvoFieldAnnotation(name = "kvp_theme_background_mine")
    @NotNull
    private List<BackgroundGoodsInfo> myBackground;

    @KvoFieldAnnotation(name = "kvp_theme_background_tab")
    @NotNull
    private List<a> tabs;

    public ThemeModuleData() {
        this.curThemeId = -1;
        this.tabs = new ArrayList();
        this.myBackground = new ArrayList();
    }

    public final int getCurThemeId() {
        return this.curThemeId;
    }

    @NotNull
    public final List<BackgroundGoodsInfo> getMyBackground() {
        return this.myBackground;
    }

    @NotNull
    public final List<a> getTabs() {
        return this.tabs;
    }

    public final void setCurThemeId(int r2) {
        setValue("kvp_current_theme_id", Integer.valueOf(r2));
    }

    public final void setMyBackground(@NotNull List<BackgroundGoodsInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvp_theme_background_mine", r2);
    }

    public final void setTabs(@NotNull List<a> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvp_theme_background_tab", r2);
    }
}
