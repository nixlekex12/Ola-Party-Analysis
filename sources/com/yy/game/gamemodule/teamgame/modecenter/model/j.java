package com.yy.game.gamemodule.teamgame.modecenter.model;

import com.live.party.R;

/* JADX INFO: loaded from: classes5.dex */
public class j extends e {
    private int a;

    public j(int r1) {
        this.a = r1;
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.model.e
    public int a() {
        return 0;
    }

    public int b() {
        int r0 = this.a;
        if (r0 != 1) goto L5;
        return R.drawable.ico_game_facebook;
    L5:
        if (r0 != 2) goto L7;
        return R.drawable.ico_game_line;
    L7:
        if (r0 != 3) goto L9;
        return R.drawable.ico_game_whatsapp;
    L9:
        if (r0 != 4) goto L11;
        return R.drawable.ico_game_messenger;
    L11:
        if (r0 == 5) goto L13;
        return 0;
    L13:
        return R.drawable.ico_game_vk;
    }
}
