package org.msgpack.core.buffer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes12.dex */
public class ArrayBufferOutput implements MessageBufferOutput {
    private final int bufferSize;
    private MessageBuffer lastBuffer;
    private final List<MessageBuffer> list;

    public ArrayBufferOutput() {
        this(Segment.SIZE);
    }

    public ArrayBufferOutput(int r1) {
        this.bufferSize = r1;
        this.list = new ArrayList();
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public void add(byte[] r1, int r2, int r3) {
        MessageBuffer r4 = MessageBuffer.wrap(r1, r2, r3);
        this.list.add(r4);
    }

    public void clear() {
        this.list.clear();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public int getSize() {
        Iterator<MessageBuffer> r0 = this.list.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L6;
        r1 = r1 + r0.next().size();
        goto L4
    L6:
        return r1;
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public MessageBuffer next(int r2) {
        MessageBuffer r0 = this.lastBuffer;
        if (r0 != null) goto L5;
    L8:
        MessageBuffer r3 = MessageBuffer.allocate(Math.max(this.bufferSize, r2));
        this.lastBuffer = r3;
        return r3;
    L5:
        if (r0.size() <= r2) goto L8;
        return this.lastBuffer;
    }

    public List<MessageBuffer> toBufferList() {
        return new ArrayList(this.list);
    }

    public byte[] toByteArray() {
        byte[] r0 = new byte[getSize()];
        Iterator<MessageBuffer> r1 = this.list.iterator();
        int r3 = 0;
    L4:
        if (r1.hasNext() == false) goto L6;
        MessageBuffer r4 = r1.next();
        r4.getBytes(0, r0, r3, r4.size());
        r3 = r3 + r4.size();
        goto L4
    L6:
        return r0;
    }

    public MessageBuffer toMessageBuffer() {
        if (this.list.size() != 1) goto L7;
        return this.list.get(0);
    L7:
        if (this.list.isEmpty() == false) goto L11;
        return MessageBuffer.allocate(0);
    L11:
        return MessageBuffer.wrap(toByteArray());
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public void write(byte[] r3, int r4, int r5) {
        MessageBuffer r0 = MessageBuffer.allocate(r5);
        r0.putBytes(0, r3, r4, r5);
        this.list.add(r0);
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public void writeBuffer(int r4) {
        this.list.add(this.lastBuffer.slice(0, r4));
        if ((this.lastBuffer.size() - r4) <= (this.bufferSize / 4)) goto L5;
        MessageBuffer r0 = this.lastBuffer;
        MessageBuffer r5 = r0.slice(r4, r0.size() - r4);
    L6:
        this.lastBuffer = r5;
        return;
    L5:
        r5 = null;
        goto L6
    }
}
