package com.yy.hiyo.game.base;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameMsgBean {
    String btnText;
    String content;
    String description;
    String gameId;
    String image;
    String infoPayload;
    String roomId;
    boolean showButton;
    long toUserId;

    public GameMsgBean() {
        this.showButton = true;
    }

    public String getBtnText() {
        return this.btnText;
    }

    public String getContent() {
        return this.content;
    }

    public String getDescription() {
        return this.description;
    }

    public String getGameId() {
        return this.gameId;
    }

    public String getImage() {
        return this.image;
    }

    public String getInfoPayload() {
        return this.infoPayload;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public long getToUserId() {
        return this.toUserId;
    }

    public boolean isShowButton() {
        return this.showButton;
    }

    public void setBtnText(String r1) {
        this.btnText = r1;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setDescription(String r1) {
        this.description = r1;
    }

    public void setGameId(String r1) {
        this.gameId = r1;
    }

    public void setImage(String r1) {
        this.image = r1;
    }

    public void setInfoPayload(String r1) {
        this.infoPayload = r1;
    }

    public void setRoomId(String r1) {
        this.roomId = r1;
    }

    public void setShowButton(boolean r1) {
        this.showButton = r1;
    }

    public void setToUserId(long r1) {
        this.toUserId = r1;
    }
}
