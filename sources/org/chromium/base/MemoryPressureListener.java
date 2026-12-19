package org.chromium.base;

import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@MainDex
public class MemoryPressureListener {
    private static final k<org.chromium.base.memory.a> a = null;

    static {
        a = new k();
    }

    public MemoryPressureListener() {
    }

    public static void a(org.chromium.base.memory.a r1) {
        a.e(r1);
    }

    @CalledByNative
    private static void addNativeCallback() {
        a(new i());
    }
}
