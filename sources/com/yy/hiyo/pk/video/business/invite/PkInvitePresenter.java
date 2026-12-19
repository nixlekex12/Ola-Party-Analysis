package com.yy.hiyo.pk.video.business.invite;

import android.content.Context;
import android.view.View;
import androidx.annotation.Keep;
import androidx.lifecycle.u;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.ui.m;
import com.yy.hiyo.channel.pk.MatchingPanel;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.i;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.VideoPkMvpContext;
import com.yy.hiyo.pk.video.business.invite.ui.PkInvitePanel;
import com.yy.hiyo.pk.video.business.level.PkLevelSeasonSettlementDialog;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.data.entity.n;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.pksys.Explain;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@SourceDebugExtension
public final class PkInvitePresenter extends BasePkInvitePresenter implements IInviteCallback {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final String TAG = "FTPKInvitePresenter";

    @NotNull
    private String activityId;

    @NotNull
    private final j configObserver$delegate;

    @Nullable
    private PkInvitePanel invitePanel;
    private int invitePanelType;
    private boolean isFromActivityMatch;
    private boolean isMatching;

    @NotNull
    private final j mFloatNoticeListener$delegate;

    @NotNull
    private final j mOnPunishTextChangeListener$delegate;

    @Nullable
    private MatchingPanel matchingPanel;
    private int page;

    @NotNull
    private final j panelListener$delegate;

    @NotNull
    private final j pkLevelObserver$delegate;
    private int roomListPage;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Long> {
        final /* synthetic */ PkInvitePresenter a;

        b(PkInvitePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Long r3, Object[] r4) {
            a(r3.longValue(), r4);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.hiyo.pk.video.business.e.a.f(r1);
        }

        public void a(long r2, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            PkInvitePresenter.access$showMatchingView(this.a, r2);
        }
    }

    public static final class c implements l.e {
        final /* synthetic */ PkInvitePresenter a;

        c(PkInvitePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void Yd(@Nullable l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r4) {
            PkReportTrack.a.c(PkInvitePresenter.access$getCreateParam(this.a).getRoomId(), com.yy.appbase.account.b.n());
        }

        @Override // com.yy.framework.core.ui.l.e
        public void t3(@Nullable l r4) {
            PkReportTrack.a.X(PkInvitePresenter.access$getCreateParam(this.a).getRoomId(), com.yy.appbase.account.b.n());
        }

        @Override // com.yy.framework.core.ui.l.e
        public /* synthetic */ void w5() {
            m.a(this);
        }
    }

    static {
        Companion = new a(null);
    }

    public PkInvitePresenter(@NotNull final PkDataManager r2, @NotNull final VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.panelListener$delegate = k.b(new PkInvitePresenter$panelListener$2(this));
        this.activityId = "";
        this.mFloatNoticeListener$delegate = k.b(new PkInvitePresenter$mFloatNoticeListener$2(this, r3, r2));
        this.mOnPunishTextChangeListener$delegate = k.b(new PkInvitePresenter$mOnPunishTextChangeListener$2(r2, this));
        this.configObserver$delegate = k.b(new PkInvitePresenter$configObserver$2(this));
        this.pkLevelObserver$delegate = k.b(new PkInvitePresenter$pkLevelObserver$2(this));
    }

    public static /* synthetic */ void Ze(PkInvitePresenter r0, View r1) {
        showNewSeasonDialog$lambda$5(r0, r1);
    }

    public static final /* synthetic */ String access$getActivityId$p(PkInvitePresenter r0) {
        return r0.activityId;
    }

    public static final /* synthetic */ VideoPkCreateParam access$getCreateParam(PkInvitePresenter r0) {
        return r0.getCreateParam();
    }

    public static final /* synthetic */ PkInvitePanel access$getInvitePanel$p(PkInvitePresenter r0) {
        return r0.invitePanel;
    }

    public static final /* synthetic */ int access$getInvitePanelType$p(PkInvitePresenter r0) {
        return r0.invitePanelType;
    }

    public static final /* synthetic */ MatchingPanel access$getMatchingPanel$p(PkInvitePresenter r0) {
        return r0.matchingPanel;
    }

    public static final /* synthetic */ int access$getPage(PkInvitePresenter r0) {
        return r0.getPage();
    }

    public static final /* synthetic */ void access$hideMatchingView(PkInvitePresenter r0) {
        r0.hideMatchingView();
    }

    public static final /* synthetic */ boolean access$isFromActivityMatch$p(PkInvitePresenter r0) {
        return r0.isFromActivityMatch;
    }

