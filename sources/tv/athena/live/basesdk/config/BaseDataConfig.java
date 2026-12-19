package tv.athena.live.basesdk.config;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.protobuf.nano.h;
import com.yy.liveplatform.proto.nano.LpfConfig;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.DontObfuscateInterface;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.ILivePlatformService;
import tv.athena.live.utils.k;
import tv.athena.live.utils.l;
import tv.athena.live.utils.m;
import tv.athena.live.utils.w;
import tv.athena.service.api.IMessageCallback;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;
import tv.athena.util.g;

/* JADX INFO: loaded from: classes12.dex */
public class BaseDataConfig {
    private static String A = "ntpHosts";
    private static String B = "beautyConfig";
    private static int C = 8;
    private static int D = 10;
    private static int E = 200;
    private static float F = 0.75f;
    private static int G = 15;
    private static boolean H = false;
    private static String[] I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static boolean f1045J = false;
    private static HashMap<String, String> K = null;
    private static String L = null;
    private static Handler M = null;
    private static long N = 0;
    private static LpfConfig.AudienceStreamStrategy O = null;
    private static DynamicBeautyConfig P = null;
    private static LpfConfig.GetRtcStreamConfigResp Q = null;
    private static String R = null;
    private static e S = null;
    private static ILivePlatformService.CdnDecodeType T = null;
    private static String a = "lpfConfig";
    private static String b = "getConfigByKeys";
    private static String c = "systemNotice";
    private static String d = "channelBroadcastType";
    private static String e = "getAudienceStreamConfig";
    private static String f = "AUDIENCE_STREAM_CONFIG_CACHE";
    private static String g = "rtc_config_cache_";
    private static String h = "getRtcStreamConfig";
    private static String i = "reportLivePublishMediaParamDataCount";
    private static int j = 10;
    private static String k = "reportLivePublishMediaParamTimeout";
    private static String l = "localLivePublishMediaParamCalculateRate";
    private static double m = 0.2d;
    private static String n = "localLivePublishMediaParamCatonCount";
    private static String o = "cdnDomains";
    private static String p = "audienceCatonT1";
    private static String q = "isQuic";
    private static String r = "hardCodecBlackList";
    private static String s = "vodplayerConfigs";
    private static String t = "hiidoUrl";
    private static String u = "frameRate";
    private static String v = "minFrameRate";
    private static String w = "maxFrameProcessTime";
    private static String x = "frameRatio";
    private static String y = "publishQualityCalculatePeriod";
    private static String z = "playTimeDelayEnable";

    public class DynamicBeautyConfig implements DontObfuscateInterface {
        public String md5;
        public String storgePath;
        final /* synthetic */ BaseDataConfig this$0;
        public String url;

        public DynamicBeautyConfig(BaseDataConfig r1) {
        }
    }

    static class a implements IMessageCallback {
        final /* synthetic */ IDataCallback a;

        a(IDataCallback r1) {
            this.a = r1;
        }

