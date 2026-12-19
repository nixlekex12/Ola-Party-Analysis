package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.reportgamestate;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.json.a;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.InteractiveGameContext;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.RoomState;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class WorldFightingReportGameStatePresenter extends BaseChannelPresenter<b, InteractiveGameContext> {
    public WorldFightingReportGameStatePresenter() {
    }

    public final void Ld(@Nullable Object r4) {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if ((r4 instanceof String) == false) goto L8;
        String r5 = (String) r4;
    L10:
        if (r5 != null) goto L12;
    L15:
        boolean r1 = true;
    L16:
        if (r1 == false) goto L23;
        return;
    L23:
        ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).M().getPlayInfo().g(RoomState.Companion.a(a.f(r5).optInt("state", 0)));     // Catch: Exception -> L20
        return;
    L20:
        e = move-exception;
        m.d("WorldFightingReportGameStatePresenter", "parse json failed: " + e, new Object[0]);
        return;
    L12:
        if (h.C(r5) == true) goto L15;
        r1 = false;
        goto L16
    L8:
        r5 = null;
        goto L10
    }
}
