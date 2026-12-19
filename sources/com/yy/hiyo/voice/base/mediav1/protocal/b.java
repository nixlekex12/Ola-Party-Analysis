package com.yy.hiyo.voice.base.mediav1.protocal;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.v1;
import com.yy.appbase.unifyconfig.config.w1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final int a() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_RTC_TRANS_CONFIG);
        if ((r0 instanceof v1) == false) goto L8;
        w1 r1 = ((v1) r0).a();
        if (r1 != null) goto L7;
        return 0;
    L7:
        return r1.a();
    L8:
        return 0;
    }

    @NotNull
    public final String b(int r5) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_RTC_TRANS_CONFIG);
        if ((r0 instanceof v1) == false) goto L12;
        w1 r1 = ((v1) r0).a();
        if (r1 == null) goto L12;
        if (r5 != r1.b()) goto L10;
        return "hd";
    L10:
        if (r5 != r1.c()) goto L12;
        return "sd";
    L12:
        if (r5 != 0) goto L14;
        return "hd";
    L14:
        return "sd";
    }
}
