package org.chromium.base.metrics;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private static CachingUmaRecorder a;
    private static boolean b;

    static {
        a = new CachingUmaRecorder();
        b = true;
    }

    public static b a() {
        return a;
    }
}
