package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class ExifInterface {
    static final byte[] A = null;
    private static final byte[] B = null;
    private static final byte[] C = null;
    private static final byte[] D = null;
    private static final byte[] E = null;
    private static final byte[] F = null;
    private static final byte[] G = null;
    private static final byte[] H = null;
    private static final byte[] I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final byte[] f813J = null;
    private static final byte[] K = null;
    private static final byte[] L = null;
    private static final byte[] M = null;
    private static final byte[] N = null;
    private static final byte[] O = null;
    private static final byte[] P = null;
    private static final byte[] Q = null;
    private static final byte[] R = null;
    private static final byte[] S = null;
    private static SimpleDateFormat T;
    private static SimpleDateFormat U;
    static final String[] V = null;
    static final int[] W = null;
    static final byte[] X = null;
    private static final d[] Y = null;
    private static final d[] Z = null;
    private static final d[] a0 = null;
    private static final d[] b0 = null;
    private static final d[] c0 = null;
    private static final d d0 = null;
    private static final d[] e0 = null;
    private static final d[] f0 = null;
    private static final d[] g0 = null;
    private static final d[] h0 = null;
    static final d[][] i0 = null;
    private static final d[] j0 = null;
    private static final HashMap<Integer, d>[] k0 = null;
    private static final HashMap<String, d>[] l0 = null;
    private static final HashSet<String> m0 = null;
    private static final HashMap<Integer, Integer> n0 = null;
    static final Charset o0 = null;
    static final byte[] p0 = null;
    private static final byte[] q0 = null;
    private static final Pattern r0 = null;
    private static final Pattern s0 = null;
    private static final Pattern t0 = null;
    private static final boolean u = false;
    private static final Pattern u0 = null;
    private static final List<Integer> v = null;
    private static final List<Integer> w = null;
    public static final int[] x = null;
    public static final int[] y = null;
    public static final int[] z = null;
    private String a;
    private FileDescriptor b;
    private AssetManager.AssetInputStream c;
    private int d;
    private boolean e;
    private final HashMap<String, c>[] f;
    private Set<Integer> g;
    private ByteOrder h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private byte[] n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private boolean t;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ExifStreamType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IfdType {
    }

    class a extends MediaDataSource {
        long a;
        final /* synthetic */ f b;
        final /* synthetic */ ExifInterface c;

        a(ExifInterface r1, f r2) {
            this.c = r1;
            this.b = r2;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        public long getSize() throws IOException {
            return -1;
        }

        public int readAt(long r7, byte[] r9, int r10, int r11) throws IOException {
            if (r11 != 0) goto L6;
            return 0;
        L6:
            if (r7 >= 0) goto L26;
            return -1;
        L26:
            long r3 = this.a;     // Catch: IOException -> L25
            if (r3 == r7) goto L17;
            if (r3 >= 0) goto L13;
        L15:
            this.b.e(r7);     // Catch: IOException -> L25
            this.a = r7;     // Catch: IOException -> L25
            goto L17
        L13:
            if (r7 < (r3 + ((long) this.b.available()))) goto L15;
            return -1;
        L17:
            if (r11 <= this.b.available()) goto L19;
            r11 = this.b.available();     // Catch: IOException -> L25
        L19:
            int r8 = this.b.read(r9, r10, r11);     // Catch: IOException -> L25
            if (r8 < 0) goto L23;
            this.a += (long) r8;     // Catch: IOException -> L25
            return r8;
        L23:
            this.a = -1;
            return -1;
        }
    }

    private static class b extends InputStream implements DataInput {
        private static final ByteOrder f = null;
        private static final ByteOrder g = null;
        final DataInputStream a;
        private ByteOrder b;
        int c;
        private byte[] d;

        static {
            f = ByteOrder.LITTLE_ENDIAN;
            g = ByteOrder.BIG_ENDIAN;
        }

        b(InputStream r2) throws IOException {
            this(r2, ByteOrder.BIG_ENDIAN);
        }

        b(InputStream r2, ByteOrder r3) throws IOException {
            this.b = ByteOrder.BIG_ENDIAN;
            DataInputStream r0 = new DataInputStream(r2);
            this.a = r0;
            r0.mark(0);
            this.c = 0;
            this.b = r3;
        }

        b(byte[] r2) throws IOException {
            this(new ByteArrayInputStream(r2), ByteOrder.BIG_ENDIAN);
        }

        public int a() {
            return this.c;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.a.available();
        }

        public long b() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        public void c(ByteOrder r1) {
            this.b = r1;
        }

        public void d(int r7) throws IOException {
            int r1 = 0;
        L3:
            if (r1 >= r7) goto L15;
            int r3 = r7 - r1;
            int r2 = (int) this.a.skip(r3);
            if (r2 > 0) goto L14;
            if (this.d != null) goto L9;
            this.d = new byte[Segment.SIZE];
        L9:
            r2 = this.a.read(this.d, 0, Math.min(Segment.SIZE, r3));
            if (r2 != (-1)) goto L14;
            throw new EOFException("Reached EOF while skipping " + r7 + " bytes.");
        L14:
            r1 = r1 + r2;
            goto L3
        L15:
            this.c += r1;
        }

        @Override // java.io.InputStream
        public void mark(int r2) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.c++;
            return this.a.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] r2, int r3, int r4) throws IOException {
            int r5 = this.a.read(r2, r3, r4);
            this.c += r5;
            return r5;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.c++;
            return this.a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.c++;
            int r0 = this.a.read();
            if (r0 < 0) goto L7;
            return (byte) r0;
        L7:
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.c += 2;
            return this.a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] r3) throws IOException {
            this.c += r3.length;
            this.a.readFully(r3);
        }

        @Override // java.io.DataInput
        public void readFully(byte[] r2, int r3, int r4) throws IOException {
            this.c += r4;
            this.a.readFully(r2, r3, r4);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.c += 4;
            int r0 = this.a.read();
            int r1 = this.a.read();
            int r2 = this.a.read();
            int r3 = this.a.read();
            if ((((r0 | r1) | r2) | r3) < 0) goto L15;
            ByteOrder r4 = this.b;
            if (r4 != f) goto L9;
            return (((r3 << 24) + (r2 << 16)) + (r1 << 8)) + r0;
        L9:
            if (r4 != g) goto L13;
            return (((r0 << 24) + (r1 << 16)) + (r2 << 8)) + r3;
        L13:
            throw new IOException("Invalid byte order: " + this.b);
        L15:
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.c += 8;
            int r1 = this.a.read();
            int r3 = this.a.read();
            int r4 = this.a.read();
            int r5 = this.a.read();
            int r6 = this.a.read();
            int r7 = this.a.read();
            int r8 = this.a.read();
            int r9 = this.a.read();
            if ((((((((r1 | r3) | r4) | r5) | r6) | r7) | r8) | r9) < 0) goto L15;
            ByteOrder r10 = this.b;
            if (r10 != f) goto L9;
            return (((((((((long) r9) << 56) + (((long) r8) << 48)) + (((long) r7) << 40)) + (((long) r6) << 32)) + (((long) r5) << 24)) + (((long) r4) << 16)) + (((long) r3) << 8)) + ((long) r1);
        L9:
            if (r10 != g) goto L13;
            return (((((((((long) r1) << 56) + (((long) r3) << 48)) + (((long) r4) << 40)) + (((long) r5) << 32)) + (((long) r6) << 24)) + (((long) r7) << 16)) + (((long) r8) << 8)) + ((long) r9);
        L13:
            throw new IOException("Invalid byte order: " + this.b);
        L15:
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.c += 2;
            int r0 = this.a.read();
            int r1 = this.a.read();
            if ((r0 | r1) < 0) goto L15;
            ByteOrder r2 = this.b;
            if (r2 != f) goto L9;
            return (short) ((r1 << 8) + r0);
        L9:
            if (r2 != g) goto L13;
            return (short) ((r0 << 8) + r1);
        L13:
            throw new IOException("Invalid byte order: " + this.b);
        L15:
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.c += 2;
            return this.a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.c++;
            return this.a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.c += 2;
            int r0 = this.a.read();
            int r1 = this.a.read();
            if ((r0 | r1) < 0) goto L15;
            ByteOrder r2 = this.b;
            if (r2 != f) goto L9;
            return (r1 << 8) + r0;
        L9:
            if (r2 != g) goto L13;
            return (r0 << 8) + r1;
        L13:
            throw new IOException("Invalid byte order: " + this.b);
        L15:
            throw new EOFException();
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int r2) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }
    }

    private static class c {
        public final int a;
        public final int b;
        public final long c;
        public final byte[] d;

        c(int r1, int r2, long r3, byte[] r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
        }

        c(int r7, int r8, byte[] r9) {
            this(r7, r8, -1, r9);
        }

        public static c a(String r3) {
            byte[] r4 = (r3 + 0).getBytes(ExifInterface.o0);
            return new c(2, r4.length, r4);
        }

        public static c b(long r2, ByteOrder r4) {
            return c(new long[]{r2}, r4);
        }

        public static c c(long[] r5, ByteOrder r6) {
            ByteBuffer r0 = ByteBuffer.wrap(new byte[ExifInterface.W[4] * r5.length]);
            r0.order(r6);
            int r7 = r5.length;
            int r2 = 0;
        L3:
            if (r2 >= r7) goto L6;
            r0.putInt((int) r5[r2]);
            r2 = r2 + 1;
            goto L3
        L6:
            return new c(4, r5.length, r0.array());
        }

        public static c d(e r2, ByteOrder r3) {
            return e(new e[]{r2}, r3);
        }

        public static c e(e[] r6, ByteOrder r7) {
            ByteBuffer r0 = ByteBuffer.wrap(new byte[ExifInterface.W[5] * r6.length]);
            r0.order(r7);
            int r8 = r6.length;
            int r2 = 0;
        L3:
            if (r2 >= r8) goto L6;
            e r3 = r6[r2];
            r0.putInt((int) r3.a);
            r0.putInt((int) r3.b);
            r2 = r2 + 1;
            goto L3
        L6:
            return new c(5, r6.length, r0.array());
        }

        public static c f(int r2, ByteOrder r3) {
            return g(new int[]{r2}, r3);
        }

        public static c g(int[] r4, ByteOrder r5) {
            ByteBuffer r0 = ByteBuffer.wrap(new byte[ExifInterface.W[3] * r4.length]);
            r0.order(r5);
            int r6 = r4.length;
            int r2 = 0;
        L3:
            if (r2 >= r6) goto L6;
            r0.putShort((short) r4[r2]);
            r2 = r2 + 1;
            goto L3
        L6:
            return new c(3, r4.length, r0.array());
        }

        public double h(ByteOrder r5) {
            Object r6 = k(r5);
            if (r6 == null) goto L43;
            if ((r6 instanceof String) == false) goto L9;
            return Double.parseDouble((String) r6);
        L9:
            if ((r6 instanceof long[]) == false) goto L17;
            long[] r7 = (long[]) r6;
            if (r7.length != 1) goto L15;
            return r7[0];
        L15:
            throw new NumberFormatException("There are more than one component");
        L17:
            if ((r6 instanceof int[]) == false) goto L25;
            int[] r8 = (int[]) r6;
            if (r8.length != 1) goto L23;
            return r8[0];
        L23:
            throw new NumberFormatException("There are more than one component");
        L25:
            if ((r6 instanceof double[]) == false) goto L33;
            double[] r9 = (double[]) r6;
            if (r9.length != 1) goto L31;
            return r9[0];
        L31:
            throw new NumberFormatException("There are more than one component");
        L33:
            if ((r6 instanceof e[]) == false) goto L41;
            e[] r10 = (e[]) r6;
            if (r10.length != 1) goto L39;
            return r10[0].a();
        L39:
            throw new NumberFormatException("There are more than one component");
        L41:
            throw new NumberFormatException("Couldn't find a double value");
        L43:
            throw new NumberFormatException("NULL can't be converted to a double value");
        }

        public int i(ByteOrder r5) {
            Object r6 = k(r5);
            if (r6 == null) goto L27;
            if ((r6 instanceof String) == false) goto L9;
            return Integer.parseInt((String) r6);
        L9:
            if ((r6 instanceof long[]) == false) goto L17;
            long[] r7 = (long[]) r6;
            if (r7.length != 1) goto L15;
            return (int) r7[0];
        L15:
            throw new NumberFormatException("There are more than one component");
        L17:
            if ((r6 instanceof int[]) == false) goto L25;
            int[] r8 = (int[]) r6;
            if (r8.length != 1) goto L23;
            return r8[0];
        L23:
            throw new NumberFormatException("There are more than one component");
        L25:
            throw new NumberFormatException("Couldn't find a integer value");
        L27:
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }

        public String j(ByteOrder r8) {
            Object r9 = k(r8);
            if (r9 != null) goto L6;
            return null;
        L6:
            if ((r9 instanceof String) == true) goto L8;
            StringBuilder r1 = new StringBuilder();
            int r4 = 0;
            if ((r9 instanceof long[]) == false) goto L20;
            long[] r10 = (long[]) r9;
        L13:
            if (r4 >= r10.length) goto L18;
            r1.append(r10[r4]);
            r4 = r4 + 1;
            if (r4 == r10.length) goto L13;
            r1.append(",");
            goto L13
        L18:
            return r1.toString();
        L20:
            if ((r9 instanceof int[]) == false) goto L30;
            int[] r11 = (int[]) r9;
        L23:
            if (r4 >= r11.length) goto L28;
            r1.append(r11[r4]);
            r4 = r4 + 1;
            if (r4 == r11.length) goto L23;
            r1.append(",");
            goto L23
        L28:
            return r1.toString();
        L30:
            if ((r9 instanceof double[]) == false) goto L40;
            double[] r12 = (double[]) r9;
        L33:
            if (r4 >= r12.length) goto L38;
            r1.append(r12[r4]);
            r4 = r4 + 1;
            if (r4 == r12.length) goto L33;
            r1.append(",");
            goto L33
        L38:
            return r1.toString();
        L40:
            if ((r9 instanceof e[]) == false) goto L49;
            e[] r13 = (e[]) r9;
        L43:
            if (r4 >= r13.length) goto L48;
            r1.append(r13[r4].a);
            r1.append('/');
            r1.append(r13[r4].b);
            r4 = r4 + 1;
            if (r4 == r13.length) goto L43;
            r1.append(",");
            goto L43
        L48:
            return r1.toString();
        L49:
            return null;
        L8:
            return (String) r9;
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0198: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:151:0x0198 */
        Object k(ByteOrder r11) {
            InputStream r2 = null;
            b r3 = new b(this.d);     // Catch: Throwable -> L139 IOException -> L141
            r3.c(r11);     // Catch: IOException -> L137 Throwable -> L150
            int r4 = 0;
            boolean r5 = true;
            switch(this.a) {
                case 1: goto L115;
                case 2: goto L88;
                case 3: goto L77;
                case 4: goto L67;
                case 5: goto L57;
                case 6: goto L115;
                case 7: goto L88;
                case 8: goto L47;
                case 9: goto L37;
                case 10: goto L27;
                case 11: goto L17;
                case 12: goto L7;
                default: goto L186;
            };     // Catch: IOException -> L137 Throwable -> L150
        L7:
            double[] r12 = new double[this.b];     // Catch: IOException -> L137 Throwable -> L150
        L9:
            if (r4 >= this.b) goto L166;
            r12[r4] = r3.readDouble();     // Catch: IOException -> L137 Throwable -> L150
            r4 = r4 + 1;
            goto L9
        L166:
            r3.close();     // Catch: IOException -> L14
        L16:
            return r12;
        L14:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
            goto L16
        L17:
            double[] r13 = new double[this.b];     // Catch: IOException -> L137 Throwable -> L150
        L19:
            if (r4 >= this.b) goto L170;
            r13[r4] = r3.readFloat();     // Catch: IOException -> L137 Throwable -> L150
            r4 = r4 + 1;
            goto L19
        L170:
            r3.close();     // Catch: IOException -> L24
        L26:
            return r13;
        L24:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
            goto L26
        L27:
            e[] r14 = new e[this.b];     // Catch: IOException -> L137 Throwable -> L150
        L29:
            if (r4 >= this.b) goto L164;
            r14[r4] = new e(r3.readInt(), r3.readInt());     // Catch: IOException -> L137 Throwable -> L150
            r4 = r4 + 1;
            goto L29
        L164:
            r3.close();     // Catch: IOException -> L34
        L36:
            return r14;
        L34:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
            goto L36
        L37:
            int[] r15 = new int[this.b];     // Catch: IOException -> L137 Throwable -> L150
        L39:
            if (r4 >= this.b) goto L168;
            r15[r4] = r3.readInt();     // Catch: IOException -> L137 Throwable -> L150
            r4 = r4 + 1;
            goto L39
        L168:
            r3.close();     // Catch: IOException -> L44
        L46:
            return r15;
        L44:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
            goto L46
        L47:
            int[] r16 = new int[this.b];     // Catch: IOException -> L137 Throwable -> L150
        L49:
            if (r4 >= this.b) goto L179;
            r16[r4] = r3.readShort();     // Catch: IOException -> L137 Throwable -> L150
            r4 = r4 + 1;
            goto L49
        L179:
            r3.close();     // Catch: IOException -> L54
        L56:
            return r16;
        L54:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
            goto L56
        L57:
            e[] r17 = new e[this.b];     // Catch: IOException -> L137 Throwable -> L150
        L59:
            if (r4 >= this.b) goto L176;
            r17[r4] = new e(r3.b(), r3.b());     // Catch: IOException -> L137 Throwable -> L150
            r4 = r4 + 1;
            goto L59
        L176:
            r3.close();     // Catch: IOException -> L64
        L66:
            return r17;
        L64:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
            goto L66
        L67:
            long[] r18 = new long[this.b];     // Catch: IOException -> L137 Throwable -> L150
        L69:
            if (r4 >= this.b) goto L184;
            r18[r4] = r3.b();     // Catch: IOException -> L137 Throwable -> L150
            r4 = r4 + 1;
            goto L69
        L184:
            r3.close();     // Catch: IOException -> L74
        L76:
            return r18;
        L74:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
            goto L76
        L77:
            int[] r19 = new int[this.b];     // Catch: IOException -> L137 Throwable -> L150
        L79:
            if (r4 >= this.b) goto L158;
            r19[r4] = r3.readUnsignedShort();     // Catch: IOException -> L137 Throwable -> L150
            r4 = r4 + 1;
            goto L79
        L158:
            r3.close();     // Catch: IOException -> L84
        L86:
            return r19;
        L84:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
            goto L86
        L115:
            byte[] r110 = this.d;     // Catch: IOException -> L137 Throwable -> L150
            if (r110.length != 1) goto L126;
            byte r6 = r110[0];     // Catch: IOException -> L137 Throwable -> L150
            if (r6 < 0) goto L126;
            if (r6 > 1) goto L126;
            String r111 = new String(new char[]{(char) (r6 + 48)});     // Catch: IOException -> L137 Throwable -> L150
            r3.close();     // Catch: IOException -> L123
        L125:
            return r111;
        L123:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
        L126:
            String r7 = new String(r110, ExifInterface.o0);     // Catch: IOException -> L137 Throwable -> L150
            r3.close();     // Catch: IOException -> L129
        L131:
            return r7;
        L129:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
            goto L131
        L186:
            r3.close();     // Catch: IOException -> L134
        L136:
            return null;
        L134:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
            goto L136
        L88:
            if (this.b < ExifInterface.X.length) goto L98;
            int r112 = 0;
        L90:
            byte[] r8 = ExifInterface.X;     // Catch: IOException -> L137 Throwable -> L150
            if (r112 >= r8.length) goto L96;
            if (this.d[r112] != r8[r112]) goto L94;
            r112 = r112 + 1;     // Catch: IOException -> L137 Throwable -> L150
            goto L90
        L94:
            r5 = false;
        L96:
            if (r5 == false) goto L98;
            r4 = r8.length;     // Catch: IOException -> L137 Throwable -> L150
        L98:
            StringBuilder r113 = new StringBuilder();     // Catch: IOException -> L137 Throwable -> L150
        L100:
            if (r4 >= this.b) goto L109;
            byte r9 = this.d[r4];     // Catch: IOException -> L137 Throwable -> L150
            if (r9 == 0) goto L109;
            if (r9 < 32) goto L107;
            r113.append((char) r9);     // Catch: IOException -> L137 Throwable -> L150
        L108:
            r4 = r4 + 1;     // Catch: IOException -> L137 Throwable -> L150
            goto L100
        L107:
            r113.append('?');     // Catch: IOException -> L137 Throwable -> L150
        L109:
            String r114 = r113.toString();     // Catch: IOException -> L137 Throwable -> L150
            r3.close();     // Catch: IOException -> L112
        L114:
            return r114;
        L112:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
        L137:
            e = e;
        L143:
            Log.w("ExifInterface", "IOException occurred during reading a value", e);     // Catch: Throwable -> L150
            if (r3 != null) goto L162;
        L149:
            return null;
        L162:
            r3.close();     // Catch: IOException -> L147
        L147:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
            goto L149
        L150:
            th = th;
            r2 = r3;
        L152:
            if (r2 != null) goto L182;
        L157:
            throw th;
        L182:
            r2.close();     // Catch: IOException -> L155
        L155:
            e = move-exception;
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
        L141:
            e = e;
            r3 = null;
        L139:
            th = th;
            goto L152
        }

        public String toString() {
            return "(" + ExifInterface.V[this.a] + ", data length:" + this.d.length + ")";
        }
    }

    static class d {
        public final int a;
        public final String b;
        public final int c;
        public final int d;

        d(String r1, int r2, int r3) {
            this.b = r1;
            this.a = r2;
            this.c = r3;
            this.d = -1;
        }

        d(String r1, int r2, int r3, int r4) {
            this.b = r1;
            this.a = r2;
            this.c = r3;
            this.d = r4;
        }

        boolean a(int r5) {
            int r0 = this.c;
            if (r0 == 7) goto L30;
            if (r5 == 7) goto L30;
            if (r0 == r5) goto L30;
            int r1 = this.d;
            if (r1 == r5) goto L30;
            if (r0 == 4) goto L14;
            if (r1 == 4) goto L14;
        L17:
            if (r0 == 9) goto L20;
            if (r1 == 9) goto L20;
        L23:
            if (r0 == 12) goto L26;
            if (r1 == 12) goto L26;
            return false;
        L26:
            if (r5 != 11) goto L31;
            return true;
        L31:
            return false;
        L20:
            if (r5 != 8) goto L23;
            return true;
        L14:
            if (r5 != 3) goto L17;
            return true;
        L30:
            return true;
        }
    }

    private static class e {
        public final long a;
        public final long b;

        e(long r4, long r6) {
            if (r6 != 0) goto L6;
            this.a = 0;
            this.b = 1;
            return;
        L6:
            this.a = r4;
            this.b = r6;
        }

        public double a() {
            return this.a / this.b;
        }

        public String toString() {
            return this.a + "/" + this.b;
        }
    }

    private static class f extends b {
        f(InputStream r2) throws IOException {
            super(r2);
            if (r2.markSupported() == false) goto L7;
            this.a.mark(Integer.MAX_VALUE);
            return;
        L7:
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }

        f(byte[] r2) throws IOException {
            super(r2);
            this.a.mark(Integer.MAX_VALUE);
        }

        public void e(long r5) throws IOException {
            int r0 = this.c;
            if (r0 <= r5) goto L5;
            this.c = 0;
            this.a.reset();
        L6:
            d((int) r5);
            return;
        L5:
            r5 = r5 - ((long) r0);
            goto L6
        }
    }

    static {
        u = Log.isLoggable("ExifInterface", 3);
        v = Arrays.asList(new Integer[]{1, 6, 3, 8});
        w = Arrays.asList(new Integer[]{2, 7, 4, 5});
        x = new int[]{8, 8, 8};
        y = new int[]{4};
        z = new int[]{8};
        A = new byte[]{-1, -40, -1};
        B = new byte[]{102, 116, 121, 112};
        C = new byte[]{109, 105, 102, 49};
        D = new byte[]{104, 101, 105, 99};
        E = new byte[]{79, 76, 89, 77, 80, 0};
        F = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        G = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        H = new byte[]{101, 88, 73, 102};
        I = new byte[]{73, 72, 68, 82};
        f813J = new byte[]{73, 69, 78, 68};
        K = new byte[]{82, 73, 70, 70};
        L = new byte[]{87, 69, 66, 80};
        M = new byte[]{69, 88, 73, 70};
        N = new byte[]{-99, 1, 42};
        O = "VP8X".getBytes(Charset.defaultCharset());
        P = "VP8L".getBytes(Charset.defaultCharset());
        Q = "VP8 ".getBytes(Charset.defaultCharset());
        R = "ANIM".getBytes(Charset.defaultCharset());
        S = "ANMF".getBytes(Charset.defaultCharset());
        V = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        W = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        X = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        d[] r12 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        Y = r12;
        d[] r3 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        Z = r3;
        d[] r4 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        a0 = r4;
        d[] r6 = {new d("InteroperabilityIndex", 1, 2)};
        b0 = r6;
        d[] r7 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        c0 = r7;
        d0 = new d("StripOffsets", 273, 3);
        d[] r1 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        e0 = r1;
        d[] r2 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        f0 = r2;
        d[] r8 = {new d("AspectFrame", 4371, 3)};
        g0 = r8;
        d[] r14 = {new d("ColorSpace", 55, 3)};
        h0 = r14;
        d[][] r10 = {r12, r3, r4, r6, r7, r12, r1, r2, r8, r14};
        i0 = r10;
        j0 = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        k0 = new HashMap[r10.length];
        l0 = new HashMap[r10.length];
        m0 = new HashSet(Arrays.asList(new String[]{"FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"}));
        n0 = new HashMap();
        Charset r5 = Charset.forName("US-ASCII");
        o0 = r5;
        p0 = "Exif\u0000\u0000".getBytes(r5);
        q0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(r5);
        Locale r9 = Locale.US;
        SimpleDateFormat r11 = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", r9);
        T = r11;
        r11.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat r13 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", r9);
        U = r13;
        r13.setTimeZone(TimeZone.getTimeZone("UTC"));
        int r15 = 0;
    L3:
        d[][] r16 = i0;
        if (r15 >= r16.length) goto L9;
        k0[r15] = new HashMap();
        l0[r15] = new HashMap();
        d[] r17 = r16[r15];
        int r18 = r17.length;
        int r19 = 0;
    L6:
        if (r19 >= r18) goto L8;
        d r20 = r17[r19];
        k0[r15].put(Integer.valueOf(r20.a), r20);
        l0[r15].put(r20.b, r20);
        r19 = r19 + 1;
        goto L6
    L8:
        r15 = r15 + 1;
        goto L3
    L9:
        HashMap<Integer, Integer> r21 = n0;
        d[] r22 = j0;
        r21.put(Integer.valueOf(r22[0].a), 5);
        r21.put(Integer.valueOf(r22[1].a), 1);
        r21.put(Integer.valueOf(r22[2].a), 2);
        r21.put(Integer.valueOf(r22[3].a), 3);
        r21.put(Integer.valueOf(r22[4].a), 7);
        r21.put(Integer.valueOf(r22[5].a), 8);
        r0 = Pattern.compile(".*[1-9].*");
        s0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
        t0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        u0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    }

    public ExifInterface(@NonNull InputStream r2) throws IOException {
        this(r2, 0);
    }

    public ExifInterface(@NonNull InputStream r4, int r5) throws IOException {
        d[][] r1 = i0;
        this.f = new HashMap[r1.length];
        this.g = new HashSet(r1.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (r4 == null) goto L27;
        this.a = null;
        if (r5 != 1) goto L7;
        boolean r6 = true;
    L8:
        if (r6 == false) goto L15;
        BufferedInputStream r7 = new BufferedInputStream(r4, p0.length);
        if (r(r7) == true) goto L13;
        Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
        return;
    L13:
        this.e = true;
        this.c = null;
        this.b = null;
        r4 = r7;
    L24:
        C(r4);
        return;
    L15:
        if ((r4 instanceof AssetManager.AssetInputStream) == false) goto L19;
        this.c = (AssetManager.AssetInputStream) r4;
    L17:
        this.b = null;
        goto L24
    L19:
        if ((r4 instanceof FileInputStream) == false) goto L23;
        FileInputStream r8 = (FileInputStream) r4;
        if (y(r8.getFD()) == false) goto L23;
        this.c = null;
        this.b = r8.getFD();
    L23:
        this.c = null;
        goto L17
    L7:
        r6 = false;
        goto L8
    L27:
        throw new NullPointerException("inputStream cannot be null");
    }

    public ExifInterface(@NonNull String r3) throws IOException {
        d[][] r1 = i0;
        this.f = new HashMap[r1.length];
        this.g = new HashSet(r1.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (r3 == null) goto L7;
        q(r3);
        return;
    L7:
        throw new NullPointerException("filename cannot be null");
    }

    private boolean A(HashMap r3) throws IOException {
        c r1 = (c) r3.get("ImageLength");
        c r4 = (c) r3.get("ImageWidth");
        if (r1 == null) goto L10;
        if (r4 == null) goto L12;
        int r2 = r1.i(this.h);
        int r5 = r4.i(this.h);
        if (r2 > 512) goto L13;
        if (r5 > 512) goto L14;
        return true;
    L14:
        return false;
    L13:
        return false;
    L12:
        return false;
    L10:
        return false;
    }

    private boolean B(byte[] r5) throws IOException {
        int r1 = 0;
    L3:
        byte[] r2 = K;
        if (r1 >= r2.length) goto L9;
        if (r5[r1] != r2[r1]) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return false;
    L9:
        int r3 = 0;
    L10:
        byte[] r4 = L;
        if (r3 >= r4.length) goto L16;
        if (r5[(K.length + r3) + 4] != r4[r3]) goto L14;
        r3 = r3 + 1;
        goto L10
    L14:
        return false;
    L16:
        return true;
    }

    private void C(@NonNull InputStream r5) {
        if (r5 == null) goto L58;
        int r1 = 0;
    L59:
    L41:
        th = move-exception;
        a();
        if (u == false) goto L56;
        E();
    L56:
        throw th;
    L45:
        e = move-exception;
        boolean r2 = u;     // Catch: Throwable -> L41
        if (r2 == false) goto L49;
        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);     // Catch: Throwable -> L41
    L49:
        a();
        if (r2 == false) goto L62;
    L51:
        E();
        return;
    L62:
        return;
    L5:
        if (r1 >= i0.length) goto L8;
        this.f[r1] = new HashMap();     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        r1 = r1 + 1;     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        goto L59
    L8:
        if (this.e == true) goto L11;
        BufferedInputStream r3 = new BufferedInputStream(r5, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        this.d = g(r3);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        r5 = r3;
    L11:
        if (L(this.d) == false) goto L26;
        f r4 = new f(r5);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        if (this.e == false) goto L15;
        m(r4);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
    L25:
        r4.e(this.p);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        K(r4);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
    L38:
        a();
        if (u == true) goto L51;
        return;
    L15:
        int r6 = this.d;     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        if (r6 != 12) goto L19;
        e(r4);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        goto L25
    L19:
        if (r6 != 7) goto L22;
        h(r4);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        goto L25
    L22:
        if (r6 != 10) goto L24;
        l(r4);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        goto L25
    L24:
        k(r4);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        goto L25
    L26:
        b r7 = new b(r5);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        int r8 = this.d;     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        if (r8 != 4) goto L30;
        f(r7, 0, 0);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        goto L38
    L30:
        if (r8 != 13) goto L33;
        i(r7);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        goto L38
    L33:
        if (r8 != 9) goto L36;
        j(r7);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        goto L38
    L36:
        if (r8 != 14) goto L38;
        n(r7);     // Catch: Throwable -> L41 UnsupportedOperationException -> L43 Throwable -> L45
        goto L38
    L58:
        throw new NullPointerException("inputstream shouldn't be null");
    }

    private void D(b r4) throws IOException {
        ByteOrder r1 = F(r4);
        this.h = r1;
        r4.c(r1);
        int r2 = r4.readUnsignedShort();
        int r3 = this.d;
        if (r3 != 7) goto L5;
    L11:
        int r5 = r4.readInt();
        if (r5 < 8) goto L18;
        int r6 = r5 - 8;
        if (r6 <= 0) goto L19;
        r4.d(r6);
        return;
    L19:
        return;
    L18:
        throw new IOException("Invalid first Ifd offset: " + r5);
    L5:
        if (r3 == 10) goto L11;
        if (r2 == 42) goto L11;
        throw new IOException("Invalid start code: " + Integer.toHexString(r2));
    }

    private void E() {
        int r1 = 0;
    L3:
        HashMap<String, c>[] r2 = this.f;
        if (r1 >= r2.length) goto L10;
        Iterator<Map.Entry<String, c>> r3 = r2[r1].entrySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        c r4 = r3.next().getValue();
        goto L7
    L9:
        r1 = r1 + 1;
        goto L3
    }

    private ByteOrder F(b r4) throws IOException {
        short r5 = r4.readShort();
        if (r5 == 18761) goto L11;
        if (r5 != 19789) goto L9;
        return ByteOrder.BIG_ENDIAN;
    L9:
        throw new IOException("Invalid byte order: " + Integer.toHexString(r5));
    L11:
        return ByteOrder.LITTLE_ENDIAN;
    }

    private void G(byte[] r2, int r3) throws IOException {
        f r1 = new f(r2);
        D(r1);
        H(r1, r3);
    }

    private void H(f r25, int r26) throws IOException {
        this.g.add(Integer.valueOf(r25.c));
        short r3 = r25.readShort();
        if (r3 > 0) goto L5;
        return;
    L5:
        char r4 = 0;
        short r5 = 0;
    L7:
        if (r5 >= r3) goto L92;
        int r10 = r25.readUnsignedShort();
        int r11 = r25.readUnsignedShort();
        int r14 = r25.readInt();
        long r12 = ((long) r25.a()) + 4;
        d r7 = k0[r26].get(Integer.valueOf(r10));
        boolean r19 = true;
        if (u == false) goto L16;
        Object[] r6 = new Object[5];
        r6[r4] = Integer.valueOf(r26);
        r6[1] = Integer.valueOf(r10);
        if (r7 == null) goto L13;
        String r8 = r7.b;
    L14:
        r6[2] = r8;
        r6[3] = Integer.valueOf(r11);
        r6[4] = Integer.valueOf(r14);
        Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", r6));
        goto L16
    L13:
        r8 = null;
    L16:
        if (r7 != null) goto L18;
    L17:
        short r21 = r5;
        int r20 = r10;
        long r9 = 0;
    L33:
        r19 = false;
    L34:
        if (r19 == true) goto L37;
        r25.e(r12);
        r3 = r3;
    L91:
        r5 = (short) (r21 + 1);
        r3 = r3;
        r4 = 0;
        goto L7
    L37:
        if (r9 <= 4) goto L50;
        int r13 = r25.readInt();
        if (this.d != 7) goto L49;
        if ("MakerNote".equals(r7.b) == false) goto L44;
        this.q = r13;
        goto L49
    L44:
        if (r26 != 6) goto L49;
        if ("ThumbnailImage".equals(r7.b) == false) goto L49;
        this.r = r13;
        this.s = r14;
        c r15 = c.f(6, this.h);
        c r2 = c.b(this.r, this.h);
        c r16 = c.b(this.s, this.h);
        this.f[4].put("Compression", r15);
        this.f[4].put("JPEGInterchangeFormat", r2);
        this.f[4].put("JPEGInterchangeFormatLength", r16);
    L49:
        r25.e(r13);
    L51:
        Integer r17 = n0.get(Integer.valueOf(r20));
        if (r17 == null) goto L74;
        long r18 = -1;
        if (r11 != 3) goto L56;
        int r22 = r25.readUnsignedShort();
    L67:
        r18 = r22;
    L69:
        if (r18 > 0) goto L71;
    L73:
        r25.e(r12);
        goto L91
    L71:
        if (this.g.contains(Integer.valueOf((int) r18)) == true) goto L73;
        r25.e(r18);
        H(r25, r17.intValue());
        goto L73
    L56:
        if (r11 == 4) goto L65;
        if (r11 != 8) goto L59;
        r22 = r25.readShort();
        goto L67
    L59:
        if (r11 != 9) goto L61;
    L63:
        r22 = r25.readInt();
        goto L67
    L61:
        if (r11 == 13) goto L63;
    L65:
        r18 = r25.b();
        goto L69
    L74:
        int r23 = r25.a() + this.p;
        byte[] r24 = new byte[(int) r9];
        r25.readFully(r24);
        c r27 = new c(r11, r14, r23, r24);
        this.f[r26].put(r7.b, r27);
        if ("DNGVersion".equals(r7.b) == false) goto L78;
        this.d = 3;
    L78:
        if ("Make".equals(r7.b) == true) goto L82;
        if ("Model".equals(r7.b) == true) goto L82;
    L84:
        if ("Compression".equals(r7.b) == true) goto L86;
    L88:
        r12 = r12;
        if (r25.a() == r12) goto L91;
    L86:
        if (r27.i(this.h) != 65535) goto L88;
    L87:
        this.d = 8;
    L82:
        if (r27.j(this.h).contains("PENTAX") == true) goto L87;
    L50:
        r3 = r3;
        r14 = r14;
        goto L51
    L18:
        if (r11 <= 0) goto L17;
        int[] r28 = W;
        if (r11 >= r28.length) goto L17;
        if (r7.a(r11) == false) goto L17;
        if (r11 != 7) goto L27;
        r11 = r7.c;
    L27:
        r20 = r10;
        r21 = r5;
        r9 = r28[r11] * ((long) r14);
        if (r9 < 0) goto L33;
        if (r9 <= 2147483647L) goto L34;
    L92:
        int r29 = r25.readInt();
        long r30 = r29;
        if (r30 > 0) goto L95;
        return;
    L95:
        if (this.g.contains(Integer.valueOf(r29)) == true) goto L108;
        r25.e(r30);
        if (this.f[4].isEmpty() == false) goto L100;
        H(r25, 4);
        return;
    L100:
        if (this.f[5].isEmpty() == false) goto L110;
        H(r25, 5);
        return;
    L110:
        return;
    }

    private void I(int r3, String r4, String r5) {
        if (this.f[r3].isEmpty() == false) goto L5;
        return;
    L5:
        if (this.f[r3].get(r4) == null) goto L9;
        HashMap<String, c> r1 = this.f[r3];
        r1.put(r5, r1.get(r4));
        this.f[r3].remove(r4);
        return;
    }

    private void J(f r5, int r6) throws IOException {
        c r1 = this.f[r6].get("ImageLength");
        c r2 = this.f[r6].get("ImageWidth");
        if (r1 == null) goto L5;
        if (r2 == null) goto L5;
        return;
    L5:
        c r3 = this.f[r6].get("JPEGInterchangeFormat");
        c r4 = this.f[r6].get("JPEGInterchangeFormatLength");
        if (r3 == null) goto L11;
        if (r4 == null) goto L12;
        int r7 = r3.i(this.h);
        int r8 = r3.i(this.h);
        r5.e(r7);
        byte[] r9 = new byte[r8];
        r5.read(r9);
        f(new b(r9), r7, r6);
        return;
    L12:
        return;
    }

    private void K(b r5) throws IOException {
        HashMap<String, c> r1 = this.f[4];
        c r2 = r1.get("Compression");
        if (r2 == null) goto L13;
        int r3 = r2.i(this.h);
        this.o = r3;
        if (r3 == 1) goto L11;
        if (r3 != 6) goto L8;
    L14:
        o(r5, r1);
        return;
    L8:
        if (r3 == 7) goto L11;
        return;
    L11:
        if (z(r1) == false) goto L16;
        p(r5, r1);
        return;
    L16:
        return;
    L13:
        this.o = 6;
        goto L14
    }

    private static boolean L(int r1) {
        if (r1 != 4) goto L5;
        return false;
    L5:
        if (r1 != 9) goto L7;
        return false;
    L7:
        if (r1 != 13) goto L9;
        return false;
    L9:
        if (r1 == 14) goto L17;
        return true;
    L17:
        return false;
    }

    private void M(int r6, int r7) throws IOException {
        if (this.f[r6].isEmpty() == false) goto L5;
        return;
    L5:
        if (this.f[r7].isEmpty() == true) goto L24;
        c r1 = this.f[r6].get("ImageLength");
        c r2 = this.f[r6].get("ImageWidth");
        c r3 = this.f[r7].get("ImageLength");
        c r4 = this.f[r7].get("ImageWidth");
        if (r1 == null) goto L20;
        if (r2 == null) goto L25;
        if (r3 == null) goto L21;
        if (r4 == null) goto L26;
        int r5 = r1.i(this.h);
        int r8 = r2.i(this.h);
        int r9 = r3.i(this.h);
        int r10 = r4.i(this.h);
        if (r5 >= r9) goto L22;
        if (r8 >= r10) goto L23;
        HashMap<String, c>[] r11 = this.f;
        HashMap<String, c> r12 = r11[r6];
        r11[r6] = r11[r7];
        r11[r7] = r12;
        return;
    L23:
        return;
    L22:
        return;
    L26:
        return;
    L21:
        return;
    L25:
        return;
    L20:
        return;
    }

    private void N(f r10, int r11) throws IOException {
        c r1 = this.f[r11].get("DefaultCropSize");
        c r2 = this.f[r11].get("SensorTopBorder");
        c r3 = this.f[r11].get("SensorLeftBorder");
        c r4 = this.f[r11].get("SensorBottomBorder");
        c r5 = this.f[r11].get("SensorRightBorder");
        if (r1 != null) goto L5;
        if (r2 == null) goto L31;
        if (r3 == null) goto L31;
        if (r4 == null) goto L31;
        if (r5 == null) goto L31;
        int r12 = r2.i(this.h);
        int r6 = r4.i(this.h);
        int r7 = r5.i(this.h);
        int r8 = r3.i(this.h);
        if (r6 <= r12) goto L34;
        if (r7 <= r8) goto L35;
        c r13 = c.f(r6 - r12, this.h);
        c r9 = c.f(r7 - r8, this.h);
        this.f[r11].put("ImageLength", r13);
        this.f[r11].put("ImageWidth", r9);
        return;
    L35:
        return;
    L34:
        return;
    L31:
        J(r10, r11);
        return;
    L5:
        if (r1.a != 5) goto L15;
        e[] r14 = (e[]) r1.k(this.h);
        if (r14 != null) goto L9;
    L12:
        StringBuilder r15 = new StringBuilder();
        r15.append("Invalid crop size values. cropSize=");
        String r16 = Arrays.toString(r14);
    L13:
        r15.append(r16);
        Log.w("ExifInterface", r15.toString());
        return;
    L9:
        if (r14.length != 2) goto L12;
        c r17 = c.d(r14[0], this.h);
        c r18 = c.d(r14[1], this.h);
    L21:
        this.f[r11].put("ImageWidth", r17);
        this.f[r11].put("ImageLength", r18);
        return;
    L15:
        int[] r19 = (int[]) r1.k(this.h);
        if (r19 != null) goto L18;
    L22:
        r15 = new StringBuilder();
        r15.append("Invalid crop size values. cropSize=");
        r16 = Arrays.toString(r19);
        goto L13
    L18:
        if (r19.length != 2) goto L22;
        r17 = c.f(r19[0], this.h);
        r18 = c.f(r19[1], this.h);
        goto L21
    }

    private void O() throws IOException {
        M(0, 5);
        M(0, 4);
        M(5, 4);
        c r3 = this.f[1].get("PixelXDimension");
        c r4 = this.f[1].get("PixelYDimension");
        if (r3 == null) goto L7;
        if (r4 == null) goto L7;
        this.f[0].put("ImageWidth", r3);
        this.f[0].put("ImageLength", r4);
    L7:
        if (this.f[4].isEmpty() == true) goto L9;
    L11:
        A(this.f[4]);
        I(0, "ThumbnailOrientation", "Orientation");
        I(0, "ThumbnailImageLength", "ImageLength");
        I(0, "ThumbnailImageWidth", "ImageWidth");
        I(5, "ThumbnailOrientation", "Orientation");
        I(5, "ThumbnailImageLength", "ImageLength");
        I(5, "ThumbnailImageWidth", "ImageWidth");
        I(4, "Orientation", "ThumbnailOrientation");
        I(4, "ImageLength", "ThumbnailImageLength");
        I(4, "ImageWidth", "ThumbnailImageWidth");
        return;
    L9:
        if (A(this.f[5]) == false) goto L11;
        HashMap<String, c>[] r5 = this.f;
        r5[4] = r5[5];
        r5[5] = new HashMap();
        goto L11
    }

    private void a() {
        String r1 = b("DateTimeOriginal");
        if (r1 == null) goto L8;
        if (b("DateTime") != null) goto L8;
        this.f[0].put("DateTime", c.a(r1));
    L8:
        if (b("ImageWidth") != null) goto L11;
        this.f[0].put("ImageWidth", c.b(0, this.h));
    L11:
        if (b("ImageLength") != null) goto L14;
        this.f[0].put("ImageLength", c.b(0, this.h));
    L14:
        if (b("Orientation") != null) goto L17;
        this.f[0].put("Orientation", c.b(0, this.h));
    L17:
        if (b("LightSource") != null) goto L20;
        this.f[1].put("LightSource", c.b(0, this.h));
        return;
    }

    @Nullable
    private c d(@NonNull String r3) {
        if (r3 == null) goto L16;
        if ("ISOSpeedRatings".equals(r3) == false) goto L6;
        r3 = "PhotographicSensitivity";
    L6:
        int r1 = 0;
    L8:
        if (r1 >= i0.length) goto L13;
        c r2 = this.f[r1].get(r3);
        if (r2 != null) goto L11;
        r1 = r1 + 1;
        goto L8
    L11:
        return r2;
    L13:
        return null;
    L16:
        throw new NullPointerException("tag shouldn't be null");
    }

    private void e(f r11) throws IOException {
        if (Build.VERSION.SDK_INT < 28) goto L58;
        MediaMetadataRetriever r1 = new MediaMetadataRetriever();
        androidx.exifinterface.media.a.b.a(r1, new a(this, r11));     // Catch: Throwable -> L51 RuntimeException -> L53
        String r2 = r1.extractMetadata(33);     // Catch: Throwable -> L51 RuntimeException -> L53
        String r3 = r1.extractMetadata(34);     // Catch: Throwable -> L51 RuntimeException -> L53
        String r4 = r1.extractMetadata(26);     // Catch: Throwable -> L51 RuntimeException -> L53
        String r5 = r1.extractMetadata(17);     // Catch: Throwable -> L51 RuntimeException -> L53
        String r6 = null;
        if ("yes".equals(r4) == false) goto L9;
        r6 = r1.extractMetadata(29);     // Catch: Throwable -> L51 RuntimeException -> L53
        String r7 = r1.extractMetadata(30);     // Catch: Throwable -> L51 RuntimeException -> L53
        String r8 = r1.extractMetadata(31);     // Catch: Throwable -> L51 RuntimeException -> L53
    L13:
        if (r6 == null) goto L15;
        this.f[0].put("ImageWidth", c.f(Integer.parseInt(r6), this.h));     // Catch: Throwable -> L51 RuntimeException -> L53
    L15:
        if (r7 == null) goto L18;
        this.f[0].put("ImageLength", c.f(Integer.parseInt(r7), this.h));     // Catch: Throwable -> L51 RuntimeException -> L53
    L18:
        if (r8 == null) goto L30;
        int r9 = 1;
        int r10 = Integer.parseInt(r8);     // Catch: Throwable -> L51 RuntimeException -> L53
        if (r10 != 90) goto L22;
        r9 = 6;
    L29:
        this.f[0].put("Orientation", c.f(r9, this.h));     // Catch: Throwable -> L51 RuntimeException -> L53
        goto L30
    L22:
        if (r10 != 180) goto L24;
        r9 = 3;
        goto L29
    L24:
        if (r10 != 270) goto L29;
        r9 = 8;
    L30:
        if (r2 == null) goto L49;
        if (r3 == null) goto L49;
        int r12 = Integer.parseInt(r2);     // Catch: Throwable -> L51 RuntimeException -> L53
        int r13 = Integer.parseInt(r3);     // Catch: Throwable -> L51 RuntimeException -> L53
        if (r13 <= 6) goto L48;
        r11.e(r12);     // Catch: Throwable -> L51 RuntimeException -> L53
        byte[] r14 = new byte[6];     // Catch: Throwable -> L51 RuntimeException -> L53
        if (r11.read(r14) != 6) goto L46;
        int r15 = r12 + 6;     // Catch: Throwable -> L51 RuntimeException -> L53
        int r16 = r13 - 6;     // Catch: Throwable -> L51 RuntimeException -> L53
        if (Arrays.equals(r14, p0) == false) goto L44;
        byte[] r17 = new byte[r16];     // Catch: Throwable -> L51 RuntimeException -> L53
        if (r11.read(r17) != r16) goto L42;
        this.p = r15;     // Catch: Throwable -> L51 RuntimeException -> L53
        G(r17, 0);     // Catch: Throwable -> L51 RuntimeException -> L53
        goto L49
    L42:
        throw new IOException("Can't read exif");     // Catch: Throwable -> L51 RuntimeException -> L53
    L44:
        throw new IOException("Invalid identifier");     // Catch: Throwable -> L51 RuntimeException -> L53
    L46:
        throw new IOException("Can't read identifier");     // Catch: Throwable -> L51 RuntimeException -> L53
    L48:
        throw new IOException("Invalid exif length");     // Catch: Throwable -> L51 RuntimeException -> L53
    L49:
        r1.release();
        return;
    L9:
        if ("yes".equals(r5) == false) goto L11;
        r6 = r1.extractMetadata(18);     // Catch: Throwable -> L51 RuntimeException -> L53
        r7 = r1.extractMetadata(19);     // Catch: Throwable -> L51 RuntimeException -> L53
        r8 = r1.extractMetadata(24);     // Catch: Throwable -> L51 RuntimeException -> L53
        goto L13
    L11:
        r7 = null;
        r8 = null;
        goto L13
    L54:
        throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");     // Catch: Throwable -> L51
    L51:
        th = move-exception;
        r1.release();
        throw th;
    L58:
        throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
    }

    private void f(b r20, int r21, int r22) throws IOException {
        r20.c(ByteOrder.BIG_ENDIAN);
        byte r3 = r20.readByte();
        byte r5 = -1;
        if (r3 != (-1)) goto L64;
        if (r20.readByte() != (-40)) goto L62;
        int r4 = 2;
        int r6 = 2;
    L7:
        byte r7 = r20.readByte();
        if (r7 != r5) goto L60;
        byte r8 = r20.readByte();
        int r9 = (r6 + 1) + 1;
        if (r8 == (-39)) goto L57;
        if (r8 == (-38)) goto L57;
        int r10 = r20.readUnsignedShort() - r4;
        int r11 = r9 + r4;
        if (r10 < 0) goto L56;
        if (r8 != (-31)) goto L19;
        byte[] r12 = new byte[r10];
        r20.readFully(r12);
        int r13 = r11 + r10;
        byte[] r14 = p0;
        if (androidx.exifinterface.media.a.d(r12, r14) == false) goto L44;
        byte[] r15 = Arrays.copyOfRange(r12, r14.length, r10);
        this.p = (r21 + r11) + r14.length;
        G(r15, r22);
        K(new b(r15));
    L49:
        r11 = r13;
    L50:
        r10 = 0;
    L51:
        if (r10 < 0) goto L54;
        r20.d(r10);
        r6 = r11 + r10;
        r4 = 2;
        r5 = -1;
        goto L7
    L54:
        throw new IOException("Invalid length");
    L44:
        byte[] r16 = q0;
        if (androidx.exifinterface.media.a.d(r12, r16) == false) goto L49;
        int r17 = r11 + r16.length;
        byte[] r18 = Arrays.copyOfRange(r12, r16.length, r10);
        if (b("Xmp") != null) goto L49;
        this.f[0].put("Xmp", new c(1, r18.length, r17, r18));
        this.t = true;
        goto L49
    L19:
        if (r8 == (-2)) goto L34;
        switch(r8) {
            case -64: goto L25;
            case -63: goto L25;
            case -62: goto L25;
            case -61: goto L25;
            default: goto L21;
        };
    L21:
        switch(r8) {
            case -59: goto L25;
            case -58: goto L25;
            case -57: goto L25;
            default: goto L22;
        };
    L22:
        switch(r8) {
            case -55: goto L25;
            case -54: goto L25;
            case -53: goto L25;
            default: goto L23;
        };
    L23:
        switch(r8) {
            case -51: goto L25;
            case -50: goto L25;
            case -49: goto L25;
            default: goto L51;
        };
    L25:
        r20.d(1);
        HashMap<String, c> r19 = this.f[r22];
        if (r22 == 4) goto L28;
        String r110 = "ImageLength";
    L29:
        r19.put(r110, c.b(r20.readUnsignedShort(), this.h));
        HashMap<String, c> r23 = this.f[r22];
        if (r22 == 4) goto L32;
        String r24 = "ImageWidth";
    L33:
        r23.put(r24, c.b(r20.readUnsignedShort(), this.h));
        r10 = r10 - 5;
        goto L51
    L32:
        r24 = "ThumbnailImageWidth";
        goto L33
    L28:
        r110 = "ThumbnailImageLength";
        goto L29
    L34:
        byte[] r25 = new byte[r10];
        if (r20.read(r25) != r10) goto L40;
        if (b("UserComment") != null) goto L50;
        this.f[1].put("UserComment", c.a(new String(r25, o0)));
        goto L50
    L40:
        throw new IOException("Invalid exif");
    L56:
        throw new IOException("Invalid length");
    L57:
        r20.c(this.h);
        return;
    L60:
        throw new IOException("Invalid marker:" + Integer.toHexString(r7 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    L62:
        throw new IOException("Invalid marker: " + Integer.toHexString(r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    L64:
        throw new IOException("Invalid marker: " + Integer.toHexString(r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    private int g(BufferedInputStream r2) throws IOException {
        r2.mark(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        byte[] r1 = new byte[AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL];
        r2.read(r1);
        r2.reset();
        if (t(r1) == false) goto L7;
        return 4;
    L7:
        if (w(r1) == false) goto L11;
        return 9;
    L11:
        if (s(r1) == false) goto L15;
        return 12;
    L15:
        if (u(r1) == false) goto L19;
        return 7;
    L19:
        if (x(r1) == false) goto L23;
        return 10;
    L23:
        if (v(r1) == false) goto L27;
        return 13;
    L27:
        if (B(r1) == false) goto L30;
        return 14;
    L30:
        return 0;
    }

    private void h(f r6) throws IOException {
        k(r6);
        c r7 = this.f[1].get("MakerNote");
        if (r7 == null) goto L32;
        f r1 = new f(r7.d);
        r1.c(this.h);
        byte[] r8 = E;
        byte[] r2 = new byte[r8.length];
        r1.readFully(r2);
        r1.e(0);
        byte[] r3 = F;
        byte[] r4 = new byte[r3.length];
        r1.readFully(r4);
        if (Arrays.equals(r2, r8) == false) goto L9;
        long r5 = 8;
    L7:
        r1.e(r5);
    L11:
        H(r1, 6);
        c r9 = this.f[7].get("PreviewImageStart");
        c r10 = this.f[7].get("PreviewImageLength");
        if (r9 == null) goto L15;
        if (r10 == null) goto L15;
        this.f[5].put("JPEGInterchangeFormat", r9);
        this.f[5].put("JPEGInterchangeFormatLength", r10);
    L15:
        c r11 = this.f[8].get("AspectFrame");
        if (r11 == null) goto L33;
        int[] r12 = (int[]) r11.k(this.h);
        if (r12 != null) goto L20;
    L30:
        Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(r12));
        return;
    L20:
        if (r12.length != 4) goto L30;
        int r13 = r12[2];
        int r14 = r12[0];
        if (r13 <= r14) goto L34;
        int r15 = r12[3];
        int r16 = r12[1];
        if (r15 <= r16) goto L35;
        int r17 = (r13 - r14) + 1;
        int r18 = (r15 - r16) + 1;
        if (r17 >= r18) goto L29;
        int r19 = r17 + r18;
        r18 = r19 - r18;
        r17 = r19 - r18;
    L29:
        c r20 = c.f(r17, this.h);
        c r21 = c.f(r18, this.h);
        this.f[0].put("ImageWidth", r20);
        this.f[0].put("ImageLength", r21);
        return;
    L35:
        return;
    L34:
        return;
    L33:
        return;
    L9:
        if (Arrays.equals(r4, r3) == false) goto L11;
        r5 = 12;
        goto L7
    }

    private void i(b r7) throws IOException {
        r7.c(ByteOrder.BIG_ENDIAN);
        byte[] r1 = G;
        r7.d(r1.length);
        int r2 = r1.length + 0;
    L32:
        int r3 = r7.readInt();     // Catch: EOFException -> L30
        int r4 = r2 + 4;     // Catch: EOFException -> L30
        byte[] r5 = new byte[4];     // Catch: EOFException -> L30
        if (r7.read(r5) != 4) goto L29;
        int r6 = r4 + 4;     // Catch: EOFException -> L30
        if (r6 != 16) goto L13;
        if (Arrays.equals(r5, I) == true) goto L13;
        throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");     // Catch: EOFException -> L30
    L13:
        if (Arrays.equals(r5, f813J) == true) goto L37;
        if (Arrays.equals(r5, H) == true) goto L17;
        int r8 = r3 + 4;     // Catch: EOFException -> L30
        r7.d(r8);     // Catch: EOFException -> L30
        r2 = r6 + r8;     // Catch: EOFException -> L30
        goto L32
    L17:
        byte[] r9 = new byte[r3];     // Catch: EOFException -> L30
        if (r7.read(r9) != r3) goto L26;
        int r10 = r7.readInt();     // Catch: EOFException -> L30
        CRC32 r11 = new CRC32();     // Catch: EOFException -> L30
        r11.update(r5);     // Catch: EOFException -> L30
        r11.update(r9);     // Catch: EOFException -> L30
        if (((int) r11.getValue()) != r10) goto L24;
        this.p = r6;     // Catch: EOFException -> L30
        G(r9, 0);     // Catch: EOFException -> L30
        O();     // Catch: EOFException -> L30
        K(new b(r9));     // Catch: EOFException -> L30
        return;
    L24:
        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + r10 + ", calculated CRC value: " + r11.getValue());     // Catch: EOFException -> L30
    L26:
        throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.a.a(r5));     // Catch: EOFException -> L30
    L37:
        return;
    L29:
        throw new IOException("Encountered invalid length while parsing PNG chunktype");     // Catch: EOFException -> L30
    L31:
        throw new IOException("Encountered corrupt PNG file.");
    }

    private void j(b r7) throws IOException {
        r7.d(84);
        byte[] r1 = new byte[4];
        byte[] r2 = new byte[4];
        byte[] r3 = new byte[4];
        r7.read(r1);
        r7.read(r2);
        r7.read(r3);
        int r4 = ByteBuffer.wrap(r1).getInt();
        int r5 = ByteBuffer.wrap(r2).getInt();
        int r6 = ByteBuffer.wrap(r3).getInt();
        byte[] r8 = new byte[r5];
        r7.d(r4 - r7.a());
        r7.read(r8);
        f(new b(r8), r4, 5);
        r7.d(r6 - r7.a());
        r7.c(ByteOrder.BIG_ENDIAN);
        int r9 = r7.readInt();
        int r10 = 0;
    L3:
        if (r10 >= r9) goto L9;
        int r11 = r7.readUnsignedShort();
        int r12 = r7.readUnsignedShort();
        if (r11 == d0.a) goto L6;
        r7.d(r12);
        r10 = r10 + 1;
        goto L3
    L6:
        short r13 = r7.readShort();
        short r14 = r7.readShort();
        c r15 = c.f(r13, this.h);
        c r16 = c.f(r14, this.h);
        this.f[0].put("ImageLength", r15);
        this.f[0].put("ImageWidth", r16);
        return;
    }

    private void k(f r4) throws IOException {
        D(r4);
        H(r4, 0);
        N(r4, 0);
        N(r4, 5);
        N(r4, 4);
        O();
        if (this.d != 8) goto L10;
        c r5 = this.f[1].get("MakerNote");
        if (r5 == null) goto L11;
        f r1 = new f(r5.d);
        r1.c(this.h);
        r1.d(6);
        H(r1, 9);
        c r6 = this.f[9].get("ColorSpace");
        if (r6 == null) goto L12;
        this.f[1].put("ColorSpace", r6);
        return;
    L12:
        return;
    L11:
        return;
    }

    private void l(f r5) throws IOException {
        k(r5);
        c r6 = this.f[0].get("JpgFromRaw");
        if (r6 == null) goto L5;
        f(new b(r6.d), (int) r6.c, 5);
    L5:
        c r7 = this.f[0].get("ISO");
        c r1 = this.f[1].get("PhotographicSensitivity");
        if (r7 == null) goto L10;
        if (r1 != null) goto L11;
        this.f[1].put("PhotographicSensitivity", r7);
        return;
    L11:
        return;
    }

    private void m(f r3) throws IOException {
        byte[] r1 = p0;
        r3.d(r1.length);
        byte[] r2 = new byte[r3.available()];
        r3.readFully(r2);
        this.p = r1.length;
        G(r2, 0);
    }

    private void n(b r6) throws IOException {
        r6.c(ByteOrder.LITTLE_ENDIAN);
        r6.d(K.length);
        int r1 = r6.readInt() + 8;
        byte[] r2 = L;
        r6.d(r2.length);
        int r3 = r2.length + 8;
    L27:
        byte[] r4 = new byte[4];     // Catch: EOFException -> L25
        if (r6.read(r4) != 4) goto L24;
        int r5 = r6.readInt();     // Catch: EOFException -> L25
        int r7 = (r3 + 4) + 4;     // Catch: EOFException -> L25
        if (Arrays.equals(M, r4) == true) goto L8;
        if ((r5 % 2) != 1) goto L16;
        r5 = r5 + 1;     // Catch: EOFException -> L25
    L16:
        r3 = r7 + r5;     // Catch: EOFException -> L25
        if (r3 == r1) goto L32;
        if (r3 > r1) goto L22;
        r6.d(r5);     // Catch: EOFException -> L25
        goto L27
    L22:
        throw new IOException("Encountered WebP file with invalid chunk size");     // Catch: EOFException -> L25
    L32:
        return;
    L8:
        byte[] r8 = new byte[r5];     // Catch: EOFException -> L25
        if (r6.read(r8) != r5) goto L12;
        this.p = r7;     // Catch: EOFException -> L25
        G(r8, 0);     // Catch: EOFException -> L25
        K(new b(r8));     // Catch: EOFException -> L25
        return;
    L12:
        throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.a.a(r4));     // Catch: EOFException -> L25
    L24:
        throw new IOException("Encountered invalid length while parsing WebP chunktype");     // Catch: EOFException -> L25
    L26:
        throw new IOException("Encountered corrupt WebP file.");
    }

    private void o(b r5, HashMap r6) throws IOException {
        c r1 = (c) r6.get("JPEGInterchangeFormat");
        c r7 = (c) r6.get("JPEGInterchangeFormatLength");
        if (r1 == null) goto L19;
        if (r7 == null) goto L20;
        int r2 = r1.i(this.h);
        int r8 = r7.i(this.h);
        if (this.d != 7) goto L8;
        r2 = r2 + this.q;
    L8:
        if (r2 <= 0) goto L21;
        if (r8 <= 0) goto L22;
        this.i = true;
        if (this.a == null) goto L13;
    L17:
        this.l = r2;
        this.m = r8;
        return;
    L13:
        if (this.c != null) goto L17;
        if (this.b != null) goto L17;
        byte[] r3 = new byte[r8];
        r5.skip(r2);
        r5.read(r3);
        this.n = r3;
        goto L17
    L22:
        return;
    L21:
        return;
    L20:
        return;
    }

    private void p(b r19, HashMap r20) throws IOException {
        c r3 = (c) r20.get("StripOffsets");
        c r2 = (c) r20.get("StripByteCounts");
        if (r3 == null) goto L45;
        if (r2 == null) goto L51;
        long[] r4 = androidx.exifinterface.media.a.c(r3.k(this.h));
        long[] r5 = androidx.exifinterface.media.a.c(r2.k(this.h));
        if (r4 != null) goto L8;
    L44:
        String r1 = "stripOffsets should not be null or have zero length.";
    L17:
        Log.w("ExifInterface", r1);
        return;
    L8:
        if (r4.length == 0) goto L44;
        if (r5 != null) goto L12;
    L43:
        r1 = "stripByteCounts should not be null or have zero length.";
        goto L17
    L12:
        if (r5.length == 0) goto L43;
        if (r4.length == r5.length) goto L19;
        r1 = "stripOffsets and stripByteCounts should have same length.";
        goto L17
    L19:
        long r6 = 0;
        int r7 = r5.length;
        int r8 = 0;
    L20:
        if (r8 >= r7) goto L22;
        r6 = r6 + r5[r8];
        r8 = r8 + 1;
        goto L20
    L22:
        int r9 = (int) r6;
        byte[] r10 = new byte[r9];
        this.k = true;
        this.j = true;
        this.i = true;
        int r11 = 0;
        int r12 = 0;
        int r13 = 0;
    L24:
        if (r11 >= r4.length) goto L40;
        int r14 = (int) r4[r11];
        int r15 = (int) r5[r11];
        if (r11 < (r4.length - 1)) goto L28;
    L30:
        int r16 = r14 - r12;
        if (r16 < 0) goto L32;
        long r17 = r16;
        if (r19.skip(r17) != r17) goto L35;
        int r18 = r12 + r16;
        byte[] r110 = new byte[r15];
        if (r19.read(r110) != r15) goto L38;
        r12 = r18 + r15;
        System.arraycopy(r110, 0, r10, r13, r15);
        r13 = r13 + r15;
        r11 = r11 + 1;
        goto L24
    L38:
        return;
    L35:
        return;
    L32:
        return;
    L28:
        if ((r14 + r15) == r4[r11 + 1]) goto L30;
        this.k = false;
        goto L30
    L40:
        this.n = r10;
        if (this.k == false) goto L52;
        this.l = (int) r4[0];
        this.m = r9;
        return;
    L52:
        return;
    L51:
        return;
    }

    private void q(String r3) throws IOException {
        if (r3 == null) goto L18;
        FileInputStream r1 = null;
        this.c = null;
        this.a = r3;
        FileInputStream r2 = new FileInputStream(r3);     // Catch: Throwable -> L14
    L12:
        th = th;
        r1 = r2;
    L15:
        androidx.exifinterface.media.a.b(r1);
        throw th;
    L6:
        if (y(r2.getFD()) == false) goto L8;
        this.b = r2.getFD();     // Catch: Throwable -> L12
    L9:
        C(r2);     // Catch: Throwable -> L12
        androidx.exifinterface.media.a.b(r2);
        return;
    L8:
        this.b = null;     // Catch: Throwable -> L12
    L14:
        th = th;
        goto L15
    L18:
        throw new NullPointerException("filename cannot be null");
    }

    private static boolean r(BufferedInputStream r4) throws IOException {
        byte[] r1 = p0;
        r4.mark(r1.length);
        byte[] r2 = new byte[r1.length];
        r4.read(r2);
        r4.reset();
        int r3 = 0;
    L3:
        byte[] r5 = p0;
        if (r3 >= r5.length) goto L9;
        if (r2[r3] != r5[r3]) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return false;
    L9:
        return true;
    }

    private boolean s(byte[] r15) throws IOException {
        b r1 = null;
        b r2 = new b(r15);     // Catch: Throwable -> L49 Exception -> L56
        long r3 = r2.readInt();     // Catch: Throwable -> L46 Exception -> L48
        byte[] r5 = new byte[4];     // Catch: Throwable -> L46 Exception -> L48
        r2.read(r5);     // Catch: Throwable -> L46 Exception -> L48
        if (Arrays.equals(r5, B) == true) goto L8;
        r2.close();
        return false;
    L8:
        long r6 = 16;
        if (r3 != 1) goto L15;
        r3 = r2.readLong();     // Catch: Throwable -> L46 Exception -> L48
        if (r3 >= 16) goto L17;
        r2.close();
        return false;
    L17:
        if (r3 > r15.length) goto L19;
    L20:
        long r4 = r3 - r6;
        if (r4 >= 8) goto L24;
        r2.close();
        return false;
    L24:
        byte[] r16 = new byte[4];     // Catch: Throwable -> L46 Exception -> L48
        long r7 = 0;
        boolean r8 = false;
        boolean r9 = false;
    L25:
        if (r7 >= (r4 / 4)) goto L45;
        if (r2.read(r16) != 4) goto L29;
        if (r7 == 1) goto L44;
        if (Arrays.equals(r16, C) == false) goto L38;
        r8 = true;
    L40:
        if (r8 == false) goto L44;
        if (r9 == false) goto L44;
        r2.close();
        return true;
    L38:
        if (Arrays.equals(r16, D) == false) goto L40;
        r9 = true;
    L44:
        r7 = r7 + 1;
        goto L25
    L29:
        r2.close();
        return false;
    L45:
        r2.close();
    L55:
        return false;
    L19:
        r3 = r15.length;     // Catch: Throwable -> L46 Exception -> L48
        goto L20
    L15:
        r6 = 8;
    L48:
        r1 = r2;
    L46:
        th = th;
        r1 = r2;
    L50:
        if (r1 == null) goto L52;
        r1.close();
    L52:
        throw th;
    L49:
        th = th;
    L53:
        if (r1 == null) goto L55;
        r1.close();
        goto L55
    }

    private static boolean t(byte[] r4) throws IOException {
        int r1 = 0;
    L3:
        byte[] r2 = A;
        if (r1 >= r2.length) goto L9;
        if (r4[r1] != r2[r1]) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return false;
    L9:
        return true;
    }

    private boolean u(byte[] r4) throws IOException {
        boolean r1 = false;
        b r2 = null;
        b r3 = new b(r4);     // Catch: Throwable -> L15 Exception -> L19
        ByteOrder r5 = F(r3);     // Catch: Throwable -> L12 Exception -> L14
        this.h = r5;     // Catch: Throwable -> L12 Exception -> L14
        r3.c(r5);     // Catch: Throwable -> L12 Exception -> L14
        short r6 = r3.readShort();     // Catch: Throwable -> L12 Exception -> L14
    L6:
        if (r6 != 20306) goto L8;
    L9:
        r1 = true;
    L10:
        r3.close();
        return r1;
    L8:
        if (r6 != 21330) goto L10;
    L14:
        r2 = r3;
    L12:
        th = th;
        r2 = r3;
    L16:
        if (r2 == null) goto L18;
        r2.close();
    L18:
        throw th;
    L15:
        th = th;
    L20:
        if (r2 == null) goto L22;
        r2.close();
    L22:
        return false;
    }

    private boolean v(byte[] r5) throws IOException {
        int r1 = 0;
    L3:
        byte[] r2 = G;
        if (r1 >= r2.length) goto L9;
        if (r5[r1] != r2[r1]) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return false;
    L9:
        return true;
    }

    private boolean w(byte[] r6) throws IOException {
        byte[] r1 = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        int r2 = 0;
    L4:
        if (r2 >= r1.length) goto L9;
        if (r6[r2] != r1[r2]) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    private boolean x(byte[] r4) throws IOException {
        boolean r1 = false;
        b r2 = null;
        b r3 = new b(r4);     // Catch: Throwable -> L13 Exception -> L17
        ByteOrder r5 = F(r3);     // Catch: Throwable -> L10 Exception -> L12
        this.h = r5;     // Catch: Throwable -> L10 Exception -> L12
        r3.c(r5);     // Catch: Throwable -> L10 Exception -> L12
    L6:
        if (r3.readShort() != 85) goto L8;
        r1 = true;
    L8:
        r3.close();
        return r1;
    L12:
        r2 = r3;
    L10:
        th = th;
        r2 = r3;
    L14:
        if (r2 == null) goto L16;
        r2.close();
    L16:
        throw th;
    L13:
        th = th;
    L18:
        if (r2 == null) goto L20;
        r2.close();
    L20:
        return false;
    }

    private static boolean y(FileDescriptor r3) {
        androidx.exifinterface.media.a.C0062a.c(r3, 0, OsConstants.SEEK_CUR);     // Catch: Exception -> L6
        return true;
    L6:
        return false;
    }

    private boolean z(HashMap r6) throws IOException {
        c r1 = (c) r6.get("BitsPerSample");
        if (r1 == null) goto L20;
        int[] r2 = (int[]) r1.k(this.h);
        int[] r3 = x;
        if (Arrays.equals(r3, r2) == false) goto L8;
        return true;
    L8:
        if (this.d != 3) goto L22;
        c r7 = (c) r6.get("PhotometricInterpretation");
        if (r7 == null) goto L23;
        int r8 = r7.i(this.h);
        if (r8 != 1) goto L16;
        if (Arrays.equals(r2, z) == false) goto L16;
    L19:
        return true;
    L16:
        if (r8 == 6) goto L18;
        return false;
    L18:
        if (Arrays.equals(r2, r3) == true) goto L19;
        return false;
    L23:
        return false;
    L22:
        return false;
    L20:
        return false;
    }

    @Nullable
    public String b(@NonNull String r7) {
        if (r7 == null) goto L30;
        c r1 = d(r7);
        if (r1 != null) goto L6;
    L28:
        return null;
    L6:
        if (m0.contains(r7) == true) goto L10;
        return r1.j(this.h);
    L10:
        if (r7.equals("GPSTimeStamp") == false) goto L32;
        int r8 = r1.a;
        if (r8 != 5) goto L14;
    L18:
        e[] r9 = (e[]) r1.k(this.h);
        if (r9 != null) goto L21;
    L25:
        String r10 = "Invalid GPS Timestamp array. array=" + Arrays.toString(r9);
    L16:
        Log.w("ExifInterface", r10);
        return null;
    L21:
        if (r9.length != 3) goto L25;
        e r2 = r9[0];
        e r3 = r9[1];
        e r11 = r9[2];
        return String.format("%02d:%02d:%02d", new Object[]{Integer.valueOf((int) (r2.a / r2.b)), Integer.valueOf((int) (r3.a / r3.b)), Integer.valueOf((int) (r11.a / r11.b))});
    L14:
        if (r8 == 10) goto L18;
        r10 = "GPS Timestamp format is not rational. format=" + r1.a;
        goto L16
    L32:
        return Double.toString(r1.h(this.h));
    L30:
        throw new NullPointerException("tag shouldn't be null");
    }

    public int c(@NonNull String r2, int r3) {
        if (r2 == null) goto L10;
        c r4 = d(r2);
        if (r4 != null) goto L11;
        return r3;
    L11:
        return r4.i(this.h);
    L8:
        return r3;
    L10:
        throw new NullPointerException("tag shouldn't be null");
    }
}