    public static final /* synthetic */ void access$onPanelHidden(PkInvitePresenter r0) {
        r0.onPanelHidden();
    }

    public static final /* synthetic */ void access$setConfig(PkInvitePresenter r0, com.yy.hiyo.pk.video.data.entity.h r1) {
        r0.setConfig(r1);
    }

    public static final /* synthetic */ void access$setFromActivityMatch$p(PkInvitePresenter r0, boolean r1) {
        r0.isFromActivityMatch = r1;
    }

    public static final /* synthetic */ void access$showMatchingView(PkInvitePresenter r0, long r1) {
        r0.showMatchingView(r1);
    }

    public static final /* synthetic */ void access$showNewSeasonDialog(PkInvitePresenter r0, com.yy.hiyo.pk.video.data.entity.d r1) {
        r0.showNewSeasonDialog(r1);
    }

    private final u<com.yy.hiyo.pk.video.data.entity.h> getConfigObserver() {
        return (u) this.configObserver$delegate.getValue();
    }

    private final PkInvitePresenter$mFloatNoticeListener$2.a getMFloatNoticeListener() {
        return (PkInvitePresenter$mFloatNoticeListener$2.a) this.mFloatNoticeListener$delegate.getValue();
    }

    private final PkInvitePresenter$mOnPunishTextChangeListener$2.a getMOnPunishTextChangeListener() {
        return (PkInvitePresenter$mOnPunishTextChangeListener$2.a) this.mOnPunishTextChangeListener$delegate.getValue();
    }

    private final int getPage() {
        if (this.invitePanelType != 1) goto L6;
        return this.roomListPage;
    L6:
        return this.page;
    }

    private final PkInvitePresenter$panelListener$2.a getPanelListener() {
        return (PkInvitePresenter$panelListener$2.a) this.panelListener$delegate.getValue();
    }

    private final u<com.yy.hiyo.pk.video.data.entity.d> getPkLevelObserver() {
        return (u) this.pkLevelObserver$delegate.getValue();
    }

    private final void hideMatchingView() {
        this.isMatching = false;
        MatchingPanel r0 = this.matchingPanel;
        if (r0 == null) goto L5;
        r0.Y();
    L5:
        getCreateParam().getBehavior().hideMatchingView();
    }

    private final void initInvitePanel() {
        if (this.invitePanel != null) goto L5;
        Context r1 = getCreateParam().getBehavior().a().getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "createParam.behavior.getPanelLayer().context");
        PkInvitePanel r0 = new PkInvitePanel(r1, this);
        this.invitePanel = r0;
        Intrinsics.e(r0);
        r0.setListener(getPanelListener());
        PkInvitePanel r2 = this.invitePanel;
        Intrinsics.e(r2);
        r2.setOnPunishTextChangeListener(getMOnPunishTextChangeListener());
    L5:
        PkInvitePanel r3 = this.invitePanel;
        if (r3 == null) goto L8;
        r3.setFooterViewEnable(true);
    L8:
        getDataManager().q().L().q(null);
        getDataManager().q().t(getConfigObserver());
        getDataManager().q().f(getPkLevelObserver());
    }

    private final void onPanelHidden() {
        getDataManager().q().J(getConfigObserver());
        getDataManager().q().h(getPkLevelObserver());
    }

    public static /* synthetic */ void openPkDialog$default(PkInvitePresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.openPkDialog(r1);
    }

