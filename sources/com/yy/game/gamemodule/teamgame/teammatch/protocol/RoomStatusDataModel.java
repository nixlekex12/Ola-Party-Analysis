package com.yy.game.gamemodule.teamgame.teammatch.protocol;

import com.yy.hiyo.game.base.TeamUserInfo;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final enum RoomStatusDataModel extends Enum<RoomStatusDataModel> {
    private static final /* synthetic */ RoomStatusDataModel[] $VALUES = null;
    public static final RoomStatusDataModel instance = null;
    private String mGameId;
    private String mRoomId;
    private int mStatus;
    private String mTeamId;
    private int mTeamTemplate;
    private String mUrl;
    private List<TeamUserInfo> mUserInfoList;

    static {
        RoomStatusDataModel r0 = new RoomStatusDataModel("instance", 0);
        instance = r0;
        $VALUES = new RoomStatusDataModel[]{r0};
    }

    private RoomStatusDataModel(String r1, int r2) {
        super(r1, r2);
        this.mStatus = 1;
    }

    public static RoomStatusDataModel valueOf(String r1) {
        return (RoomStatusDataModel) Enum.valueOf(RoomStatusDataModel.class, r1);
    }

    public static RoomStatusDataModel[] values() {
        return (RoomStatusDataModel[]) $VALUES.clone();
    }

    public String getGameId() {
        return this.mGameId;
    }

    public String getRoomId() {
        return this.mRoomId;
    }

    public int getStatus() {
        return this.mStatus;
    }

    public String getTeamId() {
        return this.mTeamId;
    }

    public int getTeamTemplate() {
        return this.mTeamTemplate;
    }

    public List<TeamUserInfo> getTeamUserInfoList() {
        return this.mUserInfoList;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public void setGameId(String r1) {
        this.mGameId = r1;
    }

    public void setRoomId(String r1) {
        this.mRoomId = r1;
    }

    public void setStatus(int r1) {
        this.mStatus = r1;
    }

    public void setTeamId(String r1) {
        this.mTeamId = r1;
    }

    public void setTeamTemplate(int r1) {
        this.mTeamTemplate = r1;
    }

    public void setTeamUserInfoList(List<TeamUserInfo> r1) {
        this.mUserInfoList = r1;
    }

    public void setUrl(String r1) {
        this.mUrl = r1;
    }
}
