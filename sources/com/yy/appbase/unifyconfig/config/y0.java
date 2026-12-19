package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.BussinessLogicOptConfigData;

/* JADX INFO: loaded from: classes5.dex */
public class y0 extends com.yy.appbase.unifyconfig.config.a {
    private static BussinessLogicOptConfigData a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ y0 b;

        a(y0 r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            y0.a(this.b, this.a);
        }
    }

    public y0() {
    }

    static /* synthetic */ void a(y0 r0, String r1) {
        r0.parseConfigInner(r1);
    }

    public static int b() {
        BussinessLogicOptConfigData r0 = a;
        if (r0 == null) goto L7;
        return r0.feedback_upload_type;
    L7:
        return com.yy.base.utils.d1.l("feedback_upload_type", 0);
    }

    public static int c() {
        BussinessLogicOptConfigData r0 = a;
        if (r0 == null) goto L7;
        return r0.splashLoadTime;
    L7:
        return com.yy.base.utils.d1.l("splash_load_time", 0);
    }

    public static boolean d() {
        BussinessLogicOptConfigData r0 = a;
        if (r0 == null) goto L9;
        if (r0.channelSessionDisturbOptOff != 1) goto L10;
        return true;
    L10:
        return false;
    L9:
        return com.yy.base.utils.d1.g("channel_session_disturb_opt_off", false);
    }

    public static boolean e() {
        BussinessLogicOptConfigData r0 = a;
        if (r0 == null) goto L9;
        if (r0.cimMsgFrequencyOptOff != 1) goto L10;
        return true;
    L10:
        return false;
    L9:
        return com.yy.base.utils.d1.g("cim_msg_frequency_opt_off", false);
    }

    public static boolean f() {
        BussinessLogicOptConfigData r0 = a;
        if (r0 == null) goto L9;
        if (r0.heartCallByChannelJoinAndExit != 1) goto L14;
        return true;
    L14:
        return false;
    L9:
        if (com.yy.base.utils.g.e() == false) goto L11;
    L12:
        return true;
    L11:
        if (com.yy.base.utils.d1.l("heartcallbychannel", -1) == 1) goto L12;
        return false;
    }

    public static boolean g() {
        BussinessLogicOptConfigData r0 = a;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.homeRecylceMsgOptOff != 1) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean h() {
        BussinessLogicOptConfigData r0 = a;
        if (r0 == null) goto L9;
        if (r0.imageLoadInitOpt != 1) goto L14;
        return true;
    L14:
        return false;
    L9:
        if (com.yy.base.utils.g.e() == false) goto L11;
    L12:
        return true;
    L11:
        if (com.yy.base.utils.d1.l("image_load_init_opt", -1) == 1) goto L12;
        return false;
    }

    public static boolean i() {
        BussinessLogicOptConfigData r0 = a;
        if (r0 == null) goto L9;
        if (r0.preloadHomeDataInApplicationOff != 1) goto L12;
        return true;
    L12:
        return false;
    L9:
        if (com.yy.base.utils.d1.l("preloadHomeData", -1) != 1) goto L13;
        return true;
    L13:
        return false;
    }

    public static boolean j() {
        BussinessLogicOptConfigData r0 = a;
        if (r0 == null) goto L9;
        if (r0.webTokenOptOff != 1) goto L12;
        return true;
    L12:
        return false;
    L9:
        if (com.yy.base.utils.d1.l("webtokenoptoff", -1) != 1) goto L13;
        return true;
    L13:
        return false;
    }

    public static int k() {
        BussinessLogicOptConfigData r0 = a;
        if (r0 == null) goto L7;
        return r0.svgaSoundMaxStreams;
    L7:
        return com.yy.base.utils.d1.l("svga_sound_max_streams", 0);
    }

    public static boolean l() {
        BussinessLogicOptConfigData r0 = a;
        if (r0 == null) goto L9;
        if (r0.webSameSiteOffAndroid11 != 1) goto L12;
        return true;
    L12:
        return false;
    L9:
        if (com.yy.base.utils.d1.l("web_view_SameSite_off", -1) != 1) goto L13;
        return true;
    L13:
        return false;
    }

    private void parseConfigInner(String r6) {
        a = (BussinessLogicOptConfigData) com.yy.base.utils.json.a.j(r6, BussinessLogicOptConfigData.class);     // Catch: Exception -> L52
        boolean r3 = true;
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("BussinessLogicOptConfig", "parse config: %s", new Object[]{r6});     // Catch: Exception -> L52
    L7:
        BussinessLogicOptConfigData r7 = a;     // Catch: Exception -> L52
        if (r7 == null) goto L61;
        com.yy.base.logger.m.l("BussinessLogicOptConfig", "channelSessionDisturbOpt:%d", new Object[]{Integer.valueOf(r7.channelSessionDisturbOptOff)});     // Catch: Exception -> L52
        int r8 = a.channelSessionDisturbOptOff;     // Catch: Exception -> L52
        if (r8 != (-1)) goto L12;
    L16:
        int r9 = a.cimMsgFrequencyOptOff;     // Catch: Exception -> L52
        if (r9 != (-1)) goto L19;
    L23:
        int r10 = a.wsClientTokenUniformityOptOff;     // Catch: Exception -> L52
        if (r10 != (-1)) goto L26;
    L30:
        int r11 = a.svgaSoundMaxStreams;     // Catch: Exception -> L52
        if (r11 == (-1)) goto L33;
        com.yy.base.utils.d1.w("svga_sound_max_streams", r11);     // Catch: Exception -> L52
    L33:
        int r12 = a.feedback_upload_type;     // Catch: Exception -> L52
        if (r12 == (-1)) goto L36;
        com.yy.base.utils.d1.w("feedback_upload_type", r12);     // Catch: Exception -> L52
    L36:
        com.yy.base.utils.d1.w("splash_load_time", a.splashLoadTime);     // Catch: Exception -> L52
        int r13 = a.heartCallByChannelJoinAndExit;     // Catch: Exception -> L52
        if (r13 == (-1)) goto L39;
        com.yy.base.utils.d1.w("heartcallbychannel", r13);     // Catch: Exception -> L52
    L39:
        int r14 = a.preloadHomeDataInApplicationOff;     // Catch: Exception -> L52
        if (r14 == (-1)) goto L42;
        com.yy.base.utils.d1.w("preloadHomeData", r14);     // Catch: Exception -> L52
    L42:
        int r15 = a.imageLoadInitOpt;     // Catch: Exception -> L52
        if (r15 == (-1)) goto L45;
        com.yy.base.utils.d1.w("image_load_init_opt", r15);     // Catch: Exception -> L52
    L45:
        int r16 = a.webTokenOptOff;     // Catch: Exception -> L52
        if (r16 == (-1)) goto L48;
        com.yy.base.utils.d1.w("webtokenoptoff", r16);     // Catch: Exception -> L52
    L48:
        int r17 = a.webSameSiteOffAndroid11;     // Catch: Exception -> L52
        if (r17 == (-1)) goto L62;
        com.yy.base.utils.d1.w("web_view_SameSite_off", r17);     // Catch: Exception -> L52
        return;
    L62:
        return;
    L26:
        if (r10 == 1) goto L29;
        r3 = false;
    L29:
        com.yy.base.utils.d1.u("wsclient_token_uniformity_opt_off", r3);     // Catch: Exception -> L52
        goto L30
    L19:
        if (r9 != 1) goto L21;
        boolean r18 = true;
    L22:
        com.yy.base.utils.d1.u("cim_msg_frequency_opt_off", r18);     // Catch: Exception -> L52
        goto L23
    L21:
        r18 = false;
        goto L22
    L12:
        if (r8 != 1) goto L14;
        boolean r19 = true;
    L15:
        com.yy.base.utils.d1.u("channel_session_disturb_opt_off", r19);     // Catch: Exception -> L52
        goto L16
    L14:
        r19 = false;
        goto L15
    L61:
        return;
    L6:
        com.yy.base.logger.m.l("BussinessLogicOptConfig", "parse config: %d", new Object[]{Integer.valueOf(r6.length())});     // Catch: Exception -> L52
    L52:
        e = move-exception;
        if (com.yy.base.utils.g.e() == true) goto L58;
        com.yy.base.logger.m.c("BussinessLogicOptConfig", "parse config error: %s", e, new Object[0]);
        return;
    L58:
        throw new RuntimeException(e);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.BUSSINESS_LOGIC_OPT_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        if (com.yy.base.utils.p1.E(r4) == false) goto L7;
        com.yy.base.logger.m.d("BussinessLogicOptConfig", "config is empty!", new Object[0]);
        return;
    L7:
        if (com.yy.base.taskexecutor.u.O() == false) goto L9;
        com.yy.base.taskexecutor.u.r(new a(this, r4), 0);
        return;
    L9:
        parseConfigInner(r4);
    }
}
