package com.google.android.libraries.places.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzafk extends IOException {
    zzafk() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    zzafk(String r2, Throwable r3) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.valueOf(r2)), r3);
    }

    zzafk(Throwable r2) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", r2);
    }
}
