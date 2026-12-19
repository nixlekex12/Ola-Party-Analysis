package com.yy.hiyo.linkmic.business.linker;

import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.d1;
import com.yy.hiyo.linkmic.LinkMicMvpContext;
import com.yy.hiyo.linkmic.business.options.LinkMicOptionsViewModel;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import net.ihago.channel.srv.mgr.JoinMicType;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LinkerViewModel extends BasePresenter<LinkMicMvpContext> implements com.yy.hiyo.linkmic.business.linker.a {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> b;

    @NotNull
    private final com.yy.appbase.safelivedata.a<UserInfoKS> c;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> d;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> f;

    @Nullable
    private Runnable g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    public static final class a implements com.yy.appbase.service.callback.t {
        final /* synthetic */ LinkerViewModel a;
        final /* synthetic */ g0 b;
        final /* synthetic */ long c;

        a(LinkerViewModel r1, g0 r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            this.a.hf().n(this.b.u3(this.c));
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            UserInfoKS r3 = (UserInfoKS) kotlin.collections.r.k0(r2, 0);
            if (r3 == null) goto L6;
            this.a.hf().n(r3);
            return;
        }
    }

    public LinkerViewModel() {
        this.a = kotlin.k.b(new LinkerViewModel$isOptionsVisible$2(this));
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = new com.yy.appbase.safelivedata.a();
        this.d = new com.yy.appbase.safelivedata.a();
        this.f = new com.yy.appbase.safelivedata.a();
        this.h = kotlin.k.b(LinkerViewModel$relationService$2.INSTANCE);
        this.i = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void Xe(LinkerViewModel r0, UserInfoKS r1) {
        ff(r0, r1);
    }

    public static /* synthetic */ void Ye(LinkMicMvpContext r0, LinkerViewModel r1, com.yy.hiyo.linkmic.data.entity.b r2) {
        rf(r0, r1, r2);
    }

    public static /* synthetic */ void Ze(LinkerViewModel r0, LinkMicMvpContext r1) {
        pf(r0, r1);
    }

    public static /* synthetic */ void af(LinkerViewModel r0, com.yy.hiyo.linkmic.data.entity.e r1) {
        qf(r0, r1);
    }

    public static /* synthetic */ void bf(LinkerViewModel r0) {
        df(r0);
    }

    private static final void df(LinkerViewModel r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.hiyo.linkmic.data.entity.e r0 = r6.getMvpContext().h().c().f();
        if (r0 == null) goto L13;
        Long r1 = r0.f();
        if (r1 == null) goto L7;
        long r4 = r1.longValue();
    L9:
        if (r4 <= 0) goto L13;
        if (r0.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L13;
        r6.m786if(r0.e(), r4);
        goto L13
    L7:
        r4 = 0;
    L13:
        r6.g = null;
    }

    private final void ef(long r8) {
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        final UserInfoKS r1 = r0.u3(r8);
        Intrinsics.checkNotNullExpressionValue(r1, "service.getUserInfo(joinUid)");
        if (r1.ver <= 0) goto L5;
        com.yy.base.taskexecutor.u.W(new t(this, r1));
        return;
    L5:
        r0.EB(r8, new a(this, r0, r8));
    }

    private static final void ff(LinkerViewModel r1, UserInfoKS r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$info");
        r1.hf().n(r2);
    }

    private final com.yy.hiyo.relation.base.a gf() {
        return (com.yy.hiyo.relation.base.a) this.h.getValue();
    }

    private static final void pf(final LinkerViewModel r3, final LinkMicMvpContext r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$mvpContext");
        if (r3.isDestroyed() == false) goto L5;
        return;
    L5:
        r4.h().c().j(r4.G2(), new q(r3));
        r4.h().f().j(r4.G2(), new r(r4, r3));
    }

    private static final void qf(LinkerViewModel r5, com.yy.hiyo.linkmic.data.entity.e r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r6 != null) goto L6;
        return;
    L6:
        if (r6.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L19;
        long r2 = 0;
        if (CommonExtensionsKt.p(r6.f()) <= 0) goto L19;
        Long r0 = r6.c();
        if (r0 == null) goto L12;
        long r1 = r0.longValue();
    L13:
        Long r4 = r6.f();
        if (r4 == null) goto L17;
        r2 = r4.longValue();
    L17:
        if (r5.kf(r1, r2) == false) goto L21;
        r5.m786if(r6.e(), CommonExtensionsKt.p(r6.f()));
        return;
    L21:
        return;
    L12:
        r1 = 0;
    L19:
        r5.sf();
    }

    private static final void rf(LinkMicMvpContext r4, LinkerViewModel r5, com.yy.hiyo.linkmic.data.entity.b r6) {
        Intrinsics.checkNotNullParameter(r4, "$this_with");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r6 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.linkmic.data.entity.e r7 = r4.h().c().f();
        if (r7 == null) goto L8;
        Long r8 = r7.c();
    L9:
        long r0 = 0;
        if (r8 == null) goto L12;
        long r2 = r8.longValue();
    L13:
        Long r9 = r6.b();
        if (r9 == null) goto L17;
        r0 = r9.longValue();
    L17:
        if (r5.kf(r2, r0) == false) goto L20;
        r5.m786if(r6.a(), CommonExtensionsKt.p(r6.b()));
        return;
    L20:
        return;
    L12:
        r2 = 0;
        goto L13
    L8:
        r8 = null;
        goto L9
    }

    @Override // com.yy.hiyo.linkmic.business.linker.a
    public /* bridge */ /* synthetic */ LiveData A3() {
        return jf();
    }

    @Override // com.yy.hiyo.linkmic.business.linker.a
    public void S() {
        UserInfoKS r0 = hf().f();
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == true) goto L14;
        com.yy.hiyo.linkmic.base.b r2 = getMvpContext().k().a();
        UserInfoKS r3 = hf().f();
        if (r3 == null) goto L11;
        Long r4 = Long.valueOf(r3.uid);
    L12:
        r2.b(CommonExtensionsKt.p(r4));
        return;
    L11:
        r4 = null;
        goto L12
    L14:
        return;
    L5:
        if (com.yy.appbase.account.b.n() != r0.uid) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.hiyo.linkmic.business.linker.a
    public /* bridge */ /* synthetic */ LiveData W() {
        return mf();
    }

    @Override // com.yy.hiyo.linkmic.business.linker.a
    public /* bridge */ /* synthetic */ LiveData Y2() {
        return hf();
    }

    public void cf(boolean r6, int r7) {
        if (r6 == true) goto L13;
        com.yy.hiyo.linkmic.data.entity.e r8 = getMvpContext().h().c().f();
        if (r8 == null) goto L6;
        Long r9 = r8.f();
    L7:
        if (r9 != null) goto L9;
        return;
    L9:
        if (r9.longValue() < 0) goto L18;
        m786if(r7, r9.longValue());
        return;
    L18:
        return;
    L6:
        r9 = null;
        goto L7
    L13:
        Runnable r10 = this.g;
        if (r10 == null) goto L16;
        com.yy.base.taskexecutor.u.Y(r10);
    L16:
        this.g = new s(this);
        int r11 = d1.l("key_linkmic_delaytimer", 0);
        com.yy.base.logger.m.l("FTLinkMic.Linker", "changeLinkModeUI delay: " + r11, new Object[0]);
        com.yy.base.taskexecutor.u.X(this.g, (long) r11);
    }

    @Override // com.yy.hiyo.linkmic.business.linker.a
    @NotNull
    public LiveData<Boolean> d9() {
        return (LiveData) this.a.getValue();
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<UserInfoKS> hf() {
        return this.c;
    }

    @Override // com.yy.hiyo.linkmic.business.linker.a
    public long i0() {
        com.yy.hiyo.linkmic.data.entity.e r0 = getMvpContext().h().c().f();
        if (r0 != null) goto L5;
        return 0;
    L5:
        if (r0.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L11;
        Long r1 = r0.f();
        if (r1 != null) goto L9;
        return 0;
    L9:
        return r1.longValue();
    L11:
        return 0;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public void m786if(int r3, long r4) {
        if (r3 != JoinMicType.JAT_VIDEO.getValue()) goto L6;
        tf(true, r4);
        return;
    L6:
        if (r3 != JoinMicType.JAT_RADIO.getValue()) goto L8;
        tf(false, r4);
        return;
    L8:
        com.yy.base.logger.m.d("FTLinkMic.Linker", "error status，ui do nothing", new Object[0]);
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Boolean> jf() {
        return this.b;
    }

    public boolean kf(long r4, long r6) {
        if (r4 != com.yy.appbase.account.b.n()) goto L5;
    L8:
        return true;
    L5:
        if (r6 == com.yy.appbase.account.b.n()) goto L8;
        return false;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Boolean> lf() {
        return this.d;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Boolean> mf() {
        return this.f;
    }

    @Override // com.yy.hiyo.linkmic.business.linker.a
    public void n5(boolean r2, @NotNull YYPlaceHolderView r3) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        ((LinkMicOptionsViewModel) getViewModel(LinkMicOptionsViewModel.class)).Ye(r2, r3);
    }

    public void nf(@NotNull final LinkMicMvpContext r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.onInit(r4);
        com.yy.base.taskexecutor.u.X(new p(this, r4), 1000);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Runnable r2 = this.g;
        if (r2 == null) goto L6;
        com.yy.base.taskexecutor.u.Y(r2);
    L6:
        if (getMvpContext().l() == true) goto L29;
        return;
    L29:
        ViewGroup r3 = getMvpContext().i().b();     // Catch: Exception -> L25
        boolean r4 = true;
        if (r3 != null) goto L11;
    L16:
        ViewGroup r5 = getMvpContext().i().a();     // Catch: Exception -> L25
        if (r5 != null) goto L19;
    L27:
        com.yy.base.logger.m.d("FTLinkMic.Linker", "onDestroy Exception", new Object[0]);
        return;
    L19:
        if (r5.getChildCount() != 0) goto L22;
        r4 = false;
    L22:
        if (r4 == false) goto L27;
        r5.removeAllViews();     // Catch: Exception -> L25
        goto L27
    L11:
        if (r3.getChildCount() == 0) goto L13;
        boolean r6 = true;
    L14:
        if (r6 == false) goto L16;
        r3.removeAllViews();     // Catch: Exception -> L25
        goto L16
    L13:
        r6 = false;
    L25:
        e = move-exception;
        com.yy.base.logger.m.c("FTLinkMic.Linker", "onDestroy Exception", e, new Object[0]);
        goto L27
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        nf((LinkMicMvpContext) r1);
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void onRelationChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<RelationInfo>()");
        jf().q(Boolean.valueOf(((RelationInfo) r3).isFollow()));
    }

    public void sf() {
        com.yy.base.logger.m.l("FTLinkMic.Linker", "onLinkClose", new Object[0]);
        this.i.a();
        lf().q(Boolean.TRUE);
    }

    @Override // com.yy.hiyo.linkmic.business.linker.a
    public /* bridge */ /* synthetic */ LiveData t2() {
        return lf();
    }

    public void tf(boolean r12, long r13) {
        com.yy.base.logger.m.l("FTLinkMic.Linker", "onLinkModeChange " + r12 + ", " + r13, new Object[0]);
        if (getMvpContext().isDestroy() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.linkmic.d r0 = getMvpContext().i();
        if (r0.b() != null) goto L8;
    L23:
        com.yy.base.logger.m.l("FTLinkMic.Linker", "onLinkModeChange error videoContainer or audioContainer null", new Object[0]);
        return;
    L8:
        if (r0.a() == null) goto L23;
        if (r13 == com.yy.appbase.account.b.n()) goto L13;
        this.i.a();
        com.yy.hiyo.relation.base.a r4 = gf();
        Intrinsics.checkNotNullExpressionValue(r4, "relationService");
        com.yy.hiyo.relation.base.a.C2277a.c(r4, r13, null, null, 6, null);
        this.i.d(gf().zE(r13));
    L13:
        mf().q(Boolean.valueOf(r12));
        lf().q(Boolean.FALSE);
        if (r12 == false) goto L19;
        if (((LinkerVideoView) r0.b().findViewById(R.id.id_link_mic_video_linker_view)) != null) goto L21;
        LinkerVideoView r14 = new LinkerVideoView(getMvpContext().getContext(), null, 0, 6, null);
        r14.setId(R.id.id_link_mic_video_linker_view);
        r0.b().addView(r14, -1, -1);
        com.yy.base.logger.m.l("FTLinkMic.Linker", "add LinkerVideoView to videoContainer", new Object[0]);
        r14.setPresenter(this);
        com.yy.hiyo.linkmic.report.a.a.v(r13);
    L21:
        ef(r13);
        return;
    L19:
        if (((LinkerAudioView) r0.a().findViewById(R.id.id_link_mic_audio_linker_view)) != null) goto L21;
        LinkerAudioView r15 = new LinkerAudioView(getMvpContext().getContext(), null, 0, 6, null);
        r15.setId(R.id.id_link_mic_audio_linker_view);
        r0.a().addView(r15, -1, -1);
        com.yy.base.logger.m.l("FTLinkMic.Linker", "add LinkerAudioView to audioContainer", new Object[0]);
        r15.setPresenter(this);
        com.yy.hiyo.linkmic.report.a.a.z(r13);
        goto L21
    }

    public void uf() {
        lf().q(Boolean.TRUE);
    }

    @Override // com.yy.hiyo.linkmic.business.linker.a
    public void x0(long r10) {
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        Intrinsics.checkNotNullExpressionValue(r1, "follow$lambda$9");
        com.yy.hiyo.relation.base.a.C2277a.b(r1, r10, EPath.PATH_VIDEO.getValue(), null, null, 12, null);
    }
}
