package com.yy.hiyo.channel.plugins.audiopk.invite;

import com.live.party.R;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a<T> implements com.yy.appbase.callback.b<T> {
    public a() {
    }

    private final void a(int r3) {
        ToastUtils.m(g.b, r3, 1);
    }

    @Override // com.yy.appbase.callback.b
    public void O1(T r1, @NotNull Object... r2) {
        Intrinsics.checkNotNullParameter(r2, "ext");
    }

    @Override // com.yy.appbase.callback.b
    public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
        Intrinsics.checkNotNullParameter(r4, "ext");
        boolean r5 = false;
        if (r2 != ECode.ERR_PKING.getValue()) goto L6;
    L4:
        boolean r6 = true;
    L9:
        if (r6 == false) goto L12;
    L10:
        boolean r7 = true;
    L15:
        if (r7 == false) goto L18;
    L16:
        boolean r8 = true;
    L21:
        if (r8 == false) goto L24;
    L22:
        boolean r9 = true;
    L27:
        if (r9 == false) goto L30;
    L28:
        boolean r10 = true;
    L33:
        if (r10 == false) goto L37;
        int r11 = R.string.tips_other_is_pking;
    L35:
        a(r11);
        return;
    L37:
        if (r2 != ECode.ERR_NOT_IN_PKING.getValue()) goto L40;
    L38:
        boolean r12 = true;
    L43:
        if (r12 == false) goto L46;
    L44:
        boolean r13 = true;
    L49:
        if (r13 == false) goto L52;
    L50:
        boolean r14 = true;
    L55:
        if (r14 == false) goto L58;
    L56:
        boolean r15 = true;
    L61:
        if (r15 == false) goto L64;
    L62:
        boolean r16 = true;
    L67:
        if (r16 == false) goto L70;
        r11 = R.string.tips_match_fail_try;
        goto L35
    L70:
        if (r2 != ECode.ERR_INVALID_SURRENDER.getValue()) goto L73;
    L71:
        boolean r17 = true;
    L76:
        if (r17 == false) goto L79;
    L77:
        r5 = true;
    L81:
        if (r5 == false) goto L84;
        r11 = R.string.tips_option_lose;
        goto L35
    L84:
        if (r2 != ECode.ERR_INVITING.getValue()) goto L87;
        r11 = R.string.tips_invite_only_one;
        goto L35
    L87:
        if (r2 != ECode.ERR_NOT_IN_MATCH_TIME.getValue()) goto L90;
        r11 = R.string.tips_no_match_time;
        goto L35
    L90:
        if (r2 != ECode.ERR_NO_ARROW_INVITE.getValue()) goto L93;
        r11 = R.string.tips_invite_not_permission;
        goto L35
    L93:
        if (r2 != ECode.ERR_MATCHING.getValue()) goto L96;
        r11 = R.string.short_tips_is_matching;
        goto L35
    L96:
        if (r2 != ECode.ERR_INVITE_CHANNEL_MASTER_IS_NOT_IN_ROOM.getValue()) goto L99;
        r11 = R.string.audio_pk_search_tip_room_out;
        goto L35
    L99:
        if (r2 != ECode.ERR_INVITE_CHANNEL_IS_NOT_CHAT.getValue()) goto L102;
        r11 = R.string.audio_pk_search_tip_not_chatroom;
        goto L35
    L102:
        if (r2 != ECode.ERR_INVITE_CHANNEL_IS_PKING.getValue()) goto L105;
        r11 = R.string.audio_pk_search_tip_room_pking;
        goto L35
    L105:
        if (r2 != ECode.ERR_INVITE_USER_IS_NOT_MASTER.getValue()) goto L108;
        r11 = R.string.audio_pk_search_tio_not_in;
        goto L35
    L108:
        if (r2 != ECode.ERR_INVITE_USER_IS_NOT_CHAT.getValue()) goto L111;
        r11 = R.string.audio_pk_search_tip_not_in_chatroom;
        goto L35
    L111:
        if (r2 != ECode.ERR_INVITE_USER_IN_PKING.getValue()) goto L114;
        r11 = R.string.audio_pk_search_tip_pking;
        goto L35
    L114:
        if (r2 != ECode.ERR_INVITE_USER_IS_NOT_IN_CHANNEL.getValue()) goto L117;
        r11 = R.string.audio_pk_search_tip_not_in_room;
        goto L35
    L117:
        if (r2 != ECode.ERR_SENSITIVE.getValue()) goto L120;
        r11 = R.string.short_tips_audio_pk_punish_error;
        goto L35
    L120:
        if (r2 != ECode.ERR_DO_NOT_DISTURB.getValue()) goto L123;
        r11 = R.string.short_tips_audio_pk_invite_error;
        goto L35
    L123:
        if (r2 != ECode.ERR_IN_OFFICIAL_COMPETITION.getValue()) goto L125;
        r11 = R.string.short_tips_system_audio_pk_error;
        goto L35
    L125:
        r11 = R.string.short_tips_net_error_try;
        goto L35
    L79:
        if (r2 != ECode.ERR_NOT_ON_SEAT.getValue()) goto L81;
    L73:
        if (r2 == ECode.ERR_NOT_IN_SURRENDER.getValue()) goto L71;
        r17 = false;
        goto L76
    L64:
        if (r2 == ECode.ERR_NOT_IN_MATCH.getValue()) goto L62;
        r16 = false;
        goto L67
    L58:
        if (r2 == ECode.ERR_INVALID_MATCH.getValue()) goto L56;
        r15 = false;
        goto L61
    L52:
        if (r2 == ECode.ERR_NOT_IN_INVITE.getValue()) goto L50;
        r14 = false;
        goto L55
    L46:
        if (r2 == ECode.ERR_INVALID_INVITE.getValue()) goto L44;
        r13 = false;
        goto L49
    L40:
        if (r2 == ECode.ERR_USER_NOT_IN_CHANNEL.getValue()) goto L38;
        r12 = false;
        goto L43
    L30:
        if (r2 == ECode.ERR_STATUS_CONFLICT.getValue()) goto L28;
        r10 = false;
        goto L33
    L24:
        if (r2 == ECode.ERR_OPPONENT_MATCHING.getValue()) goto L22;
        r9 = false;
        goto L27
    L18:
        if (r2 == ECode.ERR_OPPONENT_INVITED.getValue()) goto L16;
        r8 = false;
        goto L21
    L12:
        if (r2 == ECode.ERR_OPPONENT_INVITING.getValue()) goto L10;
        r7 = false;
        goto L15
    L6:
        if (r2 == ECode.ERR_INVITED.getValue()) goto L4;
        r6 = false;
        goto L9
    }
}
