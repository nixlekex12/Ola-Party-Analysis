package com.yy.hiyo.channel.plugins.party3d.virtualaction;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class VirtualRhythmBean extends VirtualBaseBean {

    @SerializedName("duration")
    private long duration;

    @SerializedName("max")
    private float max;

    @SerializedName("min")
    private float min;

    @SerializedName("ratio")
    private int ratio;

    @SerializedName("status")
    private int status;

    public VirtualRhythmBean() {
        this.duration = -1;
        this.min = 0.5f;
        this.max = 2.0f;
        this.ratio = 1;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final float getMax() {
        return this.max;
    }

    public final float getMin() {
        return this.min;
    }

    public final int getRatio() {
        return this.ratio;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setDuration(long r1) {
        this.duration = r1;
    }

    public final void setMax(float r1) {
        this.max = r1;
    }

    public final void setMin(float r1) {
        this.min = r1;
    }

    public final void setRatio(int r1) {
        this.ratio = r1;
    }

    public final void setStatus(int r1) {
        this.status = r1;
    }
}
