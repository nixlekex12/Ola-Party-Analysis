package com.yy.hiyo.pk.video.handler;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.point.PkPointProxyViewModel;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.VideoPkMvpContext;
import com.yy.hiyo.pk.video.business.bottom.PkBottomPresenter;
import com.yy.hiyo.pk.video.business.follow.PkFollowPresenter;
import com.yy.hiyo.pk.video.business.invite.PkInvitePresenter;
import com.yy.hiyo.pk.video.business.level.PkLevelStageUpgradeDialog;
import com.yy.hiyo.pk.video.business.media.MediaPresenter;
import com.yy.hiyo.pk.video.business.nation.PkNationPresenter;
import com.yy.hiyo.pk.video.business.pkgift.GiftPKPresenter;
import com.yy.hiyo.pk.video.business.progress.PkProgressPresenter;
import com.yy.hiyo.pk.video.business.ranking.PkRankingPresenter;
import com.yy.hiyo.pk.video.business.region.PkRegionPresenter;
import com.yy.hiyo.pk.video.business.result.ResultPresenter;
import com.yy.hiyo.pk.video.business.search.PkSearchPresenter;
import com.yy.hiyo.pk.video.business.start.StartPkPresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.l;
import com.yy.hiyo.pk.video.data.model.h;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.show.api.pk.ConnectNotify;
import net.ihago.show.api.pk.EPhase;
import net.ihago.show.api.pk.PkInfo;
import net.ihago.show.api.pk.PkInviteNotify;
import net.ihago.show.api.pk.PkPhaseInfo;
import net.ihago.show.api.pk.RetCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@SourceDebugExtension
public final class VideoPkHandler implements com.yy.hiyo.pk.base.video.create.c, IHandlerCallback, com.yy.hiyo.pk.video.business.invite.c {

    @NotNull
    public static final a Companion = null;
    private static final int MIC_CONNECTED = 1;
    private static final int MIC_DISCONNECT = 0;
    private static final int MIC_NONE = -1;

    @NotNull
    private static final String TAG = "FTPKVH";

    @Nullable
    private Runnable audienceExitTask;

    @NotNull
    private final PkDataManager dataManager;
    private int lastConnectStatus;
    private boolean lastLandscape;
    private int lastPkPhase;

    @Nullable
    private PkLevelStageUpgradeDialog mPkLevelStageUpgradeDialog;

    @Nullable
    private VideoPkMvpContext mvpContext;
    private boolean onAudienceWatchTwoSourceVideo;

    @NotNull
    private final VideoPkCreateParam param;

    @Nullable
    private com.yy.hiyo.pk.video.business.d pkPage;

    @NotNull
    private final j videoPkInviteNotifyPresenter$delegate;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ String a;
        final /* synthetic */ VideoPkHandler b;
        final /* synthetic */ com.yy.hiyo.pk.base.video.create.bean.a c;
        final /* synthetic */ Function2<Integer, Boolean, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        b(String r1, VideoPkHandler r2, com.yy.hiyo.pk.base.video.create.bean.a r3, Function2<? super Integer, ? super Boolean, Unit> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            m.d(VideoPkHandler.TAG, "onFail exitPkReq pkId: %s, code: %d, msg: %s", new Object[]{this.a, Integer.valueOf(r3), r4});
            if (r3 == RetCode.ERR_IN_OFFICIAL_COMPETITION.getValue()) goto L11;
            VideoPkHandler.access$stopLinkMic(this.b, this.c, true);
            com.yy.hiyo.pk.base.video.create.d r6 = VideoPkHandler.access$getParam$p(this.b).getLifecycle();
            if (r6 == null) goto L10;
            String r7 = this.a;
            if (r7 != null) goto L9;
            r7 = "";
        L9:
            r6.a(r7);
        L10:
            VideoPkHandler.access$setLastPkPhase$p(this.b, EPhase.EPHASE_PK_NONE.getValue());
            VideoPkHandler.access$setLastConnectStatus$p(this.b, -1);
        L12:
            this.d.invoke(Integer.valueOf(r3), Boolean.FALSE);
            return;
        L11:
            com.yy.hiyo.pk.video.business.e.a.f(r3);
            goto L12
        }