    private final void reportData(com.yy.hiyo.pk.video.data.entity.h r9) {
        StringBuilder r0 = new StringBuilder();
        List<PkUserData> r1 = r9.f();
        int r2 = 0;
        if (r1 == null) goto L15;
        int r3 = r1.size();
        Iterator<T> r4 = r1.iterator();
    L6:
        if (r4.hasNext() == false) goto L14;
        Object r5 = r4.next();
        int r6 = r2 + 1;
        if (r2 >= 0) goto L10;
        r.v();
    L10:
        r0.append(((PkUserData) r5).getUid());
        if (r2 == (r3 - 1)) goto L13;
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L13:
        r2 = r6;
        goto L6
    L14:
        r2 = r3;
    L15:
        PkReportTrack r7 = PkReportTrack.a;
        String r8 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "builder.toString()");
        r7.c0(r2, r8, r9.g());
    }

    private final void reqBatchGetStageInfo(final List<PkUserData> r5) {
        ArrayList r0 = new ArrayList(r.w(r5, 10));
        Iterator<T> r1 = r5.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(Long.valueOf(((PkUserData) r1.next()).getUid()));
        goto L4
    L6:
        getDataManager().q().G(com.yy.appbase.extensions.a.a(), r0, new C40371(r5));
    }

    private final void setConfig(com.yy.hiyo.pk.video.data.entity.h r6) {
        boolean r0 = true;
        com.yy.base.logger.m.l(TAG, "setConfig config: %s", new Object[]{r6});
        List<PkUserData> r1 = r6.f();
        if (r1 != null) goto L5;
    L11:
        com.yy.hiyo.pk.video.data.entity.d r2 = getDataManager().q().r().f();
        PkInvitePanel r3 = this.invitePanel;
        if (r3 == null) goto L14;
        r3.v0(r6, r2);
    L14:
        PkInvitePanel r4 = this.invitePanel;
        if (r4 != null) goto L17;
    L19:
        r0 = false;
    L20:
        if (r0 == true) goto L22;
        return;
    L22:
        if (r6.h() == true) goto L26;
        reportData(r6);
        return;
    L26:
        return;
    L17:
        if (r4.isShowing() != true) goto L19;
    L5:
        if (r1.size() <= 0) goto L11;
        if (r6.g() == false) goto L9;
        this.roomListPage++;
    L10:
        reqBatchGetStageInfo(r1);
        goto L11
    L9:
        this.page++;
        goto L10
    }

    private final void showMatchingView(long r13) {
        if (this.isMatching == false) goto L7;
    L4:
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.matching), 0);
        return;
    L7:
        if (this.matchingPanel != null) goto L9;
        MatchingPanel r0 = new MatchingPanel(getMvpContext().getContext(), getMFloatNoticeListener());
        this.matchingPanel = r0;
        Intrinsics.e(r0);
        r0.setListener(new c(this));
    L9:
        com.yy.appbase.floatnotice.a r1 = new com.yy.appbase.floatnotice.a(new com.yy.appbase.floatnotice.c(-1, null, 2, null), null, null, null, new com.yy.appbase.floatnotice.d(""), r13);
        r1.y(getMFloatNoticeListener());
        MatchingPanel r14 = this.matchingPanel;
        Intrinsics.e(r14);
        r14.setNoticeData(r1);
        getCreateParam().getBehavior().o0(r1);
        this.isMatching = true;
        goto L4
    }

    private final void showNewSeasonDialog(com.yy.hiyo.pk.video.data.entity.d r3) {
        new PkLevelSeasonSettlementDialog.a(getMvpContext().getContext()).o(r3).n(new f(this)).h(false).a().v();
    }

    private static final void showNewSeasonDialog$lambda$5(PkInvitePresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.showInvitePanel();
    }

    public final void checkCancelMatch() {
        if (this.isMatching == false) goto L6;
        hideMatchingView();
        getDataManager().q().s(getCreateParam().getRoomId());
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    /* JADX INFO: renamed from: getLifeCycleOwner */
    public /* bridge */ /* synthetic */ i mo770getLifeCycleOwner() {
        return com.yy.hiyo.mvp.base.d.a(this);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getPresenter(Class r1) {
        return com.yy.hiyo.mvp.base.d.b(this, r1);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e
    public /* bridge */ /* synthetic */ com.yy.hiyo.mvp.base.h getPresenterContext() {
        return com.yy.hiyo.mvp.base.d.c(this);
    }

    @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
    @NotNull
    public String getRoomId() {
        return getCreateParam().getRoomId();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return com.yy.hiyo.mvp.base.d.d(this, r1);
    }

    public final void hideInvitePanel() {
        com.yy.base.logger.m.l(TAG, "hideInvitePanel", new Object[0]);
        PkInvitePanel r0 = this.invitePanel;
        if (r0 == null) goto L6;
        getCreateParam().getBehavior().a().jc(r0, true);
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
    public void invite(@NotNull PkUserData r9, @NotNull String r10, long r11) {
        Intrinsics.checkNotNullParameter(r9, "user");
        Intrinsics.checkNotNullParameter(r10, "text");
        invitePk(r9, r10, r11);
        PkReportTrack.a.z(r9.getUid(), com.yy.appbase.account.b.n(), getCreateParam().getRoomId(), this.invitePanelType);
    }

    @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
    public boolean isCarousel() {
        return getCreateParam().getBehavior().isCarousel();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
    public void jumpToVideoPkRankListPage() {
        com.yy.hiyo.pk.video.business.e.a.h();
        hideInvitePanel();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
    public void matchReq(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "punishText");
        Intrinsics.checkNotNullParameter(r5, "activityId");
        getDataManager().q().F(getCreateParam().getRoomId(), r4, r5, new b(this));
        hideInvitePanel();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
    @NotNull
    public VideoPkMvpContext mvpContext() {
        return getMvpContext();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.BasePkInvitePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (this.isMatching == false) goto L5;
        getDataManager().q().s(getCreateParam().getRoomId());
    L5:
        MatchingPanel r0 = this.matchingPanel;
        if (r0 == null) goto L8;
        r0.destroy();
    L8:
        this.matchingPanel = null;
        hideInvitePanel();
        PkInvitePanel r1 = this.invitePanel;
        if (r1 == null) goto L12;
        r1.destroy();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.BasePkInvitePresenter
    public void onInvitedSuccess() {
        super.onInvitedSuccess();
        hideInvitePanel();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkStart(r2);
        if (this.isMatching == false) goto L6;
        this.isMatching = false;
        hideMatchingView();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPking(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPking(r2);
        this.isMatching = false;
    }

    public final void openPkDialog(final boolean r6) {
        com.yy.base.logger.m.l(TAG, "openPk", new Object[0]);
        this.page = 0;
        this.roomListPage = 0;
        com.yy.hiyo.pk.video.data.model.i r1 = getDataManager().q();
        int r2 = getPage();
        boolean r4 = true;
        if (this.invitePanelType == 1) goto L6;
        r4 = false;
    L6:
        r1.N(r2, false, r4);
        showInvitePanel();
        getDataManager().q().Q(getRoomId(), new AnonymousClass1(r6, this));
    }

    @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
    public void reqPkExplain(@NotNull Function1<? super List<Explain>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        getDataManager().q().q(getRoomId(), r3);
    }

    @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
    public void reqPkHistoryRecord(@NotNull Function2<? super com.yy.hiyo.pk.video.data.entity.i, ? super List<com.yy.hiyo.pk.video.data.entity.j>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        getDataManager().q().k(getRoomId(), r3);
    }

    @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
    public void reqPkStageRewards(@NotNull Function1<? super List<n>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        getDataManager().q().u(getRoomId(), r3);
    }

    public final void showInvitePanel() {
        boolean r0 = false;
        com.yy.base.logger.m.l(TAG, "showInvitePanel", new Object[0]);
        PkInvitePanel r1 = this.invitePanel;
        if (r1 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        return;
    L10:
        if (this.isMatching == false) goto L15;
        MatchingPanel r2 = this.matchingPanel;
        if (r2 == null) goto L15;
        Intrinsics.e(r2);
        r2.b0(getCreateParam().getBehavior().a());
        return;
    L15:
        initInvitePanel();
        getCreateParam().getBehavior().a().xc(this.invitePanel, true);
        return;
    L5:
        if (r1.isShowing() != true) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
    public void showInvitePanel(@IInviteCallback.InvitePanelType int r5) {
        if (r5 == this.invitePanelType) goto L17;
        this.invitePanelType = r5;
        boolean r0 = true;
        if (r5 == 1) goto L7;
    L8:
        if (r5 == 0) goto L10;
        return;
    L10:
        if (this.page != 0) goto L19;
    L11:
        com.yy.hiyo.pk.video.data.model.i r6 = getDataManager().q();
        int r1 = getPage();
        if (this.invitePanelType == 1) goto L15;
        r0 = false;
    L15:
        r6.N(r1, false, r0);
        return;
    L19:
        return;
    L7:
        if (this.roomListPage == 0) goto L11;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
    public void showUserCard(long r2) {
        getCreateParam().getBehavior().f(r2);
    }

    public final void startRandomMatch(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "activityId");
        com.yy.base.logger.m.l(TAG, "startRandomMatch:" + r5, new Object[0]);
        if (this.isMatching == false) goto L6;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.matching), 0);
        return;
    L6:
        this.activityId = r5;
        boolean r6 = true;
        this.isFromActivityMatch = true;
        com.yy.hiyo.pk.video.data.model.i r0 = getDataManager().q();
        int r2 = getPage();
        if (this.invitePanelType == 1) goto L10;
        r6 = false;
    L10:
        r0.N(r2, false, r6);
        initInvitePanel();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
    public void switchMatchInviteReq(boolean r5) {
        getDataManager().q().X(r5);
        if (r5 == false) goto L5;
        String r6 = "1";
    L6:
        PkReportTrack.a.o(getCreateParam().getRoomId(), com.yy.appbase.account.b.n(), r6);
        return;
    L5:
        r6 = "2";
        goto L6
    }
}
