package com.google.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
public abstract class ByteString implements Iterable<Byte>, Serializable {
    static final int CONCATENATE_BY_COPY_SIZE = 128;
    public static final ByteString EMPTY = null;
    static final int MAX_READ_FROM_CHUNK_SIZE = 8192;
    static final int MIN_READ_FROM_CHUNK_SIZE = 256;
    private static final int UNSIGNED_BYTE_MASK = 255;
    private static final Comparator<ByteString> UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = null;
    private static final e byteArrayCopier = null;
    private int hash;

    private static final class BoundedByteString extends LiteralByteString {
        private static final long serialVersionUID = 1;
        private final int bytesLength;
        private final int bytesOffset;

        BoundedByteString(byte[] r2, int r3, int r4) {
            super(r2);
            ByteString.checkRange(r3, r3 + r4, r2.length);
            this.bytesOffset = r3;
            this.bytesLength = r4;
        }

        private void readObject(ObjectInputStream r2) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString, com.google.protobuf.ByteString
        public byte byteAt(int r3) {
            ByteString.checkIndex(r3, size());
            return this.bytes[this.bytesOffset + r3];
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString, com.google.protobuf.ByteString
        protected void copyToInternal(byte[] r3, int r4, int r5, int r6) {
            System.arraycopy(this.bytes, getOffsetIntoBytes() + r4, r3, r5, r6);
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString
        protected int getOffsetIntoBytes() {
            return this.bytesOffset;
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString, com.google.protobuf.ByteString
        byte internalByteAt(int r3) {
            return this.bytes[this.bytesOffset + r3];
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString, com.google.protobuf.ByteString
        public int size() {
            return this.bytesLength;
        }

        Object writeReplace() {
            return ByteString.wrap(toByteArray());
        }
    }

    static abstract class LeafByteString extends ByteString {
        LeafByteString() {
        }

        abstract boolean equalsRange(ByteString r1, int r2, int r3);

        @Override // com.google.protobuf.ByteString
        protected final int getTreeDepth() {
            return 0;
        }

        @Override // com.google.protobuf.ByteString
        protected final boolean isBalanced() {
            return true;
        }

        @Override // com.google.protobuf.ByteString, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        @Override // com.google.protobuf.ByteString
        void writeToReverse(com.google.protobuf.h r1) throws IOException {
            writeTo(r1);
        }
    }

    private static class LiteralByteString extends LeafByteString {
        private static final long serialVersionUID = 1;
        protected final byte[] bytes;

        LiteralByteString(byte[] r1) {
            r1.getClass();
            this.bytes = r1;
        }

        @Override // com.google.protobuf.ByteString
        public final ByteBuffer asReadOnlyByteBuffer() {
            return ByteBuffer.wrap(this.bytes, getOffsetIntoBytes(), size()).asReadOnlyBuffer();
        }

        @Override // com.google.protobuf.ByteString
        public final List<ByteBuffer> asReadOnlyByteBufferList() {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        @Override // com.google.protobuf.ByteString
        public byte byteAt(int r2) {
            return this.bytes[r2];
        }

        @Override // com.google.protobuf.ByteString
        public final void copyTo(ByteBuffer r4) {
            r4.put(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // com.google.protobuf.ByteString
        protected void copyToInternal(byte[] r2, int r3, int r4, int r5) {
            System.arraycopy(this.bytes, r3, r2, r4, r5);
        }

        @Override // com.google.protobuf.ByteString
        public final boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof ByteString) == true) goto L9;
            return false;
        L9:
            if (size() == ((ByteString) r5).size()) goto L12;
            return false;
        L12:
            if (size() != 0) goto L15;
            return true;
        L15:
            if ((r5 instanceof LiteralByteString) == false) goto L24;
            LiteralByteString r6 = (LiteralByteString) r5;
            int r0 = peekCachedHashCode();
            int r1 = r6.peekCachedHashCode();
            if (r0 == 0) goto L22;
            if (r1 == 0) goto L22;
            if (r0 == r1) goto L22;
            return false;
        L22:
            return equalsRange(r6, 0, size());
        L24:
            return r5.equals(this);
        }

        @Override // com.google.protobuf.ByteString.LeafByteString
        final boolean equalsRange(ByteString r6, int r7, int r8) {
            if (r8 > r6.size()) goto L21;
            int r0 = r7 + r8;
            if (r0 > r6.size()) goto L19;
            if ((r6 instanceof LiteralByteString) == false) goto L17;
            LiteralByteString r9 = (LiteralByteString) r6;
            byte[] r1 = this.bytes;
            byte[] r2 = r9.bytes;
            int r3 = getOffsetIntoBytes() + r8;
            int r10 = getOffsetIntoBytes();
            int r11 = r9.getOffsetIntoBytes() + r7;
        L9:
            if (r10 >= r3) goto L14;
            if (r1[r10] != r2[r11]) goto L12;
            r10 = r10 + 1;
            r11 = r11 + 1;
            goto L9
        L12:
            return false;
        L14:
            return true;
        L17:
            return r6.substring(r7, r0).equals(substring(0, r8));
        L19:
            throw new IllegalArgumentException("Ran off end of other: " + r7 + ", " + r8 + ", " + r6.size());
        L21:
            throw new IllegalArgumentException("Length too large: " + r8 + size());
        }

        protected int getOffsetIntoBytes() {
            return 0;
        }

        @Override // com.google.protobuf.ByteString
        byte internalByteAt(int r2) {
            return this.bytes[r2];
        }

        @Override // com.google.protobuf.ByteString
        public final boolean isValidUtf8() {
            int r0 = getOffsetIntoBytes();
            return Utf8.isValidUtf8(this.bytes, r0, size() + r0);
        }

        @Override // com.google.protobuf.ByteString
        public final com.google.protobuf.i newCodedInput() {
            return com.google.protobuf.i.newInstance(this.bytes, getOffsetIntoBytes(), size(), true);
        }

        @Override // com.google.protobuf.ByteString
        public final InputStream newInput() {
            return new ByteArrayInputStream(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // com.google.protobuf.ByteString
        protected final int partialHash(int r3, int r4, int r5) {
            return x.partialHash(r3, this.bytes, getOffsetIntoBytes() + r4, r5);
        }

        @Override // com.google.protobuf.ByteString
        protected final int partialIsValidUtf8(int r2, int r3, int r4) {
            int r0 = getOffsetIntoBytes() + r3;
            return Utf8.partialIsValidUtf8(r2, this.bytes, r0, r4 + r0);
        }

        @Override // com.google.protobuf.ByteString
        public int size() {
            return this.bytes.length;
        }

        @Override // com.google.protobuf.ByteString
        public final ByteString substring(int r4, int r5) {
            int r6 = ByteString.checkRange(r4, r5, size());
            if (r6 != 0) goto L7;
            return ByteString.EMPTY;
        L7:
            return new BoundedByteString(this.bytes, getOffsetIntoBytes() + r4, r6);
        }

        @Override // com.google.protobuf.ByteString
        protected final String toStringInternal(Charset r5) {
            return new String(this.bytes, getOffsetIntoBytes(), size(), r5);
        }

        @Override // com.google.protobuf.ByteString
        final void writeTo(com.google.protobuf.h r4) throws IOException {
            r4.writeLazy(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // com.google.protobuf.ByteString
        public final void writeTo(OutputStream r2) throws IOException {
            r2.write(toByteArray());
        }

        @Override // com.google.protobuf.ByteString
        final void writeToInternal(OutputStream r3, int r4, int r5) throws IOException {
            r3.write(this.bytes, getOffsetIntoBytes() + r4, r5);
        }
    }

    class a extends c {
        private final int limit;
        private int position;
        final /* synthetic */ ByteString this$0;

        a(ByteString r1) {
            this.this$0 = r1;
            this.limit = r1.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.position >= this.limit) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.protobuf.ByteString.c, com.google.protobuf.ByteString.f
        public byte nextByte() {
            int r0 = this.position;
            if (r0 >= this.limit) goto L7;
            this.position = r0 + 1;
            return this.this$0.internalByteAt(r0);
        L7:
            throw new NoSuchElementException();
        }
    }

    class b implements Comparator<ByteString> {
        b() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.ByteString$f, java.util.Iterator] */
        /* JADX WARN: Type inference failed for: r1v0, types: [com.google.protobuf.ByteString$f, java.util.Iterator] */
        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(ByteString r5, ByteString r6) {
            ?? r0 = r5.iterator();
            ?? r1 = r6.iterator();
        L4:
            if (r0.hasNext() == false) goto L11;
            if (r1.hasNext() == false) goto L11;
            int r2 = Integer.valueOf(ByteString.access$200(r0.nextByte())).compareTo(Integer.valueOf(ByteString.access$200(r1.nextByte())));
            if (r2 == 0) goto L4;
            return r2;
        L11:
            return Integer.valueOf(r5.size()).compareTo(Integer.valueOf(r6.size()));
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(ByteString r1, ByteString r2) {
            return compare2(r1, r2);
        }
    }

    static abstract class c implements f {
        c() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Byte next() {
            return next();
        }

        @Override // com.google.protobuf.ByteString.f
        public abstract /* synthetic */ byte nextByte();

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private static final class d implements e {
        private d() {
        }

        /* synthetic */ d(a r1) {
            this();
        }

        @Override // com.google.protobuf.ByteString.e
        public byte[] copyFrom(byte[] r1, int r2, int r3) {
            return Arrays.copyOfRange(r1, r2, r3 + r2);
        }
    }

    private interface e {
        byte[] copyFrom(byte[] r1, int r2, int r3);
    }

    public interface f extends Iterator<Byte> {
        byte nextByte();
    }

    static final class g {
        private final byte[] buffer;
        private final CodedOutputStream output;

        private g(int r1) {
            byte[] r2 = new byte[r1];
            this.buffer = r2;
            this.output = CodedOutputStream.newInstance(r2);
        }

        /* synthetic */ g(int r1, a r2) {
            this(r1);
        }

        public ByteString build() {
            this.output.checkNoSpaceLeft();
            return new LiteralByteString(this.buffer);
        }

        public CodedOutputStream getCodedOutput() {
            return this.output;
        }
    }

    public static final class h extends OutputStream {
        private static final byte[] EMPTY_BYTE_ARRAY = null;
        private byte[] buffer;
        private int bufferPos;
        private final ArrayList<ByteString> flushedBuffers;
        private int flushedBuffersTotalBytes;
        private final int initialCapacity;

        static {
            EMPTY_BYTE_ARRAY = new byte[0];
        }

        h(int r2) {
            if (r2 < 0) goto L7;
            this.initialCapacity = r2;
            this.flushedBuffers = new ArrayList();
            this.buffer = new byte[r2];
            return;
        L7:
            throw new IllegalArgumentException("Buffer size < 0");
        }

        private byte[] copyArray(byte[] r3, int r4) {
            byte[] r0 = new byte[r4];
            System.arraycopy(r3, 0, r0, 0, Math.min(r3.length, r4));
            return r0;
        }

        private void flushFullBuffer(int r4) {
            this.flushedBuffers.add(new LiteralByteString(this.buffer));
            int r0 = this.flushedBuffersTotalBytes + this.buffer.length;
            this.flushedBuffersTotalBytes = r0;
            this.buffer = new byte[Math.max(this.initialCapacity, Math.max(r4, r0 >>> 1))];
            this.bufferPos = 0;
        }

        private void flushLastBuffer() {
            int r0 = this.bufferPos;
            byte[] r1 = this.buffer;
            if (r0 >= r1.length) goto L6;
            if (r0 <= 0) goto L7;
            this.flushedBuffers.add(new LiteralByteString(copyArray(r1, r0)));
        L7:
            this.flushedBuffersTotalBytes += this.bufferPos;
            this.bufferPos = 0;
            return;
        L6:
            this.flushedBuffers.add(new LiteralByteString(this.buffer));
            this.buffer = EMPTY_BYTE_ARRAY;
            goto L7
        }

        public synchronized void reset() {
            monitor-enter(this);
            this.flushedBuffers.clear();     // Catch: Throwable -> L6
            this.flushedBuffersTotalBytes = 0;     // Catch: Throwable -> L6
            this.bufferPos = 0;     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        public synchronized int size() {
            monitor-enter(this);
            int r0 = this.flushedBuffersTotalBytes + this.bufferPos;
            monitor-exit(this);
            return r0;
        L7:
            th = move-exception;
            throw th;
        }

        public synchronized ByteString toByteString() {
            monitor-enter(this);
            flushLastBuffer();     // Catch: Throwable -> L6
            ByteString r0 = ByteString.copyFrom(this.flushedBuffers);     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size())});
        }

        @Override // java.io.OutputStream
        public synchronized void write(int r4) {
            monitor-enter(this);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (this.bufferPos != this.buffer.length) goto L6;
            flushFullBuffer(1);     // Catch: Throwable -> L9
        L6:
            byte[] r0 = this.buffer;     // Catch: Throwable -> L9
            int r1 = this.bufferPos;     // Catch: Throwable -> L9
            this.bufferPos = r1 + 1;     // Catch: Throwable -> L9
            r0[r1] = (byte) r4;     // Catch: Throwable -> L9
            monitor-exit(this);
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] r4, int r5, int r6) {
            monitor-enter(this);
            byte[] r0 = this.buffer;     // Catch: Throwable -> L9
            int r1 = r0.length;     // Catch: Throwable -> L9
            int r2 = this.bufferPos;     // Catch: Throwable -> L9
            if (r6 > (r1 - r2)) goto L6;
            System.arraycopy(r4, r5, r0, r2, r6);     // Catch: Throwable -> L9
            this.bufferPos += r6;     // Catch: Throwable -> L9
        L7:
            monitor-exit(this);
            return;
        L6:
            int r3 = r0.length - r2;     // Catch: Throwable -> L9
            System.arraycopy(r4, r5, r0, r2, r3);     // Catch: Throwable -> L9
            int r7 = r6 - r3;     // Catch: Throwable -> L9
            flushFullBuffer(r7);     // Catch: Throwable -> L9
            System.arraycopy(r4, r5 + r3, this.buffer, 0, r7);     // Catch: Throwable -> L9
            this.bufferPos = r7;     // Catch: Throwable -> L9
        L9:
            th = move-exception;
            throw th;
        }

        public void writeTo(OutputStream r7) throws IOException {
            monitor-enter(this);
            ArrayList<ByteString> r0 = this.flushedBuffers;     // Catch: Throwable -> L10
            ByteString[] r1 = (ByteString[]) r0.toArray(new ByteString[r0.size()]);     // Catch: Throwable -> L10
            byte[] r2 = this.buffer;     // Catch: Throwable -> L10
            int r3 = this.bufferPos;     // Catch: Throwable -> L10
            monitor-exit(this);     // Catch: Throwable -> L10
            int r4 = r1.length;
            int r5 = 0;
        L6:
            if (r5 >= r4) goto L8;
            r1[r5].writeTo(r7);
            r5 = r5 + 1;
            goto L6
        L8:
            r7.write(copyArray(r2, r3));
            return;
        L10:
            th = move-exception;
            throw th;
        }
    }

    private static final class i implements e {
        private i() {
        }

        /* synthetic */ i(a r1) {
            this();
        }

        @Override // com.google.protobuf.ByteString.e
        public byte[] copyFrom(byte[] r3, int r4, int r5) {
            byte[] r0 = new byte[r5];
            System.arraycopy(r3, r4, r0, 0, r5);
            return r0;
        }
    }

    static {
        EMPTY = new LiteralByteString(x.EMPTY_BYTE_ARRAY);
        a r1 = null;
        if (com.google.protobuf.d.isOnAndroidDevice() == false) goto L5;
        e r0 = new i(r1);
    L6:
        byteArrayCopier = r0;
        UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new b();
        return;
    L5:
        r0 = new d(r1);
        goto L6
    }

    ByteString() {
    }

    static /* synthetic */ int access$200(byte r0) {
        return toInt(r0);
    }

    private static ByteString balancedConcat(Iterator<ByteString> r2, int r3) {
        if (r3 < 1) goto L9;
        if (r3 == 1) goto L10;
        int r0 = r3 >>> 1;
        return balancedConcat(r2, r0).concat(balancedConcat(r2, r3 - r0));
    L10:
        return r2.next();
    L9:
        throw new IllegalArgumentException(String.format("length (%s) must be >= 1", new Object[]{Integer.valueOf(r3)}));
    }

    static void checkIndex(int r3, int r4) {
        if (((r4 - (r3 + 1)) | r3) >= 0) goto L9;
        if (r3 >= 0) goto L8;
        throw new ArrayIndexOutOfBoundsException("Index < 0: " + r3);
    L8:
        throw new ArrayIndexOutOfBoundsException("Index > length: " + r3 + ", " + r4);
    }

    @CanIgnoreReturnValue
    static int checkRange(int r3, int r4, int r5) {
        int r0 = r4 - r3;
        if ((((r3 | r4) | r0) | (r5 - r4)) >= 0) goto L12;
        if (r3 < 0) goto L11;
        if (r4 >= r3) goto L9;
        throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + r3 + ", " + r4);
    L9:
        throw new IndexOutOfBoundsException("End index: " + r4 + " >= " + r5);
    L11:
        throw new IndexOutOfBoundsException("Beginning index: " + r3 + " < 0");
    L12:
        return r0;
    }

    public static ByteString copyFrom(Iterable<ByteString> r3) {
        if ((r3 instanceof Collection) == true) goto L8;
        int r0 = 0;
        Iterator<ByteString> r1 = r3.iterator();
    L6:
        if (r1.hasNext() == false) goto L9;
        r1.next();
        r0 = r0 + 1;
    L9:
        if (r0 != 0) goto L13;
        return EMPTY;
    L13:
        return balancedConcat(r3.iterator(), r0);
    L8:
        r0 = ((Collection) r3).size();
        goto L9
    }

    public static ByteString copyFrom(String r1, String r2) throws UnsupportedEncodingException {
        return new LiteralByteString(r1.getBytes(r2));
    }

    public static ByteString copyFrom(String r1, Charset r2) {
        return new LiteralByteString(r1.getBytes(r2));
    }

    public static ByteString copyFrom(ByteBuffer r1) {
        return copyFrom(r1, r1.remaining());
    }

    public static ByteString copyFrom(ByteBuffer r2, int r3) {
        checkRange(0, r3, r2.remaining());
        byte[] r4 = new byte[r3];
        r2.get(r4);
        return new LiteralByteString(r4);
    }

    public static ByteString copyFrom(byte[] r2) {
        return copyFrom(r2, 0, r2.length);
    }

    public static ByteString copyFrom(byte[] r2, int r3, int r4) {
        checkRange(r3, r3 + r4, r2.length);
        return new LiteralByteString(byteArrayCopier.copyFrom(r2, r3, r4));
    }

    public static ByteString copyFromUtf8(String r2) {
        return new LiteralByteString(r2.getBytes(x.UTF_8));
    }

    public static final ByteString empty() {
        return EMPTY;
    }

    private static int extractHexDigit(String r3, int r4) {
        int r0 = hexDigit(r3.charAt(r4));
        if (r0 == (-1)) goto L6;
        return r0;
    L6:
        throw new NumberFormatException("Invalid hexString " + r3 + " must only contain [0-9a-fA-F] but contained " + r3.charAt(r4) + " at index " + r4);
    }

    public static ByteString fromHex(@CompileTimeConstant String r5) {
        if ((r5.length() % 2) != 0) goto L10;
        int r0 = r5.length() / 2;
        byte[] r1 = new byte[r0];
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L8;
        int r3 = r2 * 2;
        r1[r2] = (byte) (extractHexDigit(r5, r3 + 1) | (extractHexDigit(r5, r3) << 4));
        r2 = r2 + 1;
        goto L5
    L8:
        return new LiteralByteString(r1);
    L10:
        throw new NumberFormatException("Invalid hexString " + r5 + " of length " + r5.length() + " must be even.");
    }

    private static int hexDigit(char r2) {
        if (r2 >= '0') goto L5;
    L8:
        char r0 = 'A';
        if (r2 >= 'A') goto L11;
    L14:
        r0 = 'a';
        if (r2 >= 'a') goto L17;
        return -1;
    L17:
        if (r2 <= 'f') goto L13;
        return -1;
    L13:
        return (r2 - r0) + 10;
    L11:
        if (r2 > 'F') goto L14;
    L5:
        if (r2 > '9') goto L8;
        return r2 - '0';
    }

    static g newCodedBuilder(int r2) {
        return new g(r2, null);
    }

    public static h newOutput() {
        return new h(128);
    }

    public static h newOutput(int r1) {
        return new h(r1);
    }

    private static ByteString readChunk(InputStream r5, int r6) throws IOException {
        byte[] r0 = new byte[r6];
        int r2 = 0;
    L3:
        if (r2 >= r6) goto L8;
        int r3 = r5.read(r0, r2, r6 - r2);
        if (r3 == (-1)) goto L8;
        r2 = r2 + r3;
    L8:
        if (r2 != 0) goto L12;
        return null;
    L12:
        return copyFrom(r0, 0, r2);
    }

    public static ByteString readFrom(InputStream r2) throws IOException {
        return readFrom(r2, MIN_READ_FROM_CHUNK_SIZE, 8192);
    }

    public static ByteString readFrom(InputStream r0, int r1) throws IOException {
        return readFrom(r0, r1, r1);
    }

    public static ByteString readFrom(InputStream r2, int r3, int r4) throws IOException {
        ArrayList r0 = new ArrayList();
    L3:
        ByteString r1 = readChunk(r2, r3);
        if (r1 == null) goto L6;
        r0.add(r1);
        r3 = Math.min(r3 * 2, r4);
        goto L3
    L6:
        return copyFrom(r0);
    }

    private static int toInt(byte r0) {
        return r0 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private String truncateAndEscapeForDisplay() {
        if (size() > 50) goto L6;
        return h1.escapeBytes(this);
    L6:
        return h1.escapeBytes(substring(0, 47)) + "...";
    }

    public static Comparator<ByteString> unsignedLexicographicalComparator() {
        return UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    static ByteString wrap(ByteBuffer r3) {
        if (r3.hasArray() == false) goto L7;
        int r0 = r3.arrayOffset();
        return wrap(r3.array(), r0 + r3.position(), r3.remaining());
    L7:
        return new NioByteString(r3);
    }

    static ByteString wrap(byte[] r1) {
        return new LiteralByteString(r1);
    }

    static ByteString wrap(byte[] r1, int r2, int r3) {
        return new BoundedByteString(r1, r2, r3);
    }

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List<ByteBuffer> asReadOnlyByteBufferList();

    public abstract byte byteAt(int r1);

    public final ByteString concat(ByteString r4) {
        if ((Integer.MAX_VALUE - size()) < r4.size()) goto L7;
        return RopeByteString.concatenate(this, r4);
    L7:
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + r4.size());
    }

    public abstract void copyTo(ByteBuffer r1);

    public void copyTo(byte[] r3, int r4) {
        copyTo(r3, 0, r4, size());
    }

    @Deprecated
    public final void copyTo(byte[] r3, int r4, int r5, int r6) {
        checkRange(r4, r4 + r6, size());
        checkRange(r5, r5 + r6, r3.length);
        if (r6 <= 0) goto L6;
        copyToInternal(r3, r4, r5, r6);
        return;
    }

    protected abstract void copyToInternal(byte[] r1, int r2, int r3, int r4);

    public final boolean endsWith(ByteString r3) {
        if (size() >= r3.size()) goto L5;
    L7:
        return false;
    L5:
        if (substring(size() - r3.size()).equals(r3) == false) goto L7;
        return true;
    }

    public abstract boolean equals(Object r1);

    protected abstract int getTreeDepth();

    public final int hashCode() {
        int r0 = this.hash;
        if (r0 != 0) goto L8;
        int r1 = size();
        r0 = partialHash(r1, 0, r1);
        if (r0 != 0) goto L7;
        r0 = 1;
    L7:
        this.hash = r0;
    L8:
        return r0;
    }

    abstract byte internalByteAt(int r1);

    protected abstract boolean isBalanced();

    public final boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public abstract boolean isValidUtf8();

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new a(this);
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: iterator, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator2() {
        return iterator();
    }

    public abstract com.google.protobuf.i newCodedInput();

    public abstract InputStream newInput();

    protected abstract int partialHash(int r1, int r2, int r3);

    protected abstract int partialIsValidUtf8(int r1, int r2, int r3);

    protected final int peekCachedHashCode() {
        return this.hash;
    }

    public abstract int size();

    public final boolean startsWith(ByteString r4) {
        if (size() >= r4.size()) goto L5;
        return false;
    L5:
        if (substring(0, r4.size()).equals(r4) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final ByteString substring(int r2) {
        return substring(r2, size());
    }

    public abstract ByteString substring(int r1, int r2);

    public final byte[] toByteArray() {
        int r0 = size();
        if (r0 == 0) goto L5;
        byte[] r1 = new byte[r0];
        copyToInternal(r1, 0, 0, r0);
        return r1;
    L5:
        return x.EMPTY_BYTE_ARRAY;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), truncateAndEscapeForDisplay()});
    }

    public final String toString(String r3) throws UnsupportedEncodingException {
        return toString(Charset.forName(r3));
    L4:
        e = move-exception;
        UnsupportedEncodingException r1 = new UnsupportedEncodingException(r3);
        r1.initCause(e);
        throw r1;
    }

    public final String toString(Charset r2) {
        if (size() != 0) goto L6;
        return "";
    L6:
        return toStringInternal(r2);
    }

    protected abstract String toStringInternal(Charset r1);

    public final String toStringUtf8() {
        return toString(x.UTF_8);
    }

    abstract void writeTo(com.google.protobuf.h r1) throws IOException;

    public abstract void writeTo(OutputStream r1) throws IOException;

    final void writeTo(OutputStream r3, int r4, int r5) throws IOException {
        checkRange(r4, r4 + r5, size());
        if (r5 <= 0) goto L6;
        writeToInternal(r3, r4, r5);
        return;
    }

    abstract void writeToInternal(OutputStream r1, int r2, int r3) throws IOException;

    abstract void writeToReverse(com.google.protobuf.h r1) throws IOException;
}
