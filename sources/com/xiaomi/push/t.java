package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
class t implements Runnable {
    final /* synthetic */ r.b a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ r f789a;

    t(r r1, r.b r2) {
        this.f789a = r1;
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f789a.a(this.a);
    }
}
