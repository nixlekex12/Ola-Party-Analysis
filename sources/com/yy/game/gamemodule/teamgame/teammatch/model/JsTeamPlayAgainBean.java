package com.yy.game.gamemodule.teamgame.teammatch.model;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class JsTeamPlayAgainBean {
    String ext;

    @SerializedName("room_id")
    String roomId;

    @SerializedName("seat_number")
    int seatNumber;
    long uid;

    public JsTeamPlayAgainBean() {
    }

    public String getExt() {
        return this.ext;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public int getSeatNumber() {
        return this.seatNumber;
    }

    public long getUid() {
        return this.uid;
    }
}
