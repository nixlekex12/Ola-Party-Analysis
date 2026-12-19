package com.yy.hiyo.channel.plugins.radio.lunmic.bottom;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.n;
import com.live.party.R;
import com.yy.appbase.data.o;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.LoopMicPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs.AnchorLoopMicQueueTab;
import com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs.r;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.LoopMicModuleData;
import com.yy.hiyo.channel.plugins.radio.lunmic.preview.AnchorPreviewPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.utils.LoopMicReportTrack;
import com.yy.hiyo.channel.plugins.radio.lunmic.video.LoopMicVideoPresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AnchorLoopMicTabPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e, f {

    @NotNull
    public static final a p = null;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.lunmic.bottom.a h;

    @NotNull
    private final List<o> i;

    @NotNull
    private final j j;
    private int k;

    @Nullable
    private r l;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Integer> m;

    @NotNull
    private final com.yy.appbase.safelivedata.a<com.yy.hiyo.channel.plugins.radio.lunmic.data.b> n;
    private boolean o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.e {
        final /* synthetic */ String a;
        final /* synthetic */ AnchorLoopMicTabPresenter b;

        b(String r1, AnchorLoopMicTabPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.e
        @NotNull
        public View a(@NotNull ViewGroup r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "container");
            if (Intrinsics.c(this.a, "1") == false) goto L6;
            return AnchorLoopMicTabPresenter.jf(this.b);
        L6:
            return AnchorLoopMicTabPresenter.kf(this.b);
        }
    }

    public static final class c extends l.f {
        c() {
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r1, boolean r2) {
            super.N8(r1, r2);
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void Yd(@Nullable l r1, boolean r2) {
            super.Yd(r1, r2);
        }
    }

    static {
        p = new a(null);
    }

    public AnchorLoopMicTabPresenter() {
        this.i = new ArrayList();
        this.j = k.b(new AnchorLoopMicTabPresenter$mBinder$2(this));
        this.k = 3;
        this.m = new com.yy.appbase.safelivedata.a();
        this.n = new com.yy.appbase.safelivedata.a();
    }

    private final void Cf() {
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).eK(e(), new AnchorLoopMicTabPresenter$reqCheckPermission$1(this));
    }

    private final void Df() {
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).xF(e(), true, new AnchorLoopMicTabPresenter$reqWaitingList$1(this));
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs.d jf(AnchorLoopMicTabPresenter r0) {
        return r0.tf();
    }

    public static final /* synthetic */ AnchorLoopMicQueueTab kf(AnchorLoopMicTabPresenter r0) {
        return r0.uf();
    }

    public static final /* synthetic */ int lf(AnchorLoopMicTabPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ boolean mf(AnchorLoopMicTabPresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ boolean nf(AnchorLoopMicTabPresenter r0, List r1) {
        return r0.zf(r1);
    }

    public static final /* synthetic */ void pf(AnchorLoopMicTabPresenter r0) {
        r0.Cf();
    }

    public static final /* synthetic */ void qf(AnchorLoopMicTabPresenter r0, int r1) {
        r0.k = r1;
    }

    private final o rf(String r2, String r3) {
        return new o.a().c(r3).b(r2).d(new b(r2, this)).a();
    }

    private final void sf() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(ILoopMicService::class.java)");
        com.yy.hiyo.channel.plugins.radio.lunmic.service.c.a.a((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) r0, e(), null, 2, null);
    }

    private final com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs.d tf() {
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        BasePresenter r2 = getPresenter(NoticePresenter.class);
        Intrinsics.checkNotNullExpressionValue(r2, "getPresenter(NoticePresenter::class.java)");
        com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs.d r0 = new com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs.d(r1, (NoticePresenter) r2, getChannel().t3().O(com.yy.appbase.account.b.n()), this);
        this.l = r0;
        return r0;
    }

    private final AnchorLoopMicQueueTab uf() {
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        com.yy.hiyo.mvp.base.e r2 = getPresenter(AnchorLoopMicTabPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r2, "getPresenter(AnchorLoopM…TabPresenter::class.java)");
        return new AnchorLoopMicQueueTab(r1, (e) r2);
    }

    private final com.yy.base.event.kvo.helper.a xf() {
        return (com.yy.base.event.kvo.helper.a) this.j.getValue();
    }

    private final boolean zf(List<com.yy.hiyo.channel.plugins.radio.lunmic.data.c> r6) {
        if (r6 == null) goto L13;
        Iterator<T> r7 = r6.iterator();
    L5:
        if (r7.hasNext() == false) goto L21;
        Long r0 = ((com.yy.hiyo.channel.plugins.radio.lunmic.data.c) r7.next()).b().uid;
        long r1 = com.yy.appbase.account.b.n();
        if (r0 == null) goto L5;
        if (r0.longValue() != r1) goto L5;
        return true;
    L21:
        return false;
    L13:
        return false;
    }

    public final void Af() {
        boolean r0 = yf();
        if (this.h != null) goto L11;
        this.i.clear();
        if (r0 == false) goto L7;
        List<o> r1 = this.i;
        String r2 = x0.k(R.string.radio_room_loop_mic_queue);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.radio_room_loop_mic_queue)");
        r1.add(rf("2", r2));
    L7:
        FragmentActivity r3 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        com.yy.hiyo.channel.plugins.radio.lunmic.bottom.a r4 = new com.yy.hiyo.channel.plugins.radio.lunmic.bottom.a(r3, true, new AnchorLoopMicTabPresenter$openLoopMicPanel$1(this));
        this.h = r4;
        r4.setListener(new c());
        com.yy.hiyo.channel.plugins.radio.lunmic.bottom.a r5 = this.h;
        if (r5 == null) goto L11;
        r5.setPageEntityList(this.i);
    L11:
        if (this.i.size() <= 1) goto L15;
        com.yy.hiyo.channel.plugins.radio.lunmic.bottom.a r6 = this.h;
        if (r6 == null) goto L15;
        r6.setCurrentTab(1);
    L15:
        ef().getPanelLayer().xc(this.h, true);
        r r7 = this.l;
        if (r7 == null) goto L18;
        r7.onShow();
    L18:
        Bf();
        LoopMicReportTrack.a.x(getChannel());
    }

    public void Bf() {
        if (yf() == true) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.plugins.radio.lunmic.bottom.a r0 = this.h;
        if (r0 == null) goto L8;
        Boolean r1 = Boolean.valueOf(r0.isShowing());
    L10:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L12;
        Df();
        return;
    L12:
        com.hgrouter.service.b r2 = ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class);
        Intrinsics.checkNotNullExpressionValue(r2, "getService(ILoopMicService::class.java)");
        com.yy.hiyo.channel.plugins.radio.lunmic.service.c.a.b((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) r2, e(), false, null, 6, null);
        return;
    L8:
        r1 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e
    public void E2() {
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).lk(e(), false, AnchorLoopMicTabPresenter$addQueue$1.INSTANCE);
        LoopMicReportTrack.a.B(getChannel());
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e
    public void K9() {
        ((AnchorPreviewPresenter) getPresenter(AnchorPreviewPresenter.class)).If();
        LoopMicReportTrack.a.z(getChannel());
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e
    public void L8(long r4) {
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).Zg(r4, e(), AnchorLoopMicTabPresenter$removeAnchor$1.INSTANCE);
        LoopMicReportTrack.a.A(getChannel());
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e
    public /* bridge */ /* synthetic */ LiveData V6() {
        return wf();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e
    public boolean e0() {
        if (isDestroyed() == false) goto L7;
        return false;
    L7:
        return getChannel().t3().O(com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e
    public /* bridge */ /* synthetic */ LiveData e8() {
        return vf();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e
    public void f5(@NotNull List<Long> r4) {
        Intrinsics.checkNotNullParameter(r4, "uids");
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).lE(r4, e(), AnchorLoopMicTabPresenter$realignQueue$1.INSTANCE);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e
    @NotNull
    public com.yy.hiyo.channel.base.service.j getChannel() {
        return getChannel();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e
    public /* bridge */ /* synthetic */ n getLifeCycleOwner() {
        return mo770getLifeCycleOwner();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    @NotNull
    /* JADX INFO: renamed from: getLifeCycleOwner, reason: collision with other method in class */
    public i mo770getLifeCycleOwner() {
        i r0 = super.mo770getLifeCycleOwner();
        Intrinsics.checkNotNullExpressionValue(r0, "super.getLifeCycleOwner()");
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        this.o = ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).W2(e()).isHasPermission();
        xf().d(((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).W2(e()));
        Cf();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.f
    public void j() {
        com.yy.hiyo.channel.plugins.radio.lunmic.bottom.a r0 = this.h;
        if (r0 == null) goto L5;
        ef().getPanelLayer().jc(r0, true);
    L5:
        r r1 = this.l;
        if (r1 == null) goto L9;
        r1.onHide();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.k = 0;
        xf().a();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e
    public void r2() {
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).pD(e(), new AnchorLoopMicTabPresenter$quitQueue$1(this));
        LoopMicReportTrack.a.C(getChannel());
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e
    public void stopLive() {
        ((LoopMicVideoPresenter) getPresenter(LoopMicVideoPresenter.class)).Af(com.yy.appbase.account.b.n());
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).ww(e(), new AnonymousClass1(this));
        j();
        ((LoopMicPresenter) getPresenter(LoopMicPresenter.class)).kg();
        LoopMicReportTrack.a.m(getChannel());
    }

    @KvoMethodAnnotation(name = "kvo_isHasPermission", sourceClass = LoopMicModuleData.class)
    public final void updateAnchorPermission(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (Intrinsics.c(Boolean.valueOf(this.o), r3) == false) goto L7;
    L12:
        this.o = r3.booleanValue();
        return;
    L7:
        if (r3.booleanValue() == false) goto L10;
        sf();
    L10:
        if (this.h == null) goto L12;
        j();
        this.h = null;
        goto L12
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Integer> vf() {
        return this.m;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<com.yy.hiyo.channel.plugins.radio.lunmic.data.b> wf() {
        return this.n;
    }

    public boolean yf() {
        if (this.o == false) goto L5;
    L8:
        return true;
    L5:
        if (e0() == true) goto L8;
        return false;
    }
}
