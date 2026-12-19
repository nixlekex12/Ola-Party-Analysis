package com.yy.hiyo.linkmic;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.linkmic.base.e;
import com.yy.hiyo.linkmic.business.invitepanel.LinkMicPanelPresenter;
import com.yy.hiyo.linkmic.business.linker.LinkerViewModel;
import com.yy.hiyo.linkmic.business.receiveinvite.ReceiveInviteViewModel;
import com.yy.hiyo.linkmic.data.LinkMicDataManager;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import net.ihago.channel.srv.mgr.JoinMicType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class LinkMicHandler implements e {

    @NotNull
    private final LinkMicDataManager a;

    @NotNull
    private final com.yy.hiyo.linkmic.base.bean.a b;
    private int c;
    private int d;

    @NotNull
    private final j e;

    @NotNull
    private final j f;

    public LinkMicHandler(@NotNull LinkMicDataManager r2, @NotNull com.yy.hiyo.linkmic.base.bean.a r3) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        this.a = r2;
        this.b = r3;
        this.c = JoinMicStatus.JOIN_MIC_STATUS_NONE.getValue();
        this.d = JoinMicType.JOIN_MIC_TYPE_NONE.getValue();
        this.e = k.b(new LinkMicHandler$invitePanelPresenter$2(this));
        this.f = k.b(new LinkMicHandler$mvpContext$2(this));
        r2.b(r3.b()).b(n());
        q();
    }

    public static /* synthetic */ void f(LinkMicHandler r0, com.yy.hiyo.linkmic.data.entity.e r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void g(LinkMicHandler r0, com.yy.hiyo.linkmic.data.entity.b r1) {
        s(r0, r1);
    }

    public static final /* synthetic */ LinkMicDataManager h(LinkMicHandler r0) {
        return r0.a;
    }

    public static final /* synthetic */ LinkMicMvpContext i(LinkMicHandler r0) {
        return r0.n();
    }

    public static final /* synthetic */ com.yy.hiyo.linkmic.base.bean.a j(LinkMicHandler r0) {
        return r0.b;
    }

    private final void k() {
        com.yy.hiyo.linkmic.data.entity.e r0 = this.a.b(this.b.b()).c().f();
        if (r0 == null) goto L6;
        com.yy.hiyo.linkmic.base.bean.b r7 = new com.yy.hiyo.linkmic.base.bean.b(this.b.b(), r0.c(), r0.f(), JoinMicType.JAT_RADIO.getValue(), r0.d());
        m.l("FTLinkMic.LinkMicHandler", "changeRadioLinkMic:" + r7, new Object[0]);
        this.b.c().c2(r7);
        return;
    }

    private final void l() {
        com.yy.hiyo.linkmic.data.entity.e r0 = this.a.b(this.b.b()).c().f();
        if (r0 == null) goto L16;
        com.yy.hiyo.linkmic.base.bean.b r7 = new com.yy.hiyo.linkmic.base.bean.b(this.b.b(), r0.c(), r0.f(), JoinMicType.JAT_VIDEO.getValue(), r0.d());
        m.l("FTLinkMic.LinkMicHandler", "changeVideoLinkMic:" + r7, new Object[0]);
        Long r1 = r0.c();
        long r2 = 0;
        if (r1 == null) goto L7;
        long r4 = r1.longValue();
    L8:
        Long r3 = r0.f();
        if (r3 == null) goto L12;
        r2 = r3.longValue();
    L12:
        if (p(r4, r2) == false) goto L14;
        ((LinkerViewModel) n().getViewModel(LinkerViewModel.class)).uf();
    L14:
        this.b.c().c2(r7);
        return;
    L7:
        r4 = 0;
        goto L8
    }

    private final LinkMicPanelPresenter m() {
        return (LinkMicPanelPresenter) this.e.getValue();
    }

    private final LinkMicMvpContext n() {
        return (LinkMicMvpContext) this.f.getValue();
    }

    private final void o() {
        LinkMicMvpContext r0 = n();
        r0.getViewModel(LinkerViewModel.class);
        ReceiveInviteViewModel r1 = (ReceiveInviteViewModel) r0.getViewModel(ReceiveInviteViewModel.class);
    }

    private final boolean p(long r4, long r6) {
        if (r4 != com.yy.appbase.account.b.n()) goto L5;
    L7:
        return false;
    L5:
        if (r6 == com.yy.appbase.account.b.n()) goto L7;
        return true;
    }

    private final void q() {
        this.a.b(this.b.b()).c().j(n(), new a(this));
        this.a.b(this.b.b()).f().j(n(), new b(this));
    }

    private static final void r(LinkMicHandler r4, com.yy.hiyo.linkmic.data.entity.e r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 != null) goto L5;
    L15:
        m.l("FTLinkMic.LinkMicHandler", "observe LinkMicStatusData:" + r5 + " return", new Object[0]);
        return;
    L5:
        if (r4.c == r5.h()) goto L15;
        r4.d = r5.e();
        r4.c = r5.h();
        int r2 = r5.h();
        if (r2 != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L11;
        r4.t(r5);
        return;
    L11:
        if (r2 != JoinMicStatus.JOIN_MIC_STATUS_NONE.getValue()) goto L13;
        r4.u(r5);
        return;
    L13:
        m.d("FTLinkMic.LinkMicHandler", "error status，handler do nothing", new Object[0]);
    }

    private static final void s(LinkMicHandler r4, com.yy.hiyo.linkmic.data.entity.b r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 != null) goto L5;
    L15:
        m.l("FTLinkMic.LinkMicHandler", "observe ChangeJoinMicTypeData:" + r5 + " return", new Object[0]);
        return;
    L5:
        if (r4.d == r5.a()) goto L15;
        r4.d = r5.a();
        int r6 = r5.a();
        if (r6 != JoinMicType.JAT_RADIO.getValue()) goto L11;
        r4.k();
        return;
    L11:
        if (r6 != JoinMicType.JAT_VIDEO.getValue()) goto L13;
        r4.l();
        return;
    L13:
        m.d("FTLinkMic.LinkMicHandler", "error status，handler do nothing", new Object[0]);
    }

    private final void t(com.yy.hiyo.linkmic.data.entity.e r8) {
        com.yy.hiyo.linkmic.base.bean.b r6 = new com.yy.hiyo.linkmic.base.bean.b(this.b.b(), r8.c(), r8.f(), r8.e(), r8.d());
        m.l("FTLinkMic.LinkMicHandler", "startLinkMic:" + r6, new Object[0]);
        Long r0 = r8.c();
        long r1 = 0;
        if (r0 == null) goto L5;
        long r3 = r0.longValue();
    L6:
        Long r9 = r8.f();
        if (r9 == null) goto L10;
        r1 = r9.longValue();
    L10:
        if (p(r3, r1) == false) goto L12;
        ((LinkerViewModel) n().getViewModel(LinkerViewModel.class)).uf();
    L12:
        this.b.c().V9(r6);
        return;
    L5:
        r3 = 0;
        goto L6
    }

    private final void u(com.yy.hiyo.linkmic.data.entity.e r8) {
        com.yy.hiyo.linkmic.base.bean.b r6 = new com.yy.hiyo.linkmic.base.bean.b(this.b.b(), r8.c(), r8.f(), r8.e(), r8.d());
        m.l("FTLinkMic.LinkMicHandler", "stopLinkMic:" + r6, new Object[0]);
        this.b.c().R6(r6);
        long r0 = com.yy.appbase.account.b.n();
        Long r2 = r8.f();
        if (r2 != null) goto L6;
        return;
    L6:
        if (r0 == r2.longValue()) goto L8;
        return;
    L8:
        if (Intrinsics.c(r8.c(), r8.g()) == false) goto L12;
        ToastUtils.l(g.b, R.string.tips_other_stop_linkmic);
        return;
    }

    @Override // com.yy.hiyo.linkmic.base.e
    @NotNull
    public String B0() {
        return this.b.b();
    }

    @Override // com.yy.hiyo.linkmic.base.e
    public void a(boolean r2) {
        m().r(r2);
    }

    @Override // com.yy.hiyo.linkmic.base.e
    public int b() {
        return this.d;
    }

    @Override // com.yy.hiyo.linkmic.base.e
    public void c(boolean r3, int r4) {
        ((LinkerViewModel) n().getViewModel(LinkerViewModel.class)).cf(r3, r4);
    }

    @Override // com.yy.hiyo.linkmic.base.e
    public boolean d() {
        com.yy.hiyo.linkmic.data.entity.e r0 = this.a.b(this.b.b()).c().f();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L19;
        Long r2 = r0.f();
        long r3 = com.yy.appbase.account.b.n();
        if (r2 != null) goto L10;
    L11:
        Long r1 = r0.c();
        long r4 = com.yy.appbase.account.b.n();
        if (r1 != null) goto L15;
        return false;
    L15:
        if (r1.longValue() != r4) goto L20;
    L16:
        return true;
    L20:
        return false;
    L10:
        if (r2.longValue() == r3) goto L16;
    L19:
        return false;
    }

    @Override // com.yy.hiyo.linkmic.base.e
    public void e() {
        ((LinkerViewModel) n().getViewModel(LinkerViewModel.class)).uf();
    }

    @Override // com.yy.hiyo.linkmic.base.e
    public boolean isLinkMic() {
        if (this.c != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.appbase.media.b
    public void onAudienceWatchTwoSourceVideo() {
    }

    @Override // com.yy.hiyo.linkmic.base.e
    public void onCreate() {
        this.a.b(this.b.b()).d(this.b.b(), new AnonymousClass1(this));
        o();
        m().u();
    }

    @Override // com.yy.hiyo.linkmic.base.e
    public void onDestroy() {
        this.c = JoinMicStatus.JOIN_MIC_STATUS_NONE.getValue();
        this.d = JoinMicType.JOIN_MIC_TYPE_NONE.getValue();
        n().onDestroy();
        this.a.a();
        this.a.f(this.b.b());
        m().q();
    }

    @Override // com.yy.appbase.media.b
    public void onVideoSizeChange(@NotNull com.yy.appbase.media.c r1, long r2, int r4, int r5, int r6) {
        e.a.a(this, r1, r2, r4, r5, r6);
    }

    @Override // com.yy.appbase.media.b
    public void onVideoStart(@NotNull com.yy.appbase.media.c r1, long r2, int r4, int r5, boolean r6) {
        e.a.b(this, r1, r2, r4, r5, r6);
    }

    @Override // com.yy.appbase.media.b
    public void onVideoStreamOpen(@NotNull com.yy.appbase.media.c r1, long r2) {
        e.a.c(this, r1, r2);
    }

    @Override // com.yy.appbase.media.b
    public void rejoinChannel() {
        m.l("FTLinkMic.LinkMicHandler", "UserLinkMic onJoinSuccess rejoin", new Object[0]);
        com.yy.hiyo.linkmic.data.model.b.a.a(this.a.b(this.b.b()), this.b.b(), null, 2, null);
    }
}
