package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class SeatChangeAck {

    @SerializedName("to_role")
    public String role;

    @SerializedName("seat_index")
    public int seatIndex;

    @SerializedName("type")
    public String type;

    @SerializedName("user_id")
    public String userID;

    public SeatChangeAck(String r2, String r3, int r4) {
        this.type = "seat_change";
        this.userID = r2;
        this.role = r3;
        this.seatIndex = r4;
    }
}
