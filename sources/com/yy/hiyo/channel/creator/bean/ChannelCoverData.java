package com.yy.hiyo.channel.creator.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelCoverData extends com.yy.base.event.kvo.e {

    @NotNull
    private final String cover3dUrl;
    private final boolean isAuditing;

    @NotNull
    private final String url;

    public ChannelCoverData(@NotNull String r2, @NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "cover3dUrl");
        this.url = r2;
        this.cover3dUrl = r3;
        this.isAuditing = r4;
    }

    public /* synthetic */ ChannelCoverData(String r1, String r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = "";
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = true;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ ChannelCoverData copy$default(ChannelCoverData r0, String r1, String r2, boolean r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.url;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.cover3dUrl;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.isAuditing;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final String component2() {
        return this.cover3dUrl;
    }

    public final boolean component3() {
        return this.isAuditing;
    }

    @NotNull
    public final ChannelCoverData copy(@NotNull String r2, @NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "cover3dUrl");
        return new ChannelCoverData(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelCoverData) == true) goto L8;
        return false;
    L8:
        ChannelCoverData r6 = (ChannelCoverData) r5;
        if (Intrinsics.c(this.url, r6.url) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.cover3dUrl, r6.cover3dUrl) == true) goto L15;
        return false;
    L15:
        if (this.isAuditing == r6.isAuditing) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final String getCover3dUrl() {
        return this.cover3dUrl;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int r0 = ((this.url.hashCode() * 31) + this.cover3dUrl.hashCode()) * 31;
        boolean r1 = this.isAuditing;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    public final boolean isAuditing() {
        return this.isAuditing;
    }

    @NotNull
    public String toString() {
        return "ChannelCoverData(url=" + this.url + ", cover3dUrl=" + this.cover3dUrl + ", isAuditing=" + this.isAuditing + ')';
    }
}
