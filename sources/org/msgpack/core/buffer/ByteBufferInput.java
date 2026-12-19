package org.msgpack.core.buffer;

import java.nio.ByteBuffer;
import org.msgpack.core.d;

/* JADX INFO: loaded from: classes12.dex */
public class ByteBufferInput implements MessageBufferInput {
    private ByteBuffer input;
    private boolean isRead;

    public ByteBufferInput(ByteBuffer r2) {
        this.input = ((ByteBuffer) d.d(r2, "input ByteBuffer is null")).slice();
    }

    @Override // org.msgpack.core.buffer.MessageBufferInput, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // org.msgpack.core.buffer.MessageBufferInput
    public MessageBuffer next() {
        if (this.isRead == false) goto L6;
        return null;
    L6:
        MessageBuffer r0 = MessageBuffer.wrap(this.input);
        this.isRead = true;
        return r0;
    }

    public ByteBuffer reset(ByteBuffer r3) {
        ByteBuffer r0 = this.input;
        this.input = ((ByteBuffer) d.d(r3, "input ByteBuffer is null")).slice();
        this.isRead = false;
        return r0;
    }
}
