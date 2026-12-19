package org.msgpack.core.buffer;

import java.nio.ByteBuffer;
import org.msgpack.core.d;

/* JADX INFO: loaded from: classes12.dex */
public class MessageBufferBE extends MessageBuffer {
    private MessageBufferBE(Object r1, long r2, int r4) {
        super(r1, r2, r4);
    }

    MessageBufferBE(ByteBuffer r1) {
        super(r1);
    }

    MessageBufferBE(byte[] r1, int r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public double getDouble(int r7) {
        return MessageBuffer.unsafe.getDouble(this.base, this.address + ((long) r7));
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public float getFloat(int r7) {
        return MessageBuffer.unsafe.getFloat(this.base, this.address + ((long) r7));
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public int getInt(int r7) {
        return MessageBuffer.unsafe.getInt(this.base, this.address + ((long) r7));
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public long getLong(int r7) {
        return MessageBuffer.unsafe.getLong(this.base, this.address + ((long) r7));
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public short getShort(int r7) {
        return MessageBuffer.unsafe.getShort(this.base, this.address + ((long) r7));
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putDouble(int r7, double r8) {
        MessageBuffer.unsafe.putDouble(this.base, this.address + ((long) r7), r8);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putInt(int r7, int r8) {
        MessageBuffer.unsafe.putInt(this.base, this.address + ((long) r7), r8);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putLong(int r7, long r8) {
        MessageBuffer.unsafe.putLong(this.base, this.address + ((long) r7), r8);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putShort(int r7, short r8) {
        MessageBuffer.unsafe.putShort(this.base, this.address + ((long) r7), r8);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public /* bridge */ /* synthetic */ MessageBuffer slice(int r1, int r2) {
        return slice(r1, r2);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public MessageBufferBE slice(int r7, int r8) {
        if (r7 != 0) goto L7;
        if (r8 != size()) goto L7;
        return this;
    L7:
        if ((r7 + r8) > size()) goto L9;
        boolean r0 = true;
    L10:
        d.a(r0);
        return new MessageBufferBE(this.base, this.address + ((long) r7), r8);
    L9:
        r0 = false;
        goto L10
    }
}
