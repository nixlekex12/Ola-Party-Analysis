package com.yy.hiyo.channel.plugins.party3d.virtualaction;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class VirtualLipSyncBean extends VirtualBaseBean {

    @SerializedName("heads")
    @NotNull
    private List<Float> heads;

    @SerializedName("numPoses")
    private int numPoses;

    @SerializedName("weights")
    @NotNull
    private List<Integer> weights;

    public VirtualLipSyncBean() {
        this.weights = new ArrayList();
        this.heads = new ArrayList();
    }

    @NotNull
    public final List<Float> getHeads() {
        return this.heads;
    }

    public final int getNumPoses() {
        return this.numPoses;
    }

    @NotNull
    public final List<Integer> getWeights() {
        return this.weights;
    }

    public final void setHeads(@NotNull List<Float> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.heads = r2;
    }

    public final void setNumPoses(int r1) {
        this.numPoses = r1;
    }

    public final void setWeights(@NotNull List<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.weights = r2;
    }
}
