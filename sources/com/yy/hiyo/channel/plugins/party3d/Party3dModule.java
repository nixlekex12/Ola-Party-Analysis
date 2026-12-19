package com.yy.hiyo.channel.plugins.party3d;

import androidx.annotation.UiThread;
import androidx.lifecycle.d0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.ChannelModuleEntry;
import com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.IVirtualGamePresenter;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@ChannelModuleEntry
public final class Party3dModule implements com.yy.hiyo.channel.cbase.module.a, com.yy.hiyo.channel.cbase.module.e {

    public static final class a implements com.yy.hiyo.channel.cbase.module.d<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
        a() {
        }

        @Override // com.yy.hiyo.channel.cbase.module.d
        @NotNull
        public AbsPlugin<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> a(@NotNull com.yy.hiyo.channel.base.service.j r7, @NotNull EnterParam r8, @NotNull ChannelPluginData r9, @NotNull com.yy.framework.core.m r10, @NotNull com.yy.hiyo.channel.cbase.j r11, int r12) {
            Intrinsics.checkNotNullParameter(r7, "channel");
            Intrinsics.checkNotNullParameter(r8, "enterParam");
            Intrinsics.checkNotNullParameter(r9, "pluginData");
            Intrinsics.checkNotNullParameter(r10, "env");
            Intrinsics.checkNotNullParameter(r11, "pluginCallback");
            if (r9.isKtv3D() == false) goto L7;
            return new com.yy.hiyo.channel.plugins.party3d.ktv.c(r7, r8, r9, r10, r11);
        L7:
            if (r9.isCamp() == false) goto L11;
            return new com.yy.hiyo.channel.plugins.party3d.camp.b(r7, r8, r9, r10, r11);
        L11:
            return new n(r7, r8, r9, r10, r11);
        }
    }

    public Party3dModule() {
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    @UiThread
    public void a(@NotNull String r1) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.c(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    public <PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> void b(@NotNull AbsPlugin<?, ?> r1, @NotNull PAGE r2, @NotNull CONTEXT r3) {
        com.yy.hiyo.channel.cbase.module.e.a.c(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    public void c(@NotNull AbsPlugin<?, ?> r1) {
        com.yy.hiyo.channel.cbase.module.e.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    @UiThread
    public void d(boolean r1, @NotNull ChannelDetailInfo r2, @NotNull x r3, @NotNull EnterParam r4) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.b(this, r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    public void e(@NotNull AbsPlugin<?, ?> r1) {
        com.yy.hiyo.channel.cbase.module.e.a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public boolean f(@NotNull com.yy.hiyo.channel.base.service.j r1) {
        return com.yy.hiyo.channel.cbase.module.a.C1230a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void g(@NotNull AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2, @NotNull ChannelPluginData r3, @NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        Intrinsics.checkNotNullParameter(r3, "pluginData");
        Intrinsics.checkNotNullParameter(r4, "beforePlugin");
        com.yy.hiyo.channel.cbase.module.a.C1230a.f(this, r2, r3, r4);
        r2.g(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void h(@NotNull com.yy.hiyo.channel.cbase.module.b r2, @NotNull com.yy.hiyo.channel.base.service.j r3) {
        Intrinsics.checkNotNullParameter(r2, "loader");
        Intrinsics.checkNotNullParameter(r3, "channel");
        com.yy.hiyo.channel.cbase.module.a.C1230a.e(this, r2, r3);
        r2.c(19, new a());
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    @NotNull
    public Map<Class<? extends d0>, Class<? extends d0>> i(@NotNull AbsPlugin<?, ?> r2) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        return j0.e(kotlin.o.a(IVirtualGamePresenter.class, Party3dPresenter.class));
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void j(@NotNull EnterParam r1) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.d(this, r1);
    }
}
