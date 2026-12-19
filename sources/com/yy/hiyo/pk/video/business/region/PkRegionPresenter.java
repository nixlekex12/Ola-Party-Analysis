package com.yy.hiyo.pk.video.business.region;

import android.graphics.LightingColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.t;
import biz.ActivityEntry;
import biz.ResType;
import biz.VerRange;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.dd;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.channel.base.widget.ScanAnimLayout;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.bottom.PkBottomPresenter;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import com.yy.webservice.WebEnvSettings;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import net.ihago.show.api.pk.ActionType;
import net.ihago.show.api.pk.EPhase;
import net.ihago.show.api.pk.PkPhaseInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@SourceDebugExtension
public final class PkRegionPresenter extends PkBasePresenter {

    @NotNull
    public static final a Companion = null;
    private static final long PUNISH_TEXT_DURATION = 5000;

    @NotNull
    private static final String TAG = "FTPK_Region";
    private long curTime;
    private int giftGuideType;
    private boolean isShowing;

    @Nullable
    private ScanAnimLayout joinBtnAnimLayout;

    @NotNull
    private final j mDataObserver$delegate;

    @NotNull
    private final Runnable mHidePunishTextRunnable;

    @Nullable
    private String mJumpUrl;

    @Nullable
    private RecycleImageView mPNGRegionActivityIv;

    @Nullable
    private YYTextView mPunishTv;

    @Nullable
    private View mRegionActivityLy;

    @Nullable
    private SVGAImageView mSVGARegionActivityIv;

    @NotNull
    private final Runnable mTimer;

    @Nullable
    private YYTextView sendGiftTv;

