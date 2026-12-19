package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static final t<String> A = null;
    public static final t<BigDecimal> B = null;
    public static final t<BigInteger> C = null;
    public static final u D = null;
    public static final t<StringBuilder> E = null;
    public static final u F = null;
    public static final t<StringBuffer> G = null;
    public static final u H = null;
    public static final t<URL> I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final u f836J = null;
    public static final t<URI> K = null;
    public static final u L = null;
    public static final t<InetAddress> M = null;
    public static final u N = null;
    public static final t<UUID> O = null;
    public static final u P = null;
    public static final t<Currency> Q = null;
    public static final u R = null;
    public static final u S = null;
    public static final t<Calendar> T = null;
    public static final u U = null;
    public static final t<Locale> V = null;
    public static final u W = null;
    public static final t<com.bykv.vk.openvk.preload.a.k> X = null;
    public static final u Y = null;
    public static final u Z = null;
    public static final t<Class> a = null;
    public static final u b = null;
    public static final t<BitSet> c = null;
    public static final u d = null;
    public static final t<Boolean> e = null;
    public static final t<Boolean> f = null;
    public static final u g = null;
    public static final t<Number> h = null;
    public static final u i = null;
    public static final t<Number> j = null;
    public static final u k = null;
    public static final t<Number> l = null;
    public static final u m = null;
    public static final t<AtomicInteger> n = null;
    public static final u o = null;
    public static final t<AtomicBoolean> p = null;
    public static final u q = null;
    public static final t<AtomicIntegerArray> r = null;
    public static final u s = null;
    public static final t<Number> t = null;
    public static final t<Number> u = null;
    public static final t<Number> v = null;
    public static final t<Number> w = null;
    public static final u x = null;
    public static final t<Character> y = null;
    public static final u z = null;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.n$30, reason: invalid class name */
    static /* synthetic */ class AnonymousClass30 {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[com.bykv.vk.openvk.preload.a.d.b.values().length];
            a = r0;
            r0[com.bykv.vk.openvk.preload.a.d.b.g.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L26:
            a[com.bykv.vk.openvk.preload.a.d.b.h.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
        L32:
            a[com.bykv.vk.openvk.preload.a.d.b.f.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
        L42:
            a[com.bykv.vk.openvk.preload.a.d.b.i.ordinal()] = 4;     // Catch: NoSuchFieldError -> L17
        L28:
            a[com.bykv.vk.openvk.preload.a.d.b.a.ordinal()] = 5;     // Catch: NoSuchFieldError -> L18
        L34:
            a[com.bykv.vk.openvk.preload.a.d.b.c.ordinal()] = 6;     // Catch: NoSuchFieldError -> L19
        L36:
            a[com.bykv.vk.openvk.preload.a.d.b.j.ordinal()] = 7;     // Catch: NoSuchFieldError -> L20
        L38:
            a[com.bykv.vk.openvk.preload.a.d.b.e.ordinal()] = 8;     // Catch: NoSuchFieldError -> L21
        L24:
            a[com.bykv.vk.openvk.preload.a.d.b.d.ordinal()] = 9;     // Catch: NoSuchFieldError -> L22
        L30:
            a[com.bykv.vk.openvk.preload.a.d.b.b.ordinal()] = 10;     // Catch: NoSuchFieldError -> L23
            return;
        }
    }

    static final class a<T extends Enum<T>> extends t<T> {
        private final Map<String, T> a;
        private final Map<T, String> b;

        public a(Class<T> r12) {
            this.a = new HashMap();
            this.b = new HashMap();
            T[] r0 = r12.getEnumConstants();     // Catch: NoSuchFieldException -> L13
            int r1 = r0.length;     // Catch: NoSuchFieldException -> L13
            int r3 = 0;
        L4:
            if (r3 >= r1) goto L12;
            T r4 = r0[r3];     // Catch: NoSuchFieldException -> L13
            String r5 = r4.name();     // Catch: NoSuchFieldException -> L13
            com.bykv.vk.openvk.preload.a.a.c r6 = (com.bykv.vk.openvk.preload.a.a.c) r12.getField(r5).getAnnotation(com.bykv.vk.openvk.preload.a.a.c.class);     // Catch: NoSuchFieldException -> L13
            if (r6 == null) goto L10;
            r5 = r6.a();     // Catch: NoSuchFieldException -> L13
            String[] r7 = r6.b();     // Catch: NoSuchFieldException -> L13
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

        @Override // com.bykv.vk.openvk.preload.a.t
        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a r3) throws IOException {
            if (r3.f() != com.bykv.vk.openvk.preload.a.d.b.i) goto L7;
            r3.k();
            return null;
        L7:
            return this.a.get(r3.i());
        }

        @Override // com.bykv.vk.openvk.preload.a.t
        public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c r2, Object r3) throws IOException {
            Enum r4 = (Enum) r3;
            if (r4 != null) goto L5;
            String r5 = null;
        L6:
            r2.b(r5);
            return;
        L5:
            r5 = this.b.get(r4);
            goto L6
        }
    }

    static {
        t<Class> r0 = new AnonymousClass1().a();
        a = r0;
        b = a(Class.class, r0);
        t<BitSet> r1 = new AnonymousClass12().a();
        c = r1;
        d = a(BitSet.class, r1);
        t<Boolean> r2 = new AnonymousClass23();
        e = r2;
        f = new AnonymousClass31();
        g = a(Boolean.TYPE, Boolean.class, r2);
        t<Number> r3 = new AnonymousClass32();
        h = r3;
        i = a(Byte.TYPE, Byte.class, r3);
        t<Number> r4 = new AnonymousClass33();
        j = r4;
        k = a(Short.TYPE, Short.class, r4);
        t<Number> r5 = new AnonymousClass34();
        l = r5;
        m = a(Integer.TYPE, Integer.class, r5);
        t<AtomicInteger> r6 = new AnonymousClass35().a();
        n = r6;
        o = a(AtomicInteger.class, r6);
        t<AtomicBoolean> r7 = new AnonymousClass36().a();
        p = r7;
        q = a(AtomicBoolean.class, r7);
        t<AtomicIntegerArray> r8 = new AnonymousClass2().a();
        r = r8;
        s = a(AtomicIntegerArray.class, r8);
        t = new AnonymousClass3();
        u = new AnonymousClass4();
        v = new AnonymousClass5();
        t<Number> r9 = new AnonymousClass6();
        w = r9;
        x = a(Number.class, r9);
        t<Character> r10 = new AnonymousClass7();
        y = r10;
        z = a(Character.TYPE, Character.class, r10);
        t<String> r11 = new AnonymousClass8();
        A = r11;
        B = new AnonymousClass9();
        C = new AnonymousClass10();
        D = a(String.class, r11);
        t<StringBuilder> r12 = new AnonymousClass11();
        E = r12;
        F = a(StringBuilder.class, r12);
        t<StringBuffer> r13 = new AnonymousClass13();
        G = r13;
        H = a(StringBuffer.class, r13);
        t<URL> r14 = new AnonymousClass14();
        I = r14;
        f836J = a(URL.class, r14);
        t<URI> r15 = new AnonymousClass15();
        K = r15;
        L = a(URI.class, r15);
        t<InetAddress> r16 = new AnonymousClass16();
        M = r16;
        N = b(InetAddress.class, r16);
        t<UUID> r17 = new AnonymousClass17();
        O = r17;
        P = a(UUID.class, r17);
        t<Currency> r18 = new AnonymousClass18().a();
        Q = r18;
        R = a(Currency.class, r18);
        S = new AnonymousClass19();
        final t<Calendar> r19 = new AnonymousClass20();
        T = r19;
        final Class<Calendar> r20 = Calendar.class;
        final Class<GregorianCalendar> r21 = GregorianCalendar.class;
        U = new AnonymousClass28(r20, r21, r19);
        t<Locale> r22 = new AnonymousClass21();
        V = r22;
        W = a(Locale.class, r22);
        t<com.bykv.vk.openvk.preload.a.k> r23 = new AnonymousClass22();
        X = r23;
        Y = b(com.bykv.vk.openvk.preload.a.k.class, r23);
        Z = new AnonymousClass24();
    }

    public static <TT> u a(final com.bykv.vk.openvk.preload.a.c.a<TT> r1, final t<TT> r2) {
        return new AnonymousClass25(r1, r2);
    }

    public static <TT> u a(final Class<TT> r1, final t<TT> r2) {
        return new AnonymousClass26(r1, r2);
    }

    public static <TT> u a(final Class<TT> r1, final Class<TT> r2, final t<? super TT> r3) {
        return new AnonymousClass27(r1, r2, r3);
    }

    private static <T1> u b(final Class<T1> r1, final t<T1> r2) {
        return new AnonymousClass29(r1, r2);
    }
}
