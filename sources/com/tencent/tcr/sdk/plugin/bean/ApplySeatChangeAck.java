package com.tencent.tcr.sdk.plugin.bean;

import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class ApplySeatChangeAck {

    @SerializedName("to_role")
    public String role;

    @SerializedName("seat_index")
    public int seatIndex;

    @SerializedName("type")
    public String type;

    @SerializedName("user_id")
    public String userID;

    public ApplySeatChangeAck(String r2, String r3, int r4) {
        this.type = "submit_seat_change";
        this.userID = r2;
        this.role = r3;
        this.seatIndex = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L19;
        ApplySeatChangeAck r6 = (ApplySeatChangeAck) r5;
        if (this.seatIndex == r6.seatIndex) goto L13;
    L17:
        return false;
    L13:
        if (this.userID.equals(r6.userID) == false) goto L17;
        if (this.role.equals(r6.role) == false) goto L17;
        return true;
    }

    public int hashCode() {
        return (this.userID.hashCode() + this.role.toString().hashCode()) + this.seatIndex;
    }
}
