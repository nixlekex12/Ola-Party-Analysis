package com.yy.hiyo.channel.plugins.radio.screenrecord.impl;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import androidx.annotation.RequiresApi;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
public final class m {

    @NotNull
    public static final a g = null;

    @Nullable
    private MediaMuxer a;
    private boolean b;
    private int c;
    private int d;
    private boolean e;

    @NotNull
    private final LinkedList<b> f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {
        private final int a;

        @NotNull
        private final MediaCodec b;
        private final int c;

        @NotNull
        private final MediaCodec.BufferInfo d;

        public b(int r2, @NotNull MediaCodec r3, int r4, @NotNull MediaCodec.BufferInfo r5) {
            Intrinsics.checkNotNullParameter(r3, "codec");
            Intrinsics.checkNotNullParameter(r5, "info");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @NotNull
        public final MediaCodec a() {
            return this.b;
        }

        public final int b() {
            return this.c;
        }

        @NotNull
        public final MediaCodec.BufferInfo c() {
            return this.d;
        }

        public final int d() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.d, r6.d) == true) goto L20;
            return false;
        L20:
            return true;
        }

        public int hashCode() {
            return (((((this.a * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode();
        }

        @NotNull
        public String toString() {
            return "MediaTrackData(trackIndex=" + this.a + ", codec=" + this.b + ", index=" + this.c + ", info=" + this.d + ')';
        }
    }

    static {
        g = new a(null);
    }

    public m() {
        this.c = -1;
        this.d = -1;
        this.f = new LinkedList();
    }

    private final MediaCodec.BufferInfo b(MediaCodec.BufferInfo r8) {
        MediaCodec.BufferInfo r6 = new MediaCodec.BufferInfo();
        r6.set(r8.offset, r8.size, r8.presentationTimeUs, r8.flags);
        return r6;
    }

    private final void d(int r4, MediaCodec r5, int r6, MediaCodec.BufferInfo r7, boolean r8) {
        ByteBuffer r0 = r5.getOutputBuffer(r6);
        if (r0 == null) goto L20;
        if ((r7.flags & 2) == 0) goto L8;
        r7.size = 0;
    L8:
        if (r7.size == 0) goto L17;
        if (r8 == true) goto L17;
        r0.position(r7.offset);
        r0.limit(r7.offset + r7.size);
        MediaMuxer r9 = this.a;     // Catch: Throwable -> L15
        if (r9 == null) goto L17;
        r9.writeSampleData(r4, r0, r7);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        com.yy.base.logger.m.c("VideoMuxerWrapper", "writeSampleData Error " + r4 + ' ', th, new Object[0]);
    L17:
        r5.releaseOutputBuffer(r6, false);
        boolean r10 = com.yy.base.g.a;
        return;
    L20:
        throw new RuntimeException("encoderBuffer " + r6 + " was null");
    }

    private final void h() {
        MediaCodec.BufferInfo r6 = new MediaCodec.BufferInfo();
        ByteBuffer r8 = ByteBuffer.allocate(0);
        r6.set(0, 0, 0, 4);
        int r0 = this.c;
        if (r0 == (-1)) goto L8;
        MediaMuxer r3 = this.a;
        if (r3 == null) goto L7;
        r3.writeSampleData(r0, r8, r6);
    L7:
        com.yy.base.logger.m.l("VideoMuxerWrapper", "Signal Video Stop " + this.c, new Object[0]);
        this.c = -1;
    L8:
        int r1 = this.d;
        if (r1 == (-1)) goto L15;
        MediaMuxer r4 = this.a;
        if (r4 == null) goto L13;
        r4.writeSampleData(r1, r8, r6);
    L13:
        com.yy.base.logger.m.l("VideoMuxerWrapper", "Signal Audio Stop " + this.d, new Object[0]);
        this.d = -1;
        return;
    }

    public final int a(@NotNull MediaFormat r12) {
        Intrinsics.checkNotNullParameter(r12, "format");
        MediaMuxer r0 = this.a;
        if (r0 != null) goto L34;
        com.yy.base.logger.m.d("VideoMuxerWrapper", "No Prepare Muxer??", new Object[0]);
        return -1;
    L34:
        int r4 = r0.addTrack(r12);     // Catch: Throwable -> L8
    L10:
        String r13 = r12.getString("mime");
        if (r13 != null) goto L13;
    L20:
        com.yy.base.logger.m.l("VideoMuxerWrapper", "addTrack " + r13 + " --> " + r4, new Object[0]);
        if (this.b == false) goto L23;
    L33:
        return r4;
    L23:
        if (this.c < 0) goto L33;
        if (this.d < 0) goto L27;
    L28:
        r0.start();
    L30:
        if ((!this.f.isEmpty()) == false) goto L32;
        b r14 = this.f.poll();
        d(r14.d(), r14.a(), r14.b(), r14.c(), false);
        goto L30
    L32:
        this.b = true;
        goto L33
    L27:
        if (this.e == false) goto L33;
    L13:
        if (kotlin.text.h.P(r13, "video/", false, 2, null) == false) goto L16;
        this.c = r4;
        goto L20
    L16:
        if (kotlin.text.h.P(r13, "audio/", false, 2, null) == false) goto L18;
        this.d = r4;
        goto L20
    L18:
        com.yy.base.logger.m.l("VideoMuxerWrapper", "addTrack Failed Invalid " + r13 + ' ', new Object[0]);
        return -1;
    L8:
        th = move-exception;
        com.yy.base.logger.m.c("VideoMuxerWrapper", "addTrack Error", th, new Object[0]);
        r4 = -1;
        goto L10
    }

    public final boolean c() {
        return this.e;
    }

    public final void e(@NotNull File r3) {
        Intrinsics.checkNotNullParameter(r3, "file");
        this.a = new MediaMuxer(r3.getAbsolutePath(), 0);
        this.f.clear();
    }

    public final boolean f() {
        h();
        boolean r3 = true;
        if (this.b == true) goto L19;
    L17:
        this.f.clear();
        this.b = false;
        com.yy.base.logger.m.l("VideoMuxerWrapper", "Release Muxer " + r3, new Object[0]);
        return r3;
    L19:
        MediaMuxer r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == null) goto L21;
        r0.stop();     // Catch: Throwable -> L8
    L21:
        MediaMuxer r1 = this.a;     // Catch: Throwable -> L14
        if (r1 == null) goto L16;
        r1.release();     // Catch: Throwable -> L14
    L16:
        this.a = null;
    L14:
        th = move-exception;
        com.yy.base.logger.m.c("VideoMuxerWrapper", "release Muxer", th, new Object[0]);
        r3 = false;
    L8:
        th = move-exception;
        com.yy.base.logger.m.c("VideoMuxerWrapper", "Close Muxer", th, new Object[0]);
        r3 = false;
        goto L21
    }

    public final void g(boolean r1) {
        this.e = r1;
    }

    @RequiresApi
    public final void i(int r7, @NotNull MediaCodec r8, int r9, @NotNull MediaCodec.BufferInfo r10) {
        Intrinsics.checkNotNullParameter(r8, "codec");
        Intrinsics.checkNotNullParameter(r10, "info");
        if (this.a != null) goto L7;
        d(r7, r8, r9, r10, true);
        return;
    L7:
        if (this.b == true) goto L11;
        this.f.add(new b(r7, r8, r9, b(r10)));
        return;
    L11:
        if ((!this.f.isEmpty()) == false) goto L13;
        b r0 = this.f.poll();
        d(r0.d(), r0.a(), r0.b(), r0.c(), false);
        goto L11
    L13:
        d(r7, r8, r9, r10, false);
    }
}
