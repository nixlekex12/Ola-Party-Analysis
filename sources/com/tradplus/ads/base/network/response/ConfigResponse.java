package com.tradplus.ads.base.network.response;

import android.text.TextUtils;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.config.response.BiddingResponse;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ConfigResponse implements Serializable {
    private String adType;
    private int ad_fill_callback;
    private String adcolonyZ;
    private float biddingTimeout;
    private ArrayList<WaterfallBean> biddingwaterfall;
    private float bottomWaitTime;
    private ArrayList<WaterfallBean> bottomwaterfall;
    private String bucket_id;
    private ArrayList<WaterfallBean> c2sbiddingwaterfall;
    private int cacheNum;
    private String code;
    private int countdown_time;
    private long createTime;
    private String currency;
    private int expires;
    private FrequencyBean frequency;
    private int hbCacheNum;
    private int is_hybrid_setup;
    private int is_nothing;
    private int is_server_callback;
    private int is_server_imp_callback;
    private int is_skip;
    private int is_test_mode;
    private long loadFailedInterval;
    private float loadMaxWaitTime;
    private int minCache;
    private int nobid;
    private int open_auto_load;
    private int parallel_num;
    private long refreshTime;
    private ReloadBean reload_config;
    private long resp_time;
    private String resp_uid;
    private RewardedInfoBean rewardedInfo;
    private List<ScencesBean> scences;
    private int secType;
    private String segment_id;
    private int skip_time;
    private int status;
    private UvaEcpmBean uva_config;
    private ArrayList<WaterfallBean> waterfall;

    public static class EcpmList implements Serializable {
        private float max;
        private float min;

        public EcpmList() {
        }

        public float getMax() {
            return this.max;
        }

        public float getMin() {
            return this.min;
        }

        public void setMax(float r1) {
            this.max = r1;
        }

        public void setMin(float r1) {
            this.min = r1;
        }
    }

    public static class FrequencyBean implements Serializable {
        private int capping_day;
        private int capping_hour;
        private int limit;
        private int pacing_min;
        private int time;

        public FrequencyBean() {
        }

        public int getCapping_day() {
            return this.capping_day;
        }

        public int getCapping_hour() {
            return this.capping_hour;
        }

        public int getLimit() {
            return this.limit;
        }

        public int getPacing_min() {
            return this.pacing_min;
        }

        public int getTime() {
            return this.time;
        }

        public void setCapping_day(int r1) {
            this.capping_day = r1;
        }

        public void setCapping_hour(int r1) {
            this.capping_hour = r1;
        }

        public void setLimit(int r1) {
            this.limit = r1;
        }

        public void setPacing_min(int r1) {
            this.pacing_min = r1;
        }

        public void setTime(int r1) {
            this.time = r1;
        }
    }

    public static class ReloadBean implements Serializable {
        private int adscene_reload;
        private int auto_check_interval;
        private int auto_reload;
        private int last_reload_interval;
        private int manual_reload;
        private int request_layer;

        public ReloadBean() {
        }

        public int getAdscene_reload() {
            return this.adscene_reload;
        }

        public int getAuto_check_interval() {
            return this.auto_check_interval;
        }

        public int getAuto_reload() {
            return this.auto_reload;
        }

        public int getLast_reload_interval() {
            if (this.last_reload_interval != 0) goto L6;
            this.last_reload_interval = 180;
        L6:
            return this.last_reload_interval;
        }

        public int getManual_reload() {
            return this.manual_reload;
        }

        public int getRequest_layer() {
            if (this.request_layer != 0) goto L6;
            this.request_layer = 2;
        L6:
            return this.request_layer;
        }

        public void setAdscene_reload(int r1) {
            this.adscene_reload = r1;
        }

        public void setAuto_check_interval(int r1) {
            this.auto_check_interval = r1;
        }

        public void setAuto_reload(int r1) {
            this.auto_reload = r1;
        }

        public void setLast_reload_interval(int r1) {
            this.last_reload_interval = r1;
        }

        public void setManual_reload(int r1) {
            this.manual_reload = r1;
        }

        public void setRequest_layer(int r1) {
            this.request_layer = r1;
        }
    }

    public static class RewardedInfoBean implements Serializable {
        private int monetary;
        private String monetaryName;
        private boolean rewarded;
        private boolean type;

        public RewardedInfoBean() {
        }

        public int getMonetary() {
            return this.monetary;
        }

        public String getMonetaryName() {
            return this.monetaryName;
        }

        public boolean isRewarded() {
            return this.rewarded;
        }

        public boolean isType() {
            return this.type;
        }

        public void setMonetary(int r1) {
            this.monetary = r1;
        }

        public void setMonetaryName(String r1) {
            this.monetaryName = r1;
        }

        public void setRewarded(boolean r1) {
            this.rewarded = r1;
        }

        public void setType(boolean r1) {
            this.type = r1;
        }
    }

    public static class ScencesBean implements Serializable {
        private String adscenes_name;
        private int adseat_id;
        private boolean isCall;
        private String remark;
        private int status;
        private String uuid;

        public ScencesBean() {
        }

        public String getAdScenesName() {
            return this.adscenes_name;
        }

        public int getAdseatId() {
            return this.adseat_id;
        }

        public String getRemark() {
            return this.remark;
        }

        public int getStatus() {
            return this.status;
        }

        public String getUuid() {
            return this.uuid;
        }

        public boolean isCall() {
            return this.isCall;
        }

        public void setAdScenesName(String r1) {
            this.adscenes_name = r1;
        }

        public void setAdseatId(int r1) {
            this.adseat_id = r1;
        }

        public void setCall(boolean r1) {
            this.isCall = r1;
        }

        public void setRemark(String r1) {
            this.remark = r1;
        }

        public void setStatus(int r1) {
            this.status = r1;
        }

        public void setUuid(String r1) {
            this.uuid = r1;
        }
    }

    public static class UvaEcpmBean implements Serializable {
        private ArrayList<EcpmList> ecpm_list;
        private float ecpm_max;
        private float ecpm_min;
        private int ecpm_type;
        private int imp_times;
        private int status;

        public UvaEcpmBean() {
        }

        public ArrayList<EcpmList> getEcpm_list() {
            return this.ecpm_list;
        }

        public float getEcpm_max() {
            return this.ecpm_max;
        }

        public float getEcpm_min() {
            return this.ecpm_min;
        }

        public int getEcpm_type() {
            return this.ecpm_type;
        }

        public int getImp_times() {
            return this.imp_times;
        }

        public int getStatus() {
            return this.status;
        }

        public void setEcpm_list(ArrayList<EcpmList> r1) {
            this.ecpm_list = r1;
        }

        public void setEcpm_max(float r1) {
            this.ecpm_max = r1;
        }

        public void setEcpm_min(float r1) {
            this.ecpm_min = r1;
        }

        public void setEcpm_type(int r1) {
            this.ecpm_type = r1;
        }

        public void setImp_times(int r1) {
            this.imp_times = r1;
        }

        public void setStatus(int r1) {
            this.status = r1;
        }
    }

    public static class WaterfallBean implements Serializable {
        private long adValidTime;
        private int ad_format;
        private int ad_size;
        private AdSizeInfoBean ad_size_info;
        private int ad_size_ratio;
        private AdSizeRatioInfoBean ad_size_ratio_info;
        private String adsource_placement_id;
        private int adsource_type;
        private int always_reward;
        private int auto_play_video;
        private int bidding_mode;
        private String bigo_host_rules;
        private float buyeruidTimeout;
        private TPBaseAdapter c2sAdapter;
        private int click_areas;
        private List<?> clk;
        private int collapsible;
        private String config;
        private ConfigBean configBean;
        private int countdown_time;
        private String customClassName;
        private int direction;
        private int draw_type;
        private double ecpm;
        private int ecpmLevel;
        private String ecpmPrecision;
        private double ecpm_cny;
        private FrequencyBean frequency;
        private int full_screen_video;
        private String id;
        private List<?> imp;
        private String init_no_callback;
        private boolean isBottomWaterfall;
        private int is_adx;
        private int is_closable;
        private int is_main_thread;
        private int is_native;
        private int is_skipable;
        private int is_template_rendering;
        private float loadTimeout;
        private String mdn;
        private String name;
        private int new_sort_type;
        private BiddingResponse.PayLoadInfo payLoadInfo;
        private long payloadTimeout;
        private int placement_ad_type;
        private int popconfirm;
        private List<?> req;
        private String request_agent;
        private IntervalBean request_interval_config;
        private int sigmob_type;
        private int skip_time;
        private String tpbidid;
        private String videoFin;
        private int video_max_time;
        private int video_mute;
        private int video_protocol;
        private int zoom_out;

        public static class AdSizeInfoBean implements Serializable {
            private int X;
            private int Y;

            public AdSizeInfoBean() {
            }

            public int getX() {
                return this.X;
            }

            public int getY() {
                return this.Y;
            }

            public void setX(int r1) {
                this.X = r1;
            }

            public void setY(int r1) {
                this.Y = r1;
            }
        }

        public static class AdSizeRatioInfoBean implements Serializable {
            private int X;
            private int Y;

            public AdSizeRatioInfoBean() {
            }

            public int getX() {
                return this.X;
            }

            public int getY() {
                return this.Y;
            }

            public void setX(int r1) {
                this.X = r1;
            }

            public void setY(int r1) {
                this.Y = r1;
            }
        }

        public static class ConfigBean implements Serializable {
            private String AppKey;
            private String Sdk_Key;
            private String account_id;
            private String adcolonyZ;
            private String adseat_id;
            private String appId;
            private String appName;
            private String appSign;
            private String app_name;
            private String app_signature;
            private String content;
            private String inventoryHash;
            private String placementId;
            private String securityToken;
            private String sid;
            private String slot_id;
            private String token;
            private String unitId;

            public ConfigBean() {
            }

            public String getAccount_id() {
                return this.account_id;
            }

            public String getAdcolonyZ() {
                return this.adcolonyZ;
            }

            public String getAdseat_id() {
                return this.adseat_id;
            }

            public String getAppId() {
                return this.appId;
            }

            public String getAppKey() {
                return this.AppKey;
            }

            public String getAppName() {
                return this.appName;
            }

            public String getAppSign() {
                return this.appSign;
            }

            public String getApp_name() {
                return this.app_name;
            }

            public String getApp_signature() {
                return this.app_signature;
            }

            public String getContent() {
                return this.content;
            }

            public String getInventoryHash() {
                return this.inventoryHash;
            }

            public String getPlacementId() {
                return this.placementId;
            }

            public String getSdk_Key() {
                return this.Sdk_Key;
            }

            public String getSecurityToken() {
                return this.securityToken;
            }

            public String getSid() {
                return this.sid;
            }

            public String getSlot_id() {
                return this.slot_id;
            }

            public String getToken() {
                return this.token;
            }

            public String getUnitId() {
                return this.unitId;
            }

            public void setAccount_id(String r1) {
                this.account_id = r1;
            }

            public void setAdcolonyZ(String r1) {
                this.adcolonyZ = r1;
            }

            public void setAdseat_id(String r1) {
                this.adseat_id = r1;
            }

            public void setAppId(String r1) {
                this.appId = r1;
            }

            public void setAppKey(String r1) {
                this.AppKey = r1;
            }

            public void setAppName(String r1) {
                this.appName = r1;
            }

            public void setAppSign(String r1) {
                this.appSign = r1;
            }

            public void setApp_name(String r1) {
                this.app_name = r1;
            }

            public void setApp_signature(String r1) {
                this.app_signature = r1;
            }

            public void setContent(String r1) {
                this.content = r1;
            }

            public void setInventoryHash(String r1) {
                this.inventoryHash = r1;
            }

            public void setPlacementId(String r1) {
                this.placementId = r1;
            }

            public void setSdk_Key(String r1) {
                this.Sdk_Key = r1;
            }

            public void setSecurityToken(String r1) {
                this.securityToken = r1;
            }

            public void setSid(String r1) {
                this.sid = r1;
            }

            public void setSlot_id(String r1) {
                this.slot_id = r1;
            }

            public void setToken(String r1) {
                this.token = r1;
            }

            public void setUnitId(String r1) {
                this.unitId = r1;
            }
        }

        public static class FrequencyBean implements Serializable {
            private int capping_day;
            private int capping_hour;
            private int pacing_min;

            public FrequencyBean() {
            }

            public int getCapping_day() {
                return this.capping_day;
            }

            public int getCapping_hour() {
                return this.capping_hour;
            }

            public int getPacing_min() {
                return this.pacing_min;
            }

            public void setCapping_day(int r1) {
                this.capping_day = r1;
            }

            public void setCapping_hour(int r1) {
                this.capping_hour = r1;
            }

            public void setPacing_min(int r1) {
                this.pacing_min = r1;
            }
        }

        public static class IntervalBean implements Serializable {
            private int request_interval;
            private int request_interval_status;
            private int request_no_fill_num;

            public IntervalBean() {
            }

            public int getRequest_interval() {
                return this.request_interval;
            }

            public int getRequest_interval_status() {
                return this.request_interval_status;
            }

            public int getRequest_no_fill_num() {
                return this.request_no_fill_num;
            }

            public void setRequest_interval(int r1) {
                this.request_interval = r1;
            }

            public void setRequest_interval_status(int r1) {
                this.request_interval_status = r1;
            }

            public void setRequest_no_fill_num(int r1) {
                this.request_no_fill_num = r1;
            }
        }

        public WaterfallBean() {
        }

        public boolean checkConfigVaild() {
            Iterator<String> r0 = getConfigMap().values().iterator();
        L4:
            if (r0.hasNext() == false) goto L9;
            if (TextUtils.isEmpty(r0.next()) == true) goto L4;
            return true;
        L9:
            return false;
        }

        public long getAdValidTime() {
            return this.adValidTime;
        }

        public int getAd_format() {
            return this.ad_format;
        }

        public int getAd_size() {
            return this.ad_size;
        }

        public AdSizeInfoBean getAd_size_info() {
            return this.ad_size_info;
        }

        public int getAd_size_ratio() {
            return this.ad_size_ratio;
        }

        public AdSizeRatioInfoBean getAd_size_ratio_info() {
            return this.ad_size_ratio_info;
        }

        public String getAdsource_placement_id() {
            return this.adsource_placement_id;
        }

        public int getAdsource_type() {
            return this.adsource_type;
        }

        public int getAlways_reward() {
            return this.always_reward;
        }

        public int getAuto_play_video() {
            return this.auto_play_video;
        }

        public int getBidding_mode() {
            return this.bidding_mode;
        }

        public String getBigo_host_rules() {
            return this.bigo_host_rules;
        }

        public float getBuyeruidTimeout() {
            return this.buyeruidTimeout;
        }

        public TPBaseAdapter getC2sAdapter() {
            return this.c2sAdapter;
        }

        public int getClick_areas() {
            return this.click_areas;
        }

        public List<?> getClk() {
            return this.clk;
        }

        public int getCollapsible() {
            return this.collapsible;
        }

        public String getConfig() {
            return this.config;
        }

        public ConfigBean getConfigBean() {
            ConfigBean r0 = this.configBean;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new ConfigBean();
        }

        public Map<String, String> getConfigMap() {
            String r0 = this.config;
            if (r0 != null) goto L8;
            return null;
        L8:
            return (Map) JSON.parseObject(r0, HashMap.class);
        L7:
            return null;
        }

        public int getCountdown_time() {
            return this.countdown_time;
        }

        public String getCustomClassName() {
            return this.customClassName;
        }

        public int getDirection() {
            return this.direction;
        }

        public int getDraw_type() {
            return this.draw_type;
        }

        public double getEcpm() {
            return this.ecpm;
        }

        public int getEcpmLevel() {
            return this.ecpmLevel;
        }

        public String getEcpmPrecision() {
            return this.ecpmPrecision;
        }

        public double getEcpm_cny() {
            return this.ecpm_cny;
        }

        public FrequencyBean getFrequency() {
            return this.frequency;
        }

        public int getFull_screen_video() {
            return this.full_screen_video;
        }

        public String getId() {
            if (TextUtils.isEmpty(this.id) == false) goto L6;
            this.id = "";
        L6:
            return this.id;
        }

        public List<?> getImp() {
            return this.imp;
        }

        public String getInit_no_callback() {
            return this.init_no_callback;
        }

        public int getIs_adx() {
            return this.is_adx;
        }

        public int getIs_closable() {
            return this.is_closable;
        }

        public int getIs_main_thread() {
            return this.is_main_thread;
        }

        public int getIs_native() {
            return this.is_native;
        }

        public int getIs_skipable() {
            return this.is_skipable;
        }

        public int getIs_template_rendering() {
            return this.is_template_rendering;
        }

        public float getLoadTimeout() {
            return this.loadTimeout;
        }

        public String getMdn() {
            return this.mdn;
        }

        public String getName() {
            String r0 = RequestUtils.getInstance().getCustomAs(getId());
            if (r0 == null) goto L8;
            if (r0.length() <= 0) goto L8;
            return r0;
        L8:
            if (this.name != null) goto L11;
            this.name = "";
        L11:
            return this.name;
        }

        public int getNew_sort_type() {
            return this.new_sort_type;
        }

        public BiddingResponse.PayLoadInfo getPayLoadInfo() {
            return this.payLoadInfo;
        }

        public long getPayloadTimeout() {
            long r0 = this.payloadTimeout;
            if (r0 != 0) goto L6;
            return 300;
        L6:
            return r0;
        }

        public int getPlacement_ad_type() {
            return this.placement_ad_type;
        }

        public int getPopconfirm() {
            return this.popconfirm;
        }

        public List<?> getReq() {
            return this.req;
        }

        public String getRequest_agent() {
            return this.request_agent;
        }

        public IntervalBean getRequest_interval_config() {
            return this.request_interval_config;
        }

        public int getSigmob_type() {
            return this.sigmob_type;
        }

        public int getSkip_time() {
            return this.skip_time;
        }

        public String getTPbidid() {
            return this.tpbidid;
        }

        public String getVideoFin() {
            return this.videoFin;
        }

        public int getVideo_max_time() {
            return this.video_max_time;
        }

        public int getVideo_mute() {
            return this.video_mute;
        }

        public int getVideo_protocol() {
            return this.video_protocol;
        }

        public int getZoom_out() {
            return this.zoom_out;
        }

        public boolean isBottomWaterfall() {
            return this.isBottomWaterfall;
        }

        public void setAdValidTime(long r1) {
            this.adValidTime = r1;
        }

        public void setAd_format(int r1) {
            this.ad_format = r1;
        }

        public void setAd_size(int r1) {
            this.ad_size = r1;
        }

        public void setAd_size_info(AdSizeInfoBean r1) {
            this.ad_size_info = r1;
        }

        public void setAd_size_ratio(int r1) {
            this.ad_size_ratio = r1;
        }

        public void setAd_size_ratio_info(AdSizeRatioInfoBean r1) {
            this.ad_size_ratio_info = r1;
        }

        public void setAdsource_placement_id(String r1) {
            this.adsource_placement_id = r1;
        }

        public void setAdsource_type(int r1) {
            this.adsource_type = r1;
        }

        public void setAlways_reward(int r1) {
            this.always_reward = r1;
        }

        public void setAuto_play_video(int r1) {
            this.auto_play_video = r1;
        }

        public void setBidding_mode(int r1) {
            this.bidding_mode = r1;
        }

        public void setBigo_host_rules(String r1) {
            this.bigo_host_rules = r1;
        }

        public void setBottomWaterfall(boolean r1) {
            this.isBottomWaterfall = r1;
        }

        public void setBuyeruidTimeout(float r1) {
            this.buyeruidTimeout = r1;
        }

        public void setC2sAdapter(TPBaseAdapter r1) {
            this.c2sAdapter = r1;
        }

        public void setClick_areas(int r1) {
            this.click_areas = r1;
        }

        public void setClk(List<?> r1) {
            this.clk = r1;
        }

        public void setCollapsible(int r1) {
            this.collapsible = r1;
        }

        public void setConfig(String r2) {
            this.config = r2;
            ConfigBean r3 = (ConfigBean) JSON.parseObject(r2, ConfigBean.class);     // Catch: Exception -> L7
            if (r3 == null) goto L10;
            this.configBean = r3;     // Catch: Exception -> L7
            return;
        L10:
            return;
        }

        public void setConfigBean(ConfigBean r1) {
            this.configBean = r1;
        }

        public void setCountdown_time(int r1) {
            this.countdown_time = r1;
        }

        public void setCustomClassName(String r1) {
            this.customClassName = r1;
        }

        public void setDirection(int r1) {
            this.direction = r1;
        }

        public void setDraw_type(int r1) {
            this.draw_type = r1;
        }

        public void setEcpm(double r1) {
            this.ecpm = r1;
        }

        public void setEcpmLevel(int r1) {
            this.ecpmLevel = r1;
        }

        public void setEcpmPrecision(String r1) {
            this.ecpmPrecision = r1;
        }

        public void setEcpm_cny(double r1) {
            this.ecpm_cny = r1;
        }

        public void setFrequency(FrequencyBean r1) {
            this.frequency = r1;
        }

        public void setFull_screen_video(int r1) {
            this.full_screen_video = r1;
        }

        public void setId(String r1) {
            this.id = r1;
        }

        public void setImp(List<?> r1) {
            this.imp = r1;
        }

        public void setInit_no_callback(String r1) {
            this.init_no_callback = r1;
        }

        public void setIs_adx(int r1) {
            this.is_adx = r1;
        }

        public void setIs_closable(int r1) {
            this.is_closable = r1;
        }

        public void setIs_main_thread(int r1) {
            this.is_main_thread = r1;
        }

        public void setIs_native(int r1) {
            this.is_native = r1;
        }

        public void setIs_skipable(int r1) {
            this.is_skipable = r1;
        }

        public void setIs_template_rendering(int r1) {
            this.is_template_rendering = r1;
        }

        public void setLoadTimeout(float r1) {
            this.loadTimeout = r1;
        }

        public void setMdn(String r1) {
            this.mdn = r1;
        }

        public void setName(String r1) {
            this.name = r1;
        }

        public void setNew_sort_type(int r1) {
            this.new_sort_type = r1;
        }

        public void setPayLoadInfo(BiddingResponse.PayLoadInfo r1) {
            this.payLoadInfo = r1;
        }

        public void setPayloadTimeout(long r1) {
            this.payloadTimeout = r1;
        }

        public void setPlacement_ad_type(int r1) {
            this.placement_ad_type = r1;
        }

        public void setPopconfirm(int r1) {
            this.popconfirm = r1;
        }

        public void setReq(List<?> r1) {
            this.req = r1;
        }

        public void setRequest_agent(String r1) {
            this.request_agent = r1;
        }

        public void setRequest_interval_config(IntervalBean r1) {
            this.request_interval_config = r1;
        }

        public void setSigmob_type(int r1) {
            this.sigmob_type = r1;
        }

        public void setSkip_time(int r1) {
            this.skip_time = r1;
        }

        public void setTPbidid(String r1) {
            this.tpbidid = r1;
        }

        public void setVideoFin(String r1) {
            this.videoFin = r1;
        }

        public void setVideo_max_time(int r1) {
            this.video_max_time = r1;
        }

        public void setVideo_mute(int r1) {
            this.video_mute = r1;
        }

        public void setVideo_protocol(int r1) {
            this.video_protocol = r1;
        }

        public void setZoom_out(int r1) {
            this.zoom_out = r1;
        }
    }

    public ConfigResponse() {
        this.hbCacheNum = 1;
    }

    public String getAdType() {
        return this.adType;
    }

    public int getAd_fill_callback() {
        return this.ad_fill_callback;
    }

    public String getAdcolonyZ() {
        return this.adcolonyZ;
    }

    public float getBiddingTimeout() {
        return this.biddingTimeout;
    }

    public ArrayList<WaterfallBean> getBiddingwaterfall() {
        return this.biddingwaterfall;
    }

    public float getBottomWaitTime() {
        return this.bottomWaitTime;
    }

    public ArrayList<WaterfallBean> getBottomwaterfall() {
        return this.bottomwaterfall;
    }

    public String getBucket_id() {
        return this.bucket_id;
    }

    public ArrayList<WaterfallBean> getC2sbiddingwaterfall() {
        return this.c2sbiddingwaterfall;
    }

    public int getCacheNum() {
        return this.cacheNum;
    }

    public String getCode() {
        return this.code;
    }

    public int getCountdown_time() {
        return this.countdown_time;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCurrency() {
        return this.currency;
    }

    public int getExpires() {
        return this.expires;
    }

    public FrequencyBean getFrequency() {
        return this.frequency;
    }

    public int getHbCacheNum() {
        return this.hbCacheNum;
    }

    public int getIs_hybrid_setup() {
        return this.is_hybrid_setup;
    }

    public int getIs_nothing() {
        return this.is_nothing;
    }

    public int getIs_server_callback() {
        return this.is_server_callback;
    }

    public int getIs_server_imp_callback() {
        return this.is_server_imp_callback;
    }

    public int getIs_skip() {
        return this.is_skip;
    }

    public int getIs_test_mode() {
        return this.is_test_mode;
    }

    public long getLoadFailedInterval() {
        return this.loadFailedInterval;
    }

    public float getLoadMaxWaitTime() {
        return this.loadMaxWaitTime;
    }

    public int getMinCache() {
        return this.minCache;
    }

    public int getNobid() {
        return this.nobid;
    }

    public int getOpen_auto_load() {
        return this.open_auto_load;
    }

    public int getParallel_num() {
        return this.parallel_num;
    }

    public long getRefreshTime() {
        long r0 = this.refreshTime;
        if (r0 != 6553560) goto L6;
        return -1;
    L6:
        return r0;
    }

    public ReloadBean getReload_config() {
        return this.reload_config;
    }

    public long getResp_time() {
        return this.resp_time;
    }

    public String getResp_uid() {
        return this.resp_uid;
    }

    public RewardedInfoBean getRewardedInfo() {
        return this.rewardedInfo;
    }

    public List<ScencesBean> getScences() {
        return this.scences;
    }

    public int getSecType() {
        return this.secType;
    }

    public String getSegment_id() {
        return this.segment_id;
    }

    public int getSkip_time() {
        return this.skip_time;
    }

    public int getStatus() {
        return this.status;
    }

    public UvaEcpmBean getUva_config() {
        return this.uva_config;
    }

    public ArrayList<WaterfallBean> getWaterfall() {
        return this.waterfall;
    }

    public void setAdType(String r1) {
        this.adType = r1;
    }

    public void setAd_fill_callback(int r1) {
        this.ad_fill_callback = r1;
    }

    public void setAdcolonyZ(String r1) {
        this.adcolonyZ = r1;
    }

    public void setBiddingTimeout(float r1) {
        this.biddingTimeout = r1;
    }

    public void setBiddingwaterfall(ArrayList<WaterfallBean> r1) {
        this.biddingwaterfall = r1;
    }

    public void setBottomWaitTime(float r1) {
        this.bottomWaitTime = r1;
    }

    public void setBottomwaterfall(ArrayList<WaterfallBean> r1) {
        this.bottomwaterfall = r1;
    }

    public void setBucket_id(String r1) {
        this.bucket_id = r1;
    }

    public void setC2sbiddingwaterfall(ArrayList<WaterfallBean> r1) {
        this.c2sbiddingwaterfall = r1;
    }

    public void setCacheNum(int r1) {
        this.cacheNum = r1;
    }

    public void setCode(String r1) {
        this.code = r1;
    }

    public void setCountdown_time(int r1) {
        this.countdown_time = r1;
    }

    public void setCreateTime(long r1) {
        this.createTime = r1;
    }

    public void setCurrency(String r1) {
        this.currency = r1;
    }

    public void setExpires(int r1) {
        this.expires = r1;
    }

    public void setFrequency(FrequencyBean r1) {
        this.frequency = r1;
    }

    public void setHbCacheNum(int r1) {
        this.hbCacheNum = r1;
    }

    public void setIs_hybrid_setup(int r1) {
        this.is_hybrid_setup = r1;
    }

    public void setIs_nothing(int r1) {
        this.is_nothing = r1;
    }

    public void setIs_server_callback(int r1) {
        this.is_server_callback = r1;
    }

    public void setIs_server_imp_callback(int r1) {
        this.is_server_imp_callback = r1;
    }

    public void setIs_skip(int r1) {
        this.is_skip = r1;
    }

    public void setIs_test_mode(int r1) {
        this.is_test_mode = r1;
    }

    public void setLoadFailedInterval(long r1) {
        this.loadFailedInterval = r1;
    }

    public void setLoadMaxWaitTime(float r1) {
        this.loadMaxWaitTime = r1;
    }

    public void setMinCache(int r1) {
        this.minCache = r1;
    }

    public void setNobid(int r1) {
        this.nobid = r1;
    }

    public void setOpen_auto_load(int r1) {
        this.open_auto_load = r1;
    }

    public void setParallel_num(int r1) {
        this.parallel_num = r1;
    }

    public void setRefreshTime(long r1) {
        this.refreshTime = r1;
    }

    public void setReload_config(ReloadBean r1) {
        this.reload_config = r1;
    }

    public void setResp_time(long r1) {
        this.resp_time = r1;
    }

    public void setResp_uid(String r1) {
        this.resp_uid = r1;
    }

    public void setRewardedInfo(RewardedInfoBean r1) {
        this.rewardedInfo = r1;
    }

    public void setScences(List<ScencesBean> r1) {
        this.scences = r1;
    }

    public void setSecType(int r1) {
        this.secType = r1;
    }

    public void setSegment_id(String r1) {
        this.segment_id = r1;
    }

    public void setSkip_time(int r1) {
        this.skip_time = r1;
    }

    public void setStatus(int r1) {
        this.status = r1;
    }

    public void setUva_config(UvaEcpmBean r1) {
        this.uva_config = r1;
    }

    public void setWaterfall(ArrayList<WaterfallBean> r1) {
        this.waterfall = r1;
    }
}
