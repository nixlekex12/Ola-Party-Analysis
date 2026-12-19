package com.tradplus.ads.common.util;

/* JADX INFO: loaded from: classes4.dex */
public final enum ResponseHeader extends Enum<ResponseHeader> {
    private static final /* synthetic */ ResponseHeader[] $VALUES = null;
    public static final ResponseHeader ACCEPT_LANGUAGE = null;
    public static final ResponseHeader AD_TIMEOUT = null;
    public static final ResponseHeader AD_TYPE = null;
    public static final ResponseHeader CLICK_TRACKING_URL = null;
    public static final ResponseHeader CLICK_TRACKING_URL2 = null;
    public static final ResponseHeader CREATIVE_ID = null;
    public static final ResponseHeader CUSTOM_EVENT_DATA = null;
    public static final ResponseHeader CUSTOM_EVENT_HTML_DATA = null;
    public static final ResponseHeader CUSTOM_EVENT_NAME = null;

    @Deprecated
    public static final ResponseHeader CUSTOM_SELECTOR = null;
    public static final ResponseHeader DSP_CREATIVE_ID = null;
    public static final ResponseHeader FAIL_URL = null;
    public static final ResponseHeader FULL_AD_TYPE = null;
    public static final ResponseHeader HEIGHT = null;
    public static final ResponseHeader IMPRESSION_MIN_VISIBLE_PERCENT = null;
    public static final ResponseHeader IMPRESSION_URL = null;
    public static final ResponseHeader IMPRESSION_VISIBLE_MS = null;
    public static final ResponseHeader LOCATION = null;
    public static final ResponseHeader MAX_BUFFER_MS = null;
    public static final ResponseHeader NATIVE_PARAMS = null;
    public static final ResponseHeader NETWORK_TYPE = null;
    public static final ResponseHeader ORIENTATION = null;
    public static final ResponseHeader PAUSE_VISIBLE_PERCENT = null;
    public static final ResponseHeader PLAY_VISIBLE_PERCENT = null;
    public static final ResponseHeader REDIRECT_URL = null;
    public static final ResponseHeader REFRESH_TIME = null;
    public static final ResponseHeader REWARDED_VIDEO_COMPLETION_URL = null;
    public static final ResponseHeader REWARDED_VIDEO_CURRENCY_AMOUNT = null;
    public static final ResponseHeader REWARDED_VIDEO_CURRENCY_NAME = null;
    public static final ResponseHeader SCROLLABLE = null;
    public static final ResponseHeader USER_AGENT = null;
    public static final ResponseHeader WARMUP = null;
    public static final ResponseHeader WIDTH = null;
    private final String key;

    private static /* synthetic */ ResponseHeader[] $values() {
        return new ResponseHeader[]{AD_TIMEOUT, AD_TYPE, CLICK_TRACKING_URL, CLICK_TRACKING_URL2, CUSTOM_EVENT_DATA, CUSTOM_EVENT_NAME, CUSTOM_EVENT_HTML_DATA, CREATIVE_ID, DSP_CREATIVE_ID, FAIL_URL, FULL_AD_TYPE, HEIGHT, IMPRESSION_URL, REDIRECT_URL, NATIVE_PARAMS, NETWORK_TYPE, ORIENTATION, REFRESH_TIME, SCROLLABLE, WARMUP, WIDTH, LOCATION, USER_AGENT, ACCEPT_LANGUAGE, PLAY_VISIBLE_PERCENT, PAUSE_VISIBLE_PERCENT, IMPRESSION_MIN_VISIBLE_PERCENT, IMPRESSION_VISIBLE_MS, MAX_BUFFER_MS, REWARDED_VIDEO_CURRENCY_NAME, REWARDED_VIDEO_CURRENCY_AMOUNT, REWARDED_VIDEO_COMPLETION_URL, CUSTOM_SELECTOR};
    }

