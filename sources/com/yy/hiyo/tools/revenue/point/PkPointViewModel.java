package com.yy.hiyo.tools.revenue.point;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.tools.revenue.point.ui.PkPointView;
import com.yy.hiyo.tools.revenue.report.ReportTrack;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Pair;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PkPointViewModel extends PkPointVM implements f {

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;
    public com.yy.hiyo.channel.pk.point.c f;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ PkPointViewModel a;
        final /* synthetic */ PkPointContext b;

        public a(PkPointViewModel r1, PkPointContext r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isDestroyed() == true) goto L7;
            Ref$BooleanRef r0 = new Ref$BooleanRef();
            LiveData<PkPointStatus> r1 = this.a.getStatus();
            PkPointContext r2 = this.b;
            r1.j(r2, new b(r0, r2, this.a));
            return;
        }
    }

    @SourceDebugExtension
    static final class b<T> implements u {
        final /* synthetic */ Ref$BooleanRef a;
        final /* synthetic */ PkPointContext b;
        final /* synthetic */ PkPointViewModel c;

        b(Ref$BooleanRef r1, PkPointContext r2, PkPointViewModel r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public final void a(PkPointStatus r13) {
            m.l("PkPointViewModel", "observe status " + r13 + ", hasInflated " + this.a.element, new Object[0]);
            YYPlaceHolderView r0 = this.b.k();
            if (Intrinsics.c(r13, PKNone.INSTANCE) == false) goto L17;
            m.l("PkPointViewModel", "remove PkPointView " + r0.getContentView() + ", hasInflated " + this.a.element, new Object[0]);
            View r1 = r0.getContentView();
            if (r1 == null) goto L21;
            if (r1.getParent() == null) goto L21;
            if ((r1.getParent() instanceof ViewGroup) == false) goto L21;
            ViewParent r2 = r1.getParent();     // Catch: Exception -> L12
            Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L12
            ((ViewGroup) r2).removeView(r1);     // Catch: Exception -> L12
        L12:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (g.f == false) goto L21;
            throw e;
        L21:
            if (Intrinsics.c(r13, PkOvertake.INSTANCE) == false) goto L23;
        L24:
            m.l("PkPointViewModel", "触发公屏 " + r13, new Object[0]);
            PkPointViewModel r14 = this.c;
            String r3 = x0.k(R.string.short_tips_pk_point_overtake_msg);
            Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.short…ps_pk_point_overtake_msg)");
            PkPointViewModel.Ze(r14, r3);
            return;
        L23:
            if (Intrinsics.c(r13, PkDefend.INSTANCE) == true) goto L24;
            return;
        L17:
            Ref$BooleanRef r4 = this.a;
            if (r4.element == true) goto L21;
            r4.element = true;
            PkPointView r5 = new PkPointView(this.b.getContext(), null, 0, 6, null);
            r0.c(r5);
            r5.setPresenter(this.c);
            m.l("PkPointViewModel", "inflate PkPointView " + r5 + ", hasInflated " + this.a.element, new Object[0]);
            goto L21
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Object r1) {
            a((PkPointStatus) r1);
        }
    }

    public PkPointViewModel() {
        this.a = k.b(new PkPointViewModel$model$2(this));
        this.b = k.b(new PkPointViewModel$status$2(this));
        this.c = k.b(new PkPointViewModel$luckBag$2(this));
        this.d = k.b(new PkPointViewModel$pkBarIcon$2(this));
    }

    public static final /* synthetic */ d Xe(PkPointViewModel r0) {
        return r0.af();
    }

    public static final /* synthetic */ void Ye(PkPointViewModel r0, CharSequence r1) {
        r0.ef(r1);
    }

    public static final /* synthetic */ void Ze(PkPointViewModel r0, CharSequence r1) {
        r0.ff(r1);
    }

    private final d af() {
        return (d) this.a.getValue();
    }

    private final void cf() {
        af().E4(new PkPointViewModel$initGrabListener$1(this));
    }

    private final void ef(CharSequence r4) {
        m.l("PkPointViewModel", "sendMsg " + r4, new Object[0]);
        getMvpContext().l().sendMsg(r4, com.yy.appbase.account.b.n());
    }

    private final void ff(CharSequence r4) {
        m.l("PkPointViewModel", "sendSystemMsg " + r4, new Object[0]);
        getMvpContext().l().sendMsg(r4, -1);
    }

    @Override // com.yy.hiyo.channel.pk.point.c
    public void Bc(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.ICON);
        bf().Bc(r7);
        com.yy.hiyo.tools.revenue.point.a r8 = getMvpContext().h();
        ReportTrack r0 = ReportTrack.a;
        if ((getStatus().f() instanceof PkDefend) == false) goto L5;
        String r1 = "2";
    L6:
        r0.q(r1, r8.c(), r8.b(), r8.a());
        return;
    L5:
        r1 = "1";
        goto L6
    }

    @Override // com.yy.hiyo.tools.revenue.point.e
    @NotNull
    public LiveData<Pair<PkLuckBag, c>> X0() {
        return (LiveData) this.c.getValue();
    }

    @Override // com.yy.hiyo.tools.revenue.point.e
    @NotNull
    public LiveData<String> a8() {
        return (LiveData) this.d.getValue();
    }

    @NotNull
    public final com.yy.hiyo.channel.pk.point.c bf() {
        com.yy.hiyo.channel.pk.point.c r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("pkBar");
        return null;
    }

    @SuppressLint({"NoChineseForFile"})
    public void df(@NotNull PkPointContext r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.onInit(r4);
        cf();
        com.yy.base.taskexecutor.u.X(new a(this, r4), 2000);
    }

    @Override // com.yy.hiyo.tools.revenue.point.f
    @NotNull
    public View getGiftIcon() {
        return getMvpContext().g().invoke();
    }

    @Override // com.yy.hiyo.tools.revenue.point.e
    @NotNull
    public LiveData<PkPointStatus> getStatus() {
        return (LiveData) this.b.getValue();
    }

    public final void gf(@NotNull com.yy.hiyo.channel.pk.point.c r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    @Override // com.yy.hiyo.channel.pk.point.c
    public void o5() {
        bf().o5();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        df((PkPointContext) r1);
    }

    @Override // com.yy.hiyo.tools.revenue.point.f
    public void updateGiftBoxIcon(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
        getMvpContext().l().updateGiftBoxIcon(r2, r3);
    }
}