    @Nullable
    private YYTextView timesTv;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Runnable {
        final /* synthetic */ PkRegionPresenter a;

        b(PkRegionPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = PkRegionPresenter.access$getCurTime$p(this.a);
            PkRegionPresenter r1 = this.a;
            if (r0 <= 0) goto L9;
            PkRegionPresenter.access$setCurTime$p(r1, PkRegionPresenter.access$getCurTime$p(r1) - 1);
            YYTextView r2 = PkRegionPresenter.access$getTimesTv$p(this.a);
            if (r2 == null) goto L8;
            r2.setText(String.valueOf(PkRegionPresenter.access$getCurTime$p(this.a)));
        L8:
            u.X(this, 1000);
            return;
        L9:
            ScanAnimLayout r3 = PkRegionPresenter.access$getJoinBtnAnimLayout$p(r1);
            if (r3 == null) goto L15;
            r3.setVisibility(8);
            return;
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ PkRegionPresenter a;
        final /* synthetic */ int b;
        final /* synthetic */ long c;

        c(PkRegionPresenter r1, int r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L10;
            PkRegionPresenter.access$setGiftGuideType$p(this.a, this.b);
            YYTextView r5 = PkRegionPresenter.access$getSendGiftTv$p(this.a);
            if (r5 == null) goto L8;
            r5.setText(x0.k(R.string.tip_pkgift_freeze_send_gift));
        L8:
            PkRegionPresenter.access$updateBtnJoin(this.a, this.c);
            return;
        }
    }

    static {
        Companion = new a(null);
    }

    public PkRegionPresenter(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.giftGuideType = ActionType.ACTION_TYPE_NONE.getValue();
        this.mDataObserver$delegate = k.b(new PkRegionPresenter$mDataObserver$2(this));
        this.mHidePunishTextRunnable = new com.yy.hiyo.pk.video.business.region.b(this);
        this.curTime = 4;
        this.mTimer = new b(this);
    }

    public static /* synthetic */ void Xe(PkRegionPresenter r0, View r1) {
        createView$lambda$5$lambda$4(r0, r1);
    }

    public static /* synthetic */ void Ye(PkRegionPresenter r0) {
        showPunishText$lambda$8(r0);
    }

    public static /* synthetic */ void Ze(PkRegionPresenter r0) {
        onPkPunish$lambda$0(r0);
    }

    public static final /* synthetic */ long access$getCurTime$p(PkRegionPresenter r2) {
        return r2.curTime;
    }

    public static final /* synthetic */ ScanAnimLayout access$getJoinBtnAnimLayout$p(PkRegionPresenter r0) {
        return r0.joinBtnAnimLayout;
    }

    public static final /* synthetic */ YYTextView access$getSendGiftTv$p(PkRegionPresenter r0) {
        return r0.sendGiftTv;
    }

    public static final /* synthetic */ YYTextView access$getTimesTv$p(PkRegionPresenter r0) {
        return r0.timesTv;
    }

    public static final /* synthetic */ boolean access$isShowing$p(PkRegionPresenter r0) {
        return r0.isShowing;
    }

    public static final /* synthetic */ void access$setCurTime$p(PkRegionPresenter r0, long r1) {
        r0.curTime = r1;
    }

    public static final /* synthetic */ void access$setGiftGuideType$p(PkRegionPresenter r0, int r1) {
        r0.giftGuideType = r1;
    }

    public static final /* synthetic */ void access$showActivity(PkRegionPresenter r0, ActivityEntry r1) {
        r0.showActivity(r1);
    }

    public static final /* synthetic */ void access$updateBtnJoin(PkRegionPresenter r0, long r1) {
        r0.updateBtnJoin(r1);
    }

    private final void addActivityDataObserver() {
        getDataManager().q().T(getMDataObserver());
    }

    public static /* synthetic */ void af(PkRegionPresenter r0) {
        mHidePunishTextRunnable$lambda$9(r0);
    }

    public static /* synthetic */ void bf(PkRegionPresenter r0, View r1) {
        createView$lambda$1(r0, r1);
    }

    public static /* synthetic */ void cf(PkRegionPresenter r0, View r1) {
        createView$lambda$2(r0, r1);
    }

    private final void createView() {
        if (hideView() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.pk.video.business.d r0 = getCallback().getPage();
        Intrinsics.e(r0);
        this.mRegionActivityLy = r0.findViewById(R.id.region_activity_ly);
        this.mSVGARegionActivityIv = (SVGAImageView) r0.findViewById(R.id.region_activity_svga_iv);
        this.mPNGRegionActivityIv = (RecycleImageView) r0.findViewById(R.id.region_activity_iv);
        this.mPunishTv = (YYTextView) r0.findViewById(R.id.region_punish_tv);
        this.joinBtnAnimLayout = (ScanAnimLayout) r0.findViewById(R.id.joinBtnAnimLayout);
        this.sendGiftTv = (YYTextView) r0.findViewById(R.id.pk_contribution_join_tv);
        this.timesTv = (YYTextView) r0.findViewById(R.id.timesTv);
        YYTextView r1 = this.mPunishTv;
        if (r1 == null) goto L9;
        r1.setSelected(true);
    L9:
        SVGAImageView r2 = this.mSVGARegionActivityIv;
        if (r2 == null) goto L12;
        r2.setOnClickListener(new com.yy.hiyo.pk.video.business.region.c(this));
    L12:
        RecycleImageView r3 = this.mPNGRegionActivityIv;
        if (r3 == null) goto L15;
        r3.setOnClickListener(new d(this));
    L15:
        ScanAnimLayout r4 = this.joinBtnAnimLayout;
        if (r4 == null) goto L18;
        r4.setPaintColorFilter(new LightingColorFilter(16777215, 0));
        r4.setOnClickListener(new e(this));
    L18:
        resetViewPosition(true);
    }

    private static final void createView$lambda$1(PkRegionPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (TextUtils.isEmpty(r0.mJumpUrl) == true) goto L6;
        String r2 = r0.mJumpUrl;
        Intrinsics.e(r2);
        r0.jumpToPage(r2);
        return;
    }

    private static final void createView$lambda$2(PkRegionPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (TextUtils.isEmpty(r0.mJumpUrl) == true) goto L6;
        String r2 = r0.mJumpUrl;
        Intrinsics.e(r2);
        r0.jumpToPage(r2);
        return;
    }

    private static final void createView$lambda$5$lambda$4(PkRegionPresenter r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        String r6 = r4.getDataManager().l();
        if (r6 != null) goto L5;
        r6 = "";
    L5:
        PkReportTrack.a.d(r6, r4.getCreateParam().getRoomId(), r4.getCreateParam().getBehavior().K());
        if (r4.giftGuideType != ActionType.ACTION_TYPE_FREEZE.getValue()) goto L12;
        dd r7 = (dd) UnifyConfig.INSTANCE.getConfigData(BssCode.VIDEO_PK_CONFIG);
        if (r7 != null) goto L10;
        return;
    L10:
        if (r7.g() <= 0) goto L12;
        r4.getCreateParam().getBehavior().j(r7.g());
        return;
    L12:
        r4.getCreateParam().getBehavior().i();
    }

    private final androidx.lifecycle.u<ActivityEntry> getMDataObserver() {
        return (androidx.lifecycle.u) this.mDataObserver$delegate.getValue();
    }

    private final boolean hideView() {
        boolean r1 = false;
        if (this.mRegionActivityLy == null) goto L34;
        resetViewPosition(true);
        View r2 = this.mRegionActivityLy;
        if (r2 == null) goto L8;
        r2.setVisibility(8);
    L8:
        RecycleImageView r3 = this.mPNGRegionActivityIv;
        if (r3 == null) goto L12;
        r3.setVisibility(8);
    L12:
        SVGAImageView r4 = this.mSVGARegionActivityIv;
        if (r4 == null) goto L29;
        if (r4 != null) goto L16;
        Boolean r5 = null;
    L20:
        Intrinsics.e(r5);
        if (r5.booleanValue() == false) goto L29;
        SVGAImageView r6 = this.mSVGARegionActivityIv;
        if (r6 == null) goto L25;
        r6.I();
    L25:
        SVGAImageView r7 = this.mSVGARegionActivityIv;
        if (r7 == null) goto L29;
        r7.setVisibility(8);
        goto L29
    L16:
        if (r4.getVisibility() != 0) goto L18;
        r1 = true;
    L18:
        r5 = Boolean.valueOf(r1);
    L29:
        YYTextView r8 = this.mPunishTv;
        if (r8 == null) goto L33;
        r8.setVisibility(8);
    L33:
        return true;
    L34:
        return false;
    }

    private final boolean isMaxInterval(String r5, String r6) {
        if (h.y(r6, ")", false, 2, null) == false) goto L8;
        String r7 = r6.substring(0, r6.length() - 1);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String…ing(startIndex, endIndex)");
        if (r5.compareTo(r7) >= 0) goto L11;
    L9:
        return true;
    L11:
        return false;
    L8:
        if (r5.compareTo(r6) <= 0) goto L9;
        return false;
    }

    private final boolean isMinInterval(String r5, String r6) {
        if (h.P(r6, "(", false, 2, null) == false) goto L8;
        String r7 = r6.substring(1);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).substring(startIndex)");
        if (r5.compareTo(r7) <= 0) goto L11;
    L9:
        return true;
    L11:
        return false;
    L8:
        if (r5.compareTo(r6) >= 0) goto L9;
        return false;
    }

    private final boolean isOkVersion(VerRange r6) {
        String r0 = VersionUtils.a.i();
        if (TextUtils.isEmpty(r6.min) == false) goto L8;
        if (TextUtils.isEmpty(r6.max) == false) goto L8;
        return true;
    L8:
        if (TextUtils.isEmpty(r6.min) == true) goto L18;
        if (TextUtils.isEmpty(r6.max) == true) goto L18;
        String r1 = r6.min;
        Intrinsics.checkNotNullExpressionValue(r1, "ver.min");
        if (isMinInterval(r0, r1) == false) goto L16;
        String r7 = r6.max;
        Intrinsics.checkNotNullExpressionValue(r7, "ver.max");
        if (isMaxInterval(r0, r7) == false) goto L16;
        return true;
    L16:
        return false;
    L18:
        if (TextUtils.isEmpty(r6.min) == true) goto L20;
        String r8 = r6.min;
        Intrinsics.checkNotNullExpressionValue(r8, "ver.min");
        return isMinInterval(r0, r8);
    L20:
        String r9 = r6.max;
        Intrinsics.checkNotNullExpressionValue(r9, "ver.max");
        return isMaxInterval(r0, r9);
    }

    private final void jumpToPage(String r3) {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3;
        r0.isShowBackBtn = true;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = 0;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((h0) ServiceManagerProxy.c().U(h0.class)).loadUrl(r0);
    }

    private static final void mHidePunishTextRunnable$lambda$9(PkRegionPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        YYTextView r0 = r2.mPunishTv;
        if (r0 == null) goto L5;
        r0.clearFocus();
    L5:
        YYTextView r1 = r2.mPunishTv;
        if (r1 == null) goto L9;
        r1.setVisibility(8);
    L9:
        r2.isShowing = true;
        r2.showActivity();
    }

    private final void onHiidoShwoReport() {
        String r0 = getDataManager().l();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        PkReportTrack.a.V(r0, getCreateParam().getRoomId(), getCreateParam().getBehavior().K());
    }

    private static final void onPkPunish$lambda$0(PkRegionPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PkBottomPresenter r0 = (PkBottomPresenter) r1.getPresenter(PkBottomPresenter.class);
        View r2 = r1.mRegionActivityLy;
        if (r2 == null) goto L5;
        int r3 = r2.getWidth();
    L6:
        r0.punishMarginEnd(r3);
        return;
    L5:
        r3 = 0;
        goto L6
    }

    private final void removeActivityDataObserver() {
        getDataManager().q().i(getMDataObserver());
    }

    private final void resetViewPosition(boolean r4) {
        View r0 = this.mRegionActivityLy;
        if (r0 == null) goto L10;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        if (r4 == false) goto L7;
        r2.setMarginEnd(0);
        r2.k = 0;
        r2.s = 0;
        r2.q = 0;
        ((ViewGroup.MarginLayoutParams) r2).bottomMargin = CommonExtensionsKt.d(4).intValue();
        int r5 = R.drawable.shape_bg_4d000000_12dp;
    L8:
        r0.setBackgroundResource(r5);
        r0.setLayoutParams(r2);
        return;
    L7:
        r2.setMarginEnd(w0.d(7.0f));
        r2.k = 0;
        r2.s = 0;
        r2.q = -1;
        ((ViewGroup.MarginLayoutParams) r2).bottomMargin = CommonExtensionsKt.d(22).intValue();
        r5 = R.drawable.shape_bg_1affffff_12dp;
        goto L8
    }

    private final void showActivity() {
        ActivityEntry r0 = getDataManager().q().o().f();
        if (r0 == null) goto L6;
        showActivity(r0);
        return;
    }

    private final void showActivity(ActivityEntry r5) {
        Boolean r0 = r5.is_open;
        Intrinsics.checkNotNullExpressionValue(r0, "activityEntry.is_open");
        if (r0.booleanValue() == false) goto L43;
        VerRange r1 = r5.and;
        Intrinsics.checkNotNullExpressionValue(r1, "activityEntry.and");
        if (isOkVersion(r1) == true) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r5.res_url) == false) goto L17;
        RecycleImageView r6 = this.mPNGRegionActivityIv;
        if (r6 == null) goto L12;
        r6.setVisibility(8);
    L12:
        SVGAImageView r7 = this.mSVGARegionActivityIv;
        if (r7 == null) goto L42;
        r7.setVisibility(8);
        return;
    L42:
        return;
    L17:
        View r2 = this.mRegionActivityLy;
        if (r2 == null) goto L21;
        r2.setVisibility(0);
    L21:
        Integer r3 = r5.res_type;
        int r4 = ResType.RES_TYPE_PNG.getValue();
        if (r3 != null) goto L25;
    L31:
        int r8 = ResType.RES_TYPE_SVGA.getValue();
        if (r3 != null) goto L35;
        return;
    L35:
        if (r3.intValue() != r8) goto L46;
        this.mJumpUrl = r5.jump;
        SVGAImageView r9 = this.mSVGARegionActivityIv;
        if (r9 == null) goto L40;
        r9.setVisibility(0);
    L40:
        i.m(this.mSVGARegionActivityIv, r5.res_url, true);
        return;
    L46:
        return;
    L25:
        if (r3.intValue() != r4) goto L31;
        this.mJumpUrl = r5.jump;
        RecycleImageView r10 = this.mPNGRegionActivityIv;
        if (r10 == null) goto L30;
        r10.setVisibility(0);
    L30:
        com.yy.base.imageloader.g.Q(this.mPNGRegionActivityIv, r5.res_url);
        return;
    }

    private final void showPunishText() {
        u.Z(this.mHidePunishTextRunnable);
        com.yy.hiyo.pk.video.data.a r0 = getDataManager().o();
        if (r0 == null) goto L9;
        com.yy.hiyo.pk.video.data.model.h r1 = r0.b();
        if (r1 == null) goto L9;
        t<PkPhaseInfo> r2 = r1.r();
        if (r2 == null) goto L9;
        PkPhaseInfo r3 = r2.f();
    L10:
        if (r3 != null) goto L12;
    L17:
        u.X(this.mHidePunishTextRunnable, 5000);
        return;
    L12:
        if (TextUtils.isEmpty(r3.punish) == true) goto L17;
        YYTextView r4 = this.mPunishTv;
        if (r4 == null) goto L16;
        r4.setVisibility(0);
        r4.setText(r3.punish);
    L16:
        u.X(new f(this), 200);
    L9:
        r3 = null;
        goto L10
    }

    private static final void showPunishText$lambda$8(PkRegionPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        YYTextView r2 = r1.mPunishTv;
        if (r2 == null) goto L6;
        r2.setSelected(true);
        r2.requestFocus();
        return;
    }

    private final void updateBtnJoin(long r4) {
        ScanAnimLayout r0 = this.joinBtnAnimLayout;
        if (r0 == null) goto L21;
        this.curTime = r4;
        u.Z(this.mTimer);
        u.X(this.mTimer, 1000);
        if (r0.getVisibility() != 0) goto L7;
        boolean r5 = true;
    L8:
        if (r5 == true) goto L13;
        onHiidoShwoReport();
        ScanAnimLayout r6 = this.joinBtnAnimLayout;
        if (r6 == null) goto L13;
        r6.setVisibility(0);
    L13:
        YYTextView r7 = this.mPunishTv;
        if (r7 == null) goto L18;
        r7.setVisibility(8);
    L18:
        if (r0.d0() == true) goto L22;
        r0.f0();
        return;
    L22:
        return;
    L7:
        r5 = false;
        goto L8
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

    public final void hiddenGiftGuide() {
        ScanAnimLayout r0 = this.joinBtnAnimLayout;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        this.curTime = 0;
        u.Z(this.mTimer);
        if (r0.d0() == false) goto L13;
        r0.g0();
    L13:
        r0.setVisibility(8);
        return;
    L7:
        r1 = false;
        goto L8
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (this.mRegionActivityLy == null) goto L5;
        getDataManager().q().i(getMDataObserver());
    L5:
        SVGAImageView r0 = this.mSVGARegionActivityIv;
        if (r0 == null) goto L9;
        r0.I();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkEnd(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkEnd(r2);
        this.isShowing = false;
        hideView();
        hiddenGiftGuide();
        removeActivityDataObserver();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkPunish(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkPunish(r2);
        this.isShowing = true;
        resetViewPosition(false);
        hiddenGiftGuide();
        View r3 = this.mRegionActivityLy;
        if (r3 == null) goto L6;
        r3.post(new com.yy.hiyo.pk.video.business.region.a(this));
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkShowResult(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkShowResult(r2);
        this.isShowing = true;
        YYTextView r3 = this.mPunishTv;
        if (r3 == null) goto L7;
        r3.setVisibility(8);
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkStart(r2);
        this.isShowing = false;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPking(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPking(r2);
        createView();
        addActivityDataObserver();
        showPunishText();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onResume(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onResume(r2, r3);
        if (r3 >= EPhase.EPHASE_PK_PUNISH.getValue()) goto L6;
        createView();
        addActivityDataObserver();
    L6:
        if (r3 < EPhase.EPHASE_PK_SHOWRESULT.getValue()) goto L12;
        YYTextView r4 = this.mPunishTv;
        if (r4 == null) goto L13;
        r4.setVisibility(8);
        return;
    L13:
        return;
    }

    public final void showGiftGuide(long r4, int r6) {
        if (r6 != ActionType.ACTION_TYPE_FREEZE.getValue()) goto L10;
        dd r0 = (dd) UnifyConfig.INSTANCE.getConfigData(BssCode.VIDEO_PK_CONFIG);
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.g() <= 0) goto L9;
        getCreateParam().getBehavior().g(r0.g(), new c(this, r6, r4));
        return;
    L9:
        return;
    L10:
        this.giftGuideType = r6;
        YYTextView r7 = this.sendGiftTv;
        if (r7 == null) goto L14;
        r7.setText(x0.k(R.string.btn_profile_card_send_gift));
    L14:
        updateBtnJoin(r4);
    }
}
