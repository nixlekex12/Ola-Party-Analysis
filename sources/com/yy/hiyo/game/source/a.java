package com.yy.hiyo.game.source;

import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.dialog.frame.h;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a {
    public static boolean a(h r9) {
        if (r9.m() == false) goto L7;
        m.l("IGameSourceDialoger", "canShow have showing", new Object[0]);
        return false;
    L7:
        if (d1.g("game_source_dialog_switch", false) == true) goto L11;
        m.l("IGameSourceDialoger", "canShow switch not open", new Object[0]);
        return false;
    L11:
        if (d1.g("key_game_source_not_tips", false) == false) goto L14;
        m.l("IGameSourceDialoger", "canShow not tips any more", new Object[0]);
        return false;
    L14:
        long r2 = d1.m("key_game_source_tips_last_time");
        if (r2 > 0) goto L17;
    L20:
        return true;
    L17:
        if ((System.currentTimeMillis() - r2) > TimeUnit.DAYS.toMillis(3)) goto L20;
        m.l("IGameSourceDialoger", "canShow last show time: %d", new Object[]{Long.valueOf(r2)});
        return false;
    }
}
