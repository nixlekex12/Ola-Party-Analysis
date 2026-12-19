package org.msgpack.value;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.CodingErrorAction;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.msgpack.core.MessageIntegerOverflowException;
import org.msgpack.core.MessageStringCodingException;
import org.msgpack.core.MessageTypeCastException;

/* JADX INFO: loaded from: classes12.dex */
public class Variable implements u {
    private static final BigInteger p = null;
    private static final BigInteger q = null;
    private final l a;
    private final g b;
    private final j c;
    private final i d;
    private final f f;
    private final m g;
    private final e h;
    private final k i;
    private final h j;
    private Type k;
    private long l;
    private double m;
    private Object n;
    private d o;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type BIG_INTEGER = null;
        public static final Type BOOLEAN = null;
        public static final Type BYTE_ARRAY = null;
        public static final Type DOUBLE = null;
        public static final Type EXTENSION = null;
        public static final Type LIST = null;
        public static final Type LONG = null;
        public static final Type MAP = null;
        public static final Type NULL = null;
        public static final Type RAW_STRING = null;
        private final ValueType valueType;

        static {
            Type r0 = new Type("NULL", 0, ValueType.NIL);
            NULL = r0;
            Type r1 = new Type("BOOLEAN", 1, ValueType.BOOLEAN);
            BOOLEAN = r1;
            ValueType r4 = ValueType.INTEGER;
            Type r2 = new Type("LONG", 2, r4);
            LONG = r2;
            Type r6 = new Type("BIG_INTEGER", 3, r4);
            BIG_INTEGER = r6;
            Type r5 = new Type("DOUBLE", 4, ValueType.FLOAT);
            DOUBLE = r5;
            Type r8 = new Type("BYTE_ARRAY", 5, ValueType.BINARY);
            BYTE_ARRAY = r8;
            Type r10 = new Type("RAW_STRING", 6, ValueType.STRING);
            RAW_STRING = r10;
            Type r12 = new Type("LIST", 7, ValueType.ARRAY);
            LIST = r12;
            Type r14 = new Type("MAP", 8, ValueType.MAP);
            MAP = r14;
            Type r13 = new Type("EXTENSION", 9, ValueType.EXTENSION);
            EXTENSION = r13;
            $VALUES = new Type[]{r0, r1, r2, r6, r5, r8, r10, r12, r14, r13};
        }

        private Type(String r1, int r2, ValueType r3) {
            super(r1, r2);
            this.valueType = r3;
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public ValueType getValueType() {
            return this.valueType;
        }
    }

    static /* synthetic */ class a {
    }

    private abstract class b extends d implements r {
        final /* synthetic */ Variable b;

        private b(Variable r2) {
            this.b = r2;
            super(r2, null);
        }

        /* synthetic */ b(Variable r1, a r2) {
            this(r1);
        }

        @Override // org.msgpack.value.r
        public double j() {
            if (Variable.C(this.b) != Type.BIG_INTEGER) goto L7;
            return ((BigInteger) Variable.D(this.b)).doubleValue();
        L7:
            if (Variable.C(this.b) != Type.DOUBLE) goto L11;
            return Variable.E(this.b);
        L11:
            return Variable.B(this.b);
        }

        @Override // org.msgpack.value.r
        public long t() {
            if (Variable.C(this.b) != Type.BIG_INTEGER) goto L7;
            return ((BigInteger) Variable.D(this.b)).longValue();
        L7:
            return Variable.B(this.b);
        }

        @Override // org.msgpack.value.r
        public BigInteger v() {
            if (Variable.C(this.b) != Type.BIG_INTEGER) goto L7;
            return (BigInteger) Variable.D(this.b);
        L7:
            if (Variable.C(this.b) != Type.DOUBLE) goto L11;
            return new BigDecimal(Variable.E(this.b)).toBigInteger();
        L11:
            return BigInteger.valueOf(Variable.B(this.b));
        }
    }

    private abstract class c extends d implements s {
        final /* synthetic */ Variable b;

        private c(Variable r2) {
            this.b = r2;
            super(r2, null);
        }

        /* synthetic */ c(Variable r1, a r2) {
            this(r1);
        }

