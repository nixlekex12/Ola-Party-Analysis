package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.barrage;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.json.a;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.InteractiveGameContext;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.WorldFightingData;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class WorldFightingBarragePresenter extends BaseChannelPresenter<b, InteractiveGameContext> {

    @NotNull
    private final String h;

    @NotNull
    private final String i;

    public WorldFightingBarragePresenter() {
        this.h = "WorldFightingBarragePresenter";
        this.i = "666";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F5(@Nullable Object r10, @NotNull IComGameCallAppCallBack r11) {
        Intrinsics.checkNotNullParameter(r11, "callback");
        WorldFightingData r1 = ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).M();
        r1.setCurrentBarrage(this.i);
        JSONObject r2 = a.e();
        if (((InteractiveGameContext) getMvpContext()).isDestroy() == false) goto L8;
        m.d(this.h, "WorldFightingGiftPresenter is destroyed.", new Object[0]);
    L5:
        r2.put(RemoteMessageConst.Notification.CONTENT, this.i);
        r11.callGame(r2.toString());
        return;
    L8:
        if ((r10 instanceof String) == false) goto L10;
        String r12 = (String) r10;
    L11:
        if (r12 != null) goto L13;
    L16:
        boolean r3 = true;
    L17:
        if (r3 == false) goto L36;
        m.d(this.h, "request json is invalid.", new Object[0]);
        goto L5
    L36:
        JSONObject r13 = a.f(r12);     // Catch: Exception -> L33
        boolean r4 = r13.optBoolean("isRedTeam", false);     // Catch: Exception -> L33
        String r14 = r13.optString("langCode", "en-us");     // Catch: Exception -> L33
        if (r4 == false) goto L25;
        Map<String, String> r6 = r1.getRedTeamBarrages();     // Catch: Exception -> L33
        Intrinsics.checkNotNullExpressionValue(r14, "langCode");     // Catch: Exception -> L33
        String r0 = r6.get(r14);     // Catch: Exception -> L33
        if (r0 != null) goto L24;
        r0 = this.i;     // Catch: Exception -> L33
    L24:
        String r5 = r0;     // Catch: Exception -> L33
        m.l("WorldFightingService", "get barrage isRedTeam: " + r4 + " , lang: " + r14 + " , barrage: " + r5, new Object[0]);     // Catch: Exception -> L33
        if (h.C(r5) == false) goto L31;
        r5 = this.i;     // Catch: Exception -> L33
    L31:
        r1.setCurrentBarrage(r5);     // Catch: Exception -> L33
        r2.put(RemoteMessageConst.Notification.CONTENT, r5);     // Catch: Exception -> L33
        r11.callGame(r2.toString());     // Catch: Exception -> L33
        return;
    L25:
        Map<String, String> r7 = r1.getBlueTeamBarrages();     // Catch: Exception -> L33
        Intrinsics.checkNotNullExpressionValue(r14, "langCode");     // Catch: Exception -> L33
        r0 = r7.get(r14);     // Catch: Exception -> L33
        if (r0 != null) goto L24;
        r0 = this.i;     // Catch: Exception -> L33
    L33:
        e = move-exception;
        m.d(this.h, "parse json error: " + e, new Object[0]);
        return;
    L13:
        if (h.C(r12) == true) goto L16;
        r3 = false;
        goto L17
    L10:
        r12 = null;
        goto L11
    }
}
