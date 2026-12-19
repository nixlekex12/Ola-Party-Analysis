package org.apache.commons.lang3;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public class ObjectUtils {
    public static final Null a = null;

    public static class Null implements Serializable {
        private static final long serialVersionUID = 7092611880189329093L;

        Null() {
        }

        private Object readResolve() {
            return ObjectUtils.a;
        }
    }

    static {
        a = new Null();
    }

    public static <T> T a(T r0, T r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r1;
    }

    @Deprecated
    public static boolean b(Object r0, Object r1) {
        if (r0 != r1) goto L5;
        return true;
    L5:
        if (r0 == null) goto L10;
        if (r1 != null) goto L9;
        return false;
    L9:
        return r0.equals(r1);
    L10:
        return false;
    }

    @Deprecated
    public static int c(Object r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.hashCode();
    }

    public static String d(Object r1) {
        if (r1 != null) goto L5;
        return null;
    L5:
        StringBuilder r0 = new StringBuilder();
        f(r0, r1);
        return r0.toString();
    }

    public static void e(StringBuffer r1, Object r2) {
        if (r2 == null) goto L6;
        r1.append(r2.getClass().getName());
        r1.append('@');
        r1.append(Integer.toHexString(System.identityHashCode(r2)));
        return;
    L6:
        throw new NullPointerException("Cannot get the toString of a null identity");
    }

    public static void f(StringBuilder r1, Object r2) {
        if (r2 == null) goto L6;
        r1.append(r2.getClass().getName());
        r1.append('@');
        r1.append(Integer.toHexString(System.identityHashCode(r2)));
        return;
    L6:
        throw new NullPointerException("Cannot get the toString of a null identity");
    }

    public static boolean g(Object r0, Object r1) {
        return !b(r0, r1);
    }

    @Deprecated
    public static String h(Object r0) {
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.toString();
    }
}
