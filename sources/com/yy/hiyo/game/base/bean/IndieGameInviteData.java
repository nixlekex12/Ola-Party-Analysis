package com.yy.hiyo.game.base.bean;

/* JADX INFO: loaded from: classes8.dex */
public class IndieGameInviteData extends GameInviteData {
    private String infoPayload;
    private String roomId;

    public IndieGameInviteData(GameInfo r1, long r2, long r4, String r6, long r7, int r9, int r10, int r11) {
        super(r1, r2, r4, r6, r7, r9, r10, r11);
    }

    public IndieGameInviteData(GameInfo r1, long r2, long r4, String r6, long r7, int r9, int r10, int r11, String r12, int r13) {
        super(r1, r2, r4, r6, r7, r9, r10, r11, r12, r13);
    }

    public String getInfoPayload() {
        return this.infoPayload;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public void setInfoPayload(String r1) {
        this.infoPayload = r1;
    }

    public void setRoomId(String r1) {
        this.roomId = r1;
    }
}