        @Override // org.msgpack.value.s
        public byte[] asByteArray() {
            return (byte[]) Variable.D(this.b);
        }

        @Override // org.msgpack.value.Variable.d
        public String toString() {
            byte[] r0 = (byte[]) Variable.D(this.b);
            return org.msgpack.core.b.a.newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE).decode(ByteBuffer.wrap(r0)).toString();
        L5:
            e = move-exception;
            throw new MessageStringCodingException(e);
        }
    }

    private abstract class d implements u {
        final /* synthetic */ Variable a;

        private d(Variable r1) {
            this.a = r1;
        }

        /* synthetic */ d(Variable r1, a r2) {
            this(r1);
        }

        @Override // org.msgpack.value.u
        public org.msgpack.value.e A() {
            throw new MessageTypeCastException();
        }

        @Override // org.msgpack.value.u
        public boolean a() {
            return i().isBinaryType();
        }

        @Override // org.msgpack.value.u
        public q b() {
            throw new MessageTypeCastException();
        }

        @Override // org.msgpack.value.u
        public p d() {
            throw new MessageTypeCastException();
        }

        @Override // org.msgpack.value.u
        public boolean e() {
            return i().isStringType();
        }

        @Override // org.msgpack.value.u
        public boolean equals(Object r2) {
            return this.a.equals(r2);
        }

        @Override // org.msgpack.value.u
        public boolean g() {
            return i().isFloatType();
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @Override // org.msgpack.value.u
        public org.msgpack.value.d k() {
            throw new MessageTypeCastException();
        }

        @Override // org.msgpack.value.u
        public org.msgpack.value.b l() {
            throw new MessageTypeCastException();
        }

        @Override // org.msgpack.value.u
        public boolean m() {
            return i().isArrayType();
        }

        @Override // org.msgpack.value.u
        public boolean n() {
            return i().isBooleanType();
        }

        @Override // org.msgpack.value.u
        public t o() {
            throw new MessageTypeCastException();
        }

        @Override // org.msgpack.value.u
        public org.msgpack.value.c p() {
            throw new MessageTypeCastException();
        }

        @Override // org.msgpack.value.u
        public org.msgpack.value.a q() {
            throw new MessageTypeCastException();
        }

        @Override // org.msgpack.value.u
        public boolean r() {
            return i().isRawType();
        }

        @Override // org.msgpack.value.u
        public boolean s() {
            return i().isNilType();
        }

        @Override // org.msgpack.value.u
        public String toJson() {
            return this.a.toJson();
        }

        public String toString() {
            return this.a.toString();
        }

        @Override // org.msgpack.value.u
        public boolean x() {
            return i().isExtensionType();
        }

        @Override // org.msgpack.value.u
        public boolean y() {
            return i().isIntegerType();
        }

        @Override // org.msgpack.value.u
        public boolean z() {
            return i().isMapType();
        }
    }

    private class e extends d implements org.msgpack.value.a {
        final /* synthetic */ Variable b;

        private e(Variable r2) {
            this.b = r2;
            super(r2, null);
        }

        /* synthetic */ e(Variable r1, a r2) {
            this(r1);
        }

        public org.msgpack.value.f B() {
            return v.a(C());
        }

        public List<u> C() {
            return (List) Variable.D(this.b);
        }

        @Override // org.msgpack.value.u
        public /* bridge */ /* synthetic */ o h() {
            return B();
        }

        @Override // org.msgpack.value.u
        public ValueType i() {
            return ValueType.ARRAY;
        }

        @Override // org.msgpack.value.a, java.lang.Iterable
        public Iterator<u> iterator() {
            return C().iterator();
        }

        @Override // org.msgpack.value.Variable.d, org.msgpack.value.u
        public org.msgpack.value.a q() {
            return this;
        }

        @Override // org.msgpack.value.a
        public int size() {
            return C().size();
        }
    }

    private class f extends c implements org.msgpack.value.b {
        final /* synthetic */ Variable c;

        private f(Variable r2) {
            this.c = r2;
            super(r2, null);
        }

        /* synthetic */ f(Variable r1, a r2) {
            this(r1);
        }

        public org.msgpack.value.g B() {
            return v.c(asByteArray());
        }

        @Override // org.msgpack.value.u
        public /* bridge */ /* synthetic */ o h() {
            return B();
        }

        @Override // org.msgpack.value.u
        public ValueType i() {
            return ValueType.BINARY;
        }

        @Override // org.msgpack.value.Variable.d, org.msgpack.value.u
        public org.msgpack.value.b l() {
            return this;
        }
    }

    private class g extends d implements org.msgpack.value.c {
        final /* synthetic */ Variable b;

        private g(Variable r2) {
            this.b = r2;
            super(r2, null);
        }

        /* synthetic */ g(Variable r1, a r2) {
            this(r1);
        }

        public org.msgpack.value.h B() {
            return v.e(w());
        }

        @Override // org.msgpack.value.u
        public /* bridge */ /* synthetic */ o h() {
            return B();
        }

        @Override // org.msgpack.value.u
        public ValueType i() {
            return ValueType.BOOLEAN;
        }

        @Override // org.msgpack.value.Variable.d, org.msgpack.value.u
        public org.msgpack.value.c p() {
            return this;
        }

        @Override // org.msgpack.value.c
        public boolean w() {
            if (Variable.B(this.b) != 1) goto L5;
            return true;
        L5:
            return false;
        }
    }

    private class h extends d implements org.msgpack.value.d {
        final /* synthetic */ Variable b;

        private h(Variable r2) {
            this.b = r2;
            super(r2, null);
        }

        /* synthetic */ h(Variable r1, a r2) {
            this(r1);
        }

        public org.msgpack.value.i B() {
            return (org.msgpack.value.i) Variable.D(this.b);
        }

        @Override // org.msgpack.value.d
        public byte[] getData() {
            return ((org.msgpack.value.i) Variable.D(this.b)).getData();
        }

        @Override // org.msgpack.value.d
        public byte getType() {
            return ((org.msgpack.value.i) Variable.D(this.b)).getType();
        }

        @Override // org.msgpack.value.u
        public /* bridge */ /* synthetic */ o h() {
            return B();
        }

        @Override // org.msgpack.value.u
        public ValueType i() {
            return ValueType.EXTENSION;
        }

        @Override // org.msgpack.value.Variable.d, org.msgpack.value.u
        public org.msgpack.value.d k() {
            return this;
        }
    }

    private class i extends b implements org.msgpack.value.e {
        final /* synthetic */ Variable c;

        private i(Variable r2) {
            this.c = r2;
            super(r2, null);
        }

        /* synthetic */ i(Variable r1, a r2) {
            this(r1);
        }

        @Override // org.msgpack.value.Variable.d, org.msgpack.value.u
        public org.msgpack.value.e A() {
            return this;
        }

        public org.msgpack.value.j B() {
            return v.g(Variable.E(this.c));
        }

        @Override // org.msgpack.value.u
        public /* bridge */ /* synthetic */ o h() {
            return B();
        }

        @Override // org.msgpack.value.u
        public ValueType i() {
            return ValueType.FLOAT;
        }
    }

    private class j extends b implements p {
        final /* synthetic */ Variable c;

        private j(Variable r2) {
            this.c = r2;
            super(r2, null);
        }

        /* synthetic */ j(Variable r1, a r2) {
            this(r1);
        }

        public org.msgpack.value.k B() {
            if (Variable.C(this.c) != Type.BIG_INTEGER) goto L7;
            return v.i((BigInteger) Variable.D(this.c));
        L7:
            return v.h(Variable.B(this.c));
        }

        public boolean C() {
            if (Variable.C(this.c) != Type.BIG_INTEGER) goto L6;
            return false;
        L6:
            if ((-2147483648L) <= Variable.B(this.c)) goto L8;
            return false;
        L8:
            if (Variable.B(this.c) > 2147483647L) goto L12;
            return true;
        L12:
            return false;
        }

        @Override // org.msgpack.value.p
        public boolean c() {
            if (Variable.C(this.c) != Type.BIG_INTEGER) goto L6;
            return false;
        L6:
            return true;
        }

        @Override // org.msgpack.value.Variable.d, org.msgpack.value.u
        public p d() {
            return this;
        }

        @Override // org.msgpack.value.u
        public /* bridge */ /* synthetic */ o h() {
            return B();
        }

        @Override // org.msgpack.value.u
        public ValueType i() {
            return ValueType.INTEGER;
        }

        @Override // org.msgpack.value.p
        public int u() {
            if (C() == false) goto L7;
            return (int) Variable.B(this.c);
        L7:
            throw new MessageIntegerOverflowException(Variable.B(this.c));
        }
    }

    private class k extends d implements q {
        final /* synthetic */ Variable b;

        private k(Variable r2) {
            this.b = r2;
            super(r2, null);
        }

        /* synthetic */ k(Variable r1, a r2) {
            this(r1);
        }

        public org.msgpack.value.l B() {
            return v.j(f());
        }

        @Override // org.msgpack.value.Variable.d, org.msgpack.value.u
        public q b() {
            return this;
        }

        @Override // org.msgpack.value.q
        public Map<u, u> f() {
            return (Map) Variable.D(this.b);
        }

        @Override // org.msgpack.value.u
        public /* bridge */ /* synthetic */ o h() {
            return B();
        }

        @Override // org.msgpack.value.u
        public ValueType i() {
            return ValueType.MAP;
        }
    }

    private class l extends d {
        final /* synthetic */ Variable b;

        private l(Variable r2) {
            this.b = r2;
            super(r2, null);
        }

        /* synthetic */ l(Variable r1, a r2) {
            this(r1);
        }

        public org.msgpack.value.m B() {
            return v.l();
        }

        @Override // org.msgpack.value.u
        public /* bridge */ /* synthetic */ o h() {
            return B();
        }

        @Override // org.msgpack.value.u
        public ValueType i() {
            return ValueType.NIL;
        }
    }

    private class m extends c implements t {
        final /* synthetic */ Variable c;

        private m(Variable r2) {
            this.c = r2;
            super(r2, null);
        }

        /* synthetic */ m(Variable r1, a r2) {
            this(r1);
        }

        public n B() {
            return v.m((byte[]) Variable.D(this.c));
        }

        @Override // org.msgpack.value.u
        public /* bridge */ /* synthetic */ o h() {
            return B();
        }

        @Override // org.msgpack.value.u
        public ValueType i() {
            return ValueType.STRING;
        }

        @Override // org.msgpack.value.Variable.d, org.msgpack.value.u
        public t o() {
            return this;
        }
    }

    static {
        p = BigInteger.valueOf(Long.MIN_VALUE);
        q = BigInteger.valueOf(Long.MAX_VALUE);
    }

    public Variable() {
        a r1 = null;
        this.a = new l(this, r1);
        this.b = new g(this, r1);
        this.c = new j(this, r1);
        this.d = new i(this, r1);
        this.f = new f(this, r1);
        this.g = new m(this, r1);
        this.h = new e(this, r1);
        this.i = new k(this, r1);
        this.j = new h(this, r1);
        N();
    }

    static /* synthetic */ long B(Variable r2) {
        return r2.l;
    }

    static /* synthetic */ Type C(Variable r0) {
        return r0.k;
    }

    static /* synthetic */ Object D(Variable r0) {
        return r0.n;
    }

    static /* synthetic */ double E(Variable r2) {
        return r2.m;
    }

    @Override // org.msgpack.value.u
    public org.msgpack.value.e A() {
        if (g() == false) goto L7;
        return (org.msgpack.value.e) this.o;
    L7:
        throw new MessageTypeCastException();
    }

    public Variable F(List<u> r2) {
        this.k = Type.LIST;
        this.o = this.h;
        this.n = r2;
        return this;
    }

    public Variable G(byte[] r2) {
        this.k = Type.BYTE_ARRAY;
        this.o = this.f;
        this.n = r2;
        return this;
    }

    public Variable H(boolean r3) {
        this.k = Type.BOOLEAN;
        this.o = this.b;
        if (r3 == false) goto L5;
        long r0 = 1;
    L6:
        this.l = r0;
        return this;
    L5:
        r0 = 0;
        goto L6
    }

    public Variable I(byte r2, byte[] r3) {
        this.k = Type.EXTENSION;
        this.o = this.j;
        this.n = v.f(r2, r3);
        return this;
    }

    public Variable J(double r2) {
        this.k = Type.DOUBLE;
        this.o = this.d;
        this.m = r2;
        this.l = (long) r2;
        return this;
    }

    public Variable K(long r2) {
        this.k = Type.LONG;
        this.o = this.c;
        this.l = r2;
        return this;
    }

    public Variable L(BigInteger r3) {
        if (r3.compareTo(p) >= 0) goto L5;
    L7:
        this.k = Type.BIG_INTEGER;
        this.o = this.c;
        this.n = r3;
    L8:
        return this;
    L5:
        if (r3.compareTo(q) > 0) goto L7;
        this.k = Type.LONG;
        this.o = this.c;
        this.l = r3.longValue();
        goto L8
    }

    public Variable M(Map<u, u> r2) {
        this.k = Type.MAP;
        this.o = this.i;
        this.n = r2;
        return this;
    }

    public Variable N() {
        this.k = Type.NULL;
        this.o = this.a;
        return this;
    }

    public Variable O(byte[] r2) {
        this.k = Type.RAW_STRING;
        this.o = this.g;
        this.n = r2;
        return this;
    }

    @Override // org.msgpack.value.u
    public boolean a() {
        return i().isBinaryType();
    }

    @Override // org.msgpack.value.u
    public q b() {
        if (z() == false) goto L7;
        return (q) this.o;
    L7:
        throw new MessageTypeCastException();
    }

    @Override // org.msgpack.value.u
    public p d() {
        if (y() == false) goto L7;
        return (p) this.o;
    L7:
        throw new MessageTypeCastException();
    }

    @Override // org.msgpack.value.u
    public boolean e() {
        return i().isStringType();
    }

    @Override // org.msgpack.value.u
    public boolean equals(Object r2) {
        return h().equals(r2);
    }

    @Override // org.msgpack.value.u
    public boolean g() {
        return i().isFloatType();
    }

    @Override // org.msgpack.value.u
    public o h() {
        return this.o.h();
    }

    public int hashCode() {
        return h().hashCode();
    }

    @Override // org.msgpack.value.u
    public ValueType i() {
        return this.k.getValueType();
    }

    @Override // org.msgpack.value.u
    public org.msgpack.value.d k() {
        if (x() == false) goto L7;
        return (org.msgpack.value.d) this.o;
    L7:
        throw new MessageTypeCastException();
    }

    @Override // org.msgpack.value.u
    public org.msgpack.value.b l() {
        if (a() == false) goto L7;
        return (org.msgpack.value.b) this.o;
    L7:
        throw new MessageTypeCastException();
    }

    @Override // org.msgpack.value.u
    public boolean m() {
        return i().isArrayType();
    }

    @Override // org.msgpack.value.u
    public boolean n() {
        return i().isBooleanType();
    }

    @Override // org.msgpack.value.u
    public t o() {
        if (e() == false) goto L7;
        return (t) this.o;
    L7:
        throw new MessageTypeCastException();
    }

    @Override // org.msgpack.value.u
    public org.msgpack.value.c p() {
        if (n() == false) goto L7;
        return (org.msgpack.value.c) this.o;
    L7:
        throw new MessageTypeCastException();
    }

    @Override // org.msgpack.value.u
    public org.msgpack.value.a q() {
        if (m() == false) goto L7;
        return (org.msgpack.value.a) this.o;
    L7:
        throw new MessageTypeCastException();
    }

    @Override // org.msgpack.value.u
    public boolean r() {
        return i().isRawType();
    }

    @Override // org.msgpack.value.u
    public boolean s() {
        return i().isNilType();
    }

    @Override // org.msgpack.value.u
    public String toJson() {
        return h().toJson();
    }

    public String toString() {
        return h().toString();
    }

    @Override // org.msgpack.value.u
    public boolean x() {
        return i().isExtensionType();
    }

    @Override // org.msgpack.value.u
    public boolean y() {
        return i().isIntegerType();
    }

    @Override // org.msgpack.value.u
    public boolean z() {
        return i().isMapType();
    }
}
