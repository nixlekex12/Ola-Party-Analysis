package com.yy.base.memoryrecycle.drawablerecycle;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.yy.base.memoryrecycle.views.d;
import com.yy.base.memoryrecycle.views.g;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static volatile boolean a = true;
    private static boolean b;
    private static InterfaceC0813a c;

    /* JADX INFO: renamed from: com.yy.base.memoryrecycle.drawablerecycle.a$a, reason: collision with other inner class name */
    public interface InterfaceC0813a {
        void a(g r1);
    }

    static {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean a(g r1) {
        if ((r1 instanceof View) == true) goto L5;
        return true;
    L5:
        if (r1.closeAutoRecycleDrawables() == true) goto L18;
        Object r2 = ((View) r1).getTag(-1313130);
        if (r2 != null) goto L10;
        return false;
    L10:
        if ((r2 instanceof Boolean) == true) goto L12;
        return false;
    L12:
        return ((Boolean) r2).booleanValue();
    L18:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(View r2) {
        if ((r2 instanceof g) == true) goto L5;
        return;
    L5:
        r((g) r2);
        r2.setTag(-1313130, Boolean.TRUE);
    }

    private static int c(Drawable r1) {
        if ((r1 instanceof BitmapDrawable) == false) goto L5;
        Bitmap r2 = ((BitmapDrawable) r1).getBitmap();
    L6:
        if (r2 != null) goto L8;
        return 10240;
    L8:
        return r2.getByteCount();
    L5:
        r2 = com.yy.base.memoryrecycle.a.a().e(r1);
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean d(g r2) {
        if ((r2 instanceof View) == false) goto L12;
        Object r3 = ((View) r2).getTag(-1313133);
        if (r3 != null) goto L7;
        return false;
    L7:
        if ((r3 instanceof Integer) == true) goto L9;
        return false;
    L9:
        if (((Integer) r3).intValue() <= 0) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(g r5) {
        if ((r5 instanceof View) == false) goto L15;
        View r0 = (View) r5;
        Object r2 = r0.getTag(-1313133);
        int r3 = 0;
        if (r2 != null) goto L7;
    L12:
        r0.setTag(-1313133, Integer.valueOf(r3 + 1));
        if (r0.getVisibility() != 8) goto L15;
        return;
    L7:
        if ((r2 instanceof Integer) == false) goto L12;
        int r4 = ((Integer) r2).intValue();
        if (r4 < 0) goto L12;
        r3 = r4;
    L15:
        r(r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void f(Context r9, g r10, AttributeSet r11) {
        if (a == true) goto L6;
        return;
    L6:
        if ((r10 instanceof View) == true) goto L8;
        return;
    L8:
        if (r10.closeAutoRecycleDrawables() == false) goto L11;
        return;
    L11:
        if ((r10 instanceof ImageView) == false) goto L13;
        int[] r1 = {R.attr.background, R.attr.src};
        boolean r4 = true;
    L14:
        TypedArray r12 = r9.obtainStyledAttributes(r11, r1);
        int r2 = r12.getResourceId(0, -1);     // Catch: Exception -> L30
        if (r4 == true) goto L56;
        int r3 = -1;
    L54:
    L28:
        e = move-exception;
        int r5 = r3;
        e = e;
    L33:
        com.yy.base.a.c("DrawableRecycler", "onAttributesUpdated" + e.toString(), new Object[0]);
        r3 = r5;
    L34:
        r12.recycle();
        View r13 = (View) r10;
        r13.setTag(-1313131, Integer.valueOf(r2));
        if (r4 == false) goto L38;
        r13.setTag(-1313132, Integer.valueOf(r3));
    L38:
        if (r13.getVisibility() != 8) goto L59;
        if (r2 != (-1)) goto L43;
        if (r3 != (-1)) goto L43;
        int r14 = 0;
    L45:
        if ((r10 instanceof ViewGroup) == false) goto L47;
        r14 = r14 + s((ViewGroup) r10);
    L47:
        if (r14 > 0) goto L49;
        return;
    L49:
        if (b == false) goto L61;
        com.yy.base.a.l("DrawableRecycler", "recycle size by VIEW.GONE :" + r14, new Object[0]);
        return;
    L61:
        return;
    L43:
        r14 = t(r10) + 0;
        goto L45
    L59:
        return;
    L23:
        if (b == false) goto L34;
        if (r2 != (-1)) goto L26;
        if (r3 == (-1)) goto L34;
    L26:
        com.yy.base.a.b("DrawableRecycler", "onAttributesUpdated view src " + r3 + " bg " + r2 + " " + r10, new Object[0]);     // Catch: Exception -> L28
        goto L34
    L56:
        r3 = r12.getResourceId(1, -1);     // Catch: Exception -> L19
    L19:
        e = e;
    L32:
        r5 = -1;
    L30:
        e = e;
        r2 = -1;
        goto L32
    L13:
        r1 = new int[]{R.attr.background};
        r4 = false;
        goto L14
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void g(g r1, int r2) {
        if ((r1 instanceof View) == true) goto L5;
        return;
    L5:
        ((View) r1).setTag(-1313131, Integer.valueOf(r2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void h(g r1, Drawable r2) {
        if ((r1 instanceof View) == true) goto L5;
        return;
    L5:
        ((View) r1).setTag(-1313131, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void i(g r7) {
        if ((r7 instanceof View) == false) goto L22;
        View r0 = (View) r7;
        Object r5 = r0.getTag(-1313133);
        if (r5 != null) goto L7;
    L11:
        int r6 = 0;
    L12:
        if (r6 != 0) goto L19;
        int r8 = t(r7);
        if (r8 > 0) goto L16;
    L18:
        r0.setTag(-1313133, Integer.valueOf(r6));
        return;
    L16:
        if (b == false) goto L18;
        com.yy.base.a.l("DrawableRecycler", "recycle size by Detached :" + r8, new Object[0]);
        goto L18
    L19:
        r0.setTag(-1313133, Integer.valueOf(r6));
        if (b == false) goto L29;
        com.yy.base.a.b("DrawableRecycler", "onDetachedFromWindow but attach count is not 0", new Object[0]);
        return;
    L29:
        return;
    L7:
        if ((r5 instanceof Integer) == false) goto L11;
        int r9 = ((Integer) r5).intValue();
        if (r9 <= 0) goto L11;
        r6 = r9 - 1;
        goto L12
    L22:
        int r10 = t(r7);
        if (r10 > 0) goto L25;
        return;
    L25:
        if (b == false) goto L32;
        com.yy.base.a.l("DrawableRecycler", "recycle size by Detached :" + r10, new Object[0]);
        return;
    }

    public static void j(g r2) {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        return;
    L5:
        if ((r2 instanceof View) == true) goto L7;
        return;
    L7:
        r(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void k(g r2) {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        return;
    L5:
        if ((r2 instanceof View) == true) goto L8;
        return;
    L8:
        if (a(r2) == false) goto L11;
        return;
    L11:
        if (((View) r2).getVisibility() != 8) goto L15;
        t(r2);
        return;
    }

    public static void l(g r1) {
        if ((r1 instanceof ImageView) == true) goto L5;
        return;
    L5:
        r(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(g r2) {
        if ((r2 instanceof ImageView) == true) goto L6;
        return;
    L6:
        if (a(r2) == false) goto L9;
        return;
    L9:
        if (((ImageView) r2).getVisibility() != 8) goto L12;
        t(r2);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void n(g r1, int r2) {
        if ((r1 instanceof ImageView) == true) goto L5;
        return;
    L5:
        ((View) r1).setTag(-1313132, Integer.valueOf(r2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o(g r1, Drawable r2) {
        if ((r1 instanceof ImageView) == true) goto L5;
        return;
    L5:
        ((View) r1).setTag(-1313132, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void p(g r3, int r4) {
        if (r3 != 0) goto L5;
        return;
    L5:
        if (r4 != 8) goto L16;
        if (d(r3) == false) goto L22;
        int r5 = t(r3);
        if ((r3 instanceof ViewGroup) == false) goto L11;
        r5 = r5 + s((ViewGroup) r3);
    L11:
        if (r5 > 0) goto L13;
        return;
    L13:
        if (b == false) goto L24;
        com.yy.base.a.l("DrawableRecycler", "recycle size by VIEW.GONE Changed:" + r5, new Object[0]);
        return;
    L24:
        return;
    L22:
        return;
    L16:
        if ((r3 instanceof ViewGroup) == false) goto L18;
        q((ViewGroup) r3);
    L18:
        r(r3);
        if (b == false) goto L26;
        com.yy.base.a.l("DrawableRecycler", "reccvery by visible", new Object[0]);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void q(ViewGroup r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.getVisibility() != 8) goto L6;
        return;
    L6:
        if ((r6 instanceof g) == false) goto L32;
        int r0 = r6.getChildCount();
        int r2 = 0;
    L9:
        if (r2 >= r0) goto L33;
        View r3 = r6.getChildAt(r2);
        if (r3 == 0) goto L22;
        if (r3.getVisibility() == 8) goto L22;
        boolean r4 = r3 instanceof g;
        if (r4 == false) goto L22;
        if ((r3 instanceof ViewGroup) == false) goto L20;
        r((g) r3);
        q((ViewGroup) r3);
        goto L22
    L20:
        if (r4 == false) goto L22;
        r((g) r3);
    L22:
        r2 = r2 + 1;
        goto L9
    L33:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void r(g r8) {
        if ((r8 instanceof View) == true) goto L5;
        return;
    L5:
        View r0 = (View) r8;
        Object r2 = r0.getTag(-1313134);
        if ((r2 instanceof Boolean) == true) goto L8;
        return;
    L8:
        if (((Boolean) r2).booleanValue() == false) goto L37;
        r0.setTag(-1313134, Boolean.FALSE);
        if ((r0 instanceof ImageView) == true) goto L12;
    L24:
        boolean r1 = r0 instanceof TextView;
        boolean r3 = r0 instanceof CompoundButton;
        if (r8.getBackgroundInner() != null) goto L38;
        Object r4 = r0.getTag(-1313131);
        if (r4 != null) goto L29;
        return;
    L29:
        if ((r4 instanceof Integer) == false) goto L40;
        Integer r5 = (Integer) r4;
        if (r5.intValue() == (-1)) goto L41;
        r0.setBackgroundResource(r5.intValue());
        if (b == false) goto L42;
        com.yy.base.a.l("DrawableRecycler", "recovery bg:" + Integer.toHexString(r5.intValue()) + " from view:" + r8.hashCode(), new Object[0]);
        return;
    L42:
        return;
    L41:
        return;
    L40:
        return;
    L38:
        return;
    L12:
        if ((r8 instanceof d) == false) goto L24;
        if (((d) r8).getImageDrawableInner() != null) goto L24;
        Object r6 = r0.getTag(-1313132);
        if (r6 == null) goto L24;
        if ((r6 instanceof Integer) == false) goto L24;
        Integer r7 = (Integer) r6;
        if (r7.intValue() == (-1)) goto L24;
        ((ImageView) r0).setImageResource(r7.intValue());
        if (b == false) goto L24;
        com.yy.base.a.l("DrawableRecycler", "recovery image:" + Integer.toHexString(r7.intValue()) + " from view:" + r8.hashCode(), new Object[0]);
        goto L24
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int s(ViewGroup r7) {
        int r1 = 0;
        if (a == true) goto L5;
        return 0;
    L5:
        if (r7 != null) goto L7;
    L28:
        return 0;
    L7:
        if (r7.getVisibility() != 8) goto L28;
        if ((r7 instanceof g) == false) goto L28;
        int r0 = r7.getChildCount();
        int r3 = 0;
    L12:
        if (r1 >= r0) goto L27;
        View r4 = r7.getChildAt(r1);
        if (r4 == 0) goto L26;
        if (r4.getVisibility() != 8) goto L26;
        boolean r5 = r4 instanceof g;
        if (r5 == false) goto L26;
        if ((r4 instanceof ViewGroup) == false) goto L24;
        r3 = r3 + t((g) r4);
        int r6 = s((ViewGroup) r4);
    L23:
        r3 = r3 + r6;
        goto L26
    L24:
        if (r5 == false) goto L26;
        r6 = t((g) r4);
    L26:
        r1 = r1 + 1;
        goto L12
    L27:
        return r3;
    }

    public static int t(g r2) {
        if (a == true) goto L6;
        return 0;
    L6:
        if (com.yy.base.a.b == false) goto L13;
        u(r2);
    L12:
        return 0;
    L13:
        u(r2);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        a = false;
        com.yy.base.a.d("DrawableRecycler", e);
        goto L12
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int u(g r11) {
        if (a == true) goto L6;
        return 0;
    L6:
        if ((r11 instanceof View) == true) goto L8;
    L58:
        return 0;
    L8:
        if (r11.closeAutoRecycleDrawables() == true) goto L58;
        View r0 = (View) r11;
        Object r2 = r0.getTag(-1313130);
        if (r2 != null) goto L13;
    L17:
        boolean r5 = true;
        if ((r0 instanceof ImageView) == true) goto L20;
    L42:
        int r3 = 0;
        boolean r7 = false;
    L43:
        boolean r8 = r0 instanceof TextView;
        boolean r9 = r0 instanceof CompoundButton;
        Drawable r10 = r11.getBackgroundInner();
        if (r10 == null) goto L54;
        Object r12 = r0.getTag(-1313131);
        if (r12 == null) goto L54;
        if ((r12 instanceof Integer) == false) goto L54;
        Integer r13 = (Integer) r12;
        if (r13.intValue() == (-1)) goto L54;
        r11.setBackgroundToNull();
        if (b == false) goto L55;
        com.yy.base.a.l("DrawableRecycler", "recycle bg:" + Integer.toHexString(r13.intValue()) + " from view:" + r11.hashCode(), new Object[0]);
        r3 = r3 + c(r10);
    L55:
        if (r5 == false) goto L57;
        r0.setTag(-1313134, Boolean.valueOf(r5));
    L57:
        return r3;
    L54:
        r5 = r7;
        goto L55
    L20:
        if ((r11 instanceof d) == false) goto L42;
        d r4 = (d) r11;
        Drawable r14 = r4.getImageDrawableInner();
        if (r14 == null) goto L42;
        Object r15 = r0.getTag(-1313132);
        if (r15 == null) goto L42;
        if ((r15 instanceof Integer) == false) goto L42;
        Integer r16 = (Integer) r15;
        if (r16.intValue() == (-1)) goto L42;
        if ((r14 instanceof AnimationDrawable) == false) goto L34;
        AnimationDrawable r17 = (AnimationDrawable) r14;
        if (r17.isRunning() == false) goto L34;
        r17.stop();
    L34:
        r4.yb();
        InterfaceC0813a r6 = c;
        if (r6 == null) goto L38;
        r6.a(r11);
    L38:
        if (b == false) goto L40;
        com.yy.base.a.l("DrawableRecycler", "recycle image:" + Integer.toHexString(r16.intValue()) + " from view:" + r11.hashCode(), new Object[0]);
        r3 = c(r14) + 0;
    L41:
        r7 = true;
        goto L43
    L40:
        r3 = 0;
        goto L41
    L13:
        if ((r2 instanceof Boolean) == false) goto L17;
        if (((Boolean) r2).booleanValue() == false) goto L17;
        return 0;
    }

    public static void v(InterfaceC0813a r0) {
        c = r0;
    }
}
