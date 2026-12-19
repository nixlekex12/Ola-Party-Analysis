package com.yy.hiyo.pk.video.business.progress;

import android.content.Context;
import android.view.View;
import androidx.annotation.Keep;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.pk.base.gift.PkGiftActionType;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.VideoPkMvpContext;
import com.yy.hiyo.pk.video.business.pkgift.GiftPKPresenter;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.m;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.show.api.pk.ActionType;
import net.ihago.show.api.pk.EPhase;
import net.ihago.show.api.pk.PkInfo;
import net.ihago.show.api.pk.PkPhaseInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@SourceDebugExtension
public final class PkProgressPresenter extends PkBasePresenter {

    @NotNull
    public static final a Companion = null;
    public static final long MAX_OVER_TIME = 5000;

    @NotNull
    public static final String TAG = "PkProgressPresenter";
    private int curLeftGiftType;
    private int curRightGiftType;
    private boolean hadPreload;

    @NotNull
    private final j mCountDownTimer$delegate;

    @NotNull
    private final u<PkPhaseInfo> observer;

    @NotNull
    private final u<m> pkLevelObserver;

    @Nullable
    private i pkProgressView;

    @NotNull
    private final List<com.yy.hiyo.dyres.inner.d> preloadList;

    @NotNull
    private final Runnable timeOutRunnable;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ PkProgressPresenter a;

