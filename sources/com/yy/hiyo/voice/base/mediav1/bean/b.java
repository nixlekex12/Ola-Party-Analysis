package com.yy.hiyo.voice.base.mediav1.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends c {
    private final int g;
    private final int h;
    private final int i;

    public b(@NotNull StreamSubType r11, @NotNull String r12, int r13, int r14, int r15, @NotNull String r16) {
        Intrinsics.checkNotNullParameter(r11, "subType");
        Intrinsics.checkNotNullParameter(r12, "uid");
        Intrinsics.checkNotNullParameter(r16, "codeRate");
        super(StreamType.STREAM_TYPE_RTC, r12, r16, r11, null, "unknown", 16, null);
        this.g = r13;
        this.h = r14;
        this.i = r15;
    }

    public /* synthetic */ b(StreamSubType r10, String r11, int r12, int r13, int r14, String r15, int r16, DefaultConstructorMarker r17) {
        if ((r16 & 8) == 0) goto L5;
        int r6 = 0;
    L7:
        if ((r16 & 16) == 0) goto L9;
        int r7 = 0;
    L11:
        if ((r16 & 32) == 0) goto L13;
        String r8 = "";
    L14:
        this(r10, r11, r12, r6, r7, r8);
        return;
    L13:
        r8 = r15;
        goto L14
    L9:
        r7 = r14;
        goto L11
    L5:
        r6 = r13;
        goto L7
    }

    @Override // com.yy.hiyo.voice.base.mediav1.bean.c
    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof b) == false) goto L16;
        b r5 = (b) r4;
        if (r5.c() == c()) goto L7;
        return false;
    L7:
        if (Intrinsics.c(r5.e(), e()) == true) goto L9;
        return false;
    L9:
        if (r5.g == this.g) goto L11;
        return false;
    L11:
        if (r5.h == this.h) goto L13;
        return false;
    L13:
        if (r5.i != this.i) goto L21;
        return true;
    L21:
        return false;
    L16:
        return false;
    }

    @Override // com.yy.hiyo.voice.base.mediav1.bean.c
    @NotNull
    public String toString() {
        return "ThunderVideoStreamInfo(subType:" + c() + ", uid=" + e() + ", id=" + this.g + ", width=" + this.h + ", height=" + this.i + ", codeRate=" + a() + ')';
    }
}
