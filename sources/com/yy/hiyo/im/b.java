package com.yy.hiyo.im;

import com.live.party.R;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    public static final String a(int r4, boolean r5, boolean r6, String r7, String r8, String r9) {
        String r3 = null;
        if (r5 == false) goto L13;
        if (r4 == 0) goto L10;
        if (r4 != 1) goto L35;
        if (r6 == false) goto L9;
        String r10 = p1.p(x0.k(R.string.im_receive_game_invite_and_timeout), new Object[]{r8, r9});     // Catch: Exception -> L23
    L21:
        r3 = r10;
        return r3;
    L9:
        r10 = p1.p(x0.k(R.string.im_declined_others_game_invite), new Object[]{r8, r9});     // Catch: Exception -> L23
        goto L21
    L35:
        return null;
    L10:
        if (r6 == false) goto L12;
        r10 = p1.p(x0.k(R.string.im_send_game_invite_and_timeout), new Object[]{r9});     // Catch: Exception -> L23
        goto L21
    L12:
        r10 = p1.p(x0.k(R.string.im_cancel_send_game_invite), new Object[]{r9});     // Catch: Exception -> L23
        goto L21
    L13:
        if (r4 == 0) goto L25;
        if (r4 == 1) goto L22;
        if (r4 != 2) goto L17;
        r10 = x0.l(R.string.invite_game, new Object[]{r9});     // Catch: Exception -> L23
        goto L21
    L17:
        if (r4 != 3) goto L33;
        r10 = x0.l(R.string.game_invalid_local_tips, new Object[]{r9});     // Catch: Exception -> L23
        goto L21
    L33:
        return null;
    L22:
        r10 = p1.p(x0.k(R.string.im_send_game_invite_but_was_declined), new Object[]{r9});     // Catch: Exception -> L23
        goto L21
    L25:
        if (r6 == false) goto L27;
        r10 = p1.p(x0.k(R.string.im_receive_game_invite_and_timeout), new Object[]{r8, r9});     // Catch: Exception -> L23
        goto L21
    L27:
        r10 = p1.p(x0.k(R.string.im_receive_game_invite_but_had_cancel), new Object[]{r8, r9});     // Catch: Exception -> L23
    L23:
        e = move-exception;
        com.yy.base.logger.m.e("GameInviteTipsUtil", e);
        return r3;
    }
}
