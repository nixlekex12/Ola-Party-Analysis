package com.xiaomi.push;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class ek {
    private ep a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ew f586a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ByteArrayOutputStream f587a;

    public ek() {
        this(new el.a());
    }

    public ek(er r3) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        this.f587a = r0;
        ew r1 = new ew(r0);
        this.f586a = r1;
        this.a = r3.a(r1);
    }

    public byte[] a(ef r2) {
        this.f587a.reset();
        r2.b(this.a);
        return this.f587a.toByteArray();
    }
}
