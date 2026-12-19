package com.yy.hiyo.game.base.streakwin;

import com.yy.base.utils.DontProguardClass;
import ikxd.gameresult.PKWinStreakContext;
import ikxd.gameresult.PKWinStreakGameInfo;
import ikxd.gameresult.PKWinStreakPush;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class StreakWinData {
    private int count;
    private String remarkIconUrl;
    private List<StreakGameInfo> streakGameInfoList;

    @DontProguardClass
    public static class StreakGameInfo {
        private String iconUrl;
        private String name;

        public StreakGameInfo() {
        }

        public String getIconUrl() {
            return this.iconUrl;
        }

        public String getName() {
            return this.name;
        }

        public void setIconUrl(String r1) {
            this.iconUrl = r1;
        }

        public void setName(String r1) {
            this.name = r1;
        }
    }

    public StreakWinData() {
    }

    public static StreakWinData fromPKWinStreakPush(PKWinStreakPush r11) {
        if (r11 != null) goto L5;
        return null;
    L5:
        StreakWinData r0 = new StreakWinData();
        int r1 = r11.win_streak_count.intValue();
        r0.count = r1;
        int r2 = r1 + 1;
        List<PKWinStreakContext> r3 = r11.win_streak_context;
        if (r3 == null) goto L16;
        int r4 = r3.size() - 1;
        int r5 = r4;
    L8:
        if (r5 < 0) goto L16;
        PKWinStreakContext r6 = r3.get(r5);
        long r7 = r2;
        long r8 = r6.win_streak_count.longValue();
        if (r5 != r4) goto L13;
        if (r7 < r8) goto L15;
    L14:
        String r9 = r6.win_streak_context;
    L17:
        r0.remarkIconUrl = r9;
        List<PKWinStreakGameInfo> r12 = r11.win_streak_game_infos;
        if (r12 == null) goto L24;
        ArrayList r10 = new ArrayList();
        int r13 = 0;
    L21:
        if (r13 >= r12.size()) goto L23;
        StreakGameInfo r14 = new StreakGameInfo();
        r14.setIconUrl(r12.get(r13).game_icon_url);
        r14.setName(r12.get(r13).game_name);
        r10.add(r14);
        r13 = r13 + 1;
        goto L21
    L23:
        r0.streakGameInfoList = r10;
    L24:
        return r0;
    L15:
        r5 = r5 - 1;
        goto L8
    L13:
        if (r7 != r8) goto L15;
    L16:
        r9 = "";
        goto L17
    }

    public int getCount() {
        return this.count;
    }

    public String getRemarkIconUrl() {
        return this.remarkIconUrl;
    }

    public List<StreakGameInfo> getStreakGameInfoList() {
        return this.streakGameInfoList;
    }

    public void setCount(int r1) {
        this.count = r1;
    }

    public void setRemarkIconUrl(String r1) {
        this.remarkIconUrl = r1;
    }

    public void setStreakGameInfoList(List<StreakGameInfo> r1) {
        this.streakGameInfoList = r1;
    }
}
