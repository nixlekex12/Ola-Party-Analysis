package com.yy.hiyo.bbs.base.bean.postinfo;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class PostActivityInfo {

    @NotNull
    private final String iconUrl;

    @NotNull
    private final String id;

    @NotNull
    private final String linkUrl;

    public PostActivityInfo(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "iconUrl");
        Intrinsics.checkNotNullParameter(r4, "linkUrl");
        this.id = r2;
        this.iconUrl = r3;
        this.linkUrl = r4;
    }

    public static /* synthetic */ PostActivityInfo copy$default(PostActivityInfo r0, String r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.id;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.iconUrl;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.linkUrl;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.iconUrl;
    }

    @NotNull
    public final String component3() {
        return this.linkUrl;
    }

    @NotNull
    public final PostActivityInfo copy(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "iconUrl");
        Intrinsics.checkNotNullParameter(r4, "linkUrl");
        return new PostActivityInfo(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PostActivityInfo) == true) goto L8;
        return false;
    L8:
        PostActivityInfo r6 = (PostActivityInfo) r5;
        if (Intrinsics.c(this.id, r6.id) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.iconUrl, r6.iconUrl) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.linkUrl, r6.linkUrl) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.iconUrl.hashCode()) * 31) + this.linkUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "PostActivityInfo(id=" + this.id + ", iconUrl=" + this.iconUrl + ", linkUrl=" + this.linkUrl + ')';
    }
}
