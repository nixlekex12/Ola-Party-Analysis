package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.channel.base.ChannelDefine;

/* JADX INFO: loaded from: classes6.dex */
public class m1 implements l0 {

    @SerializedName("seat")
    public int a;

    @SerializedName("uid")
    public long b;

    @SerializedName("status")
    public long c;

    @SerializedName("ts")
    public long d;

    public m1() {
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof m1) == true) goto L8;
        return false;
    L8:
        m1 r9 = (m1) r8;
        if (this.a == r9.a) goto L11;
    L15:
        return false;
    L11:
        if (this.b != r9.b) goto L15;
        if (this.c != r9.c) goto L15;
        return true;
    }

    @Override // com.yy.hiyo.channel.base.bean.l0
    public int index() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.base.bean.l0
    public long status() {
        return this.c;
    }

    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return "";
    L7:
        return "SeatUser{index='" + this.a + "', uid='" + this.b + "', status='" + this.c + "', ts='" + this.d + "'}";
    }

    @Override // com.yy.hiyo.channel.base.bean.l0
    public long ts() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.base.bean.l0
    public long uid() {
        return this.b;
    }
}
