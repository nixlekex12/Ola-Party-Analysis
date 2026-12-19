package com.yy.hiyo.channel.plugins.radio.screenrecord.impl;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
@SourceDebugExtension
public abstract class g extends MediaCodec.Callback {

    @NotNull
    public static final a f = null;

    @Nullable
    private MediaCodec a;

    @Nullable
    private m b;
    private int c;

    @Nullable
    private b d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@NotNull MediaCodec r1, @NotNull Throwable r2);
    }

    static {
        f = new a(null);
    }

    public g() {
        this.c = -1;
    }

    @NotNull
    protected abstract MediaFormat a();

    @Nullable
    public final MediaCodec b() {
        return this.a;
    }

    protected void c(@NotNull MediaCodec r2) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
    }

    public void d() {
    }

    public final void e(@Nullable b r1) {
        this.d = r1;
    }

    public final void f(@Nullable m r1) {
        this.b = r1;
    }

    public void g() throws IOException {
        if (Looper.myLooper() != null) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r0 == false) goto L24;
        if (this.a != null) goto L12;
        boolean r1 = true;
    L13:
        if (r1 == false) goto L22;
        MediaFormat r2 = a();
        com.yy.base.logger.m.l("Encoder", "Create media format: " + r2, new Object[0]);
        String r3 = r2.getString("mime");
        Intrinsics.e(r3);
        MediaCodec r4 = MediaCodec.createEncoderByType(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "createEncoderByType(mimeType!!)");
        r4.setCallback(this);     // Catch: Throwable -> L18
        r4.configure(r2, null, null, 1);     // Catch: Throwable -> L18
        c(r4);     // Catch: Throwable -> L18
        r4.start();     // Catch: Throwable -> L18
        this.a = r4;
        return;
    L18:
        th = move-exception;
        com.yy.base.logger.m.c("Encoder", "Configure codec failure!  with format" + r2, th, new Object[0]);
        throw th;
    L22:
        throw new IllegalStateException("prepared!".toString());
    L12:
        r1 = false;
        goto L13
    L24:
        throw new IllegalStateException("should run in a HandlerThread".toString());
    L5:
        if (Intrinsics.c(Looper.myLooper(), Looper.getMainLooper()) == true) goto L7;
        r0 = true;
        goto L8
    }

    public void h() {
        MediaCodec r0 = this.a;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        MediaCodec r1 = this.a;
        if (r1 == null) goto L8;
        r1.release();
    L8:
        this.a = null;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(@NotNull MediaCodec r3, @NotNull MediaCodec.CodecException r4) {
        Intrinsics.checkNotNullParameter(r3, "codec");
        Intrinsics.checkNotNullParameter(r4, "e");
        b r0 = this.d;
        if (r0 == null) goto L5;
        r0.a(r3, r4);
    L5:
        com.yy.base.logger.m.c("BaseEncoder", "onEncodeError " + r3.getOutputFormat(), r4, new Object[0]);
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(@NotNull MediaCodec r3, int r4, @NotNull MediaCodec.BufferInfo r5) {
        Intrinsics.checkNotNullParameter(r3, "codec");
        Intrinsics.checkNotNullParameter(r5, "info");
        m r0 = this.b;
        if (r0 == null) goto L6;
        r0.i(this.c, r3, r4, r5);
        return;
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(@NotNull MediaCodec r2, @NotNull MediaFormat r3) {
        Intrinsics.checkNotNullParameter(r2, "codec");
        Intrinsics.checkNotNullParameter(r3, "format");
        m r4 = this.b;
        Intrinsics.e(r4);
        this.c = r4.a(r3);
    }
}
