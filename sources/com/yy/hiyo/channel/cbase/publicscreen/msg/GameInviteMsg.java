package com.yy.hiyo.channel.cbase.publicscreen.msg;

import android.text.SpannableStringBuilder;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class GameInviteMsg extends BaseImMsg {
    private GameInviteState gameInviteState;
    private String pkId;

    public GameInviteMsg() {
        this.gameInviteState = new GameInviteState();
    }

    public GameInviteMsg(BaseImMsg r1) {
        super(r1);
        this.gameInviteState = new GameInviteState();
    }

    @NotNull
    public static SpannableStringBuilder parseGameSessionTips(String r2) {
        if (r2 != null) goto L4;
        r2 = "";
    L4:
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        r0.append(x0.k(R.string.title_session_game));
        r0.append(r2);
        return r0;
    }

    public GameInviteState getGameInviteState() {
        return this.gameInviteState;
    }

    public String getPkId() {
        return this.pkId;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        GameInviteState r0 = this.gameInviteState;
        if (r0 != null) goto L5;
    L7:
        String r1 = "";
    L9:
        return parseGameSessionTips(r1);
    L5:
        if (r0.getGameInfo() == null) goto L7;
        r1 = this.gameInviteState.getGameInfo().getGname();
        goto L9
    }

    public void setPkId(String r1) {
        this.pkId = r1;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return super.toString();
    L7:
        return "GameInviteCancelMsg{pkId='" + this.pkId + "'super='" + super.toString() + "'}";
    }
}
