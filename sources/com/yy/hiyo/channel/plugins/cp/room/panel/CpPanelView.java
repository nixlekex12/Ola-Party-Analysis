package com.yy.hiyo.channel.plugins.cp.room.panel;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.i;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.cp.base.bean.CpModuleData;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.mvp.base.h;
import com.yy.pushsvc.BuildConfig;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Arrays;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CpPanelView extends YYConstraintLayout {

    @NotNull
    public static final a q = null;

    @NotNull
    private final e d;

    @NotNull
    private final com.yy.hiyo.channel.plugins.cp.databinding.a f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @Nullable
    private com.yy.hiyo.cp.base.bean.a h;
    private long i;
    private boolean j;
    private final double k;

    @NotNull
    private final j l;
    private double m;

    @NotNull
    private final j n;

    @NotNull
    private final j o;

    @NotNull
    private final j p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        q = new a(null);
    }

    public CpPanelView(@NotNull final h r6, @NotNull e r7) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "callback");
        super(r6.getContext());
        this.d = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.cp.databinding.a r9 = com.yy.hiyo.channel.plugins.cp.databinding.a.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…anelViewBinding::inflate)");
        this.f = r9;
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.g = r0;
        this.k = (((double) a1.f().m()) * 0.25d) * 0.55d;
        this.l = k.b(new CpPanelView$timer$2(this));
        this.n = k.b(new CpPanelView$stayCpSeatTimeRunnable$2(this));
        this.o = k.b(new CpPanelView$showAnim$2(this));
        this.p = k.b(new CpPanelView$hiddenAnim$2(this, r6));
        YYTextView r10 = r9.d;
        FontUtils.FontType r2 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r10, FontUtils.b(r2));
        YYTextView r11 = r9.c;
        FontUtils.FontType r3 = FontUtils.FontType.ROBOTO_REGULAR;
        FontUtils.d(r11, FontUtils.b(r3));
        FontUtils.d(r9.l, FontUtils.b(r3));
        FontUtils.d(r9.m, FontUtils.b(r2));
        FontUtils.d(r9.b, FontUtils.b(r2));
        FontUtils.d(r9.n, FontUtils.b(r2));
        FontUtils.d(r9.h, FontUtils.b(r3));
        FontUtils.d(r9.g, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        r0.d(((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq());
        r9.g.setOnClickListener(new b(this));
        getStayCpSeatTimeRunnable().c(this);
        r9.getRoot().setAlpha(0.0f);
        DyResLoader r12 = DyResLoader.a;
        YYSvgaImageView r4 = r9.k;
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.channel.plugins.cp.d.b;
        Intrinsics.checkNotNullExpressionValue(r5, "cp_heart_wave");
        r12.m(r4, r5, false);
        YYSvgaImageView r13 = r9.o;
        Intrinsics.checkNotNullExpressionValue(r5, "cp_heart_wave");
        r12.m(r13, r5, false);
        YYSvgaImageView r14 = r9.i;
        com.yy.hiyo.dyres.inner.d r15 = com.yy.hiyo.channel.plugins.cp.d.a;
        Intrinsics.checkNotNullExpressionValue(r15, "cp_heart_floating");
        r12.m(r14, r15, true);
        m.l("CpPanelView", "init", new Object[0]);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r16 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r9 = com.yy.hiyo.channel.plugins.cp.databinding.a.b(r16, this);
        goto L7
    }

    private final void C3() {
        com.yy.hiyo.cp.base.bean.a r0 = this.h;
        if (r0 != null) goto L6;
        getTimer().i();
        return;
    L6:
        Intrinsics.e(r0);
        if (r0.l() == false) goto L9;
        getTimer().i();
        this.f.l.setVisibility(4);
        this.f.b.setVisibility(8);
        this.f.m.setText(x0.k(R.string.short_tips_cp_limit));
        return;
    L9:
        this.f.l.setVisibility(0);
        this.f.b.setVisibility(0);
        com.yy.hiyo.channel.pk.b r1 = getTimer();
        long r2 = this.i;
        com.yy.hiyo.cp.base.bean.a r3 = this.h;
        Intrinsics.e(r3);
        r1.h(r2 + (r3.a() * ((long) 1000)));
    }

    private final void D3() {
        boolean r4 = false;
        if (this.h != null) goto L5;
        m.l("CpPanelView", "updateData reset", new Object[0]);
        getStayCpSeatTimeRunnable().stop();
        getTimer().i();
        this.f.n.setText("0/0");
        this.f.b.setText("+0");
        this.f.h.setText("");
        this.f.m.setText(y3(0));
        this.f.d.setText(y3(0));
        return;
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("updateData data:");
        com.yy.hiyo.cp.base.bean.a r5 = this.h;
        if (r5 == null) goto L8;
        String r6 = r5.toString();
    L9:
        r0.append(r6);
        m.l("CpPanelView", r0.toString(), new Object[0]);
        this.i = SystemClock.elapsedRealtime();
        C3();
        getStayCpSeatTimeRunnable().start();
        h1 r1 = this.d.getChannel().T2();
        if (r1 != null) goto L12;
    L14:
        YYTextView r2 = this.f.g;
        if (r4 == false) goto L17;
        int r3 = R.string.short_tips_cp_upgrade;
    L18:
        r2.setText(x0.k(r3));
        com.yy.hiyo.cp.base.bean.a r7 = this.h;
        Intrinsics.e(r7);
        long r8 = r7.h();
        if (r8 > 0) goto L21;
        return;
    L21:
        RecycleImageView r9 = this.f.f;
        com.yy.hiyo.cp.base.bean.a r10 = this.h;
        Intrinsics.e(r10);
        g.D(r9, r10.g(), a1.f().j(), a1.f().j(), R.drawable.icon_cp_panel_lv1_bg);
        com.yy.hiyo.cp.base.bean.a r11 = this.h;
        Intrinsics.e(r11);
        long r12 = r11.c();
        com.yy.hiyo.cp.base.bean.a r13 = this.h;
        Intrinsics.e(r13);
        long r14 = r12 + r13.d();
        NumberFormat r15 = p1.y(2);
        r15.setRoundingMode(RoundingMode.DOWN);
        this.f.n.setText(p1.u(r14, r15) + '/' + p1.u(r8, r15));
        YYTextView r16 = this.f.b;
        StringBuilder r17 = new StringBuilder();
        r17.append('+');
        com.yy.hiyo.cp.base.bean.a r18 = this.h;
        Intrinsics.e(r18);
        r17.append(r18.j());
        r16.setText(r17.toString());
        YYTextView r19 = this.f.h;
        com.yy.hiyo.cp.base.bean.a r20 = this.h;
        Intrinsics.e(r20);
        r19.setText(r20.i());
        this.f.j.jc(((r14 * ((long) 100)) / r8) * 0.01d);
        return;
    L17:
        r3 = R.string.short_tips_jump_cp;
        goto L18
    L12:
        if (r1.W8() != true) goto L14;
        r4 = true;
        goto L14
    L8:
        r6 = null;
        goto L9
    }

    private final AnimatorSet getHiddenAnim() {
        return (AnimatorSet) this.p.getValue();
    }

    private final AnimatorSet getShowAnim() {
        return (AnimatorSet) this.o.getValue();
    }

    private final i getStayCpSeatTimeRunnable() {
        return (i) this.n.getValue();
    }

    private final com.yy.hiyo.channel.pk.b getTimer() {
        return (com.yy.hiyo.channel.pk.b) this.l.getValue();
    }

    public static /* synthetic */ void r3(CpPanelView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(CpPanelView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        i0 r3 = (i0) ServiceManagerProxy.getService(i0.class);
        com.yy.hiyo.cp.base.bean.a r0 = r1.h;
        if (r0 == null) goto L5;
        String r4 = r0.f();
    L6:
        r3.nO(r4);
        h1 r5 = r1.d.getChannel().T2();
        boolean r6 = false;
        int r7 = 1;
        if (r5 != null) goto L9;
    L11:
        if (r6 == true) goto L14;
        r7 = 2;
    L14:
        com.yy.hiyo.channel.plugins.cp.hiido.a.a.a(r7);
        return;
    L9:
        if (r5.W8() != true) goto L11;
        r6 = true;
        goto L11
    L5:
        r4 = null;
        goto L6
    }

    public static final /* synthetic */ String t3(CpPanelView r0, long r1) {
        return r0.y3(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.cp.databinding.a u3(CpPanelView r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.cp.base.bean.a v3(CpPanelView r0) {
        return r0.h;
    }

    public static final /* synthetic */ long w3(CpPanelView r2) {
        return r2.i;
    }

    private final String y3(long r12) {
        if (r12 <= 3600) goto L5;
        long r6 = r12 / ((long) BuildConfig.VERSION_CODE);
        StringBuilder r8 = new StringBuilder();
        d0 r9 = d0.a;
        String r7 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r6)}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        r8.append(r7);
        r8.append(':');
        String r10 = r8.toString();
    L6:
        long r11 = 60;
        long r13 = (r12 % ((long) BuildConfig.VERSION_CODE)) / r11;
        StringBuilder r1 = new StringBuilder();
        r1.append(r10);
        d0 r14 = d0.a;
        String r15 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r13)}, 1));
        Intrinsics.checkNotNullExpressionValue(r15, "format(format, *args)");
        r1.append(r15);
        r1.append(':');
        String r16 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r12 % r11)}, 1));
        Intrinsics.checkNotNullExpressionValue(r16, "format(format, *args)");
        r1.append(r16);
        return r1.toString();
    L5:
        r10 = "00:";
        goto L6
    }

    public final void B3() {
        if (this.j == false) goto L5;
        return;
    L5:
        this.j = true;
        getShowAnim().start();
        this.f.j.M();
        this.f.k.A();
        this.f.o.A();
        this.f.i.A();
        com.yy.hiyo.channel.plugins.cp.hiido.a r0 = com.yy.hiyo.channel.plugins.cp.hiido.a.a;
        com.yy.hiyo.cp.base.bean.a r1 = this.h;
        long r2 = 0;
        if (r1 == null) goto L8;
        long r4 = r1.k();
    L9:
        com.yy.hiyo.cp.base.bean.a r3 = this.h;
        if (r3 == null) goto L12;
        r2 = r3.e();
    L12:
        r0.d(r4, r2);
        m.l("CpPanelView", "startShowAnim", new Object[0]);
        return;
    L8:
        r4 = 0;
        goto L9
    }

    @NotNull
    public final e getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.h == null) goto L5;
        C3();
    L5:
        getStayCpSeatTimeRunnable().start();
    }

    @KvoMethodAnnotation(name = "kvo_cp_info", sourceClass = CpModuleData.class)
    public final void onCpInfoUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        this.h = (com.yy.hiyo.cp.base.bean.a) r2.o();
        D3();
    }

    public final void onDestroy() {
        getTimer().i();
        getStayCpSeatTimeRunnable().stop();
        this.g.a();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getStayCpSeatTimeRunnable().stop();
        getTimer().i();
    }

    public final void z3() {
        if (this.j == true) goto L5;
        return;
    L5:
        this.m = 0.0d;
        getStayCpSeatTimeRunnable().stop();
        getTimer().i();
        this.j = false;
        getHiddenAnim().start();
        m.l("CpPanelView", "startHiddenAnim", new Object[0]);
    }
}
