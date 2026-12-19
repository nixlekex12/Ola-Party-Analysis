package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes6.dex */
public class OutsideGameInviteMsg extends BaseImMsg {
    private long errorCode;
    private GameInfo gameInfo;
    private String gid;
    private String inviteId;
    private int template;

    @KvoFieldAnnotation(name = "useful")
    private boolean useful;

    public OutsideGameInviteMsg() {
    }

    public OutsideGameInviteMsg(BaseImMsg r1) {
        super(r1);
    }

    public long calculateDelay(long r5) {
        return (getTs() + 600) - (r5 / 1000);
    }

    public long getErrorCode() {
        return this.errorCode;
    }

    public GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public String getGid() {
        return this.gid;
    }

    public String getInviteId() {
        return this.inviteId;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        GameInfo r0 = this.gameInfo;
        if (r0 != null) goto L5;
        String r1 = "";
    L7:
        return GameInviteMsg.parseGameSessionTips(r1);
    L5:
        r1 = r0.getGname();
        goto L7
    }

    public int getTemplate() {
        return this.template;
    }

    public boolean isUseful() {
        return this.useful;
    }

    public void setErrorCode(long r1) {
        this.errorCode = r1;
    }

    public void setGameInfo(GameInfo r1) {
        this.gameInfo = r1;
    }

    public void setGid(String r1) {
        this.gid = r1;
    }

    public void setInviteId(String r1) {
        this.inviteId = r1;
    }

    public void setTemplate(int r1) {
        this.template = r1;
    }

    public void setUseful(boolean r2) {
        setValue("useful", Boolean.valueOf(r2));
    }
}
