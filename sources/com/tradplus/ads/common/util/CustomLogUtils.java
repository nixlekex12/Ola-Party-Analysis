package com.tradplus.ads.common.util;

import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.common.TPDataManager;

/* JADX INFO: loaded from: classes4.dex */
public class CustomLogUtils {
    private static CustomLogUtils instance = null;
    private static boolean isLogCNLanguage = true;

    public static final enum TradPlusLog extends Enum<TradPlusLog> {
        private static final /* synthetic */ TradPlusLog[] $VALUES = null;
        public static final TradPlusLog ABC = null;
        public static final TradPlusLog ADAPTER_CONFIG_ERROR = null;
        public static final TradPlusLog ADAPTER_INTERNAL_ERROR = null;
        public static final TradPlusLog ADVERTIDING_ID = null;
        public static final TradPlusLog ALLRETRYLOADFAILED = null;
        public static final TradPlusLog APPID_EMPTY = null;
        public static final TradPlusLog APPID_MATCH_ADUNITAD = null;
        public static final TradPlusLog APPID_MATCH_PACKAGE = null;
        public static final TradPlusLog AUTHUID = null;
        public static final TradPlusLog AUTOLOAD_ADCLOSED = null;
        public static final TradPlusLog AUTOLOAD_ALLFAILED = null;
        public static final TradPlusLog AUTOLOAD_BEGIN = null;
        public static final TradPlusLog AUTOLOAD_CHECK_EXPIRED = null;
        public static final TradPlusLog AUTOLOAD_CONFIG_FAILED = null;
        public static final TradPlusLog AUTOLOAD_ISRADEYFALSE = null;
        public static final TradPlusLog AUTORELOAD_BEGIN = null;
        public static final TradPlusLog BIDDING_END_ACTION = null;
        public static final TradPlusLog BIDDING_START_ACTION = null;
        public static final TradPlusLog BIDDING_WATERFALL_NOTHING = null;
        public static final TradPlusLog CCPA = null;
        public static final TradPlusLog CHECK_FROM_CACHE = null;
        public static final TradPlusLog CLICK_NETWORK = null;
        public static final TradPlusLog CLOSED_NETWORK = null;
        public static final TradPlusLog CLOSE_AUTOLOAD = null;
        public static final TradPlusLog CLOSE_BANNER_CLICK_REFRESH = null;
        public static final TradPlusLog CONFIRM_UH_VIEW_AD = null;
        public static final TradPlusLog COPPA = null;
        public static final TradPlusLog DESTORY = null;
        public static final TradPlusLog DEVICE_ID = null;
        public static final TradPlusLog GDPR = null;
        public static final TradPlusLog GET_NETWORK_SUCCESS = null;
        public static final TradPlusLog ISBR = null;
        public static final TradPlusLog ISCA = null;
        public static final TradPlusLog ISEU = null;
        public static final TradPlusLog ISLOADING = null;
        public static final TradPlusLog ISREADY_ACTION = null;
        public static final TradPlusLog IS_APPLICATION_CONTEXT = null;
        public static final TradPlusLog IS_OPEN_REFRESH = null;
        public static final TradPlusLog LOADADFAILEDINTERVAL = null;
        public static final TradPlusLog LOADADFAILEDNOCONNECTION = null;
        public static final TradPlusLog LOAD_ACTION = null;
        public static final TradPlusLog LOAD_ADAPTER = null;
        public static final TradPlusLog LOAD_ADAPTER_EXCEPTION = null;
        public static final TradPlusLog LOAD_FAILED_ADFULL = null;
        public static final TradPlusLog LOAD_FAILED_CONFIG = null;
        public static final TradPlusLog LOAD_FAILED_FREQUENCYLIMIT = null;
        public static final TradPlusLog LOAD_FAILED_HASCACHE = null;
        public static final TradPlusLog LOAD_FAILED_NOTHING = null;
        public static final TradPlusLog LOAD_FAILED_NULL_UNITID = null;
        public static final TradPlusLog LOAD_LOADING_ADS = null;
        public static final TradPlusLog LOAD_NETWORK_FAILED = null;
        public static final TradPlusLog LOAD_NETWORK_SUCCESS = null;
        public static final TradPlusLog LOAD_NETWORK_TIME_OUT_FAILDED = null;
        public static final TradPlusLog LOAD_NETWORK_TIME_OUT_SUCCESS = null;
        public static final TradPlusLog LOAD_NORMAL_WATERFALL_HAS_NO_SIZE = null;
        public static final TradPlusLog LOAD_START = null;
        public static final TradPlusLog LOAD_TIMEOUT = null;
        public static final TradPlusLog NETWORK_FREQUENCYLIMIT = null;
        public static final TradPlusLog NETWORK_STATE = null;
        public static final TradPlusLog NOTFOUNT_ADAPTER = null;
        public static final TradPlusLog NOT_BIDDING_BY_AUTOLOAD_OPEN = null;
        public static final TradPlusLog OPEN_AUTOLOAD = null;
        public static final TradPlusLog OPEN_NOTFOUNT_ADAPTER = null;
        public static final TradPlusLog OPEN_TEST_DEVICE_MODE = null;
        public static final TradPlusLog REFRESH_TIME = null;
        public static final TradPlusLog RELOAD_INTO_SCENE = null;
        public static final TradPlusLog RETRYLOADFAILED = null;
        public static final TradPlusLog REWARD_ACTION = null;
        public static final TradPlusLog SAVE_NETWORK_SUCCESS = null;
        public static final TradPlusLog SDK_INIT_FAILED = null;
        public static final TradPlusLog SDK_INIT_START = null;
        public static final TradPlusLog SDK_INIT_SUCCESS = null;
        public static final TradPlusLog SEGENMENT_TAG = null;
        public static final TradPlusLog SHOW_ACTION = null;
        public static final TradPlusLog SHOW_ERROR = null;
        public static final TradPlusLog SHOW_NETWORK = null;
        public static final TradPlusLog SHOW_NETWORK_EXCEPTION = null;
        public static final TradPlusLog TPTESTMODE_ADSOURCE_NAME = null;
        public static final TradPlusLog TPTESTMODE_ADSOURCE_PID = null;
        public static final TradPlusLog TPTESTMODE_ON = null;
        public static final TradPlusLog TPTESTMODE_TPYE = null;
        public static final TradPlusLog TP_VERSION = null;
        public static final TradPlusLog UNITID_INIT_FAILED = null;
        public static final TradPlusLog UNITID_INIT_SUCCESS = null;
        public static final TradPlusLog UNITYID_MATCH_ADSOURCEID = null;
        private String message;