        @NotNull
        public LpfConfig.GetConfigByKeysResp a() {
            return new LpfConfig.GetConfigByKeysResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        @NotNull
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            tv.athena.live.utils.a.f("BaseDataConfig", "getConfig error");
            IDataCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.onDataNotAvailable(r3.getResultCode(), r4.getMessage());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfConfig.GetConfigByKeysResp> r11) {
            tv.athena.live.utils.a.f("BaseDataConfig", "configs = " + ((LpfConfig.GetConfigByKeysResp) r11.getMessage()).configs);     // Catch: Throwable -> L45
            if (((LpfConfig.GetConfigByKeysResp) r11.getMessage()).configs != null) goto L6;
            return;
        L6:
            Map<String, String> r12 = ((LpfConfig.GetConfigByKeysResp) r11.getMessage()).configs;     // Catch: Throwable -> L45
            Iterator<String> r1 = r12.keySet().iterator();     // Catch: Throwable -> L45
        L8:
            if (r1.hasNext() == false) goto L12;
            String r2 = r1.next();     // Catch: Throwable -> L45
            if (r2 == BaseDataConfig.b()) goto L8;
            BaseDataConfig.c().put(r2, r12.get(r2));     // Catch: Throwable -> L45
            goto L8
        L12:
            tv.athena.live.utils.a.f("BaseDataConfig", "getConfigByKeys " + BaseDataConfig.c().size());     // Catch: Throwable -> L45
            Iterator r13 = BaseDataConfig.c().keySet().iterator();     // Catch: Throwable -> L45
        L13:
            boolean r3 = false;
            if (r13.hasNext() == false) goto L41;
            String r4 = (String) r13.next();     // Catch: Throwable -> L45
            String r5 = (String) BaseDataConfig.c().get(r4);     // Catch: Throwable -> L45
            tv.athena.live.utils.a.f("BaseDataConfig", "key=" + r4 + " value=" + r5);     // Catch: Throwable -> L45
            if (TextUtils.equals("thunderCustomServiceChannelEnable", r4) == false) goto L22;
            BaseDataConfig.O(Boolean.valueOf(r5).booleanValue());     // Catch: Exception -> L19 Throwable -> L45
        L19:
            e = move-exception;
            tv.athena.live.utils.a.f("BaseDataConfig", "Parsen KEY_THUNDERCUSTOMSERVICECHANNEL_ENABLE: " + e);     // Catch: Throwable -> L45
        L22:
            if (BaseDataConfig.e().equals(r4) == false) goto L33;
            int r6 = Integer.valueOf(r5).intValue();     // Catch: Exception -> L26 Throwable -> L45
        L28:
            if (r6 == (-1)) goto L33;
            BaseDataConfig.N(r6);     // Catch: Throwable -> L45
            if ((System.currentTimeMillis() - BaseDataConfig.f()) >= 3000) goto L33;
            tv.athena.live.basesdk.thunderblotwrapper.e.h.j(r6);     // Catch: Throwable -> L45
            goto L33
        L26:
            e = move-exception;
            tv.athena.live.utils.a.f("BaseDataConfig", "Parsen KEY_MEDIA_AREA: " + e);     // Catch: Throwable -> L45
            r6 = -1;
        L33:
            if (TextUtils.equals(BaseDataConfig.g(), r4) == false) goto L40;
            r3 = Boolean.valueOf(r5).booleanValue();     // Catch: Exception -> L36 Throwable -> L45
        L38:
            if (r3 == false) goto L40;
            k.c();     // Catch: Throwable -> L45
            goto L40
        L36:
            e = move-exception;
            tv.athena.live.utils.a.f("BaseDataConfig", "Parsen KEY_PLAY_TIMEDELAY_ENABLE: " + e);     // Catch: Throwable -> L45
        L40:
            BaseDataConfig.h(r4, r5);     // Catch: Throwable -> L45
            goto L13
        L41:
            IDataCallback r14 = this.a;     // Catch: Throwable -> L45
            if (r14 == null) goto L65;
            r14.onDataLoaded(0);     // Catch: Throwable -> L45
            return;
        L65:
            return;
        L45:
            th = move-exception;
            tv.athena.live.utils.a.f("BaseDataConfig", "e = " + th.toString());
        }
    }

    static class b implements IMessageCallback {
        final /* synthetic */ IDataCallback a;

        b(IDataCallback r1) {
            this.a = r1;
        }

        @NotNull
        public LpfConfig.GetAudienceStreamConfigResp a() {
            return new LpfConfig.GetAudienceStreamConfigResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        @NotNull
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            tv.athena.live.utils.a.f("BaseDataConfig", "getAudienceStreamConfigReq onMessageFail" + r3);
            IDataCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.onDataNotAvailable(r3.getResultCode(), r4.getMessage());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfConfig.GetAudienceStreamConfigResp> r5) {
            int r0 = ((LpfConfig.GetAudienceStreamConfigResp) r5.getMessage()).code;
            LpfConfig.GetAudienceStreamConfigResp r6 = (LpfConfig.GetAudienceStreamConfigResp) r5.getMessage();
            if (r0 != 0) goto L9;
            BaseDataConfig.j(r6.audienceStreamStrategy);
            tv.athena.live.utils.a.f("BaseDataConfig", "getAudienceStreamConfigReq onMessageSuccess " + BaseDataConfig.i());
            String r7 = tv.athena.util.encode.a.f(h.toByteArray(BaseDataConfig.i()), 0);     // Catch: Throwable -> L7
            tv.athena.live.utils.a.f("BaseDataConfig", "getAudienceStreamConfigReq message=" + r7);     // Catch: Throwable -> L7
            tv.athena.util.pref.a.g().d(BaseDataConfig.k(), r7);     // Catch: Throwable -> L7
        L10:
            IDataCallback r8 = this.a;
            if (r8 == null) goto L16;
            r8.onDataLoaded(0);
            return;
        L16:
            return;
        L7:
            th = move-exception;
            tv.athena.live.utils.a.d("BaseDataConfig", "getAudienceStreamConfigReq", th);
            goto L10
        L9:
            tv.athena.live.utils.a.f("BaseDataConfig", "getAudienceStreamConfigReq error " + r6.code);
            goto L10
        }
    }

