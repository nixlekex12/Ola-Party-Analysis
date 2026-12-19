package com.yy.game.gamemodule.teamgame.teammatch.provider;

import android.text.TextUtils;
import com.yy.base.logger.m;
import com.yy.game.gamemodule.teamgame.teammatch.model.TeamInfo;
import com.yy.hiyo.game.base.TeamUserInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final enum TeamRoomDataModel extends Enum<TeamRoomDataModel> {
    private static final /* synthetic */ TeamRoomDataModel[] $VALUES = null;
    public static final TeamRoomDataModel instance = null;
    private Map<String, TeamInfo> mTeamInfoMap;

    static {
        TeamRoomDataModel r0 = new TeamRoomDataModel("instance", 0);
        instance = r0;
        $VALUES = new TeamRoomDataModel[]{r0};
    }

    private TeamRoomDataModel(String r1, int r2) {
        super(r1, r2);
        this.mTeamInfoMap = new ConcurrentHashMap();
    }

    private TeamInfo checkTeamInfo(String r2) {
        if (this.mTeamInfoMap != null) goto L6;
        this.mTeamInfoMap = new HashMap();
    L6:
        if (TextUtils.isEmpty(r2) == false) goto L10;
        return new TeamInfo();
    L10:
        if (this.mTeamInfoMap.containsKey(r2) == true) goto L14;
        return new TeamInfo();
    L14:
        return this.mTeamInfoMap.get(r2);
    }

    public static TeamRoomDataModel valueOf(String r1) {
        return (TeamRoomDataModel) Enum.valueOf(TeamRoomDataModel.class, r1);
    }

    public static TeamRoomDataModel[] values() {
        return (TeamRoomDataModel[]) $VALUES.clone();
    }

    public TeamInfo changeTeamInfo(boolean r10, String r11, int r12, int r13, String r14, long r15, List<TeamUserInfo> r17) {
        return initTeamInfo(r10, r11, r12, r14, r13, r15, r17);
    }

    public void clearTeamInfo(String r5) {
        Map<String, TeamInfo> r0 = this.mTeamInfoMap;
        if (r0 == null) goto L8;
        if (r5 == null) goto L8;
        if (r0.containsKey(r5) == false) goto L8;
        m.l("TeamRoomDataModel", "清除Team成功:" + this.mTeamInfoMap.remove(r5), new Object[0]);
        return;
    L8:
        m.l("TeamRoomDataModel", "清除Team失败，没有该Team:" + r5, new Object[0]);
    }

    public TeamInfo getTeamInfo(String r2) {
        Map<String, TeamInfo> r0 = this.mTeamInfoMap;
        if (r0 == null) goto L9;
        if (r2 != null) goto L6;
        return null;
    L6:
        if (r0.containsKey(r2) == true) goto L8;
        return null;
    L8:
        return this.mTeamInfoMap.get(r2);
    L9:
        return null;
    }

    public TeamInfo initTeamInfo(String r2, int r3, String r4, long r5, List<TeamUserInfo> r7, String r8, String r9, boolean r10) {
        TeamInfo r0 = checkTeamInfo(r4);
        r0.setGameId(r2);
        r0.setTeamTemplate(r3);
        r0.setTeamId(r4);
        r0.setTeamUserInfoList(r7);
        r0.setRoomId(r8);
        r0.setUrl(r9);
        r0.setCaptainUid(r5);
        r0.setGoldGame(r10);
        m.l("TeamRoomDataModel", "设置Team信息成功:" + r0, new Object[0]);
        if (this.mTeamInfoMap != null) goto L5;
    L7:
        return r0;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L7;
        this.mTeamInfoMap.put(r4, r0);
        goto L7
    }

    public TeamInfo initTeamInfo(boolean r2, String r3, int r4, String r5, int r6) {
        TeamInfo r0 = checkTeamInfo(r5);
        r0.setGameId(r3);
        r0.setTeamTemplate(r4);
        r0.setPlayerNumber(r6);
        r0.setTeamId(r5);
        if (r2 == false) goto L5;
        r0.setCaptainUid(com.yy.appbase.account.b.n());
    L5:
        m.l("TeamRoomDataModel", "设置Team信息成功:" + r0, new Object[0]);
        if (this.mTeamInfoMap != null) goto L8;
    L10:
        return r0;
    L8:
        if (TextUtils.isEmpty(r5) == true) goto L10;
        this.mTeamInfoMap.put(r5, r0);
        goto L10
    }

    public TeamInfo initTeamInfo(boolean r2, String r3, int r4, String r5, int r6, long r7, List<TeamUserInfo> r9) {
        TeamInfo r0 = checkTeamInfo(r5);
        r0.setCanPlay(r2);
        r0.setGameId(r3);
        r0.setTeamTemplate(r4);
        r0.setPlayerNumber(r6);
        r0.setTeamId(r5);
        r0.setCaptainUid(r7);
        r0.setTeamUserInfoList(r9);
        m.l("TeamRoomDataModel", "设置Team信息成功:" + r0, new Object[0]);
        if (this.mTeamInfoMap != null) goto L5;
    L7:
        return r0;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L7;
        this.mTeamInfoMap.put(r5, r0);
        goto L7
    }

    public void removeTeamNumber(String r4, TeamUserInfo r5) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        m.l("TeamRoomDataModel", "removeTeamNumber:teamId为空", new Object[0]);
        return;
    L6:
        if (r5 != null) goto L9;
        m.l("TeamRoomDataModel", "removeTeamNumber:teamId:" + r4 + ", remove的teamUserInfo为空", new Object[0]);
        return;
    L9:
        checkTeamInfo(r4).removeTeamUserInfo(r5);
    }

    public void setTeamStatus(String r6, int r7) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        m.l("TeamRoomDataModel", "setTeamStatus:TeamId为空", new Object[0]);
        return;
    L6:
        TeamInfo r0 = checkTeamInfo(r6);
        int r3 = r0.getStatus();
        r0.setStatus(r7);
        Map<String, TeamInfo> r4 = this.mTeamInfoMap;
        if (r4 == null) goto L9;
        r4.put(r6, r0);
    L9:
        m.l("TeamRoomDataModel", "TeamId:" + r6 + "从之前的状态:" + r3 + "修改为:" + r7, new Object[0]);
    }

    public void setTeamTemplete(String r6, int r7) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        m.l("TeamRoomDataModel", "setTeamTemplete:TeamId为空", new Object[0]);
        return;
    L6:
        TeamInfo r0 = checkTeamInfo(r6);
        int r3 = r0.getTeamTemplate();
        r0.setTeamTemplate(r7);
        Map<String, TeamInfo> r4 = this.mTeamInfoMap;
        if (r4 == null) goto L9;
        r4.put(r6, r0);
    L9:
        m.l("TeamRoomDataModel", "TeamId:" + r6 + "从之前的模式:" + r3 + "修改为:" + r7, new Object[0]);
    }
}
