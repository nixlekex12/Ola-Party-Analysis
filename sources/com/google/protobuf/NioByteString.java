package com.google.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class NioByteString extends ByteString.LeafByteString {
    private final ByteBuffer buffer;

    class a extends InputStream {
        private final ByteBuffer buf;
        final /* synthetic */ NioByteString this$0;

        a(NioByteString r1) {
            this.this$0 = r1;
            this.buf = NioByteString.access$000(r1).slice();
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.buf.remaining();
        }

        @Override // java.io.InputStream
        public void mark(int r1) {
            ByteBuffer r2 = (ByteBuffer) this.buf.mark();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.buf.hasRemaining() == true) goto L7;
            return -1;
        L7:
            return this.buf.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }

        @Override // java.io.InputStream
        public int read(byte[] r2, int r3, int r4) throws IOException {
            if (this.buf.hasRemaining() == true) goto L6;
            return -1;
        L6:
            int r5 = Math.min(r4, this.buf.remaining());
            this.buf.get(r2, r3, r5);
            return r5;
        }

        @Override // java.io.InputStream
        public void reset() throws IOException {
            ByteBuffer r0 = (ByteBuffer) this.buf.reset();     // Catch: InvalidMarkException -> L4
            return;
        L4:
            e = move-exception;
            throw new IOException(e);
        }
    }

    NioByteString(ByteBuffer r2) {
        x.checkNotNull(r2, "buffer");
        this.buffer = r2.slice().order(ByteOrder.nativeOrder());
    }

    static /* synthetic */ ByteBuffer access$000(NioByteString r0) {
        return r0.buffer;
    }

    private void readObject(ObjectInputStream r2) throws IOException {
        throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    private ByteBuffer slice(int r4, int r5) {
        if (r4 < this.buffer.position()) goto L10;
        if (r5 > this.buffer.limit()) goto L10;
        if (r4 > r5) goto L10;
        ByteBuffer r0 = this.buffer.slice();
        r0.position(r4 - this.buffer.position());
        r0.limit(r5 - this.buffer.position());
        return r0;
    L10:
        throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)}));
    }

    private Object writeReplace() {
        return ByteString.copyFrom(this.buffer.slice());
    }

    @Override // com.google.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return this.buffer.asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        return Collections.singletonList(asReadOnlyByteBuffer());
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int r2) {
        return this.buffer.get(r2);
    L7:
        e = move-exception;
        throw e;
    L4:
        e = move-exception;
        throw new ArrayIndexOutOfBoundsException(e.getMessage());
    }

    @Override // com.google.protobuf.ByteString
    public void copyTo(ByteBuffer r2) {
        r2.put(this.buffer.slice());
    }

    @Override // com.google.protobuf.ByteString
    protected void copyToInternal(byte[] r2, int r3, int r4, int r5) {
        ByteBuffer r0 = this.buffer.slice();
        r0.position(r3);
        r0.get(r2, r4, r5);
    }

    @Override // com.google.protobuf.ByteString
    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof ByteString) == true) goto L8;
        return false;
    L8:
        ByteString r1 = (ByteString) r6;
        if (size() == r1.size()) goto L12;
        return false;
    L12:
        if (size() != 0) goto L15;
        return true;
    L15:
        if ((r6 instanceof NioByteString) == false) goto L19;
        return this.buffer.equals(((NioByteString) r6).buffer);
    L19:
        if ((r6 instanceof RopeByteString) == false) goto L23;
        return r6.equals(this);
    L23:
        return this.buffer.equals(r1.asReadOnlyByteBuffer());
    }

    @Override // com.google.protobuf.ByteString.LeafByteString
    boolean equalsRange(ByteString r2, int r3, int r4) {
        return substring(0, r4).equals(r2.substring(r3, r4 + r3));
    }

    @Override // com.google.protobuf.ByteString
    public byte internalByteAt(int r1) {
        return byteAt(r1);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
        return Utf8.isValidUtf8(this.buffer);
    }

    @Override // com.google.protobuf.ByteString
    public i newCodedInput() {
        return i.newInstance(this.buffer, true);
    }

    @Override // com.google.protobuf.ByteString
    public InputStream newInput() {
        return new a(this);
    }

    @Override // com.google.protobuf.ByteString
    protected int partialHash(int r3, int r4, int r5) {
        int r0 = r4;
    L4:
        if (r0 >= (r4 + r5)) goto L6;
        r3 = (r3 * 31) + this.buffer.get(r0);
        r0 = r0 + 1;
        goto L4
    L6:
        return r3;
    }

    @Override // com.google.protobuf.ByteString
    protected int partialIsValidUtf8(int r2, int r3, int r4) {
        return Utf8.partialIsValidUtf8(r2, this.buffer, r3, r4 + r3);
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.buffer.remaining();
    }

    @Override // com.google.protobuf.ByteString
    public ByteString substring(int r1, int r2) {
        return new NioByteString(slice(r1, r2));
    L7:
        e = move-exception;
        throw e;
    L4:
        e = move-exception;
        throw new ArrayIndexOutOfBoundsException(e.getMessage());
    }

    @Override // com.google.protobuf.ByteString
    protected String toStringInternal(Charset r5) {
        if (this.buffer.hasArray() == false) goto L5;
        byte[] r0 = this.buffer.array();
        int r1 = this.buffer.arrayOffset() + this.buffer.position();
        int r2 = this.buffer.remaining();
    L7:
        return new String(r0, r1, r2, r5);
    L5:
        r0 = toByteArray();
        r1 = 0;
        r2 = r0.length;
        goto L7
    }

    @Override // com.google.protobuf.ByteString
    void writeTo(h r2) throws IOException {
        r2.writeLazy(this.buffer.slice());
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(OutputStream r2) throws IOException {
        r2.write(toByteArray());
    }

    @Override // com.google.protobuf.ByteString
    void writeToInternal(OutputStream r3, int r4, int r5) throws IOException {
        if (this.buffer.hasArray() == false) goto L6;
        int r0 = (this.buffer.arrayOffset() + this.buffer.position()) + r4;
        r3.write(this.buffer.array(), r0, r5);
        return;
    L6:
        g.write(slice(r4, r5 + r4), r3);
    }
}
