package com.apm.insight.l;

import androidx.annotation.NonNull;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class e extends PrintWriter {
    private MessageDigest a;
    private Charset b;
    private a c;

    public static class a {
        public a() {
        }

        public boolean a(String r1) {
            return true;
        }
    }

    public e(@NonNull OutputStream r1, MessageDigest r2, a r3) {
        super(r1);
        this.a = r2;
        this.c = r3;
        if (r2 == null) goto L6;
        this.b = Charset.defaultCharset();
        return;
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(int r2) {
        super.write(r2);
        MessageDigest r0 = this.a;
        if (r0 == null) goto L6;
        r0.update((byte) r2);
        return;
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(@NonNull String r3, int r4, int r5) {
        super.write(r3, r4, r5);
        if (this.a == null) goto L10;
        a r0 = this.c;
        if (r0 != null) goto L7;
    L8:
        this.a.update(this.b.encode(CharBuffer.wrap(r3, r4, r5 + r4)).array());
        return;
    L7:
        if (r0.a(r3) == true) goto L8;
        return;
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(@NonNull char[] r1, int r2, int r3) {
        super.write(r1, r2, r3);
        MessageDigest r4 = this.a;
        if (r4 == null) goto L6;
        r4.update(this.b.encode(CharBuffer.wrap(r1)).array());
        return;
    }
}
