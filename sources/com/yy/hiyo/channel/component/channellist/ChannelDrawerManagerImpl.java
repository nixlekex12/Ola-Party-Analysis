package com.yy.hiyo.channel.component.channellist;

import androidx.drawerlayout.widget.DrawerLayout;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.mvp.base.h;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class ChannelDrawerManagerImpl implements com.yy.hiyo.channel.cbase.widget.b {

    @NotNull
    private final j a;
    private h b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @Nullable
    private com.yy.hiyo.channel.cbase.widget.d.b e;

    public ChannelDrawerManagerImpl(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
        this.c = k.b(new ChannelDrawerManagerImpl$mvpContext$2(this));
        this.d = k.b(new ChannelDrawerManagerImpl$drawer$2(this));
    }

    public static final /* synthetic */ h a(ChannelDrawerManagerImpl r0) {
        return r0.b;
    }

    public static final /* synthetic */ ChannelDrawerContext b(ChannelDrawerManagerImpl r0) {
        return r0.e();
    }

    private final ChannelDrawerContext e() {
        return (ChannelDrawerContext) this.c.getValue();
    }

    @NotNull
    public j c() {
        return this.a;
    }

    @NotNull
    public ChannelDrawerViewModel d() {
        return (ChannelDrawerViewModel) this.d.getValue();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.b
    public void onDestroy() {
        e().onDestroy();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.b
    public void t0() {
        d().t0();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.b
    public void u0(@Nullable com.yy.hiyo.channel.cbase.widget.d.b r1) {
        this.e = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.widget.b
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.widget.d v0() {
        return d();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.b
    public void w0(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "channelContext");
        this.b = r2;
        e().p(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.b
    public void x0(@NotNull h r2, @NotNull YYPlaceHolderView r3, @NotNull DrawerLayout r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "container");
        Intrinsics.checkNotNullParameter(r4, "drawerLayout");
        this.b = r2;
        d().mf(r3);
        d().nf(r4);
    }
}
