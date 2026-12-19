package com.yy.hiyo.pk.video.business.result;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Keep;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.callback.g;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.env.l;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.i;
import com.yy.hiyo.mvp.base.q;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.level.PkLevelResExtraView;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.business.result.ui.PkResultTopThree;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.data.entity.m;
import com.yy.hiyo.pk.video.data.model.h;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.show.api.pk.EPhase;
import net.ihago.show.api.pk.EPkResult;
import net.ihago.show.api.pk.PkInfo;
import net.ihago.show.api.pk.PkPhaseInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@SourceDebugExtension
public final class ResultPresenter extends PkBasePresenter {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final String TAG = "FTPKResult";
    private final long LOST_FIRST_TIME;

    @NotNull
    private final u<PkPhaseInfo> charmObserver;

    @NotNull
    private String curMask;
    private boolean hadPreload;
    private final int halfWidth;

    @Nullable
    private PkLevelResExtraView leftLevelResExtraView;

    @Nullable
    private SVGAImageView leftSvga;

    @Nullable
    private com.yy.hiyo.pk.video.business.result.a mOnResultAnimFinishListener;

    @Nullable
    private u<m> mPkLeveResObserver;
    private int mResult;

    @NotNull
    private final List<com.yy.hiyo.dyres.inner.d> preloadList;

    @NotNull
    private final e rankObserver;

    @NotNull
    private final b resultLifeCycleOwner;

    @Nullable
    private PkResultTopThree resultTopThree;

    @Nullable
    private PkLevelResExtraView rightLevelResExtraView;

    @Nullable
    private SVGAImageView rightSvga;

    @NotNull
    private final Runnable switchRunnable;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements i {

        @NotNull
        private final q a;

        public b() {
            this.a = new q(this);
        }

        @Override // com.yy.hiyo.mvp.base.i
        public void E0(@NotNull Lifecycle.Event r4) {
            Intrinsics.checkNotNullParameter(r4, "event");
            if (l.E() == false) goto L5;
            com.yy.base.logger.m.l(ResultPresenter.TAG, " onEvent %s", new Object[]{r4});
        L5:
            this.a.h(r4);
        }

        @Override // androidx.lifecycle.n
        @NotNull
        public Lifecycle getLifecycle() {
            return this.a;
        }
    }

    @SourceDebugExtension
    public static final class c extends g {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ com.yy.hiyo.pk.video.business.result.a b;
        final /* synthetic */ int c;

        c(SVGAImageView r1, com.yy.hiyo.pk.video.business.result.a r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            SVGAImageView r0 = this.a;
            if (r0.getVisibility() == 8) goto L5;
            r0.setVisibility(8);
        L5:
            com.yy.hiyo.pk.video.business.result.a r1 = this.b;
            if (r1 == null) goto L9;
            r1.a(this.c);
            return;
        }
    }

    public static final class d implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ ResultPresenter a;

