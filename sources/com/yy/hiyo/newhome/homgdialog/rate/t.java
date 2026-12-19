package com.yy.hiyo.newhome.homgdialog.rate;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    @NotNull
    public static final t a = null;

    static {
        a = new t();
    }

    private t() {
    }

    @JvmStatic
    @NotNull
    public static final Pair<com.yy.hiyo.dyres.inner.d, String> a(int r2) {
        if (r2 == 18) goto L8;
        switch(r2) {
            case 11: goto L10;
            case 12: goto L10;
            case 13: goto L8;
            case 14: goto L8;
            default: goto L9;
        };
    L9:
        return new Pair(com.yy.hiyo.newhome.a.a, x0.k(R.string.tips_rate_dialog_for_friend_scene));
    L10:
        return new Pair(com.yy.hiyo.newhome.a.b, x0.k(R.string.tips_rate_dialog_for_game_scene));
    L8:
        return new Pair(com.yy.hiyo.newhome.a.c, x0.k(R.string.tips_rate_dialog_for_voice_room_scene));
    }
}
