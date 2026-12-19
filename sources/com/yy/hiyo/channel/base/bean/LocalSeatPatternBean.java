package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class LocalSeatPatternBean {

    @SerializedName("patterns")
    @NotNull
    private List<Integer> patterns;

    @SerializedName("pid")
    @NotNull
    private String pluginId;

    public LocalSeatPatternBean() {
        this.pluginId = "";
        this.patterns = new ArrayList();
    }

    @NotNull
    public final List<Integer> getPatterns() {
        return this.patterns;
    }

    @NotNull
    public final String getPluginId() {
        return this.pluginId;
    }

    public final void setPatterns(@NotNull List<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.patterns = r2;
    }

    public final void setPluginId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.pluginId = r2;
    }
}
