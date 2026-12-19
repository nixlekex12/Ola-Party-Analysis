package com.facebook.internal.instrument.anrreport;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.GraphResponse;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.instrument.j;
import com.facebook.internal.z0;
import com.facebook.w;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.g0;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final AtomicBoolean b = null;

    static {
        a = new e();
        b = new AtomicBoolean(false);
    }

    private e() {
    }

    public static /* synthetic */ void a(List r0, GraphResponse r1) {
        f(r0, r1);
    }

    public static /* synthetic */ int b(InstrumentData r0, InstrumentData r1) {
        return e(r0, r1);
    }

    @JvmStatic
    public static final synchronized void c() {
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
            java.lang.Class<com.facebook.internal.instrument.anrreport.e> r0 = com.facebook.internal.instrument.anrreport.e.class
            monitor-enter(r0)
            boolean r1 = com.facebook.internal.instrument.crashshield.a.d(r0)     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto Lb
            monitor-exit(r0)
            return
        Lb:
            java.util.concurrent.atomic.AtomicBoolean r1 = com.facebook.internal.instrument.anrreport.e.b     // Catch: java.lang.Throwable -> L24
            r2 = 1
            boolean r1 = r1.getAndSet(r2)     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L16
            monitor-exit(r0)
            return
        L16:
            boolean r1 = com.facebook.w.p()     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L1f
            d()     // Catch: java.lang.Throwable -> L24
        L1f:
            com.facebook.internal.instrument.anrreport.b.d()     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)
            return
        L24:
            r1 = move-exception
            com.facebook.internal.instrument.crashshield.a.b(r1, r0)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r0)
            return
        L2a:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.instrument.anrreport.e.c():void");
    }

    @JvmStatic
    @VisibleForTesting
    public static final void d() {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L26;
        return;
    L26:
    L23:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
        return;
    L6:
        if (z0.b0() == false) goto L8;
        return;
    L8:
        File[] r1 = j.l();     // Catch: Throwable -> L23
        ArrayList r2 = new ArrayList(r1.length);     // Catch: Throwable -> L23
        int r3 = r1.length;     // Catch: Throwable -> L23
        int r5 = 0;
    L9:
        if (r5 >= r3) goto L11;
        r2.add(InstrumentData.a.d(r1[r5]));     // Catch: Throwable -> L23
        r5 = r5 + 1;     // Catch: Throwable -> L23
        goto L9
    L11:
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L23
        Iterator r6 = r2.iterator();     // Catch: Throwable -> L23
    L13:
        if (r6.hasNext() == false) goto L17;
        Object r7 = r6.next();     // Catch: Throwable -> L23
        if (((InstrumentData) r7).f() == false) goto L13;
        r4.add(r7);     // Catch: Throwable -> L23
        goto L13
    L17:
        final List r8 = r.J0(r4, new c());     // Catch: Throwable -> L23
        JSONArray r9 = new JSONArray();     // Catch: Throwable -> L23
        Iterator<Integer> r10 = l.o(0, Math.min(r8.size(), 5)).iterator();     // Catch: Throwable -> L23
    L19:
        if (r10.hasNext() == false) goto L21;
        r9.put(r8.get(((g0) r10).nextInt()));     // Catch: Throwable -> L23
        goto L19
    L21:
        j r11 = j.a;     // Catch: Throwable -> L23
        j.s("anr_reports", r9, new d(r8));     // Catch: Throwable -> L23
    }

    private static final int e(InstrumentData r3, InstrumentData r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L10;
        return 0;
    L10:
        Intrinsics.checkNotNullExpressionValue(r4, "o2");     // Catch: Throwable -> L7
        return r3.b(r4);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
        return 0;
    }

    private static final void f(List r2, GraphResponse r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L26;
        return;
    L26:
        Intrinsics.checkNotNullParameter(r2, "$validReports");     // Catch: Throwable -> L20
        Intrinsics.checkNotNullParameter(r3, "response");     // Catch: Throwable -> L20
        if (r3.b() != null) goto L19;
        JSONObject r4 = r3.d();     // Catch: JSONException -> L23 Throwable -> L20
        if (r4 != null) goto L11;
        Boolean r5 = null;
    L13:
        if (Intrinsics.c(r5, Boolean.TRUE) == false) goto L28;
        Iterator r6 = r2.iterator();     // Catch: JSONException -> L23 Throwable -> L20
    L15:
        if (r6.hasNext() == false) goto L30;
        ((InstrumentData) r6.next()).a();     // Catch: JSONException -> L23 Throwable -> L20
        goto L15
    L30:
        return;
        goto L29
    L28:
        return;
    L11:
        r5 = Boolean.valueOf(r4.getBoolean("success"));     // Catch: JSONException -> L23 Throwable -> L20
        goto L13
    L19:
        return;
    L29:
        return;
    L20:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
    }
}
