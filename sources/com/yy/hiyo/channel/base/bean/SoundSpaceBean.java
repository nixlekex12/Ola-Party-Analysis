package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class SoundSpaceBean {

    @SerializedName("forward")
    @NotNull
    private float[] forward;

    @SerializedName("location")
    @NotNull
    private float[] location;

    @SerializedName("uid")
    private long uid;

    public SoundSpaceBean() {
        this.uid = -1;
        this.location = new float[0];
        this.forward = new float[0];
    }

    @NotNull
    public final float[] getForward() {
        return this.forward;
    }

    @NotNull
    public final float[] getLocation() {
        return this.location;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setForward(@NotNull float[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.forward = r2;
    }

    public final void setLocation(@NotNull float[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.location = r2;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
