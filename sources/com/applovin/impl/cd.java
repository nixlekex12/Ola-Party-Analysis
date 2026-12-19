package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface cd {

    public static final class a {
        public final fd a;
        public final MediaFormat b;
        public final d9 c;
        public final Surface d;
        public final MediaCrypto e;
        public final int f;
        public final boolean g;

        private a(fd r1, MediaFormat r2, d9 r3, Surface r4, MediaCrypto r5, int r6, boolean r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
        }

        public static a a(fd r9, MediaFormat r10, d9 r11, MediaCrypto r12) {
            return new a(r9, r10, r11, null, r12, 0, false);
        }

        public static a a(fd r9, MediaFormat r10, d9 r11, Surface r12, MediaCrypto r13) {
            return new a(r9, r10, r11, r12, r13, 0, false);
        }
    }

    public interface b {
        public static final b a = null;

        static {
            a = new rl.c();
        }

        cd a(a r1);
    }

    public interface c {
        void a(cd r1, long r2, long r4);
    }

    int a(MediaCodec.BufferInfo r1);

    ByteBuffer a(int r1);

    void a();

    void a(int r1, int r2, int r3, long r4, int r6);

    void a(int r1, int r2, y4 r3, long r4, int r6);

    void a(int r1, long r2);

    void a(int r1, boolean r2);

    void a(Bundle r1);

    void a(Surface r1);

    void a(c r1, Handler r2);

    ByteBuffer b(int r1);

    void b();

    void c(int r1);

    boolean c();

    int d();

    MediaFormat e();
}
