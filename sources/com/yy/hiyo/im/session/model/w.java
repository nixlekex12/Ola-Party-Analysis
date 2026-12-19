package com.yy.hiyo.im.session.model;

import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.utils.x0;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class w extends ChatSession<ImMessageDBBean> {
    public w(ImMessageDBBean r2) {
        super(3, r2);
    }

    public int E0(long r4) {
        if (r4 != 14) goto L7;
        return R.drawable.icon_sign_assistant;
    L7:
        if (r4 != 16) goto L11;
        return R.drawable.icon_report;
    L11:
        if (r4 != 19) goto L15;
        return com.yy.hiyo.im.u.b(r4);
    L15:
        if (r4 != 15) goto L19;
        return R.drawable.icon_customer_service;
    L19:
        if (r4 != 17) goto L22;
        return R.drawable.icon_act_entrance_session;
    L22:
        return R.drawable.im_icon_hago_official;
    }

    public long F0() {
        ImMessageDBBean r0 = q();
        if (r0.isSendByMe() == false) goto L6;
        return r0.getToUserId();
    L6:
        return r0.getUid();
    }

    public String G0(long r5) {
        if (r5 != 14) goto L8;
        int r6 = R.string.title_sign_assistant;
    L6:
        return x0.k(r6);
    L8:
        if (r5 != 16) goto L11;
        r6 = R.string.short_Tips_review_team;
        goto L6
    L11:
        if (r5 != 19) goto L14;
        r6 = R.string.tip_name_custom_normal;
        goto L6
    L14:
        if (r5 != 15) goto L18;
        return x0.k(R.string.public_chat_name);
    L18:
        if (r5 != 17) goto L21;
        r6 = R.string.title_im_activity_official;
        goto L6
    L21:
        return x0.k(R.string.public_chat_name);
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        ImMessageDBBean r0 = (ImMessageDBBean) q();
        T(1);
        o0(r0.getSessionId());
        String r2 = r0.getContent();
        w0(true);
        t0(EmojiManager.INSTANCE.getExpressionString(r2));
        if (r0.getContentType() != 2) goto L5;
        String r3 = x0.k(R.string.img_tag);
        r0.setContent(r3);
        t0(r3);
    L5:
        long r4 = F0();
        v0(G0(r4));
        Z(E0(r4));
        u0(r0.getSendTime());
        l0(r0.getSendTime());
        setUid(r4);
        if (ChatSessionViewModel.D == r4) goto L9;
        x0(E() + 1);
    L12:
        if ((r0.getExtObj() instanceof Boolean) == true) goto L14;
    L16:
        U(new ArrayList());
        return;
    L14:
        if (((Boolean) r0.getExtObj()).booleanValue() == false) goto L16;
        x0(0);
        goto L16
    L9:
        if (E() == 0) goto L12;
        x0(0);
        goto L12
    }
}
