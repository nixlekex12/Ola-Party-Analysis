package org.chromium.net.impl;

import androidx.annotation.VisibleForTesting;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.UsedByReflection;

/* JADX INFO: loaded from: classes10.dex */
@UsedByReflection
@JNINamespace
@VisibleForTesting
class CronetHostVerifier implements org.chromium.net.j {
    private final q a;

    interface a {
        long a(CronetHostVerifier r1);
    }

    CronetHostVerifier(org.chromium.net.j r2) {
        this.a = new q(r2);
    }

    static long b(CronetHostVerifier r2) {
        return b.b().a(r2);
    }

    @Override // org.chromium.net.j
    public int a(String r2, byte[][] r3) {
        return this.a.a(r2, r3);
    }

    @CalledByNative
    public final int verify(byte[][] r1, String r2, String r3) {
        return a(r3, r1);
    }
}
