package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends f0.c {
    private static final Class<?>[] f = null;
    private static final Class<?>[] g = null;
    private final Application a;
    private final f0.b b;
    private final Bundle c;
    private final Lifecycle d;
    private final SavedStateRegistry e;

    static {
        f = new Class[]{Application.class, z.class};
        g = new Class[]{z.class};
    }

    @SuppressLint({"LambdaLast"})
    public a0(@Nullable Application r2, @NonNull androidx.savedstate.b r3, @Nullable Bundle r4) {
        this.e = r3.getSavedStateRegistry();
        this.d = r3.getLifecycle();
        this.c = r4;
        this.a = r2;
        if (r2 == null) goto L5;
        f0.b r5 = f0.a.f(r2);
    L6:
        this.b = r5;
        return;
    L5:
        r5 = f0.d.c();
        goto L6
    }

    private static <T> Constructor<T> c(Class<T> r4, Class<?>[] r5) {
        Object[] r6 = r4.getConstructors();
        int r0 = r6.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        Constructor<T> r2 = (Constructor<T>) r6[r1];
        if (Arrays.equals(r5, r2.getParameterTypes()) == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L8:
        return null;
    }

    @Override // androidx.lifecycle.f0.e
    void a(@NonNull d0 r3) {
        SavedStateHandleController.a(r3, this.e, this.d);
    }

    @Override // androidx.lifecycle.f0.c
    @NonNull
    public <T extends d0> T b(@NonNull String r6, @NonNull Class<T> r7) {
        boolean r0 = a.class.isAssignableFrom(r7);
        if (r0 == true) goto L5;
    L7:
        Constructor r1 = c(r7, g);
    L8:
        if (r1 == null) goto L10;
        SavedStateHandleController r8 = SavedStateHandleController.c(this.e, this.d, r6, this.c);
        if (r0 == true) goto L29;
    L17:
        Object r2 = r1.newInstance(new Object[]{r8.d()});     // Catch: InvocationTargetException -> L20 InstantiationException -> L23 IllegalAccessException -> L26
    L16:
        T r3 = (T) r2;     // Catch: InvocationTargetException -> L20 InstantiationException -> L23 IllegalAccessException -> L26
        r3.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", r8);     // Catch: InvocationTargetException -> L20 InstantiationException -> L23 IllegalAccessException -> L26
        return r3;
    L26:
        e = move-exception;
        throw new RuntimeException("Failed to access " + r7, e);
    L23:
        e = move-exception;
        throw new RuntimeException("A " + r7 + " cannot be instantiated.", e);
    L20:
        e = move-exception;
        throw new RuntimeException("An exception happened in constructor of " + r7, e.getCause());
    L29:
        Application r4 = this.a;     // Catch: InvocationTargetException -> L20 InstantiationException -> L23 IllegalAccessException -> L26
        if (r4 == null) goto L17;
        r2 = r1.newInstance(new Object[]{r4, r8.d()});     // Catch: InvocationTargetException -> L20 InstantiationException -> L23 IllegalAccessException -> L26
        goto L16
    L10:
        return (T) this.b.create(r7);
    L5:
        if (this.a == null) goto L7;
        r1 = c(r7, f);
        goto L8
    }

    @Override // androidx.lifecycle.f0.c, androidx.lifecycle.f0.b
    @NonNull
    public <T extends d0> T create(@NonNull Class<T> r2) {
        String r0 = r2.getCanonicalName();
        if (r0 == null) goto L7;
        return (T) b(r0, r2);
    L7:
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
