package com.yy.appbase.recommend.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class d extends c {

    @SerializedName("groupId")
    @NotNull
    private final String a;
    private int b;

    @NotNull
    private String c;

    public d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        super(null);
        this.a = r2;
        this.c = "";
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void d(int r1) {
        this.b = r1;
    }

    @Override // com.yy.appbase.recommend.bean.c
    @NotNull
    public String getId() {
        return this.a;
    }

    @Override // com.yy.appbase.recommend.bean.c
    @NotNull
    public String toString() {
        return "Channel(id='" + getId() + "', name='" + getName() + "', label=" + getLabel() + ", ownerUid=" + getOwnerUid() + ", playerNum=" + getPlayerNum() + ", pluginType=" + getPluginType() + "), isJoined=" + isJoined() + ", source=" + getSource() + ", textLabel=" + getTextLabel() + ", channelLevel=" + getChannelLevel();
    }
}