        private static /* synthetic */ TradPlusLog[] $values() {
            return new TradPlusLog[]{SDK_INIT_START, SDK_INIT_SUCCESS, SDK_INIT_FAILED, TP_VERSION, OPEN_TEST_DEVICE_MODE, UNITID_INIT_SUCCESS, UNITID_INIT_FAILED, LOAD_FAILED_NULL_UNITID, LOAD_NETWORK_SUCCESS, LOAD_NETWORK_TIME_OUT_SUCCESS, LOAD_NETWORK_TIME_OUT_FAILDED, SAVE_NETWORK_SUCCESS, GET_NETWORK_SUCCESS, CHECK_FROM_CACHE, LOAD_NETWORK_FAILED, CLOSED_NETWORK, SHOW_ERROR, CLICK_NETWORK, LOAD_START, NOT_BIDDING_BY_AUTOLOAD_OPEN, LOAD_FAILED_NOTHING, LOAD_FAILED_CONFIG, LOAD_FAILED_ADFULL, LOAD_FAILED_HASCACHE, LOAD_FAILED_FREQUENCYLIMIT, NETWORK_FREQUENCYLIMIT, LOAD_NORMAL_WATERFALL_HAS_NO_SIZE, LOAD_LOADING_ADS, LOAD_TIMEOUT, LOAD_ADAPTER, LOAD_ADAPTER_EXCEPTION, ADAPTER_CONFIG_ERROR, NOTFOUNT_ADAPTER, OPEN_NOTFOUNT_ADAPTER, ADAPTER_INTERNAL_ERROR, SHOW_NETWORK, SHOW_NETWORK_EXCEPTION, LOAD_ACTION, SHOW_ACTION, RELOAD_INTO_SCENE, ISREADY_ACTION, CONFIRM_UH_VIEW_AD, OPEN_AUTOLOAD, AUTOLOAD_BEGIN, AUTORELOAD_BEGIN, IS_APPLICATION_CONTEXT, CLOSE_AUTOLOAD, REWARD_ACTION, BIDDING_START_ACTION, BIDDING_WATERFALL_NOTHING, BIDDING_END_ACTION, REFRESH_TIME, IS_OPEN_REFRESH, CLOSE_BANNER_CLICK_REFRESH, ISLOADING, DESTORY, COPPA, GDPR, NETWORK_STATE, CCPA, AUTHUID, UNITYID_MATCH_ADSOURCEID, APPID_MATCH_PACKAGE, APPID_MATCH_ADUNITAD, ISEU, ISCA, ISBR, ALLRETRYLOADFAILED, RETRYLOADFAILED, ABC, LOADADFAILEDINTERVAL, LOADADFAILEDNOCONNECTION, AUTOLOAD_ADCLOSED, AUTOLOAD_CONFIG_FAILED, AUTOLOAD_ISRADEYFALSE, AUTOLOAD_ALLFAILED, AUTOLOAD_CHECK_EXPIRED, ADVERTIDING_ID, DEVICE_ID, SEGENMENT_TAG, TPTESTMODE_ON, TPTESTMODE_TPYE, TPTESTMODE_ADSOURCE_PID, TPTESTMODE_ADSOURCE_NAME, APPID_EMPTY};
        }

