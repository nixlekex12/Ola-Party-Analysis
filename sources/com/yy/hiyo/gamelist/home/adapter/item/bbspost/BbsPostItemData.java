package com.yy.hiyo.gamelist.home.adapter.item.bbspost;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class BbsPostItemData extends AItemData {

    @NotNull
    private final String avatar;
    private final int homeAdjustAb;

    @NotNull
    private final String name;

    @NotNull
    private final BasePostInfo post;

    @NotNull
    private final String postCover;

    @NotNull
    private final String postId;
    private final int postPlan;

    @NotNull
    private final String postText;

    @Nullable
    private final String tagId;

    @Nullable
    private final String tvName;
    private final boolean videoPost;

    public BbsPostItemData(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @Nullable String r6, @Nullable String r7, int r8, @NotNull BasePostInfo r9, boolean r10, @NotNull String r11, int r12) {
        Intrinsics.checkNotNullParameter(r2, "postId");
        Intrinsics.checkNotNullParameter(r3, "postCover");
        Intrinsics.checkNotNullParameter(r4, "avatar");
        Intrinsics.checkNotNullParameter(r5, "name");
        Intrinsics.checkNotNullParameter(r9, "post");
        Intrinsics.checkNotNullParameter(r11, "postText");
        this.postId = r2;
        this.postCover = r3;
        this.avatar = r4;
        this.name = r5;
        this.tagId = r6;
        this.tvName = r7;
        this.postPlan = r8;
        this.post = r9;
        this.videoPost = r10;
        this.postText = r11;
        this.homeAdjustAb = r12;
        this.contentId = r2;
    }

    public /* synthetic */ BbsPostItemData(String r16, String r17, String r18, String r19, String r20, String r21, int r22, BasePostInfo r23, boolean r24, String r25, int r26, int r27, DefaultConstructorMarker r28) {
        if ((r27 & 256) == 0) goto L5;
        boolean r12 = false;
    L7:
        if ((r27 & 512) == 0) goto L9;
        String r13 = "";
    L11:
        if ((r27 & Segment.SHARE_MINIMUM) == 0) goto L13;
        int r14 = 0;
    L14:
        this(r16, r17, r18, r19, r20, r21, r22, r23, r12, r13, r14);
        return;
    L13:
        r14 = r26;
        goto L14
    L9:
        r13 = r25;
        goto L11
    L5:
        r12 = r24;
        goto L7
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    public final int getHomeAdjustAb() {
        return this.homeAdjustAb;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final BasePostInfo getPost() {
        return this.post;
    }

    @NotNull
    public final String getPostCover() {
        return this.postCover;
    }

    @NotNull
    public final String getPostId() {
        return this.postId;
    }

    public final int getPostPlan() {
        return this.postPlan;
    }

    @NotNull
    public final String getPostText() {
        return this.postText;
    }

    @Nullable
    public final String getTagId() {
        return this.tagId;
    }

    @Nullable
    public final String getTvName() {
        return this.tvName;
    }

    public final boolean getVideoPost() {
        return this.videoPost;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        int r0 = this.homeAdjustAb;
        if (r0 != 2) goto L5;
    L11:
        return 20050;
    L5:
        if (r0 == 3) goto L11;
        if (this.postPlan != 1) goto L10;
        return 20027;
    L10:
        return 20021;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
