package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.a1;
import androidx.appcompat.widget.p0;
import androidx.appcompat.widget.q0;
import androidx.appcompat.widget.r0;
import androidx.appcompat.widget.y0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class TextViewCompat {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface AutoSizeTextType {
    }

    @RequiresApi
    static class a {
        @DoNotInline
        static boolean a(TextView r0) {
            return r0.getIncludeFontPadding();
        }

        @DoNotInline
        static int b(TextView r0) {
            return r0.getMaxLines();
        }

        @DoNotInline
        static int c(TextView r0) {
            return r0.getMinLines();
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static Drawable[] a(TextView r0) {
            return r0.getCompoundDrawablesRelative();
        }

        @DoNotInline
        static int b(View r0) {
            return r0.getLayoutDirection();
        }

        @DoNotInline
        static int c(View r0) {
            return r0.getTextDirection();
        }

        @DoNotInline
        static Locale d(TextView r0) {
            return r0.getTextLocale();
        }

        @DoNotInline
        static void e(TextView r0, Drawable r1, Drawable r2, Drawable r3, Drawable r4) {
            r0.setCompoundDrawablesRelative(r1, r2, r3, r4);
        }

        @DoNotInline
        static void f(TextView r0, int r1, int r2, int r3, int r4) {
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r2, r3, r4);
        }

        @DoNotInline
        static void g(TextView r0, Drawable r1, Drawable r2, Drawable r3, Drawable r4) {
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r2, r3, r4);
        }

        @DoNotInline
        static void h(View r0, int r1) {
            r0.setTextDirection(r1);
        }
    }

    @RequiresApi
    static class c {
        @DoNotInline
        static int a(TextView r0) {
            return y0.a(r0);
        }

        @DoNotInline
        static ColorStateList b(TextView r0) {
            return v.a(r0);
        }

        @DoNotInline
        static PorterDuff.Mode c(TextView r0) {
            return t.a(r0);
        }

        @DoNotInline
        static int d(TextView r0) {
            return a1.a(r0);
        }

        @DoNotInline
        static void e(TextView r0, int r1) {
            x.a(r0, r1);
        }

        @DoNotInline
        static void f(TextView r0, ColorStateList r1) {
            y.a(r0, r1);
        }

        @DoNotInline
        static void g(TextView r0, PorterDuff.Mode r1) {
            u.a(r0, r1);
        }

        @DoNotInline
        static void h(TextView r0, int r1) {
            w.a(r0, r1);
        }
    }

    @RequiresApi
    static class d {
        @DoNotInline
        static DecimalFormatSymbols a(Locale r0) {
            return z.a(r0);
        }
    }

    @RequiresApi
    static class e {
        @DoNotInline
        static int a(TextView r0) {
            return d0.a(r0);
        }

        @DoNotInline
        static int b(TextView r0) {
            return e0.a(r0);
        }

        @DoNotInline
        static int c(TextView r0) {
            return p0.a(r0);
        }

        @DoNotInline
        static int[] d(TextView r0) {
            return c0.a(r0);
        }

        @DoNotInline
        static int e(TextView r0) {
            return a0.a(r0);
        }

        @DoNotInline
        static void f(TextView r0, int r1, int r2, int r3, int r4) {
            q0.a(r0, r1, r2, r3, r4);
        }

        @DoNotInline
        static void g(TextView r0, int[] r1, int r2) {
            r0.a(r0, r1, r2);
        }

        @DoNotInline
        static void h(TextView r0, int r1) {
            b0.a(r0, r1);
        }
    }

    @RequiresApi
    static class f {
        @DoNotInline
        static String[] a(DecimalFormatSymbols r0) {
            return g0.a(r0);
        }

        @DoNotInline
        static PrecomputedText.Params b(TextView r0) {
            return f0.a(r0);
        }

        @DoNotInline
        static void c(TextView r0, int r1) {
            h0.a(r0, r1);
        }
    }

    @RequiresApi
    private static class g implements ActionMode.Callback {
        private final ActionMode.Callback a;
        private final TextView b;
        private Class<?> c;
        private Method d;
        private boolean e;
        private boolean f;

        g(ActionMode.Callback r1, TextView r2) {
            this.a = r1;
            this.b = r2;
        }

        private Intent a() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        private Intent b(ResolveInfo r3, TextView r4) {
            Intent r5 = a().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !e(r4));
            ActivityInfo r6 = r3.activityInfo;
            return r5.setClassName(r6.packageName, r6.name);
        }

        private List<ResolveInfo> c(Context r4, PackageManager r5) {
            ArrayList r0 = new ArrayList();
            if ((r4 instanceof Activity) == true) goto L5;
            return r0;
        L5:
            Iterator<ResolveInfo> r6 = r5.queryIntentActivities(a(), 0).iterator();
        L7:
            if (r6.hasNext() == false) goto L11;
            ResolveInfo r1 = r6.next();
            if (f(r1, r4) == false) goto L7;
            r0.add(r1);
            goto L7
        L11:
            return r0;
        }

        private boolean e(TextView r2) {
            if ((r2 instanceof Editable) == true) goto L5;
        L9:
            return false;
        L5:
            if (r2.onCheckIsTextEditor() == false) goto L9;
            if (r2.isEnabled() == false) goto L9;
            return true;
        }

        private boolean f(ResolveInfo r4, Context r5) {
            if (r5.getPackageName().equals(r4.activityInfo.packageName) == false) goto L5;
            return true;
        L5:
            ActivityInfo r6 = r4.activityInfo;
            if (r6.exported == true) goto L8;
            return false;
        L8:
            String r7 = r6.permission;
            if (r7 != null) goto L11;
            return true;
        L11:
            if (i0.a(r5, r7) == 0) goto L16;
            return false;
        L16:
            return true;
        }

        private void g(Menu r9) {
            Context r0 = this.b.getContext();
            PackageManager r1 = r0.getPackageManager();
            if (this.f == true) goto L28;
            this.f = true;
            Class<?> r2 = Class.forName("com.android.internal.view.menu.MenuBuilder");     // Catch: Throwable -> L7
            this.c = r2;     // Catch: Throwable -> L7
            this.d = r2.getDeclaredMethod("removeItemAt", new Class[]{Integer.TYPE});     // Catch: Throwable -> L7
            this.e = true;     // Catch: Throwable -> L7
        L7:
            this.c = null;
            this.d = null;
            this.e = false;
        L28:
            if (this.e == true) goto L11;
        L13:
            Method r3 = r9.getClass().getDeclaredMethod("removeItemAt", new Class[]{Integer.TYPE});     // Catch: Throwable -> L27
        L14:
            int r4 = r9.size() - 1;     // Catch: Throwable -> L27
        L15:
            if (r4 < 0) goto L22;
            MenuItem r6 = r9.getItem(r4);     // Catch: Throwable -> L27
            if (r6.getIntent() == null) goto L21;
            if ("android.intent.action.PROCESS_TEXT".equals(r6.getIntent().getAction()) == false) goto L21;
            r3.invoke(r9, new Object[]{Integer.valueOf(r4)});     // Catch: Throwable -> L27
        L21:
            r4 = r4 - 1;
            goto L15
        L22:
            List<ResolveInfo> r5 = c(r0, r1);
            int r7 = 0;
        L24:
            if (r7 >= r5.size()) goto L37;
            ResolveInfo r8 = r5.get(r7);
            r9.add(0, 0, r7 + 100, r8.loadLabel(r1)).setIntent(b(r8, this.b)).setShowAsAction(1);
            r7 = r7 + 1;
            goto L24
        L37:
            return;
        L11:
            if (this.c.isInstance(r9) == false) goto L13;
            r3 = this.d;     // Catch: Throwable -> L27
        }

        @NonNull
        ActionMode.Callback d() {
            return this.a;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode r2, MenuItem r3) {
            return this.a.onActionItemClicked(r2, r3);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode r2, Menu r3) {
            return this.a.onCreateActionMode(r2, r3);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode r2) {
            this.a.onDestroyActionMode(r2);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode r2, Menu r3) {
            g(r3);
            return this.a.onPrepareActionMode(r2, r3);
        }
    }

    @NonNull
    public static Drawable[] a(@NonNull TextView r0) {
        return b.a(r0);
    }

    public static int b(@NonNull TextView r1) {
        return r1.getPaddingTop() - r1.getPaint().getFontMetricsInt().top;
    }

    public static int c(@NonNull TextView r1) {
        return r1.getPaddingBottom() + r1.getPaint().getFontMetricsInt().bottom;
    }

    public static int d(@NonNull TextView r0) {
        return a.b(r0);
    }

    @RequiresApi
    private static int e(@NonNull TextDirectionHeuristic r2) {
        if (r2 != TextDirectionHeuristics.FIRSTSTRONG_RTL) goto L6;
        return 1;
    L6:
        if (r2 != TextDirectionHeuristics.FIRSTSTRONG_LTR) goto L9;
        return 1;
    L9:
        if (r2 != TextDirectionHeuristics.ANYRTL_LTR) goto L13;
        return 2;
    L13:
        if (r2 != TextDirectionHeuristics.LTR) goto L17;
        return 3;
    L17:
        if (r2 != TextDirectionHeuristics.RTL) goto L21;
        return 4;
    L21:
        if (r2 != TextDirectionHeuristics.LOCALE) goto L25;
        return 5;
    L25:
        if (r2 != TextDirectionHeuristics.FIRSTSTRONG_LTR) goto L29;
        return 6;
    L29:
        if (r2 != TextDirectionHeuristics.FIRSTSTRONG_RTL) goto L32;
        return 7;
    L32:
        return 1;
    }

    @RequiresApi
    private static TextDirectionHeuristic f(@NonNull TextView r4) {
        if ((r4.getTransformationMethod() instanceof PasswordTransformationMethod) == true) goto L5;
        boolean r2 = false;
        if (Build.VERSION.SDK_INT < 28) goto L20;
        if ((r4.getInputType() & 15) != 3) goto L20;
        byte r5 = Character.getDirectionality(f.a(d.a(b.d(r4)))[0].codePointAt(0));
        if (r5 == 1) goto L18;
        if (r5 == 2) goto L18;
        return TextDirectionHeuristics.LTR;
    L18:
        return TextDirectionHeuristics.RTL;
    L20:
        if (b.b(r4) != 1) goto L23;
        r2 = true;
    L23:
        switch(b.c(r4)) {
            case 2: goto L37;
            case 3: goto L35;
            case 4: goto L33;
            case 5: goto L31;
            case 6: goto L29;
            case 7: goto L27;
            default: goto L24;
        };
    L24:
        if (r2 == false) goto L39;
        return TextDirectionHeuristics.FIRSTSTRONG_RTL;
    L39:
        return TextDirectionHeuristics.FIRSTSTRONG_LTR;
    L27:
        return TextDirectionHeuristics.FIRSTSTRONG_RTL;
    L29:
        return TextDirectionHeuristics.FIRSTSTRONG_LTR;
    L31:
        return TextDirectionHeuristics.LOCALE;
    L33:
        return TextDirectionHeuristics.RTL;
    L35:
        return TextDirectionHeuristics.LTR;
    L37:
        return TextDirectionHeuristics.ANYRTL_LTR;
    L5:
        return TextDirectionHeuristics.LTR;
    }

    @NonNull
    public static androidx.core.text.o.a g(@NonNull TextView r4) {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 >= 28) goto L5;
        androidx.core.text.o.a.C0048a r1 = new androidx.core.text.o.a.C0048a(new TextPaint(r4.getPaint()));
        if (r0 < 23) goto L9;
        r1.b(c.a(r4));
        r1.c(c.d(r4));
    L9:
        r1.d(f(r4));
        return r1.a();
    L5:
        return new androidx.core.text.o.a(f.b(r4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void h(@NonNull TextView r2, int r3, int r4, int r5, int r6) throws IllegalArgumentException {
        if (Build.VERSION.SDK_INT < 27) goto L6;
        e.f(r2, r3, r4, r5, r6);
        return;
    L6:
        if ((r2 instanceof androidx.core.widget.b) == false) goto L10;
        ((androidx.core.widget.b) r2).setAutoSizeTextTypeUniformWithConfiguration(r3, r4, r5, r6);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void i(@NonNull TextView r2, @Nullable ColorStateList r3) {
        androidx.core.util.h.g(r2);
        if (Build.VERSION.SDK_INT < 24) goto L6;
        c.f(r2, r3);
        return;
    L6:
        if ((r2 instanceof k0) == false) goto L10;
        ((k0) r2).setSupportCompoundDrawablesTintList(r3);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(@NonNull TextView r2, @Nullable PorterDuff.Mode r3) {
        androidx.core.util.h.g(r2);
        if (Build.VERSION.SDK_INT < 24) goto L6;
        c.g(r2, r3);
        return;
    L6:
        if ((r2 instanceof k0) == false) goto L10;
        ((k0) r2).setSupportCompoundDrawablesTintMode(r3);
        return;
    }

    public static void k(@NonNull TextView r0, @Nullable Drawable r1, @Nullable Drawable r2, @Nullable Drawable r3, @Nullable Drawable r4) {
        b.e(r0, r1, r2, r3, r4);
    }

    public static void l(@NonNull TextView r0, @NonNull ActionMode.Callback r1) {
        r0.setCustomSelectionActionModeCallback(t(r0, r1));
    }

    public static void m(@NonNull TextView r3, @IntRange @Px int r4) {
        androidx.core.util.h.d(r4);
        if (Build.VERSION.SDK_INT < 28) goto L6;
        f.c(r3, r4);
        return;
    L6:
        Paint.FontMetricsInt r0 = r3.getPaint().getFontMetricsInt();
        if (a.a(r3) == false) goto L9;
        int r1 = r0.top;
    L11:
        if (r4 <= Math.abs(r1)) goto L14;
        int r5 = r4 + r1;
        r3.setPadding(r3.getPaddingLeft(), r5, r3.getPaddingRight(), r3.getPaddingBottom());
        return;
    L14:
        return;
    L9:
        r1 = r0.ascent;
        goto L11
    }

    public static void n(@NonNull TextView r3, @IntRange @Px int r4) {
        androidx.core.util.h.d(r4);
        Paint.FontMetricsInt r0 = r3.getPaint().getFontMetricsInt();
        if (a.a(r3) == false) goto L5;
        int r1 = r0.bottom;
    L7:
        if (r4 <= Math.abs(r1)) goto L10;
        int r5 = r4 - r1;
        r3.setPadding(r3.getPaddingLeft(), r3.getPaddingTop(), r3.getPaddingRight(), r5);
        return;
    L10:
        return;
    L5:
        r1 = r0.descent;
        goto L7
    }

    public static void o(@NonNull TextView r2, @IntRange @Px int r3) {
        androidx.core.util.h.d(r3);
        int r0 = r2.getPaint().getFontMetricsInt(null);
        if (r3 == r0) goto L6;
        r2.setLineSpacing(r3 - r0, 1.0f);
        return;
    }

    public static void p(@NonNull TextView r2, @NonNull androidx.core.text.o r3) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        androidx.core.text.o r4 = r3.b();
    L5:
        r2.setText(r4);
        return;
    L6:
        boolean r0 = g(r2).a(r3.a());
        r4 = r3;
        if (r0 == true) goto L5;
        throw new IllegalArgumentException("Given text can not be applied to TextView.");
    }

    public static void q(@NonNull TextView r2, @StyleRes int r3) {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        s.a(r2, r3);
        return;
    L5:
        r2.setTextAppearance(r2.getContext(), r3);
    }

    public static void r(@NonNull TextView r2, @NonNull androidx.core.text.o.a r3) {
        int r0 = Build.VERSION.SDK_INT;
        b.h(r2, e(r3.d()));
        if (r0 >= 23) goto L8;
        float r1 = r3.e().getTextScaleX();
        r2.getPaint().set(r3.e());
        if (r1 != r2.getTextScaleX()) goto L7;
        r2.setTextScaleX((r1 / 2.0f) + 1.0f);
    L7:
        r2.setTextScaleX(r1);
        return;
    L8:
        r2.getPaint().set(r3.e());
        c.e(r2, r3.b());
        c.h(r2, r3.c());
    }

    @Nullable
    @RestrictTo
    public static ActionMode.Callback s(@Nullable ActionMode.Callback r2) {
        if ((r2 instanceof g) == true) goto L5;
        return r2;
    L5:
        if (Build.VERSION.SDK_INT >= 26) goto L7;
        return r2;
    L7:
        return ((g) r2).d();
    }

    @Nullable
    @RestrictTo
    public static ActionMode.Callback t(@NonNull TextView r2, @Nullable ActionMode.Callback r3) {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 >= 26) goto L5;
    L12:
        return r3;
    L5:
        if (r0 > 27) goto L12;
        if ((r3 instanceof g) == true) goto L12;
        if (r3 == null) goto L12;
        return new g(r3, r2);
    }
}
