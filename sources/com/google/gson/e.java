package com.google.gson;

import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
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

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    private static final com.google.gson.reflect.a<?> v = null;
    private final ThreadLocal<Map<com.google.gson.reflect.a<?>, f<?>>> a;
    private final Map<com.google.gson.reflect.a<?>, r<?>> b;
    private final com.google.gson.internal.b c;
    private final com.google.gson.internal.bind.d d;
    final List<s> e;
    final com.google.gson.internal.c f;
    final com.google.gson.d g;
    final Map<Type, g<?>> h;
    final boolean i;
    final boolean j;
    final boolean k;
    final boolean l;
    final boolean m;
    final boolean n;
    final boolean o;
    final String p;
    final int q;
    final int r;
    final LongSerializationPolicy s;
    final List<s> t;
    final List<s> u;

    class a extends r<Number> {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        public Double a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            return Double.valueOf(r3.s());
        }

        public void b(com.google.gson.stream.b r3, Number r4) throws IOException {
            if (r4 != null) goto L5;
            r3.p();
            return;
        L5:
            e.d(r4.doubleValue());
            r3.W(r4);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Number read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Number r2) throws IOException {
            b(r1, r2);
        }
    }

    class b extends r<Number> {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        public Float a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            return Float.valueOf((float) r3.s());
        }

        public void b(com.google.gson.stream.b r3, Number r4) throws IOException {
            if (r4 != null) goto L5;
            r3.p();
            return;
        L5:
            e.d(r4.floatValue());
            r3.W(r4);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Number read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Number r2) throws IOException {
            b(r1, r2);
        }
    }

    class c extends r<Number> {
        c() {
        }

        public Number a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            return Long.valueOf(r3.v());
        }

        public void b(com.google.gson.stream.b r1, Number r2) throws IOException {
            if (r2 != null) goto L5;
            r1.p();
            return;
        L5:
            r1.a0(r2.toString());
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Number read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Number r2) throws IOException {
            b(r1, r2);
        }
    }

    class d extends r<AtomicLong> {
        final /* synthetic */ r a;

        d(r r1) {
            this.a = r1;
        }

        public AtomicLong a(com.google.gson.stream.a r4) throws IOException {
            return new AtomicLong(((Number) this.a.read(r4)).longValue());
        }

        public void b(com.google.gson.stream.b r4, AtomicLong r5) throws IOException {
            this.a.write(r4, Long.valueOf(r5.get()));
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ AtomicLong read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, AtomicLong r2) throws IOException {
            b(r1, r2);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.e$e, reason: collision with other inner class name */
    class C0381e extends r<AtomicLongArray> {
        final /* synthetic */ r a;

        C0381e(r r1) {
            this.a = r1;
        }

        public AtomicLongArray a(com.google.gson.stream.a r6) throws IOException {
            ArrayList r0 = new ArrayList();
            r6.a();
        L4:
            if (r6.j() == false) goto L6;
            r0.add(Long.valueOf(((Number) this.a.read(r6)).longValue()));
            goto L4
        L6:
            r6.g();
            int r7 = r0.size();
            AtomicLongArray r1 = new AtomicLongArray(r7);
            int r2 = 0;
        L7:
            if (r2 >= r7) goto L9;
            r1.set(r2, ((Long) r0.get(r2)).longValue());
            r2 = r2 + 1;
            goto L7
        L9:
            return r1;
        }

        public void b(com.google.gson.stream.b r6, AtomicLongArray r7) throws IOException {
            r6.c();
            int r0 = r7.length();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            this.a.write(r6, Long.valueOf(r7.get(r1)));
            r1 = r1 + 1;
            goto L3
        L5:
            r6.g();
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ AtomicLongArray read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, AtomicLongArray r2) throws IOException {
            b(r1, r2);
        }
    }

    static class f<T> extends r<T> {
        private r<T> a;

        f() {
        }

        public void a(r<T> r2) {
            if (this.a != null) goto L7;
            this.a = r2;
            return;
        L7:
            throw new AssertionError();
        }

        @Override // com.google.gson.r
        public T read(com.google.gson.stream.a r2) throws IOException {
            r<T> r0 = this.a;
            if (r0 == null) goto L7;
            return r0.read(r2);
        L7:
            throw new IllegalStateException();
        }

        @Override // com.google.gson.r
        public void write(com.google.gson.stream.b r2, T r3) throws IOException {
            r<T> r0 = this.a;
            if (r0 == null) goto L7;
            r0.write(r2, r3);
            return;
        L7:
            throw new IllegalStateException();
        }
    }

    static {
        v = com.google.gson.reflect.a.get(Object.class);
    }

    public e() {
        this(com.google.gson.internal.c.h, FieldNamingPolicy.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, LongSerializationPolicy.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    e(com.google.gson.internal.c r12, com.google.gson.d r13, Map<Type, g<?>> r14, boolean r15, boolean r16, boolean r17, boolean r18, boolean r19, boolean r20, boolean r21, LongSerializationPolicy r22, String r23, int r24, int r25, List<s> r26, List<s> r27, List<s> r28) {
        this.a = new ThreadLocal();
        this.b = new ConcurrentHashMap();
        this.f = r12;
        this.g = r13;
        this.h = r14;
        com.google.gson.internal.b r6 = new com.google.gson.internal.b(r14);
        this.c = r6;
        this.i = r15;
        this.j = r16;
        this.k = r17;
        this.l = r18;
        this.m = r19;
        this.n = r20;
        this.o = r21;
        this.s = r22;
        this.p = r23;
        this.q = r24;
        this.r = r25;
        this.t = r26;
        this.u = r27;
        ArrayList r7 = new ArrayList();
        r7.add(com.google.gson.internal.bind.n.Y);
        r7.add(com.google.gson.internal.bind.h.b);
        r7.add(r12);
        r7.addAll(r28);
        r7.add(com.google.gson.internal.bind.n.D);
        r7.add(com.google.gson.internal.bind.n.m);
        r7.add(com.google.gson.internal.bind.n.g);
        r7.add(com.google.gson.internal.bind.n.i);
        r7.add(com.google.gson.internal.bind.n.k);
        r<Number> r3 = q(r22);
        r7.add(com.google.gson.internal.bind.n.c(Long.TYPE, Long.class, r3));
        r7.add(com.google.gson.internal.bind.n.c(Double.TYPE, Double.class, e(r21)));
        r7.add(com.google.gson.internal.bind.n.c(Float.TYPE, Float.class, f(r21)));
        r7.add(com.google.gson.internal.bind.n.x);
        r7.add(com.google.gson.internal.bind.n.o);
        r7.add(com.google.gson.internal.bind.n.q);
        r7.add(com.google.gson.internal.bind.n.b(AtomicLong.class, b(r3)));
        r7.add(com.google.gson.internal.bind.n.b(AtomicLongArray.class, c(r3)));
        r7.add(com.google.gson.internal.bind.n.s);
        r7.add(com.google.gson.internal.bind.n.z);
        r7.add(com.google.gson.internal.bind.n.F);
        r7.add(com.google.gson.internal.bind.n.H);
        r7.add(com.google.gson.internal.bind.n.b(BigDecimal.class, com.google.gson.internal.bind.n.B));
        r7.add(com.google.gson.internal.bind.n.b(BigInteger.class, com.google.gson.internal.bind.n.C));
        r7.add(com.google.gson.internal.bind.n.f841J);
        r7.add(com.google.gson.internal.bind.n.L);
        r7.add(com.google.gson.internal.bind.n.P);
        r7.add(com.google.gson.internal.bind.n.R);
        r7.add(com.google.gson.internal.bind.n.W);
        r7.add(com.google.gson.internal.bind.n.N);
        r7.add(com.google.gson.internal.bind.n.d);
        r7.add(com.google.gson.internal.bind.c.b);
        r7.add(com.google.gson.internal.bind.n.U);
        r7.add(com.google.gson.internal.bind.k.b);
        r7.add(com.google.gson.internal.bind.j.b);
        r7.add(com.google.gson.internal.bind.n.S);
        r7.add(com.google.gson.internal.bind.a.c);
        r7.add(com.google.gson.internal.bind.n.b);
        r7.add(new com.google.gson.internal.bind.b(r6));
        r7.add(new com.google.gson.internal.bind.g(r6, r16));
        com.google.gson.internal.bind.d r4 = new com.google.gson.internal.bind.d(r6);
        this.d = r4;
        r7.add(r4);
        r7.add(com.google.gson.internal.bind.n.Z);
        r7.add(new com.google.gson.internal.bind.i(r6, r13, r12, r4));
        this.e = Collections.unmodifiableList(r7);
    }

    private static void a(Object r0, com.google.gson.stream.a r1) {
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
            com.google.gson.stream.JsonToken r0 = r1.R()     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L1a
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.END_DOCUMENT     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L1a
            if (r0 != r1) goto Lb
            goto L21
        Lb:
            com.google.gson.JsonIOException r0 = new com.google.gson.JsonIOException     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L1a
            java.lang.String r1 = "JSON document was not fully consumed."
            r0.<init>(r1)     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L1a
            throw r0     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L1a
        L13:
            r0 = move-exception
            com.google.gson.JsonIOException r1 = new com.google.gson.JsonIOException
            r1.<init>(r0)
            throw r1
        L1a:
            r0 = move-exception
            com.google.gson.JsonSyntaxException r1 = new com.google.gson.JsonSyntaxException
            r1.<init>(r0)
            throw r1
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.e.a(java.lang.Object, com.google.gson.stream.a):void");
    }

    private static r<AtomicLong> b(r<Number> r1) {
        return new d(r1).nullSafe();
    }

    private static r<AtomicLongArray> c(r<Number> r1) {
        return new C0381e(r1).nullSafe();
    }

    static void d(double r2) {
        if (Double.isNaN(r2) == true) goto L8;
        if (Double.isInfinite(r2) == true) goto L8;
        return;
    L8:
        throw new IllegalArgumentException(r2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    private r<Number> e(boolean r1) {
        if (r1 == false) goto L6;
        return com.google.gson.internal.bind.n.v;
    L6:
        return new a(this);
    }

    private r<Number> f(boolean r1) {
        if (r1 == false) goto L6;
        return com.google.gson.internal.bind.n.u;
    L6:
        return new b(this);
    }

    private static r<Number> q(LongSerializationPolicy r1) {
        if (r1 != LongSerializationPolicy.DEFAULT) goto L7;
        return com.google.gson.internal.bind.n.t;
    L7:
        return new c();
    }

    public <T> T g(k r1, Class<T> r2) throws JsonSyntaxException {
        Object r3 = h(r1, r2);
        return (T) com.google.gson.internal.h.b(r2).cast(r3);
    }

    public <T> T h(k r2, Type r3) throws JsonSyntaxException {
        if (r2 != null) goto L6;
        return null;
    L6:
        return (T) i(new com.google.gson.internal.bind.e(r2), r3);
    }

    public <T> T i(com.google.gson.stream.a r5, Type r6) throws JsonIOException, JsonSyntaxException {
        boolean r0 = r5.k();
        boolean r1 = true;
        r5.c0(true);
        r5.R();     // Catch: Throwable -> L6 AssertionError -> L8 IOException -> L11 IllegalStateException -> L14 EOFException -> L17
        r1 = false;
        T r7 = n(com.google.gson.reflect.a.get(r6)).read(r5);     // Catch: Throwable -> L6 AssertionError -> L8 IOException -> L11 IllegalStateException -> L14 EOFException -> L17
        r5.c0(r0);
        return r7;
    L6:
        th = move-exception;
        r5.c0(r0);
        throw th;
    L8:
        e = move-exception;
        AssertionError r2 = new AssertionError("AssertionError (GSON 2.8.6): " + e.getMessage());     // Catch: Throwable -> L6
        r2.initCause(e);     // Catch: Throwable -> L6
        throw r2;     // Catch: Throwable -> L6
    L14:
        e = move-exception;
        throw new JsonSyntaxException(e);     // Catch: Throwable -> L6
    L17:
        e = move-exception;
        if (r1 == false) goto L22;
        r5.c0(r0);
        return null;
    L22:
        throw new JsonSyntaxException(e);     // Catch: Throwable -> L6
    L11:
        e = move-exception;
        throw new JsonSyntaxException(e);     // Catch: Throwable -> L6
    }

    public <T> T j(Reader r2, Class<T> r3) throws JsonSyntaxException, JsonIOException {
        com.google.gson.stream.a r4 = r(r2);
        Object r0 = i(r4, r3);
        a(r0, r4);
        return (T) com.google.gson.internal.h.b(r3).cast(r0);
    }

    public <T> T k(Reader r1, Type r2) throws JsonIOException, JsonSyntaxException {
        com.google.gson.stream.a r3 = r(r1);
        T r4 = (T) i(r3, r2);
        a(r4, r3);
        return r4;
    }

    public <T> T l(String r1, Class<T> r2) throws JsonSyntaxException {
        Object r3 = m(r1, r2);
        return (T) com.google.gson.internal.h.b(r2).cast(r3);
    }

    public <T> T m(String r2, Type r3) throws JsonSyntaxException {
        if (r2 != null) goto L6;
        return null;
    L6:
        return (T) k(new StringReader(r2), r3);
    }

    public <T> r<T> n(com.google.gson.reflect.a<T> r6) {
        Map<com.google.gson.reflect.a<?>, r<?>> r0 = this.b;
        if (r6 != null) goto L5;
        Object r1 = v;
    L6:
        r<T> r2 = (r) r0.get(r1);
        if (r2 == null) goto L9;
        return r2;
    L9:
        Map<com.google.gson.reflect.a<?>, f<?>> r3 = this.a.get();
        boolean r4 = false;
        if (r3 != null) goto L12;
        r3 = new HashMap();
        this.a.set(r3);
        r4 = true;
    L12:
        f<?> r5 = r3.get(r6);
        if (r5 == null) goto L32;
        return r5;
    L32:
        f<?> r7 = new f();     // Catch: Throwable -> L27
        r3.put(r6, r7);     // Catch: Throwable -> L27
        Iterator<s> r8 = this.e.iterator();     // Catch: Throwable -> L27
    L17:
        if (r8.hasNext() == false) goto L26;
        r<T> r9 = r8.next().create(this, r6);     // Catch: Throwable -> L27
        if (r9 == null) goto L17;
        r7.a(r9);     // Catch: Throwable -> L27
        this.b.put(r6, r9);     // Catch: Throwable -> L27
        r3.remove(r6);
        if (r4 == false) goto L24;
        this.a.remove();
    L24:
        return r9;
    L26:
        throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + r6);     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        r3.remove(r6);
        if (r4 == false) goto L31;
        this.a.remove();
    L31:
        throw th;
    L5:
        r1 = r6;
        goto L6
    }

    public <T> r<T> o(Class<T> r1) {
        return n(com.google.gson.reflect.a.get(r1));
    }

    public <T> r<T> p(s r4, com.google.gson.reflect.a<T> r5) {
        if (this.e.contains(r4) == true) goto L5;
        r4 = this.d;
    L5:
        boolean r0 = false;
        Iterator<s> r1 = this.e.iterator();
    L7:
        if (r1.hasNext() == false) goto L16;
        s r2 = r1.next();
        if (r0 == false) goto L10;
        r<T> r3 = r2.create(this, r5);
        if (r3 == null) goto L7;
        return r3;
    L10:
        if (r2 != r4) goto L7;
        r0 = true;
        goto L7
    L16:
        throw new IllegalArgumentException("GSON cannot serialize " + r5);
    }

    public com.google.gson.stream.a r(Reader r2) {
        com.google.gson.stream.a r0 = new com.google.gson.stream.a(r2);
        r0.c0(this.n);
        return r0;
    }

    public com.google.gson.stream.b s(Writer r2) throws IOException {
        if (this.k == false) goto L5;
        r2.write(")]}'\n");
    L5:
        com.google.gson.stream.b r0 = new com.google.gson.stream.b(r2);
        if (this.m == false) goto L8;
        r0.C("  ");
    L8:
        r0.O(this.i);
        return r0;
    }

    public String t(k r2) {
        StringWriter r0 = new StringWriter();
        x(r2, r0);
        return r0.toString();
    }

    public String toString() {
        return "{serializeNulls:" + this.i + ",factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }

    public String u(Object r2) {
        if (r2 != null) goto L6;
        return t(l.a);
    L6:
        return v(r2, r2.getClass());
    }

    public String v(Object r2, Type r3) {
        StringWriter r0 = new StringWriter();
        z(r2, r3, r0);
        return r0.toString();
    }

    public void w(k r7, com.google.gson.stream.b r8) throws JsonIOException {
        boolean r0 = r8.k();
        r8.K(true);
        boolean r1 = r8.j();
        r8.B(this.l);
        boolean r2 = r8.i();
        r8.O(this.i);
        com.google.gson.internal.i.b(r7, r8);     // Catch: Throwable -> L6 AssertionError -> L8 IOException -> L11
        r8.K(r0);
        r8.B(r1);
        r8.O(r2);
        return;
    L6:
        th = move-exception;
        r8.K(r0);
        r8.B(r1);
        r8.O(r2);
        throw th;
    L11:
        e = move-exception;
        throw new JsonIOException(e);     // Catch: Throwable -> L6
    L8:
        e = move-exception;
        AssertionError r3 = new AssertionError("AssertionError (GSON 2.8.6): " + e.getMessage());     // Catch: Throwable -> L6
        r3.initCause(e);     // Catch: Throwable -> L6
        throw r3;     // Catch: Throwable -> L6
    }

    public void x(k r1, Appendable r2) throws JsonIOException {
        w(r1, s(com.google.gson.internal.i.c(r2)));     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new JsonIOException(e);
    }

    public void y(Object r6, Type r7, com.google.gson.stream.b r8) throws JsonIOException {
        r r9 = n(com.google.gson.reflect.a.get(r7));
        boolean r0 = r8.k();
        r8.K(true);
        boolean r1 = r8.j();
        r8.B(this.l);
        boolean r2 = r8.i();
        r8.O(this.i);
        r9.write(r8, r6);     // Catch: Throwable -> L6 AssertionError -> L8 IOException -> L11
        r8.K(r0);
        r8.B(r1);
        r8.O(r2);
        return;
    L6:
        th = move-exception;
        r8.K(r0);
        r8.B(r1);
        r8.O(r2);
        throw th;
    L11:
        e = move-exception;
        throw new JsonIOException(e);     // Catch: Throwable -> L6
    L8:
        e = move-exception;
        AssertionError r10 = new AssertionError("AssertionError (GSON 2.8.6): " + e.getMessage());     // Catch: Throwable -> L6
        r10.initCause(e);     // Catch: Throwable -> L6
        throw r10;     // Catch: Throwable -> L6
    }

    public void z(Object r1, Type r2, Appendable r3) throws JsonIOException {
        y(r1, r2, s(com.google.gson.internal.i.c(r3)));     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new JsonIOException(e);
    }
}
