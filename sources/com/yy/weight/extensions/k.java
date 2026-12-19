package com.yy.weight.extensions;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hiyo.hgimage.HgImageLoader;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p;
import com.yy.base.utils.w0;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class k {
    public static /* synthetic */ void A(View r1, float r2, float r3, float r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = 0.4f;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = com.yy.base.extensions.b.a(4).floatValue();
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = com.yy.base.extensions.b.a(10).floatValue();
    L11:
        z(r1, r2, r3, r4);
    }

    public static final void B(@NotNull View r9, float r10, float r11, int r12, int r13) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        r9.setElevation(r11);
        r9.setOutlineProvider(new m(r12, r13, r10, false, 0.0f, 24, null));
        if (r9.getBackground() != null) goto L6;
        r9.setBackgroundColor(-1);
        return;
    }

    private static final <V extends View> void C(V r0, long r1) {
        r0.setTag(2147418113, Long.valueOf(r1));
    }

    public static final void D(@NotNull TextView r1, @NotNull FontUtils.FontType r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "fontType");
        FontUtils.d(r1, FontUtils.b(r2));
    }

    public static final void E(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setVisibility(8);
    }

    public static final void F(@NotNull final View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (u.O() == false) goto L5;
        E(r1);
        return;
    L5:
        r1.post(new i(r1));
    }

    private static final void G(View r1) {
        Intrinsics.checkNotNullParameter(r1, "$this_setGoneRight");
        E(r1);
    }

    public static final void H(@NotNull TextView r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
    }

    public static final void I(@NotNull TextView r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setTypeface(FontUtils.b(FontUtils.FontType.HagoTitle));
    }

    public static final void J(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setVisibility(4);
    }

    public static final void K(@NotNull final View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (u.O() == false) goto L5;
        J(r1);
        return;
    L5:
        r1.post(new g(r1));
    }

    private static final void L(View r1) {
        Intrinsics.checkNotNullParameter(r1, "$this_setInvisibleRight");
        J(r1);
    }

    private static final <V extends View> void M(V r0, long r1) {
        r0.setTag(2147418114, Long.valueOf(r1));
    }

    public static final void N(@NotNull View r1, @FloatRange float r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        com.yy.weight.press.c.c(r1, r2);
    }

    public static /* synthetic */ void O(View r0, float r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 0.5f;
    L5:
        N(r0, r1);
    }

    public static final void P(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        com.yy.weight.press.d.c(r1);
    }

    public static final void Q(@NotNull TextView r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setTypeface(FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
    }

    public static final void R(@NotNull TextView r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setTypeface(FontUtils.b(FontUtils.FontType.ROBOTO_REGULAR));
    }

    public static final void S(@NotNull TextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        r2.setTypeface(Typeface.create("sans-serif", 1));
    }

    public static final void T(@NotNull TextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        r2.setTypeface(Typeface.create("sans-serif", 0));
    }

    public static final void U(@NotNull View r3, float r4, float r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (Build.VERSION.SDK_INT < 28) goto L5;
        r4 = 0.5f;
    L5:
        B(r3, r4, r5, 0, ((int) r5) * 2);
    }

    public static /* synthetic */ void V(View r0, float r1, float r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 0.25f;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = com.yy.base.extensions.b.a(4).floatValue();
    L8:
        U(r0, r1, r2);
    }

    public static final void W(@NotNull final View r2, final int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Object r0 = r2.getParent();
        if ((r0 instanceof View) == false) goto L5;
        final View r1 = (View) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        r1.post(new e(r2, r3, r1));
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void X(View r2, int r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "$this_setTouchExpend");
        Intrinsics.checkNotNullParameter(r4, "$parentView");
        Rect r0 = new Rect();
        r2.getHitRect(r0);
        r0.top -= r3;
        r0.bottom += r3;
        r0.left -= r3;
        r0.right += r3;
        r4.setTouchDelegate(new TouchDelegate(r0, r2));
    }

    public static final void Y(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setVisibility(0);
    }

    public static final void Z(@NotNull final View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (u.O() == false) goto L5;
        Y(r1);
        return;
    L5:
        r1.post(new c(r1));
    }

    public static /* synthetic */ void a(View r0) {
        a0(r0);
    }

    private static final void a0(View r1) {
        Intrinsics.checkNotNullParameter(r1, "$this_setVisibleRight");
        Y(r1);
    }

    public static /* synthetic */ void b(View r0, Function1 r1, View r2) {
        l(r0, r1, r2);
    }

    public static final void b0(@NotNull final RecyclerView r3, final int r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        r3.scrollToPosition(r4);
        r3.postDelayed(new h(r3, r4), 100);
    }

    public static /* synthetic */ void c(RecyclerView r0, int r1) {
        c0(r0, r1);
    }

    private static final void c0(RecyclerView r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_smoothScrollTo");
        y(r1, r2);
    }

    public static /* synthetic */ void d(View r0) {
        G(r0);
    }

    public static /* synthetic */ void e(View r0) {
        L(r0);
    }

    public static /* synthetic */ void f(View r0, int r1, View r2) {
        X(r0, r1, r2);
    }

    public static /* synthetic */ void g(Function0 r0) {
        x(r0);
    }

    public static /* synthetic */ void h(Function0 r0) {
        v(r0);
    }

    private static final <V extends View> boolean i(V r7) {
        long r0 = System.currentTimeMillis();
        if ((r0 - p(r7)) < o(r7)) goto L5;
        M(r7, r0);
        return true;
    L5:
        return false;
    }

    public static final <V extends View> void j(@NotNull final V r1, long r2, @NotNull final Function1<? super V, Unit> r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r4, "block");
        C(r1, r2);
        r1.setOnClickListener(new d(r1, r4));
    }

    public static /* synthetic */ void k(View r0, long r1, Function1 r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L5;
        r1 = 500;
    L5:
        j(r0, r1, r3);
    }

    private static final void l(View r0, Function1 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$this_clickWithDuration");
        Intrinsics.checkNotNullParameter(r1, "$block");
        if (i(r0) == false) goto L6;
        r1.invoke(r0);
        return;
    }

    @Nullable
    public static final YYPlaceHolderView m(@NotNull ViewGroup r1, @IdRes int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        View r3 = r1.findViewById(r2);
        if ((r3 instanceof YYPlaceHolderView) == true) goto L7;
        return null;
    L7:
        return (YYPlaceHolderView) r3;
    }

    @Nullable
    public static final Activity n(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Context r2 = r1.getContext();
    L4:
        if ((r2 instanceof ContextWrapper) == false) goto L10;
        if ((r2 instanceof Activity) == true) goto L8;
        r2 = ((ContextWrapper) r2).getBaseContext();
        goto L4
    L8:
        return (Activity) r2;
    L10:
        return null;
    }

    private static final <V extends View> long o(V r2) {
        Object r3 = r2.getTag(2147418113);
        if ((r3 instanceof Long) == false) goto L5;
        Long r4 = (Long) r3;
    L6:
        if (r4 != null) goto L10;
        return 0;
    L10:
        return r4.longValue();
    L5:
        r4 = null;
        goto L6
    }

    private static final <V extends View> long p(V r2) {
        Object r3 = r2.getTag(2147418114);
        if ((r3 instanceof Long) == false) goto L5;
        Long r4 = (Long) r3;
    L6:
        if (r4 != null) goto L10;
        return 0;
    L10:
        return r4.longValue();
    L5:
        r4 = null;
        goto L6
    }

    public static final void q(@NotNull ImageView r1, @Nullable String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        if (r3 <= 0) goto L7;
        r3 = w0.d(r3);
    L7:
        if (r4 <= 0) goto L9;
        r4 = w0.d(r4);
    L9:
        HgImageLoader.t(r1).l(r2).y(r3, r4).m();
    }

    public static final void r(@NotNull RecycleImageView r1, @DrawableRes int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        com.yy.base.imageloader.g.P(r1, r2);
    }

    @Deprecated
    public static final void s(@NotNull RecycleImageView r1, @Nullable String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        com.yy.base.imageloader.g.Q(r1, r2);
    }

    public static final void t(@NotNull RecycleImageView r2, @Nullable String r3, @DrawableRes int r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        com.yy.base.imageloader.g.P(r2, r4);
        return;
    L11:
        com.yy.base.imageloader.g.S(r2, r3, 0, r4);
        return;
    L5:
        if (r3.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    public static final void u(@NotNull Object r1, @NotNull final Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "task");
        if (u.O() == false) goto L5;
        u.q(new j(r2));
        return;
    L5:
        r2.invoke();
    }

    private static final void v(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    public static final void w(@NotNull Object r1, @NotNull final Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "task");
        if (u.O() == false) goto L5;
        r2.invoke();
        return;
    L5:
        u.W(new f(r2));
    }

    private static final void x(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$task");
        r1.invoke();
    }

    public static final void y(@NotNull RecyclerView r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        RecyclerView.m r0 = r5.getLayoutManager();
        if (r0 == null) goto L20;
        View r7 = r0.findViewByPosition(r6);
        if (r7 == null) goto L21;
        int[] r1 = new int[2];
        r7.getLocationOnScreen(r1);
        RecyclerView.m r2 = r5.getLayoutManager();
        if ((r2 instanceof LinearLayoutManager) == false) goto L9;
        LinearLayoutManager r3 = (LinearLayoutManager) r2;
    L11:
        if (r3 != null) goto L13;
    L15:
        boolean r4 = false;
    L16:
        if (r4 == false) goto L18;
        r5.scrollBy(0, -((w0.g(r5.getContext()) / 2) - (r1[1] + (r7.getMeasuredHeight() / 2))));
        return;
    L18:
        r5.scrollBy(-((w0.i() / 2) - (r1[0] + (r7.getMeasuredWidth() / 2))), 0);
        return;
    L13:
        if (r3.getOrientation() != 1) goto L15;
        r4 = true;
        goto L16
    L9:
        r3 = null;
        goto L11
    L21:
        return;
    }

    public static final void z(@NotNull View r9, float r10, float r11, float r12) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        if (r9.getBackground() != null) goto L5;
        r9.setBackground(p.c(com.yy.base.extensions.b.c(Float.valueOf(r12)).intValue(), -1));
    L5:
        r9.setElevation(r11);
        r9.setOutlineProvider(new m(0, 0, r10, true, r12, 3, null));
    }
}