        public void a(@Nullable Boolean r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            m.l(VideoPkHandler.TAG, "onSuccess exitPkReq pkId: %s", new Object[]{this.a});
            VideoPkHandler.access$stopLinkMic(this.b, this.c, true);
            com.yy.hiyo.pk.base.video.create.d r6 = VideoPkHandler.access$getParam$p(this.b).getLifecycle();
            if (r6 == null) goto L8;
            String r7 = this.a;
            if (r7 != null) goto L7;
            r7 = "";
        L7:
            r6.a(r7);
        L8:
            VideoPkHandler.access$setLastPkPhase$p(this.b, EPhase.EPHASE_PK_NONE.getValue());
            VideoPkHandler.access$setLastConnectStatus$p(this.b, -1);
            this.d.invoke(0, Boolean.TRUE);
        }
    }

    public static final class c implements com.yy.hiyo.pk.video.data.model.g {
        final /* synthetic */ VideoPkHandler a;
        final /* synthetic */ boolean b;

        c(VideoPkHandler r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.pk.video.data.model.g
        public void a(long r3, boolean r5) {
            if (r5 == true) goto L21;
            if (VideoPkHandler.access$getLastPkPhase$p(this.a) == EPhase.EPHASE_PK_NONE.getValue()) goto L12;
            VideoPkMvpContext r4 = VideoPkHandler.access$getMvpContext$p(this.a);
            if (r4 == null) goto L8;
            Boolean r6 = Boolean.valueOf(r4.g());
        L10:
            if (com.yy.appbase.extension.a.a(r6) == true) goto L12;
            boolean r7 = true;
        L13:
            VideoPkHandler.access$getParam$p(this.a).getMedia().a(this.b, r7);
            if (r7 == true) goto L21;
            if (VideoPkHandler.access$getOnAudienceWatchTwoSourceVideo$p(this.a) == false) goto L21;
            com.yy.hiyo.pk.base.video.create.bean.a r8 = VideoPkHandler.access$getParam$p(this.a).getMedia().j();
            if (r8 == null) goto L21;
            VideoPkHandler.access$stopLinkMic(this.a, r8, false);
            goto L21
        L8:
            r6 = null;
        L12:
            r7 = false;
        L21:
            if (this.b == true) goto L24;
            VideoPkHandler.access$getParam$p(this.a).getBehavior().d(r5);
            return;
        }
    }

    static {
        Companion = new a(null);
    }

    public VideoPkHandler(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        this.dataManager = r2;
        this.param = r3;
        this.lastPkPhase = EPhase.EPHASE_PK_NONE.getValue();
        this.lastConnectStatus = -1;
        this.videoPkInviteNotifyPresenter$delegate = k.b(new VideoPkHandler$videoPkInviteNotifyPresenter$2(this));
    }

    public static final /* synthetic */ int access$getLastPkPhase$p(VideoPkHandler r0) {
        return r0.lastPkPhase;
    }

    public static final /* synthetic */ VideoPkMvpContext access$getMvpContext$p(VideoPkHandler r0) {
        return r0.mvpContext;
    }

    public static final /* synthetic */ boolean access$getOnAudienceWatchTwoSourceVideo$p(VideoPkHandler r0) {
        return r0.onAudienceWatchTwoSourceVideo;
    }

    public static final /* synthetic */ VideoPkCreateParam access$getParam$p(VideoPkHandler r0) {
        return r0.param;
    }

    public static final /* synthetic */ void access$setLastConnectStatus$p(VideoPkHandler r0, int r1) {
        r0.lastConnectStatus = r1;
    }

    public static final /* synthetic */ void access$setLastPkPhase$p(VideoPkHandler r0, int r1) {
        r0.lastPkPhase = r1;
    }

    public static final /* synthetic */ void access$stopLinkMic(VideoPkHandler r0, com.yy.hiyo.pk.base.video.create.bean.a r1, boolean r2) {
        r0.stopLinkMic(r1, r2);
    }

    private final void bindPkLevelUpgradeData() {
        this.dataManager.q().O().q(null);
        this.dataManager.q().H(new e(this));
    }

    private static final void bindPkLevelUpgradeData$lambda$13(VideoPkHandler r8, com.yy.hiyo.pk.video.data.entity.e r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r9 != null) goto L5;
        return;
    L5:
        if (r9.e() == true) goto L10;
        r8.showPkLevelStageUpgradeDialog(r9.a(), r9.d(), r9.b(), r9.c());
        r9.f(true);
        return;
    }

    private final void checkAudiencePageVisible() {
        if (getMvpContext().g() == true) goto L6;
        m.d(TAG, "checkAudiencePageVisible is not audience", new Object[0]);
        return;
    L6:
        boolean r0 = isConnectMic();
        if (this.onAudienceWatchTwoSourceVideo == false) goto L9;
    L12:
        boolean r3 = true;
    L13:
        m.l(TAG, "checkAudiencePageVisible isConnect: %b, isLandscape: %b", new Object[]{Boolean.valueOf(r0), Boolean.valueOf(r3)});
        if (r3 == false) goto L21;
        if (r0 == false) goto L33;
        com.yy.hiyo.pk.video.business.d r1 = this.pkPage;
        if (r1 != null) goto L19;
        return;
    L19:
        if (r1.getVisibility() == 0) goto L35;
        r1.setVisibility(0);
        return;
    L35:
        return;
    L33:
        return;
    L21:
        com.yy.hiyo.pk.video.business.d r2 = this.pkPage;
        if (r2 == null) goto L25;
        r2.setVisibility(4);
    L25:
        if (r0 == true) goto L37;
        Runnable r4 = this.audienceExitTask;
        if (r4 == null) goto L31;
        if (r4 == null) goto L30;
        r4.run();
    L30:
        u.Y(r4);
    L31:
        this.audienceExitTask = null;
        return;
    L37:
        return;
    L9:
        if (this.param.getMedia().e() == true) goto L12;
        r3 = false;
        goto L13
    }

    private final void createEmptyView() {
        createPage(this.param.getBehavior().h(), this.param.getVideoViewSize().f());
    }

    private final void createPage(ViewGroup r8, com.yy.hiyo.pk.base.video.create.bean.b r9) {
        if (this.pkPage == null) goto L6;
        return;
    L6:
        if (r8.getVisibility() == 0) goto L8;
        r8.setVisibility(0);
    L8:
        Context r1 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        com.yy.hiyo.pk.video.business.d r10 = new com.yy.hiyo.pk.video.business.d(r1, null, 0, new d(this), 6, null);
        this.pkPage = r10;
        Intrinsics.e(r10);
        r10.setVisibility(4);
        r8.addView(this.pkPage);
    }

    private static final void createPage$lambda$7(VideoPkHandler r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.hiyo.pk.video.data.a r8 = r6.dataManager.o();
        String r0 = null;
        if (r8 == null) goto L9;
        h r9 = r8.b();
        if (r9 == null) goto L9;
        t<PkPhaseInfo> r10 = r9.r();
        if (r10 == null) goto L9;
        PkPhaseInfo r11 = r10.f();
    L10:
        if (r11 == null) goto L14;
        PkInfo r1 = r11.other_pk_info;
        if (r1 == null) goto L14;
        Long r2 = r1.uid;
    L16:
        if (r2 != null) goto L18;
        long r4 = 0;
    L19:
        if (r11 == null) goto L23;
        PkInfo r12 = r11.other_pk_info;
        if (r12 == null) goto L23;
        r0 = r12.room_id;
    L23:
        if (r0 != null) goto L26;
        r0 = "";
    L26:
        if (r4 > 0) goto L28;
        return;
    L28:
        if (TextUtils.isEmpty(r0) == true) goto L32;
        r6.param.getBehavior().b(r4, r0);
        return;
    L32:
        return;
    L18:
        r4 = r2.longValue();
    L14:
        r2 = null;
    L9:
        r11 = null;
        goto L10
    }

    private final void exitPkReq(com.yy.hiyo.pk.base.video.create.bean.a r5, Function2<? super Integer, ? super Boolean, Unit> r6) {
        if (getMvpContext().g() == true) goto L6;
        String r0 = this.dataManager.l();
        this.dataManager.q().w(this.param.getRoomId(), r0, new b(r0, this, r5, r6));
    L6:
        if (getMvpContext().g() == false) goto L9;
        this.lastPkPhase = EPhase.EPHASE_PK_NONE.getValue();
        this.lastConnectStatus = -1;
        r6.invoke(0, Boolean.TRUE);
        return;
    }

    public static /* synthetic */ void f(VideoPkHandler r0, com.yy.hiyo.pk.video.data.entity.e r1) {
        bindPkLevelUpgradeData$lambda$13(r0, r1);
    }

    public static /* synthetic */ void g(VideoPkHandler r0, ConnectNotify r1) {
        listenerLinkMicStatus$lambda$9(r0, r1);
    }

    private final VideoPkMvpContext getMvpContext() {
        if (this.mvpContext != null) goto L5;
        Context r1 = this.param.getBehavior().getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.mvpContext = new VideoPkMvpContext((FragmentActivity) r1, this.dataManager, this.param, this);
    L5:
        VideoPkMvpContext r0 = this.mvpContext;
        Intrinsics.e(r0);
        return r0;
    }

    private final com.yy.hiyo.pk.video.business.invite.e getVideoPkInviteNotifyPresenter() {
        return (com.yy.hiyo.pk.video.business.invite.e) this.videoPkInviteNotifyPresenter$delegate.getValue();
    }

    public static /* synthetic */ void h(VideoPkHandler r0, DialogInterface r1) {
        showPkLevelStageUpgradeDialog$lambda$15(r0, r1);
    }

    public static /* synthetic */ void i(String r0, VideoPkHandler r1, PkPhaseInfo r2) {
        listenerPhaseChange$lambda$10(r0, r1, r2);
    }

    private final PkPointProxyViewModel initPresenters() {
        VideoPkMvpContext r0 = getMvpContext();
        r0.getPresenter(StartPkPresenter.class);
        PkRankingPresenter r1 = (PkRankingPresenter) r0.getPresenter(PkRankingPresenter.class);
        r0.getPresenter(MediaPresenter.class);
        ((ResultPresenter) r0.getPresenter(ResultPresenter.class)).setOnResultAnimFinishListener(r1.getOnResultAnimFinishListener());
        r0.getPresenter(PkProgressPresenter.class);
        r0.getPresenter(PkNationPresenter.class);
        r0.getPresenter(PkBottomPresenter.class);
        r0.getPresenter(PkFollowPresenter.class);
        r0.getPresenter(PkRegionPresenter.class);
        r0.getPresenter(GiftPKPresenter.class);
        return (PkPointProxyViewModel) r0.getViewModel(PkPointProxyViewModel.class);
    }

    private final boolean isConnectMic() {
        if (this.lastConnectStatus == 1) goto L7;
        return false;
    L7:
        return true;
    }

    private final boolean isLinkMic() {
        if (this.lastPkPhase >= EPhase.EPHASE_PK_NOSTART.getValue()) goto L5;
    L7:
        return false;
    L5:
        if (this.lastPkPhase > EPhase.EPHASE_PK_PUNISH.getValue()) goto L7;
        return true;
    }

    public static /* synthetic */ void j(VideoPkHandler r0, View r1) {
        showPkLevelStageUpgradeDialog$lambda$14(r0, r1);
    }

    public static /* synthetic */ void k(VideoPkHandler r0, View r1) {
        createPage$lambda$7(r0, r1);
    }

    public static /* synthetic */ void l(VideoPkHandler r0, com.yy.hiyo.pk.base.video.create.bean.a r1, boolean r2) {
        stopLinkMic$lambda$0(r0, r1, r2);
    }

    private final void listenerLinkMicStatus() {
        m.l(TAG, "listenerLinkMicStatus clean cache", new Object[0]);
        this.dataManager.q().c().q(null);
        this.dataManager.q().c().j(getMvpContext().G2(), new com.yy.hiyo.pk.video.handler.c(this));
    }

    private static final void listenerLinkMicStatus$lambda$9(VideoPkHandler r19, ConnectNotify r20) {
        Intrinsics.checkNotNullParameter(r19, "this$0");
        if (r20 != null) goto L5;
        return;
    L5:
        Boolean r3 = r20.connected;
        Intrinsics.checkNotNullExpressionValue(r3, "notify.connected");
        boolean r4 = r3.booleanValue();
        String r5 = r20.pkID;
        Intrinsics.checkNotNullExpressionValue(r5, "notify.pkID");
        Long r6 = r20.uid;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.uid");
        long r7 = r6.longValue();
        String r8 = r20.cid;
        Intrinsics.checkNotNullExpressionValue(r8, "notify.cid");
        Long r9 = r20.otherUID;
        Intrinsics.checkNotNullExpressionValue(r9, "notify.otherUID");
        long r10 = r9.longValue();
        String r11 = r20.otherCID;
        Intrinsics.checkNotNullExpressionValue(r11, "notify.otherCID");
        String r12 = r20.trigger_cid;
        Intrinsics.checkNotNullExpressionValue(r12, "notify.trigger_cid");
        com.yy.hiyo.pk.base.video.create.bean.a r2 = new com.yy.hiyo.pk.base.video.create.bean.a(r4, r5, r7, r8, r10, r11, r12);
        boolean r13 = true;
        m.l(TAG, "listenerLinkMicStatus %s", new Object[]{r2});
        Boolean r14 = r20.connected;
        Intrinsics.checkNotNullExpressionValue(r14, "notify.connected");
        boolean r15 = r14.booleanValue();
        if (r20.connected.booleanValue() == true) goto L11;
        int r16 = r19.lastConnectStatus;
        if (r16 == 1) goto L11;
        m.l(TAG, "listenerLinkMicStatus repeat return， pkId: %s, status: %s, lastConnectStatus: %d", new Object[]{r20.pkID, r20.connected, Integer.valueOf(r16)});
        return;
    L11:
        r19.lastConnectStatus = r15 ? 1 : 0;
        Boolean r17 = r20.connected;
        Intrinsics.checkNotNullExpressionValue(r17, "notify.connected");
        if (r17.booleanValue() == false) goto L30;
        VideoPkMvpContext r18 = r19.getMvpContext();
        Long r21 = r20.uid;
        Intrinsics.checkNotNullExpressionValue(r21, "notify.uid");
        long r22 = r21.longValue();
        Long r23 = r20.otherUID;
        Intrinsics.checkNotNullExpressionValue(r23, "notify.otherUID");
        r18.i(r22, r23.longValue());
        r2.l(System.currentTimeMillis());
        r19.showPkView();
        if (TextUtils.isEmpty(r20.pkID) == true) goto L16;
        String r1 = r20.pkID;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.pkID");
        r19.listenerPhaseChange(r1);
    L28:
        r19.startLinkMic(r2);
        return;
    L16:
        PkFollowPresenter r24 = (PkFollowPresenter) r19.getMvpContext().getPresenter(PkFollowPresenter.class);
        Long r25 = r20.uid;
        Intrinsics.checkNotNullExpressionValue(r25, "notify.uid");
        long r26 = r25.longValue();
        Long r27 = r20.otherUID;
        Intrinsics.checkNotNullExpressionValue(r27, "notify.otherUID");
        long r28 = r27.longValue();
        String r110 = r20.otherCID;
        Intrinsics.checkNotNullExpressionValue(r110, "notify.otherCID");
        r24.resumeStatus(r26, r28, r110);
        long r29 = com.yy.appbase.account.b.n();
        Long r30 = r20.uid;
        if (r30 != null) goto L20;
    L21:
        long r31 = com.yy.appbase.account.b.n();
        Long r32 = r20.otherUID;
        if (r32 != null) goto L25;
    L27:
        r19.lastPkPhase = EPhase.EPHASE_PK_NOSTART.getValue();
        r19.setBottomAreaVisible(false);
        goto L28
    L25:
        if (r31 != r32.longValue()) goto L27;
    L26:
        PkBottomPresenter r33 = (PkBottomPresenter) r19.getMvpContext().getPresenter(PkBottomPresenter.class);
        Long r34 = r20.otherUID;
        Intrinsics.checkNotNullExpressionValue(r34, "notify.otherUID");
        long r35 = r34.longValue();
        String r36 = r20.otherCID;
        Intrinsics.checkNotNullExpressionValue(r36, "notify.otherCID");
        r33.resumeStatus(r35, r36);
        goto L27
    L20:
        if (r29 == r30.longValue()) goto L26;
    L30:
        if (com.yy.appbase.account.b.n() == r2.k()) goto L32;
    L34:
        r13 = false;
    L35:
        r19.stopLinkMic(r2, r13);
        return;
    L32:
        if (Intrinsics.c(r2.j(), r19.param.getRoomId()) == false) goto L34;
        goto L34
    }

    private final void listenerPhaseChange(final String r4) {
        this.dataManager.p(r4).b().r().j(getMvpContext().G2(), new com.yy.hiyo.pk.video.handler.b(r4, this));
    }

    private static final void listenerPhaseChange$lambda$10(String r11, VideoPkHandler r12, PkPhaseInfo r13) {
        Intrinsics.checkNotNullParameter(r11, "$pkId");
        Intrinsics.checkNotNullParameter(r12, "this$0");
        Long r0 = null;
        if (r13 == null) goto L5;
        Integer r1 = r13.phase;
    L6:
        if (r1 != null) goto L8;
        int r2 = EPhase.EPHASE_PK_NONE.getValue();
    L9:
        m.l(TAG, "listenerPhaseChange pkId: %s, lastPkPhase: %d, phase: %d", new Object[]{r11, Integer.valueOf(r12.lastPkPhase), Integer.valueOf(r2)});
        int r3 = r12.lastPkPhase;
        EPhase r8 = EPhase.EPHASE_PK_NOSTART;
        if (r3 != r8.getValue()) goto L14;
        if (r2 <= EPhase.EPHASE_PKING.getValue()) goto L14;
    L17:
        m.l(TAG, "listenerPhaseChange repeat return， pkId: %s, lastPkPhase: %d, phase: %d", new Object[]{r11, Integer.valueOf(r12.lastPkPhase), Integer.valueOf(r2)});
        return;
    L14:
        if (r2 == r8.getValue()) goto L20;
        if (r12.lastPkPhase > r2) goto L17;
    L20:
        if (r12.getMvpContext().h() == true) goto L43;
        if (r13 == null) goto L25;
        PkInfo r4 = r13.pk_info;
        if (r4 == null) goto L25;
        Long r5 = r4.uid;
    L27:
        if (r5 != null) goto L29;
        long r6 = 0;
    L30:
        if (r13 == null) goto L34;
        PkInfo r7 = r13.other_pk_info;
        if (r7 == null) goto L34;
        r0 = r7.uid;
    L34:
        if (r0 != null) goto L36;
        long r9 = 0;
    L38:
        if (r6 <= 0) goto L43;
        if (r9 <= 0) goto L43;
        r12.getMvpContext().i(r6, r9);
        goto L43
    L36:
        r9 = r0.longValue();
        goto L38
    L29:
        r6 = r5.longValue();
    L25:
        r5 = null;
    L43:
        if (r12.lastPkPhase == EPhase.EPHASE_PK_NONE.getValue()) goto L45;
    L47:
        r12.onPhaseChanged(r11, r12.lastPkPhase, r2);
        EPhase r14 = EPhase.EPHASE_PK_READY;
        if (r2 != r14.getValue()) goto L55;
        if (r12.lastPkPhase == r14.getValue()) goto L55;
        if (r12.getMvpContext().g() == true) goto L55;
        r12.reportStartPkConnection(r13);
    L55:
        if (r2 == r8.getValue()) goto L57;
    L61:
        r12.lastPkPhase = r2;
        return;
    L57:
        if (r12.lastPkPhase == r8.getValue()) goto L61;
        if (r12.getMvpContext().g() == true) goto L61;
        PkReportTrack.a.F();
        goto L61
    L45:
        if (r2 <= EPhase.EPHASE_PK_READY.getValue()) goto L47;
        r12.onPkResume(r11, r2);
        goto L47
    L8:
        r2 = r1.intValue();
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    private final void onPhaseChanged(String r3, int r4, int r5) {
        getMvpContext().k(r3, this.lastPkPhase, r5);
        EPhase r0 = EPhase.EPHASE_PK_READY;
        if (r5 == r0.getValue()) goto L5;
    L7:
        EPhase r1 = EPhase.EPHASE_PKING;
        if (r5 == r1.getValue()) goto L10;
    L12:
        EPhase r2 = EPhase.EPHASE_PK_SHOWRESULT;
        if (r5 == r2.getValue()) goto L15;
    L17:
        EPhase r6 = EPhase.EPHASE_PK_PUNISH;
        if (r5 == r6.getValue()) goto L20;
    L22:
        EPhase r7 = EPhase.EPHASE_PK_NOSTART;
        if (r5 == r7.getValue()) goto L25;
        return;
    L25:
        if (r4 == r7.getValue()) goto L33;
        onPkEnd(r3);
        return;
    L33:
        return;
    L20:
        if (r4 == r6.getValue()) goto L22;
        onPkPunish(r3);
        return;
    L15:
        if (r4 == r2.getValue()) goto L17;
        onPkShowResult(r3);
        return;
    L10:
        if (r4 == r1.getValue()) goto L12;
        onPking(r3);
        return;
    L5:
        if (r4 == r0.getValue()) goto L7;
        onPkStart(r3);
    }

    private final void onPkEnd(String r2) {
        getMvpContext().l(r2);
        com.yy.hiyo.pk.base.video.create.d r0 = this.param.getLifecycle();
        if (r0 == null) goto L5;
        r0.onPkEnd(r2);
    L5:
        setBottomAreaVisible(false);
    }

    private final void onPkPunish(String r2) {
        getMvpContext().m(r2);
        com.yy.hiyo.pk.base.video.create.d r0 = this.param.getLifecycle();
        if (r0 == null) goto L6;
        r0.onPkPunish(r2);
        return;
    }

    private final void onPkResume(String r2, int r3) {
        getMvpContext().r(r2, r3);
        setBottomAreaVisible(true);
    }

    private final void onPkShowResult(String r2) {
        getMvpContext().n(r2);
        com.yy.hiyo.pk.base.video.create.d r0 = this.param.getLifecycle();
        if (r0 == null) goto L6;
        r0.onPkShowResult(r2);
        return;
    }

    private final void onPkStart(String r2) {
        getMvpContext().o(r2);
        com.yy.hiyo.pk.base.video.create.d r0 = this.param.getLifecycle();
        if (r0 == null) goto L5;
        r0.onPkStart(r2);
    L5:
        setBottomAreaVisible(true);
    }

    private final void onPking(String r2) {
        getMvpContext().p(r2);
        com.yy.hiyo.pk.base.video.create.d r0 = this.param.getLifecycle();
        if (r0 == null) goto L6;
        r0.onPking(r2);
        return;
    }

    private final void removePkPage() {
        com.yy.hiyo.pk.video.business.d r0 = this.pkPage;
        if (r0 == null) goto L5;
        ViewParent r1 = r0.getParent();
    L7:
        if ((r1 instanceof ViewGroup) == false) goto L9;
        ViewGroup r2 = (ViewGroup) r1;
    L11:
        if (r2 != null) goto L13;
    L16:
        com.yy.hiyo.pk.video.business.d r3 = this.pkPage;
        if (r3 == null) goto L21;
        r3.removeAllViews();
        if (r3.getVisibility() == 8) goto L21;
        r3.setVisibility(8);
    L21:
        this.pkPage = null;
        return;
    L13:
        if (r2.getVisibility() == 8) goto L15;
        r2.setVisibility(8);
    L15:
        r2.removeAllViews();
        goto L16
    L9:
        r2 = null;
        goto L11
    L5:
        r1 = null;
        goto L7
    }

    private final void reportStartPkConnection(PkPhaseInfo r8) {
        String r0 = null;
        if (r8 == null) goto L7;
        PkInfo r1 = r8.other_pk_info;
        if (r1 == null) goto L7;
        Long r2 = r1.uid;
    L9:
        if (r2 != null) goto L11;
        long r4 = 0;
    L12:
        if (r8 == null) goto L16;
        PkInfo r3 = r8.other_pk_info;
        if (r3 == null) goto L16;
        String r5 = r3.room_id;
    L17:
        String r6 = "";
        if (r5 != null) goto L20;
        r5 = "";
    L20:
        if (r8 == null) goto L22;
        r0 = r8.punish;
    L22:
        if (r0 == null) goto L26;
        r6 = r0;
    L26:
        if (r4 <= 0) goto L29;
        PkReportTrack.a.d0(r4, r5, r6);
        return;
    L29:
        return;
    L16:
        r5 = null;
        goto L17
    L11:
        r4 = r2.longValue();
    L7:
        r2 = null;
        goto L9
    }

    private final void reqPkInfo(boolean r4) {
        this.dataManager.q().E(this.param.getRoomId(), new c(this, r4));
    }

    private final void setBottomAreaVisible(boolean r4) {
        VideoPkMvpContext r0 = this.mvpContext;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L13;
        com.yy.hiyo.pk.video.business.d r2 = this.pkPage;
        if (r2 == null) goto L14;
        r2.t3(r4);
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (r0.g() != true) goto L7;
        goto L7
    }

    private final void showPkLevelStageUpgradeDialog(String r9, long r10, long r12, List<l> r14) {
        PkLevelStageUpgradeDialog r0 = this.mPkLevelStageUpgradeDialog;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        r0.z(r9, r10, r12, r14);
        return;
    L6:
        PkLevelStageUpgradeDialog r11 = new PkLevelStageUpgradeDialog.a(getMvpContext().getContext()).n(r9, r10, r12, r14).o(new f(this)).h(false).i(new g(this)).a();
        this.mPkLevelStageUpgradeDialog = r11;
        Intrinsics.e(r11);
        r11.v();
    }

    private static final void showPkLevelStageUpgradeDialog$lambda$14(VideoPkHandler r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        VideoPkMvpContext r2 = r0.mvpContext;
        if (r2 == null) goto L5;
        Boolean r3 = Boolean.valueOf(r2.isDestroy());
    L7:
        if (com.yy.appbase.extension.a.a(r3) == false) goto L9;
        return;
    L9:
        boolean r4 = r0.isLinkMic();
        VideoPkMvpContext r5 = r0.getMvpContext();
        if (r4 == false) goto L12;
        ((PkBottomPresenter) r5.getPresenter(PkBottomPresenter.class)).showPkAwardPage();
        return;
    L12:
        ((PkInvitePresenter) r5.getPresenter(PkInvitePresenter.class)).openPkDialog(true);
        return;
    L5:
        r3 = null;
        goto L7
    }

    private static final void showPkLevelStageUpgradeDialog$lambda$15(VideoPkHandler r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.mPkLevelStageUpgradeDialog = null;
    }

    private final void showPkView() {
        createPage(this.param.getBehavior().h(), this.param.getVideoViewSize().f());
        initPresenters();
        VideoPkMvpContext r0 = getMvpContext();
        r0.E0(Lifecycle.Event.ON_CREATE);
        r0.E0(Lifecycle.Event.ON_START);
        r0.E0(Lifecycle.Event.ON_RESUME);
    }

    private final void startLinkMic(com.yy.hiyo.pk.base.video.create.bean.a r6) {
        ((MediaPresenter) getMvpContext().getPresenter(MediaPresenter.class)).startLinkMic(r6);
        if (r6.k() != com.yy.appbase.account.b.n()) goto L5;
    L7:
        com.yy.hiyo.pk.video.business.d r0 = this.pkPage;
        if (r0 != null) goto L10;
    L12:
        com.yy.hiyo.pk.base.video.create.d r1 = this.param.getLifecycle();
        if (r1 == null) goto L16;
        r1.c(r6);
        return;
    L16:
        return;
    L10:
        if (r0.getVisibility() == 0) goto L12;
        r0.setVisibility(0);
        goto L12
    L5:
        if (r6.g() == com.yy.appbase.account.b.n()) goto L7;
        checkAudiencePageVisible();
        goto L12
    }

    private final void stopLinkMic(final com.yy.hiyo.pk.base.video.create.bean.a r7, final boolean r8) {
        if (r7.k() != com.yy.appbase.account.b.n()) goto L13;
        if (Intrinsics.c(this.param.getRoomId(), r7.j()) == true) goto L13;
        ((MediaPresenter) getMvpContext().getPresenter(MediaPresenter.class)).stopLinkMic(r7, r8);
        com.yy.hiyo.pk.base.video.create.d r9 = this.param.getLifecycle();
        if (r9 == null) goto L9;
        r9.b(r7);
    L9:
        com.yy.hiyo.pk.base.video.create.d r10 = this.param.getLifecycle();
        if (r10 == null) goto L36;
    L34:
        r10.a(r7.h());
        return;
    L36:
        return;
    L13:
        if (r7.k() != com.yy.appbase.account.b.n()) goto L15;
    L29:
        ((MediaPresenter) getMvpContext().getPresenter(MediaPresenter.class)).stopLinkMic(r7, r8);
        com.yy.hiyo.pk.base.video.create.d r11 = this.param.getLifecycle();
        if (r11 == null) goto L32;
        r11.b(r7);
    L32:
        r10 = this.param.getLifecycle();
        if (r10 != null) goto L34;
        return;
    L15:
        if (r7.g() == com.yy.appbase.account.b.n()) goto L29;
        Runnable r0 = this.audienceExitTask;
        if (r0 == null) goto L19;
        u.Y(r0);
    L19:
        this.audienceExitTask = new com.yy.hiyo.pk.video.handler.a(this, r7, r8);
        if (this.onAudienceWatchTwoSourceVideo == false) goto L22;
    L25:
        Runnable r12 = this.audienceExitTask;
        if (r12 == null) goto L28;
        r12.run();
    L28:
        checkAudiencePageVisible();
        return;
    L22:
        if (this.param.getBehavior().isCarousel() == true) goto L25;
        u.X(this.audienceExitTask, 10000);
        goto L28
    }

    private static final void stopLinkMic$lambda$0(VideoPkHandler r2, com.yy.hiyo.pk.base.video.create.bean.a r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$info");
        ((MediaPresenter) r2.getMvpContext().getPresenter(MediaPresenter.class)).stopLinkMic(r3, r4);
        com.yy.hiyo.pk.base.video.create.d r5 = r2.param.getLifecycle();
        if (r5 == null) goto L5;
        r5.b(r3);
    L5:
        com.yy.hiyo.pk.base.video.create.d r6 = r2.param.getLifecycle();
        if (r6 == null) goto L9;
        r6.a(r3.h());
        return;
    }

    @Override // com.yy.hiyo.pk.base.video.create.c
    public void closePk(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r2, boolean r3, @NotNull Function2<? super Integer, ? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "info");
        Intrinsics.checkNotNullParameter(r4, "callback");
        exitPkReq(r2, r4);
        if (r3 == false) goto L6;
        PkReportTrack.a.w();
        return;
    }

    @Override // com.yy.hiyo.pk.base.video.b
    public int getMinCharm() {
        if (isPking() == true) goto L5;
        return 0;
    L5:
        com.yy.hiyo.pk.video.data.a r0 = this.dataManager.o();
        if (r0 == null) goto L15;
        h r1 = r0.b();
        if (r1 == null) goto L15;
        t<PkPhaseInfo> r2 = r1.r();
        if (r2 == null) goto L15;
        PkPhaseInfo r3 = r2.f();
        if (r3 == null) goto L15;
        Integer r4 = r3.pk_info.charm;
        Intrinsics.checkNotNullExpressionValue(r4, "it.pk_info.charm");
        int r5 = r4.intValue();
        Integer r6 = r3.other_pk_info.charm;
        Intrinsics.checkNotNullExpressionValue(r6, "it.other_pk_info.charm");
        return Math.min(r5, r6.intValue());
    L15:
        return 0;
    }

    @Override // com.yy.hiyo.pk.base.video.create.c
    @NotNull
    public int[] getOwnerSeat(boolean r3) {
        return ((PkFollowPresenter) getMvpContext().getPresenter(PkFollowPresenter.class)).getOwnerPostion(r3);
    }

    @Override // com.yy.hiyo.pk.video.business.IHandlerCallback
    @Nullable
    public com.yy.hiyo.pk.video.business.d getPage() {
        return this.pkPage;
    }

    @Override // com.yy.hiyo.pk.base.video.b
    public long getPkFinishTimesTamp() {
        return this.dataManager.k();
    }

    @Override // com.yy.hiyo.pk.base.video.b
    @NotNull
    public String getPkId() {
        String r0 = this.dataManager.l();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.c
    public boolean isPkPageVisible() {
        com.yy.hiyo.pk.video.business.d r0 = this.pkPage;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == true) goto L10;
        return false;
    L10:
        if (this.lastPkPhase != EPhase.EPHASE_PK_NOSTART.getValue()) goto L12;
    L13:
        return true;
    L12:
        if (this.lastPkPhase >= EPhase.EPHASE_PKING.getValue()) goto L13;
        return false;
    L7:
        r1 = false;
        goto L8
    }

    @Override // com.yy.hiyo.pk.base.video.b
    public boolean isPking() {
        if (this.lastPkPhase != EPhase.EPHASE_PKING.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.appbase.media.b
    public void onAudienceWatchTwoSourceVideo() {
        this.onAudienceWatchTwoSourceVideo = true;
        checkAudiencePageVisible();
    }

    @Override // com.yy.hiyo.pk.base.video.create.c
    public void onCreate() {
        createEmptyView();
        getVideoPkInviteNotifyPresenter().h(this.dataManager);
        getVideoPkInviteNotifyPresenter().j(this);
        listenerLinkMicStatus();
        reqPkInfo(false);
        this.onAudienceWatchTwoSourceVideo = this.param.getMedia().b();
        bindPkLevelUpgradeData();
    }

    @Override // com.yy.hiyo.pk.base.video.create.c
    public void onDestroy() {
        ((PkInvitePresenter) getMvpContext().getPresenter(PkInvitePresenter.class)).checkCancelMatch();
        getVideoPkInviteNotifyPresenter().f();
        this.dataManager.j();
        VideoPkMvpContext r0 = this.mvpContext;
        if (r0 == null) goto L5;
        r0.E0(Lifecycle.Event.ON_PAUSE);
        r0.E0(Lifecycle.Event.ON_STOP);
        r0.E0(Lifecycle.Event.ON_DESTROY);
    L5:
        removePkPage();
        Runnable r1 = this.audienceExitTask;
        if (r1 == null) goto L8;
        u.Y(r1);
    L8:
        this.audienceExitTask = null;
        this.mvpContext = null;
        this.lastPkPhase = EPhase.EPHASE_PK_NONE.getValue();
        this.lastConnectStatus = -1;
    }

    @Override // com.yy.appbase.media.b
    public void onVideoSizeChange(@NotNull com.yy.appbase.media.c r2, long r3, int r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "info");
        com.yy.hiyo.pk.base.video.create.c.a.a(this, r2, r3, r5, r6, r7);
        checkAudiencePageVisible();
        if (this.onAudienceWatchTwoSourceVideo == true) goto L7;
        if (r5 > r6) goto L7;
        boolean r4 = false;
    L9:
        if (r4 == this.lastLandscape) goto L12;
        this.lastLandscape = r4;
        com.yy.hiyo.pk.video.report.a.a.d((com.yy.hiyo.pk.base.video.create.bean.a) r2, r5, r6);
        return;
    L12:
        return;
    L7:
        r4 = true;
        goto L9
    }

    @Override // com.yy.appbase.media.b
    public void onVideoStart(@NotNull com.yy.appbase.media.c r2, long r3, int r5, int r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r2, "info");
        com.yy.hiyo.pk.base.video.create.c.a.b(this, r2, r3, r5, r6, r7);
        checkAudiencePageVisible();
        if (this.onAudienceWatchTwoSourceVideo == true) goto L7;
        if (r5 > r6) goto L7;
        boolean r4 = false;
    L9:
        if (r4 == this.lastLandscape) goto L12;
        this.lastLandscape = r4;
        com.yy.hiyo.pk.video.report.a.a.d((com.yy.hiyo.pk.base.video.create.bean.a) r2, r5, r6);
        return;
    L12:
        return;
    L7:
        r4 = true;
        goto L9
    }

    public void onVideoStreamClose(@NotNull com.yy.appbase.media.c r1, long r2) {
        com.yy.hiyo.pk.base.video.create.c.a.c(this, r1, r2);
    }

    @Override // com.yy.appbase.media.b
    public void onVideoStreamOpen(@NotNull com.yy.appbase.media.c r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "info");
        com.yy.hiyo.pk.base.video.create.c.a.d(this, r2, r3);
        com.yy.hiyo.pk.video.report.a.a.e((com.yy.hiyo.pk.base.video.create.bean.a) r2);
    }

    @Override // com.yy.hiyo.pk.base.video.create.c
    public void openPk() {
        PkInvitePresenter.openPkDialog$default((PkInvitePresenter) getMvpContext().getPresenter(PkInvitePresenter.class), false, 1, null);
        ((StartPkPresenter) getMvpContext().getPresenter(StartPkPresenter.class)).preloadStartSvga();
        PkReportTrack.a.y();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.c
    public void otherResponse(@NotNull PkInviteNotify r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "info");
        PkInvitePresenter r6 = (PkInvitePresenter) getMvpContext().getPresenter(PkInvitePresenter.class);
        if (r5 == false) goto L5;
        r6.hideFloatNotice();
        ((PkInvitePresenter) getMvpContext().getPresenter(PkInvitePresenter.class)).hideInvitePanel();
        ((PkSearchPresenter) getMvpContext().getPresenter(PkSearchPresenter.class)).hideFloatNotice();
        ((PkSearchPresenter) getMvpContext().getPresenter(PkSearchPresenter.class)).hidePKSearchPanel();
        return;
    L5:
        r6.removeCountdownTask();
        ((PkSearchPresenter) getMvpContext().getPresenter(PkSearchPresenter.class)).removeCountdownTask();
    }

    @Override // com.yy.appbase.media.b
    public void rejoinChannel() {
        m.l(TAG, "Video Pk onJoinSuccess rejoin", new Object[0]);
        reqPkInfo(true);
    }

    @Override // com.yy.hiyo.pk.base.video.create.c
    public void setOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r3) {
        VideoPkMvpContext r0 = this.mvpContext;
        if (r0 == null) goto L8;
        PkFollowPresenter r1 = (PkFollowPresenter) r0.getPresenter(PkFollowPresenter.class);
        if (r1 == null) goto L9;
        r1.setOnLayoutChangeListener(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.c
    public void showInvitePanel() {
        ((PkInvitePresenter) getMvpContext().getPresenter(PkInvitePresenter.class)).showInvitePanel();
    }

    @Override // com.yy.hiyo.pk.base.video.create.c
    public void startRandomMatch(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "activityId");
        ((PkInvitePresenter) getMvpContext().getPresenter(PkInvitePresenter.class)).startRandomMatch(r3);
    }
}
