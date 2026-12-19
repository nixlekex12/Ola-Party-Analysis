package com.yy.hiyo.channel.component.bigface.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.zc;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.interval.Interval;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabTipBean;
import com.yy.hiyo.channel.databinding.v2;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.DurationUnit;
import net.ihago.room.api.bigemoji.ETabType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class BigFaceTabTipView extends ConstraintLayout {

    @NotNull
    public static final a d = null;

    @JvmField
    public static boolean f;

    @NotNull
    private final v2 a;

    @Nullable
    private b b;

    @Nullable
    private Interval c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void F2();
    }

    static {
        d = new a(null);
    }

    @JvmOverloads
    public BigFaceTabTipView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public BigFaceTabTipView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        v2 r8 = v2.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…eTabTipsBinding::inflate)");
        this.a = r8;
        FontUtils.d(r8.f, FontUtils.b(FontUtils.FontType.HagoNumber));
        r8.b.setOnClickListener(new com.yy.hiyo.channel.component.bigface.view.a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = v2.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ BigFaceTabTipView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final long getAdIntervalCountdown() {
        long r0 = s1.k();
        long r2 = ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).wm(zc.c.b());
        if (r2 > r0) goto L7;
        return -1;
    L7:
        return kotlin.time.a.u(kotlin.time.c.s(r2 - r0, DurationUnit.MILLISECONDS));
    }

    public static /* synthetic */ void p3(BigFaceTabTipView r0, View r1) {
        r3(r0, r1);
    }

    private static final void r3(BigFaceTabTipView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.b;
        if (r2 == null) goto L6;
        r2.F2();
        return;
    }

    public static final /* synthetic */ v2 s3(BigFaceTabTipView r0) {
        return r0.a;
    }

    private final void t3() {
        Interval r0 = this.c;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.c = null;
    }

    private final boolean u3(BigFaceTabTipBean r5) {
        if (r5.getTabType() == ETabType.ETabAD.getValue()) goto L5;
    L7:
        return false;
    L5:
        if (r5.getCountdown() <= 0) goto L7;
        return true;
    }

    private final int v3(final BigFaceTabTipBean r13) {
        t3();
        long r0 = r13.getCountdown();
        long r2 = getAdIntervalCountdown();
        int r4 = 1;
        if (r0 <= 0) goto L6;
        long r6 = r0;
    L8:
        this.c = new Interval(r6, 0, 2, null).subscribe(new BigFaceTabTipView$startAdInterval$1(this)).finish(new BigFaceTabTipView$startAdInterval$2(this, r13)).start();
        return r4;
    L6:
        if (r2 <= 0) goto L10;
        this.a.b.setBackgroundDrawable(x0.e(R.drawable.bg_e2e5ec_16dp));
        r4 = 2;
        r6 = r2;
        goto L8
    L10:
        this.a.b.setEnabled(true);
        this.a.b.setText(r13.getButton());
        return 0;
    }

    private final void w3(boolean r3) {
        ViewGroup.LayoutParams r0 = this.a.c.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        if (r3 == true) goto L5;
        ((ViewGroup.MarginLayoutParams) r1).width = com.yy.base.extensions.b.a(34).intValue();
        ((ViewGroup.MarginLayoutParams) r1).height = com.yy.base.extensions.b.a(34).intValue();
        r1.h = this.a.i.getId();
        r1.q = this.a.i.getId();
        r1.k = -1;
        int r4 = 4;
    L6:
        r1.setMarginStart(com.yy.base.extensions.b.a(Integer.valueOf(r4)).intValue());
        this.a.c.setLayoutParams(r1);
        return;
    L5:
        ((ViewGroup.MarginLayoutParams) r1).width = com.yy.base.extensions.b.a(28).intValue();
        ((ViewGroup.MarginLayoutParams) r1).height = com.yy.base.extensions.b.a(28).intValue();
        r1.h = this.a.i.getId();
        r1.q = this.a.i.getId();
        r1.k = this.a.i.getId();
        r4 = 8;
        goto L6
    }

    @Nullable
    public final b getCallback() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        f = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t3();
        f = false;
    }

    public final void setCallback(@Nullable b r1) {
        this.b = r1;
    }

    @SuppressLint({"SetTextI18n"})
    public final void y3(long r3, long r5) {
        this.a.d.setMax((int) r5);
        this.a.d.setProgress((int) r3);
        String r4 = String.valueOf(r3);
        this.a.f.setTextColor(com.yy.base.utils.i.e("#FF947AD5"));
        SpannableStringBuilder r6 = new SpannableStringBuilder(r4 + '/' + r5);
        r6.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#3705AE")), 0, r4.length(), 34);
        this.a.f.setText(r6);
    }

    public final void z3(@NotNull BigFaceTabTipBean r12) {
        Intrinsics.checkNotNullParameter(r12, "bigFaceTabTipBean");
        setVisibility(0);
        Drawable r1 = x0.e(R.drawable.bg_6dp);
        androidx.core.graphics.drawable.a.n(r1, com.yy.base.utils.i.e(r12.getBgColor()));
        this.a.i.setBackgroundDrawable(r1);
        this.a.h.setText(r12.getTitle());
        this.a.h.setTextColor(com.yy.base.utils.i.e(r12.getTextColor()));
        this.a.g.setTextColor(com.yy.base.utils.i.e(r12.getTextColor()));
        int r2 = r12.getTabType();
        ETabType r3 = ETabType.ETabAD;
        if (r2 == r3.getValue()) goto L5;
    L7:
        this.a.g.setText(r12.getDesc());
    L9:
        if (r12.getProgressTarget() > 0) goto L11;
    L13:
        YYTextView r4 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvDesc");
        com.yy.weight.extensions.k.Y(r4);
        YYProgressBar r5 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tipProgressBar");
        com.yy.weight.extensions.k.E(r5);
        YYTextView r6 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tipProgressTv");
        com.yy.weight.extensions.k.E(r6);
    L15:
        if (r12.getButton().length() != 0) goto L17;
        boolean r7 = true;
    L19:
        if (r7 == false) goto L21;
        YYButton r8 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.btnJump");
        com.yy.weight.extensions.k.E(r8);
    L52:
        if (r12.getIconUrl().length() <= 0) goto L54;
        boolean r9 = true;
    L55:
        if (r9 == false) goto L61;
        this.a.c.setVisibility(0);
        if (r12.getTabType() != r3.getValue()) goto L59;
        w3(true);
    L60:
        com.yy.base.imageloader.g.Q(this.a.c, r12.getIconUrl());
        return;
    L59:
        w3(false);
        goto L60
    L61:
        this.a.c.setVisibility(8);
        return;
    L54:
        r9 = false;
        goto L55
    L21:
        YYButton r10 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.btnJump");
        com.yy.weight.extensions.k.Y(r10);
        if (r12.getTabType() == r3.getValue()) goto L24;
        this.a.b.setEnabled(true);
        this.a.b.setText(r12.getButton());
    L27:
        boolean r11 = false;
    L29:
        if (CommonExtensionsKt.k(r12.getBtnTextColor()) == false) goto L40;
        int r13 = com.yy.base.utils.i.e(r12.getBtnTextColor());
        if (r12.getJumpUrl().length() != 0) goto L33;
        boolean r14 = true;
    L34:
        if (r14 == true) goto L36;
    L38:
        this.a.b.setTextColor(r13);
        goto L40
    L36:
        if (u3(r12) == true) goto L38;
        r13 = com.yy.base.utils.i.a(r13, 30);
        goto L38
    L33:
        r14 = false;
    L40:
        if (CommonExtensionsKt.k(r12.getBtnBgColor()) == false) goto L52;
        if (r11 == true) goto L52;
        Drawable r15 = x0.e(R.drawable.bg_ffcf8e_16dp);
        int r16 = com.yy.base.utils.i.e(r12.getBtnBgColor());
        if (r12.getJumpUrl().length() != 0) goto L45;
        boolean r17 = true;
    L46:
        if (r17 == true) goto L48;
    L50:
        androidx.core.graphics.drawable.a.n(r15, r16);
        this.a.b.setBackgroundDrawable(r15);
        goto L52
    L48:
        if (u3(r12) == true) goto L50;
        r16 = com.yy.base.utils.i.a(r16, 60);
        goto L50
    L45:
        r17 = false;
        goto L46
    L24:
        if (v3(r12) != 2) goto L27;
        r11 = true;
        goto L29
    L17:
        r7 = false;
        goto L19
    L11:
        if (r12.getProgress() <= 0) goto L13;
        YYProgressBar r18 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.tipProgressBar");
        com.yy.weight.extensions.k.Y(r18);
        YYTextView r19 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.tipProgressTv");
        com.yy.weight.extensions.k.Y(r19);
        YYTextView r20 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r20, "binding.tvDesc");
        com.yy.weight.extensions.k.E(r20);
        y3(r12.getProgress(), r12.getProgressTarget());
        goto L15
    L5:
        if (CommonExtensionsKt.k(r12.getExtend()) == false) goto L7;
        String r21 = kotlin.time.a.t(kotlin.time.c.s(new JSONObject(r12.getExtend()).optLong("exp_sec", 0), DurationUnit.SECONDS)) + ' ' + x0.k(R.string.tip_wemeet_minutes);
        SpannableStringBuilder r22 = new SpannableStringBuilder(r12.getDesc() + ' ' + r21);
        int r23 = r12.getDesc().length() + 1;
        r22.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#FF7800")), r23, r21.length() + r23, 33);
        this.a.g.setText(r22);
        goto L9
    }
}
