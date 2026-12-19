package com.ycloud.gpuimagefilter.utils;

import com.ycloud.mediafilters.AbstractYYMediaFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class q {
    public static AtomicInteger c;
    private TreeMap<Integer, AbstractYYMediaFilter> a;
    private TreeMap<Integer, AbstractYYMediaFilter> b;

    class a implements Comparator<com.ycloud.gpuimagefilter.filter.c> {
        final /* synthetic */ q a;

        a(q r1) {
            this.a = r1;
        }

        public int a(com.ycloud.gpuimagefilter.filter.c r2, com.ycloud.gpuimagefilter.filter.c r3) {
            if (r2.getFilterInfo() == null) goto L9;
            if (r3.getFilterInfo() == null) goto L9;
            return -(r3.getFilterInfo().d - r2.getFilterInfo().d);
        L9:
            if (r2.getFilterInfo() == null) goto L12;
            return 1;
        L12:
            return -1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.ycloud.gpuimagefilter.filter.c r1, com.ycloud.gpuimagefilter.filter.c r2) {
            return a(r1, r2);
        }
    }

    class b implements Comparator<com.ycloud.gpuimagefilter.filter.c> {
        final /* synthetic */ q a;

        b(q r1) {
            this.a = r1;
        }

        public int a(com.ycloud.gpuimagefilter.filter.c r2, com.ycloud.gpuimagefilter.filter.c r3) {
            if (r2.getFilterInfo() == null) goto L9;
            if (r3.getFilterInfo() == null) goto L9;
            return r2.getFilterInfo().d - r3.getFilterInfo().d;
        L9:
            if (r2.getFilterInfo() == null) goto L12;
            return 1;
        L12:
            return -1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.ycloud.gpuimagefilter.filter.c r1, com.ycloud.gpuimagefilter.filter.c r2) {
            return a(r1, r2);
        }
    }

    public class c {
        private AbstractYYMediaFilter a;
        private String b;
        final /* synthetic */ q c;

        public c(q r1) {
            this.c = r1;
            this.b = "layout dump:";
        }

        public String a() {
            return this.b;
        }

        public void b(AbstractYYMediaFilter r4, AbstractYYMediaFilter r5) {
            if (r4 == null) goto L11;
            if (r5 != null) goto L6;
            return;
        L6:
            if (r4 != this.a) goto L8;
            String r6 = this.b + "->" + r5.getClass().getSimpleName();
        L9:
            this.b = r6;
            this.a = r5;
            return;
        L8:
            r6 = this.b + ";" + r4.getClass().getCanonicalName() + "->" + r5.getClass().getSimpleName();
            goto L9
        }
    }

    static {
        c = new AtomicInteger(1);
    }

    public q() {
        this.a = new TreeMap();
        this.b = new TreeMap();
    }

    public static int d() {
        return e(1610612736);
    }

    public static int e(int r4) {
        if ((r4 & 1610612736) == 0) goto L6;
        int r5 = 0;
    L13:
        int r1 = c.getAndIncrement();
        if (r1 >= 0) goto L26;
        monitor-enter(q.class);
        r1 = c.getAndIncrement();     // Catch: Throwable -> L22
        if (r1 >= 0) goto L20;
        c.set(1);     // Catch: Throwable -> L22
        r1 = c.getAndIncrement();     // Catch: Throwable -> L22
    L20:
        monitor-exit(q.class);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    L26:
        return r5 + (r1 % 1610612736);
    L6:
        if ((536870912 & r4) == 0) goto L8;
        int r2 = 1073741824;
    L10:
        if ((r4 & 1073741824) == 0) goto L12;
        r5 = (-1073741825) & r2;
        goto L13
    L12:
        r5 = r2;
        goto L13
    L8:
        r2 = 1610612736;
        goto L10
    }

    public static boolean f(int r0, int r1) {
        if ((r0 & r1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static int i(int r0, int r1) {
        return r0 | r1;
    }

    public static void j(int r1) {
        c.set(r1);
    }

    public void a(int r2, AbstractYYMediaFilter r3) {
        this.b.put(Integer.valueOf(r2), r3);
    }

    public void b(int r2, AbstractYYMediaFilter r3) {
        this.a.put(Integer.valueOf(r2), r3);
    }

    public void c() {
        c r0 = new c(this);
        Iterator<Map.Entry<Integer, AbstractYYMediaFilter>> r1 = this.b.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L11;
        Map.Entry<Integer, AbstractYYMediaFilter> r2 = r1.next();
        r2.getValue().removeAllDownStream();
        Iterator<Map.Entry<Integer, AbstractYYMediaFilter>> r3 = this.a.entrySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L4;
        Map.Entry<Integer, AbstractYYMediaFilter> r4 = r3.next();
        if ((r4.getKey().intValue() & r2.getKey().intValue()) == 0) goto L7;
        r2.getValue().addDownStream(r4.getValue());
        r0.b(r2.getValue(), r4.getValue());
        goto L7
    }

    public int g(ArrayList<com.ycloud.gpuimagefilter.filter.c> r7) {
        int r0 = 0;
        if (r7 != null) goto L5;
    L23:
        c();
        return 0;
    L5:
        if (r7.isEmpty() == true) goto L23;
        c r1 = new c(this);
        Collections.sort(r7, new a(this));
        Iterator<Map.Entry<Integer, AbstractYYMediaFilter>> r2 = this.b.entrySet().iterator();
    L9:
        if (r2.hasNext() == false) goto L11;
        Map.Entry<Integer, AbstractYYMediaFilter> r3 = r2.next();
        r3.getValue().removeAllDownStream();
        r3.getValue().addDownStream(r7.get(0));
        r1.b(r3.getValue(), r7.get(0));
        goto L9
    L11:
        int r4 = 1;
    L13:
        if (r0 >= r7.size()) goto L17;
        if (r4 >= r7.size()) goto L17;
        r7.get(r0).removeAllDownStream();
        r7.get(r0).addDownStream(r7.get(r4));
        r1.b(r7.get(r0), r7.get(r4));
        r0 = r0 + 1;
        r4 = r4 + 1;
    L17:
        r7.get(r7.size() - 1).removeAllDownStream();
        Iterator<Map.Entry<Integer, AbstractYYMediaFilter>> r5 = this.a.entrySet().iterator();
    L19:
        if (r5.hasNext() == false) goto L21;
        Map.Entry<Integer, AbstractYYMediaFilter> r6 = r5.next();
        r7.get(r7.size() - 1).addDownStream(r6.getValue());
        r1.b(r7.get(r7.size() - 1), r6.getValue());
        goto L19
    L21:
        com.ycloud.toolbox.log.c.j(this, "performLayout: " + r1.a());
        return 1;
    }

    public int h(ArrayList<com.ycloud.gpuimagefilter.filter.c> r10) {
        int r0 = 0;
        if (r10 != null) goto L5;
    L39:
        c();
        return 0;
    L5:
        if (r10.isEmpty() == true) goto L39;
        if (this.a.size() > 2) goto L10;
    L13:
        c r1 = new c(this);
        Collections.sort(r10, new b(this));
        AbstractYYMediaFilter r2 = null;
        Iterator<Map.Entry<Integer, AbstractYYMediaFilter>> r5 = this.b.entrySet().iterator();
    L15:
        if (r5.hasNext() == false) goto L19;
        Map.Entry<Integer, AbstractYYMediaFilter> r6 = r5.next();
        if (r6 == null) goto L15;
        r2 = r6.getValue();
    L19:
        if (r2 != null) goto L21;
        return -1;
    L21:
        r2.removeAllDownStream();
        AbstractYYMediaFilter r3 = r2;
        boolean r4 = false;
    L23:
        if (r0 >= r10.size()) goto L37;
        com.ycloud.gpuimagefilter.filter.c r7 = r10.get(r0);
        r7.removeAllDownStream();
        if (r4 == true) goto L34;
        if (f(r7.getFilterInfo().d, 536870912) == false) goto L31;
        r3.addDownStream(this.a.get(536870912));
        r1.b(r3, this.a.get(536870912));
    L29:
        r4 = true;
        goto L34
    L31:
        if (r0 != (r10.size() - 1)) goto L34;
        r7.addDownStream(this.a.get(536870912));
        r1.b(r7, this.a.get(536870912));
    L34:
        if (r0 != (r10.size() - 1)) goto L36;
        r7.addDownStream(this.a.get(1073741824));
        r1.b(r7, this.a.get(1073741824));
    L36:
        r3.addDownStream(r7);
        r1.b(r3, r7);
        r0 = r0 + 1;
        r3 = r7;
        goto L23
    L37:
        com.ycloud.toolbox.log.c.j(this, "performSimpleTwoGraphLayout: " + r1.a());
        return 1;
    L10:
        if (this.b.size() == 1) goto L13;
        com.ycloud.toolbox.log.c.e(this, "performLayout_SimpleTwoGraph, more than 2 path found");
        return -1;
    }
}
