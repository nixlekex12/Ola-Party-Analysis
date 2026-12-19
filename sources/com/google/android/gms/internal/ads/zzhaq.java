package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhaq extends IOException {
    zzhaq() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    zzhaq(String r2, Throwable r3) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.valueOf(r2)), r3);
    }

    zzhaq(Throwable r2) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", r2);
    }
}
