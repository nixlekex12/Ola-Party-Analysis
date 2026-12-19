package com.yy.sdk.crashreport;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.sdk.crashreport.anr.ANRInfo;
import com.yy.sdk.crashreport.anr.AnrTracesInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public final class c {
    private static com.yy.sdk.crashreport.g<CrashInfo> a;
    private static com.yy.sdk.crashreport.a b;
    private static com.yy.sdk.crashreport.anr.c c;
    private static h d;
    private static List<String> e;
    private static k f;
    private static final ConcurrentHashMap<String, Integer> g = null;
    private static final CrashHandler.a h = null;
    private static Boolean i;
    private static Executor j;

    class a implements CrashHandler.a {
        a() {
        }

        @Override // com.yy.sdk.crashreport.CrashHandler.a
        public void a(int r1, String r2, String r3, String r4) {
            c.a(r1, r2, r3, r4);
        }

        @Override // com.yy.sdk.crashreport.CrashHandler.a
        public void b() {
            com.yy.sdk.crashreport.i.V();
        }

        @Override // com.yy.sdk.crashreport.CrashHandler.a
        public void c(int r2, String r3, String r4) {
            c.a(r2, r3, null, r4);
        }
    }

    class b implements com.yy.sdk.crashreport.anr.h {
        b() {
        }

        @Override // com.yy.sdk.crashreport.anr.h
        public void e(String r1, String r2) {
            com.yy.sdk.crashreport.f.b(r1, r2);
        }

        @Override // com.yy.sdk.crashreport.anr.h
        public void e(String r1, String r2, Throwable r3) {
            com.yy.sdk.crashreport.f.c(r1, r2, r3);
        }

        @Override // com.yy.sdk.crashreport.anr.h
        public void i(String r1, String r2) {
            com.yy.sdk.crashreport.f.d(r1, r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.sdk.crashreport.c$c, reason: collision with other inner class name */
    class RunnableC2693c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ CrashInfo b;
        final /* synthetic */ CrashInfo.CrashType c;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: com.yy.sdk.crashreport.c$c$a */
        class a implements com.yy.sdk.crashreport.h.InterfaceC2694h {
            final /* synthetic */ RunnableC2693c a;

            a(RunnableC2693c r1) {
                this.a = r1;
            }

            @Override // com.yy.sdk.crashreport.h.InterfaceC2694h
            public void a(String r3, boolean r4, int r5, String r6) {
                Object[] r7 = new Object[4];
                r7[0] = this.a.b.crashId;
                if (r4 == false) goto L5;
                String r0 = "success";
            L6:
                r7[1] = r0;
                r7[2] = Integer.valueOf(r5);
                r7[3] = r6;
                String r8 = String.format("upload crash[id = %s] %s [status code = %s, ret = %s]", r7);
                String r9 = com.yy.sdk.crashreport.h.j(this.a.b.crashId);
                if (TextUtils.isEmpty(r9) == true) goto L9;
                new File(r9).delete();
            L9:
                com.yy.sdk.crashreport.f.d("CrashReport", r8);
                if (r4 == true) goto L12;
                return;
            L12:
                if (r5 != 201) goto L14;
            L15:
                CrashInfo r10 = this.a.b;
                r10.clearFiles(r10.fileList);
                return;
            L14:
                if (r5 == 200) goto L15;
                return;
            L5:
                r0 = "failed";
                goto L6
            }
        }

        RunnableC2693c(String r1, CrashInfo r2, CrashInfo.CrashType r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = CrashHandler.c(this.a);
            this.b.fileList.add(r0);
            String r1 = CrashHandler.a(this.c.getValue());
            this.b.fileList.add(r1);
            com.yy.sdk.crashreport.h.y(this.b, new a(this), this.d);
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ ANRInfo b;
        final /* synthetic */ CrashInfo.CrashType c;
        final /* synthetic */ String d;

        class a implements com.yy.sdk.crashreport.h.InterfaceC2694h {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.sdk.crashreport.h.InterfaceC2694h
            public void a(String r3, boolean r4, int r5, String r6) {
                Object[] r7 = new Object[4];
                r7[0] = this.a.b.crashId;
                if (r4 == false) goto L5;
                String r0 = "success";
            L6:
                r7[1] = r0;
                r7[2] = Integer.valueOf(r5);
                r7[3] = r6;
                String r8 = String.format("upload anr[id = %s] %s [status code = %s, ret = %s]", r7);
                String r9 = com.yy.sdk.crashreport.h.j(this.a.b.crashId);
                if (TextUtils.isEmpty(r9) == true) goto L9;
                new File(r9).delete();
            L9:
                com.yy.sdk.crashreport.f.d("CrashReport", r8);
                if (r4 == true) goto L12;
                return;
            L12:
                if (r5 != 201) goto L14;
            L15:
                ANRInfo r10 = this.a.b;
                r10.clearFiles(r10.fileList);
                return;
            L14:
                if (r5 == 200) goto L15;
                return;
            L5:
                r0 = "failed";
                goto L6
            }
        }

        d(String r1, ANRInfo r2, CrashInfo.CrashType r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = CrashHandler.c(this.a);
            this.b.fileList.add(r0);
            String r1 = CrashHandler.a(this.c.getValue());
            this.b.fileList.add(r1);
            com.yy.sdk.crashreport.h.x(this.b, new a(this), this.d);
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            List r0 = c.b().d();
            ArrayList r1 = new ArrayList();
            ArrayList r2 = new ArrayList();
            Iterator r3 = r0.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            CrashInfo r4 = (CrashInfo) r3.next();
            com.yy.sdk.crashreport.h.p(r4, null, null);
            c.c().put(r4.crashId, 3);
            c.d(r4, r1, r2);
            c.e(r4, r1, "2");
            c.e(r4, r2, "3");
            goto L4
        L6:
            c.i();
        }
    }

    class f implements com.yy.sdk.crashreport.h.InterfaceC2694h {
        final /* synthetic */ String a;

        f(String r1) {
            this.a = r1;
        }

        @Override // com.yy.sdk.crashreport.h.InterfaceC2694h
        public void a(String r3, boolean r4, int r5, String r6) {
            Object[] r7 = new Object[4];
            r7[0] = this.a;
            if (r4 == false) goto L5;
            String r8 = "success";
        L6:
            r7[1] = r8;
            r7[2] = Integer.valueOf(r5);
            r7[3] = r6;
            com.yy.sdk.crashreport.b.d("CrashReport", String.format("crash[id = %s] report %s [status code = %s, ret = %s]", r7));
            c.f().b();
            return;
        L5:
            r8 = "failed";
            goto L6
        }
    }

    class g implements com.yy.sdk.crashreport.h.InterfaceC2694h {
        final /* synthetic */ CrashInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ List c;

        g(CrashInfo r1, String r2, List r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.sdk.crashreport.h.InterfaceC2694h
        public void a(String r3, boolean r4, int r5, String r6) {
            Object[] r7 = new Object[5];
            r7[0] = this.a.crashId;
            if (r4 == false) goto L5;
            String r0 = "success";
        L6:
            r7[1] = r0;
            r7[2] = this.b;
            r7[3] = Integer.valueOf(r5);
            r7[4] = r6;
            com.yy.sdk.crashreport.f.d("CrashReport", String.format("upload crash report[id = %s] %s [stage = %s, status code = %s, ret = %s]", r7));
            String r8 = com.yy.sdk.crashreport.h.k(this.a.crashId, this.b);
            if (TextUtils.isEmpty(r8) == true) goto L9;
            new File(r8).delete();
        L9:
            if (r4 == false) goto L21;
            com.yy.sdk.crashreport.d.k(this.b);
            this.a.clearFiles(this.c);
            Integer r9 = (Integer) c.c().get(this.a.crashId);
            if (r9 == null) goto L21;
            int r10 = r9.intValue();
            if ("2".equals(this.b) == false) goto L16;
            r10 = r10 & (-2);
        L18:
            if (r10 != 0) goto L20;
            c.b().c(this.a.crashId);
            c.c().remove(this.a.crashId);
            goto L21
        L20:
            c.c().put(this.a.crashId, Integer.valueOf(r10));
            goto L21
        L16:
            if ("3".equals(this.b) == false) goto L18;
            r10 = r10 & (-3);
        L21:
            c.f().b();
            return;
        L5:
            r0 = "failed";
            goto L6
        }
    }

    public interface h {
        void a(String r1, boolean r2, String r3, String r4, String r5);

        void b(String r1, boolean r2, String r3, String r4, String r5);

        void c(boolean r1, String r2, String r3, String r4);
    }

    public static final class i {
        Context a;
        String b;
        String c;
        String d;
        String e;
        com.yy.sdk.crashreport.e f;

        public i() {
            this.b = "default";
            this.c = "default";
            this.d = "";
        }

        public i a(String r1) {
            com.yy.sdk.crashreport.h.s(r1);
            return this;
        }

        public i b(String r1) {
            this.b = r1;
            return this;
        }

        public i c(String r1) {
            this.c = r1;
            return this;
        }

        public i d(Context r1) {
            this.a = r1;
            return this;
        }

        public i e(String r1) {
            com.yy.sdk.crashreport.h.t(r1);
            return this;
        }

        public i f(String r1) {
            com.yy.sdk.crashreport.h.u(r1);
            return this;
        }

        public i g(String r1) {
            this.e = r1;
            return this;
        }

        public i h(com.yy.sdk.crashreport.e r1) {
            this.f = r1;
            return this;
        }
    }

    public interface j {
        Map<String, String> a();
    }

    public interface k {
        List<String> a();
    }

    static {
        g = new ConcurrentHashMap();
        h = new a();
        i = Boolean.FALSE;
        j = null;
    }

    public c() {
    }

    public static void A(String r3, String r4, String r5, Map<String, String> r6, k r7) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        r3 = "null";
    L6:
        if (TextUtils.isEmpty(r4) == false) goto L8;
        r4 = "null\n\n";
    L8:
        StringBuilder r0 = new StringBuilder();
        r0.append("Exception: " + r3 + "\n" + r4 + "\n\n");
        if (r6 != null) goto L11;
    L16:
        C(CrashInfo.CrashType.CrashTypeCS, r0.toString(), 0, r5, r7);
        return;
    L11:
        if (r6.isEmpty() == true) goto L16;
        Iterator<Map.Entry<String, String>> r8 = r6.entrySet().iterator();
    L14:
        if (r8.hasNext() == false) goto L16;
        Map.Entry<String, String> r9 = r8.next();
        r0.append(r9.getKey() + ": " + r9.getValue() + "\n");
        goto L14
    }

    public static void B(CrashInfo.CrashType r2, String r3, int r4) {
        C(r2, r3, r4, "", null);
    }

    public static void C(CrashInfo.CrashType r7, String r8, int r9, String r10, k r11) {
        if (CrashHandler.e() == null) goto L33;
        com.yy.sdk.crashreport.f.d("CrashReport", "uploadCustomCrash type:" + CrashInfo.CrashType.toString(r7) + "  crashStack:" + r8 + " threadId:" + r9);
        com.yy.sdk.crashreport.i.U(r9);
        if (j != null) goto L8;
        j = com.yy.base.taskexecutor.hook.a.h("\u200bcom.yy.sdk.crashreport.CrashReport", "com.yy.sdk.crashreport.CrashReport#uploadCustomCrash");
    L8:
        if (r7 != CrashInfo.CrashType.CrashTypeJava) goto L10;
    L18:
        CrashInfo r12 = new CrashInfo();
        r12.crashId = com.yy.sdk.crashreport.i.n();
        r12.history = ActivityHistory.INSTANCE.getHistory();
        r12.crashType = CrashInfo.CrashType.toString(r7);
        r12.nyyData = com.yy.sdk.crashreport.i.y(UUID.randomUUID().toString(), CrashInfo.CrashType.toString(r7), System.currentTimeMillis(), r8, 0);
        if (h() == false) goto L21;
        r12.fileList.addAll(j());
    L21:
        if (r11 == null) goto L25;
        List<String> r13 = r11.a();
        if (r13 != null) goto L29;
    L30:
        Executor r14 = j;
        Runnable r0 = new RunnableC2693c(r8, r12, r7, r10);
    L31:
        r14.execute(r0);
        return;
    L29:
        r12.fileList.addAll(r13);
        goto L30
    L25:
        k r15 = f;
        if (r15 == null) goto L30;
        r13 = r15.a();
        if (r13 == null) goto L30;
    L10:
        if (r7 == CrashInfo.CrashType.CrashTypeNative) goto L18;
        if (r7 == CrashInfo.CrashType.CrashTypeCS) goto L18;
        ANRInfo r16 = new ANRInfo();
        r16.crashId = com.yy.sdk.crashreport.i.n();
        r16.history = ActivityHistory.INSTANCE.getHistory();
        r16.nyyData = com.yy.sdk.crashreport.i.y(UUID.randomUUID().toString(), CrashInfo.CrashType.toString(r7), System.currentTimeMillis(), r8, 0);
        if (h() == false) goto L17;
        r16.fileList.addAll(j());
    L17:
        r14 = j;
        r0 = new d(r8, r16, r7, r10);
        goto L31
    }

    private static void D(CrashInfo r1, List<String> r2, String r3) {
        com.yy.sdk.crashreport.h.z(r1, r3, r2, new g(r1, r3, r2));
    }

    static /* synthetic */ void a(int r0, String r1, String r2, String r3) {
        k(r0, r1, r2, r3);
    }

    static /* synthetic */ com.yy.sdk.crashreport.g b() {
        return a;
    }

    static /* synthetic */ ConcurrentHashMap c() {
        return g;
    }

    static /* synthetic */ void d(CrashInfo r0, List r1, List r2) {
        g(r0, r1, r2);
    }

    static /* synthetic */ void e(CrashInfo r0, List r1, String r2) {
        D(r0, r1, r2);
    }

    static /* synthetic */ com.yy.sdk.crashreport.a f() {
        return b;
    }

    private static void g(CrashInfo r7, List<String> r8, List<String> r9) {
        r8.clear();
        r9.clear();
        Iterator<String> r0 = r7.fileList.iterator();
        boolean r1 = false;
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L23;
        String r3 = r0.next();
        if (r3 == null) goto L4;
        File r4 = new File(r3);
        String r5 = r4.getName();
        if (r5.endsWith(".dmp") == true) goto L21;
        if (r5.endsWith(".symbol") == true) goto L21;
        if (r1 == true) goto L4;
        if (r5.contains(r7.crashId) == true) goto L18;
        if (r5.endsWith(".syslog") == false) goto L4;
    L18:
        if (r4.exists() == false) goto L4;
        r2 = r2 | 2;
        r1 = true;
    L21:
        if (r4.exists() == false) goto L4;
        r8.add(r3);
        r2 = r2 | 1;
        goto L4
    L23:
        if (r1 == false) goto L25;
        r9.addAll(r7.fileList);
        r9.removeAll(r8);
    L25:
        if (r2 == 0) goto L46;
        g.put(r7.crashId, Integer.valueOf(r2));
        return;
    }

    public static boolean h() {
        List<String> r0 = e;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.size() == 0) goto L7;
        return true;
    }

    protected static void i() {
        File r0 = new File(com.yy.sdk.crashreport.i.t());     // Catch: Throwable -> L24
        if (r0.exists() == true) goto L5;
        return;
    L5:
        File[] r1 = r0.listFiles();     // Catch: Throwable -> L24
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.length <= 0) goto L32;
        Date r2 = new Date();     // Catch: Throwable -> L24
        int r3 = 0;
    L12:
        if (r3 >= r1.length) goto L34;
        File r4 = r1[r3];     // Catch: Throwable -> L24
        if (r4.isDirectory() == false) goto L17;
    L22:
        r3 = r3 + 1;
        goto L12
    L17:
        if (r4.getName().endsWith(".syslog") == false) goto L22;
        Date r5 = new Date(r4.lastModified());     // Catch: Throwable -> L24
        if ((r2.getTime() - r5.getTime()) <= 432000000) goto L22;
        r4.delete();     // Catch: Throwable -> L24
        com.yy.sdk.crashreport.d.j();     // Catch: Throwable -> L24
    L34:
        return;
    L32:
        return;
    }

    public static List<String> j() {
        return e;
    }

    private static void k(int r17, String r18, String r19, String r20) {
        String r2 = r18;
        String r3 = r19;
        h r0 = d;     // Catch: Throwable -> L10
        if (r0 == null) goto L12;
        if (r17 != 1) goto L7;
        boolean r4 = true;
    L8:
        r0.c(r4, r2, r3, r20);     // Catch: Throwable -> L10
        goto L12
    L7:
        r4 = false;
    L12:
        if (r2 != null) goto L14;
    L18:
        if (r3 != null) goto L20;
    L91:
        File r1 = new File(r2);     // Catch: Throwable -> L24
        File r5 = new File(r1.getParent() + File.separator + com.yy.sdk.crashreport.i.n() + ".dmp");     // Catch: Throwable -> L24
        r2 = r5.getAbsolutePath();     // Catch: Throwable -> L24
        r1.renameTo(r5);     // Catch: Throwable -> L24
    L26:
        String r12 = r2;
        if (r3 != null) goto L87;
    L32:
        String r13 = r3;
        com.yy.sdk.crashreport.b.d("CrashReport", (CrashInfo.CrashType.valueOf(r17).toString() + " happen") + ", dumpFile = " + r12 + ", dumpSymbolFile = " + r13);
        CrashInfo r15 = CrashInfo.generateCrashInfo(CrashInfo.CrashType.valueOf(r17), new String[]{r12, r20, r13});
        String r7 = r15.crashId;
        if (h() == false) goto L35;
        r15.fileList.addAll(j());
    L35:
        HashSet r6 = new HashSet(r15.fileList);
        k r8 = f;
        if (r8 == null) goto L46;
        List<String> r9 = r8.a();
        if (r9 == null) goto L46;
        int r10 = 0;
    L41:
        if (r10 >= r9.size()) goto L46;
        String r11 = r9.get(r10);
        if (r6.contains(r11) == true) goto L45;
        r15.fileList.add(r11);
        com.yy.sdk.crashreport.b.d("CrashReport", "newCrash.fileList.add = " + r11);
    L45:
        r10 = r10 + 1;
    L46:
        String r14 = a.a(r15);
        h r16 = d;     // Catch: Throwable -> L61
        if (r16 == null) goto L55;
        String r21 = r15.crashId;     // Catch: Throwable -> L61
        if (r17 != 1) goto L52;
        boolean r22 = true;
    L53:
        String r110 = r14;
        String r111 = r7;
        r16.b(r21, r22, r12, r13, r20);     // Catch: Throwable -> L59
    L56:
        if (r17 != 1) goto L64;
        com.yy.sdk.crashreport.f.c("CrashReport", "Native Crash Happen!", new Throwable("NativeCrashException"));     // Catch: Throwable -> L59
    L64:
        com.yy.sdk.crashreport.b.d("CrashReport", String.format("start report crash[crash id = %s]", new Object[]{r111}));
        b.a(3);
        com.yy.sdk.crashreport.h.p(r15, r110, new f(r111));
        g.put(r15.crashId, 3);
        ArrayList r23 = new ArrayList();
        r23.add(r12);
        r23.add(r13);
        D(r15, r23, "2");
        ArrayList r24 = new ArrayList();
        r24.addAll(r15.fileList);
        r24.removeAll(r23);
        D(r15, r24, "3");
        h r25 = d;     // Catch: Throwable -> L73
        if (r25 == null) goto L76;
        String r26 = r15.crashId;     // Catch: Throwable -> L73
        if (r17 != 1) goto L70;
        boolean r27 = true;
    L71:
        r25.a(r26, r27, r12, r13, r20);     // Catch: Throwable -> L73
        goto L76
    L70:
        r27 = false;
    L76:
        if (Build.VERSION.SDK_INT >= 22) goto L78;
        com.yy.sdk.crashreport.a r28 = b;
        int r29 = 3000;
    L79:
        r28.c(r29);
        return;
    L78:
        r28 = b;
        r29 = 4000;
    L73:
        th = move-exception;
        com.yy.sdk.crashreport.f.c("CrashReport", "mCrashCallback.afterCrashCallback error!", th);
    L59:
        th = th;
    L63:
        com.yy.sdk.crashreport.f.c("CrashReport", "mCrashCallback.crashCallback error!", th);
        goto L64
    L52:
        r22 = false;
        goto L53
    L55:
        r110 = r14;
        r111 = r7;
    L61:
        th = th;
        r110 = r14;
        r111 = r7;
        goto L63
    L87:
        File r30 = new File(r3);     // Catch: Throwable -> L30
        File r31 = new File(r30.getParent() + File.separator + com.yy.sdk.crashreport.i.n() + ".symbol");     // Catch: Throwable -> L30
        r3 = r31.getAbsolutePath();     // Catch: Throwable -> L30
        r30.renameTo(r31);     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        com.yy.sdk.crashreport.f.e("CrashReport", "mCrashCallback dumpSymbolFile error!", th);
    L24:
        th = move-exception;
        com.yy.sdk.crashreport.f.e("CrashReport", "NullPointerException!", th);
        goto L26
    L20:
        if (r19.length() == 0) goto L91;
        com.yy.sdk.crashreport.d.q();
        goto L91
    L14:
        if (r18.length() == 0) goto L18;
        if (r17 != 1) goto L17;
        com.yy.sdk.crashreport.d.p();
        goto L18
    L17:
        com.yy.sdk.crashreport.d.o();
    L10:
        th = move-exception;
        com.yy.sdk.crashreport.f.e("CrashReport", "mCrashCallback.preCrashCallback error!", th);
        goto L12
    }

    public static synchronized boolean l(i r7) {
        monitor-enter(c.class);
    L28:
        th = move-exception;
        throw th;
    L5:
        if (i.booleanValue() == false) goto L9;
        com.yy.sdk.crashreport.f.d("CrashReport", "crashreport has init, please check!");     // Catch: Throwable -> L28
        monitor-exit(c.class);
        return false;
    L9:
        com.yy.sdk.crashreport.f.f(r7.f);     // Catch: Throwable -> L28
        ActivityHistory.INSTANCE.init(r7.a);     // Catch: Throwable -> L26
        com.yy.sdk.crashreport.i.J(r7.a, r7.b, r7.c);     // Catch: Throwable -> L26
        com.yy.sdk.crashreport.i.Y(r7.e);     // Catch: Throwable -> L26
        CrashHandler.d(h);     // Catch: Throwable -> L26
        m(r7.a);     // Catch: Throwable -> L26
        b = new com.yy.sdk.crashreport.a();     // Catch: Throwable -> L26
        com.yy.sdk.crashreport.h.l(r7.a);     // Catch: Throwable -> L26
        com.yy.sdk.crashreport.f.d("CrashReport", "crashreport init 2.8.6");     // Catch: Throwable -> L26
        boolean r3 = true;
        if (n(r7.d, r7.a) == false) goto L14;
        com.yy.sdk.crashreport.i.T(true);     // Catch: Throwable -> L26
        CrashHandler.initNativeHandler(com.yy.sdk.crashreport.i.t());     // Catch: Throwable -> L26
        String r1 = "CrashReport";
        String r4 = "crashreport init, use native catch 2.8.6";
    L13:
        com.yy.sdk.crashreport.f.d(r1, r4);     // Catch: Throwable -> L26
        com.yy.sdk.crashreport.anr.g.a().d(new b());     // Catch: Throwable -> L26
        if (com.yy.sdk.crashreport.i.K(r7.a) == false) goto L22;
        int r2 = AnrTracesInfo.c(r7.a, com.yy.sdk.crashreport.i.t());     // Catch: Throwable -> L26
        StringBuilder r5 = new StringBuilder();     // Catch: Throwable -> L26
        r5.append("Initialize anr traces: result = ");     // Catch: Throwable -> L26
        if (r2 == 0) goto L21;
        r3 = false;
    L21:
        r5.append(r3);     // Catch: Throwable -> L26
        com.yy.sdk.crashreport.f.d("CrashReport", r5.toString());     // Catch: Throwable -> L26
    L23:
        com.yy.sdk.crashreport.d.a(r7.a, r7.b);     // Catch: Throwable -> L26
        z(r7.a);     // Catch: Throwable -> L26
        Boolean r8 = Boolean.TRUE;     // Catch: Throwable -> L26
        i = r8;     // Catch: Throwable -> L26
        boolean r9 = r8.booleanValue();     // Catch: Throwable -> L26
        monitor-exit(c.class);
        return r9;
    L22:
        com.yy.sdk.crashreport.f.d("CrashReport", "Currently not the main process, do not initialize anr traces");     // Catch: Throwable -> L26
        goto L23
    L14:
        com.yy.sdk.crashreport.i.T(false);     // Catch: Throwable -> L26
        r1 = "CrashReport";
        r4 = "crashreport init by 2.8.6";
    L27:
        return false;
    }

    private static void m(Context r5) {
        a = new com.yy.sdk.crashreport.g(r5, "CrashDB_" + com.yy.sdk.crashreport.i.d());
        com.yy.sdk.crashreport.g r0 = new com.yy.sdk.crashreport.g(r5, "CrashSharedPref");
        List r6 = r0.d();
        Iterator r1 = r6.iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        CrashInfo r2 = (CrashInfo) r1.next();
        com.yy.sdk.crashreport.f.a("hqq", "oldCrash: " + r2.nyyData);
        a.a(r2);
        goto L4
    L7:
        if (r6.isEmpty() == true) goto L11;
        r0.b();
        return;
    }

    protected static boolean n(String r2, Context r3) {
        if (r2 == null) goto L8;
    L14:
        e = move-exception;
        com.yy.sdk.crashreport.f.c("CrashReport", "load yycrashreport.so and yyshellv2.so failed, native crash will not report", e);
        return false;
    L4:
        if (r2.isEmpty() == true) goto L8;
        String r4 = r2 + "libyycrashreport.so";     // Catch: UnsatisfiedLinkError -> L14
        System.load(r4);     // Catch: UnsatisfiedLinkError -> L14
        System.load(r4 + "libyyshellv2.so");     // Catch: UnsatisfiedLinkError -> L14
    L18:
        return true;
    L8:
        if (com.yy.sdk.crashreport.i.N(r3, "yycrashreport") == false) goto L13;
        if (com.yy.sdk.crashreport.i.N(r3, "yyshellv2") == true) goto L18;
    L13:
        throw new UnsatisfiedLinkError("load yycrashreport and yyshellv2 failed");     // Catch: UnsatisfiedLinkError -> L14
    }

    public static void o() {
        CrashHandler.reset();
        com.yy.sdk.crashreport.i.S();
        com.yy.sdk.crashreport.b.b();
    }

    public static void p(com.yy.sdk.crashreport.anr.b.d r1) {
        com.yy.sdk.crashreport.anr.c r0 = c;
        if (r0 == null) goto L5;
        r0.f(r1);
        return;
    L5:
        com.yy.sdk.crashreport.f.g("CrashReport", "setANRListener: ANRReport not initialized");
    }

    public static void q(int r1) {
        com.yy.sdk.crashreport.anr.c r0 = c;
        if (r0 == null) goto L5;
        r0.g(r1);
        return;
    L5:
        com.yy.sdk.crashreport.f.g("CrashReport", "setAnrDetectInterval: ANRReport not initialized");
    }

    public static void r(h r0) {
        d = r0;
    }

    public static void s(Map<String, String> r0) {
        com.yy.sdk.crashreport.i.X(r0);
    }

    public static void t(long r0) {
        com.yy.sdk.crashreport.i.Z(r0);
    }

    public static void u(List<String> r2) {
        monitor-enter(c.class);
        List<String> r1 = e;     // Catch: Throwable -> L11
        if (r1 != null) goto L7;
        e = new ArrayList();     // Catch: Throwable -> L11
    L8:
        e.addAll(r2);     // Catch: Throwable -> L11
        monitor-exit(c.class);     // Catch: Throwable -> L11
        return;
    L7:
        r1.clear();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public static void v(k r0) {
        f = r0;
    }

    public static void w(@NonNull com.yy.sdk.crashreport.anr.a r7) {
        if (r7.b() >= 10) goto L5;
        com.yy.sdk.crashreport.f.g("CrashReport", "startANRDetecting: sampleIntervalMillis is too small");
    L5:
        com.yy.sdk.crashreport.f.d("CrashReport", "startANRDetecting: config = " + r7);
        if (c != null) goto L9;
        com.yy.sdk.crashreport.anr.c r0 = new com.yy.sdk.crashreport.anr.c(r7.a(), r7.b(), r7.c(), r7.d());
        c = r0;
        r0.h();
        return;
    }

    public static void x() {
        com.yy.sdk.crashreport.f.d("CrashReport", "test java crash");
        throw null;
    }

    public static void y() {
        if (com.yy.sdk.crashreport.i.m() == true) goto L6;
        com.yy.sdk.crashreport.f.d("CrashReport", "not init native crashhandler, can not test");
        return;
    L6:
        com.yy.sdk.crashreport.f.d("CrashReport", "test native crash");
        CrashHandler.testNativeCrash();
    }

    private static void z(Context r3) {
        com.yy.sdk.crashreport.f.d("CrashReport", "upload all dumps");
        com.yy.base.taskexecutor.hook.f.h(new com.yy.base.taskexecutor.hook.f(new e(), "\u200bcom.yy.sdk.crashreport.CrashReport", "com.yy.sdk.crashreport.CrashReport#uploadAllDumps"), "\u200bcom.yy.sdk.crashreport.CrashReport").start();
    }
}
