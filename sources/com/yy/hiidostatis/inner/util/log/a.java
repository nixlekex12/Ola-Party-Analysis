package com.yy.hiidostatis.inner.util.log;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.hiidostatis.inner.util.l;
import com.yy.hiidostatis.inner.util.n;
import com.yy.hiidostatis.inner.util.o;
import com.yy.hiidostatis.testui.FloatingService;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static volatile String a = null;
    private static volatile boolean b = false;
    private static Context c = null;
    private static String d = "hdstatis";
    private static volatile h e;
    private static volatile AtomicLong f;
    private static volatile boolean g;
    private static volatile boolean h;
    private static ConcurrentHashMap<String, j> i;
    private static AtomicBoolean j;
    private static volatile boolean k;
    private static volatile boolean l;
    private static volatile String m;

    /* JADX INFO: renamed from: com.yy.hiidostatis.inner.util.log.a$a, reason: collision with other inner class name */
    static class C1019a implements Comparator<File> {
        C1019a() {
        }

        public int a(File r4, File r5) {
            if (r4.lastModified() > r5.lastModified()) goto L5;
            return -1;
        L5:
            return 1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(File r1, File r2) {
            return a(r1, r2);
        }
    }

    static class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String f;

        b(String r1, String r2, String r3, String r4, String r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r2 = System.currentTimeMillis();     // Catch: Throwable -> L16
            String r4 = n.f("yyyyMMddHHmmss", r2);     // Catch: Throwable -> L16
            Map<String, String> r5 = n.m(this.a);     // Catch: Throwable -> L16
            String r10 = n.f("HH:mm:ss", System.currentTimeMillis());     // Catch: Throwable -> L16
            String r6 = r5.get("guid");     // Catch: Throwable -> L16
            String r7 = r5.get("act");     // Catch: Throwable -> L16
            String r8 = r5.get("appkey");     // Catch: Throwable -> L16
            r5.clear();     // Catch: Throwable -> L16
            String r9 = a.e(r8);     // Catch: Throwable -> L16
            FloatingService.INSTANCT.addLog(r10, r9, this.b, r6, r7);     // Catch: Throwable -> L16
            Object[] r11 = new Object[9];     // Catch: Throwable -> L16
            r11[0] = Long.valueOf(r2);     // Catch: Throwable -> L16
            r11[1] = r4;     // Catch: Throwable -> L16
            r11[2] = r6;     // Catch: Throwable -> L16
            r11[3] = r9;     // Catch: Throwable -> L16
            r11[4] = this.b;     // Catch: Throwable -> L16
            r11[5] = r7;     // Catch: Throwable -> L16
            String r3 = this.c;     // Catch: Throwable -> L16
            String r12 = "-";
            if (r3 != null) goto L7;
            r3 = "-";
        L7:
            r11[6] = r3;     // Catch: Throwable -> L16
            String r13 = this.d;     // Catch: Throwable -> L16
            if (r13 != null) goto L10;
            r13 = "-";
        L10:
            r11[7] = r13;     // Catch: Throwable -> L16
            String r14 = this.f;     // Catch: Throwable -> L16
            if (r14 == null) goto L14;
            r12 = r14;
        L14:
            r11[8] = r12;     // Catch: Throwable -> L16
            a.d(null, "%d,%s,%s,%s,%s,%s,%s,%s,%s", r11);     // Catch: Throwable -> L16
            return;
        L16:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(a.class, "writeActLog Exception = %s", new Object[]{th});
        }
    }

    static class c implements FileFilter {
        private String a;

        c() {
            this.a = String.format("%s_%s", new Object[]{a.f(), n.f("yyyyMMdd", System.currentTimeMillis())});
        }

        @Override // java.io.FileFilter
        public boolean accept(File r3) {
            if (r3.isFile() == true) goto L5;
        L9:
            return false;
        L5:
            if (r3.getName().endsWith(".log") == false) goto L9;
            if (r3.getName().startsWith(this.a) == false) goto L9;
            return true;
        }
    }

    static class d implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;

        d(String r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            File r3 = new File(this.a);     // Catch: Throwable -> L18
            File[] r4 = r3.listFiles();     // Catch: Throwable -> L18
            if (r4 == null) goto L26;
            int r5 = r4.length;     // Catch: Throwable -> L18
            int r6 = 0;
            int r7 = 0;
        L7:
            if (r6 >= r4.length) goto L15;
            File r8 = r4[r6];     // Catch: Throwable -> L18
            String r9 = r8.getName();     // Catch: Throwable -> L18
            if (a.g(r9, this.b) == false) goto L14;
            boolean r10 = r8.delete();     // Catch: Throwable -> L18
            if (r10 == false) goto L13;
            r7 = r7 + 1;     // Catch: Throwable -> L18
        L13:
            com.yy.hiidostatis.inner.util.log.c.b(a.class, "delLogFile [%s] = %b ", new Object[]{r9, Boolean.valueOf(r10)});     // Catch: Throwable -> L18
        L14:
            r6 = r6 + 1;     // Catch: Throwable -> L18
            goto L7
        L15:
            if (r7 != r5) goto L27;
            r3.delete();     // Catch: Throwable -> L18
            return;
        L27:
            return;
        L26:
            return;
        L18:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.y(a.class, "delLogFile exception = %s", new Object[]{th});
        }
    }

    static class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        e(String r1, String r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r2 = n.f("yyyyMMddHHmmss", System.currentTimeMillis());     // Catch: Throwable -> L13
            Map<String, String> r3 = n.m(this.a);     // Catch: Throwable -> L13
            String r4 = r3.get("guid");     // Catch: Throwable -> L13
            String r5 = r3.get("act");     // Catch: Throwable -> L13
            String r6 = r3.get("appkey");     // Catch: Throwable -> L13
            r3.clear();     // Catch: Throwable -> L13
            String r7 = a.e(r6);     // Catch: Throwable -> L13
            Object[] r8 = new Object[6];     // Catch: Throwable -> L13
            r8[0] = r2;     // Catch: Throwable -> L13
            r8[1] = r4;     // Catch: Throwable -> L13
            r8[2] = r7;     // Catch: Throwable -> L13
            r8[3] = r5;     // Catch: Throwable -> L13
            String r9 = this.b;     // Catch: Throwable -> L13
            String r10 = "-";
            if (r9 != null) goto L7;
            r9 = "-";
        L7:
            r8[4] = r9;     // Catch: Throwable -> L13
            String r11 = this.c;     // Catch: Throwable -> L13
            if (r11 == null) goto L11;
            r10 = r11;
        L11:
            r8[5] = r10;     // Catch: Throwable -> L13
            a.d("-slog", "%s,%s,%s,%s,%s,%s", r8);     // Catch: Throwable -> L13
            return;
        L13:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(a.class, "writeSendSucLog Exception = %s", new Object[]{th});
        }
    }

    static class f implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ Integer d;
        final /* synthetic */ String f;
        final /* synthetic */ String g;

        f(String r1, String r2, String r3, Integer r4, String r5, String r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r3 = this.a;     // Catch: Throwable -> L24
            if (r3 != null) goto L29;
        L9:
            String r0 = n.f("yyyyMMddHHmmss", System.currentTimeMillis());     // Catch: Throwable -> L24
            Map<String, String> r4 = n.m(this.b);     // Catch: Throwable -> L24
            String r8 = r4.get("guid");     // Catch: Throwable -> L24
            String r10 = r4.get("act");     // Catch: Throwable -> L24
            String r7 = r4.get("appkey");     // Catch: Throwable -> L24
            r4.clear();     // Catch: Throwable -> L24
            String r5 = a.e(r7);     // Catch: Throwable -> L24
            Object[] r9 = new Object[9];     // Catch: Throwable -> L24
            r9[0] = r0;     // Catch: Throwable -> L24
            r9[1] = r8;     // Catch: Throwable -> L24
            r9[2] = r5;     // Catch: Throwable -> L24
            r9[3] = r10;     // Catch: Throwable -> L24
            String r6 = this.c;     // Catch: Throwable -> L24
            Object r11 = "-";
            if (r6 != null) goto L13;
            r6 = "-";
        L13:
            r9[4] = r6;     // Catch: Throwable -> L24
            String r12 = this.a;     // Catch: Throwable -> L24
            if (r12 != null) goto L16;
            r12 = "-";
        L16:
            r9[5] = r12;     // Catch: Throwable -> L24
            Integer r13 = this.d;     // Catch: Throwable -> L24
            if (r13 == null) goto L20;
            r11 = r13;
        L20:
            r9[6] = r11;     // Catch: Throwable -> L24
            r9[7] = this.f;     // Catch: Throwable -> L24
            r9[8] = this.g + r3;     // Catch: Throwable -> L24
            a.d("-flog", "%s,%s,%s,%s,%s,%s,%s,%s,%s", r9);     // Catch: Throwable -> L24
            if (a.h() == null) goto L31;
            a.h().a(r7, r8, this.c, r10, this.d, this.a, this.f, this.g);     // Catch: Throwable -> L24
            return;
        L31:
            return;
        L29:
            r3 = (r3 + "\n" + InetAddress.getByName(this.a).getHostAddress()) + "\n" + TextUtils.join(" ", InetAddress.getAllByName(this.a));     // Catch: Throwable -> L7
        L7:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);     // Catch: Throwable -> L24
        L24:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(a.class, "writeSendFailLog Exception = %s", new Object[]{th});
        }
    }

    static class g implements Runnable {
        final /* synthetic */ i a;

        g(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r7 = a.f() + "_uploadDate";     // Catch: Throwable -> L30
            String r8 = n.f("yyyyMMdd", System.currentTimeMillis());     // Catch: Throwable -> L30
            boolean r9 = r8.equals(com.yy.hiidostatis.inner.util.c.b().d(a.i(), r7, null));     // Catch: Throwable -> L30
            com.yy.hiidostatis.inner.util.log.c.b(a.class, "uploadDate = %s,isReport = %b", new Object[]{r8, Boolean.valueOf(r9)});     // Catch: Throwable -> L30
            if (r9 == false) goto L6;
            return;
        L6:
            JSONObject r10 = this.a.a();     // Catch: Throwable -> L30
            if (r10 != null) goto L9;
        L28:
            com.yy.hiidostatis.inner.util.log.c.b(a.class, "sdkConfig is null", new Object[0]);     // Catch: Throwable -> L30
            return;
        L9:
            if (r10.has("sdkConfig") == false) goto L28;
            JSONObject r3 = r10.getJSONObject("sdkConfig");     // Catch: Throwable -> L30
            if (r3.has("uploadUrl") == false) goto L16;
            a.j(r3.getString("uploadUrl"));     // Catch: Throwable -> L30
        L16:
            if (r3.has("suc") == false) goto L18;
            boolean r1 = "1".equals(r3.get("suc"));     // Catch: Throwable -> L30
        L19:
            a.l(r1);     // Catch: Throwable -> L30
            com.yy.hiidostatis.inner.util.log.c.b(a.class, "isWriteSucLog = %b ", new Object[]{Boolean.valueOf(a.k())});     // Catch: Throwable -> L30
            if (r3.has("fai") == false) goto L22;
            boolean r0 = "1".equals(r3.get("fai"));     // Catch: Throwable -> L30
        L23:
            a.b(r0);     // Catch: Throwable -> L30
            com.yy.hiidostatis.inner.util.log.c.b(a.class, "isWriteFailLog = %b ", new Object[]{Boolean.valueOf(a.a())});     // Catch: Throwable -> L30
            if (com.yy.hiidostatis.inner.util.a.T(a.i()) == true) goto L26;
            return;
        L26:
            if (a.c() == false) goto L35;
            com.yy.hiidostatis.inner.util.c.b().h(a.i(), r7, r8);     // Catch: Throwable -> L30
            return;
        L35:
            return;
        L22:
            r0 = a.a();     // Catch: Throwable -> L30
            goto L23
        L18:
            r1 = a.k();     // Catch: Throwable -> L30
        L30:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(a.class, "uploadLog exception = %s", new Object[]{th});
        }
    }

    public interface h {
        void a(String r1, String r2, String r3, String r4, Integer r5, String r6, String r7, String r8);
    }

    public interface i {
        JSONObject a();
    }

    private static class j {
        private String a;
        private FileWriter b;
        private String c;
        private ConcurrentLinkedQueue<String> d;
        private volatile AtomicBoolean e;
        private String f;
        private volatile AtomicInteger g;

        private j(String r3) {
            this.a = String.valueOf(Process.myPid());
            this.d = new ConcurrentLinkedQueue();
            this.e = new AtomicBoolean(false);
            this.g = new AtomicInteger(0);
            this.f = r3;
        }

        /* synthetic */ j(String r1, C1019a r2) {
            this(r1);
        }

        static /* synthetic */ void a(j r0, String r1) {
            r0.c(r1);
        }

        private FileWriter b() {
            String r0 = n.f("yyyyMMdd", System.currentTimeMillis());
            if (this.b != null) goto L5;
        L8:
            monitor-enter(this);
        L37:
            th = move-exception;
            throw th;
        L10:
            if (this.b != null) goto L12;
        L16:
            FileWriter r1 = this.b;     // Catch: Throwable -> L37
            if (r1 != null) goto L41;
        L22:
            this.c = r0;     // Catch: Throwable -> L37
            File r2 = new File(this.f.replaceAll("#yyyyMMdd#", r0).replaceAll("#pid#", ""));     // Catch: Throwable -> L37
            if (r2.exists() == false) goto L28;
            if (r2.canWrite() == true) goto L28;
            r2 = new File(this.f.replaceAll("#yyyyMMdd#", this.c).replaceAll("#pid#", this.a));     // Catch: Throwable -> L37
        L28:
            if (r2.getParentFile().exists() == true) goto L43;
            r2.getParentFile().mkdirs();     // Catch: Throwable -> L37
        L43:
            FileWriter r3 = new FileWriter(r2, true);     // Catch: IOException -> L33 Throwable -> L37
            this.b = r3;     // Catch: IOException -> L33 Throwable -> L37
            monitor-exit(this);     // Catch: Throwable -> L37
            return r3;
        L33:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L37
            return null;
        L41:
            r1.close();     // Catch: IOException -> L20 Throwable -> L37
        L20:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L37
            goto L22
        L12:
            if (r0.equals(this.c) == false) goto L16;
            FileWriter r4 = this.b;     // Catch: Throwable -> L37
            monitor-exit(this);     // Catch: Throwable -> L37
            return r4;
        L5:
            if (r0.equals(this.c) == false) goto L8;
            return this.b;
        }

        private void c(String r4) {
            if (this.g.get() <= 50) goto L5;
            return;
        L5:
            this.g.incrementAndGet();
            this.d.add(r4);
            if (this.e.compareAndSet(false, true) == true) goto L8;
            return;
        L8:
            String r5 = this.d.poll();
            FileWriter r0 = b();
        L9:
            if (r5 == null) goto L16;
            if (r0 == null) goto L16;
            this.g.decrementAndGet();
            r0.write(r5);     // Catch: IOException -> L14
            r0.write("\n");     // Catch: IOException -> L14
            r0.flush();     // Catch: IOException -> L14
            r5 = this.d.poll();     // Catch: IOException -> L14
        L14:
            e = move-exception;
            e.printStackTrace();
        L16:
            this.e.set(false);
        }
    }

    static {
        f = new AtomicLong(0);
        g = false;
        h = true;
        i = new ConcurrentHashMap(3);
        j = new AtomicBoolean(false);
        k = false;
        l = false;
        m = "https://config.hiido.com/api/upload";
    }

    public a() {
    }

    private static boolean A(String r12) {
        com.yy.hiidostatis.inner.util.log.c.a("upload begin,waiting...", new Object[0]);     // Catch: Throwable -> L20
        File r5 = new File(r12);     // Catch: Throwable -> L20
        if (r5.exists() == true) goto L6;
    L18:
        com.yy.hiidostatis.inner.util.log.c.a("no upload file, end", new Object[0]);     // Catch: Throwable -> L20
        return true;
    L6:
        if (r5.listFiles() == null) goto L18;
        if (r5.listFiles().length == 0) goto L18;
        String r1 = d + "_" + com.yy.hiidostatis.inner.util.a.w(c) + "_" + HiidoSDK.o().k(c) + "_" + n.f("yyyyMMddHHmmssSSS", System.currentTimeMillis()) + ".zip";     // Catch: Throwable -> L20
        String r6 = r5.getParent() + File.separator + r1;     // Catch: Throwable -> L20
        o.b(r12, r6);     // Catch: Throwable -> L20
        com.yy.hiidostatis.inner.util.log.c.b(a.class, "create zip=%s", new Object[]{r6});     // Catch: Throwable -> L20
        boolean r2 = B(r6, r1);     // Catch: Throwable -> L20
        com.yy.hiidostatis.inner.util.log.c.b(a.class, "upload zip=%s isUpload=%b", new Object[]{r6, Boolean.valueOf(r2)});     // Catch: Throwable -> L20
        File r7 = new File(r6);     // Catch: Throwable -> L20
        com.yy.hiidostatis.inner.util.log.c.b(a.class, "zip=%s length =%s ", new Object[]{r6, Long.valueOf(r7.length())});     // Catch: Throwable -> L20
        com.yy.hiidostatis.inner.util.log.c.b(a.class, "delete zip=%s, delete =%b", new Object[]{r6, Boolean.valueOf(r7.delete())});     // Catch: Throwable -> L20
        if (r2 == false) goto L13;
        String r8 = "upload file success!";
    L14:
        com.yy.hiidostatis.inner.util.log.c.a(r8, new Object[0]);     // Catch: Throwable -> L20
        if (r2 == false) goto L17;
        j.set(false);     // Catch: Throwable -> L20
        p(r12, 1);     // Catch: Throwable -> L20
    L17:
        return r2;
    L13:
        r8 = "upload file fail!";
    L20:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(a.class, "upload error = %s", new Object[]{th});
        com.yy.hiidostatis.inner.util.log.c.a("upload file fail!", new Object[0]);
        return false;
    }

    private static boolean B(String r2, String r3) {
        HashMap r4 = new HashMap();     // Catch: Throwable -> L4
        r4.put("file", r2);     // Catch: Throwable -> L4
        return com.yy.hiidostatis.inner.util.http.e.m(m, null, r4).a;
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(a.class, "uploadFile error.%s", new Object[]{th});
        return false;
    }

    public static void C(Context r0, i r1) {
        if (t(r0) == true) goto L5;
        return;
    L5:
        g r2 = new g(r1);
        l.d().a(r2);
    }

    private static void D(String r2, String r3, Object... r4) {
        String r5 = n.g(r3, r4);     // Catch: Throwable -> L4
        m(r5.length());     // Catch: Throwable -> L4
        j.a(r(r2), r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(a.class, "write Exception = %s", new Object[]{th});
    }

    public static void E(Context r7, String r8, String r9, String r10, String r11, String r12) {
        if (h == true) goto L6;
        return;
    L6:
        if (t(r7) == true) goto L8;
        return;
    L8:
        l.d().a(new b(r9, r8, r10, r11, r12));
    }

    public static void F(Context r8, String r9, String r10, String r11, String r12, String r13, Integer r14) {
        if (h == true) goto L6;
        return;
    L6:
        if (com.yy.hiidostatis.inner.util.log.c.p() == true) goto L11;
        if (l == true) goto L11;
        return;
    L11:
        if (t(r8) == true) goto L13;
        return;
    L13:
        l.d().a(new f(r10, r11, r9, r14, r13, r12));
    }

    public static void G(Context r1, String r2, String r3, String r4) {
        if (h == true) goto L6;
        return;
    L6:
        if (com.yy.hiidostatis.inner.util.log.c.p() == true) goto L11;
        if (k == true) goto L11;
        return;
    L11:
        if (t(r1) == true) goto L13;
        return;
    L13:
        l.d().a(new e(r4, r2, r3));
    }

    static /* synthetic */ boolean a() {
        return l;
    }

    static /* synthetic */ boolean b(boolean r0) {
        l = r0;
        return r0;
    }

    static /* synthetic */ boolean c() {
        return z();
    }

    static /* synthetic */ void d(String r0, String r1, Object[] r2) {
        D(r0, r1, r2);
    }

    static /* synthetic */ String e(String r0) {
        return q(r0);
    }

    static /* synthetic */ String f() {
        return d;
    }

    static /* synthetic */ boolean g(String r0, int r1) {
        return u(r0, r1);
    }

    static /* synthetic */ h h() {
        return e;
    }

    static /* synthetic */ Context i() {
        return c;
    }

    static /* synthetic */ String j(String r0) {
        m = r0;
        return r0;
    }

    static /* synthetic */ boolean k() {
        return k;
    }

    static /* synthetic */ boolean l(boolean r0) {
        k = r0;
        return r0;
    }

    private static void m(long r3) {
        long r4 = f.addAndGet(r3);
        if (r4 <= 52428800) goto L6;
        long r5 = n(r4 - 10485760);
        f.getAndAdd(r5 * (-1));
        return;
    }

    private static long n(long r4) {
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "delLogFile exception = %s", new Object[]{th});
        return 0;
    L4:
        if (b == false) goto L12;
        return o(r4, a);
    L12:
        return 0;
    }

    private static long o(long r5, String r7) {
        File[] r8 = new File(r7).listFiles();
        ArrayList r0 = new ArrayList(r8.length);
        int r1 = 0;
    L4:
        if (r1 >= r8.length) goto L6;
        r0.add(r8[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        Collections.sort(r0, new C1019a());
        Iterator r9 = r0.iterator();
        long r2 = 0;
    L8:
        if (r9.hasNext() == false) goto L14;
        File r3 = (File) r9.next();
        long r4 = r3.length();
        if (r3.delete() == false) goto L13;
        r2 = r2 + r4;
    L13:
        if (r2 < r5) goto L8;
    L14:
        return r2;
    }

    private static void p(String r3, int r4) {
        if (j.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        d r0 = new d(r3, r4);
        l.d().a(r0);
    }

    private static String q(String r2) {
        if (r2.length() > 8) goto L5;
        return r2;
    L5:
        return r2.substring(0, 8);
    }

    private static j r(String r5) {
        if (r5 != null) goto L4;
        r5 = "";
    L4:
        j r0 = i.get(r5);
        if (r0 == null) goto L7;
        return r0;
    L7:
        ConcurrentHashMap<String, j> r1 = i;
        monitor-enter(r1);
        j r2 = i.get(r5);     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        monitor-exit(r1);     // Catch: Throwable -> L16
        return r2;
    L13:
        j r3 = new j(String.format("%s%s%s_#yyyyMMdd##pid#.log%s", new Object[]{a, File.separator, d, r5}), null);     // Catch: Throwable -> L16
        i.put(r5, r3);     // Catch: Throwable -> L16
        monitor-exit(r1);     // Catch: Throwable -> L16
        return r3;
    L16:
        th = move-exception;
        throw th;
    }

    public static int[] s(Context r18, String r19) {
        if (t(r18) == true) goto L98;
        return new int[]{0, 0, 0, 0, 0};
    L98:
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L72
        if (b == false) goto L10;
        Collections.addAll(r0, new File(a).listFiles(new c()));     // Catch: Throwable -> L72
    L10:
        Iterator r10 = r0.iterator();     // Catch: Throwable -> L72
        FileReader r11 = null;
        BufferedReader r12 = null;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        int r16 = 0;
        int r17 = 0;
    L114:
    L70:
        th = th;
        BufferedReader r7 = r12;
    L108:
        com.yy.hiidostatis.inner.util.log.c.c(a.class, "getTotal Exception = %s", new Object[]{th});     // Catch: Throwable -> L85
        if (r11 != null) goto L110;
    L79:
        if (r7 == null) goto L84;
        r7.close();     // Catch: Throwable -> L77
    L77:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("ActLog", th.getMessage(), new Object[0]);
    L84:
        return new int[]{r13, r14, r15, r16, r17};
    L110:
        r11.close();     // Catch: Throwable -> L77
    L85:
        th = move-exception;
        if (r11 != null) goto L100;
    L91:
        if (r7 == null) goto L144;
        r7.close();     // Catch: Throwable -> L89
        throw th;
    L89:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("ActLog", th.getMessage(), new Object[0]);
        throw th;
    L144:
        throw th;
    L100:
        r11.close();     // Catch: Throwable -> L89
        goto L91
    L13:
        if (r10.hasNext() == false) goto L62;
        FileReader r8 = new FileReader((File) r10.next());     // Catch: Throwable -> L59
        BufferedReader r110 = new BufferedReader(r8);     // Catch: Throwable -> L57
        String[] r1 = null;
    L102:
        String r111 = r110.readLine();     // Catch: Throwable -> L55
        if (r111 == null) goto L50;
        if (r19 == null) goto L32;
        r1 = r111.split(",");     // Catch: Throwable -> L55
        if (r1.length < 4) goto L102;
        if (r1.length <= 8) goto L27;
        char r112 = 3;
    L29:
        if (r19.startsWith(r1[r112]) == true) goto L32;
    L27:
        r112 = 2;
    L32:
        if (r1.length <= 8) goto L34;
        char r6 = 4;
    L35:
        String r9 = r1[r6];     // Catch: Throwable -> L55
        if ("Add".equals(r9) == true) goto L37;
        if ("Fail".equals(r9) == true) goto L40;
        if ("Suc".equals(r9) == true) goto L43;
        if ("Dis".equals(r9) == true) goto L46;
        if ("Retry".equals(r9) == false) goto L102;
        r17 = r17 + 1;     // Catch: Throwable -> L55
        goto L102
    L46:
        r16 = r16 + 1;     // Catch: Throwable -> L55
        goto L102
    L43:
        r15 = r15 + 1;     // Catch: Throwable -> L55
        goto L102
    L40:
        r14 = r14 + 1;     // Catch: Throwable -> L55
        goto L102
    L37:
        r13 = r13 + 1;     // Catch: Throwable -> L55
        goto L102
    L34:
        r6 = 3;
        goto L35
    L50:
        r8.close();     // Catch: Throwable -> L55
        r110.close();     // Catch: Throwable -> L53
        r11 = null;
        r12 = null;
    L53:
        th = th;
        r12 = r110;
        r11 = null;
    L60:
        com.yy.hiidostatis.inner.util.log.c.c("ActLog", th.getMessage(), new Object[0]);     // Catch: Throwable -> L70
    L55:
        th = th;
        r12 = r110;
    L58:
        r11 = r8;
    L57:
        th = th;
    L59:
        th = th;
        goto L60
    L62:
        if (r11 != null) goto L112;
    L66:
        if (r12 == null) goto L84;
        r12.close();     // Catch: Throwable -> L64
    L64:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("ActLog", th.getMessage(), new Object[0]);
        goto L84
    L112:
        r11.close();     // Catch: Throwable -> L64
    L72:
        th = th;
        r7 = null;
        r11 = null;
        r13 = 0;
        r14 = 0;
        r15 = 0;
        r16 = 0;
        r17 = 0;
        goto L108
    }

    private static boolean t(Context r9) {
        if (g == true) goto L5;
        AtomicLong r0 = f;
        monitor-enter(r0);
    L34:
        th = move-exception;
        throw th;
    L9:
        if (g == false) goto L14;
        boolean r10 = g;     // Catch: Throwable -> L34
        monitor-exit(r0);     // Catch: Throwable -> L34
        return r10;
    L14:
        if (r9 != null) goto L18;
        monitor-exit(r0);     // Catch: Throwable -> L34
        return false;
    L18:
        if ((r9 instanceof Application) == false) goto L20;
        Context r2 = r9;
    L21:
        c = (Application) r2;     // Catch: Throwable -> L34
        a = String.format("%s/%s", new Object[]{r9.getCacheDir().getAbsolutePath(), d});     // Catch: Throwable -> L29
        long r3 = 0;
        File r11 = new File(a);     // Catch: Throwable -> L29
        if (r11.exists() == false) goto L27;
        b = true;     // Catch: Throwable -> L29
        File[] r12 = r11.listFiles();     // Catch: Throwable -> L29
        int r5 = r12.length;     // Catch: Throwable -> L29
        int r6 = 0;
    L25:
        if (r6 >= r5) goto L27;
        r3 = r3 + r12[r6].length();     // Catch: Throwable -> L29
        r6 = r6 + 1;     // Catch: Throwable -> L29
    L27:
        f.set(r3);     // Catch: Throwable -> L29
        g = true;     // Catch: Throwable -> L29
    L31:
        boolean r13 = g;     // Catch: Throwable -> L34
        monitor-exit(r0);     // Catch: Throwable -> L34
        return r13;
    L29:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("ActLog", th.getMessage(), new Object[0]);     // Catch: Throwable -> L34
        goto L31
    L20:
        r2 = r9.getApplicationContext();     // Catch: Throwable -> L34
        goto L21
    L5:
        return g;
    }

    private static boolean u(String r6, int r7) {
        if (n.b(n.k("yyyyMMdd", r6.substring(r6.lastIndexOf("_") + 1, r6.lastIndexOf(".")).substring(0, 8)).getTime(), System.currentTimeMillis()) > r7) goto L13;
        return false;
    L13:
        return true;
    L8:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "matchFileName excetion = %s", new Object[]{th});
        return false;
    }

    public static void v(h r0) {
        e = r0;
    }

    public static void w(boolean r0) {
        h = r0;
    }

    @Deprecated
    public static void x(String r0) {
    }

    public static void y(String r0) {
        m = r0;
    }

    private static boolean z() {
        if (b == true) goto L7;
        return true;
    L7:
        return A(a);
    }
}
