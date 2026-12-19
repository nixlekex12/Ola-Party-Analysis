package com.tencent.tcr.sdk.api.data;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MultiUserSeatInfo {
    public int maxPlayerSeats;
    public int playerSeatLeft;
    public List<MultiUser> players;
    public String userID;
    public List<MultiUser> viewers;

    public MultiUserSeatInfo(String r1, List<MultiUser> r2, List<MultiUser> r3, int r4, int r5) {
        this.userID = r1;
        this.players = r2;
        this.viewers = r3;
        this.maxPlayerSeats = r4;
        this.playerSeatLeft = r5;
    }
}
