package org.chromium.net;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public abstract class e {
    private static final String b = "e";
    protected final Context a;

    static {
    }

    protected e(Context r2) {
        if (r2 == null) goto L7;
        this.a = r2;
        return;
    L7:
        throw new IllegalArgumentException("Context must not be null");
    }

    private static boolean a(Context r4, Set<e> r5) {
        int r0 = r4.getResources().getIdentifier("CronetProviderClassName", "string", r4.getPackageName());
        boolean r1 = false;
        if (r0 != 0) goto L5;
        return false;
    L5:
        String r2 = r4.getResources().getString(r0);
        if (r2 != null) goto L8;
    L19:
        return r1;
    L8:
        if (r2.equals("com.google.android.gms.net.PlayServicesCronetProvider") == true) goto L19;
        if (r2.equals("com.google.android.gms.net.GmsCoreCronetProvider") == true) goto L19;
        if (r2.equals("org.chromium.net.impl.JavaCronetProvider") == true) goto L19;
        if (r2.equals("org.chromium.net.impl.NativeCronetProvider") == true) goto L19;
        r1 = true;
        if (b(r4, r2, r5, true) == true) goto L19;
        Log.e(b, "Unable to instantiate Cronet implementation class " + r2 + " that is listed as in the app string resource file under CronetProviderClassName key");
        goto L19
    }

    private static boolean b(Context r5, String r6, Set<e> r7, boolean r8) {
        r7.add((e) r5.getClassLoader().loadClass(r6).asSubclass(e.class).getConstructor(new Class[]{Context.class}).newInstance(new Object[]{r5}));     // Catch: ClassNotFoundException -> L5 IllegalAccessException -> L7 Throwable -> L9 InvocationTargetException -> L11 InstantiationException -> L13
        return true;
    L9:
        e = move-exception;
        h(r6, r8, e);
        return false;
    }

    public static List<e> d(Context r3) {
        LinkedHashSet r0 = new LinkedHashSet();
        a(r3, r0);
        b(r3, "com.google.android.gms.net.PlayServicesCronetProvider", r0, false);
        b(r3, "com.google.android.gms.net.GmsCoreCronetProvider", r0, false);
        b(r3, "org.chromium.net.impl.NativeCronetProvider", r0, false);
        b(r3, "org.chromium.net.impl.JavaCronetProvider", r0, false);
        return Collections.unmodifiableList(new ArrayList(r0));
    }

    private static void h(String r2, boolean r3, Exception r4) {
        if (r3 == false) goto L4;
        Log.e(b, "Unable to load provider class: " + r2, r4);
        return;
    L4:
        Log.isLoggable(b, 3);
    }

    public abstract d.a c();

    public abstract String e();

    public abstract String f();

    public abstract boolean g();

    public String toString() {
        return "[class=" + getClass().getName() + ", name=" + e() + ", version=" + f() + ", enabled=" + g() + "]";
    }
}
