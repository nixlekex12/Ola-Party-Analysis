package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.bottom;

import android.view.View;
import com.yy.hiyo.channel.component.bottombar.f;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.v2.VoiceRoomBottomPresenterV2;

/* JADX INFO: loaded from: classes7.dex */
public final class AssistGameBottomPresenterV2 extends VoiceRoomBottomPresenterV2 {
    public AssistGameBottomPresenterV2() {
    }

    public final void uj(boolean r2) {
        View r0 = null;
        if (r2 == false) goto L10;
        f r3 = xg();
        if (r3 == null) goto L7;
        r0 = r3.getView();
    L7:
        if (r0 == null) goto L18;
        int r4 = 0;
    L16:
        r0.setVisibility(r4);
        return;
    L18:
        return;
    L10:
        f r5 = xg();
        if (r5 == null) goto L13;
        r0 = r5.getView();
    L13:
        if (r0 == null) goto L19;
        r4 = 8;
        goto L16
    }
}
