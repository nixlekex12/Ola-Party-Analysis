package com.huawei.hms.hatool;

/* JADX INFO: loaded from: classes4.dex */
public class m0 implements n0 {
    public String a;
    public String b;

    public m0(String r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        r0.a(this.a, this.b);
    }
}
