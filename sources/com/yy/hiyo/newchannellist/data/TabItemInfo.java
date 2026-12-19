package com.yy.hiyo.newchannellist.data;

import com.yy.appbase.f;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.newchannellist.ListTab;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TabItemInfo extends e {

    @KvoFieldAnnotation(name = "kvo_expand")
    private boolean expand;
    private boolean hasArrow;

    @KvoFieldAnnotation(name = "kvo_title")
    @NotNull
    private String name;

    @NotNull
    private final String selectColor;
    private int space;

    @NotNull
    private final ListTab tab;

    @NotNull
    private final String unselectColor;

    public TabItemInfo(@NotNull ListTab r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "selectColor");
        Intrinsics.checkNotNullParameter(r4, "unselectColor");
        this.tab = r2;
        this.selectColor = r3;
        this.unselectColor = r4;
        this.space = f.B;
        this.name = "";
    }

    public static /* synthetic */ TabItemInfo copy$default(TabItemInfo r0, ListTab r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.tab;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.selectColor;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.unselectColor;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final ListTab component1() {
        return this.tab;
    }

    @NotNull
    public final String component2() {
        return this.selectColor;
    }

    @NotNull
    public final String component3() {
        return this.unselectColor;
    }

    @NotNull
    public final TabItemInfo copy(@NotNull ListTab r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "selectColor");
        Intrinsics.checkNotNullParameter(r4, "unselectColor");
        return new TabItemInfo(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof TabItemInfo) == true) goto L8;
        return false;
    L8:
        TabItemInfo r6 = (TabItemInfo) r5;
        if (Intrinsics.c(this.tab, r6.tab) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.selectColor, r6.selectColor) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.unselectColor, r6.unselectColor) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final boolean getExpand() {
        return this.expand;
    }

    public final boolean getHasArrow() {
        return this.hasArrow;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getSelectColor() {
        return this.selectColor;
    }

    public final int getSpace() {
        return this.space;
    }

    @NotNull
    public final ListTab getTab() {
        return this.tab;
    }

    @NotNull
    public final String getUnselectColor() {
        return this.unselectColor;
    }

    public int hashCode() {
        return (((this.tab.hashCode() * 31) + this.selectColor.hashCode()) * 31) + this.unselectColor.hashCode();
    }

    public final void setExpand(boolean r2) {
        setValue("kvo_expand", Boolean.valueOf(r2));
    }

    public final void setHasArrow(boolean r1) {
        this.hasArrow = r1;
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_title", r2);
    }

    public final void setSpace(int r1) {
        this.space = r1;
    }

    @NotNull
    public String toString() {
        return "TabItemInfo(tab=" + this.tab + ", selectColor=" + this.selectColor + ", unselectColor=" + this.unselectColor + ')';
    }
}
