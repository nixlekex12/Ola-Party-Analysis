package com.yy.hiyo.channel.plugins.general.vault;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.service.f0;
import com.yy.hiyo.channel.base.widget.ScanAnimLayout;
import com.yy.hiyo.channel.component.familyluckybag.widget.FamilyLuckyBagCountdownLayout;
import com.yy.hiyo.channel.databinding.y4;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class h extends ScanAnimLayout {

    @NotNull
    private static final c F = null;

    @NotNull
    private final y4 A;

    @Nullable
    private Function0<Unit> B;

    @Nullable
    private Function0<Unit> C;

    @Nullable
    private d D;

    @NotNull
    private String E;

    public static final class a implements Function0<Unit> {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        public void a() {
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L7;
            f0 r1 = (f0) r0.U(f0.class);
            if (r1 == null) goto L7;
            r1.ou();
        L7:
            this.a.t0();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.a;
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.widget.e {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.widget.e
        public void a() {
            YYImageView r0 = h.q0(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.mIvScanBg");
            k.Y(r0);
            d r1 = this.a.getMScanListener();
            if (r1 == null) goto L6;
            r1.a();
            return;
        }

        @Override // com.yy.hiyo.channel.base.widget.e
        public void b() {
        }

        @Override // com.yy.hiyo.channel.base.widget.e
        public void onAnimationCancel() {
            YYImageView r0 = h.q0(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.mIvScanBg");
            k.E(r0);
            d r1 = this.a.getMScanListener();
            if (r1 == null) goto L6;
            r1.onAnimationEnd();
            return;
        }

        @Override // com.yy.hiyo.channel.base.widget.e
        public void onAnimationEnd() {
            YYImageView r0 = h.q0(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.mIvScanBg");
            k.E(r0);
            d r1 = this.a.getMScanListener();
            if (r1 == null) goto L6;
            r1.onAnimationEnd();
            return;
        }
    }

    private static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface d {
        void a();

        void onAnimationEnd();
    }

    static {
        F = new c(null);
    }

    public h(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        y4 r6 = y4.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…anceViewBinding::inflate)");
        this.A = r6;
        this.E = "2";
        View r0 = r6.getRoot();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        k.E(r0);
        YYTextView r2 = r6.k;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.vaultTv");
        k.H(r2);
        YYTextView r3 = r6.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.luckyBagTv");
        k.H(r3);
        r6.c.setOnClickListener(new e(this));
        r6.j.setOnClickListener(new f(this));
        r6.h.setOnClickListener(new g(this));
        setMRepeatCount(15);
        setMAnimDuration(1000);
        r6.h.setMCountdownCompleteCallback(new a(this));
        setOnAnimationListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = y4.b(r7, this);
        goto L7
    }

    private final void A0() {
        String r0 = this.E;
        if (Intrinsics.c(r0, "1") == false) goto L6;
        com.yy.hiyo.channel.component.familyluckybag.a r1 = com.yy.hiyo.channel.component.familyluckybag.a.a;
        String r2 = "3";
    L5:
        r1.d(r2);
        return;
    L6:
        r2 = "2";
        if (Intrinsics.c(r0, "2") == false) goto L10;
        r1 = com.yy.hiyo.channel.component.familyluckybag.a.a;
        goto L5
    }

    private static final void F0(h r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        d1.x("key_last_vault_can_be_divided_guide_ts", System.currentTimeMillis());
        r3.f0();
        r3.A0();
    }

    private final void I0() {
        if (this.A.h.getMIsCountdown() == false) goto L13;
        String r0 = this.E;
        if (Intrinsics.c(r0, "1") == false) goto L8;
        com.yy.hiyo.channel.component.familyluckybag.a r1 = com.yy.hiyo.channel.component.familyluckybag.a.a;
        String r2 = "3";
    L7:
        r1.b(r2);
        return;
    L8:
        r2 = "2";
        if (Intrinsics.c(r0, "2") == true) goto L11;
        return;
    L11:
        if (this.A.h.t3() == false) goto L16;
        r1 = com.yy.hiyo.channel.component.familyluckybag.a.a;
        goto L7
    L16:
        return;
    }

    private final void J0() {
        if (c0() == false) goto L11;
        String r0 = this.E;
        if (Intrinsics.c(r0, "1") == false) goto L8;
        com.yy.hiyo.channel.component.familyluckybag.a r1 = com.yy.hiyo.channel.component.familyluckybag.a.a;
        String r2 = "3";
    L7:
        r1.c(r2);
        return;
    L8:
        r2 = "2";
        if (Intrinsics.c(r0, "2") == false) goto L13;
        r1 = com.yy.hiyo.channel.component.familyluckybag.a.a;
        goto L7
    L13:
        return;
    }

    public static /* synthetic */ void i0(h r0, View r1) {
        p0(r0, r1);
    }

    public static /* synthetic */ void j0(h r0, View r1) {
        o0(r0, r1);
    }

    public static /* synthetic */ void k0(h r0) {
        F0(r0);
    }

    public static /* synthetic */ void m0(h r0, View r1) {
        n0(r0, r1);
    }

    private static final void n0(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.B;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void o0(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.C;
        if (r2 == null) goto L5;
        r2.invoke();
    L5:
        r0.J0();
    }

    private static final void p0(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.C;
        if (r2 == null) goto L5;
        r2.invoke();
    L5:
        r0.z0();
    }

    public static final /* synthetic */ y4 q0(h r0) {
        return r0.A;
    }

    private final void z0() {
        String r0 = this.E;
        String r1 = "2";
        if (Intrinsics.c(r0, "2") == false) goto L7;
        com.yy.hiyo.channel.component.familyluckybag.a r2 = com.yy.hiyo.channel.component.familyluckybag.a.a;
    L5:
        r2.a(r1);
        return;
    L7:
        if (Intrinsics.c(r0, "1") == false) goto L10;
        r2 = com.yy.hiyo.channel.component.familyluckybag.a.a;
        r1 = "3";
        goto L5
    }

    public final void B0(int r3) {
        if (r3 > 0) goto L4;
        return;
    L4:
        v0();
        u0();
        View r0 = this.A.getRoot();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        k.Y(r0);
        this.A.j.setVisibility(0);
        FamilyLuckyBagCountdownLayout r1 = this.A.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mLuckyBagCountdownLayout");
        k.Y(r1);
        this.A.h.z3(r3);
        I0();
    }

    public final void E0() {
        long r0 = d1.n("key_last_vault_can_be_divided_guide_ts", 0);
        if ((System.currentTimeMillis() - r0) >= 1800000) goto L5;
        return;
    L5:
        post(new com.yy.hiyo.channel.plugins.general.vault.d(this));
    }

    public final void G0(long r3, long r5) {
        v0();
        t0();
        View r0 = this.A.getRoot();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        k.Y(r0);
        this.A.j.setVisibility(0);
        this.A.d.setVisibility(0);
        this.A.c.setVisibility(0);
        this.A.b.setVisibility(0);
        YYTextView r1 = this.A.d;
        StringBuilder r2 = new StringBuilder();
        r2.append(r3);
        r2.append('/');
        r2.append(r5);
        r1.setText(r2.toString());
    }

    public final void H0(long r3) {
        View r0 = this.A.getRoot();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        k.Y(r0);
        this.A.j.setVisibility(0);
        this.A.i.setVisibility(0);
        this.A.k.setVisibility(0);
        this.A.k.setText(String.valueOf(r3));
        u0();
    }

    public final void K0() {
        g0();
        this.A.h.v3();
    }

    public final void L0() {
        this.A.h.y3();
        I0();
    }

    @Nullable
    public final d getMScanListener() {
        return this.D;
    }

    @Nullable
    public final Function0<Unit> getOnGainLuckBagClick() {
        return this.B;
    }

    @Nullable
    public final Function0<Unit> getOnVaultClick() {
        return this.C;
    }

    @Override // com.yy.hiyo.channel.base.widget.ScanAnimLayout, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r0(boolean r2) {
        this.A.h.s3(r2);
    }

    public final void setFrom(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        this.E = r4;
        if (Intrinsics.c(r4, "2") == false) goto L6;
        this.A.j.setBackgroundResource(R.drawable.bg_10a_ffffff_corner);
        this.A.h.setBackgroundResource(R.drawable.bg_10a_ffffff_corner);
        this.A.f.setImageResource(R.drawable.bg_vault_entrance_scan_bg_channel);
        ViewGroup.LayoutParams r0 = this.A.i.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) r0).setMarginStart(CommonExtensionsKt.d(3).intValue());
        this.A.i.setImageResource(R.drawable.icon_vault_entrance);
        this.A.k.setTextSize(14.0f);
    L8:
        this.A.h.setFrom(r4);
        return;
    L6:
        if (Intrinsics.c(r4, "1") == false) goto L8;
        this.A.f.setImageResource(R.drawable.bg_vault_entrance_scan_bg_group);
        this.A.j.setBackgroundResource(R.drawable.bg_family_party_entrance_compat);
        this.A.h.setBackgroundResource(R.drawable.bg_vault_entrance_white_shape);
        ViewGroup.LayoutParams r1 = this.A.i.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) r1).setMarginStart(CommonExtensionsKt.d(6).intValue());
        this.A.i.setImageResource(R.drawable.icon_family_chest);
        this.A.k.setTextSize(11.0f);
        this.A.k.setMinWidth(w0.d(25.0f));
        goto L8
    }

    public final void setMScanListener(@Nullable d r1) {
        this.D = r1;
    }

    public final void setOnGainLuckBagClick(@Nullable Function0<Unit> r1) {
        this.B = r1;
    }

    public final void setOnVaultClick(@Nullable Function0<Unit> r1) {
        this.C = r1;
    }

    public final void t0() {
        FamilyLuckyBagCountdownLayout r0 = this.A.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mLuckyBagCountdownLayout");
        k.E(r0);
        this.A.h.B3();
    }

    public final void u0() {
        this.A.c.setVisibility(8);
        this.A.d.setVisibility(8);
        this.A.b.setVisibility(8);
    }

    public final void v0() {
        this.A.i.setVisibility(8);
        this.A.k.setVisibility(8);
    }

    public final void w0() {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 == null) goto L5;
        int r1 = r0.height;
    L6:
        setMScanMaskHeight(r1);
        setMScanMaskWidth((getMScanMaskHeight() * 112) / 60);
        setMScanMaskColor(-2896007);
        setScanMaskDrawable(R.drawable.icon_top_video_scan);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    public final void x0() {
        if (c0() == false) goto L5;
        g0();
    L5:
        this.A.h.B3();
    }
}
