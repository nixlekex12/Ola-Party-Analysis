package com.tradplus.ads.common.event;

import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.common.Preconditions;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseEvent {
    private final String mAdCreativeId;
    private final Double mAdHeightPx;
    private final String mAdNetworkType;
    private final String mAdType;
    private final String mAdUnitId;
    private final Double mAdWidthPx;
    private final Category mCategory;
    private final String mDspCreativeId;
    private final Double mGeoAccuracy;
    private final Double mGeoLat;
    private final Double mGeoLon;
    private final String mIsoCountryCode;
    private final Name mName;
    private final Double mPerformanceDurationMs;
    private final String mRequestId;
    private final Integer mRequestRetries;
    private final Integer mRequestStatusCode;
    private final String mRequestUri;
    private final double mSamplingRate;
    private final ScribeCategory mScribeCategory;
    private final SdkProduct mSdkProduct;
    private final long mTimestampUtcMs;
    private TPDataManager tpDataManager;

    public static final enum AppPlatform extends Enum<AppPlatform> {
        private static final /* synthetic */ AppPlatform[] $VALUES = null;
        public static final AppPlatform ANDROID = null;
        public static final AppPlatform IOS = null;
        public static final AppPlatform MOBILE_WEB = null;
        public static final AppPlatform NONE = null;
        private final int mType;

        private static /* synthetic */ AppPlatform[] $values() {
            return new AppPlatform[]{NONE, IOS, ANDROID, MOBILE_WEB};
        }

        static {
            NONE = new AppPlatform("NONE", 0, 0);
            IOS = new AppPlatform("IOS", 1, 1);
            ANDROID = new AppPlatform("ANDROID", 2, 2);
            MOBILE_WEB = new AppPlatform("MOBILE_WEB", 3, 3);
            $VALUES = $values();
        }

        private AppPlatform(String r1, int r2, int r3) {
            super(r1, r2);
            this.mType = r3;
        }

        public static AppPlatform valueOf(String r1) {
            return (AppPlatform) Enum.valueOf(AppPlatform.class, r1);
        }

        public static AppPlatform[] values() {
            return (AppPlatform[]) $VALUES.clone();
        }

        public int getType() {
            return this.mType;
        }
    }

    public static abstract class Builder {
        private String mAdCreativeId;
        private Double mAdHeightPx;
        private String mAdNetworkType;
        private String mAdType;
        private String mAdUnitId;
        private Double mAdWidthPx;
        private Category mCategory;
        private String mDspCreativeId;
        private Double mGeoAccuracy;
        private Double mGeoLat;
        private Double mGeoLon;
        private Name mName;
        private Double mPerformanceDurationMs;
        private String mRequestId;
        private Integer mRequestRetries;
        private Integer mRequestStatusCode;
        private String mRequestUri;
        private double mSamplingRate;
        private ScribeCategory mScribeCategory;
        private SdkProduct mSdkProduct;

        public Builder(ScribeCategory r4, Name r5, Category r6, double r7) {
            Preconditions.checkNotNull(r4);
            Preconditions.checkNotNull(r5);
            Preconditions.checkNotNull(r6);
            if (r7 >= 0.0d) goto L5;
        L7:
            boolean r0 = false;
        L8:
            Preconditions.checkArgument(r0);
            this.mScribeCategory = r4;
            this.mName = r5;
            this.mCategory = r6;
            this.mSamplingRate = r7;
            return;
        L5:
            if (r7 > 1.0d) goto L7;
            r0 = true;
            goto L8
        }

        static /* synthetic */ ScribeCategory access$000(Builder r0) {
            return r0.mScribeCategory;
        }

        static /* synthetic */ Name access$100(Builder r0) {
            return r0.mName;
        }

        static /* synthetic */ String access$1000(Builder r0) {
            return r0.mDspCreativeId;
        }

        static /* synthetic */ Double access$1100(Builder r0) {
            return r0.mGeoLat;
        }

        static /* synthetic */ Double access$1200(Builder r0) {
            return r0.mGeoLon;
        }

        static /* synthetic */ Double access$1300(Builder r0) {
            return r0.mGeoAccuracy;
        }

        static /* synthetic */ Double access$1400(Builder r0) {
            return r0.mPerformanceDurationMs;
        }

        static /* synthetic */ String access$1500(Builder r0) {
            return r0.mRequestId;
        }

        static /* synthetic */ Integer access$1600(Builder r0) {
            return r0.mRequestStatusCode;
        }

        static /* synthetic */ String access$1700(Builder r0) {
            return r0.mRequestUri;
        }

        static /* synthetic */ Integer access$1800(Builder r0) {
            return r0.mRequestRetries;
        }

        static /* synthetic */ double access$1900(Builder r2) {
            return r2.mSamplingRate;
        }

        static /* synthetic */ Category access$200(Builder r0) {
            return r0.mCategory;
        }

        static /* synthetic */ SdkProduct access$300(Builder r0) {
            return r0.mSdkProduct;
        }

        static /* synthetic */ String access$400(Builder r0) {
            return r0.mAdUnitId;
        }

        static /* synthetic */ String access$500(Builder r0) {
            return r0.mAdCreativeId;
        }

        static /* synthetic */ String access$600(Builder r0) {
            return r0.mAdType;
        }

        static /* synthetic */ String access$700(Builder r0) {
            return r0.mAdNetworkType;
        }

        static /* synthetic */ Double access$800(Builder r0) {
            return r0.mAdWidthPx;
        }

        static /* synthetic */ Double access$900(Builder r0) {
            return r0.mAdHeightPx;
        }

        public abstract BaseEvent build();

        public Builder withAdCreativeId(String r1) {
            this.mAdCreativeId = r1;
            return this;
        }

        public Builder withAdHeightPx(Double r1) {
            this.mAdHeightPx = r1;
            return this;
        }

        public Builder withAdNetworkType(String r1) {
            this.mAdNetworkType = r1;
            return this;
        }

        public Builder withAdType(String r1) {
            this.mAdType = r1;
            return this;
        }

        public Builder withAdUnitId(String r1) {
            this.mAdUnitId = r1;
            return this;
        }

        public Builder withAdWidthPx(Double r1) {
            this.mAdWidthPx = r1;
            return this;
        }

        public Builder withDspCreativeId(String r1) {
            this.mDspCreativeId = r1;
            return this;
        }

        public Builder withGeoAccuracy(Double r1) {
            this.mGeoAccuracy = r1;
            return this;
        }

        public Builder withGeoLat(Double r1) {
            this.mGeoLat = r1;
            return this;
        }

        public Builder withGeoLon(Double r1) {
            this.mGeoLon = r1;
            return this;
        }

        public Builder withPerformanceDurationMs(Double r1) {
            this.mPerformanceDurationMs = r1;
            return this;
        }

        public Builder withRequestId(String r1) {
            this.mRequestId = r1;
            return this;
        }

        public Builder withRequestRetries(Integer r1) {
            this.mRequestRetries = r1;
            return this;
        }

        public Builder withRequestStatusCode(Integer r1) {
            this.mRequestStatusCode = r1;
            return this;
        }

        public Builder withRequestUri(String r1) {
            this.mRequestUri = r1;
            return this;
        }

        public Builder withSdkProduct(SdkProduct r1) {
            this.mSdkProduct = r1;
            return this;
        }
    }

    public static final enum Category extends Enum<Category> {
        private static final /* synthetic */ Category[] $VALUES = null;
        public static final Category AD_INTERACTIONS = null;
        public static final Category NATIVE_VIDEO = null;
        public static final Category REQUESTS = null;
        private final String mCategory;

        private static /* synthetic */ Category[] $values() {
            return new Category[]{REQUESTS, NATIVE_VIDEO, AD_INTERACTIONS};
        }

        static {
            REQUESTS = new Category("REQUESTS", 0, "requests");
            NATIVE_VIDEO = new Category("NATIVE_VIDEO", 1, "native_video");
            AD_INTERACTIONS = new Category("AD_INTERACTIONS", 2, "ad_interactions");
            $VALUES = $values();
        }

        private Category(String r1, int r2, String r3) {
            super(r1, r2);
            this.mCategory = r3;
        }

        public static Category valueOf(String r1) {
            return (Category) Enum.valueOf(Category.class, r1);
        }

        public static Category[] values() {
            return (Category[]) $VALUES.clone();
        }

        public String getCategory() {
            return this.mCategory;
        }
    }

    public static final enum Name extends Enum<Name> {
        private static final /* synthetic */ Name[] $VALUES = null;
        public static final Name AD_DWELL_TIME = null;
        public static final Name AD_REQUEST = null;
        public static final Name CLICK_REQUEST = null;
        public static final Name DOWNLOAD_BUFFERING = null;
        public static final Name DOWNLOAD_FINISHED = null;
        public static final Name DOWNLOAD_START = null;
        public static final Name DOWNLOAD_VIDEO_READY = null;
        public static final Name ERROR_DURING_PLAYBACK = null;
        public static final Name ERROR_FAILED_TO_PLAY = null;
        public static final Name IMPRESSION_REQUEST = null;
        public static final Name REQ_REQUEST = null;
        public static final Name VIDEOFIN_REQUEST = null;
        private final String mName;

        private static /* synthetic */ Name[] $values() {
            return new Name[]{AD_REQUEST, REQ_REQUEST, IMPRESSION_REQUEST, CLICK_REQUEST, VIDEOFIN_REQUEST, DOWNLOAD_START, DOWNLOAD_VIDEO_READY, DOWNLOAD_BUFFERING, DOWNLOAD_FINISHED, ERROR_DURING_PLAYBACK, ERROR_FAILED_TO_PLAY, AD_DWELL_TIME};
        }

        static {
            AD_REQUEST = new Name("AD_REQUEST", 0, "ad_request");
            REQ_REQUEST = new Name("REQ_REQUEST", 1, "req_request");
            IMPRESSION_REQUEST = new Name("IMPRESSION_REQUEST", 2, "impression_request");
            CLICK_REQUEST = new Name("CLICK_REQUEST", 3, "click_request");
            VIDEOFIN_REQUEST = new Name("VIDEOFIN_REQUEST", 4, "videoFin_request");
            DOWNLOAD_START = new Name("DOWNLOAD_START", 5, "download_start");
            DOWNLOAD_VIDEO_READY = new Name("DOWNLOAD_VIDEO_READY", 6, "download_video_ready");
            DOWNLOAD_BUFFERING = new Name("DOWNLOAD_BUFFERING", 7, "download_video_buffering");
            DOWNLOAD_FINISHED = new Name("DOWNLOAD_FINISHED", 8, "download_finished");
            ERROR_DURING_PLAYBACK = new Name("ERROR_DURING_PLAYBACK", 9, "error_during_playback");
            ERROR_FAILED_TO_PLAY = new Name("ERROR_FAILED_TO_PLAY", 10, "error_failed_to_play");
            AD_DWELL_TIME = new Name("AD_DWELL_TIME", 11, "clickthrough_dwell_time");
            $VALUES = $values();
        }

        private Name(String r1, int r2, String r3) {
            super(r1, r2);
            this.mName = r3;
        }

        public static Name valueOf(String r1) {
            return (Name) Enum.valueOf(Name.class, r1);
        }

        public static Name[] values() {
            return (Name[]) $VALUES.clone();
        }

        public String getName() {
            return this.mName;
        }
    }

    public static final enum SamplingRate extends Enum<SamplingRate> {
        private static final /* synthetic */ SamplingRate[] $VALUES = null;
        public static final SamplingRate AD_INTERACTIONS = null;
        public static final SamplingRate AD_REQUEST = null;
        public static final SamplingRate NATIVE_VIDEO = null;
        private final double mSamplingRate;

        private static /* synthetic */ SamplingRate[] $values() {
            return new SamplingRate[]{AD_REQUEST, NATIVE_VIDEO, AD_INTERACTIONS};
        }

        static {
            AD_REQUEST = new SamplingRate("AD_REQUEST", 0, 0.1d);
            NATIVE_VIDEO = new SamplingRate("NATIVE_VIDEO", 1, 0.1d);
            AD_INTERACTIONS = new SamplingRate("AD_INTERACTIONS", 2, 0.1d);
            $VALUES = $values();
        }

        private SamplingRate(String r1, int r2, double r3) {
            super(r1, r2);
            this.mSamplingRate = r3;
        }

        public static SamplingRate valueOf(String r1) {
            return (SamplingRate) Enum.valueOf(SamplingRate.class, r1);
        }

        public static SamplingRate[] values() {
            return (SamplingRate[]) $VALUES.clone();
        }

        public double getSamplingRate() {
            return this.mSamplingRate;
        }
    }

    public static final enum ScribeCategory extends Enum<ScribeCategory> {
        private static final /* synthetic */ ScribeCategory[] $VALUES = null;
        public static final ScribeCategory EXCHANGE_CLIENT_ERROR = null;
        public static final ScribeCategory EXCHANGE_CLIENT_EVENT = null;
        private final String mScribeCategory;

        private static /* synthetic */ ScribeCategory[] $values() {
            return new ScribeCategory[]{EXCHANGE_CLIENT_EVENT, EXCHANGE_CLIENT_ERROR};
        }

        static {
            EXCHANGE_CLIENT_EVENT = new ScribeCategory("EXCHANGE_CLIENT_EVENT", 0, "exchange_client_event");
            EXCHANGE_CLIENT_ERROR = new ScribeCategory("EXCHANGE_CLIENT_ERROR", 1, "exchange_client_error");
            $VALUES = $values();
        }

        private ScribeCategory(String r1, int r2, String r3) {
            super(r1, r2);
            this.mScribeCategory = r3;
        }

        public static ScribeCategory valueOf(String r1) {
            return (ScribeCategory) Enum.valueOf(ScribeCategory.class, r1);
        }

        public static ScribeCategory[] values() {
            return (ScribeCategory[]) $VALUES.clone();
        }

        public String getCategory() {
            return this.mScribeCategory;
        }
    }

    public static final enum SdkProduct extends Enum<SdkProduct> {
        private static final /* synthetic */ SdkProduct[] $VALUES = null;
        public static final SdkProduct NATIVE = null;
        public static final SdkProduct NONE = null;
        public static final SdkProduct WEB_VIEW = null;
        private final int mType;

        private static /* synthetic */ SdkProduct[] $values() {
            return new SdkProduct[]{NONE, WEB_VIEW, NATIVE};
        }

        static {
            NONE = new SdkProduct("NONE", 0, 0);
            WEB_VIEW = new SdkProduct("WEB_VIEW", 1, 1);
            NATIVE = new SdkProduct("NATIVE", 2, 2);
            $VALUES = $values();
        }

        private SdkProduct(String r1, int r2, int r3) {
            super(r1, r2);
            this.mType = r3;
        }

        public static SdkProduct valueOf(String r1) {
            return (SdkProduct) Enum.valueOf(SdkProduct.class, r1);
        }

        public static SdkProduct[] values() {
            return (SdkProduct[]) $VALUES.clone();
        }

        public int getType() {
            return this.mType;
        }
    }

    public BaseEvent(Builder r3) {
        Preconditions.checkNotNull(r3);
        this.mScribeCategory = Builder.access$000(r3);
        this.mName = Builder.access$100(r3);
        this.mCategory = Builder.access$200(r3);
        this.mSdkProduct = Builder.access$300(r3);
        this.mAdUnitId = Builder.access$400(r3);
        this.mAdCreativeId = Builder.access$500(r3);
        this.mAdType = Builder.access$600(r3);
        this.mAdNetworkType = Builder.access$700(r3);
        this.mAdWidthPx = Builder.access$800(r3);
        this.mAdHeightPx = Builder.access$900(r3);
        this.mDspCreativeId = Builder.access$1000(r3);
        this.mGeoLat = Builder.access$1100(r3);
        this.mGeoLon = Builder.access$1200(r3);
        this.mGeoAccuracy = Builder.access$1300(r3);
        this.mPerformanceDurationMs = Builder.access$1400(r3);
        this.mRequestId = Builder.access$1500(r3);
        this.mRequestStatusCode = Builder.access$1600(r3);
        this.mRequestUri = Builder.access$1700(r3);
        this.mRequestRetries = Builder.access$1800(r3);
        this.mSamplingRate = Builder.access$1900(r3);
        this.mTimestampUtcMs = System.currentTimeMillis();
        TPDataManager r4 = TPDataManager.getInstance();
        this.tpDataManager = r4;
        if (r4 == null) goto L5;
        String r5 = r4.getIsoCountryCode();
    L6:
        this.mIsoCountryCode = r5;
        return;
    L5:
        r5 = null;
        goto L6
    }

    public String getAdCreativeId() {
        return this.mAdCreativeId;
    }

    public Double getAdHeightPx() {
        return this.mAdHeightPx;
    }

    public String getAdNetworkType() {
        return this.mAdNetworkType;
    }

    public String getAdType() {
        return this.mAdType;
    }

    public String getAdUnitId() {
        return this.mAdUnitId;
    }

    public Double getAdWidthPx() {
        return this.mAdWidthPx;
    }

    public String getAppName() {
        TPDataManager r0 = this.tpDataManager;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getAppName();
    }

    public String getAppPackageName() {
        TPDataManager r0 = this.tpDataManager;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getAppPackageName();
    }

    public AppPlatform getAppPlatform() {
        return AppPlatform.ANDROID;
    }

    public String getAppVersion() {
        TPDataManager r0 = this.tpDataManager;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getAppVersion();
    }

    public Category getCategory() {
        return this.mCategory;
    }

    public String getDeviceOsVersion() {
        TPDataManager r0 = this.tpDataManager;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getDeviceOsVersion();
    }

    public String getDspCreativeId() {
        return this.mDspCreativeId;
    }

    public Double getGeoAccuracy() {
        return this.mGeoAccuracy;
    }

    public Double getGeoLat() {
        return this.mGeoLat;
    }

    public Double getGeoLon() {
        return this.mGeoLon;
    }

    public Name getName() {
        return this.mName;
    }

    public String getNetworkIsoCountryCode() {
        return this.mIsoCountryCode;
    }

    public String getObfuscatedClientAdvertisingId() {
        return "ifa:XXXX";
    }

    public Double getPerformanceDurationMs() {
        return this.mPerformanceDurationMs;
    }

    public String getRequestId() {
        return this.mRequestId;
    }

    public Integer getRequestRetries() {
        return this.mRequestRetries;
    }

    public Integer getRequestStatusCode() {
        return this.mRequestStatusCode;
    }

    public String getRequestUri() {
        return this.mRequestUri;
    }

    public double getSamplingRate() {
        return this.mSamplingRate;
    }

    public ScribeCategory getScribeCategory() {
        return this.mScribeCategory;
    }

    public SdkProduct getSdkProduct() {
        return this.mSdkProduct;
    }

    public String getSdkVersion() {
        TPDataManager r0 = this.tpDataManager;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getSdkVersion();
    }

    public Long getTimestampUtcMs() {
        return Long.valueOf(this.mTimestampUtcMs);
    }

    public String toString() {
        return "BaseEvent\nScribeCategory: " + getScribeCategory() + "\nName: " + getName() + "\nCategory: " + getCategory() + "\nSdkProduct: " + getSdkProduct() + "\nSdkVersion: " + getSdkVersion() + "\nAdUnitId: " + getAdUnitId() + "\nAdCreativeId: " + getAdCreativeId() + "\nAdType: " + getAdType() + "\nAdNetworkType: " + getAdNetworkType() + "\nAdWidthPx: " + getAdWidthPx() + "\nAdHeightPx: " + getAdHeightPx() + "\nDspCreativeId: " + getDspCreativeId() + "\nAppPlatform: " + getAppPlatform() + "\nAppName: " + getAppName() + "\nAppPackageName: " + getAppPackageName() + "\nAppVersion: " + getAppVersion() + "\nDeviceOsVersion: " + getDeviceOsVersion() + "\nGeoLat: " + getGeoLat() + "\nGeoLon: " + getGeoLon() + "\nGeoAccuracy: " + getGeoAccuracy() + "\nPerformanceDurationMs: " + getPerformanceDurationMs() + "\nNetworkIsoCountryCode: " + getNetworkIsoCountryCode() + "\nRequestId: " + getRequestId() + "\nRequestStatusCode: " + getRequestStatusCode() + "\nRequestUri: " + getRequestUri() + "\nRequestRetries: " + getRequestRetries() + "\nSamplingRate: " + getSamplingRate() + "\nTimestampUtcMs: " + new SimpleDateFormat().format(new Date(getTimestampUtcMs().longValue())) + "\n";
    }
}