        static {
            SDK_INIT_START = new TradPlusLog("SDK_INIT_START", 0, "Start SDK Init,versionCode：@SDK开始初始化,版本为");
            SDK_INIT_SUCCESS = new TradPlusLog("SDK_INIT_SUCCESS", 1, "SDK Initialized.@SDK初始化成功。");
            SDK_INIT_FAILED = new TradPlusLog("SDK_INIT_FAILED", 2, "SDK Init Failed.@SDK初始化失败。");
            TP_VERSION = new TradPlusLog("TP_VERSION", 3, "SDK VersionCode:@SDK版本号:");
            OPEN_TEST_DEVICE_MODE = new TradPlusLog("OPEN_TEST_DEVICE_MODE", 4, "TestMode is open(not test mode,please remove TestDevice(true) when the app online app market)@测试设备模式已开启(非测试模式，上线需移除TestDevice(true))");
            UNITID_INIT_SUCCESS = new TradPlusLog("UNITID_INIT_SUCCESS", 5, "UnitID Init success.@广告位初始化成功。");
            UNITID_INIT_FAILED = new TradPlusLog("UNITID_INIT_FAILED", 6, "UnitID Init failed.@广告位初始化失败。");
            LOAD_FAILED_NULL_UNITID = new TradPlusLog("LOAD_FAILED_NULL_UNITID", 7, "Load Failed,ths unitId is null.@加载失败，广告位ID为空。");
            LOAD_NETWORK_SUCCESS = new TradPlusLog("LOAD_NETWORK_SUCCESS", 8, "Load Success.@广告源加载成功。");
            LOAD_NETWORK_TIME_OUT_SUCCESS = new TradPlusLog("LOAD_NETWORK_TIME_OUT_SUCCESS", 9, "Load Network Timeout Success.@请求超时时长后,广告源加载成功。");
            LOAD_NETWORK_TIME_OUT_FAILDED = new TradPlusLog("LOAD_NETWORK_TIME_OUT_FAILDED", 10, "Load Network Timeout Failed.@请求超时时长后,广告源加载失败。");
            SAVE_NETWORK_SUCCESS = new TradPlusLog("SAVE_NETWORK_SUCCESS", 11, "Save Cache Success.@保存广告到缓存中。");
            GET_NETWORK_SUCCESS = new TradPlusLog("GET_NETWORK_SUCCESS", 12, "Get Ad From Cache.@从缓存中取出广告。");
            CHECK_FROM_CACHE = new TradPlusLog("CHECK_FROM_CACHE", 13, "Check for available ads.@检查是否有可用广告。");
            LOAD_NETWORK_FAILED = new TradPlusLog("LOAD_NETWORK_FAILED", 14, "Load failed.@广告源加载失败。");
            CLOSED_NETWORK = new TradPlusLog("CLOSED_NETWORK", 15, "Closed Ad.@广告源关闭。");
            SHOW_ERROR = new TradPlusLog("SHOW_ERROR", 16, "Show failed.@广告源展示失败。");
            CLICK_NETWORK = new TradPlusLog("CLICK_NETWORK", 17, "Click Ad.@广告源被点击");
            LOAD_START = new TradPlusLog("LOAD_START", 18, "Load Start.@广告源加载开始。");
            NOT_BIDDING_BY_AUTOLOAD_OPEN = new TradPlusLog("NOT_BIDDING_BY_AUTOLOAD_OPEN", 19, "Autoload is open,bidding price unable to take effect .@自动加载已开启，无法生效动态底价");
            LOAD_FAILED_NOTHING = new TradPlusLog("LOAD_FAILED_NOTHING", 20, "Waterfall bean is null.@waterfall下发配置为空");
            LOAD_FAILED_CONFIG = new TradPlusLog("LOAD_FAILED_CONFIG", 21, "Response is null,can not load config.\n（1）You need to check whether the test devices network is normal\n（2）See the integration document for adding proguard, and whether the proguard takes effect\n（3）AdUnitId is wrong \n（4）You need to check whether the third-party network is configured correctly under the adUnitId \n AdUnitID :@ Response为空。\n（1）adUnitId填入是否正确,例如:adUnitId错误；\n（2）检查TradPlus后台对应广告位是否配置了广告源；\n（3）广告位ID错误；\n（4）海外Bidding，请求网络可以访问国内流量，服务器不下发配置；\n（5）根据集成文档查看是否添加混淆，以及混淆是否生效。\n 广告源广告位ID为");
            LOAD_FAILED_ADFULL = new TradPlusLog("LOAD_FAILED_ADFULL", 22, "Load failed,Ad source is full.@广告源加载失败。广告源已满");
            LOAD_FAILED_HASCACHE = new TradPlusLog("LOAD_FAILED_HASCACHE", 23, "Load failed.Has ad cache but not show.@广告源加载失败。上次加载成功还没有展示");
            LOAD_FAILED_FREQUENCYLIMIT = new TradPlusLog("LOAD_FAILED_FREQUENCYLIMIT", 24, "Load failed,Frequency limit.@广告源加载失败。频次限制。");
            NETWORK_FREQUENCYLIMIT = new TradPlusLog("NETWORK_FREQUENCYLIMIT", 25, "NetWork is frequency limit.@广告平台被频次限制。");
            LOAD_NORMAL_WATERFALL_HAS_NO_SIZE = new TradPlusLog("LOAD_NORMAL_WATERFALL_HAS_NO_SIZE", 26, "Normal waterfall all remove because unsatisfied the bid price.@普通waterfall因设置底价，未满足底价价格，被全部移除");
            LOAD_LOADING_ADS = new TradPlusLog("LOAD_LOADING_ADS", 27, "is Loading.@正在加载。");
            LOAD_TIMEOUT = new TradPlusLog("LOAD_TIMEOUT", 28, "Loading time out.@加载超时。");
            LOAD_ADAPTER = new TradPlusLog("LOAD_ADAPTER", 29, "Attempting to invoke custom event:@准备加载");
            LOAD_ADAPTER_EXCEPTION = new TradPlusLog("LOAD_ADAPTER_EXCEPTION", 30, "Loading a custom event interstitial threw an exception:@加载adapter文件发生错误：");
            ADAPTER_CONFIG_ERROR = new TradPlusLog("ADAPTER_CONFIG_ERROR", 31, "Adapter get config error:@在Adapter中获取配置文件发生错误：");
            NOTFOUNT_ADAPTER = new TradPlusLog("NOTFOUNT_ADAPTER", 32, "Couldn't locate or instantiate custom event.@找不到对应的三方Adapter文件:\n请开发者检查广告位配置，并根据自动打包平台正确引入三方Adapter。");
            OPEN_NOTFOUNT_ADAPTER = new TradPlusLog("OPEN_NOTFOUNT_ADAPTER", 33, "Couldn't locate or instantiate custom event.@初始化广告源，找不到:");
            ADAPTER_INTERNAL_ERROR = new TradPlusLog("ADAPTER_INTERNAL_ERROR", 34, "Request Ad failed: @请求三方失败。");
            SHOW_NETWORK = new TradPlusLog("SHOW_NETWORK", 35, "Show network.@播放广告源。");
            SHOW_NETWORK_EXCEPTION = new TradPlusLog("SHOW_NETWORK_EXCEPTION", 36, "Showing a custom event interstitial threw an exception.@播放广告发生错误");
            LOAD_ACTION = new TradPlusLog("LOAD_ACTION", 37, "Load Action.@加载广告触发");
            SHOW_ACTION = new TradPlusLog("SHOW_ACTION", 38, "Show Action.@播放广告触发");
            RELOAD_INTO_SCENE = new TradPlusLog("RELOAD_INTO_SCENE", 39, "Force relaoad into the ad scene.@广告场景触发强制加载");
            ISREADY_ACTION = new TradPlusLog("ISREADY_ACTION", 40, "IsReady Action.@IsReady方法触发");
            CONFIRM_UH_VIEW_AD = new TradPlusLog("CONFIRM_UH_VIEW_AD", 41, "In Ads scene.@到达广告场景");
            OPEN_AUTOLOAD = new TradPlusLog("OPEN_AUTOLOAD", 42, "Auto Load is open.@自动加载启动。");
            AUTOLOAD_BEGIN = new TradPlusLog("AUTOLOAD_BEGIN", 43, "Auto Load beginning.@自动加载开始轮询。");
            AUTORELOAD_BEGIN = new TradPlusLog("AUTORELOAD_BEGIN", 44, "Auto ReLoad beginning.@自动强制加载开始轮询。");
            IS_APPLICATION_CONTEXT = new TradPlusLog("IS_APPLICATION_CONTEXT", 45, "create unitId used a application context.@初始化广告位时使用的是Application的context对象。");
            CLOSE_AUTOLOAD = new TradPlusLog("CLOSE_AUTOLOAD", 46, "AutoLoad close.@自动加载关闭.");
            REWARD_ACTION = new TradPlusLog("REWARD_ACTION", 47, "Rewarded.@奖励回调。");
            BIDDING_START_ACTION = new TradPlusLog("BIDDING_START_ACTION", 48, "Bidding Start.@实时竞价开始。");
            BIDDING_WATERFALL_NOTHING = new TradPlusLog("BIDDING_WATERFALL_NOTHING", 49, "Bidding Failed, there are no waterfall available.\n（1）You need to check whether the third-party network is configured correctly under the adUnitId.\n（2）Overseas Bidding will only be issued when the IP is overseas. AdUnitID :@Bidding失败，没有其他可以请求的waterfall。\n（1）需要检查广告位下是否正确配置广告源；\n（2）海外Bidding仅在IP为海外时才会下发，网络也会导致拉取失败; \n（3）开发者需监听onBiddingEnd的listener，查看详细信息。广告位ID为");
            BIDDING_END_ACTION = new TradPlusLog("BIDDING_END_ACTION", 50, "Bidding End.@实时竞价结束。");
            REFRESH_TIME = new TradPlusLog("REFRESH_TIME", 51, "Banner Refreshtime start.@横幅广告开启自动刷新");
            IS_OPEN_REFRESH = new TradPlusLog("IS_OPEN_REFRESH", 52, "Is Open AutoRefresh@是否开启自动刷新");
            CLOSE_BANNER_CLICK_REFRESH = new TradPlusLog("CLOSE_BANNER_CLICK_REFRESH", 53, "Close Banner Click AutoRefresh@关闭横幅点击刷新");
            ISLOADING = new TradPlusLog("ISLOADING", 54, "in bidding & loading now.@正在实时竞价并且发起加载广告中");
            DESTORY = new TradPlusLog("DESTORY", 55, "TradPlus AdUnitId Destory.@广告位对象被销毁");
            COPPA = new TradPlusLog("COPPA", 56, "Set COPPA data.@设置COPPA参数");
            GDPR = new TradPlusLog("GDPR", 57, "Set GDPR data.@设置GDPR参数");
            NETWORK_STATE = new TradPlusLog("NETWORK_STATE", 58, "The network is in China:@网络归属地是否在中国:");
            CCPA = new TradPlusLog("CCPA", 59, "Set CCPA data.@设置CCPA参数");
            AUTHUID = new TradPlusLog("AUTHUID", 60, "Set auth uid data.@设置auth uid 权限");
            UNITYID_MATCH_ADSOURCEID = new TradPlusLog("UNITYID_MATCH_ADSOURCEID", 61, "Unit Id not match adSource Id.@广告场景Id填写错误或者广告场景Id不属于该广告位Id");
            APPID_MATCH_PACKAGE = new TradPlusLog("APPID_MATCH_PACKAGE", 62, "AppId not match this package.@AppId与包名不匹配");
            APPID_MATCH_ADUNITAD = new TradPlusLog("APPID_MATCH_ADUNITAD", 63, "AppId not match this AdUnitID.@AppId与广告位ID不匹配。如果开启了测试模式，可忽略此提醒。");
            ISEU = new TradPlusLog("ISEU", 64, "Is eu.@欧盟地区:");
            ISCA = new TradPlusLog("ISCA", 65, "Is ca.@加州地区:");
            ISBR = new TradPlusLog("ISBR", 66, "Is Brasil.@巴西地区:");
            ALLRETRYLOADFAILED = new TradPlusLog("ALLRETRYLOADFAILED", 67, "All network retry failed.@重试加载全部广告源失败，达到重试上限");
            RETRYLOADFAILED = new TradPlusLog("RETRYLOADFAILED", 68, "retry failed ,time is @重试加载全部广告源失败，重试次数");
            ABC = new TradPlusLog("ABC", 69, "UnitID Init success.@广告位初始化成功。");
            LOADADFAILEDINTERVAL = new TradPlusLog("LOADADFAILEDINTERVAL", 70, "The last load failed, please try again after 10s.@上一次加载失败，请间隔10s再试。");
            LOADADFAILEDNOCONNECTION = new TradPlusLog("LOADADFAILEDNOCONNECTION", 71, "Please check the network.@请检查网络。");
            AUTOLOAD_ADCLOSED = new TradPlusLog("AUTOLOAD_ADCLOSED", 72, "Ad Closed, Auto start Load Ad.@广告关闭，开始自动加载广告。");
            AUTOLOAD_CONFIG_FAILED = new TradPlusLog("AUTOLOAD_CONFIG_FAILED", 73, "Config Load Failed, Auto start Load Ad.@配置获取失败，开始自动加载广告。");
            AUTOLOAD_ISRADEYFALSE = new TradPlusLog("AUTOLOAD_ISRADEYFALSE", 74, "IsReady failed, Auto start Load Ad.@广告没准备好，开始自动加载广告。");
            AUTOLOAD_ALLFAILED = new TradPlusLog("AUTOLOAD_ALLFAILED", 75, "All ad load failed, Auto start delay Load Ad.@所有源加载失败，开始延迟任务去加载广告。");
            AUTOLOAD_CHECK_EXPIRED = new TradPlusLog("AUTOLOAD_CHECK_EXPIRED", 76, "Check Ad Expired, And start Load Ad.@检查广告有过期，开始补充加载广告。");
            ADVERTIDING_ID = new TradPlusLog("ADVERTIDING_ID", 77, "Publisher Gaid is @该测试机器的Gaid是 ");
            DEVICE_ID = new TradPlusLog("DEVICE_ID", 78, "Publisher TpUserId is @该测试机器的TpUserID是 ");
            SEGENMENT_TAG = new TradPlusLog("SEGENMENT_TAG", 79, "Set CustomSegement.@设置自定义Segement:");
            TPTESTMODE_ON = new TradPlusLog("TPTESTMODE_ON", 80, "----- TradPlus TestMode Is On: -----@----- TradPlus测试模式开启: ----- ");
            TPTESTMODE_TPYE = new TradPlusLog("TPTESTMODE_TPYE", 81, "----- Test AdType: @----- 测试广告类型:");
            TPTESTMODE_ADSOURCE_PID = new TradPlusLog("TPTESTMODE_ADSOURCE_PID", 82, "----- Test Adsource PlacementId: @----- 测试广告源id:");
            TPTESTMODE_ADSOURCE_NAME = new TradPlusLog("TPTESTMODE_ADSOURCE_NAME", 83, "----- Test ChannlName: @----- 测试广告源:");
            APPID_EMPTY = new TradPlusLog("APPID_EMPTY", 84, "Not Initialize the TPSDK.@没有初始化SDK，或初始化SDK在请求广告后调用，请参考文档调用代码");
            $VALUES = $values();
        }

