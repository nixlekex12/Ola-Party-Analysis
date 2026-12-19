package com.duowan.sword.plugin.javaoom.hprof;

/* JADX INFO: loaded from: classes2.dex */
public class NativeHandler {
    private static boolean sSoLoaded;

    static {
        load();
    }

    public NativeHandler() {
    }

    public static native boolean isARM64();

    public static boolean load() {
        if (sSoLoaded == true) goto L6;
        boolean r0 = com.duowan.sword.plugin.kotlinx.a.a("sword-java-leak");
        sSoLoaded = r0;
        return r0;
    L6:
        return true;
    }
}
