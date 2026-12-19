package com.yy.game.gamemodule.teamgame.teammatch.model;

import com.google.gson.annotations.SerializedName;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.game.base.TeamUserInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.teamgame.TeamModeHelper;
import com.yy.hiyo.game.kvomodule.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class TeamInfo extends e {
    private String avatar;

    @KvoFieldAnnotation(name = "canPlay")
    private boolean canPlay;

    @SerializedName("CaptainUid")
    @KvoFieldAnnotation(name = "captainUid")
    private long captainUid;
    private String gameId;
    private boolean isGoldGame;
    private boolean multiMode;
    private String nick;
    private int playerNumber;
    private String roomId;
    private int sex;

    @KvoFieldAnnotation(name = "status")
    private int status;
    private long targetUid;
    private String teamId;

    @KvoFieldAnnotation(name = "teamTemplate")
    private int teamTemplate;

    @KvoFieldAnnotation(name = "teamUserInfoList")
    private List<TeamUserInfo> teamUserInfoList;
    private String url;

    public TeamInfo() {
        this.teamUserInfoList = new CopyOnWriteArrayList();
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getGameId() {
        return this.gameId;
    }

    public String getNick() {
        return this.nick;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public int getSex() {
        return this.sex;
    }

    public int getStatus() {
        return this.status;
    }

    public long getTargetUid() {
        return this.targetUid;
    }

    public String getTeamId() {
        return this.teamId;
    }

    public int getTeamTemplate() {
        return this.teamTemplate;
    }

    public List<TeamUserInfo> getTeamUserInfoList() {
        return this.teamUserInfoList;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isGoldGame() {
        return this.isGoldGame;
    }

    public void removeTeamUserInfo(TeamUserInfo r2) {
        List<TeamUserInfo> r0 = this.teamUserInfoList;
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r0.remove(r2);
        ArrayList r3 = new ArrayList();
        r3.addAll(this.teamUserInfoList);
        setTeamUserInfoList(r3);
        return;
    L8:
        return;
    }

    public void setAvatar(String r1) {
        this.avatar = r1;
    }

    public void setCanPlay(boolean r2) {
        setValue("canPlay", Boolean.valueOf(r2));
    }

    public void setCaptainUid(long r1) {
        setValue("captainUid", Long.valueOf(r1));
    }

    public void setGameId(String r2) {
        GameInfo r0 = ((b) com.yy.appbase.kvomodule.e.i(b.class)).o(r2);
        if (r0 == null) goto L5;
        this.multiMode = TeamModeHelper.isMultiMode(r0);
    L5:
        this.gameId = r2;
    }

    public void setGoldGame(boolean r1) {
        this.isGoldGame = r1;
    }

    public void setNick(String r1) {
        this.nick = r1;
    }

    public void setPlayerNumber(int r1) {
        this.playerNumber = r1;
    }

    public void setRoomId(String r1) {
        this.roomId = r1;
    }

    public void setSex(int r1) {
        this.sex = r1;
    }

    public void setStatus(int r2) {
        if (this.multiMode == true) goto L5;
    L13:
        setValue("status", Integer.valueOf(r2));
        return;
    L5:
        if (r2 != 1) goto L8;
        r2 = 4;
        goto L13
    L8:
        if (r2 != 2) goto L11;
        r2 = 5;
        goto L13
    L11:
        if (r2 != 3) goto L13;
        r2 = 8;
        goto L13
    }

    public void setTargetUid(long r1) {
        this.targetUid = r1;
    }

    public void setTeamId(String r1) {
        this.teamId = r1;
    }

    public void setTeamTemplate(int r2) {
        setValue("teamTemplate", Integer.valueOf(r2));
    }

    public void setTeamUserInfoList(List<TeamUserInfo> r2) {
        if (r2 == null) goto L4;
        Collections.sort(r2);
    L4:
        setValue("teamUserInfoList", new CopyOnWriteArrayList(r2));
    }

    public void setUrl(String r1) {
        this.url = r1;
    }

    public String toString() {
        return "TeamInfo{teamId='" + this.teamId + "', gameId='" + this.gameId + "', teamTemplate=" + this.teamTemplate + ", nick='" + this.nick + "', avatar='" + this.avatar + "', sex=" + this.sex + ", targetUid=" + this.targetUid + ", playerNumber=" + this.playerNumber + ", teamUserInfoList=" + this.teamUserInfoList + ", status=" + this.status + ", canPlay=" + this.canPlay + ", roomId='" + this.roomId + "', url='" + this.url + "', captainUid=" + this.captainUid + ", multiMode=" + this.multiMode + ", isGoldGame=" + this.isGoldGame + '}';
    }
}
