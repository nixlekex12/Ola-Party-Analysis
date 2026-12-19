package com.yy.voice.mediav1impl.room;

import com.yy.hiyo.voice.base.mediav1.bean.ServiceProvider;
import com.yy.hiyo.voice.base.mediav1.bean.StreamSubType;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.api.wath.MediaProtocol;
import tv.athena.live.api.wath.bean.LineStreamInfo;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final ServiceProvider c(int r2) {
        if (r2 == 1) goto L12;
        if (r2 == 3) goto L15;
        if (r2 == 4) goto L14;
        return ServiceProvider.UNKNOWN;
    L14:
        return ServiceProvider.TENCENT;
    L15:
        return ServiceProvider.WANGSU;
    L12:
        return ServiceProvider.ALIYUN;
    }

    @NotNull
    public final com.yy.hiyo.voice.base.mediav1.bean.a a(@NotNull LineStreamInfo r14) {
        Intrinsics.checkNotNullParameter(r14, "streamInfo");
        String r7 = "0";
        if (r14.getMediaProtocol() != MediaProtocol.DASH) goto L17;
        StreamType r8 = StreamType.STREAM_TYPE_CDN;
        StreamSubType r9 = StreamSubType.STREAM_SUBTYPE_CDN_DASH;
        Long r1 = (Long) r.j0(r14.getJoinUids());
        if (r1 == null) goto L10;
        String r2 = r1.toString();
        if (r2 == null) goto L10;
        r7 = r2;
    L10:
        String r10 = r14.getStreamDefinition();
        ServiceProvider r11 = c(r14.getServiceProvider());
        int r3 = r14.getVideoCodec();
        if (r3 == 0) goto L15;
        if (r3 == 1) goto L14;
        String r12 = "unknown";
    L16:
        com.yy.hiyo.voice.base.mediav1.bean.a r0 = new com.yy.hiyo.voice.base.mediav1.bean.a(r8, r9, r7, r14, r10, r11, r12);
    L30:
        return r0;
    L14:
        r12 = "h265";
        goto L16
    L15:
        r12 = "h264";
        goto L16
    L17:
        StreamType r13 = StreamType.STREAM_TYPE_CDN;
        StreamSubType r15 = StreamSubType.STREAM_SUBTYPE_CDN_FLV;
        Long r4 = (Long) r.j0(r14.getJoinUids());
        if (r4 == null) goto L23;
        String r5 = r4.toString();
        if (r5 == null) goto L23;
        r7 = r5;
    L23:
        String r16 = r14.getStreamDefinition();
        ServiceProvider r17 = c(r14.getServiceProvider());
        int r6 = r14.getVideoCodec();
        if (r6 == 0) goto L28;
        if (r6 == 1) goto L27;
        String r18 = "unknown";
    L29:
        r0 = new com.yy.hiyo.voice.base.mediav1.bean.a(r13, r15, r7, r14, r16, r17, r18);
        goto L30
    L27:
        r18 = "h265";
        goto L29
    L28:
        r18 = "h264";
        goto L29
    }

    @NotNull
    public final com.yy.hiyo.voice.base.mediav1.bean.b b(@NotNull String r9, int r10, int r11, int r12) {
        Intrinsics.checkNotNullParameter(r9, "uid");
        String r7 = com.yy.hiyo.voice.base.mediav1.protocal.b.a.b(r10);
        return new com.yy.hiyo.voice.base.mediav1.bean.b(StreamSubType.STREAM_SUBTYPE_THUNDER_TRANS, r9, r10, r11, r12, r7);
    }
}
