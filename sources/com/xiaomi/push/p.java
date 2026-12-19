package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
class p extends o.b {
    final /* synthetic */ o a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f608a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f609a;

    p(o r1, o.a r2, boolean r3, String r4) {
        this.a = r1;
        this.f609a = r3;
        this.f608a = r4;
        super(r2);
    }

    @Override // com.xiaomi.push.o.b
    void a() {
        super.a();
    }

    @Override // com.xiaomi.push.o.b
    void b() {
        if (this.f609a == true) goto L6;
        o.a(this.a).edit().putLong(this.f608a, System.currentTimeMillis()).commit();
        return;
    }
}
