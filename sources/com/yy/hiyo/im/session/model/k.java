package com.yy.hiyo.im.session.model;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class k extends ChatSession<ImMessageDBBean> {
    public k(ImMessageDBBean r2) {
        super(12, r2);
    }

    public void E0() {
        ImMessageDBBean r0 = (ImMessageDBBean) q();
        if (p1.S(r0.getReserve5()) == false) goto L8;
        r0(R.drawable.icon_channel_tag);
        if (r0.isRead() == true) goto L8;
        String r1 = x0.k(R.string.title_im_channel_recommend);
        SpannableString r2 = new SpannableString(r1 + " " + r0.getContent());
        r2.setSpan(new ForegroundColorSpan(x0.b(R.color.color_ffc102)), 0, r1.length(), 17);
        t0(r2);
        return;
    L8:
        t0(EmojiManager.INSTANCE.getExpressionString(r0.getContent()));
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        ImMessageDBBean r0 = q();
        if (r0 != null) goto L5;
    L13:
        com.yy.base.logger.m.d("GamePushChatSession", "initial data error!!!!", new Object[0]);
        return;
    L5:
        if (com.yy.base.utils.r.e(r0.getReserve1()) == true) goto L13;
        o0(r0.getSessionId());
        x0(E() + 1);
        w0(true);
        v0(r0.getReserve2());
        u0(r0.getSendTime());
        l0(r0.getSendTime());
        if (com.yy.base.utils.r.e(r0.getImageUrl()) == true) goto L10;
        T(0);
        String r1 = r0.getImageUrl();
        ArrayList r2 = new ArrayList(1);
        r2.add(r1);
        U(r2);
    L11:
        E0();
        return;
    L10:
        T(1);
        Z(R.drawable.icon_channel_notic);
        goto L11
    }
}
