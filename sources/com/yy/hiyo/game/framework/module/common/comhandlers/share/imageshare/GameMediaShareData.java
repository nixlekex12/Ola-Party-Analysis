package com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class GameMediaShareData {

    @Nullable
    private IComGameCallAppCallBack callback;

    @NotNull
    private final String desc;

    @NotNull
    private String imageBase64;

    @NotNull
    private final String imageUrl;

    @Nullable
    private com.yy.hiyo.game.service.bean.j playContext;

    @NotNull
    private String shareLink;
    private final int shareType;

    @NotNull
    private final String title;

    public GameMediaShareData() {
        this(null, null, 0, null, null, null, 63, null);
    }

    public GameMediaShareData(@NotNull String r2, @NotNull String r3, int r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, "imageBase64");
        Intrinsics.checkNotNullParameter(r3, "imageUrl");
        Intrinsics.checkNotNullParameter(r5, "title");
        Intrinsics.checkNotNullParameter(r6, "desc");
        Intrinsics.checkNotNullParameter(r7, "shareLink");
        this.imageBase64 = r2;
        this.imageUrl = r3;
        this.shareType = r4;
        this.title = r5;
        this.desc = r6;
        this.shareLink = r7;
    }

    public /* synthetic */ GameMediaShareData(String r6, String r7, int r8, String r9, String r10, String r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        String r14 = "";
    L7:
        if ((r12 & 2) == 0) goto L9;
        String r1 = "";
    L11:
        if ((r12 & 4) == 0) goto L13;
        int r2 = 1;
    L15:
        if ((r12 & 8) == 0) goto L17;
        String r3 = "";
    L19:
        if ((r12 & 16) == 0) goto L21;
        String r4 = "";
    L23:
        if ((r12 & 32) == 0) goto L25;
        String r15 = "";
    L26:
        this(r14, r1, r2, r3, r4, r15);
        return;
    L25:
        r15 = r11;
        goto L26
    L21:
        r4 = r10;
        goto L23
    L17:
        r3 = r9;
        goto L19
    L13:
        r2 = r8;
        goto L15
    L9:
        r1 = r7;
        goto L11
    L5:
        r14 = r6;
        goto L7
    }

    public static /* synthetic */ GameMediaShareData copy$default(GameMediaShareData r4, String r5, String r6, int r7, String r8, String r9, String r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r5 = r4.imageBase64;
    L6:
        if ((r11 & 2) == 0) goto L8;
        r6 = r4.imageUrl;
    L8:
        String r13 = r6;
        if ((r11 & 4) == 0) goto L11;
        r7 = r4.shareType;
    L11:
        int r0 = r7;
        if ((r11 & 8) == 0) goto L14;
        r8 = r4.title;
    L14:
        String r1 = r8;
        if ((r11 & 16) == 0) goto L17;
        r9 = r4.desc;
    L17:
        String r2 = r9;
        if ((r11 & 32) == 0) goto L20;
        r10 = r4.shareLink;
    L20:
        String r14 = r5;
        return r4.copy(r14, r13, r0, r1, r2, r10);
    }

    @NotNull
    public final String component1() {
        return this.imageBase64;
    }

    @NotNull
    public final String component2() {
        return this.imageUrl;
    }

    public final int component3() {
        return this.shareType;
    }

    @NotNull
    public final String component4() {
        return this.title;
    }

    @NotNull
    public final String component5() {
        return this.desc;
    }

    @NotNull
    public final String component6() {
        return this.shareLink;
    }

    @NotNull
    public final GameMediaShareData copy(@NotNull String r9, @NotNull String r10, int r11, @NotNull String r12, @NotNull String r13, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r9, "imageBase64");
        Intrinsics.checkNotNullParameter(r10, "imageUrl");
        Intrinsics.checkNotNullParameter(r12, "title");
        Intrinsics.checkNotNullParameter(r13, "desc");
        Intrinsics.checkNotNullParameter(r14, "shareLink");
        return new GameMediaShareData(r9, r10, r11, r12, r13, r14);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameMediaShareData) == true) goto L8;
        return false;
    L8:
        GameMediaShareData r6 = (GameMediaShareData) r5;
        if (Intrinsics.c(this.imageBase64, r6.imageBase64) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.imageUrl, r6.imageUrl) == true) goto L15;
        return false;
    L15:
        if (this.shareType == r6.shareType) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.title, r6.title) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.desc, r6.desc) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.shareLink, r6.shareLink) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @Nullable
    public final IComGameCallAppCallBack getCallback() {
        return this.callback;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    @NotNull
    public final String getImageBase64() {
        return this.imageBase64;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final com.yy.hiyo.game.service.bean.j getPlayContext() {
        return this.playContext;
    }

    @NotNull
    public final String getShareLink() {
        return this.shareLink;
    }

    public final int getShareType() {
        return this.shareType;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((this.imageBase64.hashCode() * 31) + this.imageUrl.hashCode()) * 31) + this.shareType) * 31) + this.title.hashCode()) * 31) + this.desc.hashCode()) * 31) + this.shareLink.hashCode();
    }

    public final void setCallback(@Nullable IComGameCallAppCallBack r1) {
        this.callback = r1;
    }

    public final void setImageBase64(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.imageBase64 = r2;
    }

    public final void setPlayContext(@Nullable com.yy.hiyo.game.service.bean.j r1) {
        this.playContext = r1;
    }

    public final void setShareLink(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.shareLink = r2;
    }

    @NotNull
    public String toString() {
        return "GameMediaShareData(imageBase64=" + this.imageBase64 + ", imageUrl=" + this.imageUrl + ", shareType=" + this.shareType + ", title=" + this.title + ", desc=" + this.desc + ", shareLink=" + this.shareLink + ')';
    }
}
