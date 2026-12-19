package com.bykv.vk.openvk.preload.a;

import java.io.EOFException;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    private static final com.bykv.vk.openvk.preload.a.c.a<?> r = null;
    final List<u> a;
    final com.bykv.vk.openvk.preload.a.b.d b;
    final e c;
    final Map<Type, h<?>> d;
    final boolean e;
    final boolean f;
    final boolean g;
    final boolean h;
    final boolean i;
    public final boolean j;
    final boolean k;
    final String l;
    final int m;
    final int n;
    final s o;
    final List<u> p;
    final List<u> q;
    private final ThreadLocal<Map<com.bykv.vk.openvk.preload.a.c.a<?>, a<?>>> s;
    private final Map<com.bykv.vk.openvk.preload.a.c.a<?>, t<?>> t;
    private final com.bykv.vk.openvk.preload.a.b.c u;
    private final com.bykv.vk.openvk.preload.a.b.a.d v;

    static class a<T> extends t<T> {
        t<T> a;

        a() {
        }

        @Override // com.bykv.vk.openvk.preload.a.t
        public final T a(com.bykv.vk.openvk.preload.a.d.a r2) throws IOException {
            t<T> r0 = this.a;
            if (r0 == null) goto L7;
            return r0.a(r2);
        L7:
            throw new IllegalStateException();
        }

        @Override // com.bykv.vk.openvk.preload.a.t
        public final void a(com.bykv.vk.openvk.preload.a.d.c r2, T r3) throws IOException {
            t<T> r0 = this.a;
            if (r0 == null) goto L7;
            r0.a(r2, r3);
            return;
        L7:
            throw new IllegalStateException();
        }
    }

    static {
        r = com.bykv.vk.openvk.preload.a.c.a.a(Object.class);
    }

    public f() {
        this(com.bykv.vk.openvk.preload.a.b.d.a, d.a, Collections.emptyMap(), false, false, false, true, false, false, false, s.a, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    public f(com.bykv.vk.openvk.preload.a.b.d r12, e r13, Map<Type, h<?>> r14, boolean r15, boolean r16, boolean r17, boolean r18, boolean r19, boolean r20, boolean r21, s r22, String r23, int r24, int r25, List<u> r26, List<u> r27, List<u> r28) {
        this.s = new ThreadLocal();
        this.t = new ConcurrentHashMap();
        this.b = r12;
        this.c = r13;
        this.d = r14;
        com.bykv.vk.openvk.preload.a.b.c r7 = new com.bykv.vk.openvk.preload.a.b.c(r14);
        this.u = r7;
        this.e = r15;
        this.f = r16;
        this.g = r17;
        this.h = r18;
        this.i = r19;
        this.j = r20;
        this.k = r21;
        this.o = r22;
        this.l = r23;
        this.m = r24;
        this.n = r25;
        this.p = r26;
        this.q = r27;
        ArrayList r3 = new ArrayList();
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.Y);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.h.a);
        r3.add(r12);
        r3.addAll(r28);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.D);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.m);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.g);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.i);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.k);
        if (r22 != s.a) goto L5;
        final t<Number> r6 = com.bykv.vk.openvk.preload.a.b.a.n.t;
    L6:
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.a(Long.TYPE, Long.class, r6));
        Class r8 = Double.TYPE;
        if (r21 == false) goto L9;
        t<Number> r10 = com.bykv.vk.openvk.preload.a.b.a.n.v;
    L10:
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.a(r8, Double.class, r10));
        Class r9 = Float.TYPE;
        if (r21 == false) goto L13;
        t<Number> r5 = com.bykv.vk.openvk.preload.a.b.a.n.u;
    L14:
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.a(r9, Float.class, r5));
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.x);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.o);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.q);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.a(AtomicLong.class, new AnonymousClass4(r6).a()));
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.a(AtomicLongArray.class, new AnonymousClass5(r6).a()));
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.s);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.z);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.F);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.H);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.a(BigDecimal.class, com.bykv.vk.openvk.preload.a.b.a.n.B));
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.a(BigInteger.class, com.bykv.vk.openvk.preload.a.b.a.n.C));
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.f836J);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.L);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.P);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.R);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.W);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.N);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.d);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.c.a);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.U);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.k.a);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.j.a);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.S);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.a.a);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.b);
        r3.add(new com.bykv.vk.openvk.preload.a.b.a.b(r7));
        r3.add(new com.bykv.vk.openvk.preload.a.b.a.g(r7, r16));
        com.bykv.vk.openvk.preload.a.b.a.d r4 = new com.bykv.vk.openvk.preload.a.b.a.d(r7);
        this.v = r4;
        r3.add(r4);
        r3.add(com.bykv.vk.openvk.preload.a.b.a.n.Z);
        r3.add(new com.bykv.vk.openvk.preload.a.b.a.i(r7, r13, r12, r4));
        this.a = Collections.unmodifiableList(r3);
        return;
    L13:
        r5 = new AnonymousClass2(this);
        goto L14
    L9:
        r10 = new AnonymousClass1(this);
        goto L10
    L5:
        r6 = new AnonymousClass3();
        goto L6
    }

    private com.bykv.vk.openvk.preload.a.d.c a(Writer r2) throws IOException {
        if (this.g == false) goto L5;
        r2.write(")]}'\n");
    L5:
        com.bykv.vk.openvk.preload.a.d.c r0 = new com.bykv.vk.openvk.preload.a.d.c(r2);
        if (this.i == false) goto L8;
        r0.c("  ");
    L8:
        r0.e = this.e;
        return r0;
    }

    private String a(k r2) {
        StringWriter r0 = new StringWriter();
        a(r2, r0);
        return r0.toString();
    }

    private String a(Object r2, Type r3) {
        StringWriter r0 = new StringWriter();
        a(r2, r3, r0);
        return r0.toString();
    }

    static void a(double r2) {
        if (Double.isNaN(r2) == true) goto L8;
        if (Double.isInfinite(r2) == true) goto L8;
        return;
    L8:
        throw new IllegalArgumentException(r2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    private void a(k r7, com.bykv.vk.openvk.preload.a.d.c r8) throws l {
        boolean r0 = r8.c;
        r8.c = true;
        boolean r1 = r8.d;
        r8.d = this.h;
        boolean r2 = r8.e;
        r8.e = this.e;
        com.bykv.vk.openvk.preload.a.b.k.a(r7, r8);     // Catch: Throwable -> L6 AssertionError -> L8 IOException -> L11
        r8.c = r0;
        r8.d = r1;
        r8.e = r2;
        return;
    L6:
        th = move-exception;
        r8.c = r0;
        r8.d = r1;
        r8.e = r2;
        throw th;
    L11:
        e = move-exception;
        throw new l(e);     // Catch: Throwable -> L6
    L8:
        e = move-exception;
        AssertionError r3 = new AssertionError("AssertionError (GSON pangle-v3200): " + e.getMessage());     // Catch: Throwable -> L6
        r3.initCause(e);     // Catch: Throwable -> L6
        throw r3;     // Catch: Throwable -> L6
    }

    private void a(k r1, Appendable r2) throws l {
        a(r1, a(com.bykv.vk.openvk.preload.a.b.k.a(r2)));     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new l(e);
    }

    public static void a(Object r0, com.bykv.vk.openvk.preload.a.d.a r1) {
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
            if (r0 == 0) goto L21
            com.bykv.vk.openvk.preload.a.d.b r0 = r1.f()     // Catch: java.io.IOException -> L13 com.bykv.vk.openvk.preload.a.d.d -> L1a
            com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.j     // Catch: java.io.IOException -> L13 com.bykv.vk.openvk.preload.a.d.d -> L1a
            if (r0 != r1) goto Lb
            goto L21
        Lb:
            com.bykv.vk.openvk.preload.a.l r0 = new com.bykv.vk.openvk.preload.a.l     // Catch: java.io.IOException -> L13 com.bykv.vk.openvk.preload.a.d.d -> L1a
            java.lang.String r1 = "JSON document was not fully consumed."
            r0.<init>(r1)     // Catch: java.io.IOException -> L13 com.bykv.vk.openvk.preload.a.d.d -> L1a
            throw r0     // Catch: java.io.IOException -> L13 com.bykv.vk.openvk.preload.a.d.d -> L1a
        L13:
            r0 = move-exception
            com.bykv.vk.openvk.preload.a.l r1 = new com.bykv.vk.openvk.preload.a.l
            r1.<init>(r0)
            throw r1
        L1a:
            r0 = move-exception
            com.bykv.vk.openvk.preload.a.r r1 = new com.bykv.vk.openvk.preload.a.r
            r1.<init>(r0)
            throw r1
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.f.a(java.lang.Object, com.bykv.vk.openvk.preload.a.d.a):void");
    }

    private void a(Object r6, Type r7, com.bykv.vk.openvk.preload.a.d.c r8) throws l {
        t r9 = a(com.bykv.vk.openvk.preload.a.c.a.a(r7));
        boolean r0 = r8.c;
        r8.c = true;
        boolean r1 = r8.d;
        r8.d = this.h;
        boolean r2 = r8.e;
        r8.e = this.e;
        r9.a(r8, r6);     // Catch: Throwable -> L6 AssertionError -> L8 IOException -> L11
        r8.c = r0;
        r8.d = r1;
        r8.e = r2;
        return;
    L6:
        th = move-exception;
        r8.c = r0;
        r8.d = r1;
        r8.e = r2;
        throw th;
    L11:
        e = move-exception;
        throw new l(e);     // Catch: Throwable -> L6
    L8:
        e = move-exception;
        AssertionError r10 = new AssertionError("AssertionError (GSON pangle-v3200): " + e.getMessage());     // Catch: Throwable -> L6
        r10.initCause(e);     // Catch: Throwable -> L6
        throw r10;     // Catch: Throwable -> L6
    }

    private void a(Object r1, Type r2, Appendable r3) throws l {
        a(r1, r2, a(com.bykv.vk.openvk.preload.a.b.k.a(r3)));     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new l(e);
    }

    public final <T> t<T> a(com.bykv.vk.openvk.preload.a.c.a<T> r6) {
        Map<com.bykv.vk.openvk.preload.a.c.a<?>, t<?>> r0 = this.t;
        if (r6 != null) goto L5;
        Object r1 = r;
    L6:
        t<T> r2 = (t) r0.get(r1);
        if (r2 == null) goto L9;
        return r2;
    L9:
        Map<com.bykv.vk.openvk.preload.a.c.a<?>, a<?>> r3 = this.s.get();
        boolean r4 = false;
        if (r3 != null) goto L12;
        r3 = new HashMap();
        this.s.set(r3);
        r4 = true;
    L12:
        a<?> r5 = r3.get(r6);
        if (r5 == null) goto L36;
        return r5;
    L36:
        a<?> r7 = new a();     // Catch: Throwable -> L31
        r3.put(r6, r7);     // Catch: Throwable -> L31
        Iterator<u> r8 = this.a.iterator();     // Catch: Throwable -> L31
    L17:
        if (r8.hasNext() == false) goto L30;
        t<T> r9 = r8.next().a(this, r6);     // Catch: Throwable -> L31
        if (r9 == null) goto L17;
        if (r7.a != null) goto L28;
        r7.a = r9;     // Catch: Throwable -> L31
        this.t.put(r6, r9);     // Catch: Throwable -> L31
        r3.remove(r6);
        if (r4 == false) goto L26;
        this.s.remove();
    L26:
        return r9;
    L28:
        throw new AssertionError();     // Catch: Throwable -> L31
    L30:
        throw new IllegalArgumentException("GSON (pangle-v3200) cannot handle ".concat(String.valueOf(r6)));     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        r3.remove(r6);
        if (r4 == false) goto L35;
        this.s.remove();
    L35:
        throw th;
    L5:
        r1 = r6;
        goto L6
    }

    public final <T> t<T> a(u r4, com.bykv.vk.openvk.preload.a.c.a<T> r5) {
        if (this.a.contains(r4) == true) goto L5;
        r4 = this.v;
    L5:
        boolean r0 = false;
        Iterator<u> r1 = this.a.iterator();
    L7:
        if (r1.hasNext() == false) goto L16;
        u r2 = r1.next();
        if (r0 == false) goto L10;
        t<T> r3 = r2.a(this, r5);
        if (r3 == null) goto L7;
        return r3;
    L10:
        if (r2 != r4) goto L7;
        r0 = true;
        goto L7
    L16:
        throw new IllegalArgumentException("GSON cannot serialize ".concat(String.valueOf(r5)));
    }

    public final <T> t<T> a(Class<T> r1) {
        return a(com.bykv.vk.openvk.preload.a.c.a.a(r1));
    }

    public final <T> T a(com.bykv.vk.openvk.preload.a.d.a r5, Type r6) throws l, r {
        boolean r0 = r5.a;
        boolean r1 = true;
        r5.a = true;
        r5.f();     // Catch: Throwable -> L6 AssertionError -> L8 IOException -> L11 IllegalStateException -> L14 EOFException -> L17
        r1 = false;
        T r7 = a(com.bykv.vk.openvk.preload.a.c.a.a(r6)).a(r5);     // Catch: Throwable -> L6 AssertionError -> L8 IOException -> L11 IllegalStateException -> L14 EOFException -> L17
        r5.a = r0;
        return r7;
    L6:
        th = move-exception;
        r5.a = r0;
        throw th;
    L17:
        e = move-exception;
        if (r1 == false) goto L22;
        r5.a = r0;
        return null;
    L22:
        throw new r(e);     // Catch: Throwable -> L6
    L8:
        e = move-exception;
        AssertionError r2 = new AssertionError("AssertionError (GSON pangle-v3200): " + e.getMessage());     // Catch: Throwable -> L6
        r2.initCause(e);     // Catch: Throwable -> L6
        throw r2;     // Catch: Throwable -> L6
    L11:
        e = move-exception;
        throw new r(e);     // Catch: Throwable -> L6
    L14:
        e = move-exception;
        throw new r(e);     // Catch: Throwable -> L6
    }

    public final String a(Object r2) {
        if (r2 != null) goto L6;
        return a(m.a);
    L6:
        return a(r2, r2.getClass());
    }

    public final String toString() {
        return "{serializeNulls:" + this.e + ",factories:" + this.a + ",instanceCreators:" + this.u + "}";
    }
}
