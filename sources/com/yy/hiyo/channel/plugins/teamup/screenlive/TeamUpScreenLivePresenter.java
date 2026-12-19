package com.yy.hiyo.channel.plugins.teamup.screenlive;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.base.env.l;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ScreenLiveData;
import com.yy.hiyo.channel.base.service.o1;
import com.yy.hiyo.channel.component.teamup.startgame.StartGamePresenter;
import com.yy.hiyo.channel.plugins.teamup.screenlive.top.ScreenTopPresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.screenlive.base.AnchorLiveHandler;
import com.yy.hiyo.screenlive.base.ScreenLiveDataPresenter;
import com.yy.hiyo.screenlive.base.ScreenLivePluginData;
import com.yy.hiyo.screenlive.base.ScreenLivePresenter;
import com.yy.hiyo.screenlive.base.f;
import com.yy.hiyo.screenlive.base.i;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class TeamUpScreenLivePresenter extends ScreenLivePresenter {

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;
    private o1 j;
    private long k;

    public static final class a extends com.yy.appbase.callback.a<ScreenLivePluginData> {
        a() {
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((ScreenLivePluginData) r1, r2);
        }

        public void a(@NotNull ScreenLivePluginData r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("TeamUpScreenLivePresenter", "continueLive success", new Object[0]);
        }
    }

    public static final class b extends com.yy.appbase.callback.a<ScreenLivePluginData> {
        b() {
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((ScreenLivePluginData) r1, r2);
        }

        public void a(@NotNull ScreenLivePluginData r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("TeamUpScreenLivePresenter", "pauseLive success", new Object[0]);
        }
    }

    public static final class c extends com.yy.appbase.callback.a<ScreenLivePluginData> {
        c() {
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((ScreenLivePluginData) r1, r2);
        }

        public void a(@NotNull ScreenLivePluginData r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("TeamUpScreenLivePresenter", "startLive success", new Object[0]);
        }
    }

    public static final class d extends com.yy.appbase.callback.a<ScreenLivePluginData> {
        d() {
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((ScreenLivePluginData) r1, r2);
        }

        public void a(@NotNull ScreenLivePluginData r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("TeamUpScreenLivePresenter", "stopLive success", new Object[0]);
        }
    }

    public TeamUpScreenLivePresenter() {
        this.i = new com.yy.base.event.kvo.helper.a(this);
    }

    private final void j() {
        kf();
        ViewGroup r0 = (ViewGroup) bf().o().findViewById(R.id.screen_live_container);
        if (r0 == null) goto L5;
        r0.removeAllViews();
    L5:
        if (r0 == null) goto L8;
        k.E(r0);
        return;
    }

    private final void pf() {
        ((ScreenTopPresenter) getPresenter(ScreenTopPresenter.class)).hide();
        View r0 = bf().o().findViewById(R.id.topBarHolder);
        if (r0 == null) goto L5;
        k.Y(r0);
    L5:
        View r1 = bf().o().findViewById(R.id.seatHolder);
        if (r1 == null) goto L8;
        k.Y(r1);
    L8:
        ((StartGamePresenter) getPresenter(StartGamePresenter.class)).Cf(false);
    }

    private final void qf() {
        uf("2");
    }

    private final void rf() {
        if (getChannel().t3().N() == true) goto L5;
        sf();
    L5:
        vf();
        wf();
    }

    private final void sf() {
        if (lf() != null) goto L6;
        View r0 = bf().o().findViewById(R.id.screen_live_container);
        Intrinsics.checkNotNullExpressionValue(r0, "view");
        ta(r0);
        k.E(r0);
        return;
    }

    private final void tf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        j();
        pf();
        uf("3");
    }

    private final void uf(String r9) {
        if (getChannel().t3().N() == false) goto L5;
        return;
    L5:
        if (this.k <= 0) goto L9;
        long r0 = SystemClock.elapsedRealtime() - this.k;
        i.a.e(e(), ((ScreenLiveDataPresenter) getPresenter(ScreenLiveDataPresenter.class)).wf(), Long.valueOf(r0), r9);
        this.k = 0;
        m.l("TeamUpScreenLivePresenter", "reportStopWatch duration = " + r0 + ", reason = " + r9, new Object[0]);
        return;
    }

    private final void vf() {
        View r0 = bf().o().findViewById(R.id.screen_live_container);
        Intrinsics.checkNotNullExpressionValue(r0, "view");
        k.Y(r0);
    }

    private final void wf() {
        View r1 = bf().o().findViewById(R.id.topBarHolder);
        if (r1 == null) goto L5;
        k.E(r1);
    L5:
        View r2 = bf().o().findViewById(R.id.screenTopHolder);
        if (r2 == null) goto L8;
        ((ScreenTopPresenter) getPresenter(ScreenTopPresenter.class)).ta(r2);
    L8:
        ((ScreenTopPresenter) getPresenter(ScreenTopPresenter.class)).show();
        View r0 = bf().o().findViewById(R.id.seatHolder);
        if (r0 == null) goto L11;
        k.E(r0);
    L11:
        ((StartGamePresenter) getPresenter(StartGamePresenter.class)).Cf(true);
    }

    private final void xf(int r6) {
        o1 r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x("screenLiveService");
        r0 = null;
    L5:
        ScreenLiveData r1 = r0.a();
        int r2 = 0;
        if (r6 == 0) goto L12;
        if (r6 == 1) goto L11;
        if (r6 != 2) goto L12;
        r2 = 2;
        goto L12
    L11:
        r2 = 1;
    L12:
        r1.setLiveStatus(r2);
        String r3 = "0";
        if (r6 == 0) goto L19;
        if (r6 == 1) goto L18;
        if (r6 != 2) goto L19;
        r3 = "2";
        goto L19
    L18:
        r3 = "1";
    L19:
        l.h0(getChannel().e(), r3);
    }

    private final void yf(long r2) {
        o1 r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x("screenLiveService");
        r0 = null;
    L5:
        r0.a().setLivingUid(r2);
        l.i0(getChannel().e(), r2);
    }

    @KvoMethodAnnotation(name = "kvo_continue_live", sourceClass = ScreenLiveData.class)
    public final void continueLive(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (r2.i() == false) goto L5;
        return;
    L5:
        ((ScreenLiveDataPresenter) getPresenter(ScreenLiveDataPresenter.class)).tf(new a());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        this.j = getChannel().s3().Wd();
        ScreenLivePluginData r3 = ((ScreenLiveDataPresenter) r2.getPresenter(ScreenLiveDataPresenter.class)).vf();
        this.i.d(r3);
        com.yy.base.event.kvo.helper.a r4 = this.i;
        o1 r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x("screenLiveService");
        r0 = null;
    L5:
        r4.d(r0.a());
    }

    @Override // com.yy.hiyo.screenlive.base.ScreenLivePresenter
    @NotNull
    public f jf() {
        if (getChannel().t3().N() == false) goto L6;
        return new AnchorLiveHandler(new com.yy.hiyo.channel.plugins.teamup.screenlive.a(this));
    L6:
        return new com.yy.hiyo.channel.plugins.teamup.screenlive.d(new com.yy.hiyo.channel.plugins.teamup.screenlive.b(this));
    }

    @KvoMethodAnnotation(name = "Kvo_anchor_action", sourceClass = ScreenLivePluginData.class)
    public final void onAnchorAction(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Object r3 = r2.n(0);
        Intrinsics.checkNotNullExpressionValue(r3, "intent.caseNewValue(Scre…vePluginData.ACTION_NONE)");
        if (((Number) r3).intValue() != 1) goto L6;
        sf();
        return;
    }

    @Override // com.yy.hiyo.screenlive.base.ScreenLivePresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        o1 r0 = this.j;
        o1 r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("screenLiveService");
        r0 = null;
    L5:
        r0.a().setLiveStatus(0);
        o1 r2 = this.j;
        if (r2 != null) goto L8;
        Intrinsics.x("screenLiveService");
    L9:
        r1.a().setLivingUid(0);
        this.i.a();
        uf("1");
        return;
    L8:
        r1 = r2;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @KvoMethodAnnotation(name = "Kvo_live_status", sourceClass = ScreenLivePluginData.class, thread = 1)
    public final void onLiveStatusChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Object r1 = r6.n(0);
        Intrinsics.checkNotNullExpressionValue(r1, "intent.caseNewValue(Scre…vePluginData.STATUS_NONE)");
        xf(((Number) r1).intValue());
        Integer r2 = (Integer) r6.p();
        Integer r7 = (Integer) r6.o();
        m.l("TeamUpScreenLivePresenter", "onLiveStatusChange oldStatus: " + r2 + ", newStatus:" + r7, new Object[0]);
        if (r7 != null) goto L6;
    L8:
        if (r2 == null) goto L35;
        if (r7 != null) goto L11;
        return;
    L11:
        if (r2.intValue() == 0) goto L15;
        if (r2.intValue() == 3) goto L15;
    L20:
        if (r2.intValue() != 1) goto L25;
        if (r7.intValue() != 2) goto L25;
        qf();
        return;
    L25:
        if (r2.intValue() != 0) goto L27;
        return;
    L27:
        if (r2.intValue() != 3) goto L29;
        return;
    L29:
        if (r7.intValue() != 0) goto L31;
    L32:
        tf();
        return;
    L31:
        if (r7.intValue() == 3) goto L32;
        return;
    L15:
        if (r7.intValue() != 1) goto L17;
    L33:
        rf();
        return;
    L17:
        if (r7.intValue() != 2) goto L20;
    L35:
        return;
    L6:
        if (r7.intValue() != 1) goto L8;
        this.k = SystemClock.elapsedRealtime();
        goto L8
    }

    @KvoMethodAnnotation(name = "Kvo_uid", sourceClass = ScreenLivePluginData.class, thread = 1)
    public final void onUidChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Object r4 = r3.n(0L);
        Intrinsics.checkNotNullExpressionValue(r4, "intent.caseNewValue(0)");
        yf(((Number) r4).longValue());
    }

    @KvoMethodAnnotation(name = "kvo_pause_live", sourceClass = ScreenLiveData.class)
    public final void pauseLive(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (r2.i() == false) goto L5;
        return;
    L5:
        ((ScreenLiveDataPresenter) getPresenter(ScreenLiveDataPresenter.class)).Jf(new b());
    }

    @KvoMethodAnnotation(name = "kvo_start_live", sourceClass = ScreenLiveData.class)
    public final void startLive(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (r3.i() == false) goto L5;
        return;
    L5:
        ((ScreenLiveDataPresenter) getPresenter(ScreenLiveDataPresenter.class)).Mf("", new c());
    }

    @KvoMethodAnnotation(name = "kvo_stop_live", sourceClass = ScreenLiveData.class)
    public final void stopLive(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (r2.i() == false) goto L5;
        return;
    L5:
        ((ScreenLiveDataPresenter) getPresenter(ScreenLiveDataPresenter.class)).Nf(new d());
    }
}
