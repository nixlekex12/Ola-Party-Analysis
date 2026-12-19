package com.inmobi.commons.core.configs;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.AdError;
import com.inmobi.commons.utils.json.Constructor;
import com.inmobi.media.d7;
import com.inmobi.media.i0;
import com.inmobi.media.kc;
import com.inmobi.media.m6;
import com.inmobi.media.p4;
import com.inmobi.media.r2;
import com.inmobi.media.v7;
import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class AdConfig extends Config {

    @NotNull
    private static final String ALLOWED_CONTENT_TYPE = "allowedContentType";

    @NotNull
    public static final a Companion = null;
    public static final long DEFAULT_AD_LOAD_RETRY_INTERVAL = 1000;
    public static final boolean DEFAULT_AD_QUALITY_KILL_SWITCH = true;
    public static final int DEFAULT_AD_QUALITY_MAX_IMAGE_SIZE = 153600;
    public static final int DEFAULT_AD_QUALITY_MAX_RETRIES = 3;
    public static final int DEFAULT_AD_QUALITY_RESIZE_PERCENTAGE = 100;
    public static final int DEFAULT_AD_QUALITY_RETRY_INTERVAL = 5000;
    public static final boolean DEFAULT_AD_REPORT_KILL_SWITCH = true;
    public static final int DEFAULT_AD_REPORT_LIST_SIZE = 10;

    @NotNull
    public static final String DEFAULT_AD_SERVER_URL = "https://ads.inmobi.com/sdk";
    public static final boolean DEFAULT_CCT_ENABLED = false;
    public static final int DEFAULT_CONTEXTUAL_DATA_EXPIRY_TIME = 86400;
    public static final int DEFAULT_CONTEXTUAL_DATA_MAX_RECORDS = 1;

    @NotNull
    private static final List<String> DEFAULT_CONTEXTUAL_DATA_SKIP_FIELDS = null;
    public static final int DEFAULT_MAX_POOL_SIZE = 10;
    public static final int DEFAULT_MINIMUM_AUDIO_REFRESH_INTERVAL = 20;
    public static final int DEFAULT_MINIMUM_REFRESH_INTERVAL = 20;
    public static final int DEFAULT_MIN_VOLUME_AUDIO_REQUEST = 30;
    public static final short DEFAULT_NETWORK_LOAD_LIMIT = 50;
    public static final int DEFAULT_REFRESH_INTERVAL = 60;
    public static final int DEFAULT_TOUCH_RESET_TIME = 4;
    public static final boolean DEFAULT_WATERMARK_KILL_SWITCH = true;

    @NotNull
    private static final String GESTURE_LIST = "gestures";
    public static final int MIN_IMPRESSION_POLL_INTERVAL_MILLIS = 50;
    public static final int MIN_VISIBILITY_THROTTLE_INTERVAL_MILLIS = 50;
    public static final byte NETWORK_LOAD_LIMIT_DISABLED = -1;

    @NotNull
    private static final String SKIP_FIELDS = "skipFields";

    @NotNull
    private AdQualityConfig adQuality;

    @NotNull
    private AdReportConfig adReport;

    @Nullable
    private i0 adReqDeprecateChecker;
    private boolean applyGzipReq;

    @NotNull
    private AssetCacheConfig assetCache;

    @NotNull
    private AudioConfig audio;

    @NotNull
    private Map<String, CacheConfig> cache;
    private boolean cctEnabled;

    @NotNull
    private ContextualDataConfig contextualData;
    private int defaultRefreshInterval;

    @Nullable
    private String deprecate;

    @NotNull
    private ImaiConfig imai;
    private int maxPoolSize;
    private int minimumRefreshInterval;

    @NotNull
    private MraidConfig mraid;

    @NotNull
    private RenderingConfig rendering;
    private boolean skipNetCheckHB;

    @NotNull
    private TimeoutConfigurations timeouts;

    @NotNull
    private String url;

    @NotNull
    private VastVideoConfig vastVideo;

    @NotNull
    private ViewabilityConfig viewability;
    private boolean watermarkEnabled;

    @NotNull
    private WebAssetCacheConfig webAssetCache;

    @Keep
    @Metadata
    public static final class AdQualityConfig {
        private boolean enabled;
        private int maxImageSize;
        private int maxRetries;
        private final int resizedPercentage;
        private int retryInterval;

        public AdQualityConfig() {
            this.enabled = true;
            this.maxRetries = 3;
            this.retryInterval = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
            this.maxImageSize = AdConfig.DEFAULT_AD_QUALITY_MAX_IMAGE_SIZE;
            this.resizedPercentage = 100;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final int getMaxImageSize() {
            return this.maxImageSize;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final int getResizedPercentage() {
            return this.resizedPercentage;
        }

        public final int getRetryInterval() {
            return this.retryInterval;
        }

        public final boolean isValid() {
            if (this.maxRetries >= 0) goto L5;
        L11:
            return false;
        L5:
            if (this.retryInterval < 0) goto L11;
            if (this.maxImageSize < 1) goto L11;
            if (this.resizedPercentage > 100) goto L11;
            return true;
        }

        @VisibleForTesting
        public final void setEnableAdQuality(boolean r1) {
            this.enabled = r1;
        }

        @VisibleForTesting
        public final void setMaxImageSize(int r1) {
            this.maxImageSize = r1;
        }
    }

    @Keep
    @Metadata
    public static final class AdReportConfig {
        private int cridls;
        private boolean enabled;

        public AdReportConfig() {
            this.enabled = true;
            this.cridls = 10;
        }

        public final int getCridls() {
            return this.cridls;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final void setCridls(int r1) {
            this.cridls = r1;
        }

        public final void setEnabled(boolean r1) {
            this.enabled = r1;
        }
    }

    @Keep
    @Metadata
    public static final class AssetCacheConfig {
        private long maxCacheSize;
        private int maxRetries;
        private int retryInterval;
        private long timeToLive;

        public AssetCacheConfig() {
            this.maxRetries = 3;
            this.retryInterval = 1;
            this.maxCacheSize = 104857600;
            this.timeToLive = CrashConfig.DEFAULT_EVENT_TTL_SEC;
        }

        public final long getMaxCacheSize() {
            return this.maxCacheSize;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final int getRetryInterval() {
            return this.retryInterval;
        }

        public final long getTimeToLive() {
            return this.timeToLive;
        }

        public final boolean isValid() {
            if (getRetryInterval() >= 0) goto L5;
        L11:
            return false;
        L5:
            if (getTimeToLive() < 0) goto L11;
            if (getMaxCacheSize() < 0) goto L11;
            if (getMaxRetries() < 0) goto L11;
            return true;
        }
    }

    @Keep
    @Metadata
    public static final class AudioConfig {
        private boolean isAudioEnabled;
        private int minDeviceVolume;
        private int minRefreshInterval;

        public AudioConfig() {
            this.isAudioEnabled = true;
            this.minDeviceVolume = 30;
            this.minRefreshInterval = 20;
        }

        public final int getMinDeviceVolume() {
            return this.minDeviceVolume;
        }

        public final int getMinRefreshInterval() {
            return this.minRefreshInterval;
        }

        public final boolean isAudioEnabled() {
            return this.isAudioEnabled;
        }

        public final boolean isValid() {
            if (this.minDeviceVolume > 0) goto L5;
        L7:
            return false;
        L5:
            if (this.minRefreshInterval <= 0) goto L7;
            return true;
        }

        @VisibleForTesting
        public final void setAudioEnabled(boolean r1) {
            this.isAudioEnabled = r1;
        }

        @VisibleForTesting
        public final void setMinDeviceVolume(int r1) {
            this.minDeviceVolume = r1;
        }

        @VisibleForTesting
        public final void setMinRefreshInterval(int r1) {
            this.minRefreshInterval = r1;
        }
    }

    @Keep
    @Metadata
    public static final class AudioViewabilityConfig {
        private int impressionMinPercentageViewed;
        private int impressionMinTimeViewed;
        private byte impressionType;

        public AudioViewabilityConfig() {
            this.impressionType = 1;
            this.impressionMinPercentageViewed = 90;
            this.impressionMinTimeViewed = AdError.SERVER_ERROR_CODE;
        }

        public final int getImpressionMinPercentageViewed() {
            return this.impressionMinPercentageViewed;
        }

        public final int getImpressionMinTimeViewed() {
            return this.impressionMinTimeViewed;
        }

        public final byte getImpressionType() {
            return this.impressionType;
        }

        public final void setImpressionMinPercentageViewed(int r1) {
            this.impressionMinPercentageViewed = r1;
        }

        public final void setImpressionMinTimeViewed(int r1) {
            this.impressionMinTimeViewed = r1;
        }

        public final void setImpressionType(byte r1) {
            this.impressionType = r1;
        }
    }

    @Keep
    @Metadata
    public static final class BannerImpressionTypeConfig {
        private byte impressionType;

        public BannerImpressionTypeConfig() {
        }

        public final byte getImpressionType() {
            return this.impressionType;
        }

        public final void setImpressionType(byte r1) {
            this.impressionType = r1;
        }
    }

    @Keep
    @Metadata
    public static final class BitRateConfig {
        private boolean bitrate_mandatory;
        private int headerTimeout;

        public BitRateConfig() {
            this.headerTimeout = AdError.SERVER_ERROR_CODE;
        }

        public final int getHeaderTimeout() {
            return this.headerTimeout;
        }

        public final boolean isBitRateMandatory() {
            return this.bitrate_mandatory;
        }
    }

    @Keep
    @Metadata
    public static final class CacheConfig {
        private long timeToLive;

        public CacheConfig() {
            this.timeToLive = 3300;
        }

        public final long getTimeToLive() {
            return this.timeToLive;
        }

        public final boolean isValid() {
            if (this.timeToLive < 0) goto L5;
            return true;
        L5:
            return false;
        }

        public final void setTimeToLive(long r1) {
            this.timeToLive = r1;
        }
    }

    @Keep
    @Metadata
    public static final class ContextualDataConfig {
        private int expiryTime;
        private int maxAdRecords;

        @NotNull
        private List<String> skipFields;

        public ContextualDataConfig() {
            this.maxAdRecords = 1;
            this.skipFields = AdConfig.Companion.b();
            this.expiryTime = 86400;
        }

        public final int getExpiryTime() {
            return this.expiryTime;
        }

        public final int getMaxAdRecords() {
            return this.maxAdRecords;
        }

        @NotNull
        public final List<String> getSkipFields() {
            return this.skipFields;
        }

        public final boolean isValid() {
            if (this.maxAdRecords >= 0) goto L5;
        L7:
            return false;
        L5:
            if (this.expiryTime < 0) goto L7;
            return true;
        }
    }

    @Keep
    @Metadata
    public static final class ImaiConfig {
        private int maxDbEvents;
        private int maxEventBatch;
        private int maxRetries;
        private long pingCacheExpiry;
        private int pingInterval;
        private int pingTimeout;

        public ImaiConfig() {
            this.maxRetries = 3;
            this.pingInterval = 60;
            this.pingTimeout = 120;
            this.maxDbEvents = 500;
            this.maxEventBatch = 10;
            this.pingCacheExpiry = 10800;
        }

        public final int getMaxDbEvents() {
            return this.maxDbEvents;
        }

        public final int getMaxEventBatch() {
            return this.maxEventBatch;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final long getPingCacheExpiry() {
            return this.pingCacheExpiry;
        }

        public final int getPingInterval() {
            return this.pingInterval;
        }

        public final int getPingTimeout() {
            return this.pingTimeout;
        }

        public final boolean isValid() {
            if (getMaxDbEvents() >= 0) goto L5;
        L15:
            return false;
        L5:
            if (getMaxEventBatch() < 0) goto L15;
            if (getMaxRetries() < 0) goto L15;
            if (getPingInterval() < 0) goto L15;
            if (getPingTimeout() <= 0) goto L15;
            if (getPingCacheExpiry() <= 0) goto L15;
            return true;
        }
    }

    @Keep
    @Metadata
    public static final class InterstitialImpressionTypeConfig {
        private byte impressionType;

        public InterstitialImpressionTypeConfig() {
            this.impressionType = 1;
        }

        public final byte getImpressionType() {
            return this.impressionType;
        }

        public final void setImpressionType(byte r1) {
            this.impressionType = r1;
        }
    }

    @Keep
    @Metadata
    public static final class MraidConfig {
        private long expiry;
        private int maxRetries;
        private int retryInterval;

        @NotNull
        private String url;

        public MraidConfig() {
            this.expiry = 432000;
            this.maxRetries = 3;
            this.retryInterval = 60;
            this.url = "https://supply.inmobicdn.net/sdk/sdk/1075/android/mraid.js";
        }

        public final long getExpiry() {
            return this.expiry;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final int getRetryInterval() {
            return this.retryInterval;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final boolean isValid() {
            if (getExpiry() >= 0) goto L5;
        L11:
            return false;
        L5:
            if (getRetryInterval() < 0) goto L11;
            if (getMaxRetries() < 0) goto L11;
            if (p4.a(this.url) == true) goto L11;
            return true;
        }
    }

    @Keep
    @Metadata
    public static final class OmidConfig {
        private long expiry;
        private int maxRetries;
        private boolean omidEnabled;

        @NotNull
        private String partnerKey;
        private int retryInterval;

        @NotNull
        private String url;
        private long webViewRetainTime;

        public OmidConfig() {
            this.expiry = 432000;
            this.maxRetries = 3;
            this.retryInterval = 60;
            this.partnerKey = "Inmobi";
            this.url = "https://supply.inmobicdn.net/javascript/1.3.37/omsdk-service.js";
            this.omidEnabled = true;
            this.webViewRetainTime = 1000;
        }

        public final long getExpiry() {
            return this.expiry;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final boolean getOmidEnabled() {
            return this.omidEnabled;
        }

        @NotNull
        public final String getPartnerKey() {
            return this.partnerKey;
        }

        public final int getRetryInterval() {
            return this.retryInterval;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public final long getWebViewRetainTime() {
            return this.webViewRetainTime;
        }

        public final boolean isOmidEnabled() {
            return this.omidEnabled;
        }

        public final boolean isValid() {
            if (getMaxRetries() >= 0) goto L5;
            return false;
        L5:
            if (getRetryInterval() < 0) goto L22;
            String r0 = getUrl();
            if (r0 == null) goto L15;
            String r1 = h.f1(r0).toString();
            if (r1 == null) goto L15;
            if (r2.a(r1) != true) goto L15;
            boolean r2 = true;
        L16:
            if (r2 == true) goto L18;
            return false;
        L18:
            if (TextUtils.isEmpty(getPartnerKey()) == true) goto L24;
            return true;
        L24:
            return false;
        L15:
            r2 = false;
            goto L16
        L22:
            return false;
        }

        public final void setOmidEnabled(boolean r1) {
            this.omidEnabled = r1;
        }
    }

    @Keep
    @Metadata
    public static final class RenderingConfig {
        private int audioNetworkLoadsLimit;
        private boolean autoRedirectionEnforcement;
        private int bannerNetworkLoadsLimit;
        private boolean enableDomStorage;
        private boolean enableImmersive;
        private boolean enablePubMuteControl;

        @NotNull
        private List<Integer> gestures;
        private int otherNetworkLoadsLimit;
        private boolean shouldRenderPopup;
        private long userTouchResetTime;

        @NotNull
        private String webviewBackground;

        public RenderingConfig() {
            this.webviewBackground = "#00000000";
            this.autoRedirectionEnforcement = true;
            this.userTouchResetTime = 4;
            this.bannerNetworkLoadsLimit = 50;
            this.audioNetworkLoadsLimit = 50;
            this.otherNetworkLoadsLimit = -1;
            this.gestures = r.r(new Integer[]{0, 1, 2, 3, 4, 5});
        }

        public final int getAudioNetworkLoadsLimit() {
            return this.audioNetworkLoadsLimit;
        }

        public final boolean getAutoRedirectionEnforcement() {
            return this.autoRedirectionEnforcement;
        }

        public final int getBannerNetworkLoadsLimit() {
            return this.bannerNetworkLoadsLimit;
        }

        public final boolean getEnableDomStorage() {
            return this.enableDomStorage;
        }

        public final boolean getEnableImmersive() {
            return this.enableImmersive;
        }

        public final boolean getEnablePubMuteControl() {
            return this.enablePubMuteControl;
        }

        public final int getOtherNetworkLoadsLimit() {
            return this.otherNetworkLoadsLimit;
        }

        @NotNull
        public final List<Integer> getSupportedGestures() {
            return this.gestures;
        }

        public final long getUserTouchResetTime() {
            return this.userTouchResetTime * ((long) 1000);
        }

        public final int getWebviewBackgroundColor() {
            return parseColor();
        L5:
            return Color.parseColor("#00000000");
        }

        public final boolean isValid() {
            String r0 = this.webviewBackground;
            if (r0 == null) goto L19;
            String r1 = h.f1(r0).toString();
            if (r1 != null) goto L8;
        L10:
            boolean r2 = false;
        L11:
            if (r2 == true) goto L19;
            if (getUserTouchResetTime() < 0) goto L19;
            if (getSupportedGestures().isEmpty() == true) goto L19;
            parseColor();     // Catch: IllegalArgumentException -> L20
            return true;
        L8:
            if (r1.length() != 0) goto L10;
            r2 = true;
        L19:
            return false;
        }

        public final int parseColor() throws IllegalArgumentException {
            return Color.parseColor(this.webviewBackground);
        }

        public final boolean shouldRenderPopup() {
            return this.shouldRenderPopup;
        }
    }

    @Keep
    @Metadata
    public static final class VastVideoConfig {

        @NotNull
        private List<String> allowedContentType;

        @NotNull
        private BitRateConfig bitRate;
        private int maxWrapperLimit;
        private long optimalVastVideoSize;
        private long vastMaxAssetSize;

        public VastVideoConfig() {
            this.maxWrapperLimit = 3;
            this.optimalVastVideoSize = 3145728;
            this.vastMaxAssetSize = 31457280;
            this.bitRate = new BitRateConfig();
            this.allowedContentType = r.r(new String[]{"video/mp4", "video/3gp", "video/3gpp", "video/webm", "image/jpeg", "image/jpg", "image/gif", "image/png"});
        }

        @NotNull
        public final List<String> getAllowedContentType() {
            return this.allowedContentType;
        }

        @NotNull
        public final BitRateConfig getBitRate() {
            return this.bitRate;
        }

        public final int getMaxWrapperLimit() {
            return this.maxWrapperLimit;
        }

        public final long getOptimalVastVideoSize() {
            return this.optimalVastVideoSize;
        }

        public final long getVastMaxAssetSize() {
            return this.vastMaxAssetSize;
        }

        public final boolean isValid() {
            if (getOptimalVastVideoSize() <= 31457280) goto L5;
        L13:
            return false;
        L5:
            if (getOptimalVastVideoSize() <= 0) goto L13;
            if (getMaxWrapperLimit() < 0) goto L13;
            if (getVastMaxAssetSize() <= 0) goto L13;
            if (getVastMaxAssetSize() > 31457280) goto L13;
            return true;
        }
    }

    @Keep
    @Metadata
    public static final class VideoViewabilityConfig {
        private int impressionMinPercentageViewed;
        private int impressionMinTimeViewed;
        private int videoMinPercentagePlay;

        public VideoViewabilityConfig() {
            this.impressionMinPercentageViewed = 50;
            this.impressionMinTimeViewed = AdError.SERVER_ERROR_CODE;
            this.videoMinPercentagePlay = 50;
        }

        public final int getImpressionMinPercentageViewed() {
            return this.impressionMinPercentageViewed;
        }

        public final int getImpressionMinTimeViewed() {
            return this.impressionMinTimeViewed;
        }

        public final int getVideoMinPercentagePlay() {
            return this.videoMinPercentagePlay;
        }

        public final void setImpressionMinPercentageViewed(int r1) {
            this.impressionMinPercentageViewed = r1;
        }

        public final void setImpressionMinTimeViewed(int r1) {
            this.impressionMinTimeViewed = r1;
        }

        public final void setVideoMinPercentagePlay(int r1) {
            this.videoMinPercentagePlay = r1;
        }
    }

    @Keep
    @Metadata
    public static final class ViewabilityConfig {

        @NotNull
        private AudioViewabilityConfig audio;

        @NotNull
        private BannerImpressionTypeConfig banner;
        private int displayMinPercentageAnimate;
        private int impressionMinPercentageViewed;
        private int impressionMinTimeViewed;
        private int impressionPollIntervalMillis;

        /* JADX INFO: renamed from: int, reason: not valid java name */
        @NotNull
        private InterstitialImpressionTypeConfig f0int;

        @NotNull
        private OmidConfig omidConfig;

        @NotNull
        private VideoViewabilityConfig video;
        private int visibilityThrottleMillis;

        @NotNull
        private WebViewabilityConfig web;

        public ViewabilityConfig() {
            this.impressionMinPercentageViewed = 50;
            this.impressionMinTimeViewed = 1000;
            this.visibilityThrottleMillis = 100;
            this.impressionPollIntervalMillis = 250;
            this.displayMinPercentageAnimate = 67;
            this.video = new VideoViewabilityConfig();
            this.audio = new AudioViewabilityConfig();
            this.web = new WebViewabilityConfig();
            this.omidConfig = new OmidConfig();
            this.banner = new BannerImpressionTypeConfig();
            this.f0int = new InterstitialImpressionTypeConfig();
        }

        public final int getAudioImpressionMinPercentageViewed() {
            return this.audio.getImpressionMinPercentageViewed();
        }

        public final int getAudioImpressionMinTimeViewed() {
            return this.audio.getImpressionMinTimeViewed();
        }

        public final byte getAudioImpressionType() {
            return this.audio.getImpressionType();
        }

        public final byte getBannerImpressionType() {
            return this.banner.getImpressionType();
        }

        public final int getDisplayMinPercentageAnimate() {
            return this.displayMinPercentageAnimate;
        }

        public final int getImpressionMinPercentageViewed() {
            return this.impressionMinPercentageViewed;
        }

        public final int getImpressionMinTimeViewed() {
            return this.impressionMinTimeViewed;
        }

        public final int getImpressionPollIntervalMillis() {
            return this.impressionPollIntervalMillis;
        }

        public final byte getInterstitialImpressionType() {
            return this.f0int.getImpressionType();
        }

        @NotNull
        public final OmidConfig getOmidConfig() {
            return this.omidConfig;
        }

        public final int getVideoImpressionMinPercentageViewed() {
            return this.video.getImpressionMinPercentageViewed();
        }

        public final int getVideoImpressionMinTimeViewed() {
            return this.video.getImpressionMinTimeViewed();
        }

        public final int getVideoMinPercentagePlay() {
            return this.video.getVideoMinPercentagePlay();
        }

        public final int getVisibilityThrottleMillis() {
            return this.visibilityThrottleMillis;
        }

        public final int getWebImpressionMinPercentageViewed() {
            return this.web.getImpressionMinPercentageViewed();
        }

        public final int getWebImpressionMinTimeViewed() {
            return this.web.getImpressionMinTimeViewed();
        }

        public final int getWebVisibilityThrottleMillis() {
            return this.web.getImpressionPollIntervalMillis();
        }

        public final boolean isValid() {
            if (getImpressionMinPercentageViewed() > 0) goto L5;
        L41:
            return false;
        L5:
            if (getImpressionMinPercentageViewed() > 100) goto L41;
            if (getImpressionMinTimeViewed() < 0) goto L41;
            if (getDisplayMinPercentageAnimate() <= 0) goto L41;
            if (getDisplayMinPercentageAnimate() > 100) goto L41;
            if (getVideoImpressionMinPercentageViewed() <= 0) goto L41;
            if (getVideoImpressionMinPercentageViewed() > 100) goto L41;
            if (getWebImpressionMinPercentageViewed() <= 0) goto L41;
            if (getWebImpressionMinPercentageViewed() > 100) goto L41;
            if (getWebVisibilityThrottleMillis() <= 0) goto L41;
            if (getWebImpressionMinTimeViewed() < 0) goto L41;
            if (getVideoImpressionMinTimeViewed() < 0) goto L41;
            if (getVideoMinPercentagePlay() <= 0) goto L41;
            if (getVideoMinPercentagePlay() > 100) goto L41;
            if (getVisibilityThrottleMillis() < 50) goto L41;
            if ((getVisibilityThrottleMillis() * 5) > getImpressionMinTimeViewed()) goto L41;
            if (getImpressionPollIntervalMillis() < 50) goto L41;
            if ((getImpressionPollIntervalMillis() * 4) > getImpressionMinTimeViewed()) goto L41;
            if (this.omidConfig.isValid() == false) goto L41;
            return true;
        }

        public final void setOmidConfig(@NotNull OmidConfig r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.omidConfig = r2;
        }

        public final void setVideoImpressionMinTimeViewed(int r2) {
            this.video.setImpressionMinTimeViewed(r2);
        }
    }

    @Keep
    @Metadata
    public static final class WebAssetCacheConfig {

        @NotNull
        public static final a Companion = null;
        private static final int DEFAULT_CACHE_SIZE_MB = 15;
        private static final int DEFAULT_CACHE_SIZE_TO_DISK_SPACE_PERCENT = 10;
        private static final int DEFAULT_MAX_RETRIES = 1;
        private static final int DEFAULT_MIN_AVAILABLE_DISK_SPACE = 50;
        private static final int DEFAULT_TIMEOUT_MS = 5000;
        private final int cacheSize;
        private final int cacheSizeToDiskSpaceMaxPercent;
        private final int maxRetries;
        private final int minAvailableDiskSpace;
        private final int timeout;

        public static final class a {
            public a() {
            }
        }

        static {
            Companion = new a();
        }

        public WebAssetCacheConfig() {
            this(0, 0, 0, 0, 0, 31, null);
        }

        public WebAssetCacheConfig(int r1, int r2, int r3, int r4, int r5) {
            this.cacheSize = r1;
            this.timeout = r2;
            this.maxRetries = r3;
            this.minAvailableDiskSpace = r4;
            this.cacheSizeToDiskSpaceMaxPercent = r5;
        }

        public /* synthetic */ WebAssetCacheConfig(int r4, int r5, int r6, int r7, int r8, int r9, DefaultConstructorMarker r10) {
            if ((r9 & 1) == 0) goto L6;
            r4 = 15;
        L6:
            if ((r9 & 2) == 0) goto L8;
            int r11 = 5000;
        L10:
            if ((r9 & 4) == 0) goto L12;
            int r0 = 1;
        L14:
            if ((r9 & 8) == 0) goto L16;
            int r1 = 50;
        L18:
            if ((r9 & 16) == 0) goto L20;
            int r2 = 10;
        L21:
            this(r4, r11, r0, r1, r2);
            return;
        L20:
            r2 = r8;
            goto L21
        L16:
            r1 = r7;
            goto L18
        L12:
            r0 = r6;
            goto L14
        L8:
            r11 = r5;
            goto L10
        }

        public static /* synthetic */ WebAssetCacheConfig copy$default(WebAssetCacheConfig r3, int r4, int r5, int r6, int r7, int r8, int r9, Object r10) {
            if ((r9 & 1) == 0) goto L6;
            r4 = r3.cacheSize;
        L6:
            if ((r9 & 2) == 0) goto L8;
            r5 = r3.timeout;
        L8:
            int r11 = r5;
            if ((r9 & 4) == 0) goto L11;
            r6 = r3.maxRetries;
        L11:
            int r0 = r6;
            if ((r9 & 8) == 0) goto L14;
            r7 = r3.minAvailableDiskSpace;
        L14:
            int r1 = r7;
            if ((r9 & 16) == 0) goto L17;
            r8 = r3.cacheSizeToDiskSpaceMaxPercent;
        L17:
            int r12 = r4;
            return r3.copy(r12, r11, r0, r1, r8);
        }

        public final int component1() {
            return this.cacheSize;
        }

        public final int component2() {
            return this.timeout;
        }

        public final int component3() {
            return this.maxRetries;
        }

        public final int component4() {
            return this.minAvailableDiskSpace;
        }

        public final int component5() {
            return this.cacheSizeToDiskSpaceMaxPercent;
        }

        @NotNull
        public final WebAssetCacheConfig copy(int r8, int r9, int r10, int r11, int r12) {
            return new WebAssetCacheConfig(r8, r9, r10, r11, r12);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof WebAssetCacheConfig) == true) goto L8;
            return false;
        L8:
            WebAssetCacheConfig r6 = (WebAssetCacheConfig) r5;
            if (this.cacheSize == r6.cacheSize) goto L12;
            return false;
        L12:
            if (this.timeout == r6.timeout) goto L15;
            return false;
        L15:
            if (this.maxRetries == r6.maxRetries) goto L18;
            return false;
        L18:
            if (this.minAvailableDiskSpace == r6.minAvailableDiskSpace) goto L21;
            return false;
        L21:
            if (this.cacheSizeToDiskSpaceMaxPercent == r6.cacheSizeToDiskSpaceMaxPercent) goto L23;
            return false;
        L23:
            return true;
        }

        public final int getCacheSize() {
            return this.cacheSize;
        }

        public final int getCacheSizeToDiskSpaceMaxPercent() {
            return this.cacheSizeToDiskSpaceMaxPercent;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final int getMinAvailableDiskSpace() {
            return this.minAvailableDiskSpace;
        }

        public final int getTimeout() {
            return this.timeout;
        }

        public int hashCode() {
            return (((((((this.cacheSize * 31) + this.timeout) * 31) + this.maxRetries) * 31) + this.minAvailableDiskSpace) * 31) + this.cacheSizeToDiskSpaceMaxPercent;
        }

        @NotNull
        public String toString() {
            return "WebAssetCacheConfig(cacheSize=" + this.cacheSize + ", timeout=" + this.timeout + ", maxRetries=" + this.maxRetries + ", minAvailableDiskSpace=" + this.minAvailableDiskSpace + ", cacheSizeToDiskSpaceMaxPercent=" + this.cacheSizeToDiskSpaceMaxPercent + ')';
        }
    }

    @Keep
    @Metadata
    public static final class WebViewabilityConfig {
        private int impressionMinPercentageViewed;
        private int impressionMinTimeViewed;
        private int impressionPollIntervalMillis;

        public WebViewabilityConfig() {
            this.impressionMinPercentageViewed = 50;
            this.impressionMinTimeViewed = 1000;
            this.impressionPollIntervalMillis = 1000;
        }

        public final int getImpressionMinPercentageViewed() {
            return this.impressionMinPercentageViewed;
        }

        public final int getImpressionMinTimeViewed() {
            return this.impressionMinTimeViewed;
        }

        public final int getImpressionPollIntervalMillis() {
            return this.impressionPollIntervalMillis;
        }

        public final void setImpressionMinPercentageViewed(int r1) {
            this.impressionMinPercentageViewed = r1;
        }

        public final void setImpressionMinTimeViewed(int r1) {
            this.impressionMinTimeViewed = r1;
        }

        public final void setImpressionPollIntervalMillis(int r1) {
            this.impressionPollIntervalMillis = r1;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: com.inmobi.commons.core.configs.AdConfig$a$a, reason: collision with other inner class name */
        public static final class C0557a implements Constructor<Map<String, ? extends CacheConfig>> {
            public C0557a() {
            }

            @Override // com.inmobi.commons.utils.json.Constructor
            public Map<String, ? extends CacheConfig> construct() {
                return new LinkedHashMap();
            }
        }

        public static final class b implements Constructor<List<? extends String>> {
            public b() {
            }

            @Override // com.inmobi.commons.utils.json.Constructor
            public List<? extends String> construct() {
                return new ArrayList();
            }
        }

        public static final class c implements Constructor<List<? extends Integer>> {
            public c() {
            }

            @Override // com.inmobi.commons.utils.json.Constructor
            public List<? extends Integer> construct() {
                return new ArrayList();
            }
        }

        public static final class d implements Constructor<List<? extends String>> {
            public d() {
            }

            @Override // com.inmobi.commons.utils.json.Constructor
            public List<? extends String> construct() {
                return new ArrayList();
            }
        }

        public a() {
        }

        @NonNull
        @NotNull
        public final m6<AdConfig> a() {
            return new m6().a(new kc("cache", AdConfig.class), new v7(new C0557a(), CacheConfig.class)).a(new kc(AdConfig.ALLOWED_CONTENT_TYPE, VastVideoConfig.class), new d7(new b(), String.class)).a(new kc(AdConfig.GESTURE_LIST, RenderingConfig.class), new d7(new c(), Integer.TYPE)).a(new kc(AdConfig.SKIP_FIELDS, ContextualDataConfig.class), new d7(new d(), String.class));
        }

        @NotNull
        public final List<String> b() {
            return AdConfig.access$getDEFAULT_CONTEXTUAL_DATA_SKIP_FIELDS$cp();
        }
    }

    static {
        Companion = new a();
        DEFAULT_CONTEXTUAL_DATA_SKIP_FIELDS = r.m();
    }

    public AdConfig(@Nullable String r10) {
        super(r10);
        this.maxPoolSize = 10;
        this.url = DEFAULT_AD_SERVER_URL;
        this.minimumRefreshInterval = 20;
        this.defaultRefreshInterval = 60;
        this.watermarkEnabled = true;
        this.timeouts = TimeoutConfigurations.Companion.a();
        this.imai = new ImaiConfig();
        this.rendering = new RenderingConfig();
        this.mraid = new MraidConfig();
        this.viewability = new ViewabilityConfig();
        this.vastVideo = new VastVideoConfig();
        this.assetCache = new AssetCacheConfig();
        this.contextualData = new ContextualDataConfig();
        this.adQuality = new AdQualityConfig();
        this.adReport = new AdReportConfig();
        this.audio = new AudioConfig();
        this.webAssetCache = new WebAssetCacheConfig(0, 0, 0, 0, 0, 31, null);
        this.cache = j0.m(new Pair[]{o.a("base", new CacheConfig()), o.a("banner", new CacheConfig()), o.a("audio", new CacheConfig()), o.a("int", new CacheConfig()), o.a("native", new CacheConfig())});
    }

    public static final /* synthetic */ List access$getDEFAULT_CONTEXTUAL_DATA_SKIP_FIELDS$cp() {
        return DEFAULT_CONTEXTUAL_DATA_SKIP_FIELDS;
    }

    @NotNull
    public final AdQualityConfig getAdQuality() {
        return this.adQuality;
    }

    @NotNull
    public final AdReportConfig getAdReport() {
        return this.adReport;
    }

    @Nullable
    public final i0 getAdReqDeprecateChecker() {
        if (this.adReqDeprecateChecker != null) goto L16;
        String r0 = this.deprecate;
        i0 r1 = null;
        if (r0 != null) goto L8;
    L14:
        this.adReqDeprecateChecker = r1;
        goto L16
    L8:
        if (r2.a(r0) == true) goto L11;
        r0 = null;
    L11:
        if (r0 == null) goto L14;
        r1 = new i0(r0);
    L16:
        return this.adReqDeprecateChecker;
    }

    public final boolean getApplyGzipReq() {
        return this.applyGzipReq;
    }

    @NotNull
    public final AssetCacheConfig getAssetCacheConfig() {
        return this.assetCache;
    }

    @NotNull
    public final AudioConfig getAudio() {
        return this.audio;
    }

    @NotNull
    public final CacheConfig getCacheConfig(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "adType");
        CacheConfig r3 = this.cache.get(r2);
        if (r3 != null) goto L8;
        CacheConfig r4 = this.cache.get("base");
        if (r4 == null) goto L7;
        return r4;
    L7:
        return new CacheConfig();
    L8:
        return r3;
    }

    @NotNull
    public final ContextualDataConfig getContextualData() {
        return this.contextualData;
    }

    public final int getDefaultRefreshInterval() {
        return this.defaultRefreshInterval;
    }

    @NotNull
    public final ImaiConfig getImaiConfig() {
        return this.imai;
    }

    public final int getMaxPoolSize() {
        return this.maxPoolSize;
    }

    public final int getMinimumRefreshInterval() {
        return this.minimumRefreshInterval;
    }

    @NotNull
    public final MraidConfig getMraidConfig() {
        return this.mraid;
    }

    @NotNull
    public final RenderingConfig getRendering() {
        return this.rendering;
    }

    public final boolean getSkipNetCheckHB() {
        return this.skipNetCheckHB;
    }

    @NotNull
    public final TimeoutConfigurations getTimeouts() {
        return this.timeouts;
    }

    @Override // com.inmobi.commons.core.configs.Config
    @NotNull
    public String getType() {
        return "ads";
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final VastVideoConfig getVastVideo() {
        return this.vastVideo;
    }

    @NotNull
    public final ViewabilityConfig getViewability() {
        return this.viewability;
    }

    public final boolean getWatermarkEnabled() {
        return this.watermarkEnabled;
    }

    @NotNull
    public final WebAssetCacheConfig getWebAssetCache() {
        return this.webAssetCache;
    }

    public final boolean isCCTEnabled() {
        return this.cctEnabled;
    }

    @Override // com.inmobi.commons.core.configs.Config
    public boolean isValid() {
        if (this.maxPoolSize > 0) goto L5;
        return false;
    L5:
        if (p4.a(this.url) == true) goto L57;
        int r0 = this.minimumRefreshInterval;
        if (r0 < 0) goto L47;
        int r2 = this.defaultRefreshInterval;
        if (r2 < 0) goto L48;
        if (r0 > r2) goto L58;
        Iterator<Map.Entry<String, CacheConfig>> r1 = this.cache.entrySet().iterator();
    L15:
        if (r1.hasNext() == false) goto L19;
        if (r1.next().getValue().isValid() == true) goto L15;
        return false;
    L19:
        this.timeouts.a0();
        if (this.contextualData.isValid() == true) goto L23;
        return false;
    L23:
        if (this.adQuality.isValid() == true) goto L26;
        return false;
    L26:
        if (this.imai.isValid() == true) goto L28;
        return false;
    L28:
        if (this.mraid.isValid() == true) goto L30;
        return false;
    L30:
        if (this.timeouts.Z() == true) goto L32;
        return false;
    L32:
        if (this.rendering.isValid() == true) goto L34;
        return false;
    L34:
        if (this.vastVideo.isValid() == true) goto L36;
        return false;
    L36:
        if (this.assetCache.isValid() == true) goto L38;
        return false;
    L38:
        if (this.viewability.isValid() == true) goto L40;
        return false;
    L40:
        if (this.audio.isValid() == false) goto L56;
        return true;
    L56:
        return false;
    L58:
        return false;
    L48:
        return false;
    L47:
        return false;
    L57:
        return false;
    }

    public final void setAdQuality(@NotNull AdQualityConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.adQuality = r2;
    }

    public final void setAdReport(@NotNull AdReportConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.adReport = r2;
    }

    public final void setAdReqDeprecateChecker(@Nullable i0 r1) {
        this.adReqDeprecateChecker = r1;
    }

    public final void setApplyGzipReq(boolean r1) {
        this.applyGzipReq = r1;
    }

    public final void setAudio(@NotNull AudioConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.audio = r2;
    }

    public final void setContextualData(@NotNull ContextualDataConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.contextualData = r2;
    }

    public final void setDefaultRefreshInterval(int r1) {
        this.defaultRefreshInterval = r1;
    }

    public final void setMinimumRefreshInterval(int r1) {
        this.minimumRefreshInterval = r1;
    }

    public final void setRendering(@NotNull RenderingConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.rendering = r2;
    }

    public final void setSkipNetCheckHB(boolean r1) {
        this.skipNetCheckHB = r1;
    }

    public final void setTimeouts(@NotNull TimeoutConfigurations r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.timeouts = r2;
    }

    public final void setUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.url = r2;
    }

    public final void setVastVideo(@NotNull VastVideoConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.vastVideo = r2;
    }

    public final void setViewability(@NotNull ViewabilityConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.viewability = r2;
    }

    public final void setWebAssetCache(@NotNull WebAssetCacheConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.webAssetCache = r2;
    }

    @Override // com.inmobi.commons.core.configs.Config
    @NotNull
    public JSONObject toJson() {
        JSONObject r0 = Companion.a().a(this);
        if (r0 != null) goto L6;
        Intrinsics.checkNotNullExpressionValue("AdConfig", "TAG");
        return new JSONObject();
    L6:
        return r0;
    }
}
