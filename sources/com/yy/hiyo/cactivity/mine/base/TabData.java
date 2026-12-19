package com.yy.hiyo.cactivity.mine.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TabData extends e {

    @NotNull
    private String tabId;

    @KvoFieldAnnotation(name = "kvo_tab_title")
    @NotNull
    private CharSequence title;

    @NotNull
    private final b view;

    public TabData(@NotNull b r2, @NotNull CharSequence r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "title");
        this.view = r2;
        this.title = r3;
        this.tabId = "";
    }

    public /* synthetic */ TabData(b r1, CharSequence r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        this(r1, r2);
    }

    @NotNull
    public final String getTabId() {
        return this.tabId;
    }

    @NotNull
    public final CharSequence getTitle() {
        return this.title;
    }

    @NotNull
    public final b getView() {
        return this.view;
    }

    public final void setTabId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.tabId = r2;
    }

    public final void setTitle(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.title = r2;
    }
}
