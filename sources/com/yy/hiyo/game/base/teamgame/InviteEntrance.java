package com.yy.hiyo.game.base.teamgame;

import com.live.party.R;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class InviteEntrance {
    public final String desc;
    public final int drawableRes;
    public final String name;
    public final int platForm;

    public InviteEntrance(int r2) {
        this(r2, null);
    }

    public InviteEntrance(int r2, String r3) {
        this.platForm = r2;
        if (r2 != 0) goto L7;
        this.name = x0.k(R.string.hago);
        int r4 = R.drawable.ico_hago;
    L5:
        this.drawableRes = r4;
        this.desc = r3;
        return;
    L7:
        if (r2 != 1) goto L10;
        this.name = x0.k(R.string.fb);
        r4 = R.drawable.ico_game_facebook;
        goto L5
    L10:
        if (r2 != 2) goto L13;
        this.name = x0.k(R.string.line);
        r4 = R.drawable.ico_game_line;
        goto L5
    L13:
        if (r2 != 3) goto L16;
        this.name = x0.k(R.string.wsa);
        r4 = R.drawable.ico_game_whatsapp;
        goto L5
    L16:
        if (r2 != 4) goto L19;
        this.name = x0.k(R.string.msg);
        r4 = R.drawable.ico_game_messenger;
        goto L5
    L19:
        if (r2 != 5) goto L21;
        this.name = x0.k(R.string.vk);
        r4 = R.drawable.ico_game_vk;
        goto L5
    L21:
        this.name = "";
        r4 = -1;
        goto L5
    }
}
