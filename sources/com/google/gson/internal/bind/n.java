package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes2.dex */
public final class n {
    public static final com.google.gson.r<String> A = null;
    public static final com.google.gson.r<BigDecimal> B = null;
    public static final com.google.gson.r<BigInteger> C = null;
    public static final com.google.gson.s D = null;
    public static final com.google.gson.r<StringBuilder> E = null;
    public static final com.google.gson.s F = null;
    public static final com.google.gson.r<StringBuffer> G = null;
    public static final com.google.gson.s H = null;
    public static final com.google.gson.r<URL> I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final com.google.gson.s f841J = null;
    public static final com.google.gson.r<URI> K = null;
    public static final com.google.gson.s L = null;
    public static final com.google.gson.r<InetAddress> M = null;
    public static final com.google.gson.s N = null;
    public static final com.google.gson.r<UUID> O = null;
    public static final com.google.gson.s P = null;
    public static final com.google.gson.r<Currency> Q = null;
    public static final com.google.gson.s R = null;
    public static final com.google.gson.s S = null;
    public static final com.google.gson.r<Calendar> T = null;
    public static final com.google.gson.s U = null;
    public static final com.google.gson.r<Locale> V = null;
    public static final com.google.gson.s W = null;
    public static final com.google.gson.r<com.google.gson.k> X = null;
    public static final com.google.gson.s Y = null;
    public static final com.google.gson.s Z = null;
    public static final com.google.gson.r<Class> a = null;
    public static final com.google.gson.s b = null;
    public static final com.google.gson.r<BitSet> c = null;
    public static final com.google.gson.s d = null;
    public static final com.google.gson.r<Boolean> e = null;
    public static final com.google.gson.r<Boolean> f = null;
    public static final com.google.gson.s g = null;
    public static final com.google.gson.r<Number> h = null;
    public static final com.google.gson.s i = null;
    public static final com.google.gson.r<Number> j = null;
    public static final com.google.gson.s k = null;
    public static final com.google.gson.r<Number> l = null;
    public static final com.google.gson.s m = null;
    public static final com.google.gson.r<AtomicInteger> n = null;
    public static final com.google.gson.s o = null;
    public static final com.google.gson.r<AtomicBoolean> p = null;
    public static final com.google.gson.s q = null;
    public static final com.google.gson.r<AtomicIntegerArray> r = null;
    public static final com.google.gson.s s = null;
    public static final com.google.gson.r<Number> t = null;
    public static final com.google.gson.r<Number> u = null;
    public static final com.google.gson.r<Number> v = null;
    public static final com.google.gson.r<Number> w = null;
    public static final com.google.gson.s x = null;
    public static final com.google.gson.r<Character> y = null;
    public static final com.google.gson.s z = null;

    class a extends com.google.gson.r<AtomicIntegerArray> {
        a() {
        }

        public AtomicIntegerArray a(com.google.gson.stream.a r5) throws IOException {
            ArrayList r0 = new ArrayList();
            r5.a();
        L4:
            if (r5.j() == false) goto L10;
            r0.add(Integer.valueOf(r5.u()));     // Catch: NumberFormatException -> L7
        L7:
            e = move-exception;
            throw new JsonSyntaxException(e);
        L10:
            r5.g();
            int r6 = r0.size();
            AtomicIntegerArray r1 = new AtomicIntegerArray(r6);
            int r2 = 0;
        L11:
            if (r2 >= r6) goto L13;
            r1.set(r2, ((Integer) r0.get(r2)).intValue());
            r2 = r2 + 1;
            goto L11
        L13:
            return r1;
        }

        public void b(com.google.gson.stream.b r5, AtomicIntegerArray r6) throws IOException {
            r5.c();
            int r0 = r6.length();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            r5.R(r6.get(r1));
            r1 = r1 + 1;
            goto L3
        L5:
            r5.g();
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ AtomicIntegerArray read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, AtomicIntegerArray r2) throws IOException {
            b(r1, r2);
        }
    }

    class a0 implements com.google.gson.s {
        final /* synthetic */ Class a;
        final /* synthetic */ Class b;
        final /* synthetic */ com.google.gson.r c;

        a0(Class r1, Class r2, com.google.gson.r r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.google.gson.s
        public <T> com.google.gson.r<T> create(com.google.gson.e r1, com.google.gson.reflect.a<T> r2) {
            Class<? super T> r3 = r2.getRawType();
            if (r3 == this.a) goto L9;
            if (r3 == this.b) goto L9;
            return null;
        L9:
            return this.c;
        }

        public String toString() {
            return "Factory[type=" + this.a.getName() + "+" + this.b.getName() + ",adapter=" + this.c + "]";
        }
    }

