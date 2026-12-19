package com.yy.hiyo.component.publicscreen.theme.themepack;

import com.live.party.R;
import com.yy.base.utils.x0;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class a extends c {
    public a(int r11) {
        super(r11);
        System.nanoTime();
        e().put("msg_background", new com.yy.hiyo.component.publicscreen.theme.h(null, null, 3, null));
        e().put("msg_nick", new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.basic_pc_nick_color)));
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r12 = e();
        Integer r2 = Integer.valueOf(R.color.color_80000000);
        r12.put("msg_ts", new com.yy.hiyo.component.publicscreen.theme.h(null, r2));
        e().put("msg_distance", new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.basic_pc_distance_color)));
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r13 = e();
        com.yy.hiyo.component.publicscreen.theme.h r0 = new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_basic_msg), Integer.valueOf(R.color.basic_pc_puretext_color));
        r0.k(x0.b(R.color.color_335aff));
        r0.j(x0.e(R.drawable.bg_c_basic_self_msg));
        r13.put("msg_text", r0);
        e().put("msg_first_guide_title", new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.color_f5a623)));
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r14 = e();
        Integer r4 = Integer.valueOf(R.color.color_222222);
        r14.put("msg_first_guide_tips", new com.yy.hiyo.component.publicscreen.theme.h(null, r4));
        e().put("msg_first_guide_bg", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_channel_guide_corner), null, 2, null));
        e().put("msg_radio_follow_bg", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_yellow_8_corner), null, 2, null));
        e().put("msg_first_guide_icon", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.icon_invit_friends_white), null, 2, null));
        e().put("msg_first_guide_icon_bg", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_yellow_24_corner), null, 2, null));
        e().put("msg_game_name", new com.yy.hiyo.component.publicscreen.theme.h(null, r4));
        e().put("msg_game_tips", new com.yy.hiyo.component.publicscreen.theme.h(null, r2));
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r15 = e();
        Integer r3 = Integer.valueOf(R.color.white);
        r15.put("msg_channel_join_tips", new com.yy.hiyo.component.publicscreen.theme.h(null, r3));
        e().put("msg_btn_join_channel", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_white_24_corner), Integer.valueOf(R.color.color_FFC102)));
        e().put("msg_btn_join_refuse", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_refuse_yellow), Integer.valueOf(R.color.color_ffc102)));
        e().put("msg_sys_text", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_basic_sys_msg), Integer.valueOf(R.color.basic_pc_sys_text_color)));
        e().put("msg_topic_tip_bg", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_channel_guide_corner), null, 2, null));
        e().put("msg_topic_tip_btn", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_yellow_24_corner), r3));
        e().put("msg_topic_tip_text", new com.yy.hiyo.component.publicscreen.theme.h(null, r4));
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r16 = e();
        com.yy.hiyo.component.publicscreen.theme.h r1 = new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_game_lobby_match_msg), null, 2, null);
        r1.j(x0.e(R.drawable.bg_game_lobby_match_msg_my));
        r16.put("msg_game_invite_bg", r1);
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r17 = e();
        com.yy.hiyo.component.publicscreen.theme.h r5 = new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.shape_challenge_bg), null, 2, null);
        r5.j(x0.e(R.drawable.shape_challenge_self_bg));
        r17.put("msg_challenge_game_bg", r5);
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r18 = e();
        com.yy.hiyo.component.publicscreen.theme.h r6 = new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_basic_msg), null, 2, null);
        r6.j(x0.e(R.drawable.bg_c_basic_self_msg_white));
        r18.put("msg_outside_game_invite_bg", r6);
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r19 = e();
        com.yy.hiyo.component.publicscreen.theme.h r7 = new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.shape_challenge_win_7978fa), null, 2, null);
        r7.j(x0.e(R.drawable.shape_challenge_self_7978fa));
        r19.put("msg_challenge_result_bg", r7);
        e().put("msg_ticket_bg", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_basic_plan_others0), null, 2, null));
        e().put("msg_ticket_self_bg", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_basic_plan_self0), null, 2, null));
        e().put("msg_ticket_text_color", new com.yy.hiyo.component.publicscreen.theme.h(null, r4));
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r110 = e();
        com.yy.hiyo.component.publicscreen.theme.h r8 = new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_share_link_msg_left), null, 2, null);
        r8.j(x0.e(R.drawable.bg_share_link_msg_right));
        r110.put("msg_text_share_link_text", r8);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.themepack.c, com.yy.hiyo.component.publicscreen.theme.c
    @Nullable
    public com.yy.hiyo.component.publicscreen.theme.h d(@Nullable String r4) {
        if (r4 == null) goto L32;
        switch(r4.hashCode()) {
            case -1283399893: goto L27;
            case -702007947: goto L22;
            case -488424371: goto L17;
            case -319233443: goto L12;
            case 1513814188: goto L7;
            default: goto L32;
        };
    L7:
        if (r4.equals("msg_background") == false) goto L32;
        return new com.yy.hiyo.component.publicscreen.theme.h(null, null, 3, null);
    L12:
        if (r4.equals("msg_sys_text") == false) goto L32;
        return new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_basic_sys_msg), Integer.valueOf(R.color.basic_pc_sys_text_color));
    L17:
        if (r4.equals("msg_game_lobby_match") == false) goto L32;
        com.yy.hiyo.component.publicscreen.theme.h r5 = new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_game_lobby_match_msg), null, 2, null);
        r5.j(x0.e(R.drawable.bg_game_lobby_match_msg_my));
        return r5;
    L22:
        if (r4.equals("msg_sys_bg") == false) goto L32;
        return new com.yy.hiyo.component.publicscreen.theme.h(null, null, 3, null);
    L27:
        if (r4.equals("msg_text") == false) goto L32;
        com.yy.hiyo.component.publicscreen.theme.h r6 = new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_basic_msg), Integer.valueOf(R.color.basic_pc_puretext_color));
        r6.k(x0.b(R.color.color_335aff));
        r6.j(x0.e(R.drawable.bg_c_basic_self_msg));
        return r6;
    L32:
        return super.d(r4);
    }
}
