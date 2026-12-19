package org.msgpack.core.buffer;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import okio.Segment;
import org.msgpack.core.d;

/* JADX INFO: loaded from: classes12.dex */
public class InputStreamBufferInput implements MessageBufferInput {
    private final byte[] buffer;
    private InputStream in;

    public InputStreamBufferInput(InputStream r2) {
        this(r2, Segment.SIZE);
    }

    public InputStreamBufferInput(InputStream r2, int r3) {
        this.in = (InputStream) d.d(r2, "input is null");
        this.buffer = new byte[r3];
    }

    public static MessageBufferInput newBufferInput(InputStream r1) {
        d.d(r1, "InputStream is null");
        if ((r1 instanceof FileInputStream) == false) goto L9;
        FileChannel r0 = ((FileInputStream) r1).getChannel();
        if (r0 == null) goto L9;
        return new ChannelBufferInput(r0);
    L9:
        return new InputStreamBufferInput(r1);
    }

    @Override // org.msgpack.core.buffer.MessageBufferInput, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in.close();
    }

    @Override // org.msgpack.core.buffer.MessageBufferInput
    public MessageBuffer next() throws IOException {
        int r0 = this.in.read(this.buffer);
        if (r0 != (-1)) goto L7;
        return null;
    L7:
        return MessageBuffer.wrap(this.buffer, 0, r0);
    }

    public InputStream reset(InputStream r2) throws IOException {
        InputStream r0 = this.in;
        this.in = r2;
        return r0;
    }
}
