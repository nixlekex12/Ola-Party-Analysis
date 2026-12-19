package org.msgpack.core.buffer;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public interface MessageBufferOutput extends Closeable, Flushable {
    void add(byte[] r1, int r2, int r3) throws IOException;

    MessageBuffer next(int r1) throws IOException;

    void write(byte[] r1, int r2, int r3) throws IOException;

    void writeBuffer(int r1) throws IOException;
}
