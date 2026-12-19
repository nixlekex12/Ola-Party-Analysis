package com.yy.hiyo.channel.plugins.audiopk;

import androidx.annotation.UiThread;
import androidx.lifecycle.d0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.channel.cbase.module.ChannelModuleEntry;
import com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter;
import com.yy.hiyo.channel.cbase.module.d;
import com.yy.hiyo.channel.cbase.module.e;
import com.yy.hiyo.channel.plugins.audiopk.invite.AudioPkInvitePresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.audiopk.service.AudioPkSearchService;
import com.yy.hiyo.channel.plugins.audiopk.service.AudioPkService;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@ChannelModuleEntry
public final class AudioPkModule implements com.yy.hiyo.channel.cbase.module.a, e {
    private j a;

    public static final class a implements d<com.yy.hiyo.channel.plugins.voiceroom.b, AudioPkContext> {
        a() {
        }

        @Override // com.yy.hiyo.channel.cbase.module.d
        @NotNull
        public AbsPlugin<com.yy.hiyo.channel.plugins.voiceroom.b, AudioPkContext> a(@NotNull j r9, @NotNull EnterParam r10, @NotNull ChannelPluginData r11, @NotNull m r12, @NotNull com.yy.hiyo.channel.cbase.j r13, int r14) {
            Intrinsics.checkNotNullParameter(r9, "channel");
            Intrinsics.checkNotNullParameter(r10, "enterParam");
            Intrinsics.checkNotNullParameter(r11, "pluginData");
            Intrinsics.checkNotNullParameter(r12, "env");
            Intrinsics.checkNotNullParameter(r13, "pluginCallback");
            return new com.yy.hiyo.channel.plugins.audiopk.room.d(r9, r10, r11, r12, r13, r14);
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.pluginservice.b<com.yy.hiyo.channel.service.audiopk.a> {
        b() {
        }

        @Override // com.yy.hiyo.channel.base.service.pluginservice.b
        public /* bridge */ /* synthetic */ com.yy.hiyo.channel.base.service.pluginservice.a a(j r1) {
            return b(r1);
        }

        @NotNull
        public com.yy.hiyo.channel.service.audiopk.a b(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            return new AudioPkService(r2);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.pluginservice.b<com.yy.hiyo.channel.plugins.audiopk.service.base.a> {
        c() {
        }

        @Override // com.yy.hiyo.channel.base.service.pluginservice.b
        public /* bridge */ /* synthetic */ com.yy.hiyo.channel.base.service.pluginservice.a a(j r1) {
            return b(r1);
        }

        @NotNull
        public com.yy.hiyo.channel.plugins.audiopk.service.base.a b(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            return new AudioPkSearchService(r2);
        }
    }

    public AudioPkModule() {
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
        e.a.c(this, r2, r3, r4);
        if (r2.Nd().mode != 10) goto L6;
        r4.getPresenter(AudioPkInvitePresenter.class);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    public void c(@NotNull AbsPlugin<?, ?> r1) {
        e.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void d(boolean r2, @NotNull ChannelDetailInfo r3, @NotNull x r4, @NotNull EnterParam r5) {
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r5, "enterParam");
        com.yy.hiyo.channel.cbase.module.a.C1230a.b(this, r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    public void e(@NotNull AbsPlugin<?, ?> r1) {
        e.a.b(this, r1);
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
    public void h(@NotNull com.yy.hiyo.channel.cbase.module.b r3, @NotNull j r4) {
        Intrinsics.checkNotNullParameter(r3, "loader");
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.hiyo.channel.cbase.module.a.C1230a.e(this, r3, r4);
        this.a = r4;
        r3.c(16, new a());
        r4.a3(com.yy.hiyo.channel.service.audiopk.a.class, new b());
        r4.a3(com.yy.hiyo.channel.plugins.audiopk.service.base.a.class, new c());
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    @NotNull
    public Map<Class<? extends d0>, Class<? extends d0>> i(@NotNull AbsPlugin<?, ?> r2) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        return j0.e(o.a(IAudioPkModulePresenter.class, AudioPkModulePresenter.class));
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void j(@NotNull EnterParam r2) {
        Intrinsics.checkNotNullParameter(r2, "enterParam");
        com.yy.hiyo.channel.cbase.module.a.C1230a.d(this, r2);
        j r3 = this.a;
        if (r3 != null) goto L5;
        Intrinsics.x("channel");
        r3 = null;
    L5:
        r3.c3(com.yy.hiyo.channel.service.audiopk.a.class);
    }
}
