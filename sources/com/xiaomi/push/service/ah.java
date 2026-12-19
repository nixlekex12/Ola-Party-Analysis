package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
final class ah extends com.xiaomi.push.o.a {
    final /* synthetic */ int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ aq f679a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f680a;

    ah(String r1, aq r2, int r3) {
        this.f680a = r1;
        this.f679a = r2;
        this.a = r3;
    }

    @Override // com.xiaomi.push.o.a
    public String a() {
        return this.f680a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f679a.a(this.a);
    }
}
