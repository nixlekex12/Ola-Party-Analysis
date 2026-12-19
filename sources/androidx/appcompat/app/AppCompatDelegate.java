package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.Toolbar;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class AppCompatDelegate {
    private static int a = -100;
    private static final androidx.collection.b<WeakReference<AppCompatDelegate>> b = null;
    private static final Object c = null;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface NightMode {
    }

    static {
        b = new androidx.collection.b();
        c = new Object();
    }

    AppCompatDelegate() {
    }

    static void a(@NonNull AppCompatDelegate r3) {
        Object r0 = c;
        monitor-enter(r0);
        x(r3);     // Catch: Throwable -> L7
        b.add(new WeakReference(r3));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    public static AppCompatDelegate e(@NonNull Activity r1, @Nullable c r2) {
        return new AppCompatDelegateImpl(r1, r2);
    }

    @NonNull
    public static AppCompatDelegate f(@NonNull Dialog r1, @Nullable c r2) {
        return new AppCompatDelegateImpl(r1, r2);
    }

    public static int h() {
        return a;
    }

    static void w(@NonNull AppCompatDelegate r1) {
        Object r0 = c;
        monitor-enter(r0);
        x(r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void x(@NonNull AppCompatDelegate r3) {
        Object r0 = c;
        monitor-enter(r0);
        Iterator<WeakReference<AppCompatDelegate>> r1 = b.iterator();     // Catch: Throwable -> L13
    L6:
        if (r1.hasNext() == false) goto L11;
        AppCompatDelegate r2 = r1.next().get();     // Catch: Throwable -> L13
        if (r2 == r3) goto L10;
        if (r2 != null) goto L6;
    L10:
        r1.remove();     // Catch: Throwable -> L13
        goto L6
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public abstract void A(View r1);

    public abstract void B(View r1, ViewGroup.LayoutParams r2);

    public abstract void C(@Nullable Toolbar r1);

    public void D(@StyleRes int r1) {
    }

    public abstract void E(@Nullable CharSequence r1);

    @Nullable
    public abstract androidx.appcompat.view.b F(@NonNull androidx.appcompat.view.b.a r1);

    public abstract void b(View r1, ViewGroup.LayoutParams r2);

    @Deprecated
    public void c(Context r1) {
    }

    @NonNull
    @CallSuper
    public Context d(@NonNull Context r1) {
        c(r1);
        return r1;
    }

    @Nullable
    public abstract <T extends View> T g(@IdRes int r1);

    @Nullable
    public abstract a i();

    public int j() {
        return -100;
    }

    public abstract MenuInflater k();

    @Nullable
    public abstract ActionBar l();

    public abstract void m();

    public abstract void n();

    public abstract void o(Configuration r1);

    public abstract void p(Bundle r1);

    public abstract void q();

    public abstract void r(Bundle r1);

    public abstract void s();

    public abstract void t(Bundle r1);

    public abstract void u();

    public abstract void v();

    public abstract boolean y(int r1);

    public abstract void z(@LayoutRes int r1);
}
