package com.yy.appbase.deeplink.data;

import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.deeplink.DeeplinkSource;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class DeepLinkBundle {

    @NotNull
    private String adgroup;

    @NotNull
    private String campaign;

    @NotNull
    private String dpId;

    @NotNull
    private final DeeplinkSource from;
    private boolean isTarget;

    @NotNull
    private final String mediaSource;

    @NotNull
    private String scene;

    @NotNull
    private final Uri uri;

    public DeepLinkBundle(@NotNull DeeplinkSource r2, @NotNull Uri r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r3, "uri");
        Intrinsics.checkNotNullParameter(r4, "mediaSource");
        this.from = r2;
        this.uri = r3;
        this.mediaSource = r4;
        this.dpId = "";
        this.scene = "";
        this.campaign = "";
        this.adgroup = "";
    }

    public static /* synthetic */ DeepLinkBundle copy$default(DeepLinkBundle r0, DeeplinkSource r1, Uri r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.from;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.uri;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.mediaSource;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final DeeplinkSource component1() {
        return this.from;
    }

    @NotNull
    public final Uri component2() {
        return this.uri;
    }

    @NotNull
    public final String component3() {
        return this.mediaSource;
    }

    @NotNull
    public final DeepLinkBundle copy(@NotNull DeeplinkSource r2, @NotNull Uri r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r3, "uri");
        Intrinsics.checkNotNullParameter(r4, "mediaSource");
        return new DeepLinkBundle(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(DeepLinkBundle.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.deeplink.data.DeepLinkBundle");
        DeepLinkBundle r6 = (DeepLinkBundle) r5;
        if (this.from == r6.from) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.uri, r6.uri) == true) goto L19;
        return false;
    L19:
        if (Intrinsics.c(this.mediaSource, r6.mediaSource) == true) goto L22;
        return false;
    L22:
        if (this.isTarget == r6.isTarget) goto L25;
        return false;
    L25:
        if (Intrinsics.c(this.dpId, r6.dpId) == true) goto L28;
        return false;
    L28:
        if (Intrinsics.c(this.scene, r6.scene) == true) goto L31;
        return false;
    L31:
        if (Intrinsics.c(this.campaign, r6.campaign) == true) goto L34;
        return false;
    L34:
        if (Intrinsics.c(this.adgroup, r6.adgroup) == true) goto L36;
        return false;
    L36:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    @NotNull
    public final String getAdgroup() {
        return this.adgroup;
    }

    @NotNull
    public final String getCampaign() {
        return this.campaign;
    }

    @NotNull
    public final String getDpId() {
        return this.dpId;
    }

    @NotNull
    public final DeeplinkSource getFrom() {
        return this.from;
    }

    @NotNull
    public final String getMediaSource() {
        return this.mediaSource;
    }

    @NotNull
    public final String getScene() {
        return this.scene;
    }

    @NotNull
    public final Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        return (((((((((((((this.from.hashCode() * 31) + this.uri.hashCode()) * 31) + this.mediaSource.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.isTarget)) * 31) + this.dpId.hashCode()) * 31) + this.scene.hashCode()) * 31) + this.campaign.hashCode()) * 31) + this.adgroup.hashCode();
    }

    public final boolean isTarget() {
        return this.isTarget;
    }

    public final void setAdgroup(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.adgroup = r2;
    }

    public final void setCampaign(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.campaign = r2;
    }

    public final void setDpId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.dpId = r2;
    }

    public final void setScene(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.scene = r2;
    }

    public final void setTarget(boolean r1) {
        this.isTarget = r1;
    }

    @NotNull
    public String toString() {
        return "DeepLinkBundle(from=" + this.from + ", uri=" + this.uri + ", mediaSource='" + this.mediaSource + "', isTarget=" + this.isTarget + ", dpId='" + this.dpId + "', scene='" + this.scene + "', campaign='" + this.campaign + "')";
    }
}
