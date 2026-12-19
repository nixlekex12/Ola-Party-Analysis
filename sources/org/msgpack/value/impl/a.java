package org.msgpack.value.impl;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import org.msgpack.core.MessageStringCodingException;
import org.msgpack.value.n;
import org.msgpack.value.s;

/* JADX INFO: loaded from: classes12.dex */
public abstract class a extends b implements s {
    private static final char[] d = null;
    protected final byte[] a;
    private volatile String b;
    private volatile CharacterCodingException c;

    static {
        d = "0123456789ABCDEF".toCharArray();
    }

    public a(String r2) {
        this.b = r2;
        this.a = r2.getBytes(org.msgpack.core.b.a);
    }

    public a(byte[] r1) {
        this.a = r1;
    }

    static void J(StringBuilder r4, String r5) {
        r4.append("\"");
        int r1 = 0;
    L4:
        if (r1 >= r5.length()) goto L31;
        char r2 = r5.charAt(r1);
        if (r2 >= ' ') goto L16;
        switch(r2) {
            case 8: goto L13;
            case 9: goto L12;
            case 10: goto L11;
            case 11: goto L8;
            case 12: goto L10;
            case 13: goto L9;
            default: goto L8;
        };
    L8:
        M(r4, r2);
    L30:
        r1 = r1 + 1;
        goto L4
    L9:
        String r3 = "\\r";
    L14:
        r4.append(r3);
        goto L30
    L10:
        r3 = "\\f";
        goto L14
    L11:
        r3 = "\\n";
        goto L14
    L12:
        r3 = "\\t";
        goto L14
    L13:
        r3 = "\\b";
        goto L14
    L16:
        if (r2 > 127) goto L25;
        if (r2 != '\"') goto L20;
        r3 = "\\\"";
        goto L14
    L20:
        if (r2 != '\\') goto L29;
        r3 = "\\\\";
    L29:
        r4.append(r2);
        goto L30
    L25:
        if (r2 < 55296) goto L29;
        if (r2 > 57343) goto L29;
    L31:
        r4.append("\"");
    }

    private void L() {
        byte[] r0 = this.a;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.b == null) goto L22;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L22:
        this.b = org.msgpack.core.b.a.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(K()).toString();     // Catch: CharacterCodingException -> L10 Throwable -> L18
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L10:
        e = move-exception;
        this.b = org.msgpack.core.b.a.newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE).decode(K()).toString();     // Catch: CharacterCodingException -> L15 Throwable -> L18
        this.c = e;     // Catch: Throwable -> L18
        goto L13
    L15:
        e = move-exception;
        throw new MessageStringCodingException(e);     // Catch: Throwable -> L18
    }

    private static void M(StringBuilder r2, int r3) {
        r2.append("\\u");
        char[] r0 = d;
        r2.append(r0[(r3 >> 12) & 15]);
        r2.append(r0[(r3 >> 8) & 15]);
        r2.append(r0[(r3 >> 4) & 15]);
        r2.append(r0[r3 & 15]);
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.f B() {
        return super.B();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.g C() {
        return super.C();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.h D() {
        return super.D();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.i E() {
        return super.E();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.j F() {
        return super.F();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.k G() {
        return super.G();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.l H() {
        return super.H();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ n I() {
        return super.I();
    }

    public ByteBuffer K() {
        return ByteBuffer.wrap(this.a).asReadOnlyBuffer();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean a() {
        return super.a();
    }

    @Override // org.msgpack.value.s
    public byte[] asByteArray() {
        byte[] r0 = this.a;
        return Arrays.copyOf(r0, r0.length);
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean e() {
        return super.e();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean g() {
        return super.g();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean n() {
        return super.n();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean r() {
        return super.r();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean s() {
        return super.s();
    }

    @Override // org.msgpack.value.u
    public String toJson() {
        StringBuilder r0 = new StringBuilder();
        J(r0, toString());
        return r0.toString();
    }

    public String toString() {
        if (this.b != null) goto L6;
        L();
    L6:
        return this.b;
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean x() {
        return super.x();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean y() {
        return super.y();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean z() {
        return super.z();
    }
}
