package com.yy.hiyo.channel.plugins.party3d.spacesound;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class EnableSpaceSoundBean {

    @SerializedName("open")
    private boolean open;

    public EnableSpaceSoundBean() {
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final void setOpen(boolean r1) {
        this.open = r1;
    }
}
