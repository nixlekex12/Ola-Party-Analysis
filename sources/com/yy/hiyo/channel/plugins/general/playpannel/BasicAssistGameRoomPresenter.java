package com.yy.hiyo.channel.plugins.general.playpannel;

import android.view.View;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.game.AssistGameRoomPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class BasicAssistGameRoomPresenter extends AssistGameRoomPresenter {

    @Nullable
    private View H;

    public BasicAssistGameRoomPresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.game.AssistGameRoomPresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGamePresenter
    public void pg() {
        com.yy.base.logger.m.l("BasicAssistGameRoomPresenter", "loadGame not invoke in base room!!!", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.game.AssistGameRoomPresenter
    @NotNull
    public JSONObject yg() {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        View r3 = this.H;     // Catch: JSONException -> L13
        if (r3 == null) goto L6;
        int r4 = r3.getHeight();     // Catch: JSONException -> L13
    L7:
        r0.put("totalHeight", r4);     // Catch: JSONException -> L13
        r0.put("totalWidth", w0.j(com.yy.base.g.b));     // Catch: JSONException -> L13
        r0.put("topBarHeight", 0);     // Catch: JSONException -> L13
        View r5 = this.H;     // Catch: JSONException -> L13
        if (r5 == null) goto L10;
        int r6 = r5.getHeight();     // Catch: JSONException -> L13
    L11:
        r0.put("gameViewHeight", r6);     // Catch: JSONException -> L13
    L15:
        com.yy.base.logger.m.l("BasicAssistGameRoomPresenter", "getCurViewParams str: %s", new Object[]{r0.toString()});
        Intrinsics.checkNotNullExpressionValue(r0, "jsonObject");
        return r0;
    L10:
        r6 = w0.f();     // Catch: JSONException -> L13
        goto L11
    L6:
        r4 = w0.f();     // Catch: JSONException -> L13
    L13:
        e = move-exception;
        e.printStackTrace();
        goto L15
    }

    public final void zg(@Nullable View r1) {
        this.H = r1;
    }
}
