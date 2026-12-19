package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
final class ImmLeaksCleaner implements l {
    private static int b;
    private static Field c;
    private static Field d;
    private static Field f;
    private Activity a;

    static {
    }

    ImmLeaksCleaner(Activity r1) {
        this.a = r1;
    }

    @MainThread
    private static void a() {
        b = 2;     // Catch: NoSuchFieldException -> L5
        Field r0 = InputMethodManager.class.getDeclaredField("mServedView");     // Catch: NoSuchFieldException -> L5
        d = r0;     // Catch: NoSuchFieldException -> L5
        r0.setAccessible(true);     // Catch: NoSuchFieldException -> L5
        Field r1 = InputMethodManager.class.getDeclaredField("mNextServedView");     // Catch: NoSuchFieldException -> L5
        f = r1;     // Catch: NoSuchFieldException -> L5
        r1.setAccessible(true);     // Catch: NoSuchFieldException -> L5
        Field r2 = InputMethodManager.class.getDeclaredField("mH");     // Catch: NoSuchFieldException -> L5
        c = r2;     // Catch: NoSuchFieldException -> L5
        r2.setAccessible(true);     // Catch: NoSuchFieldException -> L5
        b = 1;     // Catch: NoSuchFieldException -> L5
        return;
    }

    @Override // androidx.lifecycle.l
    public void onStateChanged(@NonNull n r3, @NonNull Lifecycle.Event r4) {
        if (r4 == Lifecycle.Event.ON_DESTROY) goto L6;
        return;
    L6:
        if (b != 0) goto L9;
        a();
    L9:
        if (b != 1) goto L36;
        InputMethodManager r5 = (InputMethodManager) this.a.getSystemService("input_method");
        Object r6 = c.get(r5);     // Catch: IllegalAccessException -> L37
        if (r6 != null) goto L14;
        return;
    L14:
        monitor-enter(r6);
        View r0 = (View) d.get(r5);     // Catch: Throwable -> L28 ClassCastException -> L30 IllegalAccessException -> L32
        if (r0 != null) goto L20;
        monitor-exit(r6);     // Catch: Throwable -> L28
        return;
    L20:
        if (r0.isAttachedToWindow() == false) goto L38;
        monitor-exit(r6);     // Catch: Throwable -> L28
        return;
    L38:
        f.set(r5, null);     // Catch: IllegalAccessException -> L26 Throwable -> L28
        monitor-exit(r6);     // Catch: Throwable -> L28
        r5.isActive();
        return;
    L27:
        return;
    L28:
        th = move-exception;
        throw th;
    L31:
        return;
    L33:
        return;
    L45:
        return;
    }
}
