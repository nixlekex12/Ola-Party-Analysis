package com.yy.hiyo.channel.plugins.audiopk.pk.point;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.pk.point.b;
import com.yy.hiyo.channel.pk.point.c;
import com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.audiopk.room.bottombar.AudioPkBottomPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PkPointProxyPresenter extends AbsAudioPkPresenter implements t, b {

    @Nullable
    private com.yy.hiyo.channel.pk.point.a h;

    @Nullable
    private Runnable i;

    public static final class a implements c {
        a() {
        }

        @Override // com.yy.hiyo.channel.pk.point.c
        public void Bc(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
            m.l("PkPointProxyPresenter", "startPkBarAnim " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.pk.point.c
        public void o5() {
            m.l("PkPointProxyPresenter", "stopPkBarAnim", new Object[0]);
        }
    }

    public PkPointProxyPresenter() {
    }

    private final void delayStopPkPoint(long r4) {
        if (this.h != null) goto L5;
        return;
    L5:
        m.l("PkPointProxyPresenter", "delayStopPkPoint", new Object[0]);
        Runnable r0 = this.i;
        if (r0 == null) goto L8;
        u.Z(r0);
    L8:
        Runnable r1 = new com.yy.hiyo.channel.plugins.audiopk.pk.point.a(this);
        this.i = r1;
        u.X(r1, r4);
    }

    public static /* synthetic */ void qf(PkPointProxyPresenter r0) {
        uf(r0);
    }

    public static final /* synthetic */ void rf(PkPointProxyPresenter r0) {
        r0.stopPkPoint();
    }

    private final com.yy.hiyo.channel.pk.point.a sf(String r10, b r11, final View r12, Function0<Unit> r13) {
        return ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).nf(vf(), new PkPointProxyPresenter$createPkPointModule$1(r12), r10, getChannel().getOwnerUid(), r11, r13);
    }

    private final void startPkPoint(String r5) {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (this.h == null) goto L11;
        Runnable r0 = this.i;
        if (r0 == null) goto L10;
        u.Z(r0);
    L10:
        this.i = null;
    L11:
        StringBuilder r1 = new StringBuilder();
        r1.append("startPkPoint ");
        r1.append(r5);
        r1.append(", ");
        if (this.h == null) goto L14;
        boolean r2 = true;
    L15:
        r1.append(r2);
        m.l("PkPointProxyPresenter", r1.toString(), new Object[0]);
        View r3 = ((BottomPresenter) getPresenter(BottomPresenter.class)).ng();
        if (r3 != null) goto L19;
        m.l("PkPointProxyPresenter", "startPkPoint giftIconView is null", new Object[0]);
        return;
    L19:
        com.yy.hiyo.channel.pk.point.a r6 = sf(r5, this, r3, new PkPointProxyPresenter$startPkPoint$module$1(this));
        r6.a(new a());
        this.h = r6;
        z.i().p(com.yy.appbase.notify.a.I, this);
        return;
    L14:
        r2 = false;
        goto L15
    }

    private final void stopPkPoint() {
        m.l("PkPointProxyPresenter", "stopPkPoint", new Object[0]);
        com.yy.hiyo.channel.pk.point.a r0 = this.h;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.h = null;
        Runnable r1 = this.i;
        if (r1 == null) goto L8;
        u.Z(r1);
    L8:
        this.i = null;
        z.i().t(com.yy.appbase.notify.a.I, this);
    }

    static /* synthetic */ void tf(PkPointProxyPresenter r0, long r1, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
    L5:
        r0.delayStopPkPoint(r1);
    }

    private static final void uf(PkPointProxyPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.stopPkPoint();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final YYPlaceHolderView vf() {
        ViewGroup r0 = ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).pf();
        if (r0 == null) goto L5;
        View r2 = r0.findViewById(R.id.pkPointHolder);
    L7:
        if ((r2 instanceof YYPlaceHolderView) == true) goto L24;
        if (r2 != null) goto L10;
    L20:
        FragmentActivity r3 = ((AudioPkContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        YYPlaceHolderView r4 = new YYPlaceHolderView(r3);
        r4.setId(R.id.pkPointHolder);
        if (r0 == null) goto L27;
        r0.addView(r4, -1, -1);
        return r4;
    L27:
        return r4;
    L10:
        if (r2.getParent() == null) goto L20;
        if ((r2.getParent() instanceof ViewGroup) == false) goto L20;
        ViewParent r5 = r2.getParent();     // Catch: Exception -> L15
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L15
        ((ViewGroup) r5).removeView(r2);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L20;
        throw e;
    L24:
        return (YYPlaceHolderView) r2;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r5) {
        Intrinsics.checkNotNullParameter(r5, "notify");
        if (r5.a != com.yy.appbase.notify.a.I) goto L17;
        StringBuilder r0 = new StringBuilder();
        r0.append("notify CHANNEL_EXITED ");
        r0.append(r5.b);
        r0.append(", pkPointModule.cid ");
        com.yy.hiyo.channel.pk.point.a r1 = this.h;
        String r2 = null;
        if (r1 == null) goto L7;
        String r3 = r1.x();
    L8:
        r0.append(r3);
        r0.append(", ");
        r0.append(this);
        m.l("PkPointProxyPresenter", r0.toString(), new Object[0]);
        Object r6 = r5.b;
        if ((r6 instanceof String) == false) goto L18;
        com.yy.hiyo.channel.pk.point.a r4 = this.h;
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

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        delayStopPkPoint(0);
        super.onDestroy();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkShowResult(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        super.onPkShowResult(r4);
        tf(this, 0, 1, null);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkStart(r2);
        startPkPoint(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPking(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPking(r2);
        if (this.h != null) goto L6;
        startPkPoint(r2);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.pk.point.b
    public void sendMsg(@NotNull CharSequence r9, long r10) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
        m.l("PkPointProxyPresenter", "sendMsg msg " + r9 + ", from " + r10, new Object[0]);
        j r1 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        Intrinsics.e(r1);
        if (r10 > 0) goto L7;
        BaseImMsg r11 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().y(r9.toString());
    L5:
        r1.b8(r11);
        return;
    L7:
        if (r10 != com.yy.appbase.account.b.n()) goto L10;
        r1.w6(((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().Q("", r9, ((AudioPkContext) getMvpContext()).getChannel().t3().d4()));
        return;
    L10:
        if (r10 != ((AudioPkContext) getMvpContext()).getChannel().getOwnerUid()) goto L12;
        r1.V1(r9.toString());
        return;
    L12:
        m.d("PkBehavior", "sendMsg msg " + r9 + ", from " + r10, new Object[0]);
        r11 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().j("", r9, 0, r10);
        goto L5
    }

    @Override // com.yy.hiyo.channel.pk.point.b
    public void updateGiftBoxIcon(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.ICON);
        m.l("PkPointProxyPresenter", "updateGiftBoxIcon icon " + r4 + ", rewardId " + r5, new Object[0]);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((AudioPkBottomPresenter) getPresenter(AudioPkBottomPresenter.class)).vj(r4, r5);
    }
}
