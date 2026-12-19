package com.yy.hiyo.channel.plugins.audiopk.pk.timer;

import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import biz.UserInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.AudioPkReportTrack;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.pk.base.audio.bean.f;
import com.yy.weight.YYPlaceHolderView;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class PkTimerPresenter extends AbsAudioPkPresenter implements e {

    @NotNull
    private final j h;

    @Nullable
    private PkTimerView i;

    @Nullable
    private Runnable j;

    @Nullable
    private Runnable k;
    private long l;

    public PkTimerPresenter() {
        this.h = k.b(PkTimerPresenter$mViewEnable$2.INSTANCE);
    }

    private final void Af(String r12, long r13) {
        long r0 = SystemClock.elapsedRealtime();
        AudioPkReportTrack r2 = AudioPkReportTrack.a;
        long r4 = (r0 - r2.t()) / ((long) 1000);
        if (r4 <= 0) goto L6;
        r2.B(e(), r4, r12, com.yy.appbase.account.b.n(), r13);
        return;
    }

    private static final void Bf(PkTimerPresenter r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        if (r2.booleanValue() == false) goto L10;
        r1.Kf(r1.jf().getPkSeatAlert());
        if (r1.jf().getPkState() != 100) goto L7;
        boolean r3 = true;
    L8:
        r1.Cf(r3);
        return;
    L7:
        r3 = false;
        goto L8
    }

    private final void Cf(boolean r7) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (r7 == false) goto L13;
        PkTimerView r8 = this.i;
        if (r8 == null) goto L10;
        r8.setVisibility(0);
    L10:
        long r0 = jf().getStateLeftSeconds();
        this.l = SystemClock.elapsedRealtime() + (((long) 1000) * r0);
        if (r0 <= 0) goto L19;
        Gf();
        return;
    L19:
        return;
    L13:
        PkTimerView r9 = this.i;
        if (r9 == null) goto L17;
        r9.setVisibility(8);
    L17:
        If();
    }

    private final void Df(boolean r2) {
        if (this.i == null) goto L5;
        Cf(r2);
        return;
    L5:
        wf().q(Boolean.TRUE);
    }

    private final void Ef(long r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        uf();
        if (this.k != null) goto L8;
        this.k = new a(this);
    L8:
        u.X(this.k, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Ff(PkTimerPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.isDestroyed() == false) goto L5;
    L9:
        m.l("FTAPk_PkTimerPresenter", "change state time out, isDestroyed:" + r4.isDestroyed(), new Object[0]);
        return;
    L5:
        if (r4.jf().getPkState() == 500) goto L9;
        m.l("FTAPk_PkTimerPresenter", "change state time out, state:" + r4.jf().getPkState() + ", req", new Object[0]);
        com.yy.hiyo.pk.base.audio.d.a.b(((AudioPkContext) r4.getMvpContext()).o(), r4.e(), null, 2, null);
    }

    private final void Gf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Runnable r0 = this.j;
        if (r0 != null) goto L8;
        this.j = new c(this);
    L9:
        Jf();
        u.X(this.j, 999);
        return;
    L8:
        u.Z(r0);
        goto L9
    }

    private static final void Hf(PkTimerPresenter r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.isDestroyed() == false) goto L6;
        return;
    L6:
        if (r5.Jf() <= 0) goto L9;
        u.X(r5.j, 999);
        return;
    }

    private final void If() {
        Runnable r0 = this.j;
        if (r0 == null) goto L5;
        u.Z(r0);
    L5:
        this.j = null;
    }

    private final long Jf() {
        long r0 = (this.l - SystemClock.elapsedRealtime()) / ((long) 1000);
        PkTimerView r3 = this.i;
        if (r0 <= 0) goto L8;
        if (r3 == null) goto L12;
        r3.X(r0);
        if (r3.getVisibility() == 0) goto L12;
        r3.setVisibility(0);
    L12:
        return r0;
    L8:
        if (r3 == null) goto L11;
        r3.setVisibility(8);
    L11:
        m.l("FTAPk_PkTimerPresenter", "timer end!", new Object[0]);
        goto L12
    }

    private final void Kf(com.yy.hiyo.pk.base.audio.bean.k r7) {
        Long r0 = null;
        if (r7 == null) goto L5;
        Long r1 = Long.valueOf(r7.d());
    L7:
        if (CommonExtensionsKt.p(r1) <= 0) goto L16;
        if (r7 == null) goto L11;
        r0 = Long.valueOf(r7.e());
    L11:
        if (CommonExtensionsKt.p(r0) <= 0) goto L16;
        PkTimerView r8 = this.i;
        if (r8 == null) goto L22;
        float r2 = 0.5f;
    L20:
        r8.setAlpha(r2);
        return;
    L22:
        return;
    L16:
        r8 = this.i;
        if (r8 == null) goto L23;
        r2 = 1.0f;
        goto L20
    L23:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void qf(PkTimerPresenter r0) {
        Ff(r0);
    }

    public static /* synthetic */ void rf(PkTimerPresenter r0) {
        Hf(r0);
    }

    public static /* synthetic */ void sf(PkTimerPresenter r0, Boolean r1) {
        Bf(r0, r1);
    }

    public static /* synthetic */ void tf(PkTimerPresenter r0, com.yy.hiyo.pk.base.audio.bean.k r1) {
        zf(r0, r1);
    }

    private final void uf() {
        Runnable r0 = this.k;
        if (r0 == null) goto L6;
        u.Z(r0);
        return;
    }

    private final void vf() {
        AudioPkReportTrack r0 = AudioPkReportTrack.a;
        if (r0.t() > 0) goto L5;
    L16:
        r0.w(0);
        r0.v("");
        return;
    L5:
        if (Intrinsics.c(e(), r0.s()) == false) goto L16;
        com.yy.hiyo.pk.base.audio.bean.m r1 = jf().getOtherTeam();
        if (r1 == null) goto L11;
        UserInfo r2 = r1.c();
        if (r2 == null) goto L11;
        Long r3 = r2.uid;
    L12:
        if (r3 != null) goto L14;
        long r4 = getChannel().getOwnerUid();
    L15:
        Af("1", r4);
        goto L16
    L14:
        r4 = r3.longValue();
    L11:
        r3 = null;
        goto L12
    }

    private final t<Boolean> wf() {
        return (t) this.h.getValue();
    }

    private static final void zf(PkTimerPresenter r1, com.yy.hiyo.pk.base.audio.bean.k r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        r1.Kf(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void T5(@NotNull String r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "pkId");
        if (r3 != 100) goto L5;
        boolean r4 = true;
    L6:
        Df(r4);
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        If();
        uf();
        this.k = null;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkShowResult(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        m.l("FTAPk_PkTimerPresenter", "Timer dismiss: onPkShowResult:" + this.l, new Object[0]);
        Df(false);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        Df(false);
        vf();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPking(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        Df(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "container");
        if ((r8 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r2 = ((AudioPkContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        PkTimerView r0 = new PkTimerView(r2, null, 0, 6, null);
        this.i = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r8).c(r0);
        Df(false);
        PkTimerView r9 = this.i;
        Intrinsics.e(r9);
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r1 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        int r3 = r1.x();
        com.yy.hiyo.pk.base.audio.bean.m r4 = ((AudioPkContext) getMvpContext()).n().getOwnTeam();
        if (r4 == null) goto L8;
        int r5 = r4.d();
    L9:
        r9.setPkTheme(r1.F(r3, r5));
        wf().j(getMvpContext(), new b(this));
        yf();
        return;
    L8:
        r5 = TeamTheme.TEAM_THEME_NONE.getValue();
        goto L9
    }

    protected void xf(@NotNull f r10) {
        Intrinsics.checkNotNullParameter(r10, "it");
        if (r10.a() != 100) goto L6;
        this.l = SystemClock.elapsedRealtime() + (r10.b() * ((long) 1000));
    L6:
        if (r10.a() != 99) goto L8;
    L13:
        Ef((r10.b() + ((long) 2)) * ((long) 1000));
        return;
    L8:
        if (r10.a() == 100) goto L13;
        if (r10.a() == 300) goto L13;
        if (r10.a() == 301) goto L13;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    protected void yf() {
        com.yy.hiyo.pk.base.audio.b r0 = kf();
        if (r0 == null) goto L7;
        LiveData<com.yy.appbase.eventobserver.a<f>> r1 = r0.d();
        if (r1 == null) goto L7;
        r1.j(getMvpContext(), new com.yy.appbase.eventobserver.b(new PkTimerPresenter$registerDataObserve$1(this)));
    L7:
        com.yy.hiyo.pk.base.audio.b r2 = kf();
        if (r2 == null) goto L13;
        t<com.yy.hiyo.pk.base.audio.bean.k> r3 = r2.c();
        if (r3 == null) goto L14;
        r3.j(getMvpContext(), new d(this));
        return;
    L14:
        return;
    }
}
