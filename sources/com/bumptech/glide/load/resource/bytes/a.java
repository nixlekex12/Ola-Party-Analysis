package com.bumptech.glide.load.resource.bytes;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.e;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class a implements e<ByteBuffer> {
    private final ByteBuffer a;

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.bytes.a$a, reason: collision with other inner class name */
    public static class C0170a implements e.a<ByteBuffer> {
        public C0170a() {
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public /* bridge */ /* synthetic */ e<ByteBuffer> b(ByteBuffer r1) {
            return c(r1);
        }

        @NonNull
        public e<ByteBuffer> c(ByteBuffer r2) {
            return new a(r2);
        }
    }

    public a(ByteBuffer r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.load.data.e
    @NonNull
    public /* bridge */ /* synthetic */ ByteBuffer a() throws IOException {
        return c();
    }

    @Override // com.bumptech.glide.load.data.e
    public void b() {
    }

    @NonNull
    public ByteBuffer c() {
        this.a.position(0);
        return this.a;
    }
}
