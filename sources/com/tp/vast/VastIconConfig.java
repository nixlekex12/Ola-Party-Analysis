package com.tp.vast;

import android.content.Context;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.tp.adx.sdk.util.UrlAction;
import com.tp.adx.sdk.util.UrlHandler;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class VastIconConfig implements Serializable {
    public static final Companion Companion = null;

    @SerializedName("width")
    @Expose
    public final int a;

    @SerializedName("height")
    @Expose
    public final int b;

    @SerializedName("duration_ms")
    @Expose
    public final Integer c;

    @SerializedName("resource")
    @Expose
    public final VastResource d;

    @SerializedName("click_trackers")
    @Expose
    public final List<VastTracker> e;

    @SerializedName("clickthrough_url")
    @Expose
    public final String f;

    @SerializedName("video_viewability_tracker")
    @Expose
    public final List<VastTracker> g;

    @SerializedName("skip_offset_ms")
    @Expose
    public final int h;

    @Metadata
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VastIconConfig(int r2, int r3, Integer r4, Integer r5, VastResource r6, List<? extends VastTracker> r7, String r8, List<? extends VastTracker> r9) {
        Intrinsics.checkNotNullParameter(r6, "vastResource");
        Intrinsics.checkNotNullParameter(r7, "clickTrackingUris");
        Intrinsics.checkNotNullParameter(r9, "viewTrackingUris");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        if (r4 == null) goto L5;
        int r10 = r4.intValue();
    L6:
        this.h = r10;
        return;
    L5:
        r10 = 0;
        goto L6
    }

    public final String getClickThroughUri() {
        return this.f;
    }

    public final List<VastTracker> getClickTrackingUris() {
        return this.e;
    }

    public final Integer getDurationMS() {
        return this.c;
    }

    public final int getHeight() {
        return this.b;
    }

    public final int getOffsetMS() {
        return this.h;
    }

    public final VastResource getVastResource() {
        return this.d;
    }

    public final List<VastTracker> getViewTrackingUris() {
        return this.g;
    }

    public final int getWidth() {
        return this.a;
    }

    public final void handleClick(final Context r7, String r8, final String r9) {
        Intrinsics.checkNotNullParameter(r7, "context");
        String r10 = this.d.getCorrectClickThroughUrl(this.f, r8);
        if (r10 != null) goto L5;
        return;
    L5:
        if (r10.length() <= 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == true) goto L11;
        r10 = null;
    L11:
        if (r10 == null) goto L15;
        new UrlHandler.Builder().withSupportedUrlActions(UrlAction.IGNORE_ABOUT_SCHEME, new UrlAction[]{UrlAction.OPEN_NATIVE_BROWSER, UrlAction.OPEN_IN_APP_BROWSER}).withResultActions(new VastIconConfig$handleClick$2$1(r7, r9)).withoutInnerBrowser().build().handleUrl(r7, r10);
        return;
    L15:
        return;
    L7:
        r0 = false;
        goto L8
    }

    public final void handleImpression(Context r1, int r2, String r3) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r3, "assetUri");
    }
}
