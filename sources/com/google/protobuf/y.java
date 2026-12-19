package com.google.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class y extends InputStream {
    private long currentAddress;
    private byte[] currentArray;
    private int currentArrayOffset;
    private ByteBuffer currentByteBuffer;
    private int currentByteBufferPos;
    private int currentIndex;
    private int dataSize;
    private boolean hasArray;
    private Iterator<ByteBuffer> iterator;

    y(Iterable<ByteBuffer> r3) {
        this.iterator = r3.iterator();
        this.dataSize = 0;
        Iterator<ByteBuffer> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ByteBuffer r1 = r4.next();
        this.dataSize++;
        goto L4
    L6:
        this.currentIndex = -1;
        if (getNextByteBuffer() == true) goto L11;
        this.currentByteBuffer = x.EMPTY_BYTE_BUFFER;
        this.currentIndex = 0;
        this.currentByteBufferPos = 0;
        this.currentAddress = 0;
        return;
    }

    private boolean getNextByteBuffer() {
        this.currentIndex++;
        if (this.iterator.hasNext() == true) goto L5;
        return false;
    L5:
        ByteBuffer r0 = this.iterator.next();
        this.currentByteBuffer = r0;
        this.currentByteBufferPos = r0.position();
        if (this.currentByteBuffer.hasArray() == false) goto L8;
        this.hasArray = true;
        this.currentArray = this.currentByteBuffer.array();
        this.currentArrayOffset = this.currentByteBuffer.arrayOffset();
    L9:
        return true;
    L8:
        this.hasArray = false;
        this.currentAddress = m1.addressOffset(this.currentByteBuffer);
        this.currentArray = null;
        goto L9
    }

    private void updateCurrentByteBufferPos(int r2) {
        int r0 = this.currentByteBufferPos + r2;
        this.currentByteBufferPos = r0;
        if (r0 != this.currentByteBuffer.limit()) goto L6;
        getNextByteBuffer();
        return;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.currentIndex != this.dataSize) goto L7;
        return -1;
    L7:
        if (this.hasArray == false) goto L11;
        byte r0 = this.currentArray[this.currentByteBufferPos + this.currentArrayOffset];
    L9:
        int r1 = r0 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        updateCurrentByteBufferPos(1);
        return r1;
    L11:
        r0 = m1.getByte(((long) this.currentByteBufferPos) + this.currentAddress);
        goto L9
    }

    @Override // java.io.InputStream
    public int read(byte[] r4, int r5, int r6) throws IOException {
        if (this.currentIndex != this.dataSize) goto L6;
        return -1;
    L6:
        int r0 = this.currentByteBuffer.limit();
        int r1 = this.currentByteBufferPos;
        int r2 = r0 - r1;
        if (r6 <= r2) goto L10;
        r6 = r2;
    L10:
        if (this.hasArray == false) goto L12;
        System.arraycopy(this.currentArray, r1 + this.currentArrayOffset, r4, r5, r6);
    L13:
        updateCurrentByteBufferPos(r6);
        return r6;
    L12:
        int r3 = this.currentByteBuffer.position();
        ByteBuffer r7 = (ByteBuffer) this.currentByteBuffer.position(this.currentByteBufferPos);
        this.currentByteBuffer.get(r4, r5, r6);
        ByteBuffer r8 = (ByteBuffer) this.currentByteBuffer.position(r3);
        goto L13
    }
}
