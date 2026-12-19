package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes2.dex */
public class g implements f {
    private File a;
    private FileInputStream b;
    private FileChannel c;

    public g(File r1) throws IOException {
        this.a = r1;
        a();
    }

    public void a() throws IOException {
        FileInputStream r0 = new FileInputStream(this.a);
        this.b = r0;
        this.c = r0.getChannel();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    @Override // com.facebook.soloader.f
    public int f(ByteBuffer r2, long r3) throws IOException {
        return this.c.read(r2, r3);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.c.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer r2) throws IOException {
        return this.c.read(r2);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer r2) throws IOException {
        return this.c.write(r2);
    }
}
