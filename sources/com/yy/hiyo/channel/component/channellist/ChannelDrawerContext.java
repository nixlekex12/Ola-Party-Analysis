package com.yy.hiyo.channel.component.channellist;

import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelDrawerContext extends PageMvpContext {

    @NotNull
    private h l;
    public j m;
    public DrawerContext n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final kotlin.j q;

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelDrawerContext(@NotNull h r4) {
        Intrinsics.checkNotNullParameter(r4, "pluginContext");
        super(r4.getContext(), null, 2, 0 == true ? 1 : 0);
        this.l = r4;
        this.o = k.b(new ChannelDrawerContext$channelId$2(this));
        this.p = k.b(new ChannelDrawerContext$isChannel$2(this));
        this.q = k.b(new ChannelDrawerContext$isLive$2(this));
    }

    @NotNull
    public final j g() {
        j r0 = this.m;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("channel");
        return null;
    }

    @NotNull
    public final String h() {
        Object r0 = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-channelId>(...)");
        return (String) r0;
    }

    @NotNull
    public final DrawerContext i() {
        DrawerContext r0 = this.n;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("drawerContext");
        return null;
    }

    @NotNull
    public final h k() {
        return this.l;
    }

    public final boolean l() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    public final boolean m() {
        return ((Boolean) this.q.getValue()).booleanValue();
    }

    public final void n(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void o(@NotNull DrawerContext r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.n = r2;
    }

    public final void p(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }
}
