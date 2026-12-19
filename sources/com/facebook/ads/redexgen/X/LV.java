package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.io.Writer;
import okio.Segment;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class LV extends Writer {
    public static String[] A03;
    public int A00;
    public char[] A01;
    public final LU A02;

    static {
        A03 = new String[]{"m3VYVt1tyYlWEg8H2HS3pUr0VsrhpbIN", "rEdvzR", "IUQqTrakmjCy7RtoUebGZ8YLkwuKbv7t", "x1ufNW", "e7NtJ1", "AK7iWzpXctzvcUrQA38QQTSmPkrm2HP", "25DCnOqD1cr08G9nl6wTfczykol7NaSA", "0bM1VBntYb2o4FFsMu8yzxmwObMsLmHM"};
    }

    public LV(LU r2) {
        this.A02 = r2;
        this.A01 = new char[Segment.SHARE_MINIMUM];
    }

    private void A00() {
        this.A02.AE8(new String(this.A01, 0, this.A00));
        this.A00 = 0;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        flush();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        if (this.A00 <= 0) goto L6;
        A00();
        return;
    }

    @Override // java.io.Writer
    public final void write(char[] r6, int r7, int r8) throws IOException {
        int r3 = r7;
    L3:
        int r4 = r7 + r8;
        String[] r2 = A03;
        String r1 = r2[3];
        String r0 = r2[1];
        int r5 = r1.length();
        int i = r0.length();
        if (r5 != i) goto L6;
        A03[5] = "5m1TKypG4e5yu";
        if (r3 >= r4) goto L16;
        if (r6[r3] == '\n') goto L13;
        int r9 = this.A00;
        char[] r10 = this.A01;
        int i2 = r10.length;
        if (r9 == i2) goto L13;
        r10[r9] = r6[r3];
        int i3 = r9 + 1;
        this.A00 = i3;
    L14:
        r3 = r3 + 1;
    L13:
        A00();
        goto L14
    L16:
        return;
    L6:
        throw new RuntimeException();
    }
}
