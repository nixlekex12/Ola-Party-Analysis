package com.apm.insight.runtime;

import com.apm.insight.nativecrash.NativeImpl;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private static final Comparator<a> a = null;
    private static byte[] b;

    public static class a {
        public String a;
        public int b;
        public int c;

        a() {
            this.a = "unknown";
        }
    }

    static {
        a = new AnonymousClass1();
        b = new byte[4096];
    }

    public static long a(int r4) {
        return NativeImpl.c(r4) * q.a.a();
    }
}
