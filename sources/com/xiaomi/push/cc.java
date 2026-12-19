package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
class cc implements Runnable {
    final /* synthetic */ bz a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f249a;

    cc(bz r1, String r2) {
        this.a = r1;
        this.f249a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ak.a().a(this.f249a, true);
    }
}
