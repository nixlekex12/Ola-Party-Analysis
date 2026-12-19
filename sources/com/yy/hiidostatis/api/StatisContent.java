package com.yy.hiidostatis.api;

import com.yy.hiidostatis.inner.util.k;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class StatisContent extends com.yy.hiidostatis.inner.b {
    private static AtomicInteger m;
    private String c;
    private long d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private Priority k;
    private String l;

    public static final enum Priority extends Enum<Priority> {
        private static final /* synthetic */ Priority[] $VALUES = null;
        public static final Priority PRIORITY_HIGH = null;
        public static final Priority PRIORITY_LOW = null;
        public static final Priority PRIORITY_NORMAL = null;

        static {
            Priority r0 = new Priority("PRIORITY_HIGH", 0);
            PRIORITY_HIGH = r0;
            Priority r1 = new Priority("PRIORITY_NORMAL", 1);
            PRIORITY_NORMAL = r1;
            Priority r3 = new Priority("PRIORITY_LOW", 2);
            PRIORITY_LOW = r3;
            $VALUES = new Priority[]{r0, r1, r3};
        }

        private Priority(String r1, int r2) {
            super(r1, r2);
        }

        public static Priority valueOf(String r1) {
            return (Priority) Enum.valueOf(Priority.class, r1);
        }

        public static Priority[] values() {
            return (Priority[]) $VALUES.clone();
        }
    }

    static {
        m = new AtomicInteger(0);
    }

    public StatisContent() {
        this.e = true;
        this.f = true;
        this.g = true;
        this.k = Priority.PRIORITY_NORMAL;
        this.i = m.incrementAndGet();
        B(k());
    }

    public StatisContent(String r2) {
        this.e = true;
        this.f = true;
        this.g = true;
        this.k = Priority.PRIORITY_NORMAL;
        this.i = m.incrementAndGet();
        this.c = r2;
        B(k());
    }

    private static String k() {
        return k.a();
    }

    public void A(boolean r1) {
        this.f = r1;
    }

    public void B(String r2) {
        this.l = r2;
        h("guid", r2);
    }

    public void C(boolean r1) {
        this.h = r1;
    }

    public void D(Priority r1) {
        this.k = r1;
    }

    public StatisContent j() {
        StatisContent r0 = new StatisContent();
        TreeMap<String, String> r1 = new TreeMap(com.yy.hiidostatis.inner.b.b);
        r0.a = r1;
        r1.putAll(this.a);
        r0.v(this.c);
        r0.w(this.d);
        r0.x(this.g);
        r0.y(this.j);
        r0.z(this.e);
        r0.A(this.f);
        r0.C(this.h);
        r0.D(this.k);
        r0.B(this.l);
        return r0;
    }

    public String l() {
        return this.c;
    }

    public long m() {
        return this.d;
    }

    public int n() {
        return this.j;
    }

    public String o() {
        return this.l;
    }

    public Priority p() {
        return this.k;
    }

    public int q() {
        return this.i;
    }

    public boolean r() {
        return this.e;
    }

    public boolean s() {
        return this.f;
    }

    public boolean t() {
        return this.h;
    }

    public void u(StatisContent r1, boolean r2) {
        super.i(r1, r2);
    }

    public void v(String r1) {
        this.c = r1;
    }

    public void w(long r1) {
        this.d = r1;
    }

    public void x(boolean r1) {
        this.g = r1;
    }

    public void y(int r1) {
        this.j = r1;
    }

    public void z(boolean r1) {
        this.e = r1;
    }
}
