package com.google.android.gms.internal.ads;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
final class zzgdk extends OutputStream {
    zzgdk() {
    }

    public final String toString() {
        return "ByteStreams.nullOutputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int r1) {
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r1) {
        r1.getClass();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r1, int r2, int r3) {
        r1.getClass();
        zzfyg.zzi(r2, r3 + r2, r1.length);
    }
}
