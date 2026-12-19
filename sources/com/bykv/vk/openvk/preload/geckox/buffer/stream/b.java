package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends OutputStream {
    public b() {
    }

    public abstract void write(long r1, int r3) throws IOException;

    public abstract void write(long r1, byte[] r3) throws IOException;

    public abstract void write(long r1, byte[] r3, int r4, int r5) throws IOException;
}
