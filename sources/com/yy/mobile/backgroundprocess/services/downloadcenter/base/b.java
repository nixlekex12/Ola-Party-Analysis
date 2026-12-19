package com.yy.mobile.backgroundprocess.services.downloadcenter.base;

import android.content.Context;
import android.os.Environment;
import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.hiyo.grace.Grace;
import com.hiyo.grace.Request;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.logger.m;
import com.yy.base.okhttp.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.s;
import com.yy.base.utils.w1;
import com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.error.UnzipError;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private static final String[] a = null;
    private static volatile Grace b;
    private static boolean c;
    private static long d;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.a(null);
        }
    }

    /* JADX INFO: renamed from: com.yy.mobile.backgroundprocess.services.downloadcenter.base.b$b, reason: collision with other inner class name */
    class C2654b extends Request.a<s1> {
        C2654b() {
        }
    }

    public static class c {
        private static final char[] a = null;
        private static final char[] b = null;

        static {
            a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
            b = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        }

        protected static char[] a(byte[] r7, char[] r8) {
            int r0 = r7.length;
            char[] r1 = new char[r0 << 1];
            int r2 = 0;
            int r3 = 0;
        L3:
            if (r2 >= r0) goto L5;
            int r4 = r3 + 1;
            byte r5 = r7[r2];
            r1[r3] = r8[(r5 & 240) >>> 4];
            r3 = r4 + 1;
            r1[r4] = r8[r5 & 15];
            r2 = r2 + 1;
            goto L3
        L5:
            return r1;
        }

        public static String b(byte[] r0, boolean r1) {
            if (r1 == false) goto L4;
            char[] r2 = a;
        L6:
            return c(r0, r2);
        L4:
            r2 = b;
            goto L6
        }

        protected static String c(byte[] r1, char[] r2) {
            return new String(a(r1, r2));
        }
    }

    static {
        a = new String[]{"'", "<", ">", "%", "\"\"", ",", ";", "||", "[", "]", ContainerUtils.FIELD_DELIMITER, "*", "/", HiAnalyticsConstant.REPORT_VAL_SEPARATOR, "\"", ":", "\\", "?", "【", "】"};
        b = null;
        c = false;
        d = -1;
    }

    public b() {
    }

    static /* synthetic */ Grace a(Grace r0) {
        b = r0;
        return r0;
    }

    public static void b(File r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isDirectory() == false) goto L6;
        s.f(new File(r2.getPath()));
    L6:
        r2.delete();
    }

    public static long c() {
        return Environment.getDataDirectory().getUsableSpace() / 1024;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.net.HttpURLConnection] */
    public static String d(String r9) {
        String r2 = null;
        if (r9 != 0) goto L63;
        return null;
    L63:
        r9 = (HttpURLConnection) new URL(r9).openConnection();     // Catch: Throwable -> L27 Exception -> L29
        r9.setRequestMethod("GET");     // Catch: Throwable -> L23 Exception -> L25
        r9.setConnectTimeout(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: Throwable -> L23 Exception -> L25
        r9.setReadTimeout(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: Throwable -> L23 Exception -> L25
        InputStream r4 = r9.getInputStream();     // Catch: Throwable -> L23 Exception -> L25
    L64:
        byte[] r6 = new byte[2500];     // Catch: Exception -> L21 Throwable -> L43
        int r5 = r4.read(r6, 0, 2500);     // Catch: Exception -> L21 Throwable -> L43
        if (r5 <= 0) goto L55;
        r2 = new String(r6, 0, r5);     // Catch: Exception -> L21 Throwable -> L43
    L55:
        r4.close();     // Catch: IOException -> L15
    L61:
        r9.disconnect();     // Catch: Exception -> L19
    L42:
        return r2;
    L19:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
    L15:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
    L21:
        e = e;
    L31:
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);     // Catch: Throwable -> L43
        if (r4 != null) goto L59;
    L37:
        if (r9 == 0) goto L42;
        r9.disconnect();     // Catch: Exception -> L40
    L40:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
        goto L42
    L59:
        r4.close();     // Catch: IOException -> L35
    L35:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
    L25:
        e = e;
        r4 = null;
    L23:
        th = move-exception;
        InputStream r7 = null;
        Throwable th = th;
    L44:
        if (r7 != null) goto L57;
    L49:
        if (r9 == 0) goto L73;
        r9.disconnect();     // Catch: Exception -> L52
        throw th;
    L52:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
        throw th;
    L73:
        throw th;
    L57:
        r7.close();     // Catch: IOException -> L47
    L47:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
        goto L49
    L43:
        th = th;
    L29:
        e = e;
        r9 = 0;
        r4 = null;
    L27:
        th = move-exception;
        r7 = null;
        th = th;
        r9 = 0;
        goto L44
    }

    public static File e(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r1 = r3.i("path");
        String r4 = r3.i("filename");
        if (p1.E(r1) == false) goto L8;
        return null;
    L8:
        if (p1.E(r4) == false) goto L11;
        return null;
    L11:
        return new File(r1, r4);
    }

    public static long f() {
        return Environment.getDataDirectory().getTotalSpace() / 1024;
    }

    public static long g(File r4) {
        return r4.getUsableSpace() / 1024;
    }

    public static boolean h() {
        long r0 = d;
        long r1 = SystemClock.elapsedRealtime();
        if (r0 != (-1)) goto L6;
    L4:
        c = i("https://www.google.com");
        d = r1;
    L9:
        return c;
    L6:
        if ((d + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) >= r1) goto L9;
        goto L4
    }

    @WorkerThread
    public static boolean i(String r5) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
            	at java.base/java.util.Objects.checkIndex(Unknown Source)
            	at java.base/java.util.ArrayList.get(Unknown Source)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            */
        /*
            boolean r0 = com.yy.base.utils.p1.E(r5)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            com.hiyo.grace.Grace r0 = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.b     // Catch: java.lang.Exception -> L72
            if (r0 != 0) goto L33
            java.lang.Class<com.yy.mobile.backgroundprocess.services.downloadcenter.base.b> r0 = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.class
            monitor-enter(r0)     // Catch: java.lang.Exception -> L72
            com.hiyo.grace.Grace r2 = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.b     // Catch: java.lang.Throwable -> L30
            if (r2 != 0) goto L2e
            com.hiyo.grace.Grace r2 = com.yy.base.okhttp.g.r()     // Catch: java.lang.Throwable -> L30
            com.hiyo.grace.Grace$a r2 = r2.R()     // Catch: java.lang.Throwable -> L30
            r3 = 10000(0x2710, double:4.9407E-320)
            com.hiyo.grace.Grace$a r2 = r2.y(r3)     // Catch: java.lang.Throwable -> L30
            r3 = 3
            r4 = 30000(0x7530, float:4.2039E-41)
            com.hiyo.grace.Grace$a r2 = r2.i(r3, r4)     // Catch: java.lang.Throwable -> L30
            com.hiyo.grace.Grace r2 = r2.f()     // Catch: java.lang.Throwable -> L30
            com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.b = r2     // Catch: java.lang.Throwable -> L30
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            goto L33
        L30:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            throw r5     // Catch: java.lang.Exception -> L72
        L33:
            com.yy.mobile.backgroundprocess.services.downloadcenter.base.b$a r0 = new com.yy.mobile.backgroundprocess.services.downloadcenter.base.b$a     // Catch: java.lang.Exception -> L72
            r0.<init>()     // Catch: java.lang.Exception -> L72
            r2 = 60000(0xea60, double:2.9644E-319)
            com.yy.base.taskexecutor.u.r(r0, r2)     // Catch: java.lang.Exception -> L72
            com.hiyo.grace.Grace r0 = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.b     // Catch: java.lang.Exception -> L72
            com.yy.mobile.backgroundprocess.services.downloadcenter.base.b$b r2 = new com.yy.mobile.backgroundprocess.services.downloadcenter.base.b$b     // Catch: java.lang.Exception -> L72
            r2.<init>()     // Catch: java.lang.Exception -> L72
            com.hiyo.grace.Request$a r2 = r2.get()     // Catch: java.lang.Exception -> L72
            com.hiyo.grace.Request$a r5 = r2.url(r5)     // Catch: java.lang.Exception -> L72
            com.hiyo.grace.Request r5 = r5.build()     // Catch: java.lang.Exception -> L72
            com.hiyo.grace.g r5 = r0.S(r5)     // Catch: java.lang.Exception -> L72
            com.hiyo.grace.r1 r5 = r5.execute()     // Catch: java.lang.Exception -> L72
            if (r5 == 0) goto L62
            boolean r0 = r5.h()     // Catch: java.lang.Exception -> L72
            if (r0 == 0) goto L62
            r1 = 1
        L62:
            if (r5 != 0) goto L66
            r5 = 0
            goto L6c
        L66:
            java.lang.Object r5 = r5.c()     // Catch: java.lang.Exception -> L72
            com.hiyo.grace.s1 r5 = (com.hiyo.grace.s1) r5     // Catch: java.lang.Exception -> L72
        L6c:
            if (r5 == 0) goto L78
            r5.close()     // Catch: java.lang.Exception -> L72
            goto L78
        L72:
            r5 = move-exception
            java.lang.String r0 = "DownloadUtil"
            com.yy.base.logger.m.e(r0, r5)
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.i(java.lang.String):boolean");
    }

    public static boolean j(Context r2) {
        return q1.l(r2).isScreenOn();
    L4:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
        return true;
    }

    public static String k(File r9) {
        FileInputStream r2 = null;
        if (r9 != null) goto L5;
        return null;
    L5:
        boolean r3 = true;
        if (r9.length() <= 64) goto L8;
        int r4 = 64;
    L9:
        byte[] r5 = new byte[r4];
        FileInputStream r7 = new FileInputStream(r9);     // Catch: Throwable -> L19 Exception -> L26
        r7.read(r5, 0, r4);     // Catch: Throwable -> L16 Exception -> L18
        r7.close();     // Catch: IOException -> L14
    L33:
        if (r3 == true) goto L35;
        return null;
    L35:
        return c.b(r5, false);
    L14:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
        goto L33
    L16:
        th = th;
        r2 = r7;
    L20:
        if (r2 != null) goto L41;
    L25:
        throw th;
    L41:
        r2.close();     // Catch: IOException -> L23
    L23:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
    L27:
        if (r7 != null) goto L39;
    L32:
        r3 = false;
        goto L33
    L39:
        r7.close();     // Catch: IOException -> L30
    L30:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
        goto L32
    L26:
        r7 = null;
    L19:
        th = th;
        goto L20
    L8:
        r4 = (int) r9.length();
        goto L9
    }

    public static String l(File r11) {
        RandomAccessFile r2 = null;
        if (r11 == null) goto L37;
        long r5 = 0;
        if (r11.length() <= 0) goto L37;
        boolean r3 = true;
        long r7 = r11.length();
        long r9 = r7 - 64;
        if (r9 <= 0) goto L10;
        r5 = r9;
    L10:
        int r4 = (int) (r7 - r5);
        byte[] r8 = new byte[r4];
        RandomAccessFile r10 = new RandomAccessFile(r11, "r");     // Catch: Throwable -> L20 Exception -> L27
        r10.seek(r5);     // Catch: Throwable -> L17 Exception -> L19
        r10.read(r8, 0, r4);     // Catch: Throwable -> L17 Exception -> L19
        r10.close();     // Catch: IOException -> L15
    L34:
        if (r3 == false) goto L37;
        return c.b(r8, false);
    L15:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
        goto L34
    L17:
        th = th;
        r2 = r10;
    L21:
        if (r2 != null) goto L42;
    L26:
        throw th;
    L42:
        r2.close();     // Catch: IOException -> L24
    L24:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
    L28:
        if (r10 != null) goto L40;
    L33:
        r3 = false;
        goto L34
    L40:
        r10.close();     // Catch: IOException -> L31
    L31:
        e = move-exception;
        m.d("DownloadUtil", " error ignore: " + e.getMessage(), new Object[0]);
        goto L33
    L27:
        r10 = null;
    L20:
        th = th;
    L37:
        return null;
    }

    public static void m(String r5, String r6) throws UnzipError {
        if (p1.E(r5) == true) goto L37;
        if (p1.E(r6) == true) goto L37;
        File r0 = new File(r5);
        if (r0.exists() == false) goto L35;
        if (p1.m(r6, r5) == false) goto L15;
        File r1 = new File(r0.getParent(), r0.getName() + ".zip");
        if (r0.renameTo(r1) == false) goto L14;
    L16:
        File r7 = new File(r6);
        if (r7.exists() == true) goto L19;
        r7.mkdirs();
    L38:
        w1.N(r1, 0);     // Catch: Exception -> L28
        w1.J0(r1.getPath(), r7.getPath());     // Catch: Exception -> L28
        return;
    L28:
        e = move-exception;
        b(r7);
        if (r1 == r0) goto L32;
        r1.renameTo(r0);
    L32:
        m.d("DownloadUtil", "DynamicLoad, unzip so error: " + e.toString(), new Object[0]);
        throw new UnzipError(null, e, 103, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    L19:
        if (r7.isFile() == false) goto L22;
        r7.delete();
        r7.mkdir();
        goto L38
    L22:
        if (r7.isDirectory() == false) goto L38;
        s.f(new File(r7.getPath()));
        goto L38
    L14:
        throw new UnzipError("renameTo error:" + r0.getPath() + " realFileToUnZip:" + r1.getPath(), -16, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    L15:
        r1 = r0;
        goto L16
    L35:
        throw new UnzipError("file to unzip " + r0.getPath() + "not existed", -6, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    L37:
        throw new UnzipError("filePath empty", -6, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    }
}