    class b extends com.google.gson.r<Number> {
        b() {
        }

        public Number a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L11;
            r3.C();
            return null;
        L11:
            return Long.valueOf(r3.v());
        L8:
            e = move-exception;
            throw new JsonSyntaxException(e);
        }

        public void b(com.google.gson.stream.b r1, Number r2) throws IOException {
            r1.W(r2);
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

    class b0 implements com.google.gson.s {
        final /* synthetic */ Class a;
        final /* synthetic */ com.google.gson.r b;

        /* JADX INFO: Add missing generic type declarations: [T1] */
        class a<T1> extends com.google.gson.r<T1> {
            final /* synthetic */ Class a;
            final /* synthetic */ b0 b;

            a(b0 r1, Class r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.google.gson.r
            public T1 read(com.google.gson.stream.a r4) throws IOException {
                T1 r5 = (T1) this.b.b.read(r4);
                if (r5 != null) goto L5;
            L9:
                return r5;
            L5:
                if (this.a.isInstance(r5) == true) goto L9;
                throw new JsonSyntaxException("Expected a " + this.a.getName() + " but was " + r5.getClass().getName());
            }

            @Override // com.google.gson.r
            public void write(com.google.gson.stream.b r2, T1 r3) throws IOException {
                this.b.b.write(r2, r3);
            }
        }

        b0(Class r1, com.google.gson.r r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.google.gson.s
        public <T2> com.google.gson.r<T2> create(com.google.gson.e r1, com.google.gson.reflect.a<T2> r2) {
            Class<? super T2> r3 = r2.getRawType();
            if (this.a.isAssignableFrom(r3) == true) goto L7;
            return null;
        L7:
            return new a(this, r3);
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.a.getName() + ",adapter=" + this.b + "]";
        }
    }

    class c extends com.google.gson.r<Number> {
        c() {
        }

        public Number a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            return Float.valueOf((float) r3.s());
        }

        public void b(com.google.gson.stream.b r1, Number r2) throws IOException {
            r1.W(r2);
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

    static /* synthetic */ class c0 {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[JsonToken.values().length];
            a = r0;
            r0[JsonToken.NUMBER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L26:
            a[JsonToken.BOOLEAN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
        L32:
            a[JsonToken.STRING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
        L42:
            a[JsonToken.NULL.ordinal()] = 4;     // Catch: NoSuchFieldError -> L17
        L28:
            a[JsonToken.BEGIN_ARRAY.ordinal()] = 5;     // Catch: NoSuchFieldError -> L18
        L34:
            a[JsonToken.BEGIN_OBJECT.ordinal()] = 6;     // Catch: NoSuchFieldError -> L19
        L36:
            a[JsonToken.END_DOCUMENT.ordinal()] = 7;     // Catch: NoSuchFieldError -> L20
        L38:
            a[JsonToken.NAME.ordinal()] = 8;     // Catch: NoSuchFieldError -> L21
        L24:
            a[JsonToken.END_OBJECT.ordinal()] = 9;     // Catch: NoSuchFieldError -> L22
        L30:
            a[JsonToken.END_ARRAY.ordinal()] = 10;     // Catch: NoSuchFieldError -> L23
            return;
        }
    }

    class d extends com.google.gson.r<Number> {
        d() {
        }

        public Number a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            return Double.valueOf(r3.s());
        }

        public void b(com.google.gson.stream.b r1, Number r2) throws IOException {
            r1.W(r2);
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

    class d0 extends com.google.gson.r<Boolean> {
        d0() {
        }

        public Boolean a(com.google.gson.stream.a r3) throws IOException {
            JsonToken r0 = r3.R();
            if (r0 != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            if (r0 != JsonToken.STRING) goto L11;
            return Boolean.valueOf(Boolean.parseBoolean(r3.O()));
        L11:
            return Boolean.valueOf(r3.p());
        }

        public void b(com.google.gson.stream.b r1, Boolean r2) throws IOException {
            r1.V(r2);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Boolean read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Boolean r2) throws IOException {
            b(r1, r2);
        }
    }

    class e extends com.google.gson.r<Number> {
        e() {
        }

        public Number a(com.google.gson.stream.a r4) throws IOException {
            JsonToken r0 = r4.R();
            int r1 = c0.a[r0.ordinal()];
            if (r1 == 1) goto L13;
            if (r1 == 3) goto L13;
            if (r1 != 4) goto L11;
            r4.C();
            return null;
        L11:
            throw new JsonSyntaxException("Expecting number, got: " + r0);
        L13:
            return new LazilyParsedNumber(r4.O());
        }

        public void b(com.google.gson.stream.b r1, Number r2) throws IOException {
            r1.W(r2);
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

    class e0 extends com.google.gson.r<Boolean> {
        e0() {
        }

        public Boolean a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            return Boolean.valueOf(r3.O());
        }

        public void b(com.google.gson.stream.b r1, Boolean r2) throws IOException {
            if (r2 != null) goto L4;
            String r3 = "null";
        L5:
            r1.a0(r3);
            return;
        L4:
            r3 = r2.toString();
            goto L5
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Boolean read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Boolean r2) throws IOException {
            b(r1, r2);
        }
    }

    class f extends com.google.gson.r<Character> {
        f() {
        }

        public Character a(com.google.gson.stream.a r4) throws IOException {
            if (r4.R() != JsonToken.NULL) goto L6;
            r4.C();
            return null;
        L6:
            String r5 = r4.O();
            if (r5.length() != 1) goto L11;
            return Character.valueOf(r5.charAt(0));
        L11:
            throw new JsonSyntaxException("Expecting character, got: " + r5);
        }

        public void b(com.google.gson.stream.b r1, Character r2) throws IOException {
            if (r2 != null) goto L4;
            String r3 = null;
        L5:
            r1.a0(r3);
            return;
        L4:
            r3 = String.valueOf(r2);
            goto L5
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Character read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Character r2) throws IOException {
            b(r1, r2);
        }
    }

    class f0 extends com.google.gson.r<Number> {
        f0() {
        }

        public Number a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L11;
            r3.C();
            return null;
        L11:
            return Byte.valueOf((byte) r3.u());
        L8:
            e = move-exception;
            throw new JsonSyntaxException(e);
        }

        public void b(com.google.gson.stream.b r1, Number r2) throws IOException {
            r1.W(r2);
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

    class g extends com.google.gson.r<String> {
        g() {
        }

        public String a(com.google.gson.stream.a r3) throws IOException {
            JsonToken r0 = r3.R();
            if (r0 != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            if (r0 != JsonToken.BOOLEAN) goto L11;
            return Boolean.toString(r3.p());
        L11:
            return r3.O();
        }

        public void b(com.google.gson.stream.b r1, String r2) throws IOException {
            r1.a0(r2);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ String read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, String r2) throws IOException {
            b(r1, r2);
        }
    }

    class g0 extends com.google.gson.r<Number> {
        g0() {
        }

        public Number a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L11;
            r3.C();
            return null;
        L11:
            return Short.valueOf((short) r3.u());
        L8:
            e = move-exception;
            throw new JsonSyntaxException(e);
        }

        public void b(com.google.gson.stream.b r1, Number r2) throws IOException {
            r1.W(r2);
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

    class h extends com.google.gson.r<BigDecimal> {
        h() {
        }

        public BigDecimal a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L11;
            r3.C();
            return null;
        L11:
            return new BigDecimal(r3.O());
        L8:
            e = move-exception;
            throw new JsonSyntaxException(e);
        }

        public void b(com.google.gson.stream.b r1, BigDecimal r2) throws IOException {
            r1.W(r2);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ BigDecimal read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, BigDecimal r2) throws IOException {
            b(r1, r2);
        }
    }

    class h0 extends com.google.gson.r<Number> {
        h0() {
        }

        public Number a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L11;
            r3.C();
            return null;
        L11:
            return Integer.valueOf(r3.u());
        L8:
            e = move-exception;
            throw new JsonSyntaxException(e);
        }

        public void b(com.google.gson.stream.b r1, Number r2) throws IOException {
            r1.W(r2);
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

    class i extends com.google.gson.r<BigInteger> {
        i() {
        }

        public BigInteger a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L11;
            r3.C();
            return null;
        L11:
            return new BigInteger(r3.O());
        L8:
            e = move-exception;
            throw new JsonSyntaxException(e);
        }

        public void b(com.google.gson.stream.b r1, BigInteger r2) throws IOException {
            r1.W(r2);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ BigInteger read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, BigInteger r2) throws IOException {
            b(r1, r2);
        }
    }

    class i0 extends com.google.gson.r<AtomicInteger> {
        i0() {
        }

        public AtomicInteger a(com.google.gson.stream.a r2) throws IOException {
            return new AtomicInteger(r2.u());
        L4:
            e = move-exception;
            throw new JsonSyntaxException(e);
        }

        public void b(com.google.gson.stream.b r3, AtomicInteger r4) throws IOException {
            r3.R(r4.get());
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ AtomicInteger read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, AtomicInteger r2) throws IOException {
            b(r1, r2);
        }
    }

    class j extends com.google.gson.r<StringBuilder> {
        j() {
        }

        public StringBuilder a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            return new StringBuilder(r3.O());
        }

        public void b(com.google.gson.stream.b r1, StringBuilder r2) throws IOException {
            if (r2 != null) goto L4;
            String r3 = null;
        L5:
            r1.a0(r3);
            return;
        L4:
            r3 = r2.toString();
            goto L5
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ StringBuilder read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, StringBuilder r2) throws IOException {
            b(r1, r2);
        }
    }

    class j0 extends com.google.gson.r<AtomicBoolean> {
        j0() {
        }

        public AtomicBoolean a(com.google.gson.stream.a r2) throws IOException {
            return new AtomicBoolean(r2.p());
        }

        public void b(com.google.gson.stream.b r1, AtomicBoolean r2) throws IOException {
            r1.b0(r2.get());
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ AtomicBoolean read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, AtomicBoolean r2) throws IOException {
            b(r1, r2);
        }
    }

    class k extends com.google.gson.r<Class> {
        k() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.r
        public Class read(com.google.gson.stream.a r2) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Class read(com.google.gson.stream.a r1) throws IOException {
            return read(r1);
        }

        /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
        public void write2(com.google.gson.stream.b r3, Class r4) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + r4.getName() + ". Forgot to register a type adapter?");
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Class r2) throws IOException {
            write2(r1, r2);
        }
    }

    private static final class k0<T extends Enum<T>> extends com.google.gson.r<T> {
        private final Map<String, T> a;
        private final Map<T, String> b;

        public k0(Class<T> r12) {
            this.a = new HashMap();
            this.b = new HashMap();
            T[] r0 = r12.getEnumConstants();     // Catch: NoSuchFieldException -> L13
            int r1 = r0.length;     // Catch: NoSuchFieldException -> L13
            int r3 = 0;
        L4:
            if (r3 >= r1) goto L12;
            T r4 = r0[r3];     // Catch: NoSuchFieldException -> L13
            String r5 = r4.name();     // Catch: NoSuchFieldException -> L13
            SerializedName r6 = (SerializedName) r12.getField(r5).getAnnotation(SerializedName.class);     // Catch: NoSuchFieldException -> L13
            if (r6 == null) goto L10;
            r5 = r6.value();     // Catch: NoSuchFieldException -> L13
            String[] r7 = r6.alternate();     // Catch: NoSuchFieldException -> L13
            int r8 = r7.length;     // Catch: NoSuchFieldException -> L13
            int r9 = 0;
        L8:
            if (r9 >= r8) goto L10;
            String r10 = r7[r9];     // Catch: NoSuchFieldException -> L13
            this.a.put(r10, r4);     // Catch: NoSuchFieldException -> L13
            r9 = r9 + 1;     // Catch: NoSuchFieldException -> L13
        L10:
            this.a.put(r5, r4);     // Catch: NoSuchFieldException -> L13
            this.b.put(r4, r5);     // Catch: NoSuchFieldException -> L13
            r3 = r3 + 1;
            goto L4
        L12:
            return;
        L13:
            e = move-exception;
            throw new AssertionError(e);
        }

        public T a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            return this.a.get(r3.O());
        }

        public void b(com.google.gson.stream.b r2, T r3) throws IOException {
            if (r3 != null) goto L4;
            String r4 = null;
        L5:
            r2.a0(r4);
            return;
        L4:
            r4 = this.b.get(r3);
            goto L5
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Object read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Object r2) throws IOException {
            b(r1, (Enum) r2);
        }
    }

    class l extends com.google.gson.r<StringBuffer> {
        l() {
        }

        public StringBuffer a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            return new StringBuffer(r3.O());
        }

        public void b(com.google.gson.stream.b r1, StringBuffer r2) throws IOException {
            if (r2 != null) goto L4;
            String r3 = null;
        L5:
            r1.a0(r3);
            return;
        L4:
            r3 = r2.toString();
            goto L5
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ StringBuffer read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, StringBuffer r2) throws IOException {
            b(r1, r2);
        }
    }

    class m extends com.google.gson.r<URL> {
        m() {
        }

        public URL a(com.google.gson.stream.a r4) throws IOException {
            if (r4.R() != JsonToken.NULL) goto L6;
            r4.C();
            return null;
        L6:
            String r5 = r4.O();
            if ("null".equals(r5) == false) goto L10;
            return null;
        L10:
            return new URL(r5);
        }

        public void b(com.google.gson.stream.b r1, URL r2) throws IOException {
            if (r2 != null) goto L4;
            String r3 = null;
        L5:
            r1.a0(r3);
            return;
        L4:
            r3 = r2.toExternalForm();
            goto L5
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ URL read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, URL r2) throws IOException {
            b(r1, r2);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.n$n, reason: collision with other inner class name */
    class C0384n extends com.google.gson.r<URI> {
        C0384n() {
        }

        public URI a(com.google.gson.stream.a r4) throws IOException {
            if (r4.R() != JsonToken.NULL) goto L14;
            r4.C();
            return null;
        L14:
            String r5 = r4.O();     // Catch: URISyntaxException -> L11
            if ("null".equals(r5) == true) goto L16;
            return new URI(r5);
        L16:
            return null;
        L11:
            e = move-exception;
            throw new JsonIOException(e);
        }

        public void b(com.google.gson.stream.b r1, URI r2) throws IOException {
            if (r2 != null) goto L4;
            String r3 = null;
        L5:
            r1.a0(r3);
            return;
        L4:
            r3 = r2.toASCIIString();
            goto L5
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ URI read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, URI r2) throws IOException {
            b(r1, r2);
        }
    }

    class o extends com.google.gson.r<InetAddress> {
        o() {
        }

        public InetAddress a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            return InetAddress.getByName(r3.O());
        }

        public void b(com.google.gson.stream.b r1, InetAddress r2) throws IOException {
            if (r2 != null) goto L4;
            String r3 = null;
        L5:
            r1.a0(r3);
            return;
        L4:
            r3 = r2.getHostAddress();
            goto L5
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ InetAddress read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, InetAddress r2) throws IOException {
            b(r1, r2);
        }
    }

    class p extends com.google.gson.r<UUID> {
        p() {
        }

        public UUID a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            return UUID.fromString(r3.O());
        }

        public void b(com.google.gson.stream.b r1, UUID r2) throws IOException {
            if (r2 != null) goto L4;
            String r3 = null;
        L5:
            r1.a0(r3);
            return;
        L4:
            r3 = r2.toString();
            goto L5
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ UUID read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, UUID r2) throws IOException {
            b(r1, r2);
        }
    }

    class q extends com.google.gson.r<Currency> {
        q() {
        }

        public Currency a(com.google.gson.stream.a r1) throws IOException {
            return Currency.getInstance(r1.O());
        }

        public void b(com.google.gson.stream.b r1, Currency r2) throws IOException {
            r1.a0(r2.getCurrencyCode());
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Currency read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Currency r2) throws IOException {
            b(r1, r2);
        }
    }

    class r implements com.google.gson.s {

        class a extends com.google.gson.r<Timestamp> {
            final /* synthetic */ com.google.gson.r a;
            final /* synthetic */ r b;

            a(r r1, com.google.gson.r r2) {
                this.b = r1;
                this.a = r2;
            }

            public Timestamp a(com.google.gson.stream.a r4) throws IOException {
                Date r5 = (Date) this.a.read(r4);
                if (r5 != null) goto L7;
                return null;
            L7:
                return new Timestamp(r5.getTime());
            }

            public void b(com.google.gson.stream.b r2, Timestamp r3) throws IOException {
                this.a.write(r2, r3);
            }

            @Override // com.google.gson.r
            public /* bridge */ /* synthetic */ Timestamp read(com.google.gson.stream.a r1) throws IOException {
                return a(r1);
            }

            @Override // com.google.gson.r
            public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Timestamp r2) throws IOException {
                b(r1, r2);
            }
        }

        r() {
        }

        @Override // com.google.gson.s
        public <T> com.google.gson.r<T> create(com.google.gson.e r2, com.google.gson.reflect.a<T> r3) {
            if (r3.getRawType() == Timestamp.class) goto L7;
            return null;
        L7:
            return new a(this, r2.o(Date.class));
        }
    }

    class s extends com.google.gson.r<Calendar> {
        s() {
        }

        public Calendar a(com.google.gson.stream.a r10) throws IOException {
            if (r10.R() != JsonToken.NULL) goto L6;
            r10.C();
            return null;
        L6:
            r10.b();
            int r2 = 0;
            int r3 = 0;
            int r4 = 0;
            int r5 = 0;
            int r6 = 0;
            int r7 = 0;
        L8:
            if (r10.R() == JsonToken.END_OBJECT) goto L27;
            String r0 = r10.w();
            int r1 = r10.u();
            if ("year".equals(r0) == true) goto L11;
            if ("month".equals(r0) == true) goto L14;
            if ("dayOfMonth".equals(r0) == true) goto L17;
            if ("hourOfDay".equals(r0) == true) goto L20;
            if ("minute".equals(r0) == true) goto L23;
            if ("second".equals(r0) == false) goto L8;
            r7 = r1;
            goto L8
        L23:
            r6 = r1;
            goto L8
        L20:
            r5 = r1;
            goto L8
        L17:
            r4 = r1;
            goto L8
        L14:
            r3 = r1;
            goto L8
        L11:
            r2 = r1;
            goto L8
        L27:
            r10.h();
            return new GregorianCalendar(r2, r3, r4, r5, r6, r7);
        }

        public void b(com.google.gson.stream.b r3, Calendar r4) throws IOException {
            if (r4 != null) goto L5;
            r3.p();
            return;
        L5:
            r3.d();
            r3.m("year");
            r3.R(r4.get(1));
            r3.m("month");
            r3.R(r4.get(2));
            r3.m("dayOfMonth");
            r3.R(r4.get(5));
            r3.m("hourOfDay");
            r3.R(r4.get(11));
            r3.m("minute");
            r3.R(r4.get(12));
            r3.m("second");
            r3.R(r4.get(13));
            r3.h();
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Calendar read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Calendar r2) throws IOException {
            b(r1, r2);
        }
    }

    class t extends com.google.gson.r<Locale> {
        t() {
        }

        public Locale a(com.google.gson.stream.a r5) throws IOException {
            String r2 = null;
            if (r5.R() != JsonToken.NULL) goto L6;
            r5.C();
            return null;
        L6:
            StringTokenizer r0 = new StringTokenizer(r5.O(), "_");
            if (r0.hasMoreElements() == false) goto L9;
            String r6 = r0.nextToken();
        L11:
            if (r0.hasMoreElements() == false) goto L13;
            String r1 = r0.nextToken();
        L15:
            if (r0.hasMoreElements() == false) goto L17;
            r2 = r0.nextToken();
        L17:
            if (r1 != null) goto L22;
            if (r2 != null) goto L22;
            return new Locale(r6);
        L22:
            if (r2 != null) goto L26;
            return new Locale(r6, r1);
        L26:
            return new Locale(r6, r1, r2);
        L13:
            r1 = null;
            goto L15
        L9:
            r6 = null;
            goto L11
        }

        public void b(com.google.gson.stream.b r1, Locale r2) throws IOException {
            if (r2 != null) goto L4;
            String r3 = null;
        L5:
            r1.a0(r3);
            return;
        L4:
            r3 = r2.toString();
            goto L5
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Locale read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Locale r2) throws IOException {
            b(r1, r2);
        }
    }

    class u extends com.google.gson.r<com.google.gson.k> {
        u() {
        }

        public com.google.gson.k a(com.google.gson.stream.a r4) throws IOException {
            switch(c0.a[r4.R().ordinal()]) {
                case 1: goto L25;
                case 2: goto L23;
                case 3: goto L21;
                case 4: goto L18;
                case 5: goto L12;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            com.google.gson.m r0 = new com.google.gson.m();
            r4.b();
        L8:
            if (r4.j() == false) goto L10;
            r0.l(r4.w(), a(r4));
            goto L8
        L10:
            r4.h();
            return r0;
        L12:
            com.google.gson.h r1 = new com.google.gson.h();
            r4.a();
        L14:
            if (r4.j() == false) goto L16;
            r1.l(a(r4));
            goto L14
        L16:
            r4.g();
            return r1;
        L18:
            r4.C();
            return com.google.gson.l.a;
        L5:
            throw new IllegalArgumentException();
        L21:
            return new com.google.gson.o(r4.O());
        L23:
            return new com.google.gson.o(Boolean.valueOf(r4.p()));
        L25:
            return new com.google.gson.o(new LazilyParsedNumber(r4.O()));
        }

        public void b(com.google.gson.stream.b r3, com.google.gson.k r4) throws IOException {
            if (r4 != null) goto L4;
        L31:
            r3.p();
            return;
        L4:
            if (r4.i() == true) goto L31;
            if (r4.k() == false) goto L16;
            com.google.gson.o r5 = r4.f();
            if (r5.q() == false) goto L12;
            r3.W(r5.n());
            return;
        L12:
            if (r5.o() == false) goto L14;
            r3.b0(r5.a());
            return;
        L14:
            r3.a0(r5.g());
            return;
        L16:
            if (r4.h() == false) goto L23;
            r3.c();
            Iterator<com.google.gson.k> r6 = r4.d().iterator();
        L19:
            if (r6.hasNext() == false) goto L21;
            b(r3, r6.next());
            goto L19
        L21:
            r3.g();
            return;
        L23:
            if (r4.j() == false) goto L30;
            r3.d();
            Iterator<Map.Entry<String, com.google.gson.k>> r7 = r4.e().entrySet().iterator();
        L26:
            if (r7.hasNext() == false) goto L28;
            Map.Entry<String, com.google.gson.k> r0 = r7.next();
            r3.m(r0.getKey());
            b(r3, r0.getValue());
            goto L26
        L28:
            r3.h();
            return;
        L30:
            throw new IllegalArgumentException("Couldn't write " + r4.getClass());
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ com.google.gson.k read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, com.google.gson.k r2) throws IOException {
            b(r1, r2);
        }
    }

    class v extends com.google.gson.r<BitSet> {
        v() {
        }

        public BitSet a(com.google.gson.stream.a r8) throws IOException {
            BitSet r0 = new BitSet();
            r8.a();
            JsonToken r1 = r8.R();
            int r3 = 0;
        L4:
            if (r1 == JsonToken.END_ARRAY) goto L26;
            int r4 = c0.a[r1.ordinal()];
            boolean r5 = true;
            if (r4 == 1) goto L22;
            if (r4 != 2) goto L10;
            r5 = r8.p();
        L23:
            if (r5 == false) goto L25;
            r0.set(r3);
        L25:
            r3 = r3 + 1;
            r1 = r8.R();
            goto L4
        L10:
            if (r4 != 3) goto L19;
            String r2 = r8.O();
            if (Integer.parseInt(r2) != 0) goto L23;
        L15:
            r5 = false;
        L17:
            throw new JsonSyntaxException("Error: Expecting: bitset number value (1, 0), Found: " + r2);
        L19:
            throw new JsonSyntaxException("Invalid bitset value type: " + r1);
        L22:
            if (r8.u() == 0) goto L15;
        L26:
            r8.g();
            return r0;
        }

        public void b(com.google.gson.stream.b r5, BitSet r6) throws IOException {
            r5.c();
            int r0 = r6.length();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            r5.R(r6.get(r1) ? 1 : 0);
            r1 = r1 + 1;
            goto L3
        L5:
            r5.g();
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ BitSet read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, BitSet r2) throws IOException {
            b(r1, r2);
        }
    }

    class w implements com.google.gson.s {
        w() {
        }

        @Override // com.google.gson.s
        public <T> com.google.gson.r<T> create(com.google.gson.e r2, com.google.gson.reflect.a<T> r3) {
            Class<? super T> r4 = r3.getRawType();
            if (Enum.class.isAssignableFrom(r4) == false) goto L11;
            if (r4 != Enum.class) goto L7;
            return null;
        L7:
            if (r4.isEnum() == true) goto L10;
            r4 = r4.getSuperclass();
        L10:
            return new k0(r4);
        L11:
            return null;
        }
    }

    class x implements com.google.gson.s {
        final /* synthetic */ com.google.gson.reflect.a a;
        final /* synthetic */ com.google.gson.r b;

        x(com.google.gson.reflect.a r1, com.google.gson.r r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.google.gson.s
        public <T> com.google.gson.r<T> create(com.google.gson.e r1, com.google.gson.reflect.a<T> r2) {
            if (r2.equals(this.a) == true) goto L7;
            return null;
        L7:
            return this.b;
        }
    }

    class y implements com.google.gson.s {
        final /* synthetic */ Class a;
        final /* synthetic */ com.google.gson.r b;

        y(Class r1, com.google.gson.r r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.google.gson.s
        public <T> com.google.gson.r<T> create(com.google.gson.e r1, com.google.gson.reflect.a<T> r2) {
            if (r2.getRawType() == this.a) goto L7;
            return null;
        L7:
            return this.b;
        }

        public String toString() {
            return "Factory[type=" + this.a.getName() + ",adapter=" + this.b + "]";
        }
    }

    class z implements com.google.gson.s {
        final /* synthetic */ Class a;
        final /* synthetic */ Class b;
        final /* synthetic */ com.google.gson.r c;

        z(Class r1, Class r2, com.google.gson.r r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.google.gson.s
        public <T> com.google.gson.r<T> create(com.google.gson.e r1, com.google.gson.reflect.a<T> r2) {
            Class<? super T> r3 = r2.getRawType();
            if (r3 == this.a) goto L9;
            if (r3 == this.b) goto L9;
            return null;
        L9:
            return this.c;
        }

        public String toString() {
            return "Factory[type=" + this.b.getName() + "+" + this.a.getName() + ",adapter=" + this.c + "]";
        }
    }

    static {
        com.google.gson.r<Class> r0 = new k().nullSafe();
        a = r0;
        b = b(Class.class, r0);
        com.google.gson.r<BitSet> r1 = new v().nullSafe();
        c = r1;
        d = b(BitSet.class, r1);
        d0 r2 = new d0();
        e = r2;
        f = new e0();
        g = c(Boolean.TYPE, Boolean.class, r2);
        f0 r3 = new f0();
        h = r3;
        i = c(Byte.TYPE, Byte.class, r3);
        g0 r4 = new g0();
        j = r4;
        k = c(Short.TYPE, Short.class, r4);
        h0 r5 = new h0();
        l = r5;
        m = c(Integer.TYPE, Integer.class, r5);
        com.google.gson.r<AtomicInteger> r6 = new i0().nullSafe();
        n = r6;
        o = b(AtomicInteger.class, r6);
        com.google.gson.r<AtomicBoolean> r7 = new j0().nullSafe();
        p = r7;
        q = b(AtomicBoolean.class, r7);
        com.google.gson.r<AtomicIntegerArray> r8 = new a().nullSafe();
        r = r8;
        s = b(AtomicIntegerArray.class, r8);
        t = new b();
        u = new c();
        v = new d();
        e r9 = new e();
        w = r9;
        x = b(Number.class, r9);
        f r10 = new f();
        y = r10;
        z = c(Character.TYPE, Character.class, r10);
        g r11 = new g();
        A = r11;
        B = new h();
        C = new i();
        D = b(String.class, r11);
        j r12 = new j();
        E = r12;
        F = b(StringBuilder.class, r12);
        l r13 = new l();
        G = r13;
        H = b(StringBuffer.class, r13);
        m r14 = new m();
        I = r14;
        f841J = b(URL.class, r14);
        C0384n r15 = new C0384n();
        K = r15;
        L = b(URI.class, r15);
        o r16 = new o();
        M = r16;
        N = e(InetAddress.class, r16);
        p r17 = new p();
        O = r17;
        P = b(UUID.class, r17);
        com.google.gson.r<Currency> r18 = new q().nullSafe();
        Q = r18;
        R = b(Currency.class, r18);
        S = new r();
        s r19 = new s();
        T = r19;
        U = d(Calendar.class, GregorianCalendar.class, r19);
        t r20 = new t();
        V = r20;
        W = b(Locale.class, r20);
        u r21 = new u();
        X = r21;
        Y = e(com.google.gson.k.class, r21);
        Z = new w();
    }

    public static <TT> com.google.gson.s a(com.google.gson.reflect.a<TT> r1, com.google.gson.r<TT> r2) {
        return new x(r1, r2);
    }

    public static <TT> com.google.gson.s b(Class<TT> r1, com.google.gson.r<TT> r2) {
        return new y(r1, r2);
    }

    public static <TT> com.google.gson.s c(Class<TT> r1, Class<TT> r2, com.google.gson.r<? super TT> r3) {
        return new z(r1, r2, r3);
    }

    public static <TT> com.google.gson.s d(Class<TT> r1, Class<? extends TT> r2, com.google.gson.r<? super TT> r3) {
        return new a0(r1, r2, r3);
    }

    public static <T1> com.google.gson.s e(Class<T1> r1, com.google.gson.r<T1> r2) {
        return new b0(r1, r2);
    }
}
