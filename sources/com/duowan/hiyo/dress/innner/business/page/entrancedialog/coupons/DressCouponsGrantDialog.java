package com.duowan.hiyo.dress.innner.business.page.entrancedialog.coupons;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.weight.extensions.k;
import com.yy.weight.extensions.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponsGrantDialog implements f {

    @NotNull
    private final List<DressCouponItem> a;

    @Nullable
    private Function0<Unit> b;

    @NotNull
    private final List<d> c;

    @Nullable
    private LinearLayout d;

    @Nullable
    private ViewPager f;

    @Nullable
    private Dialog g;

    @Nullable
    private ViewGroup h;

    @Nullable
    private ViewGroup i;

    @Nullable
    private View j;

    @Nullable
    private AnimatorSet k;

    public static final class a extends com.yy.appbase.callback.f {
        final /* synthetic */ DressCouponsGrantDialog a;

        a(DressCouponsGrantDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            AnimatorSet r3 = DressCouponsGrantDialog.d(this.a);
            if (r3 == null) goto L5;
            r3.removeAllListeners();
        L5:
            Dialog r4 = DressCouponsGrantDialog.f(this.a);
            if (r4 == null) goto L9;
            r4.dismiss();
            return;
        }
    }

    public static final class b extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ DressCouponsGrantDialog a;

        b(DressCouponsGrantDialog r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            DressCouponsGrantDialog.c(this.a, r2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DressCouponsGrantDialog(@NotNull List<? extends DressCouponItem> r4) {
        Intrinsics.checkNotNullParameter(r4, "coupons");
        this.a = r4;
        ArrayList r0 = new ArrayList(r.w(r4, 10));
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(new d((DressCouponItem) r5.next()));
        goto L4
    L6:
        this.c = r0;
    }

    public static /* synthetic */ void a(DressCouponsGrantDialog r0, DialogInterface r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void b(View r0) {
        j(r0);
    }

    public static final /* synthetic */ void c(DressCouponsGrantDialog r0, int r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ AnimatorSet d(DressCouponsGrantDialog r0) {
        return r0.k;
    }

    public static final /* synthetic */ List e(DressCouponsGrantDialog r0) {
        return r0.a;
    }

    public static final /* synthetic */ Dialog f(DressCouponsGrantDialog r0) {
        return r0.g;
    }

    public static final /* synthetic */ void g(DressCouponsGrantDialog r0) {
        r0.m();
    }

    private final void h(int r6) {
        LinearLayout r0 = this.d;
        if (r0 == null) goto L17;
        Sequence<View> r1 = l.b(r0);
        if (r1 == null) goto L21;
        Iterator<View> r2 = r1.iterator();
        int r3 = 0;
    L8:
        if (r2.hasNext() == false) goto L22;
        View r4 = r2.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L12;
        r.v();
    L12:
        View r7 = r4;
        if (r3 != r6) goto L15;
        boolean r8 = true;
    L16:
        r7.setSelected(r8);
        r3 = r5;
        goto L8
    L15:
        r8 = false;
        goto L16
    L22:
        return;
    L21:
        return;
    }

    private static final void i(DressCouponsGrantDialog r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.b;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void j(View r0) {
    }

    private final void k() {
        if (this.d != null) goto L6;
        return;
    L6:
        if (this.c.size() > 1) goto L11;
        LinearLayout r0 = this.d;
        if (r0 == null) goto L21;
        k.E(r0);
        return;
    L21:
        return;
    L11:
        int r1 = 0;
        int r2 = this.c.size();
    L12:
        if (r1 >= r2) goto L17;
        LinearLayout r3 = this.d;
        Intrinsics.e(r3);
        YYImageView r4 = new YYImageView(r3.getContext());
        r4.setBackgroundResource(R.drawable.dress_coupon_dot_selector);
        float r5 = 6;
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(w0.d(r5), w0.d(r5));
        if (r1 == 0) goto L16;
        r6.setMarginStart(w0.d(10));
    L16:
        LinearLayout r7 = this.d;
        Intrinsics.e(r7);
        r7.addView(r4, r6);
        r1 = r1 + 1;
        goto L12
    }

    private final void m() {
        if (this.k == null) goto L5;
        return;
    L5:
        ViewPager r0 = this.f;
        if (r0 != null) goto L11;
        Dialog r1 = this.g;
        if (r1 == null) goto L40;
        r1.dismiss();
        return;
    L40:
        return;
    L11:
        int[] r2 = new int[2];
        Intrinsics.e(r0);
        r0.getLocationInWindow(r2);
        int[] r3 = new int[2];
        View r4 = this.j;
        if (r4 == null) goto L14;
        r4.getLocationInWindow(r3);
    L14:
        ViewPager r5 = this.f;
        Intrinsics.e(r5);
        if (r5.getParent() != null) goto L17;
    L25:
        ViewGroup r6 = this.h;
        Intrinsics.e(r6);
        r6.addView(this.f);
        ViewGroup r7 = this.i;
        if (r7 == null) goto L28;
        k.E(r7);
    L28:
        this.k = com.yy.base.ani.f.a();
        ViewPager r8 = this.f;
        Intrinsics.e(r8);
        float r9 = 0.0f;
        r8.setPivotX(0.0f);
        ViewPager r10 = this.f;
        Intrinsics.e(r10);
        r10.setPivotY(0.0f);
        ViewPager r11 = this.f;
        Intrinsics.e(r11);
        ObjectAnimator r12 = g.a(r11, View.TRANSLATION_X, new float[]{r2[0], r3[0]});
        ViewPager r13 = this.f;
        Intrinsics.e(r13);
        Property r14 = View.TRANSLATION_Y;
        float[] r15 = new float[2];
        r15[0] = r2[1];
        float r16 = r3[1];
        View r17 = this.j;
        if (r17 == null) goto L31;
        r9 = r17.getMeasuredHeight();
    L31:
        r15[1] = r16 + r9;
        ObjectAnimator r18 = g.a(r13, r14, r15);
        ViewPager r19 = this.f;
        Intrinsics.e(r19);
        ObjectAnimator r20 = g.a(r19, View.SCALE_X, new float[]{1.0f, 0.0f});
        ViewPager r21 = this.f;
        Intrinsics.e(r21);
        ObjectAnimator r22 = g.a(r21, View.SCALE_Y, new float[]{1.0f, 0.0f});
        AnimatorSet r23 = this.k;
        if (r23 == null) goto L34;
        r23.addListener(new a(this));
    L34:
        AnimatorSet r24 = this.k;
        if (r24 == null) goto L41;
        r24.setDuration(700);
        r24.playTogether(new Animator[]{r12, r18, r20, r22});
        r24.start();
        return;
    L41:
        return;
    L17:
        if ((r5.getParent() instanceof ViewGroup) == false) goto L25;
        ViewParent r25 = r5.getParent();     // Catch: Exception -> L20
        Intrinsics.f(r25, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L20
        ((ViewGroup) r25).removeView(r5);     // Catch: Exception -> L20
    L20:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L25;
        throw e;
    }

    private final void n() {
        ViewPager r0 = this.f;
        if (r0 == null) goto L6;
        List<d> r2 = this.c;
        Intrinsics.e(r0);
        Context r3 = r0.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "viewpager!!.context");
        r0.setAdapter(new c(r2, r3));
    L6:
        k();
        ViewPager r1 = this.f;
        if (r1 == null) goto L9;
        r1.addOnPageChangeListener(new b(this));
    L9:
        ViewPager r4 = this.f;
        if (r4 == null) goto L12;
        r4.setCurrentItem(0, false);
    L12:
        h(0);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.u1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        this.g = r8;
        r8.setCancelable(true);
        r8.setCanceledOnTouchOutside(true);
        r8.setContentView(R.layout.layout_dress_grant_coupon_dialog);
        Window r0 = r8.getWindow();
        Intrinsics.e(r0);
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.width = -1;
        r1.height = -1;
        r1.windowAnimations = 0;
        Window r2 = r8.getWindow();
        if (r2 == null) goto L9;
        View r3 = r2.getDecorView();
        if (r3 == null) goto L9;
        r3.setPadding(0, 0, 0, 0);
    L9:
        Window r4 = r8.getWindow();
        if (r4 == null) goto L13;
        r4.setAttributes(r1);
    L13:
        r8.setOnDismissListener(new com.duowan.hiyo.dress.innner.business.page.entrancedialog.coupons.a(this));
        this.h = (ViewGroup) r8.findViewById(R.id.rootView);
        this.i = (ViewGroup) r8.findViewById(R.id.dialogArea);
        this.f = (ViewPager) r8.findViewById(R.id.cardViewpager);
        this.d = (LinearLayout) r8.findViewById(R.id.viewpagerDot);
        this.j = r8.findViewById(R.id.iconCoupon);
        ViewGroup r5 = this.h;
        if (r5 == null) goto L16;
        k.k(r5, 0, new AnonymousClass3(this), 1, null);
    L16:
        ViewGroup r6 = this.i;
        if (r6 == null) goto L19;
        r6.setOnClickListener(new com.duowan.hiyo.dress.innner.business.page.entrancedialog.coupons.b());
    L19:
        k.k(r8.findViewById(R.id.btnGet), 0, new AnonymousClass5(this), 1, null);
        n();
        com.duowan.hiyo.dress.innner.business.hiido.c.a.f(this.a);
    }

    public final void l(@Nullable Function0<Unit> r1) {
        this.b = r1;
    }
}
