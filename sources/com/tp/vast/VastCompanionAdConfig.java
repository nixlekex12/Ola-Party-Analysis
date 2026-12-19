package com.tp.vast;

import android.app.Activity;
import android.content.Context;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.tp.adx.sdk.util.UrlAction;
import com.tp.adx.sdk.util.UrlHandler;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class VastCompanionAdConfig implements Serializable {
    public static final Companion Companion = null;

    @SerializedName("width")
    @Expose
    public final int a;

    @SerializedName("height")
    @Expose
    public final int b;

    @SerializedName("resource")
    @Expose
    public final VastResource c;

    @SerializedName("clickthrough_url")
    @Expose
    public final String d;

    @SerializedName("click_trackers")
    @Expose
    public final List<VastTracker> e;

    @SerializedName("impression_trackers")
    @Expose
    public final List<VastTracker> f;

    @SerializedName("custom_cta_text")
    @Expose
    public final String g;

    @Metadata
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[VastResource.Type.values().length];
            r0[VastResource.Type.STATIC_RESOURCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[VastResource.Type.HTML_RESOURCE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[VastResource.Type.IFRAME_RESOURCE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[VastResource.Type.BLURRED_LAST_FRAME.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            $EnumSwitchMapping$0 = r0;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public VastCompanionAdConfig(int r2, int r3, VastResource r4, String r5, List<VastTracker> r6, List<VastTracker> r7, String r8) {
        Intrinsics.checkNotNullParameter(r4, "vastResource");
        Intrinsics.checkNotNullParameter(r6, "clickTrackers");
        Intrinsics.checkNotNullParameter(r7, "creativeViewTrackers");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
    }

    public final void addClickTrackers(Collection<? extends VastTracker> r2) {
        Intrinsics.checkNotNullParameter(r2, "clickTrackers");
        this.e.addAll(r2);
    }

    public final void addCreativeViewTrackers(Collection<? extends VastTracker> r2) {
        Intrinsics.checkNotNullParameter(r2, "creativeViewTrackers");
        this.f.addAll(r2);
    }

    public double calculateScore(int r8, int r9) {
        if (r9 == 0) goto L8;
        int r0 = this.b;
        if (r0 == 0) goto L10;
        double r1 = r8;
        return formatScore() / (((double) 1) + (Math.abs((r1 - ((double) this.a)) / r1) + Math.abs((r1 / ((double) r9)) - (((double) this.a) / ((double) r0)))));
    L10:
        return 0.0d;
    L8:
        return 0.0d;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof VastCompanionAdConfig) == true) goto L8;
        return false;
    L8:
        VastCompanionAdConfig r6 = (VastCompanionAdConfig) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r6.g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    public final double formatScore() {
        VastResource.Type r0 = this.c.getType();
        int r1 = WhenMappings.$EnumSwitchMapping$0[r0.ordinal()];
        if (r1 == 1) goto L15;
        if (r1 != 2) goto L7;
        return 1.2d;
    L7:
        if (r1 != 3) goto L9;
    L16:
        return 1.0d;
    L9:
        if (r1 != 4) goto L12;
    L20:
        return 0.0d;
    L12:
        throw new NoWhenBranchMatchedException();
    L15:
        if (VastResource.CreativeType.JAVASCRIPT.equals(this.c.getCreativeType()) == true) goto L16;
        if (VastResource.CreativeType.IMAGE.equals(this.c.getCreativeType()) == false) goto L20;
        return 0.8d;
    }

    public final String getClickThroughUrl() {
        return this.d;
    }

    public final List<VastTracker> getClickTrackers() {
        return this.e;
    }

    public final List<VastTracker> getCreativeViewTrackers() {
        return this.f;
    }

    public final String getCustomCtaText() {
        return this.g;
    }

    public final int getHeight() {
        return this.b;
    }

    public final VastResource getVastResource() {
        return this.c;
    }

    public final int getWidth() {
        return this.a;
    }

    public void handleClick(final Context r7, final int r8, String r9, final String r10) {
        Intrinsics.checkNotNullParameter(r7, "context");
        if ((r7 instanceof Activity) == false) goto L17;
        String r11 = this.c.getCorrectClickThroughUrl(this.d, r9);
        if (r11 != null) goto L7;
        return;
    L7:
        if (r11.length() <= 0) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == true) goto L13;
        r11 = null;
    L13:
        if (r11 == null) goto L19;
        new UrlHandler.Builder().withSupportedUrlActions(UrlAction.IGNORE_ABOUT_SCHEME, new UrlAction[]{UrlAction.OPEN_APP_MARKET, UrlAction.OPEN_NATIVE_BROWSER, UrlAction.OPEN_IN_APP_BROWSER, UrlAction.HANDLE_SHARE_TWEET, UrlAction.FOLLOW_DEEP_LINK_WITH_FALLBACK, UrlAction.FOLLOW_DEEP_LINK}).withResultActions(new VastCompanionAdConfig$handleClick$3$1(r7, r8, r10)).withDspCreativeId(r10).withoutInnerBrowser().build().handleUrl(r7, r11);
        return;
    L19:
        return;
    L9:
        r0 = false;
        goto L10
    L17:
        throw new IllegalArgumentException("context must be an activity".toString());
    }

    public final void handleImpression(Context r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
    }

    public int hashCode() {
        int r0 = ((this.a * 31) + this.b) * 31;
        int r1 = (this.c.hashCode() + r0) * 31;
        String r2 = this.d;
        int r3 = 0;
        if (r2 == null) goto L5;
        int r4 = r2.hashCode();
    L6:
        int r5 = (r1 + r4) * 31;
        int r6 = (this.e.hashCode() + r5) * 31;
        int r7 = (this.f.hashCode() + r6) * 31;
        String r8 = this.g;
        if (r8 == null) goto L10;
        r3 = r8.hashCode();
    L10:
        return r7 + r3;
    L5:
        r4 = 0;
        goto L6
    }

    public String toString() {
        StringBuilder r0 = com.tp.ads.b.a("VastCompanionAdConfig(width=");
        r0.append(this.a);
        r0.append(", height=");
        r0.append(this.b);
        r0.append(", vastResource=");
        r0.append(this.c);
        r0.append(", clickThroughUrl=");
        r0.append(this.d);
        r0.append(", clickTrackers=");
        r0.append(this.e);
        r0.append(", creativeViewTrackers=");
        r0.append(this.f);
        r0.append(", customCtaText=");
        r0.append(this.g);
        r0.append(')');
        return r0.toString();
    }
}
