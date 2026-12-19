package com.yy.hiyo.channel.plugins;

import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.lifecycle.d0;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.ChannelModuleEntry;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.game.IGameOperationPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.bocaigame.service.BocaiRoomGameService;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.VirtualGamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation.GameOperationPresenter;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@ChannelModuleEntry
public final class ChannelGameModule implements com.yy.hiyo.channel.cbase.module.a, com.yy.hiyo.channel.cbase.module.e {

    public static final class a implements com.yy.hiyo.channel.cbase.module.d<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
        a() {
        }

        @Override // com.yy.hiyo.channel.cbase.module.d
        @NotNull
        public AbsPlugin<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> a(@NotNull j r7, @NotNull EnterParam r8, @NotNull ChannelPluginData r9, @NotNull m r10, @NotNull com.yy.hiyo.channel.cbase.j r11, int r12) {
            Intrinsics.checkNotNullParameter(r7, "channel");
            Intrinsics.checkNotNullParameter(r8, "enterParam");
            Intrinsics.checkNotNullParameter(r9, "pluginData");
            Intrinsics.checkNotNullParameter(r10, "env");
            Intrinsics.checkNotNullParameter(r11, "pluginCallback");
            return new com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.c(r7, r8, r9, r10, r11);
        }
    }

    public static final class b implements com.yy.hiyo.channel.cbase.module.d<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
        b() {
        }

        @Override // com.yy.hiyo.channel.cbase.module.d
        @NotNull
        public AbsPlugin<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> a(@NotNull j r7, @NotNull EnterParam r8, @NotNull ChannelPluginData r9, @NotNull m r10, @NotNull com.yy.hiyo.channel.cbase.j r11, int r12) {
            Intrinsics.checkNotNullParameter(r7, "channel");
            Intrinsics.checkNotNullParameter(r8, "enterParam");
            Intrinsics.checkNotNullParameter(r9, "pluginData");
            Intrinsics.checkNotNullParameter(r10, "env");
            Intrinsics.checkNotNullParameter(r11, "pluginCallback");
            return new com.yy.hiyo.channel.plugins.voiceroom.plugin.bocaigame.c(r7, r8, r9, r10, r11);
        }
    }

    public static final class c implements com.yy.hiyo.channel.cbase.module.d<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
        c() {
        }

        @Override // com.yy.hiyo.channel.cbase.module.d
        @NotNull
        public AbsPlugin<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> a(@NotNull j r7, @NotNull EnterParam r8, @NotNull ChannelPluginData r9, @NotNull m r10, @NotNull com.yy.hiyo.channel.cbase.j r11, int r12) {
            Intrinsics.checkNotNullParameter(r7, "channel");
            Intrinsics.checkNotNullParameter(r8, "enterParam");
            Intrinsics.checkNotNullParameter(r9, "pluginData");
            Intrinsics.checkNotNullParameter(r10, "env");
            Intrinsics.checkNotNullParameter(r11, "pluginCallback");
            return new e0(r7, r8, r9, r10, r11);
        }
    }

    public static final class d implements com.yy.hiyo.channel.cbase.module.d<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
        d() {
        }

        @Override // com.yy.hiyo.channel.cbase.module.d
        @NotNull
        public AbsPlugin<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> a(@NotNull j r7, @NotNull EnterParam r8, @NotNull ChannelPluginData r9, @NotNull m r10, @NotNull com.yy.hiyo.channel.cbase.j r11, int r12) {
            Intrinsics.checkNotNullParameter(r7, "channel");
            Intrinsics.checkNotNullParameter(r8, "enterParam");
            Intrinsics.checkNotNullParameter(r9, "pluginData");
            Intrinsics.checkNotNullParameter(r10, "env");
            Intrinsics.checkNotNullParameter(r11, "pluginCallback");
            return new com.yy.hiyo.channel.plugins.voiceroom.plugin.chessgame.b(r7, r8, r9, r10, r11);
        }
    }

    public static final class e implements com.yy.hiyo.channel.cbase.module.d<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
        e() {
        }

        @Override // com.yy.hiyo.channel.cbase.module.d
        @NotNull
        public AbsPlugin<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> a(@NotNull j r7, @NotNull EnterParam r8, @NotNull ChannelPluginData r9, @NotNull m r10, @NotNull com.yy.hiyo.channel.cbase.j r11, int r12) {
            Intrinsics.checkNotNullParameter(r7, "channel");
            Intrinsics.checkNotNullParameter(r8, "enterParam");
            Intrinsics.checkNotNullParameter(r9, "pluginData");
            Intrinsics.checkNotNullParameter(r10, "env");
            Intrinsics.checkNotNullParameter(r11, "pluginCallback");
            return new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.c(r7, r8, r9, r10, r11);
        }
    }

    public static final class f implements com.yy.hiyo.channel.base.service.pluginservice.b<com.yy.hiyo.channel.service.bocaigame.b> {
        f() {
        }

        @Override // com.yy.hiyo.channel.base.service.pluginservice.b
        public /* bridge */ /* synthetic */ com.yy.hiyo.channel.base.service.pluginservice.a a(j r1) {
            return b(r1);
        }

        @NotNull
        public com.yy.hiyo.channel.service.bocaigame.b b(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            return new BocaiRoomGameService(r2);
        }
    }

    public ChannelGameModule() {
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
    public boolean f(@NotNull j r1) {
        return com.yy.hiyo.channel.cbase.module.a.C1230a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    @CallSuper
    @UiThread
    public void g(@NotNull AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r1, @NotNull ChannelPluginData r2, @NotNull ChannelPluginData r3) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.f(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void h(@NotNull com.yy.hiyo.channel.cbase.module.b r3, @NotNull j r4) {
        Intrinsics.checkNotNullParameter(r3, "loader");
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.hiyo.channel.cbase.module.a.C1230a.e(this, r3, r4);
        r3.c(300, new a());
        r3.c(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, new b());
        r3.c(CrashConfig.DEFAULT_MAX_NO_OF_LINES, new c());
        r3.c(100, new d());
        r3.c(103, new e());
        r4.a3(com.yy.hiyo.channel.service.bocaigame.b.class, new f());
        r3.a(new com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.f());
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    @NotNull
    public Map<Class<? extends d0>, Class<? extends d0>> i(@NotNull AbsPlugin<?, ?> r4) {
        Intrinsics.checkNotNullParameter(r4, "plugin");
        if (r4.Nd().mode == 1) goto L10;
        Map<Class<? extends d0>, Class<? extends d0>> r1 = com.yy.hiyo.channel.cbase.module.e.a.a(this, r4);
        if (r4.Nd().mode != 19) goto L7;
        Object r5 = VirtualGamePlayPresenter.class;
    L11:
        return j0.o(j0.o(r1, j0.e(o.a(IGamePlayPresenter.class, r5))), j0.e(o.a(IGameOperationPresenter.class, GameOperationPresenter.class)));
    L7:
        r5 = GamePlayPresenter.class;
        goto L11
    L10:
        return com.yy.hiyo.channel.cbase.module.e.a.a(this, r4);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void j(@NotNull EnterParam r1) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.d(this, r1);
    }
}
