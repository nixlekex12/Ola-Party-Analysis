package com.yy.hiyo.channel.plugins.party3d.lipsync;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class LipSyncBean {

    @SerializedName("open")
    private boolean open;

    @SerializedName("uid")
    private long uid;

    public LipSyncBean() {
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setOpen(boolean r1) {
        this.open = r1;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
