package com.yy.hiyo.wallet.prop.crystal.guide;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.itemguide.GuideNotifyUri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PropGuidePopView {

    @NotNull
    private final Context a;

    @Nullable
    private com.yy.hiyo.highlight.a b;

    public PropGuidePopView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
    }

    public static /* synthetic */ void a(b r0, com.yy.hiyo.wallet.base.service.guide.b r1, PropGuidePopView r2) {
        h(r0, r1, r2);
    }

    public static /* synthetic */ void b(b r0, PropGuidePopView r1) {
        e(r0, r1);
    }

    private static final void e(b r2, PropGuidePopView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r2 == null) goto L5;
        r2.a(-1, true);
    L5:
        com.yy.hiyo.highlight.a r4 = r3.b;
        if (r4 == null) goto L9;
        r4.a();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void g(PropGuidePopView r17, String r18, String r19, String r20, a r21, List r22, boolean r23, com.yy.hiyo.dyres.inner.d r24, long r25, boolean r27, f r28, com.yy.hiyo.wallet.base.service.guide.b r29, b r30, int r31, Object r32) {
        if ((r31 & 2) == 0) goto L5;
        String r5 = null;
    L7:
        if ((r31 & 4) == 0) goto L9;
        String r6 = null;
    L11:
        if ((r31 & 16) == 0) goto L13;
        List r8 = null;
    L15:
        if ((r31 & 256) == 0) goto L17;
        boolean r13 = false;
    L19:
        if ((r31 & 512) == 0) goto L21;
        f r14 = null;
    L23:
        if ((r31 & 2048) == 0) goto L25;
        b r16 = null;
    L26:
        r17.f(r18, r5, r6, r21, r8, r23, r24, r25, r13, r14, r29, r16);
        return;
    L25:
        r16 = r30;
        goto L26
    L21:
        r14 = r28;
        goto L23
    L17:
        r13 = r27;
        goto L19
    L13:
        r8 = r22;
        goto L15
    L9:
        r6 = r20;
        goto L11
    L5:
        r5 = r19;
        goto L7
    }

    private static final void h(b r1, com.yy.hiyo.wallet.base.service.guide.b r2, PropGuidePopView r3) {
        Intrinsics.checkNotNullParameter(r2, "$notify");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r1 == null) goto L5;
        r1.a(r2.c(), true);
    L5:
        com.yy.hiyo.highlight.a r4 = r3.b;
        if (r4 == null) goto L9;
        r4.a();
        return;
    }

    public final void c() {
        com.yy.hiyo.highlight.a r0 = this.b;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.b = null;
    }

    public final void d(@NotNull com.yy.hiyo.dyres.inner.d r20, @NotNull a r21, @Nullable f r22, long r23, boolean r25, @Nullable final b r26) {
        Intrinsics.checkNotNullParameter(r20, "fingerResource");
        Intrinsics.checkNotNullParameter(r21, "targetView");
        View r5 = LayoutInflater.from(this.a).inflate(R.layout.layout_finger_send_gift_guide, null);
        YYSvgaImageView r7 = (YYSvgaImageView) r5.findViewById(R.id.prop_guide_svga_iv);
        DyResLoader.a.m(r7, r20, true);
        com.yy.hiyo.highlight.a.C1941a r1 = com.yy.hiyo.highlight.a.b;
        Context r8 = this.a;
        Intrinsics.f(r8, "null cannot be cast to non-null type android.app.Activity");
        this.b = r1.a((Activity) r8, true);
        if (r22 == null) goto L5;
        com.yy.hiyo.highlight.parameter.c r2 = new com.yy.hiyo.highlight.parameter.c(r22.c(), r22.d(), r22.b(), r22.a());
    L6:
        ArrayList r9 = new ArrayList();
        com.yy.hiyo.highlight.parameter.b.a r10 = new com.yy.hiyo.highlight.parameter.b.a().e(r21.a());
        Intrinsics.checkNotNullExpressionValue(r5, "tipsView");
        com.yy.hiyo.highlight.parameter.b.a r6 = r10.h(r5).c(r21.b());
        com.yy.hiyo.highlight.parameter.a[] r11 = new com.yy.hiyo.highlight.parameter.a[3];
        if (r25 == false) goto L9;
        r11[0] = com.yy.hiyo.highlight.parameter.a.c.a;
        r11[1] = com.yy.hiyo.highlight.parameter.a.C1942a.a;
        r11[2] = com.yy.hiyo.highlight.parameter.a.h.a;
        List<? extends com.yy.hiyo.highlight.parameter.a> r12 = r.p(r11);
    L10:
        r9.add(r6.b(r12).f(r2).g(new PropGuidePopView$showFingerSvga$targetParameter$1(r26, this)).a());
        com.yy.hiyo.highlight.a r3 = this.b;
        Intrinsics.e(r3);
        r3.e(r9);
        com.yy.hiyo.highlight.a r4 = this.b;
        Intrinsics.e(r4);
        r4.b(true).c(Color.parseColor("#00000000")).f(PropGuidePopView$showFingerSvga$1.INSTANCE).g(new PropGuidePopView$showFingerSvga$2(r26)).h();
        if (r23 <= 0) goto L14;
        u.X(new d(r26, this), r23);
        return;
    L14:
        return;
    L9:
        r11[0] = com.yy.hiyo.highlight.parameter.a.f.a;
        r11[1] = com.yy.hiyo.highlight.parameter.a.C1942a.a;
        r11[2] = com.yy.hiyo.highlight.parameter.a.h.a;
        r12 = r.p(r11);
        goto L10
    L5:
        r2 = new com.yy.hiyo.highlight.parameter.c(0, 0, 0, 0, 15, null);
        goto L6
    }

    @SuppressLint({"SetTextI18n"})
    public final void f(@NotNull String r21, @Nullable String r22, @Nullable String r23, @NotNull a r24, @Nullable List<a> r25, boolean r26, @NotNull com.yy.hiyo.dyres.inner.d r27, long r28, boolean r30, @Nullable f r31, @NotNull final com.yy.hiyo.wallet.base.service.guide.b r32, @Nullable final b r33) {
        String r1 = r21;
        Intrinsics.checkNotNullParameter(r1, "tipText");
        Intrinsics.checkNotNullParameter(r24, "targetView");
        Intrinsics.checkNotNullParameter(r27, "fingerResource");
        Intrinsics.checkNotNullParameter(r32, "notify");
        if (this.b == null) goto L7;
        if (r33 == null) goto L80;
        r33.onDismiss();
        return;
    L80:
        return;
    L7:
        View r7 = LayoutInflater.from(this.a).inflate(R.layout.layout_crystal_prop_guide, null);
        View r9 = r7.findViewById(R.id.prop_guide_ly);
        Intrinsics.checkNotNullExpressionValue(r9, "tipsView.findViewById(R.id.prop_guide_ly)");
        YYTextView r11 = (YYTextView) r7.findViewById(R.id.prop_guide_text_tv);
        YYImageView r12 = (YYImageView) r7.findViewById(R.id.prop_guide_icon_tv);
        YYSvgaImageView r15 = (YYSvgaImageView) r7.findViewById(R.id.prop_guide_svga_iv);
        if (r26 == false) goto L19;
        ViewGroup.LayoutParams r16 = r9.getLayoutParams();
        if (r16 == null) goto L18;
        ConstraintLayout.LayoutParams r8 = (ConstraintLayout.LayoutParams) r16;
        r8.s = 0;
        r9.setLayoutParams(r8);
        Intrinsics.checkNotNullExpressionValue(r15, "tipSvgaView");
        ViewGroup.LayoutParams r10 = r15.getLayoutParams();
        if (r10 == null) goto L16;
        ConstraintLayout.LayoutParams r13 = (ConstraintLayout.LayoutParams) r10;
        r13.s = 0;
        r13.q = -1;
    L14:
        r15.setLayoutParams(r13);
        if (TextUtils.isEmpty(r23) == true) goto L30;
        Intrinsics.checkNotNullExpressionValue(r12, "tipIconView");
        k.Y(r12);
        g.C(r12, r23, 40, 40);
    L30:
        if (TextUtils.isEmpty(r22) == true) goto L32;
        SpannableStringBuilder r14 = new SpannableStringBuilder();
        r14.append(r22);
        r14.append(r1);
        ForegroundColorSpan r2 = new ForegroundColorSpan(Color.parseColor("#FFA800"));
        Intrinsics.e(r22);
        r14.setSpan(r2, 0, r22.length(), 17);
        r11.setText(r14);
        r15 = r15;
    L59:
        DyResLoader.a.m(r15, r27, true);
        com.yy.hiyo.highlight.a.C1941a r3 = com.yy.hiyo.highlight.a.b;
        Context r4 = this.a;
        Intrinsics.f(r4, "null cannot be cast to non-null type android.app.Activity");
        this.b = r3.a((Activity) r4, true);
        if (r31 == null) goto L62;
        com.yy.hiyo.highlight.parameter.c r5 = new com.yy.hiyo.highlight.parameter.c(r31.c(), r31.d(), r31.b(), r31.a());
    L63:
        ArrayList r6 = new ArrayList();
        com.yy.hiyo.highlight.parameter.b.a r17 = new com.yy.hiyo.highlight.parameter.b.a().e(r24.a());
        Intrinsics.checkNotNullExpressionValue(r7, "tipsView");
        com.yy.hiyo.highlight.parameter.b.a r18 = r17.h(r7).c(r24.b());
        com.yy.hiyo.highlight.parameter.a[] r19 = new com.yy.hiyo.highlight.parameter.a[2];
        if (r26 == false) goto L66;
        r19[0] = com.yy.hiyo.highlight.parameter.a.c.a;
        r19[1] = com.yy.hiyo.highlight.parameter.a.C1942a.a;
        List<? extends com.yy.hiyo.highlight.parameter.a> r20 = r.p(r19);
    L67:
        r6.add(r18.b(r20).f(r5).g(new PropGuidePopView$showGuideWithTipText$targetParameter$1(r33, r32, this)).a());
        if (r25 == null) goto L73;
        Iterator<T> r29 = r25.iterator();
    L71:
        if (r29.hasNext() == false) goto L73;
        a r34 = (a) r29.next();
        r6.add(new com.yy.hiyo.highlight.parameter.b.a().e(r34.a()).c(r34.b()).a());
    L73:
        com.yy.hiyo.highlight.a r35 = this.b;
        Intrinsics.e(r35);
        r35.e(r6);
        com.yy.hiyo.highlight.a r36 = this.b;
        Intrinsics.e(r36);
        r36.b(true).c(Color.parseColor("#99000000")).f(new PropGuidePopView$showGuideWithTipText$5(r33)).g(new PropGuidePopView$showGuideWithTipText$6(r33)).h();
        if (r28 <= 0) goto L81;
        u.X(new c(r33, r32, this), r28);
        return;
    L81:
        return;
    L66:
        r19[0] = com.yy.hiyo.highlight.parameter.a.f.a;
        r19[1] = com.yy.hiyo.highlight.parameter.a.C1942a.a;
        r20 = r.p(r19);
        goto L67
    L62:
        r5 = new com.yy.hiyo.highlight.parameter.c(0, 0, 0, 0, 15, null);
        goto L63
    L32:
        CharSequence r37 = r1;
        if (r32.c() != GuideNotifyUri.UriGuideCrystalShareNotify.getValue()) goto L57;
        com.yy.hiyo.wallet.base.service.guide.a r38 = r32.b();
        if (r38 == null) goto L37;
        String r39 = r38.a();
    L38:
        SpannableStringBuilder r40 = new SpannableStringBuilder(r39);
        com.yy.hiyo.wallet.base.service.guide.a r41 = r32.b();
        if (r41 == null) goto L41;
        String r42 = r41.c();
    L42:
        r37 = r40;
        if (CommonExtensionsKt.k(r42) == false) goto L57;
        Context r43 = this.a;
        Resources r44 = r11.getResources();
        Intrinsics.checkNotNullExpressionValue(r44, "tipTextView.resources");
        com.yy.weight.utils.f r110 = new com.yy.weight.utils.f(r43, r44);
        com.yy.hiyo.wallet.base.service.guide.a r45 = r32.b();
        if (r45 == null) goto L50;
        String r46 = r45.c();
        if (r46 == null) goto L50;
        String r111 = r46;
    L51:
        com.yy.hiyo.wallet.base.service.guide.a r47 = r32.b();
        if (r47 == null) goto L55;
        String r48 = r47.f();
        if (r48 == null) goto L55;
    L56:
        Intrinsics.checkNotNullExpressionValue(r11, "tipTextView");
        com.yy.weight.utils.f.n(r110, r111, r40, r48, r11, false, 16, null);
        CharSequence r49 = r40;
    L58:
        r11.setText(r49);
    L55:
        r48 = "";
    L50:
        r111 = "";
        goto L51
    L41:
        r42 = null;
        goto L42
    L37:
        r39 = null;
    L57:
        r49 = r37;
        goto L58
    L16:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L18:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L19:
        Intrinsics.checkNotNullExpressionValue(r15, "tipSvgaView");
        ViewGroup.LayoutParams r50 = r15.getLayoutParams();
        if (r50 == null) goto L78;
        r13 = (ConstraintLayout.LayoutParams) r50;
        int r51 = r24.a().getMeasuredWidth();
        ViewGroup.LayoutParams r112 = r24.a().getLayoutParams();
        if ((r112 instanceof ViewGroup.MarginLayoutParams) == false) goto L24;
        int r113 = androidx.core.view.u.b((ViewGroup.MarginLayoutParams) r112);
    L25:
        r13.setMarginStart((r51 + r113) - w0.d(10));
        goto L14
    L24:
        r113 = 0;
        goto L25
    L78:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }
}
