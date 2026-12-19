package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CvL implements com.bytedance.sdk.component.adexpress.NB.icD, com.bytedance.sdk.component.utils.dyT.pvs, com.bytedance.sdk.openadsdk.yiw.icD {
    private static final Map<String, Boolean> so = null;
    private com.bytedance.sdk.openadsdk.core.icD.Jd CvL;
    private com.bytedance.sdk.openadsdk.Mxy.icD Gp;
    private String IP;
    private WeakReference<SSWebView> Jd;
    private int Ju;
    private com.bytedance.sdk.openadsdk.yiw.vG Mxy;
    private final com.bytedance.sdk.component.utils.dyT NB;
    private com.bytedance.sdk.openadsdk.yiw.Jd OT;
    private com.bytedance.sdk.openadsdk.core.widget.pvs.pvs OhP;
    private boolean Pj;
    private boolean SE;
    private String Wyp;
    private com.bytedance.sdk.openadsdk.Mxy.NB ZhG;
    private pvs ZsW;
    private com.bytedance.sdk.openadsdk.Mxy.Mxy ae;
    private int bNS;
    private JSONObject cR;
    private boolean cRf;
    private JSONObject dX;
    private HashMap<String, Mxy> dx;
    private com.bytedance.sdk.openadsdk.Mxy.Jd dyT;
    private com.bytedance.sdk.openadsdk.core.video.vG.icD ea;
    private boolean gA;
    private com.bytedance.sdk.component.pvs.vA gSd;
    boolean icD;
    private com.bytedance.sdk.openadsdk.Mxy.sUS jhZ;
    private List<com.bytedance.sdk.openadsdk.core.model.cR> jlb;
    private String kj;
    private boolean mnm;
    private com.bytedance.sdk.openadsdk.Mxy.pvs ny;
    private boolean od;
    protected Map<String, Object> pvs;
    private String qD;
    private WeakReference<View> qh;
    private JSONObject rCZ;
    private com.bytedance.sdk.openadsdk.icD.vG.NB sP;
    private String sUS;
    private Context sq;
    private com.bytedance.sdk.openadsdk.core.nativeexpress.kj uc;
    private com.bytedance.sdk.openadsdk.core.model.cR vA;
    boolean vG;
    private boolean yWX;
    private com.bytedance.sdk.openadsdk.core.widget.icD yiw;
    private com.bytedance.sdk.component.adexpress.icD.qh zM;

    public static class icD {
        public JSONObject Jd;
        public int NB;
        public String icD;
        public String pvs;
        public String vG;

        public icD() {
        }
    }

    public interface pvs {
        void pvs();
    }

    static {
        ConcurrentHashMap r0 = new ConcurrentHashMap();
        so = r0;
        Boolean r1 = Boolean.TRUE;
        r0.put("log_event", r1);
        r0.put("private", r1);
        r0.put("dispatch_message", r1);
        r0.put("custom_event", r1);
        r0.put("log_event_v3", r1);
    }

    public CvL(Context r2) {
        this.mnm = true;
        this.gA = true;
        this.sq = r2;
        this.NB = new com.bytedance.sdk.component.utils.dyT(Looper.getMainLooper(), this);
    }

    @JProtect
    private JSONObject IP() {
        View r1 = this.qh.get();     // Catch: Throwable -> L18
        SSWebView r2 = this.Jd.get();     // Catch: Throwable -> L18
        if (r1 == null) goto L16;
        if (r2 == null) goto L16;
        int[] r4 = Pj.icD(r1);     // Catch: Throwable -> L18
        int[] r3 = Pj.icD(r2);     // Catch: Throwable -> L18
        if (r4 == null) goto L14;
        if (r3 == null) goto L14;
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L18
        r5.put("x", Pj.vG(mnm.pvs(), r4[0] - r3[0]));     // Catch: Throwable -> L18
        r5.put("y", Pj.vG(mnm.pvs(), r4[1] - r3[1]));     // Catch: Throwable -> L18
        r5.put("w", Pj.vG(mnm.pvs(), r1.getWidth()));     // Catch: Throwable -> L18
        r5.put("h", Pj.vG(mnm.pvs(), r1.getHeight()));     // Catch: Throwable -> L18
        r5.put("isExist", true);     // Catch: Throwable -> L18
        return r5;
    L14:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.AndroidObject", "setCloseButtonInfo error position or webViewPosition is null");     // Catch: Throwable -> L18
        return null;
    L16:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.AndroidObject", "setCloseButtonInfo error closeButton is null");     // Catch: Throwable -> L18
    L17:
        return null;
    }

    @JProtect
    private void IP(JSONObject r20) {
        CvL r0 = this;
        if (r0.zM == null) goto L43;
        if (r20 == null) goto L44;
        com.bytedance.sdk.component.adexpress.icD.IP r2 = new com.bytedance.sdk.component.adexpress.icD.IP();
        r2.pvs(1);
        boolean r4 = r20.optBoolean("isRenderSuc");     // Catch: Exception -> L34
        JSONObject r5 = r20.optJSONObject("AdSize");     // Catch: Exception -> L34
        double r8 = 0.0d;
        if (r5 == null) goto L11;
        r8 = r5.optDouble("width");     // Catch: Exception -> L34
        double r10 = r5.optDouble("height");     // Catch: Exception -> L34
    L12:
        JSONObject r6 = r20.optJSONObject("videoInfo");     // Catch: Exception -> L34
        if (r6 != null) goto L39;
        r10 = r10;
    L35:
        String r1 = r20.optString(CrashHianalyticsData.MESSAGE, yiw.pvs(101));     // Catch: Exception -> L30
        int r3 = r20.optInt("code", 101);     // Catch: Exception -> L30
        r2.pvs(r4);     // Catch: Exception -> L30
        r2.pvs(r8);     // Catch: Exception -> L30
        r2.icD(r10);     // Catch: Exception -> L30
        r2.pvs(r1);     // Catch: Exception -> L30
        r2.icD(r3);     // Catch: Exception -> L30
        r0 = this;
        r0.zM.pvs(r2);     // Catch: Exception -> L34
        if (r6 == null) goto L41;
        com.bytedance.sdk.openadsdk.Mxy.sUS r7 = r0.jhZ;     // Catch: Exception -> L34
        if (r7 == null) goto L42;
        r7.pvs(r2);     // Catch: Exception -> L34
        return;
    L42:
        return;
    L41:
        return;
    L30:
        r0 = this;
        goto L31
    L39:
        double r12 = r6.optDouble("x");     // Catch: Exception -> L20
        double r14 = r6.optDouble("y");     // Catch: Exception -> L20
        double r9 = r6.optDouble("width");     // Catch: Exception -> L20
        double r11 = r6.optDouble("height");     // Catch: Exception -> L20
        if (r0.bNS(r6) == false) goto L18;
        r2.pvs((float) r6.optDouble("borderRadiusTopLeft"));     // Catch: Exception -> L20
        r2.icD((float) r6.optDouble("borderRadiusTopRight"));     // Catch: Exception -> L20
        r2.vG((float) r6.optDouble("borderRadiusBottomLeft"));     // Catch: Exception -> L20
        r2.Jd((float) r6.optDouble("borderRadiusBottomRight"));     // Catch: Exception -> L20
    L18:
        r2.vG(r12);     // Catch: Exception -> L20
        r2.Jd(r14);     // Catch: Exception -> L20
        r2.NB(r9);     // Catch: Exception -> L20
        r2.sUS(r11);     // Catch: Exception -> L20
    L20:
        int r13 = 101;
        r0 = this;
    L32:
        r2.icD(r13);
        r2.pvs(yiw.pvs(r13));
        r0.zM.pvs(r2);
        return;
    L11:
        r10 = 0.0d;
    L31:
        r13 = 101;
        goto L32
    L44:
        return;
    }

    static /* synthetic */ String Jd(CvL r0) {
        return r0.sUS;
    }

    static /* synthetic */ JSONObject Jd(CvL r0, JSONObject r1) {
        return r0.uc(r1);
    }

    private WebView Ju() {
        WeakReference<SSWebView> r0 = this.Jd;
        if (r0 != null) goto L5;
        return null;
    L5:
        SSWebView r1 = r0.get();
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getWebView();
    }

    private boolean Ju(JSONObject r8) {
        com.bytedance.sdk.openadsdk.core.nativeexpress.kj r0 = this.uc;
        if (r0 == null) goto L10;
        if (r8 == null) goto L10;
        double r2 = r0.vG();
        int r1 = this.uc.Jd();
        r8.put("currentTime", r2 / 1000.0d);     // Catch: Exception -> L11
        r8.put("state", r1);     // Catch: Exception -> L11
        return true;
    L10:
        return false;
    }

    private void Mxy(String r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.startsWith("bytedance://") == true) goto L26;
        return;
    L26:
        if (r3.equals("bytedance://dispatch_message/") == false) goto L15;
        WebView r4 = Ju();     // Catch: Exception -> L25
        if (r4 == null) goto L27;
        com.bytedance.sdk.component.utils.kj.pvs(r4, "javascript:ToutiaoJSBridge._fetchQueue()");     // Catch: Exception -> L25
        return;
    L27:
        return;
    L15:
        if (r3.startsWith("bytedance://private/setresult/") == false) goto L28;
        int r1 = r3.indexOf(38, 30);     // Catch: Exception -> L25
        if (r1 > 0) goto L19;
        return;
    L19:
        String r0 = r3.substring(30, r1);     // Catch: Exception -> L25
        String r5 = r3.substring(r1 + 1);     // Catch: Exception -> L25
        if (r0.equals("SCENE_FETCHQUEUE") == true) goto L22;
        return;
    L22:
        if (r5.length() <= 0) goto L30;
        yiw(r5);     // Catch: Exception -> L25
        return;
    L30:
        return;
    L28:
        return;
    }

    private void Mxy(JSONObject r2) {
        if (r2 == null) goto L8;
        com.bytedance.sdk.openadsdk.icD.vG.NB r0 = this.sP;
        if (r0 == null) goto L9;
        r0.icD(r2);
        return;
    L9:
        return;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.model.cR NB(CvL r0) {
        return r0.vA;
    }

    private boolean OT() {
        com.bytedance.sdk.openadsdk.core.model.cR r0 = this.vA;
        if (r0 != null) goto L5;
    L22:
        return false;
    L5:
        if (r0.MY() == null) goto L22;
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.icD(this.vA) == true) goto L22;
        if (this.Pj == true) goto L22;
        if (this.vA.MY().optInt("parent_type") == 2) goto L14;
        return false;
    L14:
        int r1 = this.vA.VLm();
        if (r1 != 8) goto L17;
    L20:
        this.Pj = true;
        return true;
    L17:
        if (r1 == 7) goto L20;
        return false;
    }

    private void Wyp(JSONObject r6) {
        com.bytedance.sdk.openadsdk.Mxy.icD r0 = this.Gp;
        if (r0 == null) goto L8;
        if (r6 == null) goto L9;
        r0.pvs(r6.optBoolean("isRenderSuc", false), r6.optInt("code", -1), r6.optString(RemoteMessageConst.MessageBody.MSG, ""));
        return;
    L9:
        return;
    }

    private List<String> bNS() {
        return Arrays.asList(new String[]{"appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds"});
    }

    private boolean bNS(@NonNull JSONObject r2) {
        if (r2.has("borderRadiusTopLeft") == true) goto L5;
        return false;
    L5:
        if (r2.has("borderRadiusBottomLeft") == true) goto L7;
        return false;
    L7:
        if (r2.has("borderRadiusTopRight") == true) goto L9;
        return false;
    L9:
        if (r2.has("borderRadiusBottomRight") == false) goto L16;
        return true;
    L16:
        return false;
    }

    private void cR() {
        com.bytedance.sdk.openadsdk.Mxy.Mxy r0 = this.ae;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.icD();
    }

    private boolean cR(JSONObject r4) {
        r4.put("creatives", icD(this.jlb));     // Catch: Exception -> L5
    L4:
        return true;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.widget.pvs.pvs icD(CvL r0) {
        return r0.OhP;
    }

    public static JSONArray icD(List<com.bytedance.sdk.openadsdk.core.model.cR> r4) {
        JSONArray r0 = new JSONArray();
        if (r4 != null) goto L5;
        return r0;
    L5:
        int r1 = r4.size();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L8;
        r0.put(r4.get(r2).wjr());
        r2 = r2 + 1;
        goto L6
    L8:
        return r0;
    }

    private JSONObject icD(com.bytedance.sdk.openadsdk.core.model.cR r5) throws JSONException {
        JSONObject r0 = new JSONObject();
        JSONObject r1 = new JSONObject();
        r1.put("is_ad_event", "1");
        r1.put("cid", r5.cQ());
        r1.put("req_id", r5.Yjw());
        r1.put("ad_id", r5.neB());
        r1.put("log_extra", r5.HWd());
        r1.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().HWd());
        r0.put("ad_info", r1);
        r0.put("endcard_creative", r5.Jpl());
        return r0;
    }

    static /* synthetic */ void icD(CvL r0, JSONObject r1) {
        r0.kj(r1);
    }

    private void icD(String r4, JSONObject r5) {
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L7
        r0.put("__msg_type", "callback");     // Catch: Exception -> L7
        r0.put("__callback_id", r4);     // Catch: Exception -> L7
        if (r5 == null) goto L5;
        r0.put("__params", r5);     // Catch: Exception -> L7
    L5:
        zM(r0);     // Catch: Exception -> L7
        return;
    }

    static /* synthetic */ boolean icD(CvL r0, String r1) {
        return r0.so(r1);
    }

    private void kj(JSONObject r3) {
        if (this.uc == null) goto L11;
        if (r3 == null) goto L12;
        int r4 = r3.optInt("stateType", -1);     // Catch: Exception -> L8
        this.uc.pvs(r4);     // Catch: Exception -> L8
        return;
    L13:
        return;
    L12:
        return;
    }

    private Context mnm() {
        WeakReference<SSWebView> r0 = this.Jd;
        if (r0 != null) goto L5;
    L7:
        Activity r1 = null;
    L8:
        if (r1 == null) goto L10;
        return r1;
    L10:
        return this.sq;
    L5:
        if (r0.get() == null) goto L7;
        r1 = com.bytedance.sdk.component.utils.icD.pvs(this.Jd.get());
        goto L8
    }

    private void mnm(JSONObject r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        Uri r4 = Uri.parse(r3.optString("trackData"));     // Catch: Exception -> L8
        if ("bytedance".equals(r4.getScheme().toLowerCase()) == false) goto L11;
        com.bytedance.sdk.openadsdk.utils.bNS.pvs(r4, this);     // Catch: Exception -> L8
        return;
    L11:
        return;
    }

    private void ny() {
        if (this.Mxy != null) goto L6;
        this.Mxy = com.bytedance.sdk.openadsdk.yiw.pvs.pvs(this, this.vA);
        return;
    }

    static /* synthetic */ String pvs(CvL r0, String r1) {
        r0.qD = r1;
        return r1;
    }

    static /* synthetic */ String pvs(CvL r0, String r1, String r2) {
        return r0.pvs(r1, r2);
    }

    private String pvs(String r2, String r3) {
        if (com.bytedance.sdk.openadsdk.core.model.mnm.Jd(this.vA) == false) goto L9;
        if ("show".equals(r3) == true) goto L16;
        return "aggregate_page";
    L16:
        return jlb.pvs(this.Ju);
    L9:
        if (this.Gp != null) goto L16;
        if (this.zM == null) goto L14;
        return r2;
    L14:
        return jlb.icD(this.Ju);
    }

    private void pvs(final icD r3, final JSONObject r4) {
        if (r3 != null) goto L7;
        return;
    L7:
        pvs(r3.Jd, new AnonymousClass8(this, r4, r3));     // Catch: Exception -> L6
        return;
    }

    static /* synthetic */ void pvs(CvL r0) {
        r0.zM();
    }

    static /* synthetic */ void pvs(CvL r0, String r1, JSONObject r2) {
        r0.icD(r1, r2);
    }

    static /* synthetic */ void pvs(CvL r0, JSONObject r1) {
        r0.qh(r1);
    }

    private void pvs(com.bytedance.sdk.openadsdk.core.model.cR r4, String r5, boolean r6) {
        com.bytedance.sdk.openadsdk.core.icD.pvs r0 = new com.bytedance.sdk.openadsdk.core.icD.pvs(mnm.pvs(), r4, r5, this.Ju);
        r0.pvs(com.com.bytedance.overseas.sdk.pvs.Jd.pvs(mnm.pvs(), r4, r5));
        if (r6 == true) goto L5;
        r0.pvs(false);
    L5:
        r0.onClick(null);
    }

    private void pvs(String r2, boolean r3) {
        if (this.sP != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L13;
        if (r3 == false) goto L10;
        this.sP.pvs(r2);
        return;
    L10:
        this.sP.icD(r2);
        return;
    }

    @JProtect
    private void pvs(JSONObject r3, int r4) throws Exception {
        JSONArray r5 = new JSONArray();
        Iterator<String> r0 = bNS().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r5.put(r0.next());
        goto L4
    L6:
        r3.put("appName", com.bytedance.sdk.openadsdk.common.pvs.pvs());
        r3.put("innerAppName", com.bytedance.sdk.openadsdk.common.pvs.NB());
        r3.put("aid", com.bytedance.sdk.openadsdk.common.pvs.icD());
        r3.put("sdkEdition", com.bytedance.sdk.openadsdk.common.pvs.vG());
        r3.put("appVersion", com.bytedance.sdk.openadsdk.common.pvs.Jd());
        r3.put("netType", com.bytedance.sdk.openadsdk.common.pvs.sUS());
        r3.put("supportList", r5);
        r3.put("deviceId", com.bytedance.sdk.openadsdk.common.pvs.pvs(mnm.pvs()));
        if (DeviceUtils.icD(mnm.pvs()) == false) goto L9;
        Object r6 = "Android_Pad";
    L10:
        r3.put("device_platform", r6);
        r3.put("device_type", Build.VERSION.RELEASE);
        return;
    L9:
        r6 = "Android";
        goto L10
    }

    private static void pvs(JSONObject r2, com.bytedance.sdk.openadsdk.core.model.cR r3) throws Exception {
        String r0 = r3.neB();
        if (TextUtils.isEmpty(r0) == true) goto L5;
        r2.put("cid", r0);
    L5:
        String r1 = r3.HWd();
        if (TextUtils.isEmpty(r1) == true) goto L8;
        r2.put("log_extra", r1);
    L8:
        String r4 = r3.Sn();
        if (TextUtils.isEmpty(r4) == true) goto L12;
        r2.put("download_url", r4);
    L12:
        if (TextUtils.isEmpty(mnm.Jd().OhP()) == false) goto L14;
        String r5 = mnm.Jd().OhP();
    L15:
        r2.put("dc", r5);
        r2.put("language", qh.pvs());
        r2.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().HWd());
        return;
    L14:
        r5 = "SG";
        goto L15
    }

    private void pvs(JSONObject r2, boolean r3, String r4) {
        if (r3 == true) goto L17;
        return;
    L17:
        String r5 = r2.optString("ad_extra_data");     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r5) == false) goto L7;
        return;
    L7:
        if (new JSONObject(r5).optInt("agg_request_type", -1) == 1) goto L9;
        return;
    L9:
        if ("click".equals(r4) == false) goto L21;
        com.bytedance.sdk.openadsdk.core.widget.icD r6 = this.yiw;     // Catch: Throwable -> L14
        if (r6 == null) goto L22;
        r6.pvs();     // Catch: Throwable -> L14
        return;
    L22:
        return;
    L21:
        return;
    L14:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.AndroidObject", "callAggClickListener faile", th);
    }

    @JProtect
    private boolean pvs(String r1, int r2, com.bytedance.sdk.openadsdk.core.model.IP r3) {
        if (TextUtils.isEmpty(r1) == true) goto L12;
        HashMap<String, Mxy> r4 = this.dx;
        if (r4 == null) goto L12;
        if (r4.get(r1) != null) goto L11;
        return false;
    L11:
        throw null;
    L12:
        return false;
    }

    private boolean pvs(JSONObject r8, JSONObject r9) {
        if (r8 == null) goto L5;
        int r0 = r8.optInt("landingStyle");
        String r1 = r8.optString(RemoteMessageConst.Notification.URL);
        String r10 = r8.optString("fallback_url");
    L6:
        boolean r4 = false;
        if (r0 != 1) goto L15;
        if (com.bytedance.sdk.component.utils.mnm.pvs(r1) == false) goto L30;
    L28:
        r4 = true;
    L32:
    L29:
        return r4;
    L25:
        JSONException e = e;
        String r11 = "handleUrl, EX2->: ";
    L27:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.AndroidObject", r11, e);
        goto L29
    L30:
        r9.put("invalid_url", 1);     // Catch: JSONException -> L12
    L12:
        e = e;
        r11 = "handleUrl, EX1->: ";
        goto L27
    L15:
        if (r0 != 2) goto L28;
        if (TextUtils.isEmpty(r1) == false) goto L22;
        if (TextUtils.isEmpty(r10) == false) goto L22;
        r9.put("empty_url", 1);     // Catch: JSONException -> L25
    L22:
        if (com.bytedance.sdk.component.utils.mnm.pvs(r10) == true) goto L28;
        r9.put("invalid_url", 1);     // Catch: JSONException -> L25
        goto L32
    L5:
        r10 = null;
        r1 = null;
        r0 = -1;
        goto L6
    }

    private void qh(JSONObject r3) {
        if (this.uc == null) goto L11;
        if (r3 == null) goto L12;
        boolean r4 = r3.optBoolean("mute", false);     // Catch: Exception -> L8
        this.uc.pvs(r4);     // Catch: Exception -> L8
        return;
    L13:
        return;
    L12:
        return;
    }

    @JProtect
    private JSONObject rCZ() {
        JSONObject r0 = new JSONObject();
        if (mnm.Jd() != null) goto L44;
        return r0;
    L44:
        com.bytedance.sdk.openadsdk.core.model.cR r1 = this.vA;     // Catch: Exception -> L43
        int r2 = 0;
        if (r1 == null) goto L8;
        int r3 = r1.yTz();     // Catch: Exception -> L43
    L9:
        com.bytedance.sdk.openadsdk.core.model.cR r4 = this.vA;     // Catch: Exception -> L43
        if (r4 == null) goto L12;
        int r5 = r4.VLm();     // Catch: Exception -> L43
    L13:
        int r6 = mnm.Jd().Wyp(String.valueOf(r3));     // Catch: Exception -> L43
        int r7 = mnm.Jd().zM(String.valueOf(r3));     // Catch: Exception -> L43
        boolean r8 = mnm.Jd().sUS(String.valueOf(r3));     // Catch: Exception -> L43
        if (com.bytedance.sdk.openadsdk.core.model.cR.NB(this.vA) == false) goto L16;
    L18:
        boolean r9 = false;
    L20:
        if (r5 != 7) goto L22;
    L25:
        boolean r10 = mnm.Jd().vA(String.valueOf(r3));     // Catch: Exception -> L43
    L26:
        r0.put("voice_control", r10);     // Catch: Exception -> L43
        r0.put("rv_skip_time", r6);     // Catch: Exception -> L43
        r0.put("fv_skip_show", r8);     // Catch: Exception -> L43
        r0.put("iv_skip_time", r7);     // Catch: Exception -> L43
        com.bytedance.sdk.openadsdk.core.model.cR r11 = this.vA;     // Catch: Exception -> L43
        if (r11 != null) goto L29;
    L31:
        boolean r12 = false;
    L32:
        r0.put("show_dislike", r12);     // Catch: Exception -> L43
        com.bytedance.sdk.openadsdk.core.model.cR r13 = this.vA;     // Catch: Exception -> L43
        if (r13 == null) goto L35;
        int r14 = r13.Gp();     // Catch: Exception -> L43
    L36:
        r0.put("video_adaptation", r14);     // Catch: Exception -> L43
        r0.put("skip_change_to_close", r9);     // Catch: Exception -> L43
        if (this.vA.EAq() == true) goto L39;
    L41:
        r0.put("bar_render_platform", r2);     // Catch: Exception -> L43
        goto L42
    L39:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Mnp() == false) goto L41;
        r2 = 1;
        goto L41
    L35:
        r14 = 0;
        goto L36
    L29:
        if (r11.yhq() == false) goto L31;
        r12 = true;
        goto L32
    L22:
        if (r5 == 8) goto L25;
        r10 = mnm.Jd().vG(String.valueOf(r3));     // Catch: Exception -> L43
        goto L26
    L16:
        if (mnm.Jd().Ju(String.valueOf(r3)) != 1) goto L18;
        r9 = true;
        goto L20
    L12:
        r5 = 0;
        goto L13
    L8:
        r3 = 0;
    L42:
        return r0;
    }

    private void so(JSONObject r3) throws Exception {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.rCZ.Jd(this.vA)) == true) goto L6;
        r3.put("playable_style", com.bytedance.sdk.openadsdk.core.model.rCZ.Jd(this.vA));
        return;
    }

    private boolean so(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return true;
    L6:
        if ("click_other".equals(r3) == true) goto L9;
        return true;
    L9:
        return Mxy();
    }

    private JSONObject uc(JSONObject r6) {
        if (this.pvs == null) goto L17;
        if (r6 != null) goto L18;
        r6 = new JSONObject();
    L18:
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L15
        String r2 = r6.optString("ad_extra_data", null);     // Catch: Exception -> L15
        if (r2 == null) goto L9;
        r1 = new JSONObject(r2);     // Catch: Exception -> L15
    L9:
        Iterator<Map.Entry<String, Object>> r3 = this.pvs.entrySet().iterator();     // Catch: Exception -> L15
    L11:
        if (r3.hasNext() == false) goto L13;
        Map.Entry<String, Object> r4 = r3.next();     // Catch: Exception -> L15
        r1.put(r4.getKey(), r4.getValue());     // Catch: Exception -> L15
        goto L11
    L13:
        r6.put("ad_extra_data", r1.toString());     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(e.toString());
    L17:
        return r6;
    }

    private void uc() {
        if (this.sq != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(mnm.Jd().gSd()) == false) goto L7;
        return;
    L7:
        TTWebsiteActivity.pvs(this.sq, this.vA, this.qD);
    }

    private void vA() {
        com.bytedance.sdk.openadsdk.Mxy.Mxy r0 = this.ae;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs();
    }

    private void vA(JSONObject r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (this.OT != null) goto L17;
        return;
    L17:
        JSONArray r6 = r5.optJSONArray("temaiProductIds");     // Catch: Exception -> L15
        if (r6 != null) goto L10;
    L13:
        this.OT.pvs(false, null);     // Catch: Exception -> L15
        return;
    L10:
        if (r6.length() <= 0) goto L13;
        this.OT.pvs(true, r6);     // Catch: Exception -> L15
        return;
    L15:
        this.OT.pvs(false, null);
    }

    static /* synthetic */ int vG(CvL r0) {
        return r0.bNS;
    }

    static /* synthetic */ JSONObject vG(CvL r0, JSONObject r1) {
        r0.cR = r1;
        return r1;
    }

    private void vG(String r4, JSONObject r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L10
        r0.put("__msg_type", "event");     // Catch: Exception -> L10
        r0.put("__event_id", r4);     // Catch: Exception -> L10
        if (r5 == null) goto L8;
        r0.put("__params", r5);     // Catch: Exception -> L10
    L8:
        zM(r0);     // Catch: Exception -> L10
        return;
    }

    private void yiw(String r7) {
        JSONArray r8 = new JSONArray(new String(Base64.decode(r7, 2)));     // Catch: Exception -> L16
        int r0 = r8.length();     // Catch: Exception -> L16
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L25;
        icD r2 = new icD();     // Catch: Exception -> L16
        JSONObject r3 = r8.optJSONObject(r1);     // Catch: Throwable -> L15
        if (r3 == null) goto L9;
        r2.pvs = r3.optString("__msg_type", null);     // Catch: Throwable -> L15
        r2.icD = r3.optString("__callback_id", null);     // Catch: Throwable -> L15
        r2.vG = r3.optString("func");     // Catch: Throwable -> L15
        r2.Jd = r3.optJSONObject("params");     // Catch: Throwable -> L15
        r2.NB = r3.optInt("JSSDK");     // Catch: Throwable -> L15
    L9:
        if (TextUtils.isEmpty(r2.pvs) == true) goto L13;
        if (TextUtils.isEmpty(r2.vG) == true) goto L13;
        Message r4 = this.NB.obtainMessage(11);     // Catch: Exception -> L16
        r4.obj = r2;     // Catch: Exception -> L16
        this.NB.sendMessage(r4);     // Catch: Exception -> L16
    L13:
        r1 = r1 + 1;
        goto L3
    L25:
        return;
    }

    private void yiw(JSONObject r4) throws Exception {
        if (this.SE == false) goto L13;
        com.bytedance.sdk.openadsdk.core.model.cR r0 = this.vA;
        if ((r0 instanceof com.bytedance.sdk.openadsdk.core.model.zM) == false) goto L13;
        if (((com.bytedance.sdk.openadsdk.core.model.zM) r0).aSt() == false) goto L13;
        JSONArray r1 = new JSONArray();
        r4.put("adInfos", r1);
        Iterator<com.bytedance.sdk.openadsdk.core.model.cR> r5 = ((com.bytedance.sdk.openadsdk.core.model.zM) this.vA).XY().iterator();
    L10:
        if (r5.hasNext() == false) goto L12;
        com.bytedance.sdk.openadsdk.core.model.cR r2 = r5.next();
        JSONObject r3 = new JSONObject();
        pvs(r3, r2);
        r1.put(r3);
        goto L10
    L12:
        return;
    L13:
        pvs(r4, this.vA);
    }

    private void zM() {
        com.bytedance.sdk.openadsdk.core.nativeexpress.kj r0 = this.uc;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }

    private void zM(JSONObject r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        WebView r0 = Ju();
        if (r0 == null) goto L8;
        com.bytedance.sdk.component.utils.kj.pvs(r0, "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + r4 + ")");
        return;
    }

    public CvL Jd(String r1) {
        this.kj = r1;
        return this;
    }

    public void Jd(JSONObject r3) {
        com.bytedance.sdk.openadsdk.core.model.cR r4 = com.bytedance.sdk.openadsdk.core.icD.pvs(r3);
        if (r4 == null) goto L10;
        boolean r0 = com.bytedance.sdk.openadsdk.core.model.mnm.Jd(this.vA);
        if (r0 == false) goto L7;
        String r1 = jlb.icD(this.Ju);
    L8:
        pvs(r4, r1, !r0);
        return;
    L7:
        r1 = this.qD;
        goto L8
    }

    public void Jd(boolean r1) {
        this.SE = r1;
    }

    public boolean Jd() {
        com.bytedance.sdk.openadsdk.core.model.cR r0 = this.vA;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.ny() == false) goto L10;
        return true;
    L10:
        return false;
    }

    boolean Mxy() {
        com.bytedance.sdk.openadsdk.core.model.cR r0 = this.vA;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.qD() != 1) goto L8;
        return true;
    L8:
        return false;
    }

    public CvL NB(String r1) {
        this.IP = r1;
        return this;
    }

    public JSONObject NB(JSONObject r5) {
        JSONObject r6 = new JSONObject();
        JSONArray r0 = new JSONArray();     // Catch: JSONException -> L11
        com.bytedance.sdk.openadsdk.core.model.cR r1 = this.vA;     // Catch: JSONException -> L11
        if ((r1 instanceof com.bytedance.sdk.openadsdk.core.model.zM) == false) goto L9;
        List<com.bytedance.sdk.openadsdk.core.model.cR> r2 = ((com.bytedance.sdk.openadsdk.core.model.zM) r1).wgm().vG();     // Catch: JSONException -> L11
        int r3 = 0;
    L7:
        if (r3 >= r2.size()) goto L9;
        r0.put(icD(r2.get(r3)));     // Catch: JSONException -> L11
        r3 = r3 + 1;     // Catch: JSONException -> L11
    L9:
        r6.put("creatives", r0);     // Catch: JSONException -> L11
    L10:
        return r6;
    }

    public void NB(boolean r1) {
        this.yWX = r1;
    }

    public boolean NB() {
        return this.vG;
    }

    public void Wyp() {
        OT();
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    @JavascriptInterface
    public String adInfo() {
        JSONObject r0 = new JSONObject();
        yiw(r0);     // Catch: Exception -> L6
    L5:
        return r0.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    @JavascriptInterface
    public String appInfo() {
        JSONObject r0 = new JSONObject();
        pvs(r0, 0);     // Catch: Exception -> L6
    L5:
        return r0.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    @JavascriptInterface
    public void changeVideoState(String r2) {
        final JSONObject r0 = new JSONObject(r2);     // Catch: Exception -> L4
        com.bytedance.sdk.openadsdk.utils.ae.pvs(new AnonymousClass4(this, r0));     // Catch: Exception -> L4
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    @JavascriptInterface
    public void chooseAdResult(String r4) {
        JSONObject r0 = new JSONObject(r4);     // Catch: Exception -> L6
        int r5 = r0.optInt("video_choose");     // Catch: Exception -> L6
        long r1 = r0.optLong("video_choose_duration");     // Catch: Exception -> L6
        com.bytedance.sdk.openadsdk.Mxy.sUS r2 = this.jhZ;     // Catch: Exception -> L6
        if (r2 == null) goto L9;
        r2.pvs(r5, r1);     // Catch: Exception -> L6
        return;
    L9:
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    @JavascriptInterface
    public void clickEvent(String r2) {
        final JSONObject r0 = new JSONObject(r2);     // Catch: Exception -> L4
        com.bytedance.sdk.openadsdk.utils.ae.pvs(new AnonymousClass5(this, r0));     // Catch: Exception -> L4
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    @JavascriptInterface
    public void dynamicTrack(String r2) {
        mnm(new JSONObject(r2));     // Catch: Exception -> L4
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject r0 = new JSONObject();
        Ju(r0);
        return r0.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    @JavascriptInterface
    public String getTemplateInfo() {
        pvs("getTemplateInfo", true);
        JSONObject r1 = this.rCZ;     // Catch: Exception -> L10
        if (r1 == null) goto L8;
        r1.put("setting", rCZ());     // Catch: Exception -> L10
        com.bytedance.sdk.openadsdk.core.model.cR r2 = this.vA;     // Catch: Exception -> L10
        if (r2 == null) goto L8;
        this.rCZ.put("extension", r2.RKd());     // Catch: Exception -> L10
    L8:
        pvs("getTemplateInfo", false);     // Catch: Exception -> L10
        return this.rCZ.toString();
    L10:
        return "";
    }

    public CvL icD(int r1) {
        this.Ju = r1;
        return this;
    }

    public CvL icD(SSWebView r2) {
        this.Jd = new WeakReference(r2);
        return this;
    }

    public CvL icD(String r1) {
        this.sUS = r1;
        return this;
    }

    public CvL icD(boolean r1) {
        this.cRf = r1;
        return this;
    }

    public void icD() {
        com.bytedance.sdk.component.pvs.vA r0 = this.gSd;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs();
        this.gSd = null;
    }

    public void icD(@NonNull final Uri r3) {
        String r0 = r3.getHost();     // Catch: Exception -> L17
        if ("log_event".equals(r0) == false) goto L5;
    L15:
        final String r1 = "log_event_handleUri";
        com.bytedance.sdk.openadsdk.icD.vG.pvs(new AnonymousClass2(this, r1, r3));     // Catch: Exception -> L17
        return;
    L5:
        if ("custom_event".equals(r0) == true) goto L15;
        if ("log_event_v3".equals(r0) == true) goto L15;
        if ("private".equals(r0) == false) goto L12;
    L13:
        Mxy(r3.toString());     // Catch: Exception -> L17
        return;
    L12:
        if ("dispatch_message".equals(r0) == true) goto L13;
        return;
    }

    public void icD(JSONObject r11) {
        int r0 = r11.optInt("landingStyle");
        String r3 = r11.optString(RemoteMessageConst.Notification.URL);
        String r2 = r11.optString("fallback_url");
        r11.put("is_activity", this.sq instanceof Activity);     // Catch: JSONException -> L5
    L6:
        boolean r8 = true;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.vA, this.qD, 1, r11);
        if (TextUtils.isEmpty(r3) == false) goto L9;
        return;
    L9:
        int r12 = 2;
        if (r0 != 0) goto L16;
        WebView r1 = Ju();
        if (r1 == null) goto L15;
        r1.loadUrl(r3);
    L14:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.vA, this.qD, r12, null);
    L32:
        com.bytedance.sdk.openadsdk.core.widget.icD r13 = this.yiw;
        if (r13 == null) goto L39;
        if (r8 == false) goto L40;
        r13.pvs();
        return;
    L40:
        return;
    L39:
        return;
    L15:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.vA, this.qD, -1, null);
        goto L32
    L16:
        if (r0 != 1) goto L18;
    L31:
        com.bytedance.sdk.openadsdk.Wyp.pvs.icD r14 = new com.bytedance.sdk.openadsdk.Wyp.pvs.icD();
        r14.pvs(com.bytedance.sdk.openadsdk.icD.icD.pvs.icD);
        r14.pvs(this.vA);
        r14.icD(this.qD);
        r14.pvs(-1);
        r14.pvs(false);
        r14.icD(this.vA.jhZ());
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r14);
        com.bytedance.sdk.openadsdk.utils.cR.pvs(mnm(), r3, this.vA, com.bytedance.sdk.openadsdk.icD.icD.pvs.icD);
        goto L32
    L18:
        if (r0 == 8) goto L31;
        if (r0 != 2) goto L24;
        Context r15 = mnm();
        if (com.bytedance.sdk.openadsdk.utils.cR.icD(r15, r3, this.vA, this.qD) == true) goto L32;
        com.bytedance.sdk.openadsdk.Wyp.pvs.icD r4 = new com.bytedance.sdk.openadsdk.Wyp.pvs.icD();
        r4.pvs(com.bytedance.sdk.openadsdk.icD.icD.pvs.icD);
        r4.pvs(this.vA);
        r4.icD(this.qD);
        r4.pvs(-1);
        r4.pvs(false);
        r4.icD(this.vA.jhZ());
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r4);
        HashMap r5 = new HashMap();
        r5.put("deeplink_url", r3);
        r5.put("fallback_url", r2);
        r5.put("jsb_deeplink", 1);
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.vA, this.qD, "open_fallback_url", r5);
        com.bytedance.sdk.openadsdk.utils.cR.pvs(r15, r2, this.vA, com.bytedance.sdk.openadsdk.icD.icD.pvs.icD);
        goto L32
    L24:
        r12 = 3;
        if (r0 == 3) goto L27;
        r8 = false;
        goto L32
    L27:
        if (ae.icD(mnm(), r3, this.vA, this.Ju, this.qD, false) == true) goto L14;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.vA, this.qD, -2, null);
        goto L32
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    @JavascriptInterface
    public void initRenderFinish() {
        com.bytedance.sdk.openadsdk.utils.ae.pvs(new AnonymousClass7(this));
    }

    public void kj() {
        pvs r0 = this.ZsW;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    @JavascriptInterface
    public void muteVideo(String r2) {
        final JSONObject r0 = new JSONObject(r2);     // Catch: Exception -> L4
        com.bytedance.sdk.openadsdk.utils.ae.pvs(new AnonymousClass3(this, r0));     // Catch: Exception -> L4
        return;
    L4:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.AndroidObject", "");
    }

    public com.bytedance.sdk.component.pvs.vA pvs() {
        return this.gSd;
    }

    public CvL pvs(int r1) {
        this.bNS = r1;
        return this;
    }

    public CvL pvs(View r2) {
        this.qh = new WeakReference(r2);
        return this;
    }

    public CvL pvs(com.bytedance.sdk.component.adexpress.icD.qh r1) {
        this.zM = r1;
        return this;
    }

    public CvL pvs(SSWebView r3) {
        WebView r0 = r3.getWebView();
        if (r0 != null) goto L9;
        return this;
    L9:
        com.bytedance.sdk.component.pvs.vA r1 = com.bytedance.sdk.component.pvs.vA.pvs(r0).pvs(new com.bytedance.sdk.openadsdk.so.pvs()).pvs("ToutiaoJSBridge").pvs(new AnonymousClass1(this)).pvs(so.icD().vA()).icD(true).pvs().icD();     // Catch: Exception -> L8
        this.gSd = r1;     // Catch: Exception -> L8
        com.bytedance.sdk.openadsdk.so.pvs.NB.pvs(r1, this);
        com.bytedance.sdk.openadsdk.so.pvs.pvs.pvs(this.gSd, this);
        com.bytedance.sdk.openadsdk.so.pvs.icD.pvs(this.gSd, this);
        com.bytedance.sdk.openadsdk.so.pvs.vG.pvs(this.gSd, this);
        com.bytedance.sdk.openadsdk.so.pvs.Jd.pvs(this.gSd, this);
        com.bytedance.sdk.openadsdk.so.pvs.yiw.pvs(this.gSd, this);
        com.bytedance.sdk.openadsdk.so.pvs.Mxy.pvs(this.gSd, this);
        com.bytedance.sdk.openadsdk.so.pvs.so.pvs(this.gSd, r3);
        com.bytedance.sdk.openadsdk.so.pvs.sUS.pvs(this.gSd, this);
    L7:
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.Mxy.Jd r1) {
        this.dyT = r1;
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.Mxy.Mxy r1) {
        this.ae = r1;
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.Mxy.NB r1) {
        this.ZhG = r1;
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.Mxy.icD r1) {
        this.Gp = r1;
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.Mxy.pvs r1) {
        this.ny = r1;
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.Mxy.sUS r1) {
        this.jhZ = r1;
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.core.icD.Jd r1) {
        this.CvL = r1;
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.core.model.cR r1) {
        this.vA = r1;
        if (r1 == null) goto L5;
        this.cR = r1.MY();
    L5:
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.core.nativeexpress.kj r1) {
        this.uc = r1;
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.core.widget.icD r1) {
        this.yiw = r1;
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.core.widget.pvs.pvs r1) {
        this.OhP = r1;
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.icD.vG.NB r1) {
        this.sP = r1;
        return this;
    }

    public CvL pvs(com.bytedance.sdk.openadsdk.yiw.Jd r1) {
        this.OT = r1;
        return this;
    }

    public CvL pvs(List<com.bytedance.sdk.openadsdk.core.model.cR> r1) {
        this.jlb = r1;
        return this;
    }

    public CvL pvs(Map<String, Object> r1) {
        this.pvs = r1;
        return this;
    }

    public CvL pvs(JSONObject r1) {
        this.rCZ = r1;
        return this;
    }

    public CvL pvs(boolean r1) {
        this.icD = r1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JProtect
    public JSONObject pvs(icD r21, int r22) throws Exception {
        if ("call".equals(r21.pvs) == true) goto L5;
        return null;
    L5:
        so.icD().vA();
        JSONObject r2 = new JSONObject();
        String r4 = r21.vG;
        r4.hashCode();
        boolean r7 = false;
        int r8 = -1;
        switch(r4.hashCode()) {
            case -2036781162: goto L145;
            case -1423303823: goto L141;
            case -1330994877: goto L137;
            case -1169135450: goto L133;
            case -1023873614: goto L129;
            case -844321441: goto L125;
            case -800853518: goto L121;
            case -794273169: goto L117;
            case -715147645: goto L113;
            case -511324706: goto L109;
            case -489318846: goto L105;
            case -278382602: goto L101;
            case -173752734: goto L97;
            case 27837080: goto L93;
            case 94756344: goto L89;
            case 105049135: goto L85;
            case 399543522: goto L81;
            case 402955465: goto L77;
            case 425443791: goto L73;
            case 442647767: goto L69;
            case 571273292: goto L65;
            case 650209982: goto L61;
            case 672928467: goto L57;
            case 711635577: goto L53;
            case 885131792: goto L49;
            case 1107374321: goto L45;
            case 1151744482: goto L41;
            case 1237100796: goto L37;
            case 1532142616: goto L33;
            case 1634511418: goto L29;
            case 1713585602: goto L25;
            case 1731806400: goto L21;
            case 1979895452: goto L17;
            case 2086000188: goto L13;
            case 2105008900: goto L9;
            default: goto L7;
        };
    L7:
        byte r5 = -1;
    L148:
        switch(r5) {
            case 0: goto L241;
            case 1: goto L240;
            case 2: goto L239;
            case 3: goto L238;
            case 4: goto L235;
            case 5: goto L234;
            case 6: goto L233;
            case 7: goto L232;
            case 8: goto L229;
            case 9: goto L228;
            case 10: goto L227;
            case 11: goto L226;
            case 12: goto L223;
            case 13: goto L212;
            case 14: goto L211;
            case 15: goto L208;
            case 16: goto L205;
            case 17: goto L204;
            case 18: goto L199;
            case 19: goto L196;
            case 20: goto L195;
            case 21: goto L189;
            case 22: goto L246;
            case 23: goto L188;
            case 24: goto L182;
            case 25: goto L181;
            case 26: goto L180;
            case 27: goto L179;
            case 28: goto L176;
            case 29: goto L175;
            case 30: goto L174;
            case 31: goto L173;
            case 32: goto L155;
            case 33: goto L154;
            case 34: goto L150;
            default: goto L246;
        };
    L150:
        Context r3 = this.sq;
        if ((r3 instanceof com.bytedance.sdk.openadsdk.core.video.vG.icD) == false) goto L246;
        com.bytedance.sdk.openadsdk.core.video.vG.icD r6 = (com.bytedance.sdk.openadsdk.core.video.vG.icD) r3;
    L153:
        r6.Jd();
        goto L246
    L154:
        zM();
        goto L246
    L155:
        JSONObject r9 = r21.Jd;
        if (r9 == null) goto L246;
        JSONObject r10 = r9.getJSONObject("extJson");
        if (r10 == null) goto L246;
        if (r10.has("category") == false) goto L246;
        if (r10.has(RemoteMessageConst.Notification.TAG) == false) goto L246;
        if (r10.has("label") == false) goto L246;
        String r11 = r10.optString("category");
        String r12 = r10.optString(RemoteMessageConst.Notification.TAG);
        String r13 = r10.optString("label");
        long r14 = r9.optLong("value");
        long r16 = r9.optLong("extValue");
        r10.putOpt("ua_policy", Integer.valueOf(this.bNS));     // Catch: Exception -> L168
    L170:
        if ("click".equals(r13) == false) goto L172;
        r10 = uc(r10);
    L172:
        String r15 = pvs(r12, r13);
        boolean r17 = com.bytedance.sdk.openadsdk.core.model.mnm.Jd(this.vA);
        pvs(r10, r17, r13);
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.vA, r11, r15, r13, r14, r16, r10, r17);
        goto L246
    L173:
        so(r2);
        goto L246
    L174:
        pvs(r21, r2);
        goto L246
    L175:
        Wyp(r21.Jd);
        goto L246
    L176:
        com.bytedance.sdk.openadsdk.Mxy.Jd r18 = this.dyT;
        if (r18 == null) goto L246;
        r18.pvs();
        goto L246
    L179:
        IP(r21.Jd);
        goto L246
    L180:
        qh(r21.Jd);
        goto L246
    L181:
        cR();
        goto L246
    L182:
        AudioManager r19 = (AudioManager) mnm.pvs().getSystemService("audio");
        if (r19 == null) goto L185;
        r8 = r19.getStreamVolume(3);
    L185:
        if (r8 > 0) goto L187;
        r7 = true;
    L187:
        r2.put("endcard_mute", r7);
        goto L246
    L188:
        Ju(r2);
        goto L246
    L189:
        JSONObject r20 = this.rCZ;
        if (r20 == null) goto L194;
        r20.put("setting", rCZ());
        com.bytedance.sdk.openadsdk.core.model.cR r23 = this.vA;
        if (r23 == null) goto L194;
        this.rCZ.put("extension", r23.RKd());
    L194:
        r2 = this.rCZ;
        goto L246
    L195:
        mnm(r21.Jd);
        goto L246
    L196:
        this.vG = true;
        com.bytedance.sdk.openadsdk.Mxy.NB r24 = this.ZhG;
        if (r24 == null) goto L246;
        r24.pvs();
        goto L246
    L199:
        com.bytedance.sdk.openadsdk.core.model.cR r25 = this.vA;
        if (r25 == null) goto L246;
        if (TextUtils.isEmpty(r25.Pj()) == true) goto L246;
        r2.put(RemoteMessageConst.DATA, this.vA.Pj());
        goto L246
    L204:
        r2.put("viewStatus", this.cRf ? 1 : 0);
        goto L246
    L205:
        JSONObject r26 = IP();
        if (r26 == null) goto L246;
    L225:
        r2 = r26;
        goto L246
    L208:
        com.bytedance.sdk.openadsdk.yiw.vG r27 = this.Mxy;
        if (r27 == null) goto L246;
        r27.pvs(r21.Jd);
        goto L246
    L211:
        sUS();
        goto L246
    L212:
        this.od = true;
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.vA, this.qD, 1, null);
        com.bytedance.sdk.openadsdk.core.icD.Jd r28 = this.CvL;
        if (r28 == null) goto L215;
        r28.icD(this.gA);
        goto L246
    L215:
        com.bytedance.sdk.openadsdk.yiw.vG r29 = this.Mxy;
        if (r29 == null) goto L222;
        Context r30 = this.sq;
        if (r30 == null) goto L222;
        r29.pvs(r30, r21.Jd, this.qD);
        r6 = this.ea;
        if (r6 == null) goto L246;
    L222:
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.vA, this.qD, -2, null);
        goto L246
    L223:
        r26 = this.dX;
        if (r26 == null) goto L246;
    L226:
        vA(r21.Jd);
        goto L246
    L227:
        cR(r2);
        goto L246
    L228:
        uc();
        goto L246
    L229:
        com.bytedance.sdk.openadsdk.Mxy.pvs r31 = this.ny;
        if (r31 == null) goto L246;
        int r32 = r31.icD();
        int r33 = this.ny.pvs();
        r2.put("width", r32);
        r2.put("height", r33);
        goto L246
    L232:
        pvs(r2, r21.NB);
        goto L246
    L233:
        vG(r21.Jd);
        goto L246
    L234:
        Mxy(r21.Jd);
        goto L246
    L235:
        JSONObject r34 = r21.Jd;
        if (pvs(r34, r2) == false) goto L246;
        icD(r34);
        goto L246
    L238:
        kj(r21.Jd);
        goto L246
    L239:
        vA();
        goto L246
    L240:
        yiw(r2);
        goto L246
    L241:
        ny();
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.vA, this.qD, 0, null);
        Context r110 = this.sq;
        if (r110 == null) goto L244;
        this.Mxy.pvs(r110, r21.Jd, this.kj, this.Ju, this.mnm);
        goto L246
    L244:
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.vA, this.qD, -1, null);
    L246:
        if (r22 == 1) goto L248;
    L250:
        return r2;
    L248:
        if (TextUtils.isEmpty(r21.icD) == true) goto L250;
        icD(r21.icD, r2);
        so.icD().vA();
        goto L250
    L9:
        if (r4.equals("landscape_click") == false) goto L7;
        r5 = 34;
        goto L148
    L13:
        if (r4.equals("skipVideo") == false) goto L7;
        r5 = 33;
        goto L148
    L17:
        if (r4.equals("sendLog") == false) goto L7;
        r5 = 32;
        goto L148
    L21:
        if (r4.equals("playable_style") == false) goto L7;
        r5 = 31;
        goto L148
    L25:
        if (r4.equals("getNetworkData") == false) goto L7;
        r5 = 30;
        goto L148
    L29:
        if (r4.equals("endcard_load") == false) goto L7;
        r5 = 29;
        goto L148
    L33:
        if (r4.equals("removeLoading") == false) goto L7;
        r5 = 28;
        goto L148
    L37:
        if (r4.equals("renderDidFinish") == false) goto L7;
        r5 = 27;
        goto L148
    L41:
        if (r4.equals("muteVideo") == false) goto L7;
        r5 = 26;
        goto L148
    L45:
        if (r4.equals("pauseWebViewTimers") == false) goto L7;
        r5 = 25;
        goto L148
    L49:
        if (r4.equals("getVolume") == false) goto L7;
        r5 = 24;
        goto L148
    L53:
        if (r4.equals("getCurrentVideoState") == false) goto L7;
        r5 = 23;
        goto L148
    L57:
        if (r4.equals("cancel_download_app_ad") == false) goto L7;
        r5 = 22;
        goto L148
    L61:
        if (r4.equals("getTemplateInfo") == false) goto L7;
        r5 = 21;
        goto L148
    L65:
        if (r4.equals("dynamicTrack") == false) goto L7;
        r5 = 20;
        goto L148
    L69:
        if (r4.equals("sendReward") == false) goto L7;
        r5 = 19;
        goto L148
    L73:
        if (r4.equals("getNativeSiteCustomData") == false) goto L7;
        r5 = 18;
        goto L148
    L77:
        if (r4.equals("isViewable") == false) goto L7;
        r5 = 17;
        goto L148
    L81:
        if (r4.equals("getCloseButtonInfo") == false) goto L7;
        r5 = 16;
        goto L148
    L85:
        if (r4.equals("unsubscribe_app_ad") == false) goto L7;
        r5 = 15;
        goto L148
    L89:
        if (r4.equals("close") == false) goto L7;
        r5 = 14;
        goto L148
    L93:
        if (r4.equals("download_app_ad") == false) goto L7;
        r5 = 13;
        goto L148
    L97:
        if (r4.equals("getTeMaiAds") == false) goto L7;
        r5 = 12;
        goto L148
    L101:
        if (r4.equals("send_temai_product_ids") == false) goto L7;
        r5 = 11;
        goto L148
    L105:
        if (r4.equals("getMaterialMeta") == false) goto L7;
        r5 = 10;
        goto L148
    L109:
        if (r4.equals("openPrivacy") == false) goto L7;
        r5 = 9;
        goto L148
    L113:
        if (r4.equals("getScreenSize") == false) goto L7;
        r5 = 8;
        goto L148
    L117:
        if (r4.equals("appInfo") == false) goto L7;
        r5 = 7;
        goto L148
    L121:
        if (r4.equals("clickEvent") == false) goto L7;
        r5 = 6;
        goto L148
    L125:
        if (r4.equals("webview_time_track") == false) goto L7;
        r5 = 5;
        goto L148
    L129:
        if (r4.equals("openAdLandPageLinks") == false) goto L7;
        r5 = 4;
        goto L148
    L133:
        if (r4.equals("changeVideoState") == false) goto L7;
        r5 = 3;
        goto L148
    L137:
        if (r4.equals("pauseWebView") == false) goto L7;
        r5 = 2;
        goto L148
    L141:
        if (r4.equals("adInfo") == false) goto L7;
        r5 = 1;
        goto L148
    L145:
        if (r4.equals("subscribe_app_ad") == false) goto L7;
        r5 = 0;
        goto L148
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.what != 11) goto L13;
        Object r4 = r3.obj;
        if ((r4 instanceof icD) == false) goto L14;
        pvs((icD) r4, 1);     // Catch: Exception -> L10
        return;
    L15:
        return;
    L14:
        return;
    }

    public void pvs(pvs r1) {
        this.ZsW = r1;
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.video.vG.icD r1) {
        this.ea = r1;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    public void pvs(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L11;
        return;
    L11:
        JSONObject r0 = new JSONObject(r3);     // Catch: JSONException -> L9
        int r4 = r0.optInt(CrashHianalyticsData.TIME);     // Catch: JSONException -> L9
        String r1 = r0.optString("flag");     // Catch: JSONException -> L9
        com.bytedance.sdk.openadsdk.core.nativeexpress.kj r2 = this.uc;     // Catch: JSONException -> L9
        if (r2 == null) goto L13;
        r2.pvs(r4, r1);     // Catch: JSONException -> L9
        return;
    L13:
        return;
    L9:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.AndroidObject", "requestPauseVideo json exception");
    }

    @Override // com.bytedance.sdk.openadsdk.yiw.icD
    public void pvs(String r1, JSONObject r2) {
        vG(r1, r2);
    }

    @JProtect
    public void pvs(JSONObject r8, final com.bytedance.sdk.openadsdk.Mxy.vG r9) {
        if (r9 != null) goto L27;
        return;
    L27:
        final com.bytedance.sdk.openadsdk.Mxy.vG r0 = new AnonymousClass9(this, r9);     // Catch: Exception -> L24
        if (this.vA != null) goto L7;
    L22:
        r0.pvs(false, null);     // Catch: Exception -> L24
        return;
    L7:
        if (TextUtils.isEmpty(this.kj) == true) goto L22;
        int r10 = this.vA.VLm();     // Catch: Exception -> L24
        AdSlot r1 = this.vA.jlb();     // Catch: Exception -> L24
        com.bytedance.sdk.openadsdk.core.model.uc r2 = new com.bytedance.sdk.openadsdk.core.model.uc();     // Catch: Exception -> L24
        r2.sUS = true;     // Catch: Exception -> L24
        if (this.vA.gSd() == null) goto L12;
        r2.so = 2;     // Catch: Exception -> L24
    L12:
        JSONObject r3 = this.cR;     // Catch: Exception -> L24
        if (r3 != null) goto L15;
        r3 = new JSONObject();     // Catch: Exception -> L24
    L15:
        if (r8 == null) goto L20;
        Iterator<String> r4 = r8.keys();     // Catch: Exception -> L24
    L18:
        if (r4.hasNext() == false) goto L20;
        String r5 = r4.next();     // Catch: Exception -> L24
        r3.put(r5, r8.opt(r5));     // Catch: Exception -> L24
    L20:
        r2.yiw = r3;     // Catch: Exception -> L24
        mnm.vG().pvs(r1, r2, r10, new AnonymousClass10(this, r0));     // Catch: Exception -> L24
        return;
    L24:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.AndroidObject", "get ads error", e);
    }

    public boolean pvs(Uri r4) {
        if (r4 != null) goto L14;
        return false;
    L14:
        if ("bytedance".equals(r4.getScheme()) == true) goto L8;
        return false;
    L8:
        String r5 = r4.getHost();     // Catch: Exception -> L13
        if (so.containsKey(r5) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public void qh() {
        com.bytedance.sdk.openadsdk.yiw.vG r0 = this.Mxy;
        if (r0 == null) goto L5;
        r0.pvs();
    L5:
        this.sq = null;
        this.ea = null;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    @JavascriptInterface
    public void renderDidFinish(String r2) {
        IP(new JSONObject(r2));     // Catch: Exception -> L4
        return;
    }

    public void sUS() {
        if (this.yWX == false) goto L8;
        com.bytedance.sdk.openadsdk.Mxy.icD r0 = this.Gp;
        if (r0 == null) goto L8;
        r0.pvs();
        return;
    L8:
        Context r1 = this.sq;
        if ((r1 instanceof Activity) == true) goto L11;
        return;
    L11:
        if (com.bytedance.sdk.openadsdk.utils.cR.pvs((Activity) r1) == false) goto L15;
        ((Activity) this.sq).finish();
        return;
    }

    public void sUS(String r1) {
        this.qD = r1;
    }

    public void sUS(JSONObject r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r4 = r3.optInt("index");
        com.bytedance.sdk.openadsdk.core.model.cR r0 = this.vA;
        if ((r0 instanceof com.bytedance.sdk.openadsdk.core.model.zM) == false) goto L16;
        com.bytedance.sdk.openadsdk.core.model.pvs r1 = ((com.bytedance.sdk.openadsdk.core.model.zM) r0).wgm();
        if (r1 == null) goto L17;
        List<com.bytedance.sdk.openadsdk.core.model.cR> r2 = r1.vG();
        if (r4 >= 0) goto L11;
        return;
    L11:
        if (r4 >= r2.size()) goto L19;
        pvs(r2.get(r4), this.qD, false);
        com.bytedance.sdk.openadsdk.core.video.vG.icD r5 = this.ea;
        if (r5 == null) goto L20;
        r5.Jd();
        return;
    L20:
        return;
    L19:
        return;
    L17:
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.icD
    @JavascriptInterface
    public void skipVideo() {
        com.bytedance.sdk.openadsdk.utils.ae.pvs(new AnonymousClass6(this));
    }

    public boolean so() {
        return this.od;
    }

    public CvL vG(String r1) {
        this.Wyp = r1;
        return this;
    }

    public com.bytedance.sdk.openadsdk.core.model.cR vG() {
        return this.vA;
    }

    public void vG(int r2) {
        com.bytedance.sdk.openadsdk.core.nativeexpress.kj r0 = this.uc;
        if (r0 == null) goto L6;
        r0.icD(r2);
        return;
    }

    public void vG(JSONObject r42) {
        if (r42 != null) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.utils.zM.pvs("TTAD.AndroidObject", "trigger Class1 method1");
        String r4 = r42.optString("adId");     // Catch: Exception -> L15
        int r5 = r42.optInt("areaType", 1);     // Catch: Exception -> L15
        String r7 = r42.optString("clickAreaType");     // Catch: Exception -> L15
        JSONObject r8 = r42.optJSONObject("clickInfo");     // Catch: Exception -> L15
        double r9 = 0.0d;
        if (r8 == null) goto L9;
        double r11 = r8.optDouble("down_x", 0.0d);     // Catch: Exception -> L15
        double r13 = r8.optDouble("down_y", 0.0d);     // Catch: Exception -> L15
        double r15 = r8.optDouble("up_x", 0.0d);     // Catch: Exception -> L15
        double r17 = r8.optDouble("up_y", 0.0d);     // Catch: Exception -> L15
        double r19 = r8.optDouble("down_time", 0.0d);     // Catch: Exception -> L15
        double r21 = r8.optDouble("up_time", 0.0d);     // Catch: Exception -> L15
        double r23 = r8.optDouble("button_x", 0.0d);     // Catch: Exception -> L15
        double r25 = r8.optDouble("button_y", 0.0d);     // Catch: Exception -> L15
        double r27 = r8.optDouble("button_width", 0.0d);     // Catch: Exception -> L15
        double r10 = r8.optDouble("button_height", 0.0d);     // Catch: Exception -> L15
        JSONObject r6 = r8.optJSONObject("rectInfo");     // Catch: Exception -> L15
        double r39 = r10;
        r9 = r11;
        double r12 = r15;
        double r29 = r19;
        double r31 = r21;
        double r33 = r23;
        double r35 = r25;
        double r37 = r27;
        double r3 = r17;
    L10:
        com.bytedance.sdk.openadsdk.core.model.IP r1 = new com.bytedance.sdk.openadsdk.core.model.IP.pvs().Jd((float) r9).vG((float) r13).icD((float) r12).pvs((float) r3).icD((long) r29).pvs((long) r31).vG((int) r33).Jd((int) r35).NB((int) r37).sUS((int) r39).pvs(r7).pvs(null).pvs(true).icD(r5).pvs(r6).pvs(r42.optInt("clickAreaCategory", -1)).icD(r8).pvs();     // Catch: Exception -> L15
        com.bytedance.sdk.component.adexpress.icD.qh r14 = this.zM;     // Catch: Exception -> L15
        if (r14 == null) goto L13;
        r14.pvs(null, r5, r1);     // Catch: Exception -> L15
    L13:
        pvs(r4, r5, r1);     // Catch: Exception -> L15
        return;
    L9:
        r3 = 0.0d;
        r12 = 0.0d;
        r13 = 0.0d;
        r29 = 0.0d;
        r31 = 0.0d;
        r33 = 0.0d;
        r35 = 0.0d;
        r37 = 0.0d;
        r39 = 0.0d;
        r6 = null;
    L15:
        com.bytedance.sdk.component.adexpress.icD.qh r2 = this.zM;
        if (r2 == null) goto L21;
        r2.pvs(null, -1, null);
        return;
    }

    public void vG(boolean r1) {
        this.vG = r1;
    }

    public void yiw() {
        com.bytedance.sdk.openadsdk.core.nativeexpress.kj r0 = this.uc;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }
}
