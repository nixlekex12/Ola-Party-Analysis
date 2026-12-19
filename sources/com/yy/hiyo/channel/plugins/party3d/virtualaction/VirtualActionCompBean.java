package com.yy.hiyo.channel.plugins.party3d.virtualaction;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class VirtualActionCompBean {

    @SerializedName("blendShapes")
    @NotNull
    private List<VirtualBaseBean> blendShapes;

    @SerializedName("rhythms")
    @NotNull
    private List<VirtualBaseBean> rhythms;

    public VirtualActionCompBean() {
        this.blendShapes = new ArrayList();
        this.rhythms = new ArrayList();
    }

    @NotNull
    public final List<VirtualBaseBean> getBlendShapes() {
        return this.blendShapes;
    }

    @NotNull
    public final List<VirtualBaseBean> getRhythms() {
        return this.rhythms;
    }

    public final void setBlendShapes(@NotNull List<VirtualBaseBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.blendShapes = r2;
    }

    public final void setRhythms(@NotNull List<VirtualBaseBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.rhythms = r2;
    }
}
