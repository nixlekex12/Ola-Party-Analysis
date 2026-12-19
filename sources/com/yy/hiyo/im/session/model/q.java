package com.yy.hiyo.im.session.model;

import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends ChatSession<ImMessageDBBean> {
    public q(@Nullable ImMessageDBBean r2) {
        super(7, r2);
    }

    public final long E0() {
        ImMessageDBBean r0 = q();
        if (r0.isSendByMe() == false) goto L6;
        return r0.getToUserId();
    L6:
        return r0.getUid();
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        ImMessageDBBean r0 = q();
        T(0);
        if (r0 == null) goto L26;
        String r2 = r0.getReserve1();
        o0(com.yy.hiyo.im.v.a(r0.getSessionId(), r0.getReserve2()));
        com.yy.base.logger.m.l("GamePublicChatSession", "gameId=" + r2, new Object[0]);
        t0(EmojiManager.INSTANCE.getExpressionString(r0.getContent()));
        u0(r0.getSendTime());
        l0(r0.getSendTime());
        long r3 = E0();
        setUid(r3);
        long r6 = ChatSessionViewModel.D;
        int r4 = E();
        if (r6 == r3) goto L7;
        x0(r4 + 1);
    L10:
        if ((r0.getExtObj() instanceof Boolean) == false) goto L14;
        Object r1 = r0.getExtObj();
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r1).booleanValue() == false) goto L14;
        x0(0);
    L14:
        if (r2 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue(r2, "gameId");
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L20;
        com.yy.hiyo.game.service.i r7 = (com.yy.hiyo.game.service.i) r5.U(com.yy.hiyo.game.service.i.class);
        if (r7 == null) goto L20;
        GameInfo r8 = r7.getGameInfoByGid(r2);
    L21:
        com.yy.base.logger.m.l("GamePublicChatSession", "gameInfo=" + r8, new Object[0]);
        if (r8 == null) goto L24;
        v0(r8.getGname());
        U(new ArrayList());
        e().clear();
        e().add(r8.getIconUrl());
    L20:
        r8 = null;
    L24:
        r0(R.drawable.icon_tag_game);
        return;
    L7:
        if (r4 == 0) goto L10;
        x0(0);
        goto L10
    }
}
