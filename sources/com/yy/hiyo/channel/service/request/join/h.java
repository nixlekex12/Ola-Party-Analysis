package com.yy.hiyo.channel.service.request.join;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.l;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h {
    public static final boolean a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pluginId");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_COMMON);
        if ((r0 instanceof l) == false) goto L5;
        l r1 = (l) r0;
    L7:
        if (r1 != null) goto L9;
        return false;
    L9:
        List<String> r2 = r1.c().getDisablePluginIdList().get("olaparty");
        if (r2 != null) goto L12;
        r2 = r.m();
    L12:
        m.l("JoinUtil", "isDisablePlugin pluginId=" + r4 + ", ids=" + r2, new Object[0]);
        return r2.contains(r4);
    L5:
        r1 = null;
        goto L7
    }
}
