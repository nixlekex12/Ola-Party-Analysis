package com.huawei.hms.opendevice;

import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.IOUtils;
import com.huawei.secure.android.common.util.IOUtil;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s {
    public static String a(InputStream r3) throws IOException {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
    L3:
        int r1 = r3.read();
        if ((-1) == r1) goto L6;
        r0.write(r1);
        goto L3
    L6:
        String r2 = r0.toString("UTF-8");
        a(r3);
        IOUtil.closeSecure(r0);
        return r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public static String a(String r5) {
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
            java.lang.String r0 = "StreamUtil"
            java.io.File r1 = new java.io.File
            r1.<init>(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r2 = 0
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 java.io.FileNotFoundException -> L40
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 java.io.FileNotFoundException -> L40
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 java.io.FileNotFoundException -> L40
            java.lang.String r1 = "UTF-8"
            r3.<init>(r4, r1)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 java.io.FileNotFoundException -> L40
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.io.IOException -> L3a java.io.FileNotFoundException -> L41 java.lang.Throwable -> L4f
            r1.<init>(r3)     // Catch: java.io.IOException -> L3a java.io.FileNotFoundException -> L41 java.lang.Throwable -> L4f
        L1e:
            java.lang.String r2 = r1.readLine()     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32 java.io.FileNotFoundException -> L34
            if (r2 == 0) goto L28
            r5.append(r2)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32 java.io.FileNotFoundException -> L34
            goto L1e
        L28:
            com.huawei.hms.utils.IOUtils.closeQuietly(r3)
            com.huawei.hms.utils.IOUtils.closeQuietly(r1)
            goto L4a
        L2f:
            r5 = move-exception
            r2 = r1
            goto L50
        L32:
            r2 = r1
            goto L3a
        L34:
            r2 = r1
            goto L41
        L36:
            r5 = move-exception
            r3 = r2
            goto L50
        L39:
            r3 = r2
        L3a:
            java.lang.String r1 = "read value IOException."
        L3c:
            com.huawei.hms.support.log.HMSLog.e(r0, r1)     // Catch: java.lang.Throwable -> L4f
            goto L44
        L40:
            r3 = r2
        L41:
            java.lang.String r1 = "file not exist."
            goto L3c
        L44:
            com.huawei.hms.utils.IOUtils.closeQuietly(r3)
            com.huawei.hms.utils.IOUtils.closeQuietly(r2)
        L4a:
            java.lang.String r5 = r5.toString()
            return r5
        L4f:
            r5 = move-exception
        L50:
            com.huawei.hms.utils.IOUtils.closeQuietly(r3)
            com.huawei.hms.utils.IOUtils.closeQuietly(r2)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.opendevice.s.a(java.lang.String):java.lang.String");
    }

    public static void a(Closeable r1) {
        if (r1 == null) goto L9;
        r1.close();     // Catch: IOException -> L5
        return;
    L5:
        HMSLog.w("StreamUtil", "close IOException");
        return;
    }

    public static void a(File r2) throws IOException {
        if (r2.exists() == false) goto L6;
        return;
    L6:
        if (r2.getParentFile() != null) goto L8;
        HMSLog.e("StreamUtil", "parent file is null.");
        throw new IOException("parent file is null");
    L8:
        if (r2.getParentFile().exists() == true) goto L15;
        if (r2.getParentFile().mkdirs() == true) goto L15;
        HMSLog.e("StreamUtil", "make parent dirs failed.");
        throw new IOException("make parent dirs failed");
    L15:
        if (r2.createNewFile() == false) goto L17;
        return;
    L17:
        HMSLog.e("StreamUtil", "create file failed.");
        throw new IOException("create file failed");
    }

    public static void a(HttpURLConnection r1) {
        if (r1 == null) goto L9;
        r1.disconnect();     // Catch: Throwable -> L5
        return;
    L5:
        HMSLog.w("StreamUtil", "close HttpURLConnection Exception");
        return;
    }
}
