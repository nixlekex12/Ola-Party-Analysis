package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.game;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.b;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.json.a;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGameContainer;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGamePresenter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class AssistGameRoomPresenter extends RoomGamePresenter {
    public AssistGameRoomPresenter() {
    }

    private int wg() {
        RoomGameContainer r0 = ag();
        if (r0.getParent() == null) goto L9;
        ViewGroup r1 = (ViewGroup) r0.getParent();
        if (r1.getHeight() <= 0) goto L9;
        return r1.getHeight();
    L9:
        return w0.g(g.b);
    }

    private int xg(int r2, boolean r3, int r4) {
        int r5 = r4 - (w0.d(10.0f) * 2);
        if (r3 == true) goto L5;
    L8:
        return r5;
    L5:
        if (r2 != 3) goto L8;
        return (int) (r5 * 0.6f);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGamePresenter
    public void pg() {
        super.pg();
    }

    public void vg(boolean r4, boolean r5, int r6) {
        if (r4 == false) goto L5;
        b r7 = new b();
        RoomGameContainer r8 = ag();
        r7.l(r8);
        int r9 = ag().getTop();
        int r1 = wg() - r9;
        r7.r(R.id.gaming_container, w0.j(g.b));
        r7.q(R.id.gaming_container, r1);
        r7.d(r8);
        return;
    L5:
        b r10 = new b();
        RoomGameContainer r2 = ag();
        r10.l(r2);
        int r3 = w0.j(g.b);
        r10.q(R.id.gaming_container, xg(r6, r5, r3));
        r10.r(R.id.gaming_container, r3);
        r10.d(r2);
    }

    public JSONObject yg() {
        JSONObject r0 = a.e();
        r0.put("totalHeight", wg());     // Catch: JSONException -> L5
        r0.put("totalWidth", w0.j(g.b));     // Catch: JSONException -> L5
        r0.put("topBarHeight", ag().getTop());     // Catch: JSONException -> L5
        r0.put("gameViewHeight", ag().getHeight());     // Catch: JSONException -> L5
    L7:
        m.l("AssistGameRoomPresenter", "getCurViewParams str: %s", new Object[]{r0.toString()});
        return r0;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }
}
