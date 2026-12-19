package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 extends r0 {
    private final long d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;
    private final boolean g;
    private final boolean h;
    private final long i;

    @JvmOverloads
    public f0(@NotNull String r16, @NotNull String r17, @NotNull String r18, long r19, @NotNull String r21) {
        Intrinsics.checkNotNullParameter(r16, "cid");
        Intrinsics.checkNotNullParameter(r17, "channelName");
        Intrinsics.checkNotNullParameter(r18, "pluginId");
        Intrinsics.checkNotNullParameter(r21, "liveRoomCover");
        this(r16, r17, r18, r19, r21, null, false, false, 0, 480, null);
    }

    @JvmOverloads
    public f0(@NotNull String r2, @NotNull String r3, @NotNull String r4, long r5, @NotNull String r7, @NotNull String r8, boolean r9, boolean r10, long r11) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "channelName");
        Intrinsics.checkNotNullParameter(r4, "pluginId");
        Intrinsics.checkNotNullParameter(r7, "liveRoomCover");
        Intrinsics.checkNotNullParameter(r8, "stream");
        super(r2, r3, r4, null);
        this.d = r5;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
    }

    public /* synthetic */ f0(String r15, String r16, String r17, long r18, String r20, String r21, boolean r22, boolean r23, long r24, int r26, DefaultConstructorMarker r27) {
        if ((r26 & 32) == 0) goto L5;
        String r9 = "";
    L7:
        if ((r26 & 64) == 0) goto L9;
        boolean r10 = false;
    L11:
        if ((r26 & TJ.FLAG_FORCESSE3) == 0) goto L13;
        boolean r11 = false;
    L15:
        if ((r26 & 256) == 0) goto L17;
        long r12 = 0;
    L18:
        this(r15, r16, r17, r18, r20, r9, r10, r11, r12);
        return;
    L17:
        r12 = r24;
        goto L18
    L13:
        r11 = r23;
        goto L15
    L9:
        r10 = r22;
        goto L11
    L5:
        r9 = r21;
        goto L7
    }

    public final long d() {
        return this.i;
    }

    @NotNull
    public final String e() {
        return this.e;
    }

    public final long f() {
        return this.d;
    }

    @NotNull
    public final String g() {
        return this.f;
    }

    public final boolean h() {
        return this.h;
    }

    public final boolean i() {
        return this.g;
    }
}
