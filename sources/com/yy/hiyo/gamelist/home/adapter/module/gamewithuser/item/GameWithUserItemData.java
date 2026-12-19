package com.yy.hiyo.gamelist.home.adapter.module.gamewithuser.item;

import com.yy.hiyo.gamelist.base.bean.c;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameWithUserItemData extends AGameItemData {
    private int coverHeight;
    private int coverWidth;

    @NotNull
    private String newDesc;

    @NotNull
    private final j sizePostfix$delegate;

    @Nullable
    private List<String> userIconList;

    public GameWithUserItemData() {
        this.newDesc = "";
        this.sizePostfix$delegate = k.b(new GameWithUserItemData$sizePostfix$2(this));
    }

    public final int getCoverHeight() {
        return this.coverHeight;
    }

    public final int getCoverWidth() {
        return this.coverWidth;
    }

    @NotNull
    public final String getNewDesc() {
        return this.newDesc;
    }

    @NotNull
    public final String getSizePostfix() {
        return (String) this.sizePostfix$delegate.getValue();
    }

    @Nullable
    public final List<String> getUserIconList() {
        return this.userIconList;
    }

    public final void setCoverHeight(int r1) {
        this.coverHeight = r1;
    }

    public final void setCoverWidth(int r1) {
        this.coverWidth = r1;
    }

    public final void setNewDesc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.newDesc = r2;
    }

    public final void setUserIconList(@Nullable List<String> r1) {
        this.userIconList = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20060;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return c.b(this);
    }
}
