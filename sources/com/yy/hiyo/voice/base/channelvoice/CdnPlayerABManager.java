package com.yy.hiyo.voice.base.channelvoice;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class CdnPlayerABManager {

    @NotNull
    public static final CdnPlayerABManager a = null;

    @NotNull
    private static final j b = null;

    @NotNull
    private static final j c = null;

    static {
        a = new CdnPlayerABManager();
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        b = k.a(r0, CdnPlayerABManager$forceRenderDirectToSurface$2.INSTANCE);
        c = k.a(r0, CdnPlayerABManager$isInBlackList$2.INSTANCE);
    }

    private CdnPlayerABManager() {
    }

    public final boolean a() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.AV_SYNC_CONFIG);
        if ((r0 instanceof com.yy.appbase.unifyconfig.config.c) == false) goto L5;
        com.yy.appbase.unifyconfig.config.c r1 = (com.yy.appbase.unifyconfig.config.c) r0;
    L6:
        if (r1 != null) goto L8;
    L10:
        return false;
    L8:
        if (r1.isBlackDevice() == true) goto L10;
        return true;
    L5:
        r1 = null;
        goto L6
    }

    public final boolean b() {
        return false;
    }
}
