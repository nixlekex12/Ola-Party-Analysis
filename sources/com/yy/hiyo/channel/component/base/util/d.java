package com.yy.hiyo.channel.component.base.util;

import android.util.SparseIntArray;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import net.ihago.channel.srv.mgr.ECode;

/* JADX INFO: loaded from: classes6.dex */
public class d {
    private static SparseIntArray a;

    static {
        SparseIntArray r0 = new SparseIntArray();
        a = r0;
        r0.put(ECode.LOCKED.getValue(), R.string.tips_voice_room_has_been_locked);
        a.put(ECode.CHANNEL_BANNED.getValue(), R.string.tips_room_has_blocked);
        a.put(ECode.KICK_OFF_FROZE.getValue(), R.string.tips_voice_room_enter_failed_1004);
        a.put(ECode.ONLINE_LIMIT.getValue(), R.string.tips_room_too_many_people);
        a.put(ECode.SEAT_FULL.getValue(), R.string.short_tips_seat_full);
        a.put(ECode.SIT_DOWN_BUSY.getValue(), R.string.tips_voice_room_no_seated);
        a.put(ECode.OTHER_PEOPLE_ON_SEAT.getValue(), R.string.tips_voice_room_no_seated);
        a.put(ECode.SEAT_LOCKED.getValue(), R.string.tips_room_bean_locked);
        a.put(ECode.ONLY_FIRST_SEAT.getValue(), R.string.tips_channel_owner_only_first_seat);
        a.put(ECode.NOT_READY.getValue(), R.string.short_tips_not_all_ready);
        a.put(ECode.WRONG_STATE.getValue(), R.string.tips_room_start_game_error_state);
        a.put(ECode.PASSWORD_TRY_LIMIT.getValue(), R.string.tips_opeate_too_quick);
        a.put(ECode.SCENE_NO_PERMIT.getValue(), R.string.short_tips_not_scene_permit);
        a.put(ECode.SCENE_EXPIRE.getValue(), R.string.short_tips_scene_expired);
    }

    public static void a(Long r2) {
        int r3 = a.get(r2.intValue());
        if (r3 == 0) goto L8;
        String r4 = x0.k(r3);
        if (r.e(r4) == true) goto L9;
        ToastUtils.q(g.b, r4, 0);
        return;
    L9:
        return;
    }
}
