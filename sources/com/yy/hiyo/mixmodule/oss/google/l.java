package com.yy.hiyo.mixmodule.oss.google;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    @NotNull
    public static final l a = null;

    static {
        a = new l();
    }

    private l() {
    }

    @JvmStatic
    public static final long a() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L7;
        q2 r1 = (q2) r0;
        if (r1.a() == null) goto L7;
        return r1.a().b1;
    L7:
        return 40;
    }
}
