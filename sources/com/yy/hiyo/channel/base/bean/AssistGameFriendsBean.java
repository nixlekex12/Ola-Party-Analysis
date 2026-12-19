package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class AssistGameFriendsBean {

    @SerializedName("gid")
    @NotNull
    private String gid;

    @SerializedName("list")
    @NotNull
    private List<Long> list;

    public AssistGameFriendsBean() {
        this.gid = "";
        this.list = new ArrayList();
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final List<Long> getList() {
        return this.list;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setList(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.list = r2;
    }
}
