package com.tp.vast;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.h;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum VideoTrackingEvent extends Enum<VideoTrackingEvent> {
    public static final VideoTrackingEvent COMPANION_AD_CLICK = null;
    public static final VideoTrackingEvent COMPANION_AD_VIEW = null;
    public static final VideoTrackingEvent COMPLETE = null;
    public static final Companion Companion = null;
    public static final VideoTrackingEvent FIRST_QUARTILE = null;
    public static final VideoTrackingEvent MIDPOINT = null;
    public static final VideoTrackingEvent START = null;
    public static final VideoTrackingEvent THIRD_QUARTILE = null;
    public static final VideoTrackingEvent UNKNOWN = null;
    public static final /* synthetic */ VideoTrackingEvent[] b = null;
    public final String a;

    @Metadata
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public final VideoTrackingEvent fromString(String r7) {
            VideoTrackingEvent[] r0 = VideoTrackingEvent.values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L8;
            VideoTrackingEvent r3 = r0[r2];
            if (h.z(r3.getValue(), r7, true) == true) goto L9;
            r2 = r2 + 1;
        L9:
            if (r3 == null) goto L11;
            return r3;
        L11:
            return VideoTrackingEvent.UNKNOWN;
        L8:
            r3 = null;
            goto L9
        }
    }

    @Metadata
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[VideoTrackingEvent.values().length];
            r0[VideoTrackingEvent.FIRST_QUARTILE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[VideoTrackingEvent.MIDPOINT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[VideoTrackingEvent.THIRD_QUARTILE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[VideoTrackingEvent.COMPLETE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            $EnumSwitchMapping$0 = r0;
        }
    }

    static {
        VideoTrackingEvent r0 = new VideoTrackingEvent("START", 0, "start");
        START = r0;
        VideoTrackingEvent r1 = new VideoTrackingEvent("FIRST_QUARTILE", 1, "firstQuartile");
        FIRST_QUARTILE = r1;
        VideoTrackingEvent r3 = new VideoTrackingEvent("MIDPOINT", 2, "midpoint");
        MIDPOINT = r3;
        VideoTrackingEvent r5 = new VideoTrackingEvent("THIRD_QUARTILE", 3, "thirdQuartile");
        THIRD_QUARTILE = r5;
        VideoTrackingEvent r7 = new VideoTrackingEvent("COMPLETE", 4, "complete");
        COMPLETE = r7;
        VideoTrackingEvent r9 = new VideoTrackingEvent("COMPANION_AD_VIEW", 5, "companionAdView");
        COMPANION_AD_VIEW = r9;
        VideoTrackingEvent r11 = new VideoTrackingEvent("COMPANION_AD_CLICK", 6, "companionAdClick");
        COMPANION_AD_CLICK = r11;
        VideoTrackingEvent r13 = new VideoTrackingEvent(GrsBaseInfo.CountryCodeSource.UNKNOWN, 7, "");
        UNKNOWN = r13;
        b = new VideoTrackingEvent[]{r0, r1, r3, r5, r7, r9, r11, r13};
        Companion = new Companion(null);
    }

    public VideoTrackingEvent(String r1, int r2, String r3) {
        super(r1, r2);
        this.a = r3;
    }

    public static VideoTrackingEvent valueOf(String r1) {
        return (VideoTrackingEvent) Enum.valueOf(VideoTrackingEvent.class, r1);
    }

    public static VideoTrackingEvent[] values() {
        return (VideoTrackingEvent[]) b.clone();
    }

    public final String getValue() {
        return this.a;
    }

    public final float toFloat() {
        int r0 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (r0 != 1) goto L5;
        return 0.25f;
    L5:
        if (r0 != 2) goto L7;
        return 0.5f;
    L7:
        if (r0 != 3) goto L9;
        return 0.75f;
    L9:
        if (r0 == 4) goto L11;
        return 0.0f;
    L11:
        return 1.0f;
    }
}