        private TradPlusLog(String r1, int r2, String r3) {
            super(r1, r2);
            this.message = r3;
        }

        static /* synthetic */ String access$000(TradPlusLog r0) {
            return r0.message;
        }

        public static TradPlusLog valueOf(String r1) {
            return (TradPlusLog) Enum.valueOf(TradPlusLog.class, r1);
        }

        public static TradPlusLog[] values() {
            return (TradPlusLog[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.message;
        }
    }

    static {
    }

    public CustomLogUtils() {
    }

    public static CustomLogUtils getInstance() {
        if (instance != null) goto L6;
        initLogLanguage();
        instance = new CustomLogUtils();
    L6:
        return instance;
    }

    private static void initLogLanguage() {
        String r0 = TPDataManager.getInstance().getLanguageCode();     // Catch: Throwable -> L8
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        if (r0.contains("zh") == true) goto L14;
        isLogCNLanguage = false;     // Catch: Throwable -> L8
        return;
    L14:
        return;
    L8:
        th = move-exception;
        th.printStackTrace();
    }

    public boolean isLogCNLanguage() {
        return isLogCNLanguage;
    }

    public void log(TradPlusLog r2) {
        String[] r3 = TradPlusLog.access$000(r2).split("@");
        if (isLogCNLanguage == false) goto L5;
        String r4 = r3[1];
    L6:
        Log.i("TradPlusLog", r4);
        return;
    L5:
        r4 = r3[0];
        goto L6
    }

    public void log(TradPlusLog r3, String r4) {
        String[] r5 = TradPlusLog.access$000(r3).split("@");
        StringBuilder r0 = new StringBuilder();
        if (isLogCNLanguage == false) goto L5;
        String r6 = r5[1];
    L6:
        r0.append(r6);
        r0.append(r4);
        Log.i("TradPlusLog", r0.toString());
        return;
    L5:
        r6 = r5[0];
        goto L6
    }

    public void log(TradPlusLog r3, boolean r4) {
        String[] r5 = TradPlusLog.access$000(r3).split("@");
        StringBuilder r0 = new StringBuilder();
        if (isLogCNLanguage == false) goto L5;
        String r6 = r5[1];
    L6:
        r0.append(r6);
        r0.append(r4);
        Log.i("TradPlusLog", r0.toString());
        return;
    L5:
        r6 = r5[0];
        goto L6
    }

    public void log(String r2, TradPlusLog r3) {
        String[] r4 = TradPlusLog.access$000(r3).split("@");
        StringBuilder r0 = new StringBuilder();
        r0.append(r2);
        if (isLogCNLanguage == false) goto L5;
        String r5 = r4[1];
    L6:
        r0.append(r5);
        Log.i("TradPlusLog", r0.toString());
        return;
    L5:
        r5 = r4[0];
        goto L6
    }

    public void logError(TradPlusLog r2) {
        String[] r3 = TradPlusLog.access$000(r2).split("@");
        if (isLogCNLanguage == false) goto L5;
        String r4 = r3[1];
    L6:
        Log.e("TradPlusLog", r4);
        return;
    L5:
        r4 = r3[0];
        goto L6
    }

    public void logWarn(TradPlusLog r3, String r4) {
        String[] r5 = TradPlusLog.access$000(r3).split("@");
        StringBuilder r0 = new StringBuilder();
        if (isLogCNLanguage == false) goto L5;
        String r6 = r5[1];
    L6:
        r0.append(r6);
        r0.append(r4);
        Log.w("TradPlusLog", r0.toString());
        return;
    L5:
        r6 = r5[0];
        goto L6
    }

    public void setLogCNLanguage(boolean r1) {
        isLogCNLanguage = r1;
    }
}
