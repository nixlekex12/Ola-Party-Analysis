package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class IndieGameMsg extends BaseImMsg {
    private boolean hasClickGame;

    @Nullable
    private e inviteData;

    public IndieGameMsg() {
    }

    public IndieGameMsg(@Nullable BaseImMsg r1) {
        super(r1);
    }

    public final boolean getHasClickGame() {
        return this.hasClickGame;
    }

    @Nullable
    public final e getInviteData() {
        return this.inviteData;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        c0 r1 = ServiceManagerProxy.d();
        GameInfo r2 = null;
        if (r1 == null) goto L5;
        Boolean r3 = Boolean.valueOf(r1.b(i.class));
    L7:
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L22;
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L18;
        i r0 = (i) r4.U(i.class);
        if (r0 == null) goto L18;
        e r5 = this.inviteData;
        if (r5 == null) goto L16;
        String r6 = r5.a();
        if (r6 == null) goto L16;
    L17:
        r2 = r0.getGameInfoByGid(r6);
    L16:
        r6 = "";
    L18:
        if (r2 == null) goto L22;
        CharSequence r7 = x0.l(R.string.tips_game_invite, new Object[]{r2.getGname()});
        String r8 = "getString(R.string.tips_…ite, gameInfoByGid.gname)";
    L20:
        Intrinsics.checkNotNullExpressionValue(r7, r8);
        return r7;
    L22:
        r7 = super.getSessionTips();
        if (r.e(r7) == true) goto L25;
        r8 = "sessionTips";
        goto L20
    L25:
        r7 = x0.k(R.string.tips_group_receive_new_msg);
        r8 = "getString(R.string.tips_group_receive_new_msg)";
        goto L20
    L5:
        r3 = null;
        goto L7
    }

    public final void setHasClickGame(boolean r1) {
        this.hasClickGame = r1;
    }

    public final void setInviteData(@Nullable e r1) {
        this.inviteData = r1;
    }
}
