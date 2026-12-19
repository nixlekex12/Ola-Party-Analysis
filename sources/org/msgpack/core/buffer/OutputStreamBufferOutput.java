package org.msgpack.core.buffer;

import java.io.IOException;
import java.io.OutputStream;
import okio.Segment;
import org.msgpack.core.d;

/* JADX INFO: loaded from: classes12.dex */
public class OutputStreamBufferOutput implements MessageBufferOutput {
    private MessageBuffer buffer;
    private OutputStream out;

    public OutputStreamBufferOutput(OutputStream r2) {
        this(r2, Segment.SIZE);
    }

    public OutputStreamBufferOutput(OutputStream r2, int r3) {
        this.out = (OutputStream) d.d(r2, "output is null");
        this.buffer = MessageBuffer.allocate(r3);
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public void add(byte[] r1, int r2, int r3) throws IOException {
        write(r1, r2, r3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public MessageBuffer next(int r2) throws IOException {
        if (this.buffer.size() >= r2) goto L6;
        this.buffer = MessageBuffer.allocate(r2);
    L6:
        return this.buffer;
    }

    public OutputStream reset(OutputStream r2) throws IOException {
        OutputStream r0 = this.out;
        this.out = r2;
        return r0;
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public void write(byte[] r2, int r3, int r4) throws IOException {
        this.out.write(r2, r3, r4);
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public void writeBuffer(int r3) throws IOException {
        write(this.buffer.array(), this.buffer.arrayOffset(), r3);
    }
}
