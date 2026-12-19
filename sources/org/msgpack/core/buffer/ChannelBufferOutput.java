package org.msgpack.core.buffer;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import okio.Segment;
import org.msgpack.core.d;

/* JADX INFO: loaded from: classes12.dex */
public class ChannelBufferOutput implements MessageBufferOutput {
    private MessageBuffer buffer;
    private WritableByteChannel channel;

    public ChannelBufferOutput(WritableByteChannel r2) {
        this(r2, Segment.SIZE);
    }

    public ChannelBufferOutput(WritableByteChannel r2, int r3) {
        this.channel = (WritableByteChannel) d.d(r2, "output channel is null");
        this.buffer = MessageBuffer.allocate(r3);
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public void add(byte[] r1, int r2, int r3) throws IOException {
        write(r1, r2, r3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.channel.close();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public MessageBuffer next(int r2) throws IOException {
        if (this.buffer.size() >= r2) goto L6;
        this.buffer = MessageBuffer.allocate(r2);
    L6:
        return this.buffer;
    }

    public WritableByteChannel reset(WritableByteChannel r2) throws IOException {
        WritableByteChannel r0 = this.channel;
        this.channel = r2;
        return r0;
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public void write(byte[] r1, int r2, int r3) throws IOException {
        ByteBuffer r4 = ByteBuffer.wrap(r1, r2, r3);
    L4:
        if (r4.hasRemaining() == false) goto L6;
        this.channel.write(r4);
        goto L4
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public void writeBuffer(int r3) throws IOException {
        ByteBuffer r4 = this.buffer.sliceAsByteBuffer(0, r3);
    L4:
        if (r4.hasRemaining() == false) goto L6;
        this.channel.write(r4);
        goto L4
    }
}
