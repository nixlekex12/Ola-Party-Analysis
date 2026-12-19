package org.chromium.base;

import android.content.Context;
import android.text.TextUtils;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@MainDex
public class JNIUtils {
    private static Boolean a;
    private static ClassLoader b;

    static {
    }

    public JNIUtils() {
    }

    private static ClassLoader a() {
        ClassLoader r0 = b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return JNIUtils.class.getClassLoader();
    }

    @CalledByNative
    public static ClassLoader getSplitClassLoader(String r2) {
        Context r0 = c.d();
        if (TextUtils.isEmpty(r2) == true) goto L9;
        if (BundleUtils.f(r0, r2) == false) goto L9;
        return BundleUtils.a(r0, r2).getClassLoader();
    L9:
        return a();
    }

    @CalledByNative
    public static boolean isSelectiveJniRegistrationEnabled() {
        if (a != null) goto L6;
        a = Boolean.FALSE;
    L6:
        return a.booleanValue();
    }
}
