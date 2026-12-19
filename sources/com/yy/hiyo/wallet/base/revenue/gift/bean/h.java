package com.yy.hiyo.wallet.base.revenue.gift.bean;

/* JADX INFO: loaded from: classes9.dex */
public class h {
    String a;
    String b;
    int c;
    boolean d;

    public h(int r1, String r2, String r3, boolean r4) {
        this.a = r2;
        this.b = r3;
        this.c = r1;
        this.d = r4;
    }

    public int a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        return "GiftComboEffectLevel{triggerEffectLevel=" + this.a + ", targetEffectLevel=" + this.b + "lackComboCount" + this.c + '}';
    }
}