        b(PkProgressPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "filePath");
            PkProgressPresenter.access$preloadSvga(this.a);
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            PkProgressPresenter.access$preloadSvga(this.a);
        }
    }

    static {
        Companion = new a(null);
    }

    public PkProgressPresenter(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.preloadList = r.r(new com.yy.hiyo.dyres.inner.d[]{com.yy.hiyo.pk.a.h, com.yy.hiyo.pk.a.l, com.yy.hiyo.pk.a.m, com.yy.hiyo.pk.a.i, com.yy.hiyo.pk.a.j, com.yy.hiyo.pk.base.a.s, com.yy.hiyo.pk.base.a.h});
        PkGiftActionType r5 = PkGiftActionType.ACTION_TYPE_NONE;
        this.curLeftGiftType = r5.getValue();
        this.curRightGiftType = r5.getValue();
        this.mCountDownTimer$delegate = k.b(new PkProgressPresenter$mCountDownTimer$2(this));
        this.observer = new com.yy.hiyo.pk.video.business.progress.b(this);
        this.pkLevelObserver = new c(this);
        this.timeOutRunnable = new d(this);
    }

    public static /* synthetic */ void Xe(PkProgressPresenter r0, PkPhaseInfo r1) {
        observer$lambda$2(r0, r1);
    }

    public static /* synthetic */ void Ye(PkProgressPresenter r0) {
        timeOutRunnable$lambda$5(r0);
    }

    public static /* synthetic */ void Ze(PkProgressPresenter r0, m r1) {
        pkLevelObserver$lambda$4(r0, r1);
    }

    public static final /* synthetic */ i access$getPkProgressView$p(PkProgressPresenter r0) {
        return r0.pkProgressView;
    }

    public static final /* synthetic */ Runnable access$getTimeOutRunnable$p(PkProgressPresenter r0) {
        return r0.timeOutRunnable;
    }

    public static final /* synthetic */ void access$preloadSvga(PkProgressPresenter r0) {
        r0.preloadSvga();
    }

    private final void addProgressView() {
        com.yy.base.taskexecutor.u.Z(this.timeOutRunnable);
        getMCountDownTimer().e();
        i r0 = getProgressView();
        if (r0 == null) goto L16;
        com.yy.hiyo.pk.video.business.d r2 = getCallback().getPage();
        YYPlaceHolderView r3 = null;
        if (r2 == null) goto L7;
        View r4 = r2.getPkProgressContainer();
    L9:
        if ((r4 instanceof YYPlaceHolderView) == false) goto L11;
        r3 = (YYPlaceHolderView) r4;
    L11:
        if (r3 != null) goto L13;
    L15:
        r0.setVisibility(0);
        goto L16
    L13:
        if (r3.f() == true) goto L15;
        r3.c(r0);
        goto L15
    L7:
        r4 = null;
    L16:
        com.yy.hiyo.pk.video.data.model.h r1 = getPkConfigModel();
        if (r1 == null) goto L19;
        r1.B(this.observer);
        r1.t(this.observer);
        r1.h(this.pkLevelObserver);
        r1.f(this.pkLevelObserver);
    L19:
        com.yy.base.logger.m.l(TAG, "addProgressView", new Object[0]);
    }

    private final void checkPreloadSvga() {
        if (this.hadPreload == false) goto L5;
        return;
    L5:
        this.hadPreload = true;
        preloadSvga();
    }

    private final com.yy.hiyo.channel.pk.b getMCountDownTimer() {
        return (com.yy.hiyo.channel.pk.b) this.mCountDownTimer$delegate.getValue();
    }

    private final com.yy.hiyo.pk.video.data.model.h getPkConfigModel() {
        com.yy.hiyo.pk.video.data.a r0 = getDataManager().o();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b();
    }

    private final i getProgressView() {
        if (this.pkProgressView != null) goto L12;
        VideoPkMvpContext r0 = getMvpContext();
        if (r0 == null) goto L9;
        Context r1 = r0.getContext();
        if (r1 == null) goto L9;
        i r2 = new i(r1);
    L10:
        this.pkProgressView = r2;
    L9:
        r2 = null;
    L12:
        return this.pkProgressView;
    }

    private static final void observer$lambda$2(PkProgressPresenter r9, PkPhaseInfo r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (r10 == null) goto L5;
        r9.updateLabel(r10);
        ((GiftPKPresenter) r9.getPresenter(GiftPKPresenter.class)).notifyPkPhaseInfoChanged(r10);
    L5:
        i r0 = r9.getProgressView();
        if (r0 == null) goto L21;
        int r1 = r10.pk_info.charm.intValue();
        Integer r2 = r10.other_pk_info.charm;
        Intrinsics.checkNotNullExpressionValue(r2, "it.other_pk_info.charm");
        int r3 = r1 + r2.intValue();
        int r4 = 50;
        com.yy.base.taskexecutor.u.Z(r9.timeOutRunnable);
        Long r5 = r10.count_down;
        Intrinsics.checkNotNullExpressionValue(r5, "it.count_down");
        if (r5.longValue() <= 0) goto L12;
        i r6 = r9.pkProgressView;
        if (r6 == null) goto L12;
        Long r7 = r10.count_down;
        Intrinsics.checkNotNullExpressionValue(r7, "it.count_down");
        r6.n1(r7.longValue());
    L12:
        com.yy.hiyo.channel.pk.b r11 = r9.getMCountDownTimer();
        Long r8 = r10.count_down;
        Intrinsics.checkNotNullExpressionValue(r8, "it.count_down");
        r11.g(r8.longValue());
        if (r3 <= 0) goto L19;
        Integer r12 = r10.pk_info.charm;
        Intrinsics.checkNotNullExpressionValue(r12, "it.pk_info.charm");
        if (r12.intValue() <= 0) goto L17;
        int r13 = (r10.pk_info.charm.intValue() * 100) / r3;
    L18:
        r4 = r13;
        goto L19
    L17:
        r13 = 100 - ((r10.other_pk_info.charm.intValue() * 100) / r3);
    L19:
        PkInfo r14 = r10.pk_info;
        Intrinsics.checkNotNullExpressionValue(r14, "it.pk_info");
        PkInfo r15 = r10.other_pk_info;
        Intrinsics.checkNotNullExpressionValue(r15, "it.other_pk_info");
        r0.O0(r4, r14, r15);
        return;
    }

    private static final void pkLevelObserver$lambda$4(PkProgressPresenter r0, m r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.pk.video.data.model.h r2 = r0.getPkConfigModel();
        if (r2 == null) goto L10;
        t<PkPhaseInfo> r3 = r2.r();
        if (r3 == null) goto L11;
        PkPhaseInfo r4 = r3.f();
        if (r4 == null) goto L12;
        r0.updateLabel(r4);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void preloadSvga() {
        if (this.preloadList.isEmpty() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.dyres.inner.d r0 = this.preloadList.remove(0);
        DyResLoader r1 = DyResLoader.a;
        Intrinsics.checkNotNullExpressionValue(r0, "dr");
        r1.c(r0, new b(this));
    }

    private final void removeProgressView() {
        i r0 = this.pkProgressView;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        com.yy.base.taskexecutor.u.Z(this.timeOutRunnable);
        getMCountDownTimer().i();
        com.yy.hiyo.pk.video.data.model.h r1 = getPkConfigModel();
        if (r1 == null) goto L9;
        r1.B(this.observer);
        r1.h(this.pkLevelObserver);
    L9:
        com.yy.base.logger.m.l(TAG, "removeProgressView", new Object[0]);
    }

    private final void reqPkLevelInfoReq() {
        com.yy.hiyo.pk.video.data.model.h r0 = getPkConfigModel();
        if (r0 == null) goto L12;
        t<PkPhaseInfo> r1 = r0.r();
        if (r1 == null) goto L13;
        PkPhaseInfo r7 = r1.f();
        if (r7 == null) goto L14;
        com.yy.base.logger.m.l(TAG, "PkLevelData == null, reqPkLevelInfoReq", new Object[0]);
        com.yy.hiyo.pk.video.data.model.h r2 = getPkConfigModel();
        if (r2 == null) goto L15;
        String r3 = getCreateParam().getRoomId();
        Long r4 = r7.pk_info.uid;
        Intrinsics.checkNotNullExpressionValue(r4, "it.pk_info.uid");
        long r5 = r4.longValue();
        Long r6 = r7.other_pk_info.uid;
        Intrinsics.checkNotNullExpressionValue(r6, "it.other_pk_info.uid");
        r2.K(r3, r5, r6.longValue(), r7);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private final void resetPkGiftAnimAreaVisibility() {
        int r0 = this.curLeftGiftType;
        PkGiftActionType r1 = PkGiftActionType.ACTION_TYPE_NONE;
        if (r0 == r1.getValue()) goto L6;
        updateOwnerPkGiftAnimAreaVisibility$default(this, 0, ActionType.ACTION_TYPE_NONE.getValue(), 0, 4, null);
    L6:
        if (this.curRightGiftType == r1.getValue()) goto L9;
        updateOtherPkGiftAnimAreaVisibility$default(this, 0, ActionType.ACTION_TYPE_NONE.getValue(), 0, 4, null);
        return;
    }

    public static /* synthetic */ void setPointScanAnimVisible$default(PkProgressPresenter r0, boolean r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.setPointScanAnimVisible(r1, r2);
    }

    private static final void timeOutRunnable$lambda$5(PkProgressPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l(TAG, "timeOutRunnable remove", new Object[0]);
        r3.removeProgressView();
    }

    public static /* synthetic */ void updateOtherPkGiftAnimAreaVisibility$default(PkProgressPresenter r0, long r1, int r3, int r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L5;
        r4 = 0;
    L5:
        r0.updateOtherPkGiftAnimAreaVisibility(r1, r3, r4);
    }

    public static /* synthetic */ void updateOwnerPkGiftAnimAreaVisibility$default(PkProgressPresenter r0, long r1, int r3, int r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L5;
        r4 = 0;
    L5:
        r0.updateOwnerPkGiftAnimAreaVisibility(r1, r3, r4);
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

    @Override // androidx.lifecycle.d0
    protected void onCleared() {
        super.onCleared();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        removeProgressView();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkEnd(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkEnd(r2);
        resetPkGiftAnimAreaVisibility();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkShowResult(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPkShowResult(r3);
        com.yy.base.logger.m.l(TAG, "onPkShowResult", new Object[0]);
        resetPkGiftAnimAreaVisibility();
        removeProgressView();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkStart(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPkStart(r3);
        DyResLoader r4 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.pk.base.a.b;
        Intrinsics.checkNotNullExpressionValue(r0, "audio_pk_progress_light_v2");
        r4.c(r0, null);
        checkPreloadSvga();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPking(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPkStart(r3);
        com.yy.base.logger.m.l(TAG, "onPkStart", new Object[0]);
        addProgressView();
        checkPreloadSvga();
        com.yy.hiyo.pk.video.data.model.h r4 = getPkConfigModel();
        if (r4 == null) goto L7;
        t<m> r5 = r4.z();
        if (r5 == null) goto L7;
        m r6 = r5.f();
    L8:
        if (r6 != null) goto L11;
        reqPkLevelInfoReq();
        return;
    L11:
        return;
    L7:
        r6 = null;
        goto L8
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onResume(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onResume(r2, r3);
        if (r3 != EPhase.EPHASE_PKING.getValue()) goto L6;
        addProgressView();
        return;
    }

    public final void setPointScanAnimVisible(boolean r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "iconUrl");
        i r0 = getProgressView();
        if (r0 == null) goto L6;
        r0.q0(r2, r3);
        return;
    }

    public final void updateLabel(@Nullable PkPhaseInfo r5) {
        com.yy.hiyo.pk.video.data.model.h r0 = getPkConfigModel();
        if (r0 == null) goto L7;
        t<m> r1 = r0.z();
        if (r1 == null) goto L7;
        m r2 = r1.f();
    L8:
        String r3 = "";
        if (r2 == null) goto L18;
        String r4 = r2.d();
        if (r4 != null) goto L13;
        r4 = "";
    L13:
        String r6 = r2.b();
        if (r6 == null) goto L17;
        r3 = r6;
    L17:
        String r7 = r3;
        r3 = r4;
    L19:
        i r8 = getProgressView();
        if (r8 == null) goto L23;
        r8.N0(r5, r3, r7);
        return;
    L23:
        return;
    L18:
        com.yy.base.logger.m.l(TAG, "updateLabel pkLevelData == null", new Object[0]);
        r7 = "";
    L7:
        r2 = null;
        goto L8
    }

    public final void updateOtherPkGiftAnimAreaVisibility(long r2, int r4, int r5) {
        if (this.curRightGiftType != r4) goto L5;
        return;
    L5:
        i r0 = getProgressView();
        if (r0 == null) goto L8;
        r0.v0(r2, r4, r5);
    L8:
        this.curRightGiftType = r4;
    }

    public final void updateOwnerPkGiftAnimAreaVisibility(long r2, int r4, int r5) {
        if (this.curLeftGiftType != r4) goto L5;
        return;
    L5:
        i r0 = getProgressView();
        if (r0 == null) goto L8;
        r0.x0(r2, r4, r5);
    L8:
        this.curLeftGiftType = r4;
    }
}
