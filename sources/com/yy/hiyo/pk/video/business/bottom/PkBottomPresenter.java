package com.yy.hiyo.pk.video.business.bottom;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Keep;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.VideoPkMvpContext;
import com.yy.hiyo.pk.video.business.invite.IInviteCallback;
import com.yy.hiyo.pk.video.business.invite.ui.PkReInviteDialog;
import com.yy.hiyo.pk.video.business.level.PkLevelSeasonSettlementDialog;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.data.entity.h;
import com.yy.hiyo.pk.video.data.entity.i;
import com.yy.hiyo.pk.video.data.entity.n;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import com.yy.hiyo.proto.r;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.pksys.Explain;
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
public final class PkBottomPresenter extends PkBasePresenter implements com.yy.hiyo.pk.video.business.bottom.a {

    @NotNull
    public static final a Companion = null;
    public static final long ONE_SECOND_TIME = 990;

    @NotNull
    public static final String TAG = "PkReInvitePresenter";

    @Nullable
    private PkBottomView bottomView;

    @Nullable
    private h config;

    @NotNull
    private final j configObserver$delegate;

    @NotNull
    private final j inviteObserver$delegate;

    @NotNull
    private String mCacheOtherCid;
    private long mCacheOtherUid;
    private long mCachePkDuration;

    @Nullable
    private String mCachePunishText;
    private long mCount;
    private long mCurCount;

    @NotNull
    private final j mDialogView$delegate;
    private int mRandomContentIndex;

    @Nullable
    private PkReInviteDialog mReInvitePanel;

    @Nullable
    private PkInviteNotify otherPkInfo;

    @NotNull
    private final j pkLevelObserver$delegate;
    private int state;

    @NotNull
    private final j timeRunnable$delegate;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private final class b implements Runnable {
        private final long a;
        final /* synthetic */ PkBottomPresenter b;

        public b(PkBottomPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = PkBottomPresenter.access$getMCurCount$p(this.b);
            boolean r3 = false;
            PkBottomPresenter r1 = this.b;
            if (r0 <= 0) goto L5;
            long r2 = PkBottomPresenter.access$getMCurCount$p(r1);
            PkBottomPresenter r5 = this.b;
            PkBottomPresenter.access$setMCurCount$p(r5, PkBottomPresenter.access$getMCurCount$p(r5) - 1);
            if (PkBottomPresenter.access$getState$p(this.b) != 3) goto L21;
            PkBottomView r6 = PkBottomPresenter.access$getBottomView$p(this.b);
            if (r6 == null) goto L28;
            long r7 = PkBottomPresenter.access$getMCurCount$p(this.b);
            if (PkBottomPresenter.access$getMCount$p(this.b) != r2) goto L18;
            boolean r9 = true;
        L19:
            PkBottomView.z3(r6, r7, false, r9, 2, null);
            goto L28
        L18:
            r9 = false;
        L28:
            u.X(this, 990);
            return;
        L21:
            if (PkBottomPresenter.access$getState$p(this.b) != 4) goto L28;
            PkBottomView r4 = PkBottomPresenter.access$getBottomView$p(this.b);
            if (r4 == null) goto L28;
            long r8 = PkBottomPresenter.access$getMCurCount$p(this.b);
            if (PkBottomPresenter.access$getMCount$p(this.b) != r2) goto L27;
            r3 = true;
        L27:
            r4.y3(r8, true, r3);
            goto L28
        L5:
            if (PkBottomPresenter.access$getBottomView$p(r1) == null) goto L8;
            m.l(PkBottomPresenter.TAG, "run end", new Object[0]);
        L8:
            if (PkBottomPresenter.access$getState$p(this.b) != 3) goto L10;
            PkReportTrack.a.N(this.a);
        L10:
            PkBottomPresenter.changeInviteState$default(this.b, 1, null, 2, null);
        }
    }

    public static final class c implements com.yy.hiyo.pk.video.data.model.f {
        final /* synthetic */ PkBottomPresenter a;

