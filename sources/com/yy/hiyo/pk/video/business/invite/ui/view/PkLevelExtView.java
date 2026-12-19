package com.yy.hiyo.pk.video.business.invite.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.base.g;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.hiyo.pk.databinding.m;
import com.yy.hiyo.pk.video.business.invite.IInviteCallback;
import com.yy.hiyo.pk.video.business.invite.ui.view.award.PkAwardPagerView;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import com.yy.weight.extensions.k;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.pksys.StageLv;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkLevelExtView implements com.yy.hiyo.pk.video.business.invite.ui.c {

    @NotNull
    private final Context a;

    @NotNull
    private final m b;

    @Nullable
    private final IInviteCallback c;

    @NotNull
    private final List<WeakReference<CommonEffectsPlayer>> d;

    @NotNull
    private final a f;

    @Nullable
    private PkHistoryRecordView g;

    @Nullable
    private PkAwardPagerView h;

    @Nullable
    private PkHelpIntroView i;

    @Nullable
    private com.yy.hiyo.pk.video.data.entity.d j;

    public PkLevelExtView(@NotNull Context r2, @NotNull m r3, @Nullable IInviteCallback r4, @NotNull List<WeakReference<CommonEffectsPlayer>> r5, @NotNull a r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "binding");
        Intrinsics.checkNotNullParameter(r5, "cacheViews");
        Intrinsics.checkNotNullParameter(r6, "onShowListener");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
    }

    static /* synthetic */ void B(PkLevelExtView r0, View r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 1;
    L5:
        r0.z(r1, r2);
    }

    public static /* synthetic */ void a(PkLevelExtView r0, View r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void c(PkLevelExtView r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void e(PkLevelExtView r0, View r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void f(PkLevelExtView r0, View r1) {
        w(r0, r1);
    }

    public static final /* synthetic */ m i(PkLevelExtView r0) {
        return r0.b;
    }

    public static final /* synthetic */ PkAwardPagerView k(PkLevelExtView r0) {
        return r0.h;
    }

    public static final /* synthetic */ PkHelpIntroView l(PkLevelExtView r0) {
        return r0.i;
    }

    public static final /* synthetic */ PkHistoryRecordView m(PkLevelExtView r0) {
        return r0.g;
    }

    private final long n() {
        com.yy.hiyo.pk.video.data.entity.d r0 = this.j;
        if (r0 == null) goto L7;
        StageLv r1 = r0.b();
        if (r1 == null) goto L7;
        Long r2 = r1.stage;
    L8:
        if (r2 != null) goto L11;
        return 0;
    L11:
        return r2.longValue();
    L7:
        r2 = null;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o(int r6) {
        PkReportTrack r0 = PkReportTrack.a;
        r0.e(n());
        PkHelpIntroView r1 = this.i;
        AttributeSet r2 = null;
        Object[] r3 = 0;
        if (r1 != null) goto L5;
        Boolean r4 = null;
    L11:
        if (com.yy.appbase.extension.a.a(r4) == false) goto L14;
        return;
    L14:
        if (this.i != null) goto L16;
        PkHelpIntroView r5 = new PkHelpIntroView(this.a, r2, 2, r3 == true ? 1 : 0);
        this.i = r5;
        Intrinsics.e(r5);
        r5.setOnBackListener(new b(this));
    L16:
        z(this.i, r6);
        r0.Y(n());
        this.b.c.showLoading();
        IInviteCallback r7 = this.c;
        if (r7 == null) goto L20;
        r7.reqPkExplain(new PkLevelExtView$handleClickHelper$2(this));
        return;
    L20:
        return;
    L5:
        if (r1.getVisibility() != 0) goto L7;
        boolean r8 = true;
    L8:
        r4 = Boolean.valueOf(r8);
        goto L11
    L7:
        r8 = false;
        goto L8
    }

    private static final void p(PkLevelExtView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.s();
    }

    private final void r() {
        PkAwardPagerView r0 = this.h;
        if (r0 == null) goto L5;
        ViewParent r1 = r0.getParent();
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        PkAwardPagerView r2 = this.h;
        if (r2 == null) goto L21;
        k.E(r2);
        if (r2.getParent() != null) goto L13;
        return;
    L13:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L25;
        ViewParent r3 = r2.getParent();     // Catch: Exception -> L16
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L16
        ((ViewGroup) r3).removeView(r2);     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (g.f == false) goto L27;
        throw e;
    L27:
        return;
    L25:
        return;
    L21:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void s() {
        PkHelpIntroView r0 = this.i;
        if (r0 == null) goto L5;
        ViewParent r1 = r0.getParent();
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        PkHelpIntroView r2 = this.i;
        if (r2 == null) goto L21;
        k.E(r2);
        if (r2.getParent() != null) goto L13;
        return;
    L13:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L25;
        ViewParent r3 = r2.getParent();     // Catch: Exception -> L16
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L16
        ((ViewGroup) r3).removeView(r2);     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (g.f == false) goto L27;
        throw e;
    L27:
        return;
    L25:
        return;
    L21:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void t() {
        PkHistoryRecordView r0 = this.g;
        if (r0 == null) goto L5;
        ViewParent r1 = r0.getParent();
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        PkHistoryRecordView r2 = this.g;
        if (r2 == null) goto L21;
        k.E(r2);
        if (r2.getParent() != null) goto L13;
        return;
    L13:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L25;
        ViewParent r3 = r2.getParent();     // Catch: Exception -> L16
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L16
        ((ViewGroup) r3).removeView(r2);     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (g.f == false) goto L27;
        throw e;
    L27:
        return;
    L25:
        return;
    L21:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void u(PkLevelExtView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.r();
    }

    private static final void v(PkLevelExtView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.o(2);
    }

    private static final void w(PkLevelExtView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.t();
    }

    private final void z(View r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getParent() != null) goto L6;
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -1);
        this.b.b().addView(r3, r4, r0);
    L6:
        k.Y(r3);
        this.f.a();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.c
    public void M(boolean r12) {
        PkReportTrack r0 = PkReportTrack.a;
        r0.h(n());
        PkAwardPagerView r1 = this.h;
        if (r1 != null) goto L5;
        Boolean r2 = null;
    L11:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L14;
        return;
    L14:
        if (this.h != null) goto L16;
        PkAwardPagerView r3 = new PkAwardPagerView(this.a, this.d, null, 4, null);
        this.h = r3;
        Intrinsics.e(r3);
        r3.setOnBackListener(new d(this));
        r3.setOnRuleClickListener(new e(this));
    L16:
        B(this, this.h, 0, 2, null);
        r0.a0(n());
        PkAwardPagerView r4 = this.h;
        if (r4 == null) goto L19;
        r4.setNavBackVisible(!r12);
    L19:
        this.b.c.showLoading();
        com.yy.hiyo.pk.video.data.entity.d r13 = this.j;
        if (r13 == null) goto L24;
        PkAwardPagerView r5 = this.h;
        if (r5 == null) goto L24;
        r5.setPkLevelInfo(r13);
    L24:
        IInviteCallback r14 = this.c;
        if (r14 == null) goto L28;
        r14.reqPkStageRewards(new PkLevelExtView$onClickPkAwardInfo$3(this));
        return;
    L28:
        return;
    L5:
        if (r1.getVisibility() != 0) goto L7;
        boolean r6 = true;
    L8:
        r2 = Boolean.valueOf(r6);
        goto L11
    L7:
        r6 = false;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.pk.video.business.invite.ui.c
    public void g() {
        PkReportTrack r0 = PkReportTrack.a;
        r0.f(n());
        PkHistoryRecordView r1 = this.g;
        AttributeSet r3 = null;
        Object[] r4 = 0;
        if (r1 != null) goto L5;
        Boolean r2 = null;
    L11:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L13;
        return;
    L13:
        int r5 = 2;
        if (this.g != null) goto L16;
        PkHistoryRecordView r6 = new PkHistoryRecordView(this.a, r3, r5, r4 == true ? 1 : 0);
        this.g = r6;
        Intrinsics.e(r6);
        r6.setOnBackListener(new c(this));
    L16:
        B(this, this.g, 0, 2, null);
        r0.Z(n());
        this.b.c.showLoading();
        IInviteCallback r7 = this.c;
        if (r7 == null) goto L20;
        r7.reqPkHistoryRecord(new PkLevelExtView$onClickPkHistoryRecord$2(this));
        return;
    L20:
        return;
    L5:
        if (r1.getVisibility() != 0) goto L7;
        boolean r8 = true;
    L8:
        r2 = Boolean.valueOf(r8);
        goto L11
    L7:
        r8 = false;
        goto L8
    }

    public final void q() {
        t();
        r();
        s();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.c
    public void x() {
        o(1);
    }

    public final void y(@Nullable com.yy.hiyo.pk.video.data.entity.d r1) {
        this.j = r1;
    }
}