    static {
        AD_TIMEOUT = new ResponseHeader("AD_TIMEOUT", 0, "X-AdTimeout");
        AD_TYPE = new ResponseHeader("AD_TYPE", 1, "X-Adtype");
        CLICK_TRACKING_URL = new ResponseHeader("CLICK_TRACKING_URL", 2, "X-Clickthrough");
        CLICK_TRACKING_URL2 = new ResponseHeader("CLICK_TRACKING_URL2", 3, "X-Clicktracker");
        CUSTOM_EVENT_DATA = new ResponseHeader("CUSTOM_EVENT_DATA", 4, "X-Custom-Event-Class-Data");
        CUSTOM_EVENT_NAME = new ResponseHeader("CUSTOM_EVENT_NAME", 5, "X-Custom-Event-Class-Name");
        CUSTOM_EVENT_HTML_DATA = new ResponseHeader("CUSTOM_EVENT_HTML_DATA", 6, "X-Custom-Event-Html-Data");
        CREATIVE_ID = new ResponseHeader("CREATIVE_ID", 7, "X-CreativeId");
        DSP_CREATIVE_ID = new ResponseHeader("DSP_CREATIVE_ID", 8, "X-DspCreativeid");
        FAIL_URL = new ResponseHeader("FAIL_URL", 9, "X-Failurl");
        FULL_AD_TYPE = new ResponseHeader("FULL_AD_TYPE", 10, "X-Fulladtype");
        HEIGHT = new ResponseHeader("HEIGHT", 11, "X-Height");
        IMPRESSION_URL = new ResponseHeader("IMPRESSION_URL", 12, "X-Imptracker");
        REDIRECT_URL = new ResponseHeader("REDIRECT_URL", 13, "X-Launchpage");
        NATIVE_PARAMS = new ResponseHeader("NATIVE_PARAMS", 14, "X-Nativeparams");
        NETWORK_TYPE = new ResponseHeader("NETWORK_TYPE", 15, "X-Networktype");
        ORIENTATION = new ResponseHeader("ORIENTATION", 16, "X-Orientation");
        REFRESH_TIME = new ResponseHeader("REFRESH_TIME", 17, "X-Refreshtime");
        SCROLLABLE = new ResponseHeader("SCROLLABLE", 18, "X-Scrollable");
        WARMUP = new ResponseHeader("WARMUP", 19, "X-Warmup");
        WIDTH = new ResponseHeader("WIDTH", 20, "X-Width");
        LOCATION = new ResponseHeader("LOCATION", 21, "Location");
        USER_AGENT = new ResponseHeader("USER_AGENT", 22, "User-Agent");
        ACCEPT_LANGUAGE = new ResponseHeader("ACCEPT_LANGUAGE", 23, "Accept-Language");
        PLAY_VISIBLE_PERCENT = new ResponseHeader("PLAY_VISIBLE_PERCENT", 24, "X-Play-Visible-Percent");
        PAUSE_VISIBLE_PERCENT = new ResponseHeader("PAUSE_VISIBLE_PERCENT", 25, "X-Pause-Visible-Percent");
        IMPRESSION_MIN_VISIBLE_PERCENT = new ResponseHeader("IMPRESSION_MIN_VISIBLE_PERCENT", 26, "X-Impression-Min-Visible-Percent");
        IMPRESSION_VISIBLE_MS = new ResponseHeader("IMPRESSION_VISIBLE_MS", 27, "X-Impression-Visible-Ms");
        MAX_BUFFER_MS = new ResponseHeader("MAX_BUFFER_MS", 28, "X-Max-Buffer-Ms");
        REWARDED_VIDEO_CURRENCY_NAME = new ResponseHeader("REWARDED_VIDEO_CURRENCY_NAME", 29, "X-Rewarded-Video-Currency-Name");
        REWARDED_VIDEO_CURRENCY_AMOUNT = new ResponseHeader("REWARDED_VIDEO_CURRENCY_AMOUNT", 30, "X-Rewarded-Video-Currency-Amount");
        REWARDED_VIDEO_COMPLETION_URL = new ResponseHeader("REWARDED_VIDEO_COMPLETION_URL", 31, "X-Rewarded-Video-Completion-Url");
        CUSTOM_SELECTOR = new ResponseHeader("CUSTOM_SELECTOR", 32, "X-Customselector");
        $VALUES = $values();
    }

    private ResponseHeader(String r1, int r2, String r3) {
        super(r1, r2);
        this.key = r3;
    }

    public static ResponseHeader valueOf(String r1) {
        return (ResponseHeader) Enum.valueOf(ResponseHeader.class, r1);
    }

    public static ResponseHeader[] values() {
        return (ResponseHeader[]) $VALUES.clone();
    }

    public String getKey() {
        return this.key;
    }
}
