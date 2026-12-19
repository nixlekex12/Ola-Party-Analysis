package org.msgpack.core.buffer;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import okio.Segment;
import org.msgpack.core.d;

/* JADX INFO: loaded from: classes12.dex */
public class ChannelBufferInput implements MessageBufferInput {
    private final MessageBuffer buffer;
    private ReadableByteChannel channel;

    public ChannelBufferInput(ReadableByteChannel r2) {
        this(r2, Segment.SIZE);
    }

    public ChannelBufferInput(ReadableByteChannel r3, int r4) {
        this.channel = (ReadableByteChannel) d.d(r3, "input channel is null");
        if (r4 <= 0) goto L5;
        boolean r5 = true;
    L6:
        d.b(r5, "buffer size must be > 0: " + r4);
        this.buffer = MessageBuffer.allocate(r4);
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // org.msgpack.core.buffer.MessageBufferInput, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.channel.close();
    }

    @Override // org.msgpack.core.buffer.MessageBufferInput
    public MessageBuffer next() throws IOException {
        ByteBuffer r0 = this.buffer.sliceAsByteBuffer();
        if (this.channel.read(r0) != (-1)) goto L6;
        return null;
    L6:
        r0.flip();
        return this.buffer.slice(0, r0.limit());
    }

    public ReadableByteChannel reset(ReadableByteChannel r2) throws IOException {
        ReadableByteChannel r0 = this.channel;
        this.channel = r2;
        return r0;
    }
}
