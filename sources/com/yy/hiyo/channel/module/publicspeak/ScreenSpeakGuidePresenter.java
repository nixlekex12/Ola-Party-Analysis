package com.yy.hiyo.channel.module.publicspeak;

import com.yy.appbase.account.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.component.bottombar.d;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.mvp.base.callback.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ScreenSpeakGuidePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements d {

    @NotNull
    public static final a i = null;

    @NotNull
    private final Runnable h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public ScreenSpeakGuidePresenter() {
        this.h = new com.yy.hiyo.channel.module.publicspeak.a(this);
    }

    public static /* synthetic */ void jf(ScreenSpeakGuidePresenter r0) {
        lf(r0);
    }

    private final void kf() {
        u.Z(this.h);
        ((VoiceRoomBottomPresenter) getPresenter(VoiceRoomBottomPresenter.class)).oj();
        m.l("ScreenSpeakGuidePresenter", "cancelSpeakGuide", new Object[0]);
    }

    private static final void lf(ScreenSpeakGuidePresenter r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        BaseImMsg r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().h(r5.e(), b.n(), ((com.yy.hiyo.channel.cbase.context.c) r5.getMvpContext()).getChannel().t3().d4());
        r0.setMsgState(1);
        j r6 = ((IPublicScreenModulePresenter) r5.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r6 == null) goto L5;
        r6.b8(r0);
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.s3();
        m.l("ScreenSpeakGuidePresenter", "appendLocalMsg", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "page");
        super.Fc(r5, r6);
        if (r6 == true) goto L13;
        com.yy.appbase.unifyconfig.config.a r7 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        long r0 = 1000;
        if ((r7 instanceof q2) == false) goto L10;
        r2 r8 = ((q2) r7).a();
        if (r8 == null) goto L10;
        r0 = 1000 * r8.A;
    L10:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().t3().I8(b.n()) == true) goto L14;
        u.X(n.f(this, this.h), r0);
        ((VoiceRoomBottomPresenter) getPresenter(VoiceRoomBottomPresenter.class)).hj(this);
        m.l("ScreenSpeakGuidePresenter", "speakGuideRunnable " + r0, new Object[0]);
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.d
    public void ed() {
        kf();
        m.l("ScreenSpeakGuidePresenter", "onSendMsg", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable c r1) {
        super.la(r1);
        kf();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.d
    public void s7(boolean r4) {
        m.l("ScreenSpeakGuidePresenter", "onSendMsgBannedUpdate " + r4, new Object[0]);
        if (r4 == false) goto L6;
        kf();
        return;
    }
}
