package com.yy.hiyo.voice.base.mediav1.bean;

import com.yy.hiyo.voice.base.bean.VideoCodecType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class c {

    @NotNull
    private final StreamType a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final StreamSubType d;

    @NotNull
    private final ServiceProvider e;

    @NotNull
    private final String f;

    private c(StreamType r1, String r2, String r3, StreamSubType r4, ServiceProvider r5, @VideoCodecType String r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
    }

    public /* synthetic */ c(StreamType r10, String r11, String r12, StreamSubType r13, ServiceProvider r14, String r15, int r16, DefaultConstructorMarker r17) {
        if ((r16 & 4) == 0) goto L5;
        String r4 = "";
    L7:
        if ((r16 & 8) == 0) goto L9;
        StreamSubType r5 = StreamSubType.STREAM_SUBTYPE_UNKNOWN;
    L11:
        if ((r16 & 16) == 0) goto L13;
        ServiceProvider r6 = ServiceProvider.UNKNOWN;
    L14:
        this(r10, r11, r4, r5, r6, r15, null);
        return;
    L13:
        r6 = r14;
        goto L14
    L9:
        r5 = r13;
        goto L11
    L5:
        r4 = r12;
        goto L7
    }

    public /* synthetic */ c(StreamType r1, String r2, String r3, StreamSubType r4, ServiceProvider r5, String r6, DefaultConstructorMarker r7) {
        this(r1, r2, r3, r4, r5, r6);
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final ServiceProvider b() {
        return this.e;
    }

    @NotNull
    public final StreamSubType c() {
        return this.d;
    }

    @NotNull
    public final StreamType d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof c) == true) goto L5;
        return false;
    L5:
        c r5 = (c) r4;
        if (this.a == r5.a) goto L8;
    L12:
        return false;
    L8:
        if (Intrinsics.c(this.b, r5.b) == false) goto L12;
        return true;
    }

    @NotNull
    public final String f() {
        return this.f;
    }

    @NotNull
    public String toString() {
        return "StreamInfo(type=" + this.a + ", uid='" + this.b + "', codeRate='" + this.c + "', subType='" + this.d + "')";
    }
}
