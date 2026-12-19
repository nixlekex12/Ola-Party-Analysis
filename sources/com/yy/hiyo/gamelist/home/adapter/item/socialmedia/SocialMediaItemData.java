package com.yy.hiyo.gamelist.home.adapter.item.socialmedia;

import com.yy.appbase.socialmdeia.SocialMediaInfo;
import com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class SocialMediaItemData extends ARowModuleData {
    private boolean canShow;

    @NotNull
    private final SocialMediaInfo info;

    public SocialMediaItemData(@NotNull SocialMediaInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        this.canShow = true;
        this.info = r2;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        return 1;
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    @NotNull
    public final SocialMediaInfo getInfo() {
        return this.info;
    }

    public final void setCanShow(boolean r1) {
        this.canShow = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20017;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public boolean visible() {
        return this.canShow;
    }
}