    static class c implements IMessageCallback {
        final /* synthetic */ IDataCallback a;

        c(IDataCallback r1) {
            this.a = r1;
        }

        @NotNull
        public LpfConfig.GetRtcStreamConfigResp a() {
            return new LpfConfig.GetRtcStreamConfigResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        @NotNull
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            tv.athena.live.utils.a.f("BaseDataConfig", "getRtcStreamConfig onMessageFail" + r3);
            IDataCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.onDataNotAvailable(r3.getResultCode(), r4.getMessage());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfConfig.GetRtcStreamConfigResp> r6) {
            monitor-enter(LpfConfig.GetRtcStreamConfigResp.class);
        L17:
            th = move-exception;
            throw th;
        L5:
            if (((LpfConfig.GetRtcStreamConfigResp) r6.getMessage()).code != 0) goto L11;
            BaseDataConfig.m((LpfConfig.GetRtcStreamConfigResp) r6.getMessage());     // Catch: Throwable -> L17
            tv.athena.live.utils.a.f("BaseDataConfig", "getRtcStreamConfig onMessageSuccess " + BaseDataConfig.l());     // Catch: Throwable -> L17
            String r7 = tv.athena.util.encode.a.f(h.toByteArray(BaseDataConfig.l()), 0);     // Catch: Throwable -> L9
            tv.athena.live.utils.a.f("BaseDataConfig", "getRtcStreamConfig message=" + r7);     // Catch: Throwable -> L9
            tv.athena.util.pref.a.g().d(BaseDataConfig.n() + BaseDataConfig.d(), r7);     // Catch: Throwable -> L9
        L12:
            IDataCallback r8 = this.a;     // Catch: Throwable -> L17
            if (r8 == null) goto L15;
            r8.onDataLoaded(0);     // Catch: Throwable -> L17
        L15:
            monitor-exit(LpfConfig.GetRtcStreamConfigResp.class);     // Catch: Throwable -> L17
            return;
        L9:
            th = move-exception;
            tv.athena.live.utils.a.d("BaseDataConfig", "getRtcStreamConfig", th);     // Catch: Throwable -> L17
            goto L12
        L11:
            tv.athena.live.utils.a.f("BaseDataConfig", "getRtcStreamConfig error " + ((LpfConfig.GetRtcStreamConfigResp) r6.getMessage()).code);     // Catch: Throwable -> L17
            goto L12
        }
    }

    static /* synthetic */ class d {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ILivePlatformService.CdnDecodeType.values().length];
            a = r0;
            r0[ILivePlatformService.CdnDecodeType.HWCODEC.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[ILivePlatformService.CdnDecodeType.SWCODEC.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[ILivePlatformService.CdnDecodeType.UNKOWN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    class e {
    }

    static {
        I = new String[]{"pool.ntp.org", "time.google.com", "time1.google.com", "time.apple.com", "time1.apple.com", "time.windows.com", "time.pool.aliyun.com", "time1.aliyun.com"};
        K = new HashMap();
        L = "thunderMediaArea";
        M = new Handler(Looper.getMainLooper());
        N = 0;
        O = null;
        P = null;
        Q = null;
        T = ILivePlatformService.CdnDecodeType.UNKOWN;
    }

    public static int A() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L6;
        tv.athena.live.utils.a.f("BaseDataConfig", "getMinFrameValue mConfig == null");
        return D;
    L6:
        String r1 = r0.get(v);
        int r2 = D;
        return Integer.valueOf(r1).intValue();
    L9:
        e = move-exception;
        tv.athena.live.utils.a.c("BaseDataConfig", "getMinFrameValue " + e.getMessage());
        return r2;
    }

    public static String B() {
        String[] r0 = L();
        if (r0 != null) goto L5;
    L9:
        String[] r1 = I;
        int r2 = r1.length;
        return r1[new Random().nextInt(r2)];
    L5:
        if (r0.length == 0) goto L9;
        return r0[new Random().nextInt(r0.length)];
    }

    public static int C() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L6;
        tv.athena.live.utils.a.f("BaseDataConfig", "getPublishQualityCalculatePeriod mConfig == null");
        return G;
    L6:
        String r1 = r0.get(y);
        int r2 = G;
        return Integer.valueOf(r1).intValue();
    L9:
        e = move-exception;
        tv.athena.live.utils.a.c("BaseDataConfig", "getPublishQualityCalculatePeriod " + e.getMessage());
        return r2;
    }

    public static void D(IDataCallback<Integer> r4, String r5) {
        if (TextUtils.isEmpty(R) == false) goto L6;
        tv.athena.live.utils.a.f("BaseDataConfig", "getRtcStreamConfig mmUid is empty");
        return;
    L6:
        LpfConfig.GetRtcStreamConfigReq r0 = new LpfConfig.GetRtcStreamConfigReq();
        r0.uid = Long.parseLong(R);     // Catch: Exception -> L9
    L11:
        l.e r1 = new l.e();
        r1.b = h;
        r1.c = a;
        r1.d = r0;
        l.a(r1, r5, true, new c(r4));
        return;
    L9:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "getRtcStreamConfig", e);
        goto L11
    }

