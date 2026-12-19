package org.msgpack.core;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.HashMap;
import org.msgpack.core.buffer.MessageBuffer;
import org.msgpack.core.buffer.MessageBufferInput;
import org.msgpack.value.ValueType;
import org.msgpack.value.Variable;
import org.msgpack.value.o;
import org.msgpack.value.u;
import org.msgpack.value.v;

/* JADX INFO: loaded from: classes12.dex */
public class c implements Closeable {
    private static final MessageBuffer n = null;
    private final boolean a;
    private final boolean b;
    private final CodingErrorAction c;
    private final CodingErrorAction d;
    private final int f;
    private final int g;
    private MessageBufferInput h;
    private MessageBuffer i;
    private int j;
    private long k;
    private final MessageBuffer l;
    private int m;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[ValueType.values().length];
            b = r0;
            r0[ValueType.NIL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L58
        L129:
            b[ValueType.BOOLEAN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L59
        L157:
            b[ValueType.INTEGER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L60
        L167:
            b[ValueType.FLOAT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L61
        L175:
            b[ValueType.STRING.ordinal()] = 5;     // Catch: NoSuchFieldError -> L62
        L111:
            b[ValueType.BINARY.ordinal()] = 6;     // Catch: NoSuchFieldError -> L63
        L113:
            b[ValueType.ARRAY.ordinal()] = 7;     // Catch: NoSuchFieldError -> L64
        L143:
            b[ValueType.MAP.ordinal()] = 8;     // Catch: NoSuchFieldError -> L65
        L149:
            b[ValueType.EXTENSION.ordinal()] = 9;     // Catch: NoSuchFieldError -> L66
        L20:
            int[] r9 = new int[MessageFormat.values().length];
            a = r9;
            r9[MessageFormat.POSFIXINT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L67
        L187:
            a[MessageFormat.NEGFIXINT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L68
        L123:
            a[MessageFormat.BOOLEAN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L69
        L135:
            a[MessageFormat.NIL.ordinal()] = 4;     // Catch: NoSuchFieldError -> L70
        L141:
            a[MessageFormat.FIXMAP.ordinal()] = 5;     // Catch: NoSuchFieldError -> L71
        L155:
            a[MessageFormat.FIXARRAY.ordinal()] = 6;     // Catch: NoSuchFieldError -> L72
        L181:
            a[MessageFormat.FIXSTR.ordinal()] = 7;     // Catch: NoSuchFieldError -> L73
        L191:
            a[MessageFormat.INT8.ordinal()] = 8;     // Catch: NoSuchFieldError -> L74
        L105:
            a[MessageFormat.UINT8.ordinal()] = 9;     // Catch: NoSuchFieldError -> L75
        L133:
            a[MessageFormat.INT16.ordinal()] = 10;     // Catch: NoSuchFieldError -> L76
        L139:
            a[MessageFormat.UINT16.ordinal()] = 11;     // Catch: NoSuchFieldError -> L77
        L165:
            a[MessageFormat.INT32.ordinal()] = 12;     // Catch: NoSuchFieldError -> L78
        L171:
            a[MessageFormat.UINT32.ordinal()] = 13;     // Catch: NoSuchFieldError -> L79
        L109:
            a[MessageFormat.FLOAT32.ordinal()] = 14;     // Catch: NoSuchFieldError -> L80
        L117:
            a[MessageFormat.INT64.ordinal()] = 15;     // Catch: NoSuchFieldError -> L81
        L147:
            a[MessageFormat.UINT64.ordinal()] = 16;     // Catch: NoSuchFieldError -> L82
        L153:
            a[MessageFormat.FLOAT64.ordinal()] = 17;     // Catch: NoSuchFieldError -> L83
        L179:
            a[MessageFormat.BIN8.ordinal()] = 18;     // Catch: NoSuchFieldError -> L84
        L185:
            a[MessageFormat.STR8.ordinal()] = 19;     // Catch: NoSuchFieldError -> L85
        L121:
            a[MessageFormat.BIN16.ordinal()] = 20;     // Catch: NoSuchFieldError -> L86
        L127:
            a[MessageFormat.STR16.ordinal()] = 21;     // Catch: NoSuchFieldError -> L87
        L159:
            a[MessageFormat.BIN32.ordinal()] = 22;     // Catch: NoSuchFieldError -> L88
        L161:
            a[MessageFormat.STR32.ordinal()] = 23;     // Catch: NoSuchFieldError -> L89
        L189:
            a[MessageFormat.FIXEXT1.ordinal()] = 24;     // Catch: NoSuchFieldError -> L90
        L103:
            a[MessageFormat.FIXEXT2.ordinal()] = 25;     // Catch: NoSuchFieldError -> L91
        L131:
            a[MessageFormat.FIXEXT4.ordinal()] = 26;     // Catch: NoSuchFieldError -> L92
        L137:
            a[MessageFormat.FIXEXT8.ordinal()] = 27;     // Catch: NoSuchFieldError -> L93
        L163:
            a[MessageFormat.FIXEXT16.ordinal()] = 28;     // Catch: NoSuchFieldError -> L94
        L169:
            a[MessageFormat.EXT8.ordinal()] = 29;     // Catch: NoSuchFieldError -> L95
        L107:
            a[MessageFormat.EXT16.ordinal()] = 30;     // Catch: NoSuchFieldError -> L96
        L115:
            a[MessageFormat.EXT32.ordinal()] = 31;     // Catch: NoSuchFieldError -> L97
        L145:
            a[MessageFormat.ARRAY16.ordinal()] = 32;     // Catch: NoSuchFieldError -> L98
        L151:
            a[MessageFormat.ARRAY32.ordinal()] = 33;     // Catch: NoSuchFieldError -> L99
        L177:
            a[MessageFormat.MAP16.ordinal()] = 34;     // Catch: NoSuchFieldError -> L100
        L183:
            a[MessageFormat.MAP32.ordinal()] = 35;     // Catch: NoSuchFieldError -> L101
        L119:
            a[MessageFormat.NEVER_USED.ordinal()] = 36;     // Catch: NoSuchFieldError -> L102
            return;
        }
    }

    static {
        n = MessageBuffer.wrap(new byte[0]);
    }

    protected c(MessageBufferInput r2, b.c r3) {
        this.i = n;
        this.l = MessageBuffer.allocate(8);
        this.h = (MessageBufferInput) d.d(r2, "MessageBufferInput is null");
        this.a = r3.g();
        this.b = r3.f();
        this.c = r3.c();
        this.d = r3.e();
        this.f = r3.i();
        this.g = r3.h();
    }

    private int B(byte r1) throws IOException {
        switch(r1) {
            case -39: goto L10;
            case -38: goto L8;
            case -37: goto L6;
            default: goto L3;
        };
    L3:
        return -1;
    L6:
        return m();
    L8:
        return k();
    L10:
        return n();
    }

    private static MessagePackException C(String r5, byte r6) {
        MessageFormat r0 = MessageFormat.valueOf(r6);
        if (r0 == MessageFormat.NEVER_USED) goto L5;
        String r1 = r0.getValueType().name();
        return new MessageTypeException(String.format("Expected %s, but got %s (%02x)", new Object[]{r5, r1.substring(0, 1) + r1.substring(1).toLowerCase(), Byte.valueOf(r6)}));
    L5:
        return new MessageNeverUsedFormatException(String.format("Expected %s, but encountered 0xC1 \"NEVER_USED\" byte", new Object[]{r5}));
    }

    private boolean a() throws IOException {
    L3:
        if (this.i.size() > this.j) goto L8;
        MessageBuffer r0 = this.h.next();
        if (r0 == null) goto L6;
        this.k += (long) this.i.size();
        this.i = r0;
        this.j = 0;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    private MessageBuffer b() throws IOException {
        MessageBuffer r0 = this.h.next();
        if (r0 == null) goto L7;
        this.k += (long) this.i.size();
        return r0;
    L7:
        throw new MessageInsufficientBufferException();
    }

    private void d() throws IOException {
        this.i = b();
        this.j = 0;
    }

    private static MessageSizeException e(int r4) {
        return new MessageSizeException(((long) (r4 & Integer.MAX_VALUE)) + 2147483648L);
    }

    private static MessageIntegerOverflowException g(long r2) {
        return new MessageIntegerOverflowException(BigInteger.valueOf((r2 + Long.MAX_VALUE) + 1).setBit(63));
    }

    private MessageBuffer h(int r6) throws IOException {
        int r0 = this.i.size();
        int r1 = this.j;
        int r2 = r0 - r1;
        if (r2 < r6) goto L7;
        this.m = r1;
        this.j = r1 + r6;
        return this.i;
    L7:
        if (r2 <= 0) goto L9;
        this.l.putMessageBuffer(0, this.i, r1, r2);
        r6 = r6 - r2;
        int r3 = r2 + 0;
    L10:
        d();
        int r4 = this.i.size();
        if (r4 >= r6) goto L12;
        this.l.putMessageBuffer(r3, this.i, 0, r4);
        r6 = r6 - r4;
        r3 = r3 + r4;
        goto L10
    L12:
        this.l.putMessageBuffer(r3, this.i, 0, r6);
        this.j = r6;
        this.m = 0;
        return this.l;
    L9:
        r3 = 0;
        goto L10
    }

    private double i() throws IOException {
        return h(8).getDouble(this.m);
    }

    private float j() throws IOException {
        return h(4).getFloat(this.m);
    }

    private int k() throws IOException {
        return readShort() & 65535;
    }

    private int m() throws IOException {
        int r0 = readInt();
        if (r0 < 0) goto L6;
        return r0;
    L6:
        throw e(r0);
    }

    private int n() throws IOException {
        return readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private byte readByte() throws IOException {
        int r0 = this.i.size();
        int r1 = this.j;
        if (r0 <= r1) goto L6;
        byte r2 = this.i.getByte(r1);
        this.j++;
        return r2;
    L6:
        d();
        if (this.i.size() <= 0) goto L11;
        byte r3 = this.i.getByte(0);
        this.j = 1;
        return r3;
    L11:
        return readByte();
    }

    private int readInt() throws IOException {
        return h(4).getInt(this.m);
    }

    private long readLong() throws IOException {
        return h(8).getLong(this.m);
    }

    private short readShort() throws IOException {
        return h(2).getShort(this.m);
    }

    private int w(byte r1) throws IOException {
        switch(r1) {
            case -60: goto L10;
            case -59: goto L8;
            case -58: goto L6;
            default: goto L3;
        };
    L3:
        return -1;
    L6:
        return m();
    L8:
        return k();
    L10:
        return n();
    }

    public int K() throws IOException {
        byte r0 = readByte();
        if (b.a.c(r0) == false) goto L7;
        return r0 & 15;
    L7:
        if (r0 == (-36)) goto L15;
        if (r0 != (-35)) goto L13;
        return m();
    L13:
        throw C("Array", r0);
    L15:
        return k();
    }

    public BigInteger O() throws IOException {
        byte r0 = readByte();
        if (b.a.a(r0) == true) goto L5;
        switch(r0) {
            case -52: goto L32;
            case -51: goto L30;
            case -50: goto L23;
            case -49: goto L17;
            case -48: goto L16;
            case -47: goto L14;
            case -46: goto L12;
            case -45: goto L10;
            default: goto L8;
        };
    L17:
        long r1 = readLong();
        if (r1 >= 0) goto L22;
        return BigInteger.valueOf((r1 + Long.MAX_VALUE) + 1).setBit(63);
    L22:
        return BigInteger.valueOf(r1);
    L23:
        int r2 = readInt();
        if (r2 >= 0) goto L28;
        return BigInteger.valueOf(((long) (r2 & Integer.MAX_VALUE)) + 2147483648L);
    L28:
        return BigInteger.valueOf(r2);
    L8:
        throw C("Integer", r0);
    L10:
        return BigInteger.valueOf(readLong());
    L12:
        return BigInteger.valueOf(readInt());
    L14:
        return BigInteger.valueOf(readShort());
    L16:
        return BigInteger.valueOf(readByte());
    L30:
        return BigInteger.valueOf(readShort() & 65535);
    L32:
        return BigInteger.valueOf(readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L5:
        return BigInteger.valueOf(r0);
    }

    public int Q() throws IOException {
        byte r0 = readByte();
        if (b.a.e(r0) == true) goto L5;
        int r1 = w(r0);
        if (r1 < 0) goto L10;
        return r1;
    L10:
        if (this.a == false) goto L15;
        int r2 = B(r0);
        if (r2 < 0) goto L15;
        return r2;
    L15:
        throw C("Binary", r0);
    L5:
        return r0 & 31;
    }

    public boolean R() throws IOException {
        byte r0 = readByte();
        if (r0 != (-62)) goto L7;
        return false;
    L7:
        if (r0 != (-61)) goto L11;
        return true;
    L11:
        throw C("boolean", r0);
    }

    public double V() throws IOException {
        byte r0 = readByte();
        if (r0 == (-54)) goto L11;
        if (r0 != (-53)) goto L9;
        return i();
    L9:
        throw C("Float", r0);
    L11:
        return j();
    }

    public org.msgpack.core.a W() throws IOException {
        byte r0 = readByte();
        switch(r0) {
            case -57: goto L25;
            case -56: goto L23;
            case -55: goto L17;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case -44: goto L16;
            case -43: goto L14;
            case -42: goto L12;
            case -41: goto L10;
            case -40: goto L8;
            default: goto L6;
        };
    L6:
        throw C("Ext", r0);
    L8:
        return new org.msgpack.core.a(readByte(), 16);
    L10:
        return new org.msgpack.core.a(readByte(), 8);
    L12:
        return new org.msgpack.core.a(readByte(), 4);
    L14:
        return new org.msgpack.core.a(readByte(), 2);
    L16:
        return new org.msgpack.core.a(readByte(), 1);
    L17:
        MessageBuffer r1 = h(5);
        int r2 = r1.getInt(this.m);
        if (r2 < 0) goto L22;
        return new org.msgpack.core.a(r1.getByte(this.m + 4), r2);
    L22:
        throw e(r2);
    L23:
        MessageBuffer r3 = h(3);
        int r4 = r3.getShort(this.m) & 65535;
        return new org.msgpack.core.a(r3.getByte(this.m + 2), r4);
    L25:
        MessageBuffer r5 = h(2);
        int r6 = r5.getByte(this.m) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return new org.msgpack.core.a(r5.getByte(this.m + 1), r6);
    }

    public long a0() throws IOException {
        byte r0 = readByte();
        if (b.a.a(r0) == true) goto L5;
        switch(r0) {
            case -52: goto L31;
            case -51: goto L29;
            case -50: goto L22;
            case -49: goto L17;
            case -48: goto L16;
            case -47: goto L14;
            case -46: goto L12;
            case -45: goto L10;
            default: goto L8;
        };
    L17:
        long r1 = readLong();
        if (r1 < 0) goto L21;
        return r1;
    L21:
        throw g(r1);
    L22:
        int r2 = readInt();
        if (r2 >= 0) goto L27;
        return ((long) (r2 & Integer.MAX_VALUE)) + 2147483648L;
    L27:
        return r2;
    L8:
        throw C("Integer", r0);
    L10:
        return readLong();
    L12:
        return readInt();
    L14:
        return readShort();
    L16:
        return readByte();
    L29:
        return readShort() & 65535;
    L31:
        return readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L5:
        return r0;
    }

    public int b0() throws IOException {
        byte r0 = readByte();
        if (b.a.d(r0) == false) goto L7;
        return r0 & 15;
    L7:
        if (r0 == (-34)) goto L15;
        if (r0 != (-33)) goto L13;
        return m();
    L13:
        throw C("Map", r0);
    L15:
        return k();
    }

    public MessageFormat c() throws IOException {
        if (a() == false) goto L7;
        return MessageFormat.valueOf(this.i.getByte(this.j));
    L7:
        throw new MessageInsufficientBufferException();
    }

    public int c0() throws IOException {
        byte r0 = readByte();
        if (b.a.e(r0) == true) goto L5;
        int r1 = B(r0);
        if (r1 < 0) goto L10;
        return r1;
    L10:
        if (this.b == false) goto L15;
        int r2 = w(r0);
        if (r2 < 0) goto L15;
        return r2;
    L15:
        throw C("String", r0);
    L5:
        return r0 & 31;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i = n;
        this.j = 0;
        this.h.close();
    }

    public o d0() throws IOException {
        MessageFormat r0 = c();
        int r2 = 0;
        switch(a.b[r0.getValueType().ordinal()]) {
            case 1: goto L32;
            case 2: goto L31;
            case 3: goto L25;
            case 4: goto L23;
            case 5: goto L21;
            case 6: goto L19;
            case 7: goto L13;
            case 8: goto L8;
            case 9: goto L6;
            default: goto L5;
        };
    L6:
        org.msgpack.core.a r1 = W();
        return v.f(r1.b(), v(r1.a()));
    L8:
        int r3 = b0() * 2;
        u[] r4 = new u[r3];
    L9:
        if (r2 >= r3) goto L12;
        r4[r2] = d0();
        int r5 = r2 + 1;
        r4[r5] = d0();
        r2 = r5 + 1;
        goto L9
    L12:
        return v.k(r4, true);
    L13:
        int r6 = K();
        u[] r7 = new u[r6];
    L14:
        if (r2 >= r6) goto L17;
        r7[r2] = d0();
        r2 = r2 + 1;
        goto L14
    L17:
        return v.b(r7, true);
    L32:
        readByte();
        return v.l();
    L5:
        throw new MessageNeverUsedFormatException("Unknown value type");
    L19:
        return v.d(v(Q()), true);
    L21:
        return v.n(v(c0()), true);
    L23:
        return v.g(V());
    L25:
        if (a.a[r0.ordinal()] == 16) goto L29;
        return v.h(a0());
    L29:
        return v.i(O());
    L31:
        return v.e(R());
    }

    public Variable e0(Variable r6) throws IOException {
        MessageFormat r0 = c();
        int r2 = 0;
        switch(a.b[r0.getValueType().ordinal()]) {
            case 1: goto L32;
            case 2: goto L30;
            case 3: goto L25;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L13;
            case 8: goto L8;
            case 9: goto L6;
            default: goto L5;
        };
    L6:
        org.msgpack.core.a r1 = W();
        r6.I(r1.b(), v(r1.a()));
        return r6;
    L8:
        int r3 = b0();
        HashMap r4 = new HashMap();
    L9:
        if (r2 >= r3) goto L11;
        r4.put(d0(), d0());
        r2 = r2 + 1;
        goto L9
    L11:
        r6.M(r4);
        return r6;
    L13:
        int r5 = K();
        ArrayList r7 = new ArrayList(r5);
    L14:
        if (r2 >= r5) goto L16;
        r7.add(d0());
        r2 = r2 + 1;
        goto L14
    L16:
        r6.F(r7);
        return r6;
    L18:
        r6.G(v(Q()));
        return r6;
    L20:
        r6.O(v(c0()));
        return r6;
    L22:
        r6.J(V());
        return r6;
    L30:
        r6.H(R());
        return r6;
    L32:
        readByte();
        r6.N();
        return r6;
    L5:
        throw new MessageFormatException("Unknown value type");
    L25:
        if (a.a[r0.ordinal()] == 16) goto L28;
        r6.K(a0());
        return r6;
    L28:
        r6.L(O());
        return r6;
    }

    public void p(MessageBuffer r4, int r5, int r6) throws IOException {
    L2:
        int r0 = this.i.size();
        int r1 = this.j;
        int r2 = r0 - r1;
        if (r2 >= r6) goto L4;
        r4.putMessageBuffer(r5, this.i, r1, r2);
        r5 = r5 + r2;
        r6 = r6 - r2;
        this.j += r2;
        d();
        goto L2
    L4:
        r4.putMessageBuffer(r5, this.i, r1, r6);
        this.j += r6;
    }

    public void s(byte[] r3) throws IOException {
        u(r3, 0, r3.length);
    }

    public void u(byte[] r1, int r2, int r3) throws IOException {
        p(MessageBuffer.wrap(r1), r2, r3);
    }

    public byte[] v(int r1) throws IOException {
        byte[] r2 = new byte[r1];
        s(r2);
        return r2;
    }
}
