package com.yy.hiyo.plugintools;

import androidx.annotation.UiThread;
import androidx.lifecycle.d0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.channel.cbase.module.ChannelModuleEntry;
import com.yy.hiyo.channel.cbase.plugintools.IPlayToolsManager;
import com.yy.hiyo.plugintools.bomb.BombPresenter;
import com.yy.hiyo.plugintools.bomb.BombService;
import com.yy.hiyo.plugintools.budredhead.BudRedheadPresenter;
import com.yy.hiyo.plugintools.budredhead.service.BudRedheadDataService;
import com.yy.hiyo.plugintools.throwthunder.ThrowThunderPresenter;
import com.yy.hiyo.plugintools.throwthunder.service.ThrowThunderService;
import com.yy.hiyo.plugintools.voter.VoterPresenter;
import com.yy.hiyo.plugintools.voter.service.VoterService;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@ChannelModuleEntry
public final class PlayToolsModule implements com.yy.hiyo.channel.cbase.module.a, com.yy.hiyo.channel.cbase.module.e {

    public static final class a implements com.yy.hiyo.channel.base.service.pluginservice.b<com.yy.hiyo.plugintools.throwthunder.service.b> {
        a() {
        }

        @Override // com.yy.hiyo.channel.base.service.pluginservice.b
        public /* bridge */ /* synthetic */ com.yy.hiyo.channel.base.service.pluginservice.a a(j r1) {
            return b(r1);
        }

        @NotNull
        public com.yy.hiyo.plugintools.throwthunder.service.b b(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            return new ThrowThunderService(r2);
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.pluginservice.b<com.yy.hiyo.plugintools.budredhead.service.a> {
        b() {
        }

        @Override // com.yy.hiyo.channel.base.service.pluginservice.b
        public /* bridge */ /* synthetic */ com.yy.hiyo.channel.base.service.pluginservice.a a(j r1) {
            return b(r1);
        }

        @NotNull
        public com.yy.hiyo.plugintools.budredhead.service.a b(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            return new BudRedheadDataService(r2);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.pluginservice.b<com.yy.hiyo.plugintools.bomb.d> {
        c() {
        }

        @Override // com.yy.hiyo.channel.base.service.pluginservice.b
        public /* bridge */ /* synthetic */ com.yy.hiyo.channel.base.service.pluginservice.a a(j r1) {
            return b(r1);
        }

        @NotNull
        public com.yy.hiyo.plugintools.bomb.d b(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            return new BombService(r2);
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.service.pluginservice.b<com.yy.hiyo.plugintools.voter.service.a> {
        d() {
        }

        @Override // com.yy.hiyo.channel.base.service.pluginservice.b
        public /* bridge */ /* synthetic */ com.yy.hiyo.channel.base.service.pluginservice.a a(j r1) {
            return b(r1);
        }

        @NotNull
        public com.yy.hiyo.plugintools.voter.service.a b(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            return new VoterService(r2);
        }
    }

    public static final class e implements com.yy.hiyo.channel.base.service.pluginservice.b<com.yy.hiyo.plugintools.base.voter.b> {
        e() {
        }

        @Override // com.yy.hiyo.channel.base.service.pluginservice.b
        public /* bridge */ /* synthetic */ com.yy.hiyo.channel.base.service.pluginservice.a a(j r1) {
            return b(r1);
        }

        @NotNull
        public com.yy.hiyo.plugintools.base.voter.b b(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            return new com.yy.hiyo.plugintools.voter.service.d(r2);
        }
    }

    public PlayToolsModule() {
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    @UiThread
    public void a(@NotNull String r1) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.c(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    public <PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> void b(@NotNull AbsPlugin<?, ?> r2, @NotNull PAGE r3, @NotNull CONTEXT r4) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        com.yy.hiyo.channel.cbase.module.e.a.c(this, r2, r3, r4);
        if (r2.getChannel().R2().yf().mode == 1) goto L6;
        r4.getPresenter(PlayToolsManager.class);
        r4.getPresenter(BudRedheadPresenter.class);
        r4.getPresenter(ThrowThunderPresenter.class);
        r4.getPresenter(VoterPresenter.class);
        r4.getPresenter(BombPresenter.class);
        return;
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
    public void g(@NotNull AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2, @NotNull ChannelPluginData r3, @NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        Intrinsics.checkNotNullParameter(r3, "pluginData");
        Intrinsics.checkNotNullParameter(r4, "beforePlugin");
        com.yy.hiyo.channel.cbase.module.a.C1230a.f(this, r2, r3, r4);
        r2.g(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void h(@NotNull com.yy.hiyo.channel.cbase.module.b r2, @NotNull j r3) {
        Intrinsics.checkNotNullParameter(r2, "loader");
        Intrinsics.checkNotNullParameter(r3, "channel");
        com.yy.hiyo.channel.cbase.module.a.C1230a.e(this, r2, r3);
        r3.a3(com.yy.hiyo.plugintools.throwthunder.service.b.class, new a());
        r3.a3(com.yy.hiyo.plugintools.budredhead.service.a.class, new b());
        r3.a3(com.yy.hiyo.plugintools.bomb.d.class, new c());
        r3.a3(com.yy.hiyo.plugintools.voter.service.a.class, new d());
        r3.a3(com.yy.hiyo.plugintools.base.voter.b.class, new e());
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    @NotNull
    public Map<Class<? extends d0>, Class<? extends d0>> i(@NotNull AbsPlugin<?, ?> r2) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        return j0.e(o.a(IPlayToolsManager.class, PlayToolsManager.class));
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void j(@NotNull EnterParam r1) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.d(this, r1);
    }
}
