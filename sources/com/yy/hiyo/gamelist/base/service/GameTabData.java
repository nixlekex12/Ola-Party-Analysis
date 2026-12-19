package com.yy.hiyo.gamelist.base.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameTabData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "isDeviderVisible")
    private boolean isDividerVisible;

    @KvoFieldAnnotation(name = "switchToTab")
    @Nullable
    private c switchToTab;

    @KvoFieldAnnotation(name = "tabs_changed")
    @NotNull
    private List<e> tabs;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public GameTabData() {
        this.tabs = r.m();
    }

    @Nullable
    public final c getSwitchToTab() {
        return this.switchToTab;
    }

    @NotNull
    public final List<e> getTabs() {
        return this.tabs;
    }

    public final boolean isDividerVisible() {
        return this.isDividerVisible;
    }

    public final void setDividerVisible(boolean r2) {
        boolean r0 = true;
        if (r2 == true) goto L5;
    L7:
        r0 = false;
    L8:
        setValue("isDeviderVisible", Boolean.valueOf(r0));
        return;
    L5:
        if (this.tabs.size() <= 1) goto L7;
        goto L7
    }

    public final void setSwitchToTab(@Nullable c r2) {
        setValue("switchToTab", r2);
    }

    public final void setTabs(@NotNull List<e> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("tabs_changed", r2);
    }
}
