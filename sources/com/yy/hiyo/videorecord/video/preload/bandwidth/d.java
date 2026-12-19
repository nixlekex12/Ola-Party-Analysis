package com.yy.hiyo.videorecord.video.preload.bandwidth;

import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d {
    private static final Comparator<b> h = null;
    private static final Comparator<b> i = null;
    private final int a;
    private final List<b> b;
    private final b[] c;
    private int d;
    private int e;
    private int f;
    private int g;

    static /* synthetic */ class a {
    }

    private static class b {
        public int a;
        public int b;
        public long c;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }
    }

    static {
        h = new com.yy.hiyo.videorecord.video.preload.bandwidth.b();
        i = new c();
    }

    public d(int r1) {
        this.a = r1;
        this.c = new b[5];
        this.b = Collections.synchronizedList(new ArrayList());
        this.d = -1;
    }

    public static /* synthetic */ int a(b r0, b r1) {
        return f(r0, r1);
    }

    public static /* synthetic */ int b(b r0, b r1) {
        return e(r0, r1);
    }

    private void d() {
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
            java.util.List<com.yy.hiyo.videorecord.video.preload.bandwidth.d$b> r0 = r4.b
            monitor-enter(r0)
            int r1 = r4.d     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L14
            r2 = 1
            if (r1 == r2) goto L21
            java.util.List<com.yy.hiyo.videorecord.video.preload.bandwidth.d$b> r1 = r4.b     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L14
            java.util.Comparator<com.yy.hiyo.videorecord.video.preload.bandwidth.d$b> r3 = com.yy.hiyo.videorecord.video.preload.bandwidth.d.h     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L14
            java.util.Collections.sort(r1, r3)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L14
            r4.d = r2     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L14
            goto L21
        L12:
            r1 = move-exception
            goto L23
        L14:
            r1 = move-exception
            java.lang.String r2 = "SlidingPercentile"
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L12
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L12
            com.yy.base.logger.m.d(r2, r1, r3)     // Catch: java.lang.Throwable -> L12
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yy.hiyo.videorecord.video.preload.bandwidth.d.d():void");
    }

    private static /* synthetic */ int e(b r0, b r1) {
        return r0.a - r1.a;
    }

    private static /* synthetic */ int f(b r2, b r3) {
        return Float.compare(r2.c, r3.c);
    }

    public void c(int r5, long r6) {
        d();
        List<b> r0 = this.b;
        monitor-enter(r0);
        int r1 = this.g;     // Catch: Throwable -> L19
        if (r1 <= 0) goto L7;
        b[] r2 = this.c;     // Catch: Throwable -> L19
        int r3 = r1 - 1;     // Catch: Throwable -> L19
        this.g = r3;     // Catch: Throwable -> L19
        b r4 = r2[r3];     // Catch: Throwable -> L19
    L8:
        int r7 = this.e;     // Catch: Throwable -> L19
        this.e = r7 + 1;     // Catch: Throwable -> L19
        r4.a = r7;     // Catch: Throwable -> L19
        r4.b = r5;     // Catch: Throwable -> L19
        r4.c = r6;     // Catch: Throwable -> L19
        this.b.add(r4);     // Catch: Throwable -> L19
        this.f += r5;     // Catch: Throwable -> L19
    L9:
        int r8 = this.f;     // Catch: Throwable -> L19
        int r9 = this.a;     // Catch: Throwable -> L19
        if (r8 <= r9) goto L17;
        int r10 = r8 - r9;     // Catch: Throwable -> L19
        b r11 = this.b.get(0);     // Catch: Throwable -> L19
        int r12 = r11.b;     // Catch: Throwable -> L19
        if (r12 <= r10) goto L13;
        r11.b = r12 - r10;     // Catch: Throwable -> L19
        this.f -= r10;     // Catch: Throwable -> L19
        goto L9
    L13:
        this.f -= r12;     // Catch: Throwable -> L19
        this.b.remove(0);     // Catch: Throwable -> L19
        int r13 = this.g;     // Catch: Throwable -> L19
        if (r13 >= 5) goto L9;
        b[] r14 = this.c;     // Catch: Throwable -> L19
        this.g = r13 + 1;     // Catch: Throwable -> L19
        r14[r13] = r11;     // Catch: Throwable -> L19
        goto L9
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L7:
        r4 = new b(null);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }
}
