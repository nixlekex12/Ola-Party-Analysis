package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import com.live.party.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class x1 {
    private static final PorterDuff.Mode h = null;
    private static x1 i;
    private static final c j = null;
    private WeakHashMap<Context, androidx.collection.i<ColorStateList>> a;
    private androidx.collection.h<String, e> b;
    private androidx.collection.i<String> c;
    private final WeakHashMap<Context, androidx.collection.e<WeakReference<Drawable.ConstantState>>> d;
    private TypedValue e;
    private boolean f;
    private f g;

    static class a implements e {
        a() {
        }

        @Override // androidx.appcompat.widget.x1.e
        public Drawable a(@NonNull Context r2, @NonNull XmlPullParser r3, @NonNull AttributeSet r4, @Nullable Resources.Theme r5) {
            return androidx.appcompat.graphics.drawable.a.m(r2, r2.getResources(), r3, r4, r5);
        L4:
            e = move-exception;
            Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
            return null;
        }
    }

    private static class b implements e {
        b() {
        }

        @Override // androidx.appcompat.widget.x1.e
        public Drawable a(@NonNull Context r2, @NonNull XmlPullParser r3, @NonNull AttributeSet r4, @Nullable Resources.Theme r5) {
            return androidx.vectordrawable.graphics.drawable.c.a(r2, r2.getResources(), r3, r4, r5);
        L4:
            e = move-exception;
            Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
            return null;
        }
    }

    private static class c extends androidx.collection.f<Integer, PorterDuffColorFilter> {
        public c(int r1) {
            super(r1);
        }

        private static int a(int r1, PorterDuff.Mode r2) {
            return ((r1 + 31) * 31) + r2.hashCode();
        }

        PorterDuffColorFilter b(int r1, PorterDuff.Mode r2) {
            return get(Integer.valueOf(a(r1, r2)));
        }

        PorterDuffColorFilter c(int r1, PorterDuff.Mode r2, PorterDuffColorFilter r3) {
            return put(Integer.valueOf(a(r1, r2)), r3);
        }
    }

    static class d implements e {
        d() {
        }

        @Override // androidx.appcompat.widget.x1.e
        public Drawable a(@NonNull Context r5, @NonNull XmlPullParser r6, @NonNull AttributeSet r7, @Nullable Resources.Theme r8) {
            String r0 = r7.getClassAttribute();
            if (r0 != null) goto L9;
        L8:
            return null;
        L9:
            Drawable r1 = (Drawable) d.class.getClassLoader().loadClass(r0).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L6
            androidx.appcompat.resources.c.c(r1, r5.getResources(), r6, r7, r8);     // Catch: Exception -> L6
            return r1;
        L6:
            e = move-exception;
            Log.e("DrawableDelegate", "Exception while inflating <drawable>", e);
            goto L8
        }
    }

    private interface e {
        Drawable a(@NonNull Context r1, @NonNull XmlPullParser r2, @NonNull AttributeSet r3, @Nullable Resources.Theme r4);
    }

    @RestrictTo
    public interface f {
        @Nullable
        Drawable a(@NonNull x1 r1, @NonNull Context r2, @DrawableRes int r3);

        @Nullable
        ColorStateList b(@NonNull Context r1, @DrawableRes int r2);

        @Nullable
        PorterDuff.Mode c(int r1);

        boolean d(@NonNull Context r1, @DrawableRes int r2, @NonNull Drawable r3);

        boolean e(@NonNull Context r1, @DrawableRes int r2, @NonNull Drawable r3);
    }

    private static class g implements e {
        g() {
        }

        @Override // androidx.appcompat.widget.x1.e
        public Drawable a(@NonNull Context r1, @NonNull XmlPullParser r2, @NonNull AttributeSet r3, @Nullable Resources.Theme r4) {
            return androidx.vectordrawable.graphics.drawable.h.c(r1.getResources(), r2, r3, r4);
        L4:
            e = move-exception;
            Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
            return null;
        }
    }

    static {
        h = PorterDuff.Mode.SRC_IN;
        j = new c(6);
    }

    public x1() {
        this.d = new WeakHashMap(0);
    }

    private void a(@NonNull String r2, @NonNull e r3) {
        if (this.b != null) goto L5;
        this.b = new androidx.collection.h();
    L5:
        this.b.put(r2, r3);
    }

    private synchronized boolean b(@NonNull Context r3, long r4, @NonNull Drawable r6) {
        monitor-enter(this);
        Drawable.ConstantState r7 = r6.getConstantState();     // Catch: Throwable -> L13
        if (r7 == null) goto L12;
        androidx.collection.e<WeakReference<Drawable.ConstantState>> r0 = this.d.get(r3);     // Catch: Throwable -> L13
        if (r0 != null) goto L8;
        r0 = new androidx.collection.e();     // Catch: Throwable -> L13
        this.d.put(r3, r0);     // Catch: Throwable -> L13
    L8:
        r0.m(r4, new WeakReference(r7));     // Catch: Throwable -> L13
        boolean r5 = true;
    L10:
        monitor-exit(this);
        return r5;
    L12:
        r5 = false;
    L13:
        th = move-exception;
        throw th;
    }

    private void c(@NonNull Context r3, @DrawableRes int r4, @NonNull ColorStateList r5) {
        if (this.a != null) goto L5;
        this.a = new WeakHashMap();
    L5:
        androidx.collection.i<ColorStateList> r0 = this.a.get(r3);
        if (r0 != null) goto L8;
        r0 = new androidx.collection.i();
        this.a.put(r3, r0);
    L8:
        r0.b(r4, r5);
    }

    private void d(@NonNull Context r2) {
        if (this.f == false) goto L5;
        return;
    L5:
        this.f = true;
        Drawable r3 = j(r2, R.drawable.abc_vector_test);
        if (r3 != null) goto L8;
    L10:
        this.f = false;
        throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
    L8:
        if (q(r3) == false) goto L10;
    }

    private static long e(TypedValue r4) {
        return (((long) r4.assetCookie) << 32) | ((long) r4.data);
    }

    private Drawable f(@NonNull Context r5, @DrawableRes int r6) {
        if (this.e != null) goto L5;
        this.e = new TypedValue();
    L5:
        TypedValue r0 = this.e;
        r5.getResources().getValue(r6, r0, true);
        long r1 = e(r0);
        Drawable r3 = i(r5, r1);
        if (r3 == null) goto L8;
        return r3;
    L8:
        f r4 = this.g;
        if (r4 != null) goto L11;
        Drawable r7 = null;
    L12:
        if (r7 == null) goto L14;
        r7.setChangingConfigurations(r0.changingConfigurations);
        b(r5, r1, r7);
    L14:
        return r7;
    L11:
        r7 = r4.a(this, r5, r6);
        goto L12
    }

    private static PorterDuffColorFilter g(ColorStateList r1, PorterDuff.Mode r2, int[] r3) {
        if (r1 == null) goto L7;
        if (r2 != null) goto L6;
        return null;
    L6:
        return l(r1.getColorForState(r3, 0), r2);
    L7:
        return null;
    }

    public static synchronized x1 h() {
        monitor-enter(x1.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (i != null) goto L7;
        x1 r1 = new x1();     // Catch: Throwable -> L10
        i = r1;     // Catch: Throwable -> L10
        p(r1);     // Catch: Throwable -> L10
    L7:
        x1 r2 = i;     // Catch: Throwable -> L10
        monitor-exit(x1.class);
        return r2;
    }

    private synchronized Drawable i(@NonNull Context r4, long r5) {
        monitor-enter(this);
        androidx.collection.e<WeakReference<Drawable.ConstantState>> r0 = this.d.get(r4);     // Catch: Throwable -> L18
        if (r0 != null) goto L8;
        monitor-exit(this);
        return null;
    L8:
        WeakReference<Drawable.ConstantState> r2 = r0.i(r5);     // Catch: Throwable -> L18
        if (r2 == null) goto L16;
        Drawable.ConstantState r3 = r2.get();     // Catch: Throwable -> L18
        if (r3 == null) goto L15;
        Drawable r6 = r3.newDrawable(r4.getResources());     // Catch: Throwable -> L18
        monitor-exit(this);
        return r6;
    L15:
        r0.n(r5);     // Catch: Throwable -> L18
    L16:
        monitor-exit(this);
        return null;
    L18:
        th = move-exception;
        throw th;
    }

    public static synchronized PorterDuffColorFilter l(int r3, PorterDuff.Mode r4) {
        monitor-enter(x1.class);
        c r1 = j;     // Catch: Throwable -> L9
        PorterDuffColorFilter r2 = r1.b(r3, r4);     // Catch: Throwable -> L9
        if (r2 != null) goto L7;
        r2 = new PorterDuffColorFilter(r3, r4);     // Catch: Throwable -> L9
        r1.c(r3, r4, r2);     // Catch: Throwable -> L9
    L7:
        monitor-exit(x1.class);
        return r2;
    L9:
        th = move-exception;
        throw th;
    }

    private ColorStateList n(@NonNull Context r3, @DrawableRes int r4) {
        WeakHashMap<Context, androidx.collection.i<ColorStateList>> r0 = this.a;
        if (r0 == null) goto L8;
        androidx.collection.i<ColorStateList> r5 = r0.get(r3);
        if (r5 != null) goto L7;
        return null;
    L7:
        return r5.g(r4);
    L8:
        return null;
    }

    private static void p(@NonNull x1 r2) {
        if (Build.VERSION.SDK_INT >= 24) goto L6;
        r2.a("vector", new g());
        r2.a("animated-vector", new b());
        r2.a("animated-selector", new a());
        r2.a("drawable", new d());
        return;
    }

    private static boolean q(@NonNull Drawable r1) {
        if ((r1 instanceof androidx.vectordrawable.graphics.drawable.h) == false) goto L5;
    L8:
        return true;
    L5:
        if ("android.graphics.drawable.VectorDrawable".equals(r1.getClass().getName()) == true) goto L8;
        return false;
    }

    private Drawable r(@NonNull Context r11, @DrawableRes int r12) {
        androidx.collection.h<String, e> r0 = this.b;
        if (r0 != null) goto L5;
    L43:
        return null;
    L5:
        if (r0.isEmpty() == true) goto L43;
        androidx.collection.i<String> r1 = this.c;
        if (r1 == null) goto L14;
        String r2 = r1.g(r12);
        if ("appcompat_skip_skip".equals(r2) == true) goto L13;
        if (r2 == null) goto L16;
        if (this.b.get(r2) == null) goto L13;
    L16:
        if (this.e != null) goto L18;
        this.e = new TypedValue();
    L18:
        TypedValue r3 = this.e;
        Resources r4 = r11.getResources();
        r4.getValue(r12, r3, true);
        long r5 = e(r3);
        Drawable r6 = i(r11, r5);
        if (r6 == null) goto L21;
        return r6;
    L21:
        CharSequence r7 = r3.string;
        if (r7 != null) goto L24;
    L40:
        if (r6 != null) goto L42;
        this.c.b(r12, "appcompat_skip_skip");
    L42:
        return r6;
    L24:
        if (r7.toString().endsWith(".xml") == false) goto L40;
        XmlResourceParser r8 = r4.getXml(r12);     // Catch: Exception -> L38
        AttributeSet r9 = Xml.asAttributeSet(r8);     // Catch: Exception -> L38
    L26:
        int r10 = r8.next();     // Catch: Exception -> L38
        if (r10 == 2) goto L30;
        if (r10 != 1) goto L26;
    L30:
        if (r10 != 2) goto L37;
        String r13 = r8.getName();     // Catch: Exception -> L38
        this.c.b(r12, r13);     // Catch: Exception -> L38
        e r14 = this.b.get(r13);     // Catch: Exception -> L38
        if (r14 == null) goto L34;
        r6 = r14.a(r11, r8, r9, r11.getTheme());     // Catch: Exception -> L38
    L34:
        if (r6 == null) goto L40;
        r6.setChangingConfigurations(r3.changingConfigurations);     // Catch: Exception -> L38
        b(r11, r5, r6);     // Catch: Exception -> L38
        goto L40
    L37:
        throw new XmlPullParserException("No start tag found");     // Catch: Exception -> L38
    L38:
        e = move-exception;
        Log.e("ResourceManagerInternal", "Exception while inflating drawable", e);
    L13:
        return null;
    L14:
        this.c = new androidx.collection.i();
        goto L16
    }

    private Drawable v(@NonNull Context r2, @DrawableRes int r3, boolean r4, @NonNull Drawable r5) {
        ColorStateList r0 = m(r2, r3);
        if (r0 != null) goto L5;
        f r1 = this.g;
        if (r1 == null) goto L16;
        if (r1.d(r2, r3, r5) == false) goto L16;
        return r5;
    L16:
        if (x(r2, r3, r5) == true) goto L22;
        if (r4 == false) goto L23;
        return null;
    L23:
        return r5;
    L22:
        return r5;
    L5:
        if (k1.a(r5) == false) goto L7;
        r5 = r5.mutate();
    L7:
        Drawable r6 = androidx.core.graphics.drawable.a.r(r5);
        androidx.core.graphics.drawable.a.o(r6, r0);
        PorterDuff.Mode r7 = o(r3);
        if (r7 == null) goto L20;
        androidx.core.graphics.drawable.a.p(r6, r7);
        return r6;
    L20:
        return r6;
    }

    static void w(Drawable r2, f2 r3, int[] r4) {
        if (k1.a(r2) == true) goto L5;
    L7:
        boolean r0 = r3.d;
        if (r0 == false) goto L10;
    L13:
        if (r0 == false) goto L15;
        ColorStateList r1 = r3.a;
    L17:
        if (r3.c == false) goto L19;
        PorterDuff.Mode r5 = r3.b;
    L20:
        r2.setColorFilter(g(r1, r5, r4));
    L22:
        if (Build.VERSION.SDK_INT > 23) goto L25;
        r2.invalidateSelf();
        return;
    L25:
        return;
    L19:
        r5 = h;
        goto L20
    L15:
        r1 = null;
        goto L17
    L10:
        if (r3.c == true) goto L13;
        r2.clearColorFilter();
        goto L22
    L5:
        if (r2.mutate() == r2) goto L7;
    }

    public synchronized Drawable j(@NonNull Context r2, @DrawableRes int r3) {
        monitor-enter(this);
        Drawable r4 = k(r2, r3, false);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    synchronized Drawable k(@NonNull Context r2, @DrawableRes int r3, boolean r4) {
        monitor-enter(this);
        d(r2);     // Catch: Throwable -> L14
        Drawable r0 = r(r2, r3);     // Catch: Throwable -> L14
        if (r0 != null) goto L6;
        r0 = f(r2, r3);     // Catch: Throwable -> L14
    L6:
        if (r0 != null) goto L8;
        r0 = ContextCompat.getDrawable(r2, r3);     // Catch: Throwable -> L14
    L8:
        if (r0 == null) goto L10;
        r0 = v(r2, r3, r4, r0);     // Catch: Throwable -> L14
    L10:
        if (r0 == null) goto L12;
        k1.b(r0);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return r0;
    L14:
        th = move-exception;
        throw th;
    }

    synchronized ColorStateList m(@NonNull Context r2, @DrawableRes int r3) {
        monitor-enter(this);
        ColorStateList r0 = n(r2, r3);     // Catch: Throwable -> L13
        if (r0 != null) goto L11;
        f r1 = this.g;     // Catch: Throwable -> L13
        if (r1 != null) goto L8;
        r0 = null;
    L9:
        if (r0 == null) goto L11;
        c(r2, r3, r0);     // Catch: Throwable -> L13
        goto L11
    L8:
        r0 = r1.b(r2, r3);     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return r0;
    L13:
        th = move-exception;
        throw th;
    }

    PorterDuff.Mode o(int r2) {
        f r0 = this.g;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.c(r2);
    }

    public synchronized void s(@NonNull Context r2) {
        monitor-enter(this);
        androidx.collection.e<WeakReference<Drawable.ConstantState>> r3 = this.d.get(r2);     // Catch: Throwable -> L8
        if (r3 == null) goto L6;
        r3.c();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    synchronized Drawable t(@NonNull Context r2, @NonNull o2 r3, @DrawableRes int r4) {
        monitor-enter(this);
        Drawable r0 = r(r2, r4);     // Catch: Throwable -> L13
        if (r0 != null) goto L6;
        r0 = r3.a(r4);     // Catch: Throwable -> L13
    L6:
        if (r0 == null) goto L11;
        Drawable r5 = v(r2, r4, false, r0);     // Catch: Throwable -> L13
        monitor-exit(this);
        return r5;
    L11:
        monitor-exit(this);
        return null;
    L13:
        th = move-exception;
        throw th;
    }

    public synchronized void u(f r1) {
        monitor-enter(this);
        this.g = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    boolean x(@NonNull Context r2, @DrawableRes int r3, @NonNull Drawable r4) {
        f r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.e(r2, r3, r4) == false) goto L7;
        return true;
    }
}
