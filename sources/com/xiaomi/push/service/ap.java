package com.xiaomi.push.service;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class ap {
    private static long a;

    public static class a {
        int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        byte[] f687a;

        public a(byte[] r1, int r2) {
            this.f687a = r1;
            this.a = r2;
        }
    }

    public static class b {
        public long a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Bitmap f688a;

        public b(Bitmap r1, long r2) {
            this.f688a = r1;
            this.a = r2;
        }
    }

    private static int a(Context r3, InputStream r4) {
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(r4, null, r0);
        if (r0.outWidth != (-1)) goto L5;
    L14:
        com.xiaomi.channel.commonutils.logger.b.m189a("decode dimension failed for bitmap.");
        return 1;
    L5:
        if (r0.outHeight == (-1)) goto L14;
        int r5 = Math.round((r3.getResources().getDisplayMetrics().densityDpi / 160.0f) * 48.0f);
        int r6 = r0.outWidth;
        if (r6 <= r5) goto L13;
        int r1 = r0.outHeight;
        if (r1 <= r5) goto L13;
        return Math.min(r6 / r5, r1 / r5);
    L13:
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    public static Bitmap a(Context r3, String r4) {
        Uri r5 = Uri.parse(r4);
        ?? r0 = 0;
        r0 = 0;
        InputStream r1 = r3.getContentResolver().openInputStream(r5);     // Catch: Throwable -> L14 IOException -> L16
    L29:
        int r2 = a(r3, r1);     // Catch: Throwable -> L10 IOException -> L12
        InputStream r6 = r3.getContentResolver().openInputStream(r5);     // Catch: Throwable -> L10 IOException -> L12
        BitmapFactory.Options r7 = new BitmapFactory.Options();     // Catch: IOException -> L8 Throwable -> L21
        r7.inSampleSize = r2;     // Catch: IOException -> L8 Throwable -> L21
        Bitmap r8 = BitmapFactory.decodeStream(r6, null, r7);     // Catch: IOException -> L8 Throwable -> L21
        com.xiaomi.push.h.a(r6);
        com.xiaomi.push.h.a(r1);
        return r8;
    L8:
        e = e;
    L18:
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L21
        com.xiaomi.push.h.a(r6);
        com.xiaomi.push.h.a(r1);
        return null;
    L12:
        e = e;
        r6 = null;
    L10:
        th = th;
    L23:
        com.xiaomi.push.h.a(r0);
        com.xiaomi.push.h.a(r1);
        throw th;
    L21:
        th = th;
        r0 = r3;
    L16:
        e = e;
        r6 = null;
        r1 = null;
    L14:
        th = th;
        r1 = null;
        goto L23
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00f9: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:56:0x00f9 */
    private static a a(String r10, boolean r11) {
        Closeable r0 = null;
        HttpURLConnection r1 = (HttpURLConnection) new URL(r10).openConnection();     // Catch: Throwable -> L41 IOException -> L43 SocketTimeoutException -> L49
    L64:
        r1.setConnectTimeout(JosStatusCodes.RTN_CODE_COMMON_ERROR);     // Catch: Throwable -> L36 IOException -> L38 SocketTimeoutException -> L40
        r1.setReadTimeout(20000);     // Catch: Throwable -> L36 IOException -> L38 SocketTimeoutException -> L40
        r1.setRequestProperty("User-agent", "Mozilla/5.0 (Linux; U;) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/71.0.3578.141 Mobile Safari/537.36 XiaoMi/MiuiBrowser");     // Catch: Throwable -> L36 IOException -> L38 SocketTimeoutException -> L40
        r1.connect();     // Catch: Throwable -> L36 IOException -> L38 SocketTimeoutException -> L40
        int r2 = r1.getContentLength();     // Catch: Throwable -> L36 IOException -> L38 SocketTimeoutException -> L40
        if (r11 == false) goto L11;
        if (r2 <= 102400) goto L11;
        com.xiaomi.channel.commonutils.logger.b.m189a("Bitmap size is too big, max size is 102400  contentLen size is " + r2 + " from url " + r10);     // Catch: Throwable -> L36 IOException -> L38 SocketTimeoutException -> L40
        com.xiaomi.push.h.a(null);
        r1.disconnect();
        return null;
    L11:
        int r3 = r1.getResponseCode();     // Catch: Throwable -> L36 IOException -> L38 SocketTimeoutException -> L40
        if (r3 == 200) goto L16;
        com.xiaomi.channel.commonutils.logger.b.m189a("Invalid Http Response Code " + r3 + " received");     // Catch: Throwable -> L36 IOException -> L38 SocketTimeoutException -> L40
        com.xiaomi.push.h.a(null);
        r1.disconnect();
        return null;
    L16:
        InputStream r4 = r1.getInputStream();     // Catch: Throwable -> L36 IOException -> L38 SocketTimeoutException -> L40
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();     // Catch: IOException -> L34 SocketTimeoutException -> L61 Throwable -> L55
        if (r11 == false) goto L20;
        int r12 = 102400;
    L21:
        byte[] r6 = new byte[Segment.SHARE_MINIMUM];     // Catch: IOException -> L34 SocketTimeoutException -> L61 Throwable -> L55
    L22:
        if (r12 <= 0) goto L27;
        int r8 = r4.read(r6, 0, Segment.SHARE_MINIMUM);     // Catch: IOException -> L34 SocketTimeoutException -> L61 Throwable -> L55
        if (r8 == (-1)) goto L27;
        r12 = r12 - r8;     // Catch: IOException -> L34 SocketTimeoutException -> L61 Throwable -> L55
        r5.write(r6, 0, r8);     // Catch: IOException -> L34 SocketTimeoutException -> L61 Throwable -> L55
    L27:
        if (r12 > 0) goto L31;
        com.xiaomi.channel.commonutils.logger.b.m189a("length 102400 exhausted.");     // Catch: IOException -> L34 SocketTimeoutException -> L61 Throwable -> L55
        a r13 = new a(null, 102400);     // Catch: IOException -> L34 SocketTimeoutException -> L61 Throwable -> L55
        com.xiaomi.push.h.a(r4);
        r1.disconnect();
        return r13;
    L31:
        byte[] r14 = r5.toByteArray();     // Catch: IOException -> L34 SocketTimeoutException -> L61 Throwable -> L55
        a r7 = new a(r14, r14.length);     // Catch: IOException -> L34 SocketTimeoutException -> L61 Throwable -> L55
        com.xiaomi.push.h.a(r4);
        r1.disconnect();
        return r7;
    L20:
        r12 = 2048000;
    L34:
        e = e;
    L45:
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L55
        com.xiaomi.push.h.a(r4);
        if (r1 == null) goto L54;
    L48:
        r1.disconnect();
    L54:
        return null;
    L50:
        com.xiaomi.channel.commonutils.logger.b.d("Connect timeout to " + r10);     // Catch: Throwable -> L55
        com.xiaomi.push.h.a(r4);
        if (r1 == null) goto L54;
    L40:
        r4 = null;
    L38:
        e = e;
        r4 = null;
    L36:
        th = th;
    L57:
        com.xiaomi.push.h.a(r0);
        if (r1 == null) goto L60;
        r1.disconnect();
    L60:
        throw th;
    L55:
        th = th;
        r0 = r2;
    L49:
        r1 = null;
        r4 = null;
    L43:
        e = e;
        r1 = null;
        r4 = null;
    L41:
        th = th;
        r1 = null;
        goto L57
    }

    public static b a(Context r6, String r7, boolean r8) {
        ByteArrayInputStream r1 = null;
        b r0 = new b(null, 0);
        Bitmap r2 = b(r6, r7);
        if (r2 == null) goto L33;
        r0.f688a = r2;
        return r0;
    L33:
        a r3 = a(r7, r8);     // Catch: Throwable -> L24 Exception -> L26
        if (r3 != null) goto L10;
        com.xiaomi.push.h.a(null);
        return r0;
    L10:
        r0.a = r3.a;     // Catch: Throwable -> L24 Exception -> L26
        byte[] r4 = r3.f687a;     // Catch: Throwable -> L24 Exception -> L26
        if (r4 != null) goto L13;
    L22:
        a(r6, r3.f687a, r7);     // Catch: Throwable -> L24 Exception -> L26
    L28:
        com.xiaomi.push.h.a(r1);
        return r0;
    L13:
        if (r8 == false) goto L21;
        ByteArrayInputStream r9 = new ByteArrayInputStream(r4);     // Catch: Throwable -> L24 Exception -> L26
        int r5 = a(r6, r9);     // Catch: Throwable -> L17 Exception -> L19
        BitmapFactory.Options r10 = new BitmapFactory.Options();     // Catch: Throwable -> L17 Exception -> L19
        r10.inSampleSize = r5;     // Catch: Throwable -> L17 Exception -> L19
        r0.f688a = BitmapFactory.decodeByteArray(r4, 0, r4.length, r10);     // Catch: Throwable -> L17 Exception -> L19
        r1 = r9;
        goto L22
    L19:
        e = e;
        r1 = r9;
    L27:
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L24
    L17:
        th = th;
        r1 = r9;
    L30:
        com.xiaomi.push.h.a(r1);
        throw th;
    L21:
        r0.f688a = BitmapFactory.decodeByteArray(r4, 0, r4.length);     // Catch: Throwable -> L24 Exception -> L26
    L26:
        e = e;
    L24:
        th = th;
        goto L30
    }

    private static void a(Context r8) {
        File r0 = new File(r8.getCacheDir().getPath() + File.separator + "mipush_icon");
        if (r0.exists() == true) goto L6;
        return;
    L6:
        if (a != 0) goto L9;
        a = com.xiaomi.push.g.a(r0);
    L9:
        if (a <= 15728640) goto L29;
        File[] r9 = r0.listFiles();     // Catch: Exception -> L19
        int r1 = 0;
    L12:
        if (r1 >= r9.length) goto L21;
        if (r9[r1].isDirectory() == true) goto L18;
        if (Math.abs(System.currentTimeMillis() - r9[r1].lastModified()) <= 1209600) goto L18;
        r9[r1].delete();     // Catch: Exception -> L19
    L18:
        r1 = r1 + 1;
    L21:
        a = 0;
        return;
    L19:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        goto L21
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    private static void a(Context r5, byte[] r6, String r7) {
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
            if (r6 != 0) goto L8
            java.lang.String r5 = "cannot save small icon cause bitmap is null"
            com.xiaomi.channel.commonutils.logger.b.m189a(r5)
            return
        L8:
            a(r5)
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.io.File r2 = r5.getCacheDir()
            java.lang.String r2 = r2.getPath()
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r2 = "mipush_icon"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L37
            r0.mkdirs()
        L37:
            java.io.File r1 = new java.io.File
            java.lang.String r7 = com.xiaomi.push.ad.a(r7)
            r1.<init>(r0, r7)
            r7 = 0
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            if (r0 != 0) goto L4a
            r1.createNewFile()     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
        L4a:
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            java.io.BufferedOutputStream r3 = new java.io.BufferedOutputStream     // Catch: java.lang.Exception -> L64 java.lang.Throwable -> La9
            r3.<init>(r0)     // Catch: java.lang.Exception -> L64 java.lang.Throwable -> La9
            r3.write(r6)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r3.flush()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            com.xiaomi.push.h.a(r3)
            goto L71
        L5e:
            r5 = move-exception
            r7 = r3
            goto Laa
        L61:
            r6 = move-exception
            r7 = r3
            goto L6b
        L64:
            r6 = move-exception
            goto L6b
        L66:
            r5 = move-exception
            r0 = r7
            goto Laa
        L69:
            r6 = move-exception
            r0 = r7
        L6b:
            com.xiaomi.channel.commonutils.logger.b.a(r6)     // Catch: java.lang.Throwable -> La9
            com.xiaomi.push.h.a(r7)
        L71:
            com.xiaomi.push.h.a(r0)
            long r6 = com.xiaomi.push.service.ap.a
            r3 = 0
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 != 0) goto La8
            java.io.File r6 = new java.io.File
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.io.File r5 = r5.getCacheDir()
            java.lang.String r5 = r5.getPath()
            r7.append(r5)
            java.lang.String r5 = java.io.File.separator
            r7.append(r5)
            r7.append(r2)
            java.lang.String r5 = r7.toString()
            r6.<init>(r5)
            long r5 = com.xiaomi.push.g.a(r6)
            long r0 = r1.length()
            long r5 = r5 + r0
            com.xiaomi.push.service.ap.a = r5
        La8:
            return
        La9:
            r5 = move-exception
        Laa:
            com.xiaomi.push.h.a(r7)
            com.xiaomi.push.h.a(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.ap.a(android.content.Context, byte[], java.lang.String):void");
    }

    private static Bitmap b(Context r4, String r5) {
        File r0 = new File(r4.getCacheDir().getPath() + File.separator + "mipush_icon", com.xiaomi.push.ad.a(r5));
        FileInputStream r6 = null;
        Bitmap r7 = null;
        r6 = null;
        if (r0.exists() == true) goto L21;
        return null;
    L21:
        FileInputStream r8 = new FileInputStream(r0);     // Catch: Throwable -> L12 Exception -> L14
        r7 = BitmapFactory.decodeStream(r8);     // Catch: Throwable -> L8 Exception -> L10
        r0.setLastModified(System.currentTimeMillis());     // Catch: Throwable -> L8 Exception -> L10
        com.xiaomi.push.h.a(r8);
        return r7;
    L10:
        e = e;
        Bitmap r3 = r7;
        r6 = r8;
        Bitmap r9 = r3;
    L16:
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L12
        com.xiaomi.push.h.a(r6);
        return r9;
    L8:
        Throwable th = th;
    L19:
        com.xiaomi.push.h.a(r8);
        throw th;
    L14:
        e = e;
        r9 = null;
    L12:
        th = move-exception;
        FileInputStream r10 = r6;
        th = th;
        r8 = r10;
        goto L19
    }
}
