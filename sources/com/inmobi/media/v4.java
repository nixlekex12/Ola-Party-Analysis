package com.inmobi.media;

import android.graphics.Canvas;
import android.graphics.Movie;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.io.FileInputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class v4 implements u4 {
    public final int a;

    @Nullable
    public Movie b;
    public int c;
    public long d;
    public volatile boolean e;

    @Nullable
    public u4.a f;

    public v4(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "filePath");
        this.a = 1000;
        File r0 = new File(r4);
        byte[] r5 = new byte[(int) r0.length()];
        FileInputStream r1 = new FileInputStream(r0);
        Integer r2 = Integer.valueOf(r1.read(r5));     // Catch: Throwable -> L9
        ha.a(r1);
        Movie r6 = Movie.decodeByteArray(r5, 0, r2.intValue());
        this.b = r6;
        if (r6 == null) goto L8;
        return;
    L8:
        throw new IllegalStateException("Cannot decode gif byte array".toString());
    L9:
        th = move-exception;
        ha.a(r1);
        throw th;
    }

    public static final void a(v4 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c = 0;
        r1.a(false);
    }

    @Override // com.inmobi.media.u4
    public int a() {
        Movie r0 = this.b;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.height();
    }

    @Override // com.inmobi.media.u4
    public void a(@Nullable Canvas r2, float r3, float r4) {
        Movie r0 = this.b;
        if (r0 == null) goto L6;
        r0.draw(r2, r3, r4);
    L6:
        Movie r5 = this.b;
        if (r5 != null) goto L9;
        int r6 = 0;
    L11:
        if ((this.c + 20) < r6) goto L14;
        e();
        return;
    L14:
        return;
    L9:
        r6 = r5.duration();
        goto L11
    }

    @Override // com.inmobi.media.u4
    public void a(@Nullable u4.a r1) {
        this.f = r1;
    }

    @Override // com.inmobi.media.u4
    public void a(boolean r5) {
        this.e = r5;
        if (this.e == true) goto L5;
        this.d = SystemClock.uptimeMillis() - ((long) this.c);
    L5:
        u4.a r6 = this.f;
        if (r6 == null) goto L9;
        Intrinsics.e(r6);
        r6.a();
        return;
    }

    @Override // com.inmobi.media.u4
    public void b() {
        long r0 = SystemClock.uptimeMillis();
        if (this.d != 0) goto L5;
        this.d = r0;
    L5:
        Movie r2 = this.b;
        if (r2 != null) goto L8;
        int r3 = 0;
    L9:
        if (r3 != 0) goto L11;
        r3 = this.a;
    L11:
        int r1 = (int) ((r0 - this.d) % ((long) r3));
        this.c = r1;
        Movie r4 = this.b;
        if (r4 == null) goto L16;
        r4.setTime(r1);
        return;
    L16:
        return;
    L8:
        r3 = r2.duration();
        goto L9
    }

    @Override // com.inmobi.media.u4
    public boolean c() {
        return !this.e;
    }

    @Override // com.inmobi.media.u4
    public int d() {
        Movie r0 = this.b;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.width();
    }

    public void e() {
        new Handler(Looper.getMainLooper()).post(new ol(this));
    }

    @Override // com.inmobi.media.u4
    public void start() {
    }
}
