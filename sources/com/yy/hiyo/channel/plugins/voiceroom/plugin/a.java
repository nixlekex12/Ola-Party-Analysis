package com.yy.hiyo.channel.plugins.voiceroom.plugin;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final boolean a(@NotNull j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        String r4 = r3.R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r4, "channel.pluginService.curPluginData.pluginId");
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        i r1 = (i) r0.U(i.class);
        if (r1 == null) goto L7;
        GameInfo r5 = r1.getGameInfoByGid(r4);
    L8:
        if (r5 != null) goto L10;
    L12:
        return false;
    L10:
        if (r5.isRoomCheesGame() == false) goto L12;
        return true;
    L7:
        r5 = null;
        goto L8
    }
}
