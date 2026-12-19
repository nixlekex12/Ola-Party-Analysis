package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class BbsTagItemData extends AItemData {
    private final int homeAdjustAb;

    @Nullable
    private final BasePostInfo post;

    @NotNull
    private final TagBean tagBean;

    public BbsTagItemData(@NotNull TagBean r2, @Nullable BasePostInfo r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "tagBean");
        this.tagBean = r2;
        this.post = r3;
        this.homeAdjustAb = r4;
        this.contentId = r2.getMId();
    }

    public /* synthetic */ BbsTagItemData(TagBean r1, BasePostInfo r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final int getHomeAdjustAb() {
        return this.homeAdjustAb;
    }

    @Nullable
    public final BasePostInfo getPost() {
        return this.post;
    }

    @NotNull
    public final TagBean getTagBean() {
        return this.tagBean;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        int r0 = this.homeAdjustAb;
        if (r0 != 1) goto L5;
    L8:
        return 20049;
    L5:
        if (r0 == 3) goto L8;
        return 20020;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
