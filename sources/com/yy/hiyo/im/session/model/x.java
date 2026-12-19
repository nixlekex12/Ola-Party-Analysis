package com.yy.hiyo.im.session.model;

import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.utils.x0;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class x extends ChatSession<ImMessageDBBean> {
    public x(@Nullable ImMessageDBBean r2) {
        super(15, r2);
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
        v0(x0.k(R.string.title_hago_recharge));
        Z(R.drawable.icon_recharge_account_avatar);
        u0(r0.getSendTime());
        l0(r0.getSendTime());
        long r4 = E0();
        setUid(r4);
        if (ChatSessionViewModel.D == r4) goto L9;
        x0(E() + 1);
    L12:
        if ((r0.getExtObj() instanceof Boolean) == false) goto L16;
        Object r1 = r0.getExtObj();
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r1).booleanValue() == false) goto L16;
        x0(0);
    L16:
        U(new ArrayList());
        return;
    L9:
        if (E() == 0) goto L12;
        x0(0);
        goto L12
    }
}
