package com.yy.hiyo.channel.plugins.bocai.data.bean;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.spinach.MemberResult;
import net.ihago.money.api.spinach.Record;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private int a;
    private long b;
    private List<a> c;

    public b() {
    }

    public static b a(Record r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        b r0 = new b();
        r0.f(r3.time.longValue());
        r0.g(r3.total_price.intValue());
        ArrayList r1 = new ArrayList();
        List<MemberResult> r4 = r3.results;
        if (r4 == null) goto L16;
        Iterator<MemberResult> r5 = r4.iterator();
    L9:
        if (r5.hasNext() == false) goto L16;
        MemberResult r2 = r5.next();
        if (r2 == null) goto L9;
        a r6 = a.a(r2);
        if (r6 == null) goto L9;
        r1.add(r6);
    L16:
        r0.e(r1);
        return r0;
    }

    public List<a> b() {
        return this.c;
    }

    public long c() {
        return this.b;
    }

    public int d() {
        return this.a;
    }

    public void e(List<a> r1) {
        this.c = r1;
    }

    public void f(long r1) {
        this.b = r1;
    }

    public void g(int r1) {
        this.a = r1;
    }

    public String toString() {
        return "HistoryRecord{totalPrice=" + this.a + ", time=" + this.b + ", memberInfoLit=" + this.c + '}';
    }
}
