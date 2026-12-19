package com.tencent.tcr.sdk.api.data;

/* JADX INFO: loaded from: classes4.dex */
public class RoleApplyInfo {
    public MultiUser.Role role;
    public int seatIndex;
    public String userID;

    public RoleApplyInfo(String r1, MultiUser.Role r2, int r3) {
        this.userID = r1;
        this.role = r2;
        this.seatIndex = r3;
    }
}
