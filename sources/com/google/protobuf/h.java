package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public h() {
    }

    public abstract void write(byte r1) throws IOException;

    public abstract void write(ByteBuffer r1) throws IOException;

    public abstract void write(byte[] r1, int r2, int r3) throws IOException;

    public abstract void writeLazy(ByteBuffer r1) throws IOException;

    public abstract void writeLazy(byte[] r1, int r2, int r3) throws IOException;
}
