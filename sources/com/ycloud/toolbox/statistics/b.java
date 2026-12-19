package com.ycloud.toolbox.statistics;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static final String[] b = null;
    public static final String[] c = null;
    private static b d;
    private a[] a;

    public static final class a {
        Map<Integer, ArrayList<Long>> a;
        Map<Integer, com.ycloud.toolbox.statistics.a> b;

        public a() {
            this.a = new TreeMap();
            this.b = new TreeMap();
        }

        private ArrayList<Long> a(int r3) {
            ArrayList<Long> r0 = this.a.get(Integer.valueOf(r3));
            if (r0 != null) goto L6;
            ArrayList<Long> r1 = new ArrayList();
            this.a.put(Integer.valueOf(r3), r1);
            return r1;
        L6:
            return r0;
        }

        private com.ycloud.toolbox.statistics.a b(int r3) {
            com.ycloud.toolbox.statistics.a r0 = this.b.get(Integer.valueOf(r3));
            if (r0 != null) goto L6;
            com.ycloud.toolbox.statistics.a r1 = new com.ycloud.toolbox.statistics.a();
            this.b.put(Integer.valueOf(r3), r1);
            return r1;
        L6:
            return r0;
        }

        public void c(int r1, long r2) {
            a(r1).add(Long.valueOf(r2));
        }

        void d(int r2, long r3) {
            com.ycloud.toolbox.statistics.a r0 = b(r2);
            r0.b(r3);
            if (r0.c() == false) goto L6;
            c(r2, r0.a());
            r0.d();
            return;
        }

        void e(int r1, long r2) {
            b(r1).e(r2);
        }
    }

    static {
        b = new String[]{"open", "preview", "total", "switch", "camera2Dect"};
        c = new String[]{"camera1_domain", "camera2_domain", "camera_unknown"};
    }

    public b() {
        this.a = new a[]{new a(), new a(), new a()};
    }

    private a a(int r2) {
        return this.a[r2];
    }

    public static b b() {
        if (d != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (d != null) goto L9;
        d = new b();     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return d;
    }

    public synchronized void c(int r2, long r3) {
        monitor-enter(this);
        a(2).d(r2, r3);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void d(int r2, long r3) {
        monitor-enter(this);
        a(2).e(r2, r3);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
