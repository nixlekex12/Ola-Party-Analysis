package com.yy.hiyo.im.session.model;

import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.utils.x0;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;
import net.ihago.base.api.subaccount.SAType;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class v extends ChatSession<ImMessageDBBean> {
    public v(@Nullable ImMessageDBBean r2) {
        super(13, r2);
    }

    private final void F0() {
        ImMessageDBBean r0 = q();
        if (r0 == null) goto L20;
        int r1 = r0.getReserveInt1();
        SAType r2 = SAType.GAME_ALL;
        if (r1 == r2.getValue()) goto L7;
    L9:
        v0(r0.getReserve2());
        e().clear();
        if (r0.getReserveInt1() != SAType.Activity.getValue()) goto L14;
        r0(R.drawable.icon_tag_activity);
    L12:
        e().add(r0.getReserve3());
        return;
    L14:
        if (r0.getReserveInt1() != r2.getValue()) goto L12;
        if (E() > 0) goto L12;
        Z(R.drawable.icon_game_all_avatar);
        return;
    L7:
        if (E() > 0) goto L9;
        r0.setReserve2(x0.k(R.string.chat_session_game_all_name));
        goto L9
    }

    public final long E0() {
        if (q() != null) goto L7;
        return 0;
    L7:
        if (q().isSendByMe() == false) goto L10;
        return q().getToUserId();
    L10:
        return q().getUid();
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        T(0);
        ImMessageDBBean r1 = q();
        if (r1 == null) goto L14;
        t0(EmojiManager.INSTANCE.getExpressionString(r1.getReserve4()));
        u0(r1.getSendTime());
        l0(r1.getSendTime());
        long r2 = E0();
        setUid(r2);
        long r4 = ChatSessionViewModel.D;
        int r3 = E();
        if (r4 == r2) goto L7;
        x0(r3 + 1);
    L10:
        if ((r1.getExtObj() instanceof Boolean) == false) goto L12;
        x0(0);
    L12:
        o0(com.yy.hiyo.im.v.a(r1.getSessionId(), r1.getReserve1()));
        F0();
        return;
    L7:
        if (r3 == 0) goto L10;
        x0(0);
        goto L10
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void x0(int r1) {
        super.x0(r1);
        F0();
    }
}
