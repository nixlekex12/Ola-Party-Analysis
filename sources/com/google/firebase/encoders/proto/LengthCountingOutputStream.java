package com.google.firebase.encoders.proto;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
final class LengthCountingOutputStream extends OutputStream {
    private long length;

    LengthCountingOutputStream() {
    }

    long getLength() {
        return this.length;
    }

    @Override // java.io.OutputStream
    public void write(int r5) {
        this.length++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] r5) {
        this.length += (long) r5.length;
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] r3, int r4, int r5) {
        if (r4 < 0) goto L12;
        if (r4 > r3.length) goto L12;
        if (r5 < 0) goto L12;
        int r6 = r4 + r5;
        if (r6 > r3.length) goto L12;
        if (r6 < 0) goto L12;
        this.length += (long) r5;
        return;
    L12:
        throw new IndexOutOfBoundsException();
    }
}