    @Nullable
    public static LpfConfig.AudienceStreamStrategy E() {
        if (O != null) goto L13;
        tv.athena.live.utils.a.f("BaseDataConfig", "getStrategy sStrategy  == null");
        String r1 = tv.athena.util.pref.a.g().b(f);
        tv.athena.live.utils.a.f("BaseDataConfig", "message is equal default value " + TextUtils.equals(r1, "Cg8KB2FsaXl1bjEQARgCIAEKCwoDd3MxEAMYAiABCg8KB2FsaXl1bjIQARgCIAEKCwoDd3MyEAMY\nAiABChAKCnNvdXJjZUxpbmUYACAB\n"));
        if (TextUtils.isEmpty(r1) == false) goto L14;
        tv.athena.live.utils.a.f("BaseDataConfig", "getStrategy message is empty use default value");
        r1 = "Cg8KB2FsaXl1bjEQARgCIAEKCwoDd3MxEAMYAiABCg8KB2FsaXl1bjIQARgCIAEKCwoDd3MyEAMY\nAiABChAKCnNvdXJjZUxpbmUYACAB\n";
    L14:
        O = LpfConfig.AudienceStreamStrategy.parseFrom(tv.athena.util.encode.a.a(r1, 0));     // Catch: Exception -> L10
    L10:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "getStrategy error ", e);
        e.printStackTrace();
    L13:
        return O;
    }

    public static HashMap<String, String> F() {
        HashMap<String, String> r2 = K;     // Catch: Exception -> L17
        if (r2 != null) goto L8;
        tv.athena.live.utils.a.f("BaseDataConfig", "getVodConfigs mConfigs == null");     // Catch: Exception -> L17
        return null;
    L8:
        if (r2.containsKey(s) == true) goto L11;
        tv.athena.live.utils.a.f("BaseDataConfig", "getVodConfigs mConfig not contain KEY_VODPLAYER_CONFIGS");     // Catch: Exception -> L17
        return null;
    L11:
        String r3 = K.get(s);     // Catch: Exception -> L17
        if (TextUtils.isEmpty(r3) == false) goto L15;
        tv.athena.live.utils.a.f("BaseDataConfig", "getVodConfigs vodConfig isEmpty or null");     // Catch: Exception -> L17
        return null;
    L15:
        HashMap<String, String> r4 = (HashMap) tv.athena.util.e.a(r3, new HashMap().getClass());     // Catch: Exception -> L17
        tv.athena.live.utils.a.f("BaseDataConfig", "getVodConfigs vodconfigs =" + r4);     // Catch: Exception -> L17
        return r4;
    L17:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "getVodConfigs", e);
        return null;
    }

    public static boolean G() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L6;
        tv.athena.live.utils.a.f("BaseDataConfig", "isExtraRequestUpdateLiveRoomInfo mConfig == null");
        return H;
    L6:
        String r1 = r0.get("extraRequestUpdateLiveRoomInfo");
        boolean r2 = H;
        return Boolean.valueOf(r1).booleanValue();
    L9:
        e = move-exception;
        tv.athena.live.utils.a.c("BaseDataConfig", "isExtraRequestUpdateLiveRoomInfo " + e.getMessage());
        return r2;
    }

    public static boolean H() {
        tv.athena.live.utils.a.f("BaseDataConfig", "isHardCodecBlack mCdnDecodeType =" + T);
        int r0 = d.a[T.ordinal()];
        if (r0 != 1) goto L5;
        return false;
    L5:
        if (r0 != 2) goto L32;
        return true;
    L32:
        HashMap<String, String> r1 = K;     // Catch: Exception -> L27
        if (r1 != null) goto L9;
    L11:
        tv.athena.live.utils.a.f("BaseDataConfig", "use isHardCodecBlack default config  mConfigs =" + K);     // Catch: Exception -> L27
        String r2 = "HUAWEI C8813Q,NX531J,GT-I8552,Lenovo A820t,GT-N8000,2013022,2014811,R823T,N958St,HUAWEI SC-CL00,Lenovo A830,Moto X Pro,GiONEE_E6mini,DOOV_DOOV S1,oppo-x909,X805,M045,M040,M032,M031,M030,GT-I9200,vivo X6Plus D,ASUS_Z00DUO,vivo Y37A,Coolpad A8-930,Meitu M4,Lenovo S898t,vivo Y37,vivo Y28,OPPO A53,R7Plusm,SM-J7108,vivo Y51A,M5s,HM NOTE 1LTE";
    L13:
        if (TextUtils.isEmpty(r2) == false) goto L16;
        tv.athena.live.utils.a.f("BaseDataConfig", "isHardCodecBlack hardcodecBlackList isEmpty or null");     // Catch: Exception -> L27
        return false;
    L16:
        String[] r4 = r2.split(",");     // Catch: Exception -> L27
        if (r4.length != 0) goto L20;
        tv.athena.live.utils.a.f("BaseDataConfig", "isHardCodecBlack hardcodecBlackList value length == 0");     // Catch: Exception -> L27
        return false;
    L20:
        tv.athena.util.a r5 = tv.athena.util.a.a;     // Catch: Exception -> L27
        String r6 = r5.b();     // Catch: Exception -> L27
        String r7 = r5.a();     // Catch: Exception -> L27
        String r8 = r7 + " " + r6;     // Catch: Exception -> L27
        tv.athena.live.utils.a.f("BaseDataConfig", "phonemodel =" + r8 + ",manufacturer = " + r7 + ", phonemodel = " + r6 + ",isHardCodecBlack hardcodecBlackList =" + r2);     // Catch: Exception -> L27
        int r3 = r4.length;     // Catch: Exception -> L27
        int r9 = 0;
    L21:
        if (r9 >= r3) goto L26;
        if (TextUtils.equals(r8, r4[r9]) == true) goto L24;
        r9 = r9 + 1;
        goto L21
    L24:
        return true;
    L26:
        return false;
    L9:
        if (r1.containsKey(r) == false) goto L11;
        tv.athena.live.utils.a.f("BaseDataConfig", "isHardCodecBlack mConfigs != null && mConfigs.containsKey(KEY_HARDCODECBLACK_LIST)");     // Catch: Exception -> L27
        r2 = K.get(r);     // Catch: Exception -> L27
    L27:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "isHardCodecBlack", e);
        return false;
    }

    public static boolean I() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.containsKey(q) == true) goto L14;
        tv.athena.live.utils.a.f("BaseDataConfig", "isQuic  not contain KEY_IS_QUIC");
        return false;
    L14:
        boolean r1 = Boolean.parseBoolean(K.get(q));     // Catch: Exception -> L11
        tv.athena.live.utils.a.f("BaseDataConfig", "isQuic result =" + r1);     // Catch: Exception -> L11
        return r1;
    L11:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "isQuic", e);
        return false;
    }

    public static boolean J() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L5;
    L11:
        tv.athena.live.utils.a.f("BaseDataConfig", "isThunderCustomServiceChannelEnable mConfig == null or not contains KEY_THUNDERCUSTOMSERVICECHANNEL_ENABLE key");
        return m.b.a(g.c, "thunderCustomServiceChannelEnable", true);
    L5:
        if (r0.containsKey("thunderCustomServiceChannelEnable") == false) goto L11;
        return Boolean.valueOf(K.get("thunderCustomServiceChannelEnable")).booleanValue();
    L9:
        e = move-exception;
        tv.athena.live.utils.a.c("BaseDataConfig", "isThunderCustomServiceChannelEnable " + e.getMessage());
        goto L11
    }

    private static /* synthetic */ void K(String r10, String r11) {
        if (TextUtils.equals(B, r10) == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r11) == false) goto L51;
        return;
    L51:
        P = (DynamicBeautyConfig) tv.athena.util.e.a(r11, DynamicBeautyConfig.class);     // Catch: Exception -> L9
    L11:
        DynamicBeautyConfig r12 = P;
        if (r12 != null) goto L14;
    L49:
        tv.athena.live.utils.a.c("BaseDataConfig", "ddownloadBeautyZip config error");
        return;
    L14:
        if (TextUtils.isEmpty(r12.md5) == true) goto L49;
        if (TextUtils.isEmpty(P.url) == true) goto L49;
        m.a r13 = m.b;
        String r2 = r13.b(g.c, B, "");
        String r6 = null;
        if (TextUtils.isEmpty(r2) == false) goto L53;
    L38:
        DynamicBeautyConfig r0 = null;
    L39:
        if (r0 != null) goto L59;
        String r14 = P.md5 + ".zip";
        StringBuilder r1 = new StringBuilder();
        r1.append(tv.athena.live.utils.b.b(g.c));
        String r3 = File.separator;
        r1.append(r3);
        r1.append(tv.athena.live.utils.b.a);
        r1.append(r3);
        r1.append(P.md5);
        String r4 = r1.toString();
        String r5 = tv.athena.live.utils.e.b.b(P.url, r4, r14);
        tv.athena.live.utils.a.f("BaseDataConfig", "filename =" + r14 + ",dir=" + r4 + "path =" + r5);
        r6 = tv.athena.util.encode.b.e(r5);     // Catch: IOException -> L43
    L46:
        if (TextUtils.equals(r6, P.md5) == false) goto L48;
        String r15 = r4 + File.separator + P.md5;
        P.storgePath = r15;
        m.b.d(g.c, B, r11);
        w.b(r5, r15);
        return;
    L48:
        tv.athena.live.utils.a.c("BaseDataConfig", "download file md5 is error");
        tv.athena.util.common.a.d(r4);
        return;
    L43:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "getFileMd5String", e);
        goto L46
    L59:
        return;
    L53:
        r0 = (DynamicBeautyConfig) tv.athena.util.e.a(r2, DynamicBeautyConfig.class);     // Catch: Exception -> L35
        if (r0 == null) goto L39;
        StringBuilder r7 = new StringBuilder();     // Catch: Exception -> L33
        r7.append(tv.athena.live.utils.b.b(g.c));     // Catch: Exception -> L33
        String r8 = File.separator;     // Catch: Exception -> L33
        r7.append(r8);     // Catch: Exception -> L33
        r7.append(tv.athena.live.utils.b.a);     // Catch: Exception -> L33
        r7.append(r8);     // Catch: Exception -> L33
        r7.append(r0.md5);     // Catch: Exception -> L33
        String r9 = r7.toString();     // Catch: Exception -> L33
        String r16 = r9 + r8 + r0.md5 + ".zip";     // Catch: Exception -> L33
        tv.athena.live.utils.a.f("BaseDataConfig", "cacheDir =" + r9 + ",cacheZip =" + r16);     // Catch: Exception -> L33
        if (new File(r16).exists() == true) goto L25;
    L30:
        tv.athena.live.utils.a.f("BaseDataConfig", "cache dir not exist or md5 is error");     // Catch: Exception -> L33
        tv.athena.util.common.a.d(r9);     // Catch: Exception -> L35
        r13.d(g.c, B, "");     // Catch: Exception -> L35
        goto L38
    L25:
        if (TextUtils.equals(tv.athena.util.encode.b.c(r16), P.md5) == false) goto L30;
        if (TextUtils.equals(P.md5, r0.md5) == false) goto L30;
        tv.athena.live.utils.a.f("BaseDataConfig", "not need update use cache");     // Catch: Exception -> L33
        String r17 = r9 + r8 + r0.md5;     // Catch: Exception -> L33
        r0.storgePath = r17;     // Catch: Exception -> L33
        P = r0;     // Catch: Exception -> L33
        tv.athena.util.common.a.d(r17);     // Catch: Exception -> L33
        w.b(r16, r17);     // Catch: Exception -> L33
    L33:
        e = e;
    L37:
        tv.athena.live.utils.a.d("BaseDataConfig", "cacheConfig ", e);
    L35:
        e = e;
        r0 = null;
    L9:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "mDynamicBeautyConfig", e);
        goto L11
    }

    private static String[] L() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L8;
        String r1 = "getNtpHost mConfigs == null";
    L5:
        tv.athena.live.utils.a.f("BaseDataConfig", r1);
        return null;
    L8:
        if (r0.containsKey(A) == true) goto L10;
        r1 = "getNtpHost mConfig not contain KEY_NTP_HOSTS";
        goto L5
    L10:
        String r2 = K.get(A);
        if (TextUtils.isEmpty(r2) == false) goto L13;
        r1 = "getNtpHost ntpHosts isEmpty or null";
        goto L5
    L13:
        String[] r3 = r2.split(",");
        if (r3.length != 0) goto L16;
        r1 = "getNtpHost ntpHosts value length == 0";
        goto L5
    L16:
        return r3;
    }

    public static boolean M() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L8;
        String r1 = "playTimeDelayEnable  mConfigs == null";
    L5:
        tv.athena.live.utils.a.f("BaseDataConfig", r1);
        return false;
    L8:
        if (r0.containsKey(z) == true) goto L15;
        r1 = "playTimeDelayEnable  not contain KEY_PLAY_TIMEDELAY_ENABLE";
        goto L5
    L15:
        boolean r2 = Boolean.parseBoolean(K.get(z));     // Catch: Exception -> L12
        tv.athena.live.utils.a.f("BaseDataConfig", "playTimeDelayEnable result =" + r2);     // Catch: Exception -> L12
        return r2;
    L12:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "playTimeDelayEnable", e);
        return f1045J;
    }

    public static void N(int r3) {
        tv.athena.live.utils.a.f("BaseDataConfig", "saveMediaArea: " + r3);
        m.b.c(g.c, L, r3);
    }

    public static void O(boolean r3) {
        tv.athena.live.utils.a.f("BaseDataConfig", "saveThundercustomservicechannelEnable: " + r3);
        m.b.e(g.c, "thunderCustomServiceChannelEnable", r3);
    }

    public static void P(String r2) {
        tv.athena.live.utils.a.f("BaseDataConfig", "setBroadcastType " + r2);
        K.put(d, r2);
    }

    public static void Q(ILivePlatformService.CdnDecodeType r0) {
        T = r0;
    }

    public static void R(String r0) {
        R = r0;
    }

    public static void S(Context r2, String r3) {
        tv.athena.live.utils.a.f("BaseDataConfig", "updateRtcConfig context = " + r2 + ",defaultRtcConfigPath = " + r3);
        String r4 = tv.athena.live.utils.c.b(r2, r3);     // Catch: Exception -> L7
        tv.athena.live.utils.a.f("BaseDataConfig", "updateRtcConfig result = " + r4);     // Catch: Exception -> L7
        if (TextUtils.isEmpty(r4) == true) goto L12;
        S = (e) tv.athena.util.e.a(r4, e.class);     // Catch: Exception -> L7
        tv.athena.live.utils.a.f("BaseDataConfig", "updateRtcConfig mDefaultRtcConfig =" + S);     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "updateRtcConfig", e);
    }

    public static /* synthetic */ void a(String r0, String r1) {
        K(r0, r1);
    }

    static /* synthetic */ String b() {
        return d;
    }

    static /* synthetic */ HashMap c() {
        return K;
    }

    static /* synthetic */ String d() {
        return R;
    }

    static /* synthetic */ String e() {
        return L;
    }

    static /* synthetic */ long f() {
        return N;
    }

    static /* synthetic */ String g() {
        return z;
    }

    static /* synthetic */ void h(String r0, String r1) {
        o(r0, r1);
    }

    static /* synthetic */ LpfConfig.AudienceStreamStrategy i() {
        return O;
    }

    static /* synthetic */ LpfConfig.AudienceStreamStrategy j(LpfConfig.AudienceStreamStrategy r0) {
        O = r0;
        return r0;
    }

    static /* synthetic */ String k() {
        return f;
    }

    static /* synthetic */ LpfConfig.GetRtcStreamConfigResp l() {
        return Q;
    }

    static /* synthetic */ LpfConfig.GetRtcStreamConfigResp m(LpfConfig.GetRtcStreamConfigResp r0) {
        Q = r0;
        return r0;
    }

    static /* synthetic */ String n() {
        return g;
    }

    private static void o(final String r2, final String r3) {
        tv.athena.live.utils.e.b.c(new tv.athena.live.basesdk.config.b(r2, r3));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "DynamicBeautyConfig parse", e);
    }

    public static void p(IDataCallback<Integer> r2, String r3) {
        l.e r0 = new l.e();
        r0.b = e;
        r0.c = a;
        r0.d = new LpfConfig.GetAudienceStreamConfigReq();
        l.a(r0, r3, true, new b(r2));
    }

    public static String q() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get(d);
    }

    public static String[] r() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L8;
        String r1 = "getCdnDomain mConfigs == null";
    L5:
        tv.athena.live.utils.a.f("BaseDataConfig", r1);
        return null;
    L8:
        if (r0.containsKey(o) == true) goto L10;
        r1 = "getCdnDomain mConfig not contain cdnDomains";
        goto L5
    L10:
        String r2 = K.get(o);
        if (TextUtils.isEmpty(r2) == false) goto L13;
        r1 = "getCdnDomain domainVal isEmpty or null";
        goto L5
    L13:
        String[] r3 = r2.split(",");
        if (r3.length != 0) goto L16;
        r1 = "getCdnDomain domainVal value length == 0";
        goto L5
    L16:
        return r3;
    }

    public static void s(String r6, IDataCallback<Integer> r7, String r8) {
        tv.athena.live.utils.a.f("BaseDataConfig", "getConfigByKeys uid=" + r6 + ",errorCode =" + r8);
        LpfConfig.GetConfigByKeysReq r0 = new LpfConfig.GetConfigByKeysReq();
        r0.keys = new String[]{d, c, L, i, k, l, n, o, p, q, r, s, t, u, v, w, x, y, B, z, A, "extraRequestUpdateLiveRoomInfo", "thunderCustomServiceChannelEnable"};
    L7:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "getConfigByKeys", e);
    L9:
        l.e r9 = new l.e();
        r9.b = b;
        r9.c = a;
        r9.d = r0;
        N = System.currentTimeMillis();
        l.a(r9, r8, true, new a(r7));
        return;
    L4:
        if (TextUtils.isEmpty(r6) == true) goto L9;
        r0.targetUid = Long.parseLong(r6);     // Catch: Exception -> L7
        goto L9
    }

    public static int t() {
        HashMap<String, String> r1 = K;
        if (r1 != null) goto L17;
        return j;
    L17:
        String r2 = r1.get(i);     // Catch: Exception -> L12
        if (TextUtils.isEmpty(r2) == false) goto L10;
        tv.athena.live.utils.a.f("BaseDataConfig", "getDefaultPublishMediaParamCount value =" + r2);     // Catch: Exception -> L12
        j = 10;     // Catch: Exception -> L12
    L16:
    L14:
        tv.athena.live.utils.a.f("BaseDataConfig", "getDefaultPublishMediaParamCount " + j);
        return j;
    L10:
        j = Integer.parseInt(r2);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "getDefaultPublishMediaParamCount", e);
        j = 10;
        goto L14
    }

    public static DynamicBeautyConfig u() {
        return P;
    }

    public static int v() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L6;
        tv.athena.live.utils.a.f("BaseDataConfig", "getFrameRate mConfig == null");
        return C;
    L6:
        String r1 = r0.get(u);
        int r2 = C;
        return Integer.valueOf(r1).intValue();
    L9:
        e = move-exception;
        tv.athena.live.utils.a.c("BaseDataConfig", "getFrameRate " + e.getMessage());
        return r2;
    }

    public static float w() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L6;
        tv.athena.live.utils.a.f("BaseDataConfig", "getFrameRatio mConfig == null");
        return F;
    L6:
        String r1 = r0.get(x);
        float r2 = F;
        return Float.valueOf(r1).floatValue();
    L9:
        e = move-exception;
        tv.athena.live.utils.a.c("BaseDataConfig", "getFrameRatio " + e.getMessage());
        return r2;
    }

    public static String x() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.containsKey(t) == true) goto L14;
        tv.athena.live.utils.a.f("BaseDataConfig", "getHiidoUrl  not contain KEY_IS_QUIC");
        return null;
    L14:
        String r1 = K.get(t);     // Catch: Exception -> L11
        tv.athena.live.utils.a.f("BaseDataConfig", "getHiidoUrl result =" + r1);     // Catch: Exception -> L11
        return r1;
    L11:
        e = move-exception;
        tv.athena.live.utils.a.d("BaseDataConfig", "getHiidoUrl", e);
        return null;
    }

    public static double y() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L7;
        return m;
    L7:
        if (r0.containsKey(l) == false) goto L9;
        return Double.valueOf(K.get(l)).doubleValue();
    L12:
        e = move-exception;
        e.printStackTrace();
        return m;
    L9:
        return m;
    }

    public static int z() {
        HashMap<String, String> r0 = K;
        if (r0 != null) goto L6;
        tv.athena.live.utils.a.f("BaseDataConfig", "getMaxFrameProcessTime mConfig == null");
        return E;
    L6:
        String r1 = r0.get(w);
        int r2 = E;
        return Integer.valueOf(r1).intValue();
    L9:
        e = move-exception;
        tv.athena.live.utils.a.c("BaseDataConfig", "getMaxFrameProcessTime " + e.getMessage());
        return r2;
    }
}
