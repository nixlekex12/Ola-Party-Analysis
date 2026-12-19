package com.yy.hiyo.wallet.base.revenue.gift.bean;

import androidx.annotation.NonNull;
import org.jetbrains.annotations.TestOnly;

/* JADX INFO: loaded from: classes9.dex */
public class i implements Comparable<i> {
    private int a;
    private long b;
    private boolean c;
    private long d;
    private long f;

    public i(int r1, long r2, boolean r4, long r5, long r7) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.d = r5;
        this.f = r7;
    }

    public int a(@NonNull i r5) {
        int r0 = this.a;
        int r1 = r5.a;
        if (r0 != r1) goto L16;
        boolean r2 = this.c;
        if (r2 == false) goto L7;
    L10:
        if (r2 == false) goto L16;
        if (r5.c == true) goto L16;
        return 1;
    L7:
        if (r5.c == false) goto L10;
        return -1;
    L16:
        return r0 - r1;
    }

    public int b() {
        return this.a;
    }

    public long c() {
        return this.d;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull i r1) {
        return a(r1);
    }

    public boolean d() {
        return this.c;
    }

    public long e() {
        return this.f;
    }

    @TestOnly
    public void f(int r3) {
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        this.f = System.currentTimeMillis();
        this.a += r3;
    }

    public String toString() {
        return "GiftComboInfo{comboHits=" + this.a + ", useTimeMs=" + this.f + ", isFinishCombo=" + this.c + ", firstSendTime=" + this.d + ", intervalTime=" + this.b + '}';
    }
}