        d(ResultPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "filePath");
            ResultPresenter.access$preloadSvga(this.a);
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            ResultPresenter.access$preloadSvga(this.a);
        }
    }

    public static final class e implements u<com.yy.hiyo.pk.video.data.entity.q> {
        final /* synthetic */ ResultPresenter a;

        e(ResultPresenter r1) {
            this.a = r1;
        }

        public void a(@NotNull com.yy.hiyo.pk.video.data.entity.q r5) {
            Intrinsics.checkNotNullParameter(r5, "it");
            if (this.a.isWin() == false) goto L5;
            List<PkUserData> r6 = r5.b();
        L6:
            Iterator<PkUserData> r7 = r6.iterator();
            int r0 = 0;
        L8:
            if (r7.hasNext() == false) goto L26;
            int r1 = r0 + 1;
            PkUserData r2 = r7.next();
            if (r0 != 0) goto L12;
            PkResultTopThree r3 = ResultPresenter.access$getResultTopThree$p(this.a);
            if (r3 == null) goto L25;
            r3.v3(r2.getAvatar());
        L25:
            r0 = r1;
            goto L8
        L12:
            if (r0 != 1) goto L14;
            PkResultTopThree r4 = ResultPresenter.access$getResultTopThree$p(this.a);
            if (r4 == null) goto L25;
            r4.w3(r2.getAvatar());
            goto L25
        L14:
            if (r0 != 2) goto L15;
            PkResultTopThree r8 = ResultPresenter.access$getResultTopThree$p(this.a);
            if (r8 == null) goto L25;
            r8.y3(r2.getAvatar());
            goto L25
        L15:
            return;
        L26:
            return;
        L5:
            r6 = r5.a();
            goto L6
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(com.yy.hiyo.pk.video.data.entity.q r1) {
            a(r1);
        }
    }

    public static final class f implements PkResultTopThree.a {
        final /* synthetic */ ResultPresenter a;

        f(ResultPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.pk.video.business.result.ui.PkResultTopThree.a
        public void a() {
            ResultPresenter.access$hideResExtraView(this.a);
            PkResultTopThree r0 = ResultPresenter.access$getResultTopThree$p(this.a);
            if (r0 == null) goto L6;
            r0.setVisibility(8);
        L6:
            ResultPresenter.access$unBindData(this.a);
        }
    }

    static {
        Companion = new a(null);
    }

    public ResultPresenter(@NotNull PkDataManager r4, @NotNull final VideoPkCreateParam r5, @NotNull IHandlerCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "dataManager");
        Intrinsics.checkNotNullParameter(r5, "createParam");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super(r4, r5, r6);
        this.preloadList = r.r(new com.yy.hiyo.dyres.inner.d[]{com.yy.hiyo.pk.a.r, com.yy.hiyo.pk.a.a, com.yy.hiyo.pk.a.o});
        this.LOST_FIRST_TIME = 5000;
        this.curMask = "";
        this.resultLifeCycleOwner = new b();
        this.halfWidth = a1.f().m() / 2;
        this.rankObserver = new e(this);
        this.charmObserver = new com.yy.hiyo.pk.video.business.result.c(this);
        this.switchRunnable = new com.yy.hiyo.pk.video.business.result.d(r5, this);
    }

    public static /* synthetic */ void Xe(ResultPresenter r0, m r1) {
        bindPkLeveResObserver$lambda$12(r0, r1);
    }

    public static /* synthetic */ void Ye(ResultPresenter r0, View r1) {
        showResultTop3$lambda$1(r0, r1);
    }

    public static /* synthetic */ void Ze(VideoPkCreateParam r0, ResultPresenter r1) {
        switchRunnable$lambda$9(r0, r1);
    }

    public static final /* synthetic */ PkResultTopThree access$getResultTopThree$p(ResultPresenter r0) {
        return r0.resultTopThree;
    }

    public static final /* synthetic */ void access$hideResExtraView(ResultPresenter r0) {
        r0.hideResExtraView();
    }

    public static final /* synthetic */ void access$preloadSvga(ResultPresenter r0) {
        r0.preloadSvga();
    }

    public static final /* synthetic */ void access$unBindData(ResultPresenter r0) {
        r0.unBindData();
    }

    public static /* synthetic */ void af(ResultPresenter r0, PkPhaseInfo r1) {
        charmObserver$lambda$4(r0, r1);
    }

    public static /* synthetic */ void bf(ResultPresenter r0, String r1, Runnable r2, long r3, String r5) {
        showMark$lambda$8(r0, r1, r2, r3, r5);
    }

    private final void bindData() {
        com.yy.hiyo.pk.video.data.a r0 = getDataManager().o();
        if (r0 == null) goto L8;
        h r1 = r0.b();
        if (r1 == null) goto L9;
        r1.o(this.rankObserver);
        r1.t(this.charmObserver);
        return;
    L9:
        return;
    }

    private final void bindPkLeveResObserver() {
        if (this.mPkLeveResObserver == null) goto L5;
        com.yy.base.logger.m.d(TAG, "bindPkLeveResObserver no null!", new Object[0]);
        unbindPkLeveResObserver();
    L5:
        PkLevelResExtraView r0 = this.leftLevelResExtraView;
        if (r0 == null) goto L8;
        r0.setPowerScore(0);
    L8:
        PkLevelResExtraView r1 = this.rightLevelResExtraView;
        if (r1 == null) goto L11;
        r1.setPowerScore(0);
    L11:
        com.yy.base.logger.m.l(TAG, "bindPkLeveResObserver", new Object[0]);
        this.mPkLeveResObserver = new com.yy.hiyo.pk.video.business.result.e(this);
        com.yy.hiyo.pk.video.data.a r2 = getDataManager().o();
        if (r2 == null) goto L17;
        h r3 = r2.b();
        if (r3 == null) goto L18;
        u<m> r4 = this.mPkLeveResObserver;
        Intrinsics.e(r4);
        r3.f(r4);
        return;
    L18:
        return;
    }

    private static final void bindPkLeveResObserver$lambda$12(ResultPresenter r3, m r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Long r0 = r4.c();
        if (r0 == null) goto L7;
        long r1 = r0.longValue();
        PkLevelResExtraView r2 = r3.leftLevelResExtraView;
        if (r2 == null) goto L7;
        r2.setPowerScore(r1);
    L7:
        Long r5 = r4.a();
        if (r5 == null) goto L13;
        long r6 = r5.longValue();
        PkLevelResExtraView r7 = r3.rightLevelResExtraView;
        if (r7 == null) goto L14;
        r7.setPowerScore(r6);
        return;
    L14:
        return;
    }

    private static final void charmObserver$lambda$4(ResultPresenter r5, PkPhaseInfo r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.isWin() == false) goto L5;
        PkInfo r7 = r6.pk_info;
        Intrinsics.checkNotNullExpressionValue(r7, "it.pk_info");
        int r0 = R.drawable.video_pk_icon_charm_blue;
        int r1 = R.color.color_0076ff;
    L6:
        NumberFormat r2 = p1.y(2);
        r2.setRoundingMode(RoundingMode.DOWN);
        PkResultTopThree r8 = r5.resultTopThree;
        if (r8 == null) goto L10;
        String r9 = p1.u(r7.charm.intValue(), r2);
        Intrinsics.checkNotNullExpressionValue(r9, "getFormatedNumber(pkInfo…m.toLong(), numberFormat)");
        r8.B3(r9, r0, r1);
        return;
    L10:
        return;
    L5:
        r7 = r6.other_pk_info;
        Intrinsics.checkNotNullExpressionValue(r7, "it.other_pk_info");
        r0 = R.drawable.video_pk_icon_charm_red;
        r1 = R.color.color_bb2216;
        goto L6
    }

    private final void checkInitPkLevelExtraView() {
        com.yy.hiyo.pk.video.business.d r0 = getCallback().getPage();
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.leftLevelResExtraView != null) goto L11;
        YYPlaceHolderView r1 = (YYPlaceHolderView) r0.findViewById(R.id.leftPkLevelExtraV);
        if (r1.f() == true) goto L11;
        PkLevelResExtraView r4 = new PkLevelResExtraView(getMvpContext().getContext(), null, 2, null);
        r1.c(r4);
        this.leftLevelResExtraView = r4;
    L11:
        if (this.rightLevelResExtraView != null) goto L16;
        YYPlaceHolderView r2 = (YYPlaceHolderView) r0.findViewById(R.id.rightPkLevelExtraV);
        if (r2.f() == true) goto L17;
        PkLevelResExtraView r3 = new PkLevelResExtraView(getMvpContext().getContext(), null, 2, null);
        r2.c(r3);
        this.rightLevelResExtraView = r3;
        return;
    L17:
        return;
    }

    private final void checkPreloadSvga() {
        if (this.hadPreload == false) goto L5;
        return;
    L5:
        this.hadPreload = true;
        preloadSvga();
    }

    private final void hideResExtraView() {
        PkLevelResExtraView r0 = this.leftLevelResExtraView;
        if (r0 == null) goto L5;
        r0.setWinNumber(0);
        r0.setPowerScore(0);
        k.E(r0);
    L5:
        PkLevelResExtraView r1 = this.rightLevelResExtraView;
        if (r1 == null) goto L9;
        r1.setPowerScore(0);
        k.E(r1);
        return;
    }

    private final boolean isLose() {
        if (this.mResult != EPkResult.EPK_RESULT_LOSE.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean isPkPunish() {
        com.yy.hiyo.pk.video.data.a r0 = getDataManager().o();
        if (r0 == null) goto L17;
        h r1 = r0.b();
        if (r1 == null) goto L18;
        t<PkPhaseInfo> r2 = r1.r();
        if (r2 == null) goto L19;
        PkPhaseInfo r3 = r2.f();
        if (r3 == null) goto L20;
        Integer r4 = r3.phase;
        int r5 = EPhase.EPHASE_PK_PUNISH.getValue();
        if (r4 != null) goto L14;
        return false;
    L14:
        if (r4.intValue() != r5) goto L21;
        return true;
    L21:
        return false;
    L20:
        return false;
    L19:
        return false;
    L18:
        return false;
    L17:
        return false;
    }

    private final boolean isPkResult() {
        com.yy.hiyo.pk.video.data.a r0 = getDataManager().o();
        if (r0 == null) goto L17;
        h r1 = r0.b();
        if (r1 == null) goto L18;
        t<PkPhaseInfo> r2 = r1.r();
        if (r2 == null) goto L19;
        PkPhaseInfo r3 = r2.f();
        if (r3 == null) goto L20;
        Integer r4 = r3.phase;
        int r5 = EPhase.EPHASE_PK_SHOWRESULT.getValue();
        if (r4 != null) goto L14;
        return false;
    L14:
        if (r4.intValue() != r5) goto L21;
        return true;
    L21:
        return false;
    L20:
        return false;
    L19:
        return false;
    L18:
        return false;
    L17:
        return false;
    }

    private final boolean isTie() {
        if (this.mResult != EPkResult.EPK_RESULT_TIE.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    private final void loadSvga(com.yy.hiyo.dyres.inner.d r2, SVGAImageView r3, int r4, com.yy.hiyo.pk.video.business.result.a r5) {
        r3.setCallback(new c(r3, r5, r4));
        DyResLoader.a.m(r3, r2, true);
    }

    static /* synthetic */ void loadSvga$default(ResultPresenter r0, com.yy.hiyo.dyres.inner.d r1, SVGAImageView r2, int r3, com.yy.hiyo.pk.video.business.result.a r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = EPkResult.EPK_RESULT_LOSE.getValue();
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = null;
    L8:
        r0.loadSvga(r1, r2, r3, r4);
    }

    private final void preloadSvga() {
        if (this.preloadList.isEmpty() == false) goto L6;
        com.yy.hiyo.pk.video.business.config.a.a.d();
        return;
    L6:
        com.yy.hiyo.dyres.inner.d r0 = this.preloadList.remove(0);
        DyResLoader r1 = DyResLoader.a;
        Intrinsics.checkNotNullExpressionValue(r0, "dr");
        r1.c(r0, new d(this));
    }

    private final void removeCurMask() {
        if (CommonExtensionsKt.k(this.curMask) == false) goto L6;
        getCreateParam().getMedia().f(this.curMask);
        return;
    }

    private final void resetData() {
        this.mResult = 0;
        com.yy.base.logger.m.l(TAG, "resetData curMask =" + this.curMask, new Object[0]);
        removeCurMask();
        this.resultLifeCycleOwner.E0(Lifecycle.Event.ON_PAUSE);
        this.resultLifeCycleOwner.E0(Lifecycle.Event.ON_DESTROY);
    }

    private final void showMark(final String r10, final Runnable r11, final long r12) {
        com.yy.base.logger.m.l(TAG, "showMarkStart id =" + r10, new Object[0]);
        com.yy.hiyo.pk.video.business.config.a.a.j(r10).b().j(this.resultLifeCycleOwner, new com.yy.hiyo.pk.video.business.result.f(this, r10, r11, r12));
    }

    static /* synthetic */ void showMark$default(ResultPresenter r0, String r1, Runnable r2, long r3, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        r0.showMark(r1, r2, r3);
    }

    private static final void showMark$lambda$8(ResultPresenter r7, String r8, Runnable r9, long r10, String r12) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$id");
        if (p1.G(r12) == true) goto L5;
        return;
    L5:
        if (r7.isPkResult() == false) goto L7;
    L8:
        r7.curMask = r8;
        com.yy.base.logger.m.l(TAG, "showMark id =" + r8 + ", path=" + r12, new Object[0]);
        com.yy.hiyo.pk.base.video.create.a r11 = r7.getCreateParam().getMedia();
        Intrinsics.checkNotNullExpressionValue(r12, "it");
        String r5 = x0.k(R.string.tip_invite_punish_effect);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tip_invite_punish_effect)");
        r11.d(new com.yy.hiyo.pk.base.video.create.e(r8, r12, "", 1, r5));
        if (r9 == null) goto L14;
        com.yy.base.taskexecutor.u.X(r9, r10);
        return;
    L14:
        return;
    L7:
        if (r7.isPkPunish() == true) goto L8;
    }

    private final void showResult(String r4) {
        this.resultLifeCycleOwner.E0(Lifecycle.Event.ON_CREATE);
        this.resultLifeCycleOwner.E0(Lifecycle.Event.ON_START);
        this.resultLifeCycleOwner.E0(Lifecycle.Event.ON_RESUME);
        com.yy.base.logger.m.l(TAG, "showResult pkId: %s", new Object[]{r4});
        PkPhaseInfo r5 = getDataManager().p(r4).b().r().f();
        if (r5 == null) goto L6;
        checkInitPkLevelExtraView();
        Integer r0 = r5.pk_info.pk_result;
        Intrinsics.checkNotNullExpressionValue(r0, "it.pk_info.pk_result");
        this.mResult = r0.intValue();
        showSvga(r5);
        showResultTop3(r5);
        showResultMark();
        bindPkLeveResObserver();
        return;
    }

    private final void showResultMark() {
        if (isWin() == false) goto L6;
        showMark$default(this, com.yy.hiyo.pk.video.business.config.a.a.k(), null, 0, 6, null);
        return;
    L6:
        if (isLose() == false) goto L10;
        showMark(com.yy.hiyo.pk.video.business.config.a.a.g(), this.switchRunnable, this.LOST_FIRST_TIME);
        return;
    }

    private final void showResultTop3(PkPhaseInfo r6) {
        com.yy.hiyo.pk.video.business.d r0 = getCallback().getPage();
        if (isTie() == false) goto L6;
        return;
    L6:
        if (this.resultTopThree != null) goto L8;
        PkResultTopThree r1 = new PkResultTopThree(getMvpContext().getContext());
        this.resultTopThree = r1;
        r1.setOnClickListener(new com.yy.hiyo.pk.video.business.result.b(this));
    L8:
        PkResultTopThree r2 = this.resultTopThree;
        if (r2 != null) goto L11;
    L21:
        ConstraintLayout.LayoutParams r3 = new ConstraintLayout.LayoutParams(this.halfWidth, -2);
        if (isLose() == false) goto L24;
        r3.s = 0;
    L25:
        r3.k = 0;
        ((ViewGroup.MarginLayoutParams) r3).bottomMargin = CommonExtensionsKt.d(20).intValue();
        if (r0 == null) goto L28;
        r0.addView(this.resultTopThree, r3);
    L28:
        PkResultTopThree r4 = this.resultTopThree;
        if (r4 != null) goto L31;
    L40:
        bindData();
        return;
    L31:
        if (isWin() == false) goto L35;
        PkLevelResExtraView r5 = this.leftLevelResExtraView;
        if (r5 == null) goto L39;
        Long r7 = r6.pk_info.win_times;
        Intrinsics.checkNotNullExpressionValue(r7, "info.pk_info.win_times");
        long r8 = r7.longValue();
    L38:
        r5.setWinNumber(r8);
    L39:
        Long r9 = r6.count_down;
        Intrinsics.checkNotNullExpressionValue(r9, "info.count_down");
        r4.z3(r9.longValue());
        r4.setVisibility(0);
        r4.setICallback(new f(this));
        goto L40
    L35:
        r5 = this.leftLevelResExtraView;
        if (r5 == null) goto L39;
        r8 = 0;
        goto L38
    L24:
        r3.q = 0;
        goto L25
    L11:
        if (r2.getParent() == null) goto L21;
        if ((r2.getParent() instanceof ViewGroup) == false) goto L21;
        ViewParent r10 = r2.getParent();     // Catch: Exception -> L16
        Intrinsics.f(r10, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L16
        ((ViewGroup) r10).removeView(r2);     // Catch: Exception -> L16
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L21;
        throw e;
    }

    private static final void showResultTop3$lambda$1(ResultPresenter r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.pk.video.data.a r6 = r4.getDataManager().o();
        if (r6 == null) goto L17;
        h r7 = r6.b();
        if (r7 == null) goto L18;
        t<PkPhaseInfo> r8 = r7.r();
        if (r8 == null) goto L19;
        PkPhaseInfo r9 = r8.f();
        if (r9 != null) goto L12;
        return;
    L12:
        if (r4.isWin() == false) goto L14;
        com.yy.hiyo.pk.video.business.e r10 = com.yy.hiyo.pk.video.business.e.a;
        String r1 = r9.pk_id;
        Intrinsics.checkNotNullExpressionValue(r1, "pkPhaseInfo.pk_id");
        Long r11 = r9.pk_info.uid;
        Intrinsics.checkNotNullExpressionValue(r11, "pkPhaseInfo.pk_info.uid");
        r10.g(r1, r11.longValue());
        PkReportTrack r12 = PkReportTrack.a;
        String r13 = "1";
    L15:
        r12.l(r13);
        return;
    L14:
        com.yy.hiyo.pk.video.business.e r14 = com.yy.hiyo.pk.video.business.e.a;
        String r2 = r9.pk_id;
        Intrinsics.checkNotNullExpressionValue(r2, "pkPhaseInfo.pk_id");
        Long r15 = r9.other_pk_info.uid;
        Intrinsics.checkNotNullExpressionValue(r15, "pkPhaseInfo.other_pk_info.uid");
        r14.g(r2, r15.longValue());
        r12 = PkReportTrack.a;
        r13 = "0";
        goto L15
    L19:
        return;
    L18:
        return;
    }

    private final void showSvga(PkPhaseInfo r10) {
        com.yy.hiyo.pk.video.business.d r1 = getCallback().getPage();
        Intrinsics.e(r1);
        this.leftSvga = (SVGAImageView) r1.findViewById(R.id.leftSvga);
        this.rightSvga = (SVGAImageView) r1.findViewById(R.id.rightSvga);
        SVGAImageView r2 = this.leftSvga;
        Intrinsics.e(r2);
        r2.setLoops(1);
        SVGAImageView r3 = this.rightSvga;
        Intrinsics.e(r3);
        r3.setLoops(1);
        SVGAImageView r4 = this.leftSvga;
        Intrinsics.e(r4);
        if (r4.getVisibility() == 0) goto L5;
        r4.setVisibility(0);
    L5:
        SVGAImageView r5 = this.rightSvga;
        Intrinsics.e(r5);
        if (r5.getVisibility() == 0) goto L8;
        r5.setVisibility(0);
    L8:
        Integer r6 = r10.pk_info.pk_result;
        int r7 = EPkResult.EPK_RESULT_WIN.getValue();
        if (r6 != null) goto L12;
    L16:
        int r8 = EPkResult.EPK_RESULT_TIE.getValue();
        if (r6 != null) goto L20;
    L22:
        int r0 = EPkResult.EPK_RESULT_LOSE.getValue();
        if (r6 != null) goto L26;
        return;
    L26:
        if (r6.intValue() != r0) goto L29;
        com.yy.hiyo.dyres.inner.d r9 = com.yy.hiyo.pk.a.a;
        Intrinsics.checkNotNullExpressionValue(r9, "lose_5s_v2");
        SVGAImageView r11 = this.leftSvga;
        Intrinsics.e(r11);
        int r12 = 0;
        com.yy.hiyo.pk.video.business.result.a r13 = null;
        int r14 = 12;
        Object r15 = null;
        ResultPresenter r16 = this;
        loadSvga$default(r16, r9, r11, 0, null, 12, null);
        com.yy.hiyo.dyres.inner.d r17 = com.yy.hiyo.pk.a.r;
        Intrinsics.checkNotNullExpressionValue(r17, "win_5s_v2");
    L14:
        SVGAImageView r18 = this.rightSvga;
        Intrinsics.e(r18);
    L15:
        loadSvga$default(r16, r17, r18, r12, r13, r14, r15);
        return;
    L29:
        return;
    L20:
        if (r6.intValue() != r8) goto L22;
        r17 = com.yy.hiyo.pk.a.o;
        Intrinsics.checkNotNullExpressionValue(r17, "tie_5s_v2");
        SVGAImageView r19 = this.leftSvga;
        Intrinsics.e(r19);
        Integer r20 = r10.pk_info.pk_result;
        Intrinsics.checkNotNullExpressionValue(r20, "info.pk_info.pk_result");
        loadSvga(r17, r19, r20.intValue(), this.mOnResultAnimFinishListener);
        Intrinsics.checkNotNullExpressionValue(r17, "tie_5s_v2");
        r18 = this.rightSvga;
        Intrinsics.e(r18);
        r12 = 0;
        r13 = null;
        r14 = 12;
        r15 = null;
        r16 = this;
        goto L15
    L12:
        if (r6.intValue() != r7) goto L16;
        com.yy.hiyo.dyres.inner.d r21 = com.yy.hiyo.pk.a.r;
        Intrinsics.checkNotNullExpressionValue(r21, "win_5s_v2");
        SVGAImageView r22 = this.leftSvga;
        Intrinsics.e(r22);
        r12 = 0;
        r13 = null;
        r14 = 12;
        r15 = null;
        r16 = this;
        loadSvga$default(r16, r21, r22, 0, null, 12, null);
        r17 = com.yy.hiyo.pk.a.a;
        Intrinsics.checkNotNullExpressionValue(r17, "lose_5s_v2");
        goto L14
    }

    private final void stopSvga() {
        hideResExtraView();
        SVGAImageView r0 = this.leftSvga;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        SVGAImageView r1 = this.leftSvga;
        if (r1 == null) goto L9;
        r1.setCallback(null);
    L9:
        SVGAImageView r2 = this.rightSvga;
        if (r2 == null) goto L12;
        r2.I();
    L12:
        SVGAImageView r3 = this.rightSvga;
        if (r3 == null) goto L17;
        r3.setCallback(null);
        return;
    }

    private static final void switchRunnable$lambda$9(VideoPkCreateParam r9, ResultPresenter r10) {
        Intrinsics.checkNotNullParameter(r9, "$createParam");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        com.yy.hiyo.pk.base.video.create.a r11 = r9.getMedia();
        com.yy.hiyo.pk.video.business.config.a r0 = com.yy.hiyo.pk.video.business.config.a.a;
        r11.f(r0.g());
        showMark$default(r10, r0.h(), null, 0, 6, null);
    }

    private final void unBindData() {
        com.yy.hiyo.pk.video.data.a r0 = getDataManager().o();
        if (r0 == null) goto L7;
        h r1 = r0.b();
        if (r1 == null) goto L7;
        r1.i(this.rankObserver);
        r1.B(this.charmObserver);
    L7:
        unbindPkLeveResObserver();
    }

    private final void unbindPkLeveResObserver() {
        u<m> r0 = this.mPkLeveResObserver;
        if (r0 == null) goto L11;
        com.yy.base.logger.m.l(TAG, "unbindPkLeveResObserver", new Object[0]);
        com.yy.hiyo.pk.video.data.a r1 = getDataManager().o();
        if (r1 == null) goto L9;
        h r2 = r1.b();
        if (r2 == null) goto L9;
        r2.h(r0);
    L9:
        this.mPkLeveResObserver = null;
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

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return com.yy.hiyo.mvp.base.d.d(this, r1);
    }

    public final boolean isWin() {
        if (this.mResult != EPkResult.EPK_RESULT_WIN.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        stopSvga();
        unBindData();
        resetData();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPhaseChanged(@NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPhaseChanged(r2, r3, r4);
        if (r3 == r4) goto L8;
        if (r4 != EPhase.EPHASE_PK_SHOWRESULT.getValue()) goto L8;
        showResult(r2);
        return;
    L8:
        if (r4 == EPhase.EPHASE_PK_SHOWRESULT.getValue()) goto L10;
        stopSvga();
        unbindPkLeveResObserver();
        return;
    L10:
        if (r3 != r4) goto L12;
        return;
    L12:
        if (r4 != EPhase.EPHASE_PKING.getValue()) goto L18;
        checkPreloadSvga();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkEnd(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "pkId");
        super.onPkEnd(r5);
        if (isAudienceUser() == true) goto L7;
        PkPhaseInfo r6 = getDataManager().p(r5).b().r().f();
        if (r6 == null) goto L7;
        PkReportTrack r0 = PkReportTrack.a;
        Integer r1 = r6.pk_info.pk_result;
        Intrinsics.checkNotNullExpressionValue(r1, "it.pk_info.pk_result");
        int r2 = r1.intValue();
        Integer r3 = r6.pk_info.charm;
        Intrinsics.checkNotNullExpressionValue(r3, "it.pk_info.charm");
        int r4 = r3.intValue();
        Integer r7 = r6.other_pk_info.charm;
        Intrinsics.checkNotNullExpressionValue(r7, "it.other_pk_info.charm");
        r0.D(r2, r4, r7.intValue());
    L7:
        PkResultTopThree r8 = this.resultTopThree;
        if (r8 == null) goto L11;
        r8.setVisibility(8);
    L11:
        resetData();
    }

    public final void setOnResultAnimFinishListener(@Nullable com.yy.hiyo.pk.video.business.result.a r1) {
        this.mOnResultAnimFinishListener = r1;
    }
}
