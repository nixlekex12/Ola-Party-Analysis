package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.ScaleDrawable;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class k1 {
    private static final int[] a = null;
    private static final int[] b = null;
    public static final Rect c = null;

    @RequiresApi
    static class a {
        private static final boolean a = false;
        private static final Method b = null;
        private static final Field c = null;
        private static final Field d = null;
        private static final Field e = null;
        private static final Field f = null;

        static {
            Class<?> r3 = Class.forName("android.graphics.Insets");     // Catch: NoSuchFieldException -> L17 ClassNotFoundException -> L19 NoSuchMethodException -> L21
            Method r4 = Drawable.class.getMethod("getOpticalInsets", new Class[0]);     // Catch: NoSuchFieldException -> L17 ClassNotFoundException -> L19 NoSuchMethodException -> L21
            Field r5 = r3.getField("left");     // Catch: NoSuchFieldException -> L14 ClassNotFoundException -> L15 NoSuchMethodException -> L16
            Field r6 = r3.getField("top");     // Catch: NoSuchFieldException -> L11 ClassNotFoundException -> L12 NoSuchMethodException -> L13
            Field r7 = r3.getField("right");     // Catch: Throwable -> L10
            Field r8 = r3.getField("bottom");     // Catch: Throwable -> L9
            boolean r9 = true;
        L25:
            if (r9 == false) goto L27;
            b = r4;
            c = r5;
            d = r6;
            e = r7;
            f = r8;
            a = true;
            return;
        L27:
            b = null;
            c = null;
            d = null;
            e = null;
            f = null;
            a = false;
            return;
        L24:
            r8 = null;
            r9 = false;
        L10:
            r7 = null;
            goto L24
        L12:
            r6 = null;
        L23:
            r7 = r6;
        L11:
            r6 = null;
        L13:
            r6 = null;
            goto L23
        L15:
            r5 = null;
        L20:
            r6 = r5;
        L14:
            r5 = null;
        L18:
            r6 = r5;
        L16:
            r5 = null;
        L22:
            r6 = r5;
            goto L23
        L19:
            r4 = null;
            r5 = null;
        L17:
            r4 = null;
            r5 = null;
        L21:
            r4 = null;
            r5 = null;
            goto L22
        }

        @NonNull
        static Rect a(@NonNull Drawable r5) {
            if (Build.VERSION.SDK_INT >= 29) goto L11;
            if (a == false) goto L11;
            Object r6 = b.invoke(r5, new Object[0]);     // Catch: Throwable -> L12
            if (r6 == null) goto L11;
            return new Rect(c.getInt(r6), d.getInt(r6), e.getInt(r6), f.getInt(r6));
        L11:
            return k1.c;
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static Insets a(Drawable r0) {
            return l1.a(r0);
        }
    }

    static {
        a = new int[]{R.attr.state_checked};
        b = new int[0];
        c = new Rect();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(@NonNull Drawable r4) {
        if ((r4 instanceof DrawableContainer) == false) goto L13;
        Drawable.ConstantState r5 = r4.getConstantState();
        if ((r5 instanceof DrawableContainer.DrawableContainerState) == false) goto L23;
        Drawable[] r6 = ((DrawableContainer.DrawableContainerState) r5).getChildren();
        int r0 = r6.length;
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L28;
        if (a(r6[r2]) == false) goto L10;
        r2 = r2 + 1;
        goto L7
    L10:
        return false;
    L28:
        return true;
    L23:
        return true;
    L13:
        if ((r4 instanceof androidx.core.graphics.drawable.r) == false) goto L18;
        Drawable r7 = ((androidx.core.graphics.drawable.r) r4).b();
    L16:
        return a(r7);
    L18:
        if ((r4 instanceof androidx.appcompat.graphics.drawable.c) == false) goto L21;
        r7 = ((androidx.appcompat.graphics.drawable.c) r4).getWrappedDrawable();
        goto L16
    L21:
        if ((r4 instanceof ScaleDrawable) == false) goto L27;
        r7 = ((ScaleDrawable) r4).getDrawable();
        goto L16
    L27:
        return true;
    }

    static void b(@NonNull Drawable r3) {
        String r0 = r3.getClass().getName();
        int r1 = Build.VERSION.SDK_INT;
        if (r1 != 21) goto L8;
        if ("android.graphics.drawable.VectorDrawable".equals(r0) == false) goto L8;
    L6:
        c(r3);
        return;
    L8:
        if (r1 >= 29) goto L10;
        return;
    L10:
        if (r1 < 31) goto L12;
        return;
    L12:
        if ("android.graphics.drawable.ColorStateListDrawable".equals(r0) == true) goto L6;
    }

    private static void c(Drawable r2) {
        int[] r0 = r2.getState();
        if (r0 != null) goto L5;
    L8:
        r2.setState(a);
    L9:
        r2.setState(r0);
        return;
    L5:
        if (r0.length == 0) goto L8;
        r2.setState(b);
        goto L9
    }

    @NonNull
    public static Rect d(@NonNull Drawable r4) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        Insets r5 = b.a(r4);
        return new Rect(r5.left, r5.top, r5.right, r5.bottom);
    L7:
        return a.a(androidx.core.graphics.drawable.a.q(r4));
    }

    public static PorterDuff.Mode e(int r1, PorterDuff.Mode r2) {
        if (r1 == 3) goto L21;
        if (r1 == 5) goto L19;
        if (r1 == 9) goto L17;
        switch(r1) {
            case 14: goto L15;
            case 15: goto L13;
            case 16: goto L11;
            default: goto L9;
        };
    L9:
        return r2;
    L11:
        return PorterDuff.Mode.ADD;
    L13:
        return PorterDuff.Mode.SCREEN;
    L15:
        return PorterDuff.Mode.MULTIPLY;
    L17:
        return PorterDuff.Mode.SRC_ATOP;
    L19:
        return PorterDuff.Mode.SRC_IN;
    L21:
        return PorterDuff.Mode.SRC_OVER;
    }
}