        c(PkBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.pk.video.data.model.f
        public void a(long r1, @Nullable String r3) {
            if (r.u(r1) == false) goto L5;
            PkBottomPresenter.access$removeView(this.a);
            return;
        L5:
            com.yy.hiyo.pk.video.business.e.a.f((int) r1);
        }
    }

    public static final class d implements com.yy.hiyo.pk.video.data.model.f {
        final /* synthetic */ PkBottomPresenter a;

        d(PkBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.pk.video.data.model.f
        public void a(long r2, @Nullable String r4) {
            if (r.u(r2) == false) goto L6;
            PkBottomPresenter.changeInviteState$default(this.a, 1, null, 2, null);
            return;
        }
    }

    public static final class e implements com.yy.hiyo.pk.video.data.model.e {
        final /* synthetic */ PkBottomPresenter a;

        e(PkBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.pk.video.data.model.e
        public void a(long r2, @Nullable String r4, long r5, long r7, @Nullable String r9) {
            m.l(PkBottomPresenter.TAG, "invite onResponse code: %d, msg: %s", new Object[]{Long.valueOf(r2), r4});
            int r3 = (int) r2;
            if (r3 != RetCode.ERR_Ok.getValue()) goto L5;
            PkBottomPresenter.access$setMCurCount$p(this.a, r5);
            PkBottomPresenter r6 = this.a;
            PkBottomPresenter.access$setMCount$p(r6, PkBottomPresenter.access$getMCurCount$p(r6));
            PkReportTrack.a.M(PkBottomPresenter.access$getMCacheOtherUid$p(this.a));
            PkBottomPresenter.changeInviteState$default(this.a, 3, null, 2, null);
            u.Z(PkBottomPresenter.access$getTimeRunnable(this.a));
            u.W(PkBottomPresenter.access$getTimeRunnable(this.a));
            return;
        L5:
            com.yy.hiyo.pk.video.business.e.a.f(r3);
            PkBottomPresenter.changeInviteState$default(this.a, 1, null, 2, null);
        }
    }

    public static final class f implements IInviteCallback {
        final /* synthetic */ PkBottomPresenter a;

