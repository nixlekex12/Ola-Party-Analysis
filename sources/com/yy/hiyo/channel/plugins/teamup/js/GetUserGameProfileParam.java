package com.yy.hiyo.channel.plugins.teamup.js;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
final class GetUserGameProfileParam {

    @SerializedName("gid")
    @NotNull
    private String gid;

    @SerializedName("uid")
    private long uid;

    public GetUserGameProfileParam() {
        this.gid = "";
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
