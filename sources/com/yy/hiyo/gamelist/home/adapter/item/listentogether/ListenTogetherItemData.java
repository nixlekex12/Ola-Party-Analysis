package com.yy.hiyo.gamelist.home.adapter.item.listentogether;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ListenTogetherItemData extends AItemData {

    @NotNull
    private final String avatar;

    @NotNull
    private final String cid;

    @NotNull
    private final String coverColor;
    private final long playNum;

    @NotNull
    private final String songName;

    public ListenTogetherItemData(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "coverColor");
        Intrinsics.checkNotNullParameter(r4, "avatar");
        Intrinsics.checkNotNullParameter(r5, "songName");
        this.cid = r2;
        this.coverColor = r3;
        this.avatar = r4;
        this.songName = r5;
        this.playNum = r6;
        this.contentId = r2;
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    @NotNull
    public final String getCoverColor() {
        return this.coverColor;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData, com.yy.hiyo.gamelist.base.bean.d
    public int getItemType() {
        return 10009;
    }

    public final long getPlayNum() {
        return this.playNum;
    }

    @NotNull
    public final String getSongName() {
        return this.songName;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20028;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
