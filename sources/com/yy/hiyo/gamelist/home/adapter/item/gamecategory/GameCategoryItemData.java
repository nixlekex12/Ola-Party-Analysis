package com.yy.hiyo.gamelist.home.adapter.item.gamecategory;

import android.graphics.drawable.Drawable;
import com.yy.hiyo.gamelist.base.bean.c;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GameCategoryItemData extends AItemData {

    @NotNull
    private final Drawable cardBgColor;

    @NotNull
    private final String iconUrl;

    @NotNull
    private final String tagId;

    @NotNull
    private final String title;

    public GameCategoryItemData(@NotNull String r2, @NotNull Drawable r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        Intrinsics.checkNotNullParameter(r3, "cardBgColor");
        Intrinsics.checkNotNullParameter(r4, "iconUrl");
        Intrinsics.checkNotNullParameter(r5, "title");
        this.tagId = r2;
        this.cardBgColor = r3;
        this.iconUrl = r4;
        this.title = r5;
    }

    public /* synthetic */ GameCategoryItemData(String r2, Drawable r3, String r4, String r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = "";
    L9:
        if ((r6 & 8) == 0) goto L11;
        r5 = "";
    L11:
        this(r2, r3, r4, r5);
    }

    @NotNull
    public final Drawable getCardBgColor() {
        return this.cardBgColor;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final String getTagId() {
        return this.tagId;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20035;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return c.b(this);
    }
}
