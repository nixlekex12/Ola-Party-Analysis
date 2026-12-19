package com.yy.hiyo.im.session.model;

import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class t extends ChatSession<ImMessageDBBean> {
    public t(ImMessageDBBean r2) {
        super(11, r2);
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        ImMessageDBBean r0 = q();
        if (r0 != null) goto L5;
    L23:
        com.yy.base.logger.m.d("GamePushChatSession", "initial data error!!!!", new Object[0]);
        return;
    L5:
        if (com.yy.base.utils.r.e(r0.getReserve1()) == true) goto L23;
        String r3 = r0.getReserve1();
        t0(EmojiManager.INSTANCE.getExpressionString(r0.getContent()));
        o0(r0.getSessionId());
        u0(r0.getSendTime());
        l0(r0.getSendTime());
        GameInfo r4 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r3);
        if (r4 != null) goto L11;
        com.yy.base.logger.m.d("GamePushChatSession", "initial gameInfo is null!!!!", new Object[0]);
        return;
    L11:
        T(0);
        if (com.yy.base.utils.r.e(r0.getImageUrl()) == true) goto L15;
        String r1 = r0.getImageUrl();
    L18:
        ArrayList r2 = new ArrayList(1);
        r2.add(r1);
        U(r2);
        x0(E() + 1);
        String r5 = r0.getReserve2();
        if (com.yy.base.utils.r.e(r5) == false) goto L21;
        r5 = r4.getGname();
    L21:
        v0(r5);
        r0(R.drawable.icon_tag_game);
        return;
    L15:
        if (com.yy.base.utils.r.e(r4.getIconUrl()) == false) goto L17;
        r1 = r4.getImIconUrl();
        goto L18
    L17:
        r1 = r4.getIconUrl();
        goto L18
    }
}
