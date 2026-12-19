package com.yy.appbase.im;

import android.text.TextUtils;
import com.yy.base.utils.DontProguardClass;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GameMessageModel implements Serializable {
    private int coinGradeType;
    private String content;
    private int from;
    private String fromUserAvatar;
    private long fromUserId;
    private String fromUserName;
    private int fromUserSex;
    private String gameId;
    private String gameName;
    private int gameTemplate;
    private int gameTimeLimitType;
    private int gameVersion;
    private String iconUrl;
    private String infoPayload;
    private int inviteType;
    private boolean isGoldGame;
    private int mImGameInviteSource;
    private int mPrecipitationSource;
    private String pkId;
    private String roomId;
    private long serverTime;
    private long shadowUid;
    private int source;
    private String teamId;
    private long toUserId;
    private String toUserName;
    private int type;
    private int winCount;

    @Retention(RetentionPolicy.SOURCE)
    public @interface GameInviteType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GameTimeLimitType {
    }

    public GameMessageModel() {
        this.mImGameInviteSource = 99;
        this.winCount = -1;
    }

    public int getCoinGradeType() {
        return this.coinGradeType;
    }

    public String getContent() {
        return this.content;
    }

    public int getFrom() {
        return this.from;
    }

    public String getFromUserAvatar() {
        return this.fromUserAvatar;
    }

    public long getFromUserId() {
        return this.fromUserId;
    }

    public String getFromUserName() {
        return this.fromUserName;
    }

    public int getFromUserSex() {
        return this.fromUserSex;
    }

    public String getGameId() {
        return this.gameId;
    }

    public String getGameName() {
        return this.gameName;
    }

    public int getGameTemplate() {
        return this.gameTemplate;
    }

    public int getGameTimeLimitType() {
        return this.gameTimeLimitType;
    }

    public int getGameVersion() {
        return this.gameVersion;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public int getImGameInviteSource() {
        return this.mImGameInviteSource;
    }

    public String getInfoPayload() {
        return this.infoPayload;
    }

    public int getInviteType() {
        return this.inviteType;
    }

    public String getPkId() {
        if (isFromTeamInvite() == false) goto L7;
        return this.teamId;
    L7:
        if (isLimitTypeReal() == false) goto L14;
        if (TextUtils.isEmpty(this.roomId) == false) goto L12;
        return "-1111111";
    L12:
        return this.roomId;
    L14:
        return this.pkId;
    }

    public int getPrecipitationSource() {
        return this.mPrecipitationSource;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public long getServerTime() {
        return this.serverTime;
    }

    public long getShadowUid() {
        return this.shadowUid;
    }

    public int getSource() {
        return this.source;
    }

    public String getTeamId() {
        return this.teamId;
    }

    public long getToUserId() {
        return this.toUserId;
    }

    public String getToUserName() {
        return this.toUserName;
    }

    public int getType() {
        return this.type;
    }

    public int getWinCount() {
        return this.winCount;
    }

    public boolean isFromTeamInvite() {
        if (this.inviteType != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isGoldGame() {
        return this.isGoldGame;
    }

    public boolean isLimitTypeReal() {
        if (this.gameTimeLimitType != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public void setCoinGradeType(int r1) {
        this.coinGradeType = r1;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setFrom(int r1) {
        this.from = r1;
    }

    public void setFromUserAvatar(String r1) {
        this.fromUserAvatar = r1;
    }

    public void setFromUserId(long r1) {
        this.fromUserId = r1;
    }

    public void setFromUserName(String r1) {
        this.fromUserName = r1;
    }

    public void setFromUserSex(int r1) {
        this.fromUserSex = r1;
    }

    public void setGameId(String r1) {
        this.gameId = r1;
    }

    public void setGameName(String r1) {
        this.gameName = r1;
    }

    public void setGameTemplate(int r1) {
        this.gameTemplate = r1;
    }

    public void setGameTimeLimitType(int r1) {
        this.gameTimeLimitType = r1;
    }

    public void setGameVersion(int r1) {
        this.gameVersion = r1;
    }

    public void setGoldGame(boolean r1) {
        this.isGoldGame = r1;
    }

    public void setIconUrl(String r1) {
        this.iconUrl = r1;
    }

    public void setImGameInviteSource(int r1) {
        this.mImGameInviteSource = r1;
    }

    public void setInfoPayload(String r1) {
        this.infoPayload = r1;
    }

    public void setInviteType(int r1) {
        this.inviteType = r1;
    }

    public void setPkId(String r1) {
        this.pkId = r1;
    }

    public void setPrecipitationSource(int r1) {
        this.mPrecipitationSource = r1;
    }

    public void setRoomId(String r1) {
        this.roomId = r1;
    }

    public void setServerTime(long r1) {
        this.serverTime = r1;
    }

    public void setShadowUid(long r1) {
        this.shadowUid = r1;
    }

    public void setSource(int r1) {
        this.source = r1;
    }

    public void setTeamId(String r1) {
        this.teamId = r1;
    }

    public void setToUserId(long r1) {
        this.toUserId = r1;
    }

    public void setToUserName(String r1) {
        this.toUserName = r1;
    }

    public void setType(int r1) {
        this.type = r1;
    }

    public void setWinCount(int r1) {
        this.winCount = r1;
    }

    public String toString() {
        return "GameMessageModel{toUserId=" + this.toUserId + ", toUserName='" + this.toUserName + "', gameId='" + this.gameId + "', gameName='" + this.gameName + "', type=" + this.type + ", content='" + this.content + "', pkId='" + this.pkId + "', iconUrl='" + this.iconUrl + "', fromUserId=" + this.fromUserId + ", fromUserName='" + this.fromUserName + "', fromUserAvatar='" + this.fromUserAvatar + "', fromUserSex=" + this.fromUserSex + ", inviteType=" + this.inviteType + ", gameTemplate=" + this.gameTemplate + ", gameTimeLimitType=" + this.gameTimeLimitType + ", teamId='" + this.teamId + "', gameVersion=" + this.gameVersion + ", serverTime=" + this.serverTime + ", roomId=" + this.roomId + ", from=" + this.from + ", coinGradeType=" + this.coinGradeType + '}';
    }
}
