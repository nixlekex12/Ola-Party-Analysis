package com.yy.appbase.recommend.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class g extends c {

    @NotNull
    private String gid;

    @NotNull
    private final String id;
    private int ktvMode;

    @NotNull
    private String song;

    @NotNull
    private final List<s> userOnSeats;

    public g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        super(null);
        this.id = r2;
        this.gid = "";
        this.song = "";
        this.userOnSeats = new ArrayList();
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @Override // com.yy.appbase.recommend.bean.c
    @NotNull
    public String getId() {
        return this.id;
    }

    public final int getKtvMode() {
        return this.ktvMode;
    }

    @NotNull
    public final String getSong() {
        return this.song;
    }

    @NotNull
    public final List<s> getUserOnSeats() {
        return this.userOnSeats;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setKtvMode(int r1) {
        this.ktvMode = r1;
    }

    public final void setSong(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.song = r2;
    }

    @Override // com.yy.appbase.recommend.bean.c
    @NotNull
    public String toString() {
        return "Channel(id='" + getId() + "', name='" + getName() + "', label=" + getLabel() + ", ownerUid=" + getOwnerUid() + ", playerNum=" + getPlayerNum() + ", pluginType=" + getPluginType() + ", gid=" + this.gid + ", song=" + this.song + ')';
    }
}
