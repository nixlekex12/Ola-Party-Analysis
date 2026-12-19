package com.yy.hiyo.channel.plugins.radio.video.live;

import com.yy.hiyo.voice.base.mediav1.bean.StreamSubType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 {

    @NotNull
    public static final a c = null;

    @NotNull
    private StreamSubType a;

    @NotNull
    private String b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public a0(@NotNull StreamSubType r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "codecType");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ a0(StreamSubType r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = com.yy.hiyo.voice.base.mediav1.protocal.a.b();
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = com.yy.hiyo.voice.base.mediav1.protocal.a.a();
    L8:
        this(r1, r2);
    }

    public static /* synthetic */ void b(a0 r0, boolean r1, com.yy.hiyo.voice.base.mediav1.bean.c r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = true;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = null;
    L8:
        r0.a(r1, r2);
    }

    public final void a(boolean r4, @Nullable com.yy.hiyo.voice.base.mediav1.bean.c r5) {
        com.yy.base.logger.m.l("VideoStreamPreference", "fallback cdnAvailable[" + r4 + "], lastStream[" + r5 + "], current: " + this, new Object[0]);
        if (r4 == true) goto L6;
        this.a = StreamSubType.STREAM_SUBTYPE_THUNDER_TRANS;
        return;
    L6:
        if (r5 == null) goto L9;
        StreamSubType r6 = r5.c();
        if (r6 == null) goto L9;
    L10:
        if (r5 == null) goto L13;
        String r7 = r5.f();
        if (r7 == null) goto L13;
    L15:
        if (r6 != StreamSubType.STREAM_SUBTYPE_CDN_FLV) goto L21;
        String r8 = "h265";
        if (Intrinsics.c(r7, "h265") == false) goto L19;
        r8 = "h264";
    L20:
        this.b = r8;
        return;
    L19:
        this.a = StreamSubType.STREAM_SUBTYPE_THUNDER_TRANS;
        goto L20
    L21:
        this.a = StreamSubType.STREAM_SUBTYPE_UNKNOWN;
        return;
    L13:
        r7 = this.b;
    L9:
        r6 = this.a;
        goto L10
    }

    public final void c() {
        com.yy.base.logger.m.l("VideoStreamPreference", "forceCdn", new Object[0]);
        this.a = StreamSubType.STREAM_SUBTYPE_CDN_FLV;
    }

    public final void d() {
        com.yy.base.logger.m.l("VideoStreamPreference", "forceRtc", new Object[0]);
        this.a = StreamSubType.STREAM_SUBTYPE_THUNDER_TRANS;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    @NotNull
    public final StreamSubType f() {
        return this.a;
    }

    public final void g() {
        com.yy.base.logger.m.l("VideoStreamPreference", "reset", new Object[0]);
        this.a = com.yy.hiyo.voice.base.mediav1.protocal.a.b();
        this.b = com.yy.hiyo.voice.base.mediav1.protocal.a.a();
    }

    @NotNull
    public String toString() {
        return "VideoStreamPreference(type=" + this.a + ", codecType='" + this.b + "')";
    }
}
