package com.yy.hiyo.gamelist.home.adapter.item.gameevaluate;

import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GameEvaluateItemData extends AGameItemData {

    @NotNull
    private String comment;

    @NotNull
    private String score;

    @NotNull
    private String topImage;
    private long uid;

    @NotNull
    private String userAvatar;

    @NotNull
    private String userName;

    public GameEvaluateItemData() {
        this.topImage = "";
        this.userAvatar = "";
        this.userName = "";
        this.score = "";
        this.comment = "";
    }

    @NotNull
    public final String getComment() {
        return this.comment;
    }

    @NotNull
    public final String getScore() {
        return this.score;
    }

    @NotNull
    public final String getTopImage() {
        return this.topImage;
    }

    public final long getUid() {
        return this.uid;
    }

    @NotNull
    public final String getUserAvatar() {
        return this.userAvatar;
    }

    @NotNull
    public final String getUserName() {
        return this.userName;
    }

    public final void setComment(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.comment = r2;
    }

    public final void setScore(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.score = r2;
    }

    public final void setTopImage(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.topImage = r2;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }

    public final void setUserAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.userAvatar = r2;
    }

    public final void setUserName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.userName = r2;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20052;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
