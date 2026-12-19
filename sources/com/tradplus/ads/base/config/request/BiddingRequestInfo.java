package com.tradplus.ads.base.config.request;

import android.os.Build;
import com.tradplus.ads.BuildConfig;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.common.Util;
import com.tradplus.ads.base.network.TTDUtilManager;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.base.util.TestDeviceUtil;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.pushcenter.event.utils.SegmentIds;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BiddingRequestInfo {
    private List<AdSourcePlacements> adsourceplacements;
    private App app;
    private List<BiddingWaterfall> biddingwaterfall;
    private List<C2SBiddingWaterfall> c2sadsourceplacements;
    private String cur;
    private Device device;
    private String id;
    private ArrayList<Imp> imp;
    private Regs regs;
    private Source source;
    private int test;
    private int tmax;
    private Tp tp;
    private User user;

    public static class AdSourcePlacements {
        private String buyeruid;
        private int h;
        private int id;
        private int is_hybrid_setup;
        private int networkid;
        private String networkname;
        private String networksdkinfo;
        private String networksdkver;
        private int w;

        public AdSourcePlacements(ConfigResponse.WaterfallBean r2, String r3, String r4, String r5, int r6, int r7, int r8) {
            this.networkid = Util.parseToInteger(r2.getId());
            this.id = Util.parseToInteger(r2.getAdsource_placement_id());
            this.networkname = r2.getName();
            this.networksdkver = r4;
            this.buyeruid = r3;
            this.networksdkinfo = r5;
            this.w = r6;
            this.h = r7;
            this.is_hybrid_setup = r8;
        }

        public String getBuyeruid() {
            return this.buyeruid;
        }

        public int getH() {
            return this.h;
        }

        public int getId() {
            return this.id;
        }

        public int getIs_hybrid_setup() {
            return this.is_hybrid_setup;
        }

        public int getNetworkid() {
            return this.networkid;
        }

        public String getNetworkname() {
            return this.networkname;
        }

        public String getNetworksdkinfo() {
            return this.networksdkinfo;
        }

        public String getNetworksdkver() {
            return this.networksdkver;
        }

        public int getW() {
            return this.w;
        }

        public void setBuyeruid(String r1) {
            this.buyeruid = r1;
        }

        public void setH(int r1) {
            this.h = r1;
        }

        public void setId(int r1) {
            this.id = r1;
        }

        public void setIs_hybrid_setup(int r1) {
            this.is_hybrid_setup = r1;
        }

        public void setNetworkid(int r1) {
            this.networkid = r1;
        }

        public void setNetworkname(String r1) {
            this.networkname = r1;
        }

        public void setNetworksdkinfo(String r1) {
            this.networksdkinfo = r1;
        }

        public void setNetworksdkver(String r1) {
            this.networksdkver = r1;
        }

        public void setW(int r1) {
            this.w = r1;
        }
    }

    public static class App {
        private String bundle;
        private Ext ext;
        private String id;
        private String keywords;
        private String name;
        private ArrayList<String> pagecat;
        private int privacypolicy;
        private ArrayList<String> sectioncat;
        private String ver;

        public static class Ext {
            private String googleplay_version;
            private String mimarket_version;
            private int orientation;

            public Ext() {
                if (DeviceUtils.isScreenLandscapeOrientation(GlobalTradPlus.getInstance().getContext()) == false) goto L5;
                int r0 = 2;
            L6:
                this.orientation = r0;
                this.mimarket_version = "";
                this.googleplay_version = "";
                return;
            L5:
                r0 = 1;
                goto L6
            }

            public String getGoogleplay_version() {
                return this.googleplay_version;
            }

            public String getMimarket_version() {
                return this.mimarket_version;
            }

            public int getOrientation() {
                return this.orientation;
            }

            public void setGoogleplay_version(String r1) {
                this.googleplay_version = r1;
            }

            public void setMimarket_version(String r1) {
                this.mimarket_version = r1;
            }

            public void setOrientation(int r1) {
                this.orientation = r1;
            }
        }

        public App(Ext r2) {
            this.ver = TPDataManager.getInstance().getAppVersion();
            this.bundle = TPDataManager.getInstance().getAppPackageName();
            this.ext = r2;
            this.id = GlobalTradPlus.getInstance().getAppId();
            if (TPDataManager.getInstance() == null) goto L5;
            String r3 = TPDataManager.getInstance().getAppName();
        L6:
            this.name = r3;
            this.privacypolicy = !TradPlus.invoker().isAllowTracking() ? 1 : 0;
            this.keywords = GlobalTradPlus.getInstance().getAdxAppKeywards();
            this.sectioncat = GlobalTradPlus.getInstance().getAdxAppSectionCat();
            this.pagecat = GlobalTradPlus.getInstance().getAdxAppPageCat();
            return;
        L5:
            r3 = "";
            goto L6
        }

        public String getBundle() {
            return this.bundle;
        }

        public Ext getExt() {
            return this.ext;
        }

        public String getId() {
            return this.id;
        }

        public String getKeywords() {
            return this.keywords;
        }

        public String getName() {
            return this.name;
        }

        public ArrayList<String> getPagecat() {
            return this.pagecat;
        }

        public int getPrivacypolicy() {
            return this.privacypolicy;
        }

        public ArrayList<String> getSectioncat() {
            return this.sectioncat;
        }

        public String getVer() {
            return this.ver;
        }

        public void setBundle(String r1) {
            this.bundle = r1;
        }

        public void setExt(Ext r1) {
            this.ext = r1;
        }

        public void setId(String r1) {
            this.id = r1;
        }

        public void setKeywords(String r1) {
            this.keywords = r1;
        }

        public void setName(String r1) {
            this.name = r1;
        }

        public void setPagecat(ArrayList<String> r1) {
            this.pagecat = r1;
        }

        public void setPrivacypolicy(int r1) {
            this.privacypolicy = r1;
        }

        public void setSectioncat(ArrayList<String> r1) {
            this.sectioncat = r1;
        }

        public void setVer(String r1) {
            this.ver = r1;
        }
    }

    public static class BiddingWaterfall {
        private int bid_cache;
        private int id;
        private String value;

        public BiddingWaterfall() {
        }

        public int getBid_cache() {
            return this.bid_cache;
        }

        public int getId() {
            return this.id;
        }

        public String getValue() {
            return this.value;
        }

        public void setBid_cache(int r1) {
            this.bid_cache = r1;
        }

        public void setId(int r1) {
            this.id = r1;
        }

        public void setValue(String r1) {
            this.value = r1;
        }
    }

    public static class C2SBiddingWaterfall {
        private String encrypted_ecpm;
        private int id;
        private int networkid;
        private String networkname;
        private String networksdkver;
        private double price;

        public C2SBiddingWaterfall() {
        }

        public String getEncrypted_ecpm() {
            return this.encrypted_ecpm;
        }

        public int getId() {
            return this.id;
        }

        public int getNetworkid() {
            return this.networkid;
        }

        public String getNetworkname() {
            return this.networkname;
        }

        public String getNetworksdkver() {
            return this.networksdkver;
        }

        public double getPrice() {
            return this.price;
        }

        public void setEncrypted_ecpm(String r1) {
            this.encrypted_ecpm = r1;
        }

        public void setId(int r1) {
            this.id = r1;
        }

        public void setNetworkid(int r1) {
            this.networkid = r1;
        }

        public void setNetworkname(String r1) {
            this.networkname = r1;
        }

        public void setNetworksdkver(String r1) {
            this.networksdkver = r1;
        }

        public void setPrice(double r1) {
            this.price = r1;
        }
    }

    public static class Device {
        private String carrier;
        private int connectiontype;
        private String country;
        private int devicetype;
        private Ext ext;
        private String flashver;
        private String gaid;
        private int geofetch;
        private int h;
        private String hwv;
        private String idfa;
        private String idfv;
        private String ifa;
        private int js;
        private String language;
        private int lmt;
        private String make;
        private String mcc;
        private String mnc;
        private String model;
        private int os;
        private String osv;
        private int ppi;
        private float pxratio;
        private int w;

        public static class Ext {
            private int api_level;
            private String country;
            private float density;
            private int dpi;
            private String miui_version;
            private String miui_version_name;
            private String oaid;
            private String timezone;

            public Ext() {
                this.timezone = TPDataManager.getInstance().getTimeZone();     // Catch: Throwable -> L5
                this.oaid = TPDataManager.getInstance().getOaidValue();     // Catch: Throwable -> L5
                this.dpi = TPDataManager.getInstance().getDpi();     // Catch: Throwable -> L5
                this.density = TPDataManager.getInstance().getDensity();     // Catch: Throwable -> L5
                this.api_level = PrivacyDataInfo.getInstance().getOSVersion();     // Catch: Throwable -> L5
                this.miui_version_name = "";     // Catch: Throwable -> L5
                this.miui_version = Build.VERSION.INCREMENTAL;     // Catch: Throwable -> L5
                this.country = "";     // Catch: Throwable -> L5
                return;
            L5:
                th = move-exception;
                th.printStackTrace();
            }

            public int getApi_level() {
                return this.api_level;
            }

            public String getCountry() {
                return this.country;
            }

            public float getDensity() {
                return this.density;
            }

            public int getDpi() {
                return this.dpi;
            }

            public String getMiui_version() {
                return this.miui_version;
            }

            public String getMiui_version_name() {
                return this.miui_version_name;
            }

            public String getOaid() {
                return this.oaid;
            }

            public String getTimezone() {
                return this.timezone;
            }

            public void setApi_level(int r1) {
                this.api_level = r1;
            }

            public void setCountry(String r1) {
                this.country = r1;
            }

            public void setDensity(float r1) {
                this.density = r1;
            }

            public void setDpi(int r1) {
                this.dpi = r1;
            }

            public void setMiui_version(String r1) {
                this.miui_version = r1;
            }

            public void setMiui_version_name(String r1) {
                this.miui_version_name = r1;
            }

            public void setOaid(String r1) {
                this.oaid = r1;
            }
        }

        public Device() {
            TPDataManager r0 = TPDataManager.getInstance();
            this.lmt = !TradPlus.invoker().isLmt() ? 1 : 0;
            if (Util.parseToInteger(r0.getDeviceType()) != 2) goto L5;
            int r1 = 5;
        L6:
            this.devicetype = r1;
            this.make = r0.getBrand();
            this.model = r0.getModel();
            this.os = Util.parseToInteger("1");
            this.osv = r0.getDeviceOsVersion();
            this.h = r0.getHeightPixels();
            this.w = r0.getWidthPixels();
            this.language = r0.getLanguageCode();
            this.connectiontype = r0.getDeviceCounByType();
            this.ifa = r0.getGaidValue();
            this.gaid = r0.getGaidValue();
            this.hwv = Build.HARDWARE;
            this.ppi = (int) r0.getScreenSizeOfPPI();
            this.pxratio = r0.getDensity();
            this.js = 1;
            this.geofetch = 0;
            this.ext = new Ext();
            return;
        L5:
            r1 = 4;
            goto L6
        }

        public String getCarrier() {
            return this.carrier;
        }

        public int getConnectiontype() {
            return this.connectiontype;
        }

        public int getDevicetype() {
            return this.devicetype;
        }

        public Ext getExt() {
            return this.ext;
        }

        public String getFlashver() {
            return this.flashver;
        }

        public String getGaid() {
            return this.gaid;
        }

        public int getGeofetch() {
            return this.geofetch;
        }

        public int getH() {
            return this.h;
        }

        public String getHwv() {
            return this.hwv;
        }

        public String getIdfa() {
            return this.idfa;
        }

        public String getIdfv() {
            return this.idfv;
        }

        public String getIfa() {
            return this.ifa;
        }

        public int getJs() {
            return this.js;
        }

        public String getLanguage() {
            return this.language;
        }

        public int getLmt() {
            return this.lmt;
        }

        public String getMake() {
            return this.make;
        }

        public String getMcc() {
            return this.mcc;
        }

        public String getMnc() {
            return this.mnc;
        }

        public String getModel() {
            return this.model;
        }

        public int getOs() {
            return this.os;
        }

        public String getOsv() {
            return this.osv;
        }

        public int getPpi() {
            return this.ppi;
        }

        public float getPxratio() {
            return this.pxratio;
        }

        public int getW() {
            return this.w;
        }

        public void setCarrier(String r1) {
            this.carrier = r1;
        }

        public void setConnectiontype(int r1) {
            this.connectiontype = r1;
        }

        public void setDevicetype(int r1) {
            this.devicetype = r1;
        }

        public void setFlashver(String r1) {
            this.flashver = r1;
        }

        public void setGaid(String r1) {
            this.gaid = r1;
        }

        public void setGeofetch(int r1) {
            this.geofetch = r1;
        }

        public void setH(int r1) {
            this.h = r1;
        }

        public void setHwv(String r1) {
            this.hwv = r1;
        }

        public void setIdfa(String r1) {
            this.idfa = r1;
        }

        public void setIdfv(String r1) {
            this.idfv = r1;
        }

        public void setIfa(String r1) {
            this.ifa = r1;
        }

        public void setJs(int r1) {
            this.js = r1;
        }

        public void setLanguage(String r1) {
            this.language = r1;
        }

        public void setLmt(int r1) {
            this.lmt = r1;
        }

        public void setMake(String r1) {
            this.make = r1;
        }

        public void setMcc(String r1) {
            this.mcc = r1;
        }

        public void setMnc(String r1) {
            this.mnc = r1;
        }

        public void setModel(String r1) {
            this.model = r1;
        }

        public void setOs(int r1) {
            this.os = r1;
        }

        public void setOsv(String r1) {
            this.osv = r1;
        }

        public void setPpi(int r1) {
            this.ppi = r1;
        }

        public void setPxratio(float r1) {
            this.pxratio = r1;
        }

        public void setW(int r1) {
            this.w = r1;
        }
    }

    public static class Imp {
        private Banner banner;
        private double bidfloor;
        private String bidfloorcur;
        private int clickbrowser;
        private int exp;
        private Ext ext;
        private String id;
        private int instl;
        private NativeAd nativead;
        private int secure;
        private String tagid;
        private Video video;

        public static class Banner {
            ArrayList<String> mimes;

            public Banner() {
                ArrayList<String> r0 = new ArrayList();
                this.mimes = r0;
                r0.add("application/x-shockwave-flash");
                this.mimes.add("image/jpg");
                this.mimes.add("image/gif");
            }

            public ArrayList<String> getMimes() {
                return this.mimes;
            }

            public void setMimes(ArrayList<String> r1) {
                this.mimes = r1;
            }
        }

        public static class Ext {
            private int ad_h;
            private int ad_w;

            public Ext() {
            }

            public int getAd_h() {
                return this.ad_h;
            }

            public int getAd_w() {
                return this.ad_w;
            }

            public void setAd_h(int r1) {
                this.ad_h = r1;
            }

            public void setAd_w(int r1) {
                this.ad_w = r1;
            }
        }

        public static class NativeAd {
            private ArrayList<Integer> api;
            private ArrayList<Integer> battr;
            private String request;
            private String ver;

            public NativeAd() {
                this.ver = "1.2";
            }

            public ArrayList<Integer> getApi() {
                return this.api;
            }

            public ArrayList<Integer> getBattr() {
                return this.battr;
            }

            public String getRequest() {
                return this.request;
            }

            public String getVer() {
                return this.ver;
            }

            public void setApi(ArrayList<Integer> r1) {
                this.api = r1;
            }

            public void setBattr(ArrayList<Integer> r1) {
                this.battr = r1;
            }

            public void setRequest(String r1) {
                this.request = r1;
            }

            public void setVer(String r1) {
                this.ver = r1;
            }
        }

        public static class Video {
            private Ext ext;
            private String[] mimes;
            private int[] protocols;

            public static class Ext {
                public Ext(int r1) {
                }
            }

            public Video(int r2) {
                this.mimes = new String[]{"video/mp4"};
                this.protocols = new int[]{2, 3, 5, 6};
                this.ext = new Ext(r2);
            }

            public Ext getExt() {
                return this.ext;
            }

            public String[] getMimes() {
                return this.mimes;
            }

            public int[] getProtocols() {
                return this.protocols;
            }

            public void setExt(Ext r1) {
                this.ext = r1;
            }

            public void setMimes(String[] r1) {
                this.mimes = r1;
            }

            public void setProtocols(int[] r1) {
                this.protocols = r1;
            }
        }

        public Imp() {
            this.id = "1";
            this.instl = 0;
            this.bidfloorcur = "USD";
            this.clickbrowser = 0;
            this.secure = 1;
            this.exp = 10800;
            this.ext = new Ext();
        }

        public Banner getBanner() {
            return this.banner;
        }

        public double getBidfloor() {
            return this.bidfloor;
        }

        public String getBidfloorcur() {
            return this.bidfloorcur;
        }

        public int getClickbrowser() {
            return this.clickbrowser;
        }

        public int getExp() {
            return this.exp;
        }

        public Ext getExt() {
            return this.ext;
        }

        public String getId() {
            return this.id;
        }

        public int getInstl() {
            return this.instl;
        }

        public NativeAd getNativead() {
            return this.nativead;
        }

        public int getSecure() {
            return this.secure;
        }

        public String getTagid() {
            return this.tagid;
        }

        public Video getVideo() {
            return this.video;
        }

        public void setBanner(Banner r1) {
            this.banner = r1;
        }

        public void setBidfloor(double r1) {
            this.bidfloor = r1;
        }

        public void setBidfloorcur(String r1) {
            this.bidfloorcur = r1;
        }

        public void setClickbrowser(int r1) {
            this.clickbrowser = r1;
        }

        public void setExp(int r1) {
            this.exp = r1;
        }

        public void setExt(Ext r1) {
            this.ext = r1;
        }

        public void setId(String r1) {
            this.id = r1;
        }

        public void setInstl(int r1) {
            this.instl = r1;
        }

        public void setNativead(NativeAd r1) {
            this.nativead = r1;
        }

        public void setSecure(int r1) {
            this.secure = r1;
        }

        public void setTagid(String r1) {
            this.tagid = r1;
        }

        public void setVideo(Video r1) {
            this.video = r1;
        }
    }

    public static class Regs {
        private int ccpa;
        private int coppa;
        private Ext ext;

        public static class Ext {
            private int gdpr;

            public Ext() {
                this.gdpr = TradPlus.getGDPRDataCollectionforServer(GlobalTradPlus.getInstance().getContext());
            }

            public int getGdpr() {
                return this.gdpr;
            }

            public void setGdpr(int r1) {
                this.gdpr = r1;
            }
        }

        public Regs() {
            int r0 = TradPlus.isCOPPAAgeRestrictedUser(GlobalTradPlus.getInstance().getContext());
            int r1 = TradPlus.isCCPADoNotSell(GlobalTradPlus.getInstance().getContext());
            if (r1 != (-1)) goto L5;
            r1 = 0;
        L5:
            this.ccpa = r1;
            if (r0 != (-1)) goto L8;
            r0 = 0;
        L8:
            this.coppa = r0;
            this.ext = new Ext();
        }

        public int getCcpa() {
            return this.ccpa;
        }

        public int getCoppa() {
            return this.coppa;
        }

        public Ext getExt() {
            return this.ext;
        }

        public void setCcpa(int r1) {
            this.ccpa = r1;
        }

        public void setCoppa(int r1) {
            this.coppa = r1;
        }

        public void setExt(Ext r1) {
            this.ext = r1;
        }
    }

    public static class Source {
        private Ext ext;

        public static class Ext {
            private String omidpn;
            private String omidpv;

            public Ext() {
                this.omidpn = "Tradplus";
                this.omidpv = "1.4.10";
            }

            public String getOmidpn() {
                return this.omidpn;
            }

            public String getOmidpv() {
                return this.omidpv;
            }

            public void setOmidpn(String r1) {
                this.omidpn = r1;
            }

            public void setOmidpv(String r1) {
                this.omidpv = r1;
            }
        }

        public Source() {
            this.ext = new Ext();
        }

        public Ext getExt() {
            return this.ext;
        }

        public void setExt(Ext r1) {
            this.ext = r1;
        }
    }

    public static class Tp {
        private String appid;
        private int bucketId;
        private String sdkv;
        private int segmentId;
        private String unitid;

        public Tp(String r4) {
            this.appid = TradPlus.getAppId();
            this.unitid = r4;
            SegmentIds r5 = TPDataManager.getInstance().getSegmentIds(r4);
            if (r5 == null) goto L5;
            LogUtil.ownShow("segmentIds.getBucket_id() = " + r5.getBucket_id());
            LogUtil.ownShow("segmentIds.getBucket_id() = " + r5.getSegment_id());
            setBucketId(Util.parseToInteger(r5.getBucket_id()));
            setSegmentId(Util.parseToInteger(r5.getSegment_id()));
        L5:
            setSdkv(BuildConfig.VERSION_NAME);
        }

        public String getAppid() {
            return this.appid;
        }

        public int getBucketId() {
            return this.bucketId;
        }

        public String getSdkv() {
            return this.sdkv;
        }

        public int getSegmentId() {
            return this.segmentId;
        }

        public String getUnitid() {
            return this.unitid;
        }

        public void setAppid(String r1) {
            this.appid = r1;
        }

        public void setBucketId(int r1) {
            this.bucketId = r1;
        }

        public void setSdkv(String r1) {
            this.sdkv = r1;
        }

        public void setSegmentId(int r1) {
            this.segmentId = r1;
        }

        public void setUnitid(String r1) {
            this.unitid = r1;
        }
    }

    public static class User {
        private Ext ext;
        private String gender;
        private String id;
        private String keywords;
        private int yob;

        private static class Ext {
            private String consent;
            private String tcf_consent_purposes;
            private String tcf_legitimate_interests_purposes;
            private String ttd_token;

            public Ext() {
                this.consent = TradPlus.getTCString();
                this.tcf_consent_purposes = TradPlus.getPurposeConsents();
                this.tcf_legitimate_interests_purposes = TradPlus.getPurposeLegitConsents();
                this.ttd_token = TTDUtilManager.getInstance().getTTDToken();
            }

            public String getConsent() {
                return this.consent;
            }

            public String getTcf_consent_purposes() {
                return this.tcf_consent_purposes;
            }

            public String getTcf_legitimate_interests_purposes() {
                return this.tcf_legitimate_interests_purposes;
            }

            public String getTtd_token() {
                return this.ttd_token;
            }

            public void setConsent(String r1) {
                this.consent = r1;
            }

            public void setTcf_consent_purposes(String r1) {
                this.tcf_consent_purposes = r1;
            }

            public void setTcf_legitimate_interests_purposes(String r1) {
                this.tcf_legitimate_interests_purposes = r1;
            }

            public void setTtd_token(String r1) {
                this.ttd_token = r1;
            }
        }

        public User() {
            this.id = TPDataManager.getInstance().getUuId();
            this.keywords = GlobalTradPlus.getInstance().getAdxAppKeywards();
            this.ext = new Ext();
        }

        public Ext getExt() {
            return this.ext;
        }

        public String getGender() {
            return this.gender;
        }

        public String getId() {
            return this.id;
        }

        public String getKeywords() {
            return this.keywords;
        }

        public int getYob() {
            return this.yob;
        }

        public void setExt(Ext r1) {
            this.ext = r1;
        }

        public void setGender(String r1) {
            this.gender = r1;
        }

        public void setId(String r1) {
            this.id = r1;
        }

        public void setKeywords(String r1) {
            this.keywords = r1;
        }

        public void setYob(int r1) {
            this.yob = r1;
        }
    }

    public BiddingRequestInfo() {
    }

    public BiddingRequestInfo(String r2, int r3, int r4) {
        this.tmax = r3;
        int r0 = 1;
        if (TestDeviceUtil.getInstance().isNeedTestDevice() == true) goto L7;
        if (r4 == 1) goto L7;
        r0 = 0;
    L7:
        this.test = r0;
        this.cur = "USD";
        this.id = r2;
        ArrayList<Imp> r5 = new ArrayList();
        this.imp = r5;
        r5.add(new Imp());
        this.source = new Source();
    }

    public static BiddingRequestInfo getBiddingInfo(String r5, int r6, String r7, int r8) {
        BiddingRequestInfo r0 = new BiddingRequestInfo(r7, r6, r8);
        Tp r9 = new Tp(r5);
        App r10 = new App(new App.Ext());
        Device r11 = new Device();
        User r12 = new User();
        Regs r1 = new Regs();
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        r0.setTp(r9);
        r0.setApp(r10);
        r0.setDevice(r11);
        r0.setUser(r12);
        r0.setRegs(r1);
        r0.setAdsourceplacements(r2);
        r0.setC2sadsourceplacements(r3);
        r0.setBiddingwaterfall(r4);
        return r0;
    }

    public List<AdSourcePlacements> getAdsourceplacements() {
        return this.adsourceplacements;
    }

    public App getApp() {
        return this.app;
    }

    public List<BiddingWaterfall> getBiddingwaterfall() {
        return this.biddingwaterfall;
    }

    public List<C2SBiddingWaterfall> getC2sadsourceplacements() {
        return this.c2sadsourceplacements;
    }

    public String getCur() {
        return this.cur;
    }

    public Device getDevice() {
        return this.device;
    }

    public String getId() {
        return this.id;
    }

    public ArrayList<Imp> getImp() {
        return this.imp;
    }

    public Regs getRegs() {
        return this.regs;
    }

    public Source getSource() {
        return this.source;
    }

    public int getTest() {
        return this.test;
    }

    public int getTmax() {
        return this.tmax;
    }

    public Tp getTp() {
        return this.tp;
    }

    public User getUser() {
        return this.user;
    }

    public void setAdsourceplacements(List<AdSourcePlacements> r1) {
        this.adsourceplacements = r1;
    }

    public void setApp(App r1) {
        this.app = r1;
    }

    public void setBiddingwaterfall(List<BiddingWaterfall> r1) {
        this.biddingwaterfall = r1;
    }

    public void setC2sadsourceplacements(List<C2SBiddingWaterfall> r1) {
        this.c2sadsourceplacements = r1;
    }

    public void setCur(String r1) {
        this.cur = r1;
    }

    public void setDevice(Device r1) {
        this.device = r1;
    }

    public void setId(String r1) {
        this.id = r1;
    }

    public void setImp(ArrayList<Imp> r1) {
        this.imp = r1;
    }

    public void setRegs(Regs r1) {
        this.regs = r1;
    }

    public void setSource(Source r1) {
        this.source = r1;
    }

    public void setTest(int r1) {
        this.test = r1;
    }

    public void setTmax(int r1) {
        this.tmax = r1;
    }

    public void setTp(Tp r1) {
        this.tp = r1;
    }

    public void setUser(User r1) {
        this.user = r1;
    }
}