        f(PkBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
        @NotNull
        public String getRoomId() {
            return IInviteCallback.a.a(this);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
        public void invite(@NotNull PkUserData r1, @NotNull String r2, long r3) {
            IInviteCallback.a.b(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
        public boolean isCarousel() {
            return IInviteCallback.a.c(this);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
        public void jumpToVideoPkRankListPage() {
            com.yy.hiyo.pk.video.business.e.a.h();
            this.a.hideInvitePanel();
        }

        @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
        public void matchReq(@NotNull String r1, @NotNull String r2) {
            IInviteCallback.a.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
        @NotNull
        public VideoPkMvpContext mvpContext() {
            return this.a.getMvpContext();
        }

        @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
        public void reqPkExplain(@NotNull Function1<? super List<Explain>, Unit> r3) {
            Intrinsics.checkNotNullParameter(r3, "callback");
            PkBottomPresenter.access$getDataManager(this.a).q().q(PkBottomPresenter.access$getCreateParam(this.a).getRoomId(), r3);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
        public void reqPkHistoryRecord(@NotNull Function2<? super i, ? super List<com.yy.hiyo.pk.video.data.entity.j>, Unit> r3) {
            Intrinsics.checkNotNullParameter(r3, "callback");
            PkBottomPresenter.access$getDataManager(this.a).q().k(PkBottomPresenter.access$getCreateParam(this.a).getRoomId(), r3);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
        public void reqPkStageRewards(@NotNull Function1<? super List<n>, Unit> r3) {
            Intrinsics.checkNotNullParameter(r3, "callback");
            PkBottomPresenter.access$getDataManager(this.a).q().u(PkBottomPresenter.access$getCreateParam(this.a).getRoomId(), r3);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
        public void showInvitePanel(@IInviteCallback.InvitePanelType int r1) {
            IInviteCallback.a.e(this, r1);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
        public void showUserCard(long r1) {
            IInviteCallback.a.f(this, r1);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.IInviteCallback
        public void switchMatchInviteReq(boolean r1) {
            IInviteCallback.a.g(this, r1);
        }
    }

    public static final class g implements com.yy.hiyo.pk.video.business.invite.ui.b {
        final /* synthetic */ PkBottomPresenter a;

        g(PkBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.pk.video.business.invite.ui.b
        public void A(@NotNull String r1) {
            com.yy.hiyo.pk.video.business.invite.ui.b.a.b(this, r1);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.ui.b
        public void J() {
            com.yy.hiyo.pk.video.business.invite.ui.b.a.e(this);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.ui.c
        public void M(boolean r1) {
            com.yy.hiyo.pk.video.business.invite.ui.b.a.c(this, r1);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.ui.b
        public void O() {
            this.a.hideInvitePanel();
            PkBottomPresenter r0 = this.a;
            String r1 = PkBottomPresenter.access$getMCachePunishText$p(r0);
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            PkBottomPresenter.access$sendReInviteRequest(r0, r1, PkBottomPresenter.access$getMCachePkDuration$p(this.a));
        }

        @Override // com.yy.hiyo.pk.video.business.invite.ui.b
        public void Q(@NotNull String r2, boolean r3, long r4) {
            Intrinsics.checkNotNullParameter(r2, "text");
            if (r3 == true) goto L9;
            PkBottomPresenter.access$setMCachePunishText$p(this.a, r2);
            PkBottomView r5 = PkBottomPresenter.access$getInviteView(this.a);
            if (r5 == null) goto L7;
            r5.setPunishContent(r2);
        L7:
            PkBottomPresenter.access$setMCachePkDuration$p(this.a, r4);
            return;
        }

        @Override // com.yy.hiyo.pk.video.business.invite.ui.b
        public void T0(boolean r1) {
            com.yy.hiyo.pk.video.business.invite.ui.b.a.j(this, r1);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.ui.c
        public void g() {
            com.yy.hiyo.pk.video.business.invite.ui.b.a.d(this);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.ui.b
        public void h() {
            com.yy.hiyo.pk.video.business.invite.ui.b.a.i(this);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.ui.b
        public void h1() {
            com.yy.hiyo.pk.video.business.invite.ui.b.a.k(this);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.ui.b
        public void i1() {
            com.yy.hiyo.pk.video.business.invite.ui.b.a.h(this);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.ui.b
        public void j() {
            com.yy.hiyo.pk.video.business.invite.ui.b.a.g(this);
        }

        @Override // com.yy.hiyo.pk.video.business.invite.ui.c
        public void x() {
            com.yy.hiyo.pk.video.business.invite.ui.b.a.a(this);
        }
    }

    static {
        Companion = new a(null);
    }

    public PkBottomPresenter(@NotNull final PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.config = r2.q().L().f();
        this.state = 1;
        this.mRandomContentIndex = -1;
        this.mCacheOtherCid = "";
        this.mDialogView$delegate = k.b(new PkBottomPresenter$mDialogView$2(this, r2));
        this.configObserver$delegate = k.b(new PkBottomPresenter$configObserver$2(this));
        this.pkLevelObserver$delegate = k.b(new PkBottomPresenter$pkLevelObserver$2(this));
        this.inviteObserver$delegate = k.b(new PkBottomPresenter$inviteObserver$2(this, r2));
        this.timeRunnable$delegate = k.b(new PkBottomPresenter$timeRunnable$2(r2, this));
    }

    public static /* synthetic */ void Xe(PkBottomPresenter r0, View r1) {
        showNewSeasonDialog$lambda$0(r0, r1);
    }

    public static /* synthetic */ void Ye(PkBottomPresenter r0, PkPhaseInfo r1) {
        changePunish$lambda$4(r0, r1);
    }

    public static final /* synthetic */ void access$changeInviteState(PkBottomPresenter r0, int r1, PkInviteNotify r2) {
        r0.changeInviteState(r1, r2);
    }

    public static final /* synthetic */ PkBottomView access$getBottomView$p(PkBottomPresenter r0) {
        return r0.bottomView;
    }

    public static final /* synthetic */ h access$getConfig$p(PkBottomPresenter r0) {
        return r0.config;
    }

    public static final /* synthetic */ VideoPkCreateParam access$getCreateParam(PkBottomPresenter r0) {
        return r0.getCreateParam();
    }

    public static final /* synthetic */ PkDataManager access$getDataManager(PkBottomPresenter r0) {
        return r0.getDataManager();
    }

    public static final /* synthetic */ PkBottomView access$getInviteView(PkBottomPresenter r0) {
        return r0.getInviteView();
    }

    public static final /* synthetic */ long access$getMCacheOtherUid$p(PkBottomPresenter r2) {
        return r2.mCacheOtherUid;
    }

    public static final /* synthetic */ long access$getMCachePkDuration$p(PkBottomPresenter r2) {
        return r2.mCachePkDuration;
    }

    public static final /* synthetic */ String access$getMCachePunishText$p(PkBottomPresenter r0) {
        return r0.mCachePunishText;
    }

    public static final /* synthetic */ long access$getMCount$p(PkBottomPresenter r2) {
        return r2.mCount;
    }

    public static final /* synthetic */ long access$getMCurCount$p(PkBottomPresenter r2) {
        return r2.mCurCount;
    }

    public static final /* synthetic */ PkReInviteDialog access$getMReInvitePanel$p(PkBottomPresenter r0) {
        return r0.mReInvitePanel;
    }

    public static final /* synthetic */ int access$getState$p(PkBottomPresenter r0) {
        return r0.state;
    }

    public static final /* synthetic */ b access$getTimeRunnable(PkBottomPresenter r0) {
        return r0.getTimeRunnable();
    }

    public static final /* synthetic */ String access$randomContent(PkBottomPresenter r0) {
        return r0.randomContent();
    }

    public static final /* synthetic */ void access$removeView(PkBottomPresenter r0) {
        r0.removeView();
    }

    public static final /* synthetic */ void access$resumePunishment(PkBottomPresenter r0) {
        r0.resumePunishment();
    }

    public static final /* synthetic */ void access$sendReInviteRequest(PkBottomPresenter r0, String r1, long r2) {
        r0.sendReInviteRequest(r1, r2);
    }

    public static final /* synthetic */ void access$setConfig$p(PkBottomPresenter r0, h r1) {
        r0.config = r1;
    }

    public static final /* synthetic */ void access$setInvitePanelConfig(PkBottomPresenter r0, h r1) {
        r0.setInvitePanelConfig(r1);
    }

    public static final /* synthetic */ void access$setMCachePkDuration$p(PkBottomPresenter r0, long r1) {
        r0.mCachePkDuration = r1;
    }

    public static final /* synthetic */ void access$setMCachePunishText$p(PkBottomPresenter r0, String r1) {
        r0.mCachePunishText = r1;
    }

    public static final /* synthetic */ void access$setMCount$p(PkBottomPresenter r0, long r1) {
        r0.mCount = r1;
    }

    public static final /* synthetic */ void access$setMCurCount$p(PkBottomPresenter r0, long r1) {
        r0.mCurCount = r1;
    }

    public static final /* synthetic */ void access$showNewSeasonDialog(PkBottomPresenter r0, com.yy.hiyo.pk.video.data.entity.d r1) {
        r0.showNewSeasonDialog(r1);
    }

    private final void changeInviteState(int r2, PkInviteNotify r3) {
        this.state = r2;
        PkBottomView r0 = this.bottomView;
        if (r0 == null) goto L5;
        r0.v3(r2);
    L5:
        if (r3 == null) goto L10;
        this.otherPkInfo = r3;
        PkBottomView r4 = this.bottomView;
        if (r4 == null) goto L11;
        String r5 = r3.punish_text;
        Intrinsics.checkNotNullExpressionValue(r5, "it.punish_text");
        r4.setPunishContent(r5);
        return;
    L11:
        return;
    }

    static /* synthetic */ void changeInviteState$default(PkBottomPresenter r0, int r1, PkInviteNotify r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.changeInviteState(r1, r2);
    }

    private final void changePunish(String r11) {
        PkPhaseInfo r0 = getDataManager().p(r11).b().r().f();
        if (r0 == null) goto L7;
        PkInfo r1 = r0.other_pk_info;
        if (r1 == null) goto L7;
        Long r2 = r1.uid;
    L8:
        long r3 = 0;
        if (r2 != null) goto L11;
        long r4 = 0;
    L12:
        this.mCacheOtherUid = r4;
        PkPhaseInfo r5 = getDataManager().p(r11).b().r().f();
        if (r5 == null) goto L17;
        PkInfo r6 = r5.other_pk_info;
        if (r6 == null) goto L17;
        String r7 = r6.room_id;
    L18:
        if (r7 != null) goto L20;
        r7 = "";
    L20:
        this.mCacheOtherCid = r7;
        showView();
        final PkPhaseInfo r12 = getDataManager().p(r11).b().r().f();
        if (r12 == null) goto L23;
        Long r8 = r12.count_down;
    L24:
        if (r8 == null) goto L27;
        r3 = r8.longValue();
    L27:
        this.mCurCount = r3;
        this.mCount = r3;
        u.Z(getTimeRunnable());
        u.X(getTimeRunnable(), 990);
        changeInviteState$default(this, 4, null, 2, null);
        PkBottomView r9 = this.bottomView;
        if (r9 == null) goto L30;
        PkBottomView.z3(r9, this.mCurCount, false, true, 2, null);
    L30:
        u.X(new com.yy.hiyo.pk.video.business.bottom.c(this, r12), 500);
        return;
    L23:
        r8 = null;
    L17:
        r7 = null;
        goto L18
    L11:
        r4 = r2.longValue();
    L7:
        r2 = null;
        goto L8
    }

    private static final void changePunish$lambda$4(PkBottomPresenter r1, PkPhaseInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PkBottomView r3 = r1.bottomView;
        if (r3 == null) goto L11;
        if (r2 == null) goto L6;
        String r4 = r2.punish;
    L7:
        if (r4 != null) goto L9;
        r4 = "";
    L9:
        r3.setPunishContent(r4);
        return;
    L6:
        r4 = null;
        goto L7
    }

    private final androidx.lifecycle.u<h> getConfigObserver() {
        return (androidx.lifecycle.u) this.configObserver$delegate.getValue();
    }

    private final androidx.lifecycle.u<com.yy.hiyo.pk.video.data.entity.c> getInviteObserver() {
        return (androidx.lifecycle.u) this.inviteObserver$delegate.getValue();
    }

    private final PkBottomView getInviteView() {
        if (this.bottomView != null) goto L12;
        VideoPkMvpContext r0 = getMvpContext();
        if (r0 == null) goto L9;
        Context r1 = r0.getContext();
        if (r1 == null) goto L9;
        PkBottomView r2 = new PkBottomView(r1, this);
    L10:
        this.bottomView = r2;
    L9:
        r2 = null;
    L12:
        return this.bottomView;
    }

    private final com.yy.hiyo.pk.video.business.b getMDialogView() {
        return (com.yy.hiyo.pk.video.business.b) this.mDialogView$delegate.getValue();
    }

    private final androidx.lifecycle.u<com.yy.hiyo.pk.video.data.entity.d> getPkLevelObserver() {
        return (androidx.lifecycle.u) this.pkLevelObserver$delegate.getValue();
    }

    private final b getTimeRunnable() {
        return (b) this.timeRunnable$delegate.getValue();
    }

    private final String randomContent() {
        h r0 = this.config;
        if (r0 == null) goto L12;
        int r1 = r0.d().size();
        if (r1 <= 0) goto L14;
        int r2 = this.mRandomContentIndex;
        if (r2 != (-1)) goto L9;
        int r3 = (int) (Math.random() * ((double) r1));
        this.mRandomContentIndex = r3;
    L11:
        return r0.d().get(r3);
    L9:
        r3 = r2 % r1;
        this.mRandomContentIndex = r2 + 1;
        goto L11
    L14:
        return "";
    L12:
        return "";
    }

    private final void removeView() {
        PkBottomView r0 = this.bottomView;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        getDataManager().q().S().o(getInviteObserver());
        getDataManager().q().L().o(getConfigObserver());
        getDataManager().q().r().o(getPkLevelObserver());
    }

    private final void requestConfig() {
        h r0 = this.config;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        this.mCachePkDuration = r0.b();
        return;
    L6:
        com.yy.hiyo.pk.video.data.model.i.a.b(getDataManager().q(), 0, false, false, 4, null);
    }

    private final void resumePunishment() {
        if (isDestroyed() == true) goto L15;
        PkBottomView r0 = this.bottomView;
        if (r0 == null) goto L7;
        String r1 = r0.getPunishContent();
    L9:
        if (TextUtils.isEmpty(r1) == false) goto L17;
        PkBottomView r2 = this.bottomView;
        if (r2 == null) goto L16;
        r2.setPunishContent(randomContent());
        return;
    L16:
        return;
    L17:
        return;
    L7:
        r1 = null;
        goto L9
    }

    private final void sendReInviteRequest(String r11, long r12) {
        if (TextUtils.isEmpty(r11) == false) goto L6;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tip_invite_punish_empty), 0);
        return;
    L6:
        PkReportTrack.a.I(this.mCacheOtherUid);
        getDataManager().q().M(this.mCacheOtherUid, getCreateParam().getRoomId(), r11, r12, this.mCacheOtherCid, new e(this));
    }

    private final void setInvitePanelConfig(h r3) {
        com.yy.hiyo.pk.video.data.entity.d r0 = getDataManager().q().r().f();
        PkReInviteDialog r1 = this.mReInvitePanel;
        if (r1 == null) goto L6;
        r1.P(r3, r0);
        return;
    }

    private final void showNewSeasonDialog(com.yy.hiyo.pk.video.data.entity.d r3) {
        new PkLevelSeasonSettlementDialog.a(getMvpContext().getContext()).o(r3).n(new com.yy.hiyo.pk.video.business.bottom.b(this)).h(false).a().v();
    }

    private static final void showNewSeasonDialog$lambda$0(PkBottomPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.showReInvitePanel();
    }

    private final void showReInvitePanel() {
        m.l(TAG, "showReInvitePanel", new Object[0]);
        PkReInviteDialog r1 = this.mReInvitePanel;
        boolean r2 = true;
        if (r1 != null) goto L5;
    L7:
        r2 = false;
    L8:
        if (r2 == false) goto L11;
        return;
    L11:
        if (this.mReInvitePanel != null) goto L13;
        Context r3 = getCreateParam().getBehavior().a().getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "createParam.behavior.getPanelLayer().context");
        PkReInviteDialog r4 = new PkReInviteDialog(r3, new f(this));
        this.mReInvitePanel = r4;
        Intrinsics.e(r4);
        r4.R(new g(this));
    L13:
        h r5 = getDataManager().q().L().f();
        if (r5 == null) goto L19;
        this.mCachePkDuration = r5.b();
        r5.n(false);
        if (TextUtils.isEmpty(this.mCachePunishText) == true) goto L18;
        r5.k(this.mCachePunishText);
    L18:
        setInvitePanelConfig(r5);
    L20:
        PkReInviteDialog r0 = this.mReInvitePanel;
        Intrinsics.e(r0);
        if (r0.isShowing() == true) goto L24;
        PkReInviteDialog r6 = this.mReInvitePanel;
        Intrinsics.e(r6);
        r6.show();
        return;
    L24:
        return;
    L19:
        com.yy.hiyo.pk.video.data.model.i.a.b(getDataManager().q(), 0, false, false, 4, null);
        goto L20
    L5:
        if (r1.isShowing() != true) goto L7;
        goto L7
    }

    private final void showView() {
        removeView();
        PkBottomView r0 = getInviteView();
        if (r0 == null) goto L18;
        com.yy.hiyo.pk.video.business.d r1 = getCallback().getPage();
        if (r1 == null) goto L7;
        View r2 = r1.getPkInviteContainer();
    L9:
        if ((r2 instanceof YYPlaceHolderView) == false) goto L11;
        YYPlaceHolderView r3 = (YYPlaceHolderView) r2;
    L12:
        if (r3 != null) goto L14;
    L16:
        r0.setVisibility(0);
        getDataManager().q().L().j(mo770getLifeCycleOwner(), getConfigObserver());
        getDataManager().q().S().q(null);
        getDataManager().q().S().j(mo770getLifeCycleOwner(), getInviteObserver());
        getDataManager().q().r().j(mo770getLifeCycleOwner(), getPkLevelObserver());
        return;
    L14:
        if (r3.f() == true) goto L16;
        r3.c(r0);
        goto L16
    L11:
        r3 = null;
        goto L12
    L7:
        r2 = null;
        goto L9
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    /* JADX INFO: renamed from: getLifeCycleOwner */
    public /* bridge */ /* synthetic */ com.yy.hiyo.mvp.base.i mo770getLifeCycleOwner() {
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

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return com.yy.hiyo.mvp.base.d.d(this, r1);
    }

    public final void hideInvitePanel() {
        m.l(TAG, "hideInvitePanel", new Object[0]);
        PkReInviteDialog r0 = this.mReInvitePanel;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == false) goto L9;
        r0.dismiss();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.bottom.a
    public void onAccept() {
        PkInviteNotify r0 = this.otherPkInfo;
        if (r0 == null) goto L6;
        PkReportTrack r1 = PkReportTrack.a;
        Long r2 = r0.from_uid;
        Intrinsics.checkNotNullExpressionValue(r2, "it.from_uid");
        long r3 = r2.longValue();
        String r4 = r0.punish_text;
        Intrinsics.checkNotNullExpressionValue(r4, "it.punish_text");
        r1.G(r3, r4);
        PkDataManager r5 = getDataManager();
        String r6 = r0.pk_id;
        Intrinsics.checkNotNullExpressionValue(r6, "it.pk_id");
        com.yy.hiyo.pk.video.data.model.j r7 = r5.p(r6).c();
        String r8 = getCreateParam().getRoomId();
        String r9 = r0.pk_id;
        Intrinsics.checkNotNullExpressionValue(r9, "it.pk_id");
        r7.V(r8, r9, new c(this));
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        u.Z(getTimeRunnable());
        this.otherPkInfo = null;
        hideInvitePanel();
        PkReInviteDialog r1 = this.mReInvitePanel;
        if (r1 == null) goto L5;
        r1.destroy();
    L5:
        this.mReInvitePanel = null;
    }

    @Override // com.yy.hiyo.pk.video.business.bottom.a
    public void onEdit() {
        com.yy.hiyo.pk.video.business.b r0 = getMDialogView();
        if (r0 == null) goto L10;
        PkBottomView r1 = this.bottomView;
        if (r1 == null) goto L8;
        String r2 = r1.getPunishContent();
        if (r2 == null) goto L8;
    L9:
        r0.v(r2);
    L8:
        r2 = "";
    L10:
        com.yy.hiyo.pk.video.business.b r3 = getMDialogView();
        if (r3 == null) goto L13;
        r3.show();
    L13:
        PkReportTrack.a.O();
    }

    @Override // com.yy.hiyo.pk.video.business.bottom.a
    public void onInvite(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "punishText");
        this.mCachePunishText = r3;
        showReInvitePanel();
        getDataManager().q().Q(getCreateParam().getRoomId(), new AnonymousClass1(this));
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkEnd(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "pkId");
        super.onPkEnd(r5);
        if (isAudienceUser() == false) goto L9;
        PkBottomView r6 = getInviteView();
        if (r6 == null) goto L33;
        r6.setVisibility(8);
        return;
    L33:
        return;
    L9:
        m.l(TAG, "onPkEnd pk :" + r5 + ' ', new Object[0]);
        PkPhaseInfo r0 = getDataManager().p(r5).b().r().f();
        if (r0 == null) goto L14;
        PkInfo r1 = r0.other_pk_info;
        if (r1 == null) goto L14;
        Long r2 = r1.uid;
    L15:
        if (r2 != null) goto L17;
        long r3 = 0;
    L18:
        this.mCacheOtherUid = r3;
        PkPhaseInfo r4 = getDataManager().p(r5).b().r().f();
        if (r4 == null) goto L23;
        PkInfo r7 = r4.other_pk_info;
        if (r7 == null) goto L23;
        String r8 = r7.room_id;
    L24:
        if (r8 != null) goto L26;
        r8 = "";
    L26:
        this.mCacheOtherCid = r8;
        showView();
        changeInviteState$default(this, 1, null, 2, null);
        PkPhaseInfo r9 = getDataManager().p(r5).b().r().f();
        if (r9 == null) goto L31;
        PkBottomView r10 = this.bottomView;
        if (r10 == null) goto L31;
        String r11 = r9.punish;
        Intrinsics.checkNotNullExpressionValue(r11, "it.punish");
        r10.setPunishContent(r11);
    L31:
        requestConfig();
        return;
    L23:
        r8 = null;
        goto L24
    L17:
        r3 = r2.longValue();
    L14:
        r2 = null;
        goto L15
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkPunish(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "pkId");
        super.onPkPunish(r5);
        m.l(TAG, "onPkPunish pk :" + r5 + ' ', new Object[0]);
        changePunish(r5);
        if (isAudienceUser() == false) goto L9;
        PkBottomView r6 = getInviteView();
        if (r6 == null) goto L10;
        r6.setVisibility(0);
        return;
    L10:
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkStart(r2);
        PkBottomView r3 = getInviteView();
        if (r3 == null) goto L7;
        r3.setVisibility(8);
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.bottom.a
    public void onRefuse() {
        PkInviteNotify r0 = this.otherPkInfo;
        if (r0 == null) goto L11;
        PkReportTrack r1 = PkReportTrack.a;
        Long r2 = r0.from_uid;
        Intrinsics.checkNotNullExpressionValue(r2, "it.from_uid");
        r1.L(r2.longValue());
        Integer r3 = r0.operation;
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.intValue() != 1) goto L12;
        PkDataManager r4 = getDataManager();
        String r5 = r0.pk_id;
        Intrinsics.checkNotNullExpressionValue(r5, "it.pk_id");
        com.yy.hiyo.pk.video.data.model.j r6 = r4.p(r5).c();
        String r7 = r0.pk_id;
        Intrinsics.checkNotNullExpressionValue(r7, "it.pk_id");
        r6.Y(r7, new d(this));
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onResume(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onResume(r2, r3);
        if (r3 != EPhase.EPHASE_PK_PUNISH.getValue()) goto L11;
        changePunish(r2);
        if (isAudienceUser() == false) goto L12;
        PkBottomView r4 = getInviteView();
        if (r4 == null) goto L13;
        r4.setVisibility(0);
        return;
    L13:
        return;
    L12:
        return;
    }

    public final void punishMarginEnd(int r2) {
        PkBottomView r0 = this.bottomView;
        if (r0 == null) goto L6;
        r0.w3(r2);
        return;
    }

    public final void resumeStatus(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "otherCid");
        this.mCacheOtherUid = r2;
        this.mCacheOtherCid = r4;
        showView();
        changeInviteState$default(this, 1, null, 2, null);
        requestConfig();
    }

    public final void showPkAwardPage() {
        showReInvitePanel();
        getDataManager().q().Q(getCreateParam().getRoomId(), new C40351(this));
    }
}
