package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbg extends IOException {
    zzbg() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    zzbg(String r2, Throwable r3) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.valueOf(r2)), r3);
    }

    zzbg(Throwable r2) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", r2);
    }
}
