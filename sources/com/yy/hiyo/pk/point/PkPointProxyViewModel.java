package com.yy.hiyo.pk.point;

import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.pk.point.b;
import com.yy.hiyo.channel.pk.point.c;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.d;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.i;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.business.progress.PkProgressPresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.show.api.pk.EPhase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class PkPointProxyViewModel extends PkBasePresenter implements t, b {

    @Nullable
    private com.yy.hiyo.channel.pk.point.a pkPointModule;

    @Nullable
    private Runnable stopTask;

    public static final class a implements c {
        final /* synthetic */ PkPointProxyViewModel a;

        a(PkPointProxyViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.pk.point.c
        public void Bc(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.ICON);
            m.l("PkPoint.ProxyViewModel", "startPkBarAnim " + r4, new Object[0]);
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ((PkProgressPresenter) this.a.getPresenter(PkProgressPresenter.class)).setPointScanAnimVisible(true, r4);
        }

        @Override // com.yy.hiyo.channel.pk.point.c
        public void o5() {
            m.l("PkPoint.ProxyViewModel", "stopPkBarAnim", new Object[0]);
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            BasePresenter r1 = this.a.getPresenter(PkProgressPresenter.class);
            Intrinsics.checkNotNullExpressionValue(r1, "getPresenter(PkProgressPresenter::class.java)");
            PkProgressPresenter.setPointScanAnimVisible$default((PkProgressPresenter) r1, false, null, 2, null);
        }
    }

    public PkPointProxyViewModel(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
    }

    public static /* synthetic */ void Xe(PkPointProxyViewModel r0) {
        delayStopPkPoint$lambda$0(r0);
    }

    public static final /* synthetic */ void access$stopPkPoint(PkPointProxyViewModel r0) {
        r0.stopPkPoint();
    }

    private final void delayStopPkPoint(long r4) {
        if (this.pkPointModule != null) goto L5;
        return;
    L5:
        m.l("PkPoint.ProxyViewModel", "delayStopPkPoint", new Object[0]);
        Runnable r0 = new com.yy.hiyo.pk.point.a(this);
        u.Z(this.stopTask);
        u.X(r0, r4);
        this.stopTask = r0;
    }

    static /* synthetic */ void delayStopPkPoint$default(PkPointProxyViewModel r0, long r1, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = 60000;
    L5:
        r0.delayStopPkPoint(r1);
    }

    private static final void delayStopPkPoint$lambda$0(PkPointProxyViewModel r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.stopPkPoint();
    }

    private final void startPkPoint(String r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("startPkPoint ");
        r0.append(r4);
        r0.append(", ");
        if (this.pkPointModule == null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        m.l("PkPoint.ProxyViewModel", r0.toString(), new Object[0]);
        if (this.pkPointModule == null) goto L9;
        return;
    L9:
        com.yy.hiyo.channel.pk.point.a r5 = getCreateParam().getBehavior().c(r4, this, new PkPointProxyViewModel$startPkPoint$module$1(this));
        r5.a(new a(this));
        this.pkPointModule = r5;
        z.i().p(com.yy.appbase.notify.a.I, this);
        return;
    L5:
        r1 = false;
        goto L6
    }

    private final void stopPkPoint() {
        m.l("PkPoint.ProxyViewModel", "stopPkPoint", new Object[0]);
        com.yy.hiyo.channel.pk.point.a r0 = this.pkPointModule;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.pkPointModule = null;
        u.Z(this.stopTask);
        this.stopTask = null;
        z.i().t(com.yy.appbase.notify.a.I, this);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    /* JADX INFO: renamed from: getLifeCycleOwner */
    public /* bridge */ /* synthetic */ i mo770getLifeCycleOwner() {
        return d.a(this);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getPresenter(Class r1) {
        return d.b(this, r1);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e
    public /* bridge */ /* synthetic */ h getPresenterContext() {
        return d.c(this);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return d.d(this, r1);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r5) {
        Intrinsics.checkNotNullParameter(r5, "notify");
        if (r5.a != com.yy.appbase.notify.a.I) goto L17;
        StringBuilder r0 = new StringBuilder();
        r0.append("notify CHANNEL_EXITED ");
        r0.append(r5.b);
        r0.append(", pkPointModule.cid ");
        com.yy.hiyo.channel.pk.point.a r1 = this.pkPointModule;
        String r2 = null;
        if (r1 == null) goto L7;
        String r3 = r1.x();
    L8:
        r0.append(r3);
        r0.append(", ");
        r0.append(this);
        m.l("PkPoint.ProxyViewModel", r0.toString(), new Object[0]);
        Object r6 = r5.b;
        if ((r6 instanceof String) == false) goto L18;
        com.yy.hiyo.channel.pk.point.a r4 = this.pkPointModule;
        if (r4 == null) goto L14;
        r2 = r4.x();
    L14:
        if (Intrinsics.c(r6, r2) == false) goto L19;
        stopPkPoint();
        return;
    L19:
        return;
    L18:
        return;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        m.l("PkPoint.ProxyViewModel", "onDestroy " + this, new Object[0]);
        delayStopPkPoint$default(this, 0, 1, null);
        super.onDestroy();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkEnd(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        super.onPkEnd(r4);
        delayStopPkPoint$default(this, 0, 1, null);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkStart(r2);
        startPkPoint(r2);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onResume(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onResume(r2, r3);
        if (r3 < EPhase.EPHASE_PKING.getValue()) goto L6;
        startPkPoint(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.pk.point.b
    public void sendMsg(@NotNull CharSequence r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        m.l("PkPoint.ProxyViewModel", "sendMsg msg " + r4 + ", from " + r5, new Object[0]);
        getCreateParam().getBehavior().sendMsg(r4, r5);
    }

    @Override // com.yy.hiyo.channel.pk.point.b
    public void updateGiftBoxIcon(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.ICON);
        m.l("PkPoint.ProxyViewModel", "updateGiftBoxIcon icon " + r4 + ", rewardId " + r5, new Object[0]);
        getCreateParam().getBehavior().e(r4, r5);
    }
}
