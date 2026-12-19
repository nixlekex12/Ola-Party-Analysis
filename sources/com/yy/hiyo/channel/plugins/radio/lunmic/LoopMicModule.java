package com.yy.hiyo.channel.plugins.radio.lunmic;

import androidx.lifecycle.d0;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.ChannelModuleEntry;
import com.yy.hiyo.channel.cbase.module.lunmic.ILunMicPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioModule;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@ChannelModuleEntry
public final class LoopMicModule extends RadioModule {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.cbase.module.c<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
        final /* synthetic */ LoopMicModule a;

        b(LoopMicModule r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.module.c
        @NotNull
        public AbsPlugin<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> a(@NotNull j r7, @NotNull EnterParam r8, @NotNull ChannelPluginData r9, @NotNull m r10, @NotNull com.yy.hiyo.channel.cbase.j r11, int r12) {
            Intrinsics.checkNotNullParameter(r7, "channel");
            Intrinsics.checkNotNullParameter(r8, "enterParam");
            Intrinsics.checkNotNullParameter(r9, "pluginData");
            Intrinsics.checkNotNullParameter(r10, "env");
            Intrinsics.checkNotNullParameter(r11, "pluginCallback");
            return new g(r7, r8, r9, r10, r11);
        }

        @Override // com.yy.hiyo.channel.cbase.module.c
        public boolean b(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            return this.a.f(r2);
        }
    }

    static {
        a = new a(null);
    }

    public LoopMicModule() {
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioModule, com.yy.hiyo.channel.cbase.module.a
    public boolean f(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        ChannelDetailInfo r3 = r2.x().a1();
        if (r3 == null) goto L7;
        ChannelInfo r4 = r3.baseInfo;
        if (r4 == null) goto L7;
        Boolean r5 = Boolean.valueOf(r4.isLoopMicRoom());
    L9:
        return com.yy.appbase.extension.a.a(r5);
    L7:
        r5 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioModule, com.yy.hiyo.channel.cbase.module.a
    public void h(@NotNull com.yy.hiyo.channel.cbase.module.b r2, @NotNull j r3) {
        Intrinsics.checkNotNullParameter(r2, "loader");
        Intrinsics.checkNotNullParameter(r3, "channel");
        r2.b(14, new b(this));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioModule, com.yy.hiyo.channel.cbase.module.e
    @NotNull
    public Map<Class<? extends d0>, Class<? extends d0>> i(@NotNull AbsPlugin<?, ?> r3) {
        Intrinsics.checkNotNullParameter(r3, "plugin");
        return j0.o(super.i(r3), j0.e(o.a(ILunMicPresenter.class, LoopMicModulePresenter.class)));
    }
}
