package com.yy.hiyo.module.performancemonitor.perfcollect.memorythread;

import android.os.Build;
import android.os.Message;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.k;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class d extends k {
    private com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.show.b a;
    private Runnable b;

    class a implements Runnable {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(a r0, com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.show.a r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.show.a r2) {
            if (d.wO(this.a) == null) goto L6;
            d.wO(this.a).u(r2);
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            final com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.show.a r0 = d.tO(this.a);
            u.W(new com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.c(this, r0));
            HashMap r1 = d.uO();
            if (r1 == null) goto L5;
            m.l("MemoryThreadController", "threads" + d.vO(r1), new Object[0]);
        L5:
            u.r(this, 5000);
        }
    }

    class b implements Comparator<e> {
        b() {
        }

        public int a(e r1, e r2) {
            return r1.b - r2.b;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(e r1, e r2) {
            return a(r1, r2);
        }
    }

    class c implements Comparator<Object> {
        c() {
        }

        @Override // java.util.Comparator
        public int compare(Object r2, Object r3) {
            if ((r2 instanceof e) == true) goto L5;
            return 0;
        L5:
            if ((r3 instanceof e) == true) goto L7;
            return 0;
        L7:
            return ((e) r2).b - ((e) r3).b;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.d$d, reason: collision with other inner class name */
    public static class C2138d {
        int a;
        int b;
        int c;

        public C2138d() {
        }
    }

    private static class e implements Comparable {
        public String a;
        public int b;

        public e() {
        }

        @Override // java.lang.Comparable
        public int compareTo(Object r2) {
            if ((r2 instanceof e) == true) goto L5;
            return 0;
        L5:
            if (this.b <= ((e) r2).b) goto L7;
            return 1;
        L7:
            return -1;
        }
    }

    public d(com.yy.framework.core.m r1) {
        super(r1);
    }

    private static String AO(HashMap<String, Integer> r4) {
        if (r4 != null) goto L4;
        return "";
    L4:
        if (r4.size() <= 0) goto L33;
        Set<String> r0 = r4.keySet();
        ArrayList r1 = new ArrayList(r0.size());
        Iterator<String> r2 = r0.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        String r3 = r2.next();
        e r5 = new e();
        r5.a = r3;
        r5.b = r4.get(r3).intValue();
        r1.add(r5);
        goto L8
    L10:
        int r6 = 0;
        if (Build.VERSION.SDK_INT < 24) goto L13;
        com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.b.a(r1, new b());
    L14:
        StringBuilder r7 = new StringBuilder();
    L16:
        if (r6 >= r1.size()) goto L25;
        e r8 = (e) r1.get(r6);
        String r9 = r8.a;
        if (r9 == null) goto L23;
        if (r9.length() == 0) goto L23;
        r7.append(r8.a);
        r7.append(":");
        r7.append(String.valueOf(r8.b));
        r7.append("\n");
    L23:
        r6 = r6 + 1;
        goto L16
    L25:
        return r7.toString();
    L13:
        Arrays.sort(r1.toArray(), 0, r1.size(), new c());
        goto L14
    L33:
        return "";
    }

    private com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.show.a BO() {
        C2138d r0 = yO();
        if (r0 == null) goto L6;
        com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.show.a r1 = new com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.show.a();
        r1.a = r0.a;
        r1.b = r0.b;
        r1.c = r0.c;
        return r1;
    L6:
        return null;
    }

    private void CO() {
        com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.show.b r0 = new com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.show.b(getEnvironment().getContext());
        this.a = r0;
        this.mWindowMgr.a(r0);
        if (this.b != null) goto L6;
        a r1 = new a(this);
        this.b = r1;
        u.q(r1);
        return;
    }

    static /* synthetic */ com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.show.a tO(d r0) {
        return r0.BO();
    }

    static /* synthetic */ HashMap uO() {
        return zO();
    }

    static /* synthetic */ String vO(HashMap r0) {
        return AO(r0);
    }

    static /* synthetic */ com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.show.b wO(d r0) {
        return r0.a;
    }

    private static File xO() {
        File r1 = new File("/proc/" + com.yy.mobile.perf.executor.a.a() + "/task");
        if (r1.exists() == true) goto L5;
        return null;
    L5:
        if (r1.canRead() == false) goto L9;
        return r1;
    L9:
        return null;
    }

    private static C2138d yO() {
        C2138d r0 = new C2138d();
        r0.b = Thread.activeCount();
        File r1 = xO();
        if (r1 != null) goto L12;
    L8:
        r0.c = r0.a - r0.b;
        if (com.yy.mobile.perf.collect.b.a() == false) goto L11;
        com.yy.mobile.perf.log.c.a("ThreadController", "totalNum:" + r0.a + " dalvikNum:" + r0.b + " nativeNum:" + r0.c, new Object[0]);
    L11:
        return r0;
    L12:
        r0.a = r1.list().length;     // Catch: Exception -> L6
    L6:
        e = move-exception;
        com.yy.mobile.perf.log.c.b("MemoryThreadController", "", new Object[]{e});
        goto L8
    }

    private static HashMap<String, Integer> zO() {
        HashMap<String, Integer> r3 = new HashMap();
        File r0 = xO();
        if (r0 != null) goto L73;
    L8:
        File[] r1 = null;
    L9:
        if (r1 != null) goto L11;
    L70:
        return r3;
    L11:
        if (r1.length <= 0) goto L70;
        int r8 = r1.length;     // Catch: Throwable -> L68
        int r9 = 0;
    L13:
        if (r9 >= r8) goto L70;
        File r10 = r1[r9];     // Catch: Throwable -> L68
        if (r10.exists() == false) goto L67;
        String r11 = com.yy.mobile.perf.collect.b.b(new File(r10.getAbsolutePath(), "comm"));     // Catch: Throwable -> L68
        if (r11 != null) goto L20;
    L49:
        if (r11 != null) goto L51;
    L57:
        if (r11 == null) goto L67;
        if (r3.containsKey(r11) == false) goto L65;
        int r12 = r3.get(r11).intValue() + 1;     // Catch: Throwable -> L68
        if (r12 > 0) goto L63;
        r12 = 1;
    L63:
        int r13 = Integer.valueOf(r12);     // Catch: Throwable -> L68
    L64:
        r3.put(r11, r13);     // Catch: Throwable -> L68
        goto L67
    L65:
        r13 = 1;     // Catch: Throwable -> L68
        goto L64
    L51:
        if (r11.length() <= 2) goto L57;
        char r14 = r11.substring(r11.length() - 1).toCharArray()[0];     // Catch: Throwable -> L68
        if (r14 < '0') goto L57;
        if (r14 > '9') goto L57;
        r11 = r11.substring(0, r11.length() - 1);     // Catch: Throwable -> L68
        goto L57
    L20:
        if (r11.length() <= 2) goto L49;
        char r15 = r11.substring(r11.length() - 1).toCharArray()[0];     // Catch: Throwable -> L68
        if (r15 < '0') goto L49;
        if (r15 > '9') goto L49;
        String[] r16 = r11.split("_");     // Catch: Throwable -> L68
        if (r16 != null) goto L27;
    L37:
        String[] r17 = r11.split("-");     // Catch: Throwable -> L68
        if (r17 == null) goto L49;
        if (r17.length < 2) goto L49;
        r11 = "";
        int r18 = 0;
    L43:
        if (r18 >= (r17.length - 1)) goto L49;
        if (r18 != 0) goto L47;
        StringBuilder r19 = new StringBuilder();     // Catch: Throwable -> L68
        r19.append(r11);     // Catch: Throwable -> L68
        r19.append(r17[r18]);     // Catch: Throwable -> L68
    L46:
        r11 = r19.toString();     // Catch: Throwable -> L68
        r18 = r18 + 1;     // Catch: Throwable -> L68
        goto L43
    L47:
        r19 = new StringBuilder();     // Catch: Throwable -> L68
        r19.append(r11);     // Catch: Throwable -> L68
        r19.append("-");     // Catch: Throwable -> L68
        r19.append(r17[r18]);     // Catch: Throwable -> L68
        goto L46
    L27:
        if (r16.length < 2) goto L37;
        r11 = "";
        int r110 = 0;
    L31:
        if (r110 >= (r16.length - 1)) goto L49;
        if (r110 != 0) goto L35;
        StringBuilder r111 = new StringBuilder();     // Catch: Throwable -> L68
        r111.append(r11);     // Catch: Throwable -> L68
        r111.append(r16[r110]);     // Catch: Throwable -> L68
    L34:
        r11 = r111.toString();     // Catch: Throwable -> L68
        r110 = r110 + 1;     // Catch: Throwable -> L68
        goto L31
    L35:
        r111 = new StringBuilder();     // Catch: Throwable -> L68
        r111.append(r11);     // Catch: Throwable -> L68
        r111.append("_");     // Catch: Throwable -> L68
        r111.append(r16[r110]);     // Catch: Throwable -> L68
    L67:
        r9 = r9 + 1;
    L68:
        th = move-exception;
        m.e("MemoryThreadController", th);
        goto L70
    L73:
        r1 = r0.listFiles();     // Catch: Exception -> L6
    L6:
        e = move-exception;
        com.yy.mobile.perf.log.c.b("MemoryThreadController", "", new Object[]{e});
        goto L8
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r2) {
        int r3 = r2.what;
        if (r3 != com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.e.a) goto L6;
        CO();
        return;
    L6:
        if (r3 != com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.e.b) goto L10;
        this.mWindowMgr.t(this.a);
        this.a = null;
        u.Z(this.b);
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r3) {
        if (r3.what != com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.e.c) goto L11;
        if (this.a == null) goto L9;
        return Boolean.TRUE;
    L9:
        return Boolean.FALSE;
    L11:
        return super.handleMessageSync(r3);
    }
}
