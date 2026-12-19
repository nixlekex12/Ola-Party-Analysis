package com.thunder.livesdk.helper;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class a extends Marshallable {
    public c mMshBuffer;

    public a() {
        super(false);
    }

    public byte[] HPmarshall(c r1) {
        this.mMshBuffer = r1;
        this.mBuffer = r1.b();
        return marshall();
    }

    public c getMshBuffer() {
        return this.mMshBuffer;
    }

    @Override // com.thunder.livesdk.helper.Marshallable
    protected void increase_capacity(int r2) {
        this.mMshBuffer.a(r2);
        this.mBuffer = this.mMshBuffer.b();
    }

    public void popMarshallable(c r1) {
        this.mMshBuffer = r1;
        ByteBuffer r2 = r1.b();
        this.mBuffer = r2;
        unmarshall(r2);
    }

    public void pushMarshallable(c r1) {
        this.mMshBuffer = r1;
        ByteBuffer r2 = r1.b();
        this.mBuffer = r2;
        marshall(r2);
    }
}
