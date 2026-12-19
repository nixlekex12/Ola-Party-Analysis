package com.yy.hiyo.voice.base.mediav1.protocal;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.appbase.unifyconfig.config.r9;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.hiyo.voice.base.mediav1.bean.StreamSubType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    @NotNull
    public static final String a() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
        if ((r0 instanceof q9) == false) goto L5;
        q9 r1 = (q9) r0;
    L6:
        if (r1 == null) goto L10;
        r9 r2 = r1.b();
        if (r2 == null) goto L10;
        boolean r3 = r2.j();
    L12:
        if (r3 == true) goto L14;
        return "h264";
    L14:
        if (g.e() == false) goto L22;
        String r4 = d1.p("key_live_video_codec", "");
        if (Intrinsics.c(r4, "h265") == true) goto L22;
        if (Intrinsics.c(r4, "h264") == false) goto L22;
        return "h264";
    L22:
        return "h265";
    L10:
        r3 = true;
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    @JvmStatic
    @NotNull
    public static final StreamSubType b() {
        if (g.e() == false) goto L13;
        int r0 = d1.l("key_use_source_watch", -1);
        if (r0 == 0) goto L11;
        if (r0 != 1) goto L11;
        return StreamSubType.STREAM_SUBTYPE_THUNDER_RAW;
    L11:
        return StreamSubType.STREAM_SUBTYPE_CDN_FLV;
    L13:
        return StreamSubType.STREAM_SUBTYPE_CDN_FLV;
    }
}
