package com.yy.hiidostatis.message.sender;

import android.content.Context;
import com.yy.hiidostatis.inner.util.l;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class a implements com.yy.hiidostatis.message.a {
    private long a;
    private boolean b;
    private String c;
    private String d;
    private Context e;

    /* JADX INFO: renamed from: com.yy.hiidostatis.message.sender.a$a, reason: collision with other inner class name */
    class RunnableC1026a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ a d;

        RunnableC1026a(a r1, Context r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            File r1 = new File(String.format(Locale.CHINA, "%s/%s_%s.appinfo", new Object[]{a.d(this.d, this.a), this.b, this.c}));
            if (r1.exists() == false) goto L10;
            return;
        L10:
            a.e(this.d);     // Catch: IOException -> L7
            r1.createNewFile();     // Catch: IOException -> L7
            return;
        L7:
            e = move-exception;
            e.printStackTrace();
        }
    }

    class b implements FilenameFilter {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File r1, String r2) {
            return r2.endsWith(".appinfo");
        }
    }

    public a(Context r1) {
        this.e = r1;
    }

    static /* synthetic */ String d(a r0, Context r1) {
        return r0.g(r1);
    }

    static /* synthetic */ void e(a r0) {
        r0.f();
    }

    private void f() {
        File r0 = new File(g(this.e));     // Catch: Exception -> L10
        r0.mkdirs();     // Catch: Exception -> L10
        File[] r1 = r0.listFiles(h());     // Catch: Exception -> L10
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.length <= 0) goto L17;
        int r2 = r1.length;     // Catch: Exception -> L10
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L18;
        r1[r3].delete();     // Catch: Exception -> L10
        r3 = r3 + 1;
        goto L7
    L18:
        return;
    L17:
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
    }

    private String g(Context r4) {
        return String.format(Locale.CHINA, "%s/hiido", new Object[]{r4.getFilesDir().getAbsolutePath()});
    }

    private FilenameFilter h() {
        return new b(this);
    }

    private synchronized void i() {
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
            this = this;
            monitor-enter(r7)
            long r0 = r7.a     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L18
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            long r4 = r7.a     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            long r0 = r0 - r4
            r4 = 3000(0xbb8, double:1.482E-320)
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 >= 0) goto L18
            monitor-exit(r7)
            return
        L18:
            long r0 = r7.a     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r4 = 1
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 <= 0) goto L21
            r7.b = r4     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
        L21:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r7.a = r0     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            android.content.Context r1 = r7.e     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.lang.String r1 = r7.g(r1)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.io.FilenameFilter r1 = r7.h()     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.lang.String[] r0 = r0.list(r1)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            if (r0 == 0) goto L6a
            int r1 = r0.length     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            if (r1 <= 0) goto L6a
            r1 = 0
            r2 = r0[r1]     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.lang.String r3 = "_"
            int r2 = r2.indexOf(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            if (r2 <= 0) goto L6a
            r3 = r0[r1]     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.lang.String r3 = r3.substring(r1, r2)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            int r2 = r2 + r4
            int r1 = r0.length()     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            int r1 = r1 + (-8)
            java.lang.String r0 = r0.substring(r2, r1)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r7.c = r3     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r7.d = r0     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r7.b = r4     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            goto L6a
        L64:
            r0 = move-exception
            goto L6c
        L66:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L64
        L6a:
            monitor-exit(r7)
            return
        L6c:
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yy.hiidostatis.message.sender.a.i():void");
    }

    private void j(Context r3, String r4, String r5) {
        l.d().a(new RunnableC1026a(this, r3, r4, r5));
    }

    @Override // com.yy.hiidostatis.message.a
    public synchronized void a(com.yy.hiidostatis.provider.b r3) {
        monitor-enter(this);
        this.b = true;     // Catch: Throwable -> L11
        if (r3.c().equals(this.c) == true) goto L7;
    L8:
        this.c = r3.c();     // Catch: Throwable -> L11
        this.d = r3.n();     // Catch: Throwable -> L11
        j(r3.d(), this.c, this.d);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L7:
        if (r3.n().equals(this.d) == true) goto L9;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiidostatis.message.a
    public String b() {
        if (this.b == true) goto L6;
        i();
    L6:
        return this.c;
    }

    @Override // com.yy.hiidostatis.message.a
    public String c() {
        if (this.b == true) goto L6;
        i();
    L6:
        return this.d;
    }
}
