package com.yy.hiyo.game.base;

import androidx.annotation.NonNull;
import com.yy.appbase.kvo.UserInfoKS;

/* JADX INFO: loaded from: classes8.dex */
public class TeamUserInfo implements Comparable<TeamUserInfo> {
    private boolean isCaptain;
    private int seatNumber;
    private long uid;
    private UserInfoKS userInfoKS;

    public TeamUserInfo() {
    }

    public static TeamUserInfo createFromUserInfo(UserInfoKS r3) {
        TeamUserInfo r0 = new TeamUserInfo();
        r0.setUserInfoKS(r3);
        r0.setUid(r3.uid);
        return r0;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NonNull TeamUserInfo r2) {
        return getSeatNumber() - r2.getSeatNumber();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull TeamUserInfo r1) {
        return compareTo2(r1);
    }

    public int getSeatNumber() {
        return this.seatNumber;
    }

    public long getUid() {
        return this.uid;
    }

    public UserInfoKS getUserInfoKS() {
        return this.userInfoKS;
    }

    public boolean isCaptain() {
        return this.isCaptain;
    }

    public void setCaptain(boolean r1) {
        this.isCaptain = r1;
    }

    public void setSeatNumber(int r1) {
        this.seatNumber = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }

    public void setUserInfoKS(UserInfoKS r1) {
        this.userInfoKS = r1;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("TeamUserInfo{userInfoKS=");
        r0.append(this.userInfoKS);
        r0.append(", uid=");
        r0.append(this.uid);
        r0.append(", nick=");
        UserInfoKS r1 = this.userInfoKS;
        String r2 = "";
        if (r1 == null) goto L5;
        String r3 = r1.nick;
    L6:
        r0.append(r3);
        r0.append(", icon=");
        UserInfoKS r4 = this.userInfoKS;
        if (r4 == null) goto L9;
        r2 = r4.avatar;
    L9:
        r0.append(r2);
        r0.append(", seatNumber=");
        r0.append(this.seatNumber);
        r0.append(", isCaptain=");
        r0.append(this.isCaptain);
        r0.append('}');
        return r0.toString();
    L5:
        r3 = "";
        goto L6
    }
}
