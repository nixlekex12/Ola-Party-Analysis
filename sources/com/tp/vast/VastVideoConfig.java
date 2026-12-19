package com.tp.vast;

import android.app.Activity;
import android.content.Context;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.google.gson.f;
import com.google.gson.r;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.UrlAction;
import com.tp.adx.sdk.util.UrlHandler;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class VastVideoConfig implements Serializable {
    public static final Companion Companion = null;

    @SerializedName("dsp_creative_id")
    @Expose
    public String A;

    @SerializedName("privacy_icon_image_url")
    @Expose
    public String B;

    @SerializedName("privacy_icon_click_url")
    @Expose
    public String C;

    @SerializedName("impression_trackers")
    @Expose
    public final List<VastTracker> a;

    @SerializedName("pause_trackers")
    @Expose
    public final List<VastTracker> b;

    @SerializedName("resume_trackers")
    @Expose
    public final List<VastTracker> c;

    @SerializedName("complete_trackers")
    @Expose
    public final List<VastTracker> d;

    @SerializedName("close_trackers")
    @Expose
    public final List<VastTracker> e;

    @SerializedName("skip_trackers")
    @Expose
    public final List<VastTracker> f;

    @SerializedName("click_trackers")
    @Expose
    public final List<VastTracker> g;

    @SerializedName("error_trackers")
    @Expose
    public final List<VastTracker> h;

    @SerializedName("fractional_trackers")
    @Expose
    public final List<VastFractionalProgressTracker> i;

    @SerializedName("absolute_trackers")
    @Expose
    public final List<VastAbsoluteProgressTracker> j;

    @SerializedName("viewability-verification-resources")
    @Expose
    public final Set<ViewabilityVendor> k;

    @SerializedName("clickthrough_url")
    public String l;

    @SerializedName("network_media_file_url")
    @Expose
    public String m;

    @SerializedName("disk_media_file_url")
    @Expose
    public String n;

    @SerializedName("skip_offset")
    @Expose
    public String o;

    @SerializedName("companion_ads")
    @Expose
    public final Set<VastCompanionAdConfig> p;

    @SerializedName("icon_config")
    @Expose
    public VastIconConfig q;

    @SerializedName("is_rewarded")
    @Expose
    public boolean r;

    @SerializedName("countdown_timer_duration")
    @Expose
    public int s;

    @SerializedName("width")
    @Expose
    public int t;

    @SerializedName("height")
    @Expose
    public int u;

    @SerializedName("enable_click_exp")
    @Expose
    public boolean v;

    @SerializedName("custom_cta_text")
    @Expose
    public String w;

    @SerializedName("custom_skip_text")
    @Expose
    public String x;

    @SerializedName("custom_close_icon_url")
    @Expose
    public String y;

    @SerializedName("video_viewability_tracker")
    @Expose
    public VideoViewabilityTracker z;

    @Metadata
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public final VastVideoConfig fromVastVideoConfigString(String r3) {
            Intrinsics.checkNotNullParameter(r3, "input");
            Object r4 = new f().f(new a()).b().l(r3, VastVideoConfig.class);
            Intrinsics.checkNotNullExpressionValue(r4, "gson.fromJson(input, VastVideoConfig::class.java)");
            return (VastVideoConfig) r4;
        }
    }

    @Metadata
    public static final class VastVideoConfigTypeAdapter extends r<Class<?>> {
        public VastVideoConfigTypeAdapter() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.r
        public Class<?> read(com.google.gson.stream.a r4) {
            if (r4 != null) goto L6;
            return null;
        L6:
            if (r4.R() != JsonToken.NULL) goto L13;
            r4.C();
            return null;
        L13:
            return Class.forName(r4.O());
        L10:
            e = move-exception;
            throw new IOException(e);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Class<?> read(com.google.gson.stream.a r1) {
            return read(r1);
        }

        /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
        public void write2(com.google.gson.stream.b r1, Class<?> r2) {
            if (r1 != null) goto L4;
            return;
        L4:
            if (r2 != null) goto L7;
            r1.p();
            return;
        L7:
            r1.a0(r2.getName());
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Class<?> r2) {
            write2(r1, r2);
        }
    }

    @Metadata
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[VideoTrackingEvent.values().length];
            r0[VideoTrackingEvent.START.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L21:
            r0[VideoTrackingEvent.FIRST_QUARTILE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L31:
            r0[VideoTrackingEvent.MIDPOINT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[VideoTrackingEvent.THIRD_QUARTILE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L25:
            r0[VideoTrackingEvent.COMPLETE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L19:
            r0[VideoTrackingEvent.COMPANION_AD_VIEW.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L27:
            r0[VideoTrackingEvent.COMPANION_AD_CLICK.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L10:
            $EnumSwitchMapping$0 = r0;
        }
    }

    public static final class a implements s {
        public a() {
        }

        @Override // com.google.gson.s
        public <T> r<T> create(com.google.gson.e r1, com.google.gson.reflect.a<T> r2) {
            if (r2 != null) goto L4;
        L7:
            return null;
        L4:
            if (Class.class.isAssignableFrom(r2.getRawType()) == false) goto L7;
            return new VastVideoConfigTypeAdapter();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public VastVideoConfig() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new LinkedHashSet();
        this.p = new HashSet();
    }

    public final List<VastTracker> a(List<String> r4) {
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r4, 10));
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(new VastTracker.Builder((String) r5.next()).build());
        goto L4
    L6:
        return r0;
    }

    public final void a(final Context r7, final Integer r8) {
        String r0 = this.l;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        UrlHandler r9 = new UrlHandler.Builder().withDspCreativeId(this.A).withoutInnerBrowser().withSupportedUrlActions(UrlAction.IGNORE_ABOUT_SCHEME, new UrlAction[]{UrlAction.OPEN_APP_MARKET, UrlAction.OPEN_NATIVE_BROWSER, UrlAction.OPEN_IN_APP_BROWSER, UrlAction.HANDLE_SHARE_TWEET, UrlAction.FOLLOW_DEEP_LINK_WITH_FALLBACK, UrlAction.FOLLOW_DEEP_LINK}).withResultActions(new VastVideoConfig$handleClick$urlHandler$1(r7, r8, this)).build();
        String r2 = this.l;
        if (r2 == null) goto L15;
        r9.handleUrl(r7, r2);
        return;
    L15:
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    public final void addAbsoluteTrackers(List<? extends VastAbsoluteProgressTracker> r2) {
        Intrinsics.checkNotNullParameter(r2, "absoluteTrackers");
        this.j.addAll(r2);
        kotlin.collections.r.y(this.j);
    }

    public final void addClickTrackers(List<? extends VastTracker> r2) {
        Intrinsics.checkNotNullParameter(r2, "clickTrackers");
        this.g.addAll(r2);
    }

    public final void addCloseTrackers(List<? extends VastTracker> r2) {
        Intrinsics.checkNotNullParameter(r2, "closeTrackers");
        this.e.addAll(r2);
    }

    public final void addCompleteTrackers(List<? extends VastTracker> r2) {
        Intrinsics.checkNotNullParameter(r2, "completeTrackers");
        this.d.addAll(r2);
    }

    public final void addErrorTrackers(List<? extends VastTracker> r2) {
        Intrinsics.checkNotNullParameter(r2, "errorTrackers");
        this.h.addAll(r2);
    }

    public final void addFractionalTrackers(List<VastFractionalProgressTracker> r2) {
        Intrinsics.checkNotNullParameter(r2, "fractionalTrackers");
        this.i.addAll(r2);
        kotlin.collections.r.y(this.i);
    }

    public final void addImpressionTrackers(List<? extends VastTracker> r2) {
        Intrinsics.checkNotNullParameter(r2, "impressionTrackers");
        this.a.addAll(r2);
    }

    public final void addPauseTrackers(List<? extends VastTracker> r2) {
        Intrinsics.checkNotNullParameter(r2, "pauseTrackers");
        this.b.addAll(r2);
    }

    public final void addResumeTrackers(List<? extends VastTracker> r2) {
        Intrinsics.checkNotNullParameter(r2, "resumeTrackers");
        this.c.addAll(r2);
    }

    public final void addSkipTrackers(List<? extends VastTracker> r2) {
        Intrinsics.checkNotNullParameter(r2, "skipTrackers");
        this.f.addAll(r2);
    }

    public final void addVastCompanionAdConfig(VastCompanionAdConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "vastCompanionAdConfig");
        this.p.add(r2);
    }

    public final void addVastCompanionAdConfigs(Iterable<? extends VastCompanionAdConfig> r2) {
        Intrinsics.checkNotNullParameter(r2, "vastCompanionAdConfigs");
        Iterator<? extends VastCompanionAdConfig> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        addVastCompanionAdConfig(r3.next());
        goto L4
    }

    public final void addVideoTrackers(JSONObject r15) {
        if (r15 != null) goto L4;
        return;
    L4:
        JSONArray r0 = r15.optJSONArray("urls");
        JSONArray r16 = r15.optJSONArray("events");
        if (r0 == null) goto L48;
        if (r16 == null) goto L63;
        int r1 = r16.length();
        int r3 = 0;
    L9:
        if (r3 >= r1) goto L64;
        String r10 = r16.optString(r3);
        if (r10 != null) goto L13;
        List<String> r4 = null;
    L21:
        VideoTrackingEvent r5 = VideoTrackingEvent.Companion.fromString(r10);
        if (r10 == null) goto L47;
        if (r4 == null) goto L47;
        switch(WhenMappings.$EnumSwitchMapping$0[r5.ordinal()]) {
            case 1: goto L42;
            case 2: goto L37;
            case 3: goto L37;
            case 4: goto L37;
            case 5: goto L36;
            case 6: goto L32;
            case 7: goto L28;
            default: goto L27;
        };
    L27:
        InnerLog.v("Encountered unknown video tracking event: " + r10);
        goto L47
    L28:
        List<VastTracker> r6 = a(r4);
        Iterator<T> r7 = this.p.iterator();
    L30:
        if (r7.hasNext() == false) goto L47;
        ((VastCompanionAdConfig) r7.next()).addClickTrackers(r6);
        goto L30
    L32:
        List<VastTracker> r8 = a(r4);
        Iterator<T> r9 = this.p.iterator();
    L34:
        if (r9.hasNext() == false) goto L47;
        ((VastCompanionAdConfig) r9.next()).addCreativeViewTrackers(r8);
        goto L34
    L36:
        addCompleteTrackers(a(r4));
        goto L47
    L37:
        float r11 = r5.toFloat();
        ArrayList r12 = new ArrayList(kotlin.collections.r.w(r4, 10));
        Iterator r13 = r4.iterator();
    L39:
        if (r13.hasNext() == false) goto L41;
        r12.add(new VastFractionalProgressTracker.Builder((String) r13.next(), r11).build());
        goto L39
    L41:
        addFractionalTrackers(r12);
        goto L47
    L42:
        ArrayList r14 = new ArrayList(kotlin.collections.r.w(r4, 10));
        Iterator r17 = r4.iterator();
    L44:
        if (r17.hasNext() == false) goto L46;
        r14.add(new VastAbsoluteProgressTracker.Builder((String) r17.next(), 0).build());
        goto L44
    L46:
        addAbsoluteTrackers(r14);
    L47:
        r3 = r3 + 1;
        goto L9
    L13:
        ArrayList r18 = new ArrayList();
        int r19 = r0.length();
        int r110 = 0;
    L14:
        if (r110 >= r19) goto L20;
        String r20 = r0.optString(r110);
        if (r20 == null) goto L19;
        r18.add(h.J(r20, "%%VIDEO_EVENT%%", r10, false, 4, null));
    L19:
        r110 = r110 + 1;
        goto L14
    L20:
        r4 = r18;
        goto L21
    L64:
        return;
    L63:
        return;
    }

    public final void addViewabilityVendors(Set<? extends ViewabilityVendor> r2) {
        if (r2 == null) goto L5;
        this.k.addAll(r2);
        return;
    }

    public final ArrayList<VastAbsoluteProgressTracker> getAbsoluteTrackers() {
        return new ArrayList(this.j);
    }

    public final String getClickThroughUrl() {
        return this.l;
    }

    public final ArrayList<VastTracker> getClickTrackers() {
        return new ArrayList(this.g);
    }

    public final ArrayList<VastTracker> getCloseTrackers() {
        return new ArrayList(this.e);
    }

    public final ArrayList<VastTracker> getCompleteTrackers() {
        return new ArrayList(this.d);
    }

    public final int getCountdownTimerDuration() {
        return this.s;
    }

    public final String getCustomCloseIconUrl() {
        return this.y;
    }

    public final String getCustomCtaText() {
        return this.w;
    }

    public final String getCustomSkipText() {
        return this.x;
    }

    public final String getDiskMediaFileUrl() {
        return this.n;
    }

    public final String getDspCreativeId() {
        return this.A;
    }

    public final boolean getEnableClickExperiment() {
        return this.v;
    }

    public final ArrayList<VastTracker> getErrorTrackers() {
        return new ArrayList(this.h);
    }

    public final ArrayList<VastFractionalProgressTracker> getFractionalTrackers() {
        return new ArrayList(this.i);
    }

    public final ArrayList<VastTracker> getImpressionTrackers() {
        return new ArrayList(this.a);
    }

    public final String getNetworkMediaFileUrl() {
        return this.m;
    }

    public final ArrayList<VastTracker> getPauseTrackers() {
        return new ArrayList(this.b);
    }

    public final String getPrivacyInformationIconClickthroughUrl() {
        return this.C;
    }

    public final String getPrivacyInformationIconImageUrl() {
        return this.B;
    }

    public final int getRemainingProgressTrackerCount() {
        return getUntriggeredTrackersBefore(Integer.MAX_VALUE, Integer.MAX_VALUE).size();
    }

    public final ArrayList<VastTracker> getResumeTrackers() {
        return new ArrayList(this.c);
    }

    public final String getSkipOffset() {
        return this.o;
    }

    public final Integer getSkipOffsetMillis(int r5) {
        String r0 = this.o;
        if (r0 == null) goto L14;
        VastAbsoluteProgressTracker.Companion r2 = VastAbsoluteProgressTracker.Companion;
        if (r2.isAbsoluteTracker(r0) == false) goto L7;
        Integer r1 = r2.parseAbsoluteOffset(r0);
    L11:
        if (r1 != null) goto L13;
        return null;
    L13:
        return Integer.valueOf(Math.min(r1.intValue(), r5));
    L7:
        VastFractionalProgressTracker.Companion r3 = VastFractionalProgressTracker.Companion;
        if (r3.isPercentageTracker(r0) == false) goto L10;
        r1 = r3.parsePercentageOffset(r0, r5);
        goto L11
    L10:
        InnerLog.v("Invalid VAST skipoffset format: " + r0);
        r1 = null;
        goto L11
    L14:
        return null;
    }

    public final ArrayList<VastTracker> getSkipTrackers() {
        return new ArrayList(this.f);
    }

    public final List<VastTracker> getUntriggeredTrackersBefore(int r7, int r8) {
        if (r8 <= 0) goto L23;
        if (r7 < 0) goto L23;
        ArrayList r0 = new ArrayList();
        VastAbsoluteProgressTracker r1 = new VastAbsoluteProgressTracker.Builder("", r7).build();
        Iterator<T> r3 = this.j.iterator();
    L7:
        if (r3.hasNext() == false) goto L13;
        VastAbsoluteProgressTracker r4 = (VastAbsoluteProgressTracker) r3.next();
        if (r4.compareTo2(r1) > 0) goto L7;
        if (r4.isTracked() == true) goto L7;
        r0.add(r4);
        goto L7
    L13:
        VastFractionalProgressTracker r9 = new VastFractionalProgressTracker.Builder("", r7 / r8).build();
        Iterator<T> r10 = this.i.iterator();
    L15:
        if (r10.hasNext() == false) goto L21;
        VastFractionalProgressTracker r2 = (VastFractionalProgressTracker) r10.next();
        if (r2.compareTo2(r9) > 0) goto L15;
        if (r2.isTracked() == true) goto L15;
        r0.add(r2);
        goto L15
    L21:
        return r0;
    L23:
        return kotlin.collections.r.m();
    }

    public final Set<VastCompanionAdConfig> getVastCompanionAdConfigs() {
        return this.p;
    }

    public final VastIconConfig getVastIconConfig() {
        return this.q;
    }

    public final int getVideoHeight() {
        return this.u;
    }

    public final VideoViewabilityTracker getVideoViewabilityTracker() {
        return this.z;
    }

    public final int getVideoWidth() {
        return this.t;
    }

    public final Set<ViewabilityVendor> getViewabilityVendors() {
        return new HashSet(this.k);
    }

    public final void handleClickForResult(Activity r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "activity");
        a(r1, Integer.valueOf(r3));
    }

    public final void handleClickWithoutResult(Context r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Context r3 = r1.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context.applicationContext");
        a(r3, null);
    }

    public final void handleClose(Context r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
    }

    public final void handleComplete(Context r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
    }

    public final void handleError(Context r1, VastErrorCode r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "context");
    }

    public final void handleImpression(Context r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
    }

    public final void handlePause(Context r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
    }

    public final void handleResume(Context r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
    }

    public final void handleSkip(Context r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
    }

    public final boolean hasCompanionAd() {
        return !this.p.isEmpty();
    }

    public final boolean isRewarded() {
        return this.r;
    }

    public final void setClickThroughUrl(String r1) {
        this.l = r1;
    }

    public final void setCountdownTimerDuration(int r1) {
        this.s = r1;
    }

    public final void setCustomCloseIconUrl(String r1) {
        if (r1 != null) goto L4;
        r1 = this.y;
    L4:
        this.y = r1;
    }

    public final void setCustomCtaText(String r1) {
        if (r1 != null) goto L4;
        r1 = this.w;
    L4:
        this.w = r1;
    }

    public final void setCustomSkipText(String r1) {
        if (r1 != null) goto L4;
        r1 = this.x;
    L4:
        this.x = r1;
    }

    public final void setDiskMediaFileUrl(String r1) {
        this.n = r1;
    }

    public final void setDspCreativeId(String r1) {
        if (r1 != null) goto L4;
        r1 = this.A;
    L4:
        this.A = r1;
    }

    public final void setEnableClickExperiment(boolean r1) {
        this.v = r1;
    }

    public final void setNetworkMediaFileUrl(String r1) {
        this.m = r1;
    }

    public final void setPrivacyInformationIconClickthroughUrl(String r1) {
        this.C = r1;
    }

    public final void setPrivacyInformationIconImageUrl(String r1) {
        if (r1 != null) goto L4;
        r1 = this.B;
    L4:
        this.B = r1;
    }

    public final void setRewarded(boolean r1) {
        this.r = r1;
    }

    public final void setSkipOffset(String r1) {
        this.o = r1;
    }

    public final void setVastIconConfig(VastIconConfig r1) {
        this.q = r1;
    }

    public final void setVideoHeight(int r1) {
        this.u = r1;
    }

    public final void setVideoViewabilityTracker(VideoViewabilityTracker r1) {
        if (r1 != null) goto L4;
        r1 = this.z;
    L4:
        this.z = r1;
    }

    public final void setVideoWidth(int r1) {
        this.t = r1;
    }

    public final String toJsonString() {
        String r0 = new f().f(new a()).b().u(this);
        Intrinsics.checkNotNullExpressionValue(r0, "gson.toJson(this@VastVideoConfig)");
        return r0;
    }
}
