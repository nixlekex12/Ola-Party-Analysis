package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public class em {
    public final byte a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final String f594a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final short f595a;

    public em() {
        this("", (byte) 0, 0);
    }

    public em(String r1, byte r2, short r3) {
        this.f594a = r1;
        this.a = r2;
        this.f595a = r3;
    }

    public String toString() {
        return "<TField name:'" + this.f594a + "' type:" + this.a + " field-id:" + this.f595a + ">";
    }
}
