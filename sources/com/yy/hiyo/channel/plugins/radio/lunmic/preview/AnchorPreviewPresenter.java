package com.yy.hiyo.channel.plugins.radio.lunmic.preview;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.p1;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.radio.beauty.h;
import com.yy.hiyo.channel.cbase.module.radio.mask.ChannelMode;
import com.yy.hiyo.channel.plugins.radio.lunmic.bottom.AnchorLoopMicTabPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.LoopMicModuleData;
import com.yy.hiyo.channel.plugins.radio.lunmic.utils.LoopMicReportTrack;
import com.yy.mediaservice.d0;
import com.yy.mediaservice.e0;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.mask.ExpressionClassify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AnchorPreviewPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    private final j h;

    @Nullable
    private AnchorPreviewView i;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.beauty.b j;

    @Nullable
    private h k;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.beauty.f l;
    private int m;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.mask.d n;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.mask.e o;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> p;

    @NotNull
    private final a q;

    public static final class a implements e0 {
        final /* synthetic */ AnchorPreviewPresenter a;

        a(AnchorPreviewPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.e0
        public void onSuccess() {
            m.l("LoopMicModule_AnchorPreviewPresenter", "startPreview", new Object[0]);
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            AnchorPreviewPresenter.lf(this.a);
            AnchorPreviewPresenter.mf(this.a);
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ AnchorPreviewPresenter a;

        b(AnchorPreviewPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(AnchorPreviewPresenter r0) {
            c(r0);
        }

        private static final void c(AnchorPreviewPresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            com.yy.hiyo.channel.cbase.module.radio.beauty.f r0 = AnchorPreviewPresenter.kf(r1);
            if (r0 == null) goto L5;
            r0.b0();
        L5:
            AnchorPreviewPresenter.qf(r1);
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.l("LoopMicModule_AnchorPreviewPresenter", "initBeautyService fail errCode:" + r2 + " msg:" + r3, new Object[0]);
        }

        public void b(@Nullable Boolean r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (this.a.isDestroyed() == false) goto L6;
            return;
        L6:
            if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L8;
            m.l("LoopMicModule_AnchorPreviewPresenter", "data==true initBeautyService connectOrangeFilter", new Object[0]);
            final AnchorPreviewPresenter r5 = this.a;
            u.X(new com.yy.hiyo.channel.plugins.radio.lunmic.preview.b(r5), 500);
            return;
        L8:
            m.l("LoopMicModule_AnchorPreviewPresenter", "initBeautyService fail data==false", new Object[0]);
        }
    }

    public static final class c implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ AnchorPreviewPresenter b;

        c(Function0<Unit> r1, AnchorPreviewPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext(), R.string.permission_record_audio_access_instructions);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            this.a.invoke();
        }
    }

    public static final class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ AnchorPreviewPresenter a;
        final /* synthetic */ Function0<Unit> b;

        d(AnchorPreviewPresenter r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.permission_camera_access_instructions);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            AnchorPreviewPresenter.pf(this.a, this.b);
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.hiyo.channel.cbase.module.radio.mask.a {
        final /* synthetic */ AnchorPreviewPresenter a;

        e(AnchorPreviewPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.module.radio.mask.a
        public void a() {
        }

        @Override // com.yy.hiyo.channel.cbase.module.radio.mask.a
        public void b(int r3, @NotNull ChannelMode r4) {
            Intrinsics.checkNotNullParameter(r4, "mode");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            m.l("LoopMicModule_AnchorPreviewPresenter", "show video select mask:" + r3, new Object[0]);
            SharedPreferences.Editor r5 = com.yy.hiyo.voice.base.channelvoice.c.a.b().edit();
            Intrinsics.checkNotNullExpressionValue(r5, "editor");
            r5.putInt("radio_mask_id", r3);
            r5.apply();
        }

        @Override // com.yy.hiyo.channel.cbase.module.radio.mask.a
        public void d() {
        }
    }

    public AnchorPreviewPresenter() {
        this.h = k.b(new AnchorPreviewPresenter$mBinder$2(this));
        this.m = -1;
        this.p = new com.yy.appbase.safelivedata.a();
        this.q = new a(this);
    }

    private final void Af() {
        Jf();
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).Qu(e(), new AnchorPreviewPresenter$innerStartLive$1(this));
    }

    private final void Df(Function0<Unit> r3) {
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        if ((r0 instanceof Activity) == true) goto L6;
        r0 = null;
    L6:
        if (r0 == null) goto L9;
        com.yy.appbase.permission.helper.e.J(r0, new c(r3, this));
        return;
    }

    private final void Ef(Function0<Unit> r3) {
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        if ((r0 instanceof Activity) == true) goto L6;
        r0 = null;
    L6:
        if (r0 == null) goto L9;
        com.yy.appbase.permission.helper.e.D(r0, new d(this, r3));
        return;
    }

    private final void Lf() {
        int r0 = ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).NN(e());
        if (r0 < 0) goto L5;
    L8:
        m.l("LoopMicModule_AnchorPreviewPresenter", "updateCurrentStatus waitingCount:" + r0, new Object[0]);
        if (vf() == false) goto L11;
        r0 = r0 + 1;
    L11:
        AnchorPreviewView r1 = this.i;
        if (r1 == null) goto L15;
        r1.K3(r0);
        return;
    L15:
        return;
    L5:
        if (Bf() == false) goto L8;
        Jf();
    }

    private final void Mf() {
        int r0 = com.yy.hiyo.voice.base.channelvoice.c.a.b().getInt("radio_mask_id", -1);
        m.l("LoopMicModule_AnchorPreviewPresenter", "useMask mask id:" + r0, new Object[0]);
        if (r0 == (-1)) goto L6;
        com.hgrouter.service.b r1 = ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.orangefilter.a.class);
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IOrangeFilterService::class.java)");
        com.yy.hiyo.videoeffect.orangefilter.a.C2430a.a((com.yy.hiyo.videoeffect.orangefilter.a) r1, r0, null, 2, null);
        return;
    }

    public static /* synthetic */ void jf(AnchorPreviewPresenter r0, Integer r1) {
        xf(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.module.radio.beauty.f kf(AnchorPreviewPresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ void lf(AnchorPreviewPresenter r0) {
        r0.wf();
    }

    public static final /* synthetic */ void mf(AnchorPreviewPresenter r0) {
        r0.zf();
    }

    private final void n1() {
        m.l("LoopMicModule_AnchorPreviewPresenter", "destroyOrangeFilter", new Object[0]);
        com.yy.hiyo.channel.cbase.module.radio.beauty.f r0 = this.l;
        if (r0 == null) goto L5;
        r0.n1();
    L5:
        this.l = null;
    }

    public static final /* synthetic */ void nf(AnchorPreviewPresenter r0) {
        r0.Af();
    }

    private final void p8(int r5) {
        m.l("LoopMicModule_AnchorPreviewPresenter", "initBeautyService", new Object[0]);
        this.m = r5;
        if (this.l != null) goto L5;
        this.l = new com.yy.hiyo.channel.cbase.module.radio.beauty.e(r5, new b(this));
        return;
    L5:
        m.l("LoopMicModule_AnchorPreviewPresenter", "initBeautyService connectOrangeFilter", new Object[0]);
        com.yy.hiyo.channel.cbase.module.radio.beauty.f r6 = this.l;
        if (r6 == null) goto L8;
        r6.b0();
    L8:
        Mf();
    }

    public static final /* synthetic */ void pf(AnchorPreviewPresenter r0, Function0 r1) {
        r0.Df(r1);
    }

    public static final /* synthetic */ void qf(AnchorPreviewPresenter r0) {
        r0.Mf();
    }

    private final com.yy.base.event.kvo.helper.a rf() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final boolean tf() {
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        if ((r0 instanceof Activity) == true) goto L6;
        r0 = null;
    L6:
        if (r0 != null) goto L8;
        return false;
    L8:
        return com.yy.appbase.permission.helper.e.z(r0);
    }

    private final boolean uf() {
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        if ((r0 instanceof Activity) == true) goto L6;
        r0 = null;
    L6:
        if (r0 != null) goto L8;
        return false;
    L8:
        return com.yy.appbase.permission.helper.e.q(r0);
    }

    private final boolean vf() {
        m1 r0 = getChannel().T2().g6().getSeatByIndex(1);
        if (r0 == null) goto L9;
        long r2 = r0.b;
        if (r2 != 0) goto L7;
        return false;
    L7:
        if (r2 == com.yy.appbase.account.b.n()) goto L12;
        return true;
    L12:
        return false;
    L9:
        return false;
    }

    private final void wf() {
        if (p1.b.a() == false) goto L5;
        return;
    L5:
        ((com.yy.hiyo.channel.cbase.module.radio.config.c) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class)).af(new com.yy.hiyo.channel.plugins.radio.lunmic.preview.a(this));
    }

    private static final void xf(AnchorPreviewPresenter r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        if (r3.intValue() >= 2) goto L6;
        r2.p8(r3.intValue());
        return;
    }

    private final void yf() {
        AnchorPreviewView r0 = this.i;
        if (r0 == null) goto L5;
        r0.C3(this, ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2());
    L5:
        rf().d(((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).W2(e()));
        wf();
        zf();
    }

    private final void zf() {
        if (this.o != null) goto L5;
        this.o = new com.yy.hiyo.channel.cbase.module.radio.mask.e(ChannelMode.RADIO_MODE);
    L5:
        com.yy.hiyo.channel.cbase.module.radio.mask.e r0 = this.o;
        if (r0 == null) goto L9;
        r0.j(ExpressionClassify.ClassifyNone.getValue());
        return;
    }

    public boolean Bf() {
        return com.yy.appbase.extension.a.a(sf().f());
    }

    public final void Cf() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        d0 r1 = (d0) r0.U(d0.class);
        if (r1 == null) goto L9;
        r1.eE(this.q);
        return;
    L9:
        return;
    }

    public void Ff() {
        if (this.j != null) goto L6;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.j = new com.yy.hiyo.channel.cbase.module.radio.beauty.b(r1, ef());
    L6:
        if (this.k != null) goto L9;
        this.k = new com.yy.hiyo.channel.cbase.module.radio.beauty.j();
    L9:
        if (this.l != null) goto L11;
        this.l = new com.yy.hiyo.channel.cbase.module.radio.beauty.e(this.m, null);
    L11:
        h r0 = this.k;
        if (r0 == null) goto L14;
        com.yy.hiyo.channel.cbase.module.radio.beauty.b r2 = this.j;
        Intrinsics.e(r2);
        r0.d(r2);
    L14:
        com.yy.hiyo.channel.cbase.module.radio.beauty.f r3 = this.l;
        if (r3 == null) goto L17;
        com.yy.hiyo.channel.cbase.module.radio.beauty.b r4 = this.j;
        Intrinsics.e(r4);
        r3.o1(r4);
    L17:
        com.yy.hiyo.channel.cbase.module.radio.beauty.b r5 = this.j;
        if (r5 == null) goto L21;
        r5.K3();
        return;
    }

    public void Gf() {
        if (this.n != null) goto L5;
        this.n = new com.yy.hiyo.channel.cbase.module.radio.mask.d(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L5:
        com.yy.hiyo.channel.cbase.module.radio.mask.d r0 = this.n;
        if (r0 == null) goto L9;
        r0.x(ef());
    L9:
        if (this.o != null) goto L11;
        this.o = new com.yy.hiyo.channel.cbase.module.radio.mask.e(ChannelMode.RADIO_MODE);
    L11:
        com.yy.hiyo.channel.cbase.module.radio.mask.e r1 = this.o;
        if (r1 == null) goto L14;
        r1.m(new e(this));
    L14:
        com.yy.hiyo.channel.cbase.module.radio.mask.e r2 = this.o;
        if (r2 == null) goto L17;
        com.yy.hiyo.channel.cbase.module.radio.mask.d r3 = this.n;
        Intrinsics.e(r3);
        r2.n(r3);
    L17:
        com.yy.hiyo.channel.cbase.module.radio.mask.e r4 = this.o;
        if (r4 == null) goto L21;
        r4.o(ExpressionClassify.ClassifyNone.getValue());
        return;
    }

    public void Hf() {
        if (uf() == true) goto L5;
    L9:
        Ef(new AnchorPreviewPresenter$startLive$1(this));
        return;
    L5:
        if (tf() == false) goto L9;
        Af();
        LoopMicReportTrack.a.n(getChannel());
    }

    public void If() {
        ((AnchorLoopMicTabPresenter) getPresenter(AnchorLoopMicTabPresenter.class)).j();
        View r0 = bf().m(R.id.loopMicPreviewPage);
        if (r0 == null) goto L6;
        ta(r0);
    L6:
        if (uf() == true) goto L8;
    L11:
        Ef(new AnchorPreviewPresenter$startPreview$2(this));
    L12:
        LoopMicReportTrack.a.p(getChannel());
        return;
    L8:
        if (tf() == false) goto L11;
        Cf();
        sf().q(Boolean.TRUE);
        goto L12
    }

    public void Jf() {
        Kf();
        sf().q(Boolean.FALSE);
    }

    public final void Kf() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        d0 r1 = (d0) r0.U(d0.class);
        if (r1 == null) goto L9;
        r1.jy(this.q);
        return;
    L9:
        return;
    }

    @NotNull
    public com.yy.hiyo.channel.base.service.j getChannel() {
        return getChannel();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        n1();
        rf().a();
        if (ff() == false) goto L7;
        AnchorPreviewView r0 = this.i;
        if (r0 == null) goto L7;
        r0.ec();
    L7:
        this.i = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Boolean> sf() {
        return this.p;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "container");
        if ((r8 instanceof YYPlaceHolderView) == false) goto L7;
        YYPlaceHolderView r9 = (YYPlaceHolderView) r8;
        Context r2 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "container.context");
        AnchorPreviewView r0 = new AnchorPreviewView(r2, null, 0, 6, null);
        r9.c(r0);
        this.i = r0;
    L5:
        yf();
    L11:
        Lf();
        return;
    L7:
        if (this.i != null) goto L11;
        if ((r8 instanceof AnchorPreviewView) == false) goto L11;
        com.yy.hiyo.channel.cbase.utils.a.a(r8.getClass());
        this.i = (AnchorPreviewView) r8;
        goto L5
    }

    @KvoMethodAnnotation(name = "kvo_waitingAnchors", sourceClass = LoopMicModuleData.class)
    public final void updateWaitList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (((com.yy.base.event.kvo.list.a) r2.o()) == null) goto L6;
        Lf();
        return;
    }
}
