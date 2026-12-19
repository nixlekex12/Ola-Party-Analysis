package com.yy.hiyo.im;

import com.yy.appbase.ui.panel.IPanelView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> a;

    @NotNull
    private IPanelView.Type b;

    @NotNull
    private String c;

    public s(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "channelContext");
        this.a = r2;
        this.b = IPanelView.Type.SESSION;
        this.c = "0";
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final IPanelView.Type c() {
        return this.b;
    }

    public final void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void e(@NotNull IPanelView.Type r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
