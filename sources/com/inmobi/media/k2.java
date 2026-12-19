package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public final class k2 {
    public final int a;

    @NotNull
    public final String b;

    @Nullable
    public final Map<String, String> c;
    public final boolean d;
    public final boolean e;
    public int f;
    public long g;
    public final long h;

    @NotNull
    public final AtomicBoolean i;

    public k2(int r2, @NotNull String r3, @Nullable Map<String, String> r4, boolean r5, boolean r6, int r7, long r8, long r10) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r10;
        this.i = new AtomicBoolean(false);
    }

    public /* synthetic */ k2(int r14, String r15, Map r16, boolean r17, boolean r18, int r19, long r20, long r22, int r24) {
        if ((r24 & 1) == 0) goto L5;
        int r3 = new Random().nextInt() & Integer.MAX_VALUE;
    L7:
        if ((r24 & 4) == 0) goto L9;
        Map r5 = null;
    L11:
        if ((r24 & 64) == 0) goto L13;
        long r9 = System.currentTimeMillis();
    L15:
        if ((r24 & TJ.FLAG_FORCESSE3) == 0) goto L17;
        long r11 = System.currentTimeMillis();
    L18:
        this(r3, r15, r5, r17, r18, r19, r9, r11);
        return;
    L17:
        r11 = r22;
        goto L18
    L13:
        r9 = r20;
        goto L15
    L9:
        r5 = r16;
        goto L11
    L5:
        r3 = r14;
        goto L7
    }

    public final boolean a(long r5) {
        if ((System.currentTimeMillis() - this.h) <= (r5 * ((long) 1000))) goto L5;
        return true;
    L5:
        return false;
    }
}
