package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public class v implements x {
    private final String a;
    private final String b;

    public v(String r1, String r2) {
        if (r1 == null) goto L7;
        this.a = r1;
        this.b = r2;
        return;
    L7:
        throw new IllegalArgumentException("Name may not be null");
    }

    @Override // com.xiaomi.push.x
    public String a() {
        return this.a;
    }

    @Override // com.xiaomi.push.x
    public String b() {
        return this.b;
    }
}
