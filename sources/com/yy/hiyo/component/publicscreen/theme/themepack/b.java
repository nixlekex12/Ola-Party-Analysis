package com.yy.hiyo.component.publicscreen.theme.themepack;

import android.graphics.drawable.Drawable;
import com.live.party.R;
import com.yy.base.utils.x0;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class b extends c {
    public b(int r10) {
        super(r10);
        System.nanoTime();
        e().put("msg_background", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_text_msg_14fff), null, 2, null));
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r11 = e();
        Integer r1 = Integer.valueOf(R.color.color_80ffffff);
        r11.put("msg_nick", new com.yy.hiyo.component.publicscreen.theme.h(null, r1));
        e().put("msg_ts", new com.yy.hiyo.component.publicscreen.theme.h(null, r1));
        e().put("msg_distance", new com.yy.hiyo.component.publicscreen.theme.h(null, r1));
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r12 = e();
        Integer r2 = Integer.valueOf(R.color.white);
        com.yy.hiyo.component.publicscreen.theme.h r0 = new com.yy.hiyo.component.publicscreen.theme.h(null, r2);
        r0.k(x0.b(R.color.color_33eaff));
        r12.put("msg_text", r0);
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r13 = e();
        Integer r4 = Integer.valueOf(R.color.color_222222);
        r13.put("msg_first_guide_title", new com.yy.hiyo.component.publicscreen.theme.h(null, r4));
        e().put("msg_first_guide_tips", new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.color_80000000)));
        e().put("msg_first_guide_bg", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_text_msg_fff), null, 2, null));
        e().put("msg_first_guide_icon", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.icon_invit_friends_white), null, 2, null));
        e().put("msg_first_guide_icon_bg", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_yellow_24_corner), null, 2, null));
        e().put("msg_game_invite_bg", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_game_invite), null, 2, null));
        e().put("msg_game_name", new com.yy.hiyo.component.publicscreen.theme.h(null, r2));
        e().put("msg_game_tips", new com.yy.hiyo.component.publicscreen.theme.h(null, r2));
        e().put("msg_channel_join_tips", new com.yy.hiyo.component.publicscreen.theme.h(null, r4));
        Map<String, com.yy.hiyo.component.publicscreen.theme.h> r14 = e();
        Drawable r7 = x0.e(R.drawable.bg_white_24_corner);
        Integer r8 = Integer.valueOf(R.color.color_ffc102);
        r14.put("msg_btn_join_channel", new com.yy.hiyo.component.publicscreen.theme.h(r7, r8));
        e().put("msg_btn_join_refuse", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_refuse_white), r2));
        e().put("msg_sys_text", new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.color_b3ffffff)));
        e().put("msg_topic_tip_bg", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_text_msg_fff), null, 2, null));
        e().put("msg_topic_tip_btn", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_white_24_corner), r8));
        e().put("msg_topic_tip_text", new com.yy.hiyo.component.publicscreen.theme.h(null, r4));
        e().put("msg_radio_follow_bg", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_b3ffb717_4dp), null, 2, null));
        e().put("msg_join_invite_bg", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.shape_join_invite_msg_bg), null, 2, null));
        e().put("msg_ktv_share", new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.shape_ccffffff_3), null, 2, null));
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.themepack.c, com.yy.hiyo.component.publicscreen.theme.c
    @Nullable
    public com.yy.hiyo.component.publicscreen.theme.h d(@Nullable String r5) {
        if (r5 == null) goto L37;
        switch(r5.hashCode()) {
            case -1488997873: goto L32;
            case -1081950123: goto L27;
            case -702007947: goto L22;
            case 1058039051: goto L17;
            case 1274842019: goto L12;
            case 1513814188: goto L7;
            default: goto L37;
        };
    L7:
        if (r5.equals("msg_background") == false) goto L37;
        return new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_text_msg_14fff), null, 2, null);
    L12:
        if (r5.equals("msg_share_bg") == false) goto L37;
        return e().get("msg_background");
    L17:
        if (r5.equals("msg_share_text") == false) goto L37;
        return e().get("msg_text");
    L22:
        if (r5.equals("msg_sys_bg") == false) goto L37;
        return new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_sys_text), null, 2, null);
    L27:
        if (r5.equals("msg_follow_bg") == false) goto L37;
        return new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_b3ffb717_4dp), null, 2, null);
    L32:
        if (r5.equals("msg_ktv_share") == false) goto L37;
        return new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.shape_ccffffff_3), null, 2, null);
    L37:
        return super.d(r5);
    }
}
