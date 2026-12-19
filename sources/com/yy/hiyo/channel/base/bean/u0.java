package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.TranscodeInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class u0 {
    public static final boolean a(int r3) {
        if (r3 != 3) goto L5;
        return true;
    L5:
        if (r3 != 4) goto L7;
        return true;
    L7:
        if (r3 != 5) goto L9;
        return true;
    L9:
        if (r3 == 2) goto L18;
        if (r3 == 1) goto L19;
        if (r3 == 3) goto L20;
        return false;
    L20:
        return true;
    L19:
        return true;
    L18:
        return true;
    }

    public static final int b() {
        return 3;
    }

    public static final int c() {
        return 2;
    }

    public static final int d() {
        return 1;
    }

    public static final int e() {
        return 3;
    }

    public static final boolean f(int r1) {
        if (r1 != 3) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean g(int r1) {
        if (r1 != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean h(int r1) {
        if (r1 == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static final boolean i(int r1) {
        if (r1 != 5) goto L5;
    L8:
        return true;
    L5:
        if (r1 == 4) goto L8;
        return false;
    }

    public static final boolean j(int r1) {
        if (r1 != e()) goto L5;
        return true;
    L5:
        return false;
    }

    public static final void k(@NotNull t0 r3, @NotNull TranscodeInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "info");
        Integer r0 = r4.transcode_middleground_mode_v2;
        Intrinsics.checkNotNullExpressionValue(r0, "info.transcode_middleground_mode_v2");
        r3.b(r0.intValue());
        String r1 = r4.stream_id;
        Intrinsics.checkNotNullExpressionValue(r1, "info.stream_id");
        r3.d(r1);
        t0.a r2 = new t0.a();
        Integer r5 = r4.transcode_param.video_bitrate_kbps;
        Intrinsics.checkNotNullExpressionValue(r5, "info.transcode_param.video_bitrate_kbps");
        r2.a(r5.intValue());
        Integer r6 = r4.transcode_param.height;
        Intrinsics.checkNotNullExpressionValue(r6, "info.transcode_param.height");
        r2.c(r6.intValue());
        Integer r7 = r4.transcode_param.width;
        Intrinsics.checkNotNullExpressionValue(r7, "info.transcode_param.width");
        r2.d(r7.intValue());
        Integer r8 = r4.transcode_param.fps;
        Intrinsics.checkNotNullExpressionValue(r8, "info.transcode_param.fps");
        r2.b(r8.intValue());
        r3.c(r2);
    }
}
