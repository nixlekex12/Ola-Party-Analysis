package com.yy.hiyo.gamelist.home.adapter.item.favorite;

import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.data.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class FavoriteItemData extends AGameItemData {
    private boolean isFavourite;

    public FavoriteItemData() {
    }

    @NotNull
    public FavoriteItemData copy() {
        FavoriteItemData r0 = new FavoriteItemData();
        r0.itemId = this.itemId;
        r0.dataType = this.dataType;
        r0.contentId = this.contentId;
        r0.squareCover = this.squareCover;
        r0.rectangleCover = this.rectangleCover;
        r0.bgColor = this.bgColor;
        r0.title = this.title;
        r0.moduleData = this.moduleData;
        r0.isFavourite = this.isFavourite;
        r0.setFlagIcon(getFlagIcon());
        r0.jumpUri = this.jumpUri;
        return r0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FavoriteItemData) == true) goto L8;
        return false;
    L8:
        FavoriteItemData r6 = (FavoriteItemData) r5;
        if (Intrinsics.c(getGid(), r6.getGid()) == true) goto L12;
        return false;
    L12:
        if (this.isFavourite == r6.isFavourite) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.title, r6.title) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(getFlagIcon(), r6.getFlagIcon()) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.contentId, r6.contentId) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.squareCover, r6.squareCover) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.rectangleCover, r6.rectangleCover) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.bgColor, r6.bgColor) == true) goto L32;
        return false;
    L32:
        return true;
    }

    public int hashCode() {
        int r0 = ((getGid().hashCode() * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.isFavourite)) * 31;
        String r1 = this.title;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        c r5 = getFlagIcon();
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        String r8 = this.contentId;
        if (r8 == null) goto L13;
        int r9 = r8.hashCode();
    L14:
        int r10 = (r7 + r9) * 31;
        String r11 = this.squareCover;
        if (r11 == null) goto L17;
        int r12 = r11.hashCode();
    L18:
        int r13 = (r10 + r12) * 31;
        String r14 = this.rectangleCover;
        if (r14 == null) goto L21;
        int r15 = r14.hashCode();
    L22:
        int r16 = (r13 + r15) * 31;
        String r17 = this.bgColor;
        if (r17 == null) goto L26;
        r2 = r17.hashCode();
    L26:
        return r16 + r2;
    L21:
        r15 = 0;
        goto L22
    L17:
        r12 = 0;
        goto L18
    L13:
        r9 = 0;
        goto L14
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    public final boolean isFavourite() {
        return this.isFavourite;
    }

    public final void setFavourite(boolean r1) {
        this.isFavourite = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20014;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
