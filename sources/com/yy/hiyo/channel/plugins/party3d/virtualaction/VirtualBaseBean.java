package com.yy.hiyo.channel.plugins.party3d.virtualaction;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class VirtualBaseBean {

    @SerializedName("type")
    private int type;

    @SerializedName("uid")
    private long uid;

    public VirtualBaseBean() {
    }

    public final int getType() {
        return this.type;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setType(int r1) {
        this.type = r1;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
