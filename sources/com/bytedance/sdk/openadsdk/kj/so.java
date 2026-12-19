package com.bytedance.sdk.openadsdk.kj;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class so {
    private float ABo;
    private JSONObject AEt;
    private pvs Ayu;
    private int BSi;
    private int BiC;
    private List<JSONObject> CSZ;
    private long Ca;
    private int CjQ;
    private long CvL;
    private int Cwg;
    private String EFw;
    private int FFl;
    private boolean FJ;
    private String FN;
    private int GcG;
    private int Gp;
    private int HWd;
    private Runnable IP;
    private int Irm;
    public final String Jd;
    private String Je;
    private Runnable Ju;
    private String LDD;
    private int LEC;
    private boolean LHy;
    private int Lxj;
    private boolean MA;
    private com.bytedance.sdk.openadsdk.kj.pvs MY;
    private JSONObject Mnp;
    private Runnable Mxy;
    public final String NB;
    private boolean OT;
    private int Oa;
    private String OhP;
    private int OyE;
    private long Pj;
    private int RGX;
    private float RKd;
    private volatile boolean RgU;
    private String SE;
    private String SJ;
    private String SLG;
    private float Tdd;
    private int UYh;
    private String VLm;
    private int VVr;
    private volatile boolean VXe;
    private sUS Wby;
    private Runnable Wyp;
    private int Ye;
    private boolean ZhG;
    private JSONObject Zm;
    private int ZsW;
    private long ae;
    private icD bNS;
    private long cGU;
    private boolean cR;
    private long cRf;
    private boolean cUm;
    private int cnN;
    private long dX;
    private long dx;
    private String dyT;
    private boolean eOd;
    private boolean ea;
    private WebView elv;
    private long gA;
    private long gSd;
    public final String icD;
    private String ig;
    private String jhZ;
    private long jlb;
    private String joF;
    private final Handler kj;
    private ViewTreeObserver.OnGlobalLayoutListener lHK;
    private String mRq;
    private boolean mnm;
    private boolean mo;
    private int nS;
    private int neB;
    private boolean ny;
    private String od;
    private String pR;
    public final String pvs;
    private long qD;
    private int qVe;
    private int qd;
    private Runnable qh;
    private String rCZ;
    private int rW;
    private vG rcB;
    private long sP;
    private Map<String, String> sR;
    private final String sUS;
    private final Handler so;
    private int sq;
    private WeakReference<View> tCd;
    private Context tQ;
    private boolean thO;
    private String uc;
    private boolean vA;
    public final String vG;
    private String wjr;
    private boolean wr;
    private String xa;
    private int yWX;
    private JSONObject yhq;
    private final String yiw;
    private Set<String> zM;
    private boolean zn;

    public static final enum pvs extends Enum<pvs> {
        public static final pvs Jd = null;
        private static final /* synthetic */ pvs[] NB = null;
        public static final pvs icD = null;
        public static final pvs pvs = null;
        public static final pvs vG = null;

        static {
            pvs r0 = new pvs("LAND_PAGE", 0);
            pvs = r0;
            pvs r1 = new pvs("FEED", 1);
            icD = r1;
            pvs r3 = new pvs("OTHER", 2);
            vG = r3;
            pvs r5 = new pvs("FEED_AWEME", 3);
            Jd = r5;
            NB = new pvs[]{r0, r1, r3, r5};
        }

        private pvs(String r1, int r2) {
            super(r1, r2);
        }

        public static pvs valueOf(String r1) {
            return (pvs) Enum.valueOf(pvs.class, r1);
        }

        public static pvs[] values() {
            return (pvs[]) NB.clone();
        }
    }

    private so(Context r9, WebView r10, vG r11, com.bytedance.sdk.openadsdk.kj.pvs r12, pvs r13) {
        this.sUS = "playable_stuck_check_ping";
        this.yiw = "playable_apply_media_permission_callback";
        this.so = new Handler(Looper.getMainLooper());
        this.kj = new Handler(Looper.getMainLooper());
        this.mnm = true;
        this.vA = true;
        this.cR = true;
        this.pvs = "PL_sdk_playable_global_viewable";
        this.icD = "PL_sdk_page_screen_blank";
        this.vG = "PL_sdk_playable_destroy_analyze_summary";
        this.Jd = "PL_sdk_playable_hardware_dialog_cancel";
        this.NB = "PL_sdk_playable_hardware_dialog_setting";
        this.zM = new HashSet(Arrays.asList(new String[]{"adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"}));
        this.uc = null;
        this.rCZ = "embeded_ad";
        this.OT = true;
        this.ny = true;
        this.ZhG = false;
        this.dyT = "";
        this.dX = 10;
        this.CvL = 10;
        this.Gp = 700;
        this.ae = 0;
        this.gA = 0;
        this.jlb = -1;
        this.dx = -1;
        this.Pj = -1;
        this.cRf = -1;
        this.sP = -1;
        this.gSd = -1;
        this.qD = -1;
        this.od = "";
        this.OhP = "";
        this.jhZ = "";
        this.SE = "";
        this.yWX = 0;
        this.sq = 0;
        this.ea = false;
        this.ZsW = 0;
        this.CjQ = -1;
        this.BSi = 0;
        this.cnN = 0;
        this.OyE = 0;
        this.joF = null;
        this.thO = false;
        this.qd = 0;
        this.rW = 0;
        this.Cwg = 0;
        this.neB = 0;
        this.cGU = 0;
        this.Ca = 0;
        this.HWd = -2;
        this.Ye = 0;
        this.UYh = 0;
        this.FFl = 0;
        this.yhq = new JSONObject();
        this.sR = new HashMap();
        this.AEt = new JSONObject();
        this.ig = "";
        this.Tdd = 0.0f;
        this.ABo = 0.0f;
        this.MA = false;
        this.eOd = false;
        this.cUm = false;
        this.CSZ = new ArrayList();
        this.FJ = true;
        this.RgU = true;
        this.VXe = true;
        this.lHK = new AnonymousClass1(this);
        this.HWd = 0;
        this.Ayu = r13;
        this.elv = r10;
        Mxy.pvs(r10);
        pvs(r10);
        pvs(r9, r11, r12);
    }

    static /* synthetic */ Handler Jd(so r0) {
        return r0.so;
    }

    private String Jd(String r3, String r4) {
        String r5 = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", new Object[]{r3, Uri.encode(r4)});
        this.FN = r5;
        return r5;
    }

    static /* synthetic */ int Ju(so r2) {
        int r0 = r2.sq;
        r2.sq = r0 + 1;
        return r0;
    }

    static /* synthetic */ long Mxy(so r2) {
        return r2.Ca;
    }

    static /* synthetic */ Runnable NB(so r0) {
        return r0.Mxy;
    }

    private void NB(String r3, JSONObject r4) {
        int r5 = this.HWd;     // Catch: JSONException -> L37
        if (r5 != 0) goto L13;
        if (this.Ayu != pvs.pvs) goto L8;
    L10:
        String r6 = this.FN;     // Catch: JSONException -> L37
    L11:
        r4.put("playable_url", r6);     // Catch: JSONException -> L37
    L23:
        r4.put("playable_render_type", this.HWd);     // Catch: JSONException -> L37
        if (this.MY != null) goto L26;
        return;
    L26:
        if (this.HWd != 0) goto L34;
        if (this.Ayu == pvs.pvs) goto L30;
    L31:
        this.MY.pvs(r4);     // Catch: JSONException -> L37
        return;
    L30:
        if (qh(this.FN) == true) goto L31;
    L34:
        if (this.HWd == 0) goto L40;
        this.MY.pvs(r4);     // Catch: JSONException -> L37
        return;
    L40:
        return;
    L8:
        if (qh(this.FN) == true) goto L10;
        qD();     // Catch: JSONException -> L37
        goto L10
    L13:
        if (r5 != 3) goto L15;
    L22:
        r6 = Jd(this.VLm, this.LDD);     // Catch: JSONException -> L37
        goto L11
    L15:
        if (r5 == 4) goto L22;
        if (r5 != 1) goto L20;
    L21:
        r6 = vG(this.SLG, this.Je);     // Catch: JSONException -> L37
        goto L11
    L20:
        if (r5 != 2) goto L23;
    }

    static /* synthetic */ long Wyp(so r2) {
        return r2.cGU;
    }

    private void gSd() {
        this.bNS = new icD(this, this.Gp);
        this.Mxy = new AnonymousClass3(this);
        this.Wyp = new AnonymousClass4(this);
        this.Ju = new AnonymousClass5(this);
        this.IP = new AnonymousClass6(this);
        this.qh = new AnonymousClass7(this);
    }

    static /* synthetic */ long icD(so r0, long r1) {
        r0.Ca = r1;
        return r1;
    }

    private void icD(View r3) {
        if (r3 != null) goto L14;
        return;
    L14:
    L11:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "resetViewDataJsonByView error", th);
        return;
    L5:
        if (this.UYh == r3.getWidth()) goto L7;
    L9:
        this.UYh = r3.getWidth();     // Catch: Throwable -> L11
        this.FFl = r3.getHeight();     // Catch: Throwable -> L11
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L11
        r4.put("width", this.UYh);     // Catch: Throwable -> L11
        r4.put("height", this.FFl);     // Catch: Throwable -> L11
        pvs("resize", r4);     // Catch: Throwable -> L11
        this.yhq = r4;     // Catch: Throwable -> L11
        return;
    L7:
        if (this.FFl != r3.getHeight()) goto L9;
    }

    static /* synthetic */ boolean icD(so r0) {
        return r0.OT;
    }

    static /* synthetic */ boolean icD(so r0, boolean r1) {
        r0.RgU = r1;
        return r1;
    }

    static /* synthetic */ int kj(so r2) {
        int r0 = r2.yWX;
        r2.yWX = r0 + 1;
        return r0;
    }

    private void od() {
        this.bNS.pvs(System.currentTimeMillis());
        Handler r0 = this.kj;
        if (r0 == null) goto L18;
        int r1 = this.HWd;
        if (r1 != 0) goto L10;
        Runnable r2 = this.Ju;
        if (r2 == null) goto L10;
        r0.post(r2);
    L16:
        this.bNS.pvs(500);
        return;
    L10:
        if (r1 != 1) goto L12;
    L13:
        Runnable r3 = this.IP;
        if (r3 == null) goto L16;
        r0.post(r3);
        goto L16
    L12:
        if (r1 != 2) goto L16;
    }

    static /* synthetic */ long pvs(so r0, long r1) {
        r0.cGU = r1;
        return r1;
    }

    public static so pvs(Context r7, WebView r8, vG r9, com.bytedance.sdk.openadsdk.kj.pvs r10) {
        if (r8 == null) goto L8;
        if (r9 == null) goto L10;
        if (r10 != null) goto L7;
        return null;
    L7:
        return new so(r7, r8, r9, r10, pvs.pvs);
    L10:
        return null;
    L8:
        return null;
    }

    static /* synthetic */ WeakReference pvs(so r0) {
        return r0.tCd;
    }

    private void pvs(Context r2, vG r3, com.bytedance.sdk.openadsdk.kj.pvs r4) {
        this.uc = UUID.randomUUID().toString();
        this.tQ = r2;
        this.MY = r4;
        this.rcB = r3;
        Wyp.pvs(r4);
        this.Wby = new sUS(this);
        gSd();
    }

    static /* synthetic */ void pvs(so r0, View r1) {
        r0.icD(r1);
    }

    static /* synthetic */ boolean pvs(so r0, boolean r1) {
        r0.OT = r1;
        return r1;
    }

    private void qD() {
        if (this.AEt == null) goto L17;
        String r0 = this.FN;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.contains("/cid_") == false) goto L9;
        return;
    L9:
        String r1 = this.AEt.optString("cid");
        if (TextUtils.isEmpty(r1) == true) goto L19;
        String r2 = Uri.parse(this.FN).getHost();
        if (TextUtils.isEmpty(r2) == false) goto L15;
        this.FN += "/cid_" + r1;
        return;
    L15:
        this.FN = this.FN.replace(r2, r2 + "/cid_" + r1);
        return;
    L19:
        return;
    }

    static /* synthetic */ int qh(so r0) {
        return r0.Gp;
    }

    private boolean qh(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return false;
    L5:
        if (r2.contains("/union-fe/playable/") == false) goto L7;
        return true;
    L7:
        if (r2.contains("/union-fe-sg/playable/") == false) goto L9;
        return true;
    L9:
        if (r2.contains("/union-fe-i18n/playable/") == false) goto L16;
        return true;
    L16:
        return false;
    }

    static /* synthetic */ WebView sUS(so r0) {
        return r0.elv;
    }

    static /* synthetic */ Handler so(so r0) {
        return r0.kj;
    }

    static /* synthetic */ Runnable vG(so r0) {
        return r0.Wyp;
    }

    private String vG(String r6, String r7) {
        if (TextUtils.isEmpty(this.SJ) == false) goto L19;
        if (TextUtils.isEmpty(this.ig) == true) goto L19;
        Uri r8 = Uri.parse(this.ig);
        String r9 = r8.getHost();
        String r4 = "";
        if ("lynxview".equalsIgnoreCase(r9) == true) goto L13;
        if (r9 != null) goto L10;
    L12:
        String r0 = "";
    L14:
        Uri.Builder r10 = new Uri.Builder().scheme(r8.getScheme()).authority(r9).appendQueryParameter("surl", r4);
        if (TextUtils.isEmpty(r0) == true) goto L17;
        r10.appendQueryParameter("playable_hash", r0);
    L17:
        this.SJ = r10.toString();
        goto L19
    L10:
        if (r9.contains("lynxview") == false) goto L12;
    L13:
        r4 = r8.getQueryParameter("surl");
        r0 = r8.getQueryParameter("playable_hash");
    L19:
        return this.SJ;
    }

    private void vG(int r2, String r3) {
        com.bytedance.sdk.openadsdk.kj.pvs r0 = this.MY;
        if (r0 == null) goto L6;
        r0.pvs(r2, r3);
        return;
    }

    static /* synthetic */ icD yiw(so r0) {
        return r0.bNS;
    }

    public void CvL() {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L14
        if (this.sP <= 0) goto L6;
        r0.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.sP);     // Catch: JSONException -> L14
    L9:
        if (this.Pj <= 0) goto L11;
        r0.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.Pj);     // Catch: JSONException -> L14
    L12:
        vG("PL_sdk_material_first_frame_show", r0);     // Catch: JSONException -> L14
        return;
    L11:
        r0.put("playable_material_first_frame_load_duration", 0);     // Catch: JSONException -> L14
        goto L12
    L6:
        r0.put("playable_material_first_frame_show_duration", 0);     // Catch: JSONException -> L14
    }

    public void Gp() {
        this.Ca = System.currentTimeMillis();
        int r0 = this.HWd;
        if (r0 != 1) goto L5;
    L6:
        icD r1 = this.bNS;
        if (r1 == null) goto L11;
        r1.pvs(System.currentTimeMillis());
        return;
    L11:
        return;
    L5:
        if (r0 == 2) goto L6;
    }

    public JSONObject IP() {
        boolean r2 = true;
        if (Build.VERSION.SDK_INT < 33) goto L5;
        boolean r0 = NB.pvs(this.tQ, "android.permission.READ_MEDIA_IMAGES");     // Catch: Throwable -> L13
        boolean r1 = true;
    L6:
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L13
        r3.put("isHasRead", r0);     // Catch: Throwable -> L13
        r3.put("isHasWrite", r1);     // Catch: Throwable -> L13
        if (r0 == false) goto L10;
        if (r1 == false) goto L10;
    L11:
        r3.put("result", r2);     // Catch: Throwable -> L13
        return r3;
    L10:
        r2 = false;
        goto L11
    L5:
        r0 = NB.pvs(this.tQ, "android.permission.READ_EXTERNAL_STORAGE");     // Catch: Throwable -> L13
        r1 = NB.pvs(this.tQ, "android.permission.WRITE_EXTERNAL_STORAGE");     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "getCameraPermission error", th);
        return new JSONObject();
    }

    public so Jd(String r1) {
        this.EFw = r1;
        return this;
    }

    public so Jd(boolean r1) {
        this.FJ = r1;
        return this;
    }

    public String Jd() {
        return this.pR;
    }

    public JSONObject Jd(String r2, JSONObject r3) {
        System.currentTimeMillis();
        if (yiw.pvs() == false) goto L6;
        if (r3 == null) goto L6;
        r3.toString();
    L6:
        JSONObject r4 = this.Wby.pvs(r2, r3);
        if (yiw.pvs() == false) goto L11;
        System.currentTimeMillis();
        if (r4 == null) goto L11;
        r4.toString();
    L11:
        return r4;
    }

    public void Jd(JSONObject r2) {
        if (r2 == null) goto L5;
        this.joF = r2.optString("section");
        return;
    }

    public JSONObject Ju() {
        boolean r0 = NB.pvs(this.tQ, "android.permission.CAMERA");     // Catch: Throwable -> L4
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L4
        r1.put("result", r0);     // Catch: Throwable -> L4
        return r1;
    L4:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "getCameraPermission error", th);
        return new JSONObject();
    }

    public void Mxy(String r2) {
        this.so.post(new AnonymousClass10(this));
    }

    public void Mxy(JSONObject r3) {
        if (r3 == null) goto L12;
        boolean r4 = r3.optBoolean("success", true);
        if (r4 == false) goto L6;
        this.Ye = 3;
        jlb();
    L7:
        if (r4 == false) goto L9;
        return;
    L9:
        if (this.OT == false) goto L14;
        this.OT = false;
        this.RgU = false;
        this.VXe = false;
        this.so.removeCallbacks(this.Mxy);
        this.so.removeCallbacks(this.Wyp);
        pvs(4, "CaseRenderFail");
        return;
    L14:
        return;
    L6:
        this.Ye = -2;
        goto L7
    }

    public boolean Mxy() {
        return this.wr;
    }

    public so NB(String r1) {
        this.xa = r1;
        return this;
    }

    public String NB() {
        return this.wjr;
    }

    public void NB(JSONObject r4) {
        this.Zm = r4;
        this.OyE++;
        dx();
        this.so.removeCallbacks(this.qh);
        if (this.ny == true) goto L5;
        return;
    L5:
        this.gSd = System.currentTimeMillis();
        this.cGU = System.currentTimeMillis();
        this.Ca = 0;
        int r5 = this.HWd;
        if (r5 != 0) goto L10;
        WebView r6 = this.elv;
        if (r6 == null) goto L14;
        r6.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new AnonymousClass8(this));
    L14:
        this.so.postDelayed(this.qh, this.Gp);
        return;
    L10:
        if (r5 != 1) goto L12;
    L13:
        pvs("playable_stuck_check_ping", new JSONObject());
        goto L14
    L12:
        if (r5 != 2) goto L14;
        goto L13
    }

    public void OT() {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L14
        if (this.sP <= 0) goto L6;
        r0.put("playable_material_interactable_duration", System.currentTimeMillis() - this.sP);     // Catch: JSONException -> L14
    L9:
        if (this.Pj <= 0) goto L11;
        long r1 = System.currentTimeMillis() - this.Pj;     // Catch: JSONException -> L14
        this.qD = r1;     // Catch: JSONException -> L14
        r0.put("playable_material_interactable_load_duration", r1);     // Catch: JSONException -> L14
    L12:
        vG("PL_sdk_material_interactable", r0);     // Catch: JSONException -> L14
        return;
    L11:
        r0.put("playable_material_interactable_load_duration", 0);     // Catch: JSONException -> L14
        goto L12
    L6:
        r0.put("playable_material_interactable_duration", 0);     // Catch: JSONException -> L14
    }

    public void Pj() {
        this.UYh = 0;
        this.FFl = 0;
        this.RKd = 0.0f;
        this.Oa = 0;
        this.RGX = 0;
        this.GcG = 0;
        this.nS = 0;
        this.Lxj = 0;
        this.VVr = 0;
        this.BiC = 0;
        this.Irm = 0;
        this.qVe = 0;
        this.LEC = 0;
    }

    public JSONObject Wyp() {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L4
        r0.put("send_click", this.mo);     // Catch: Throwable -> L4
        return r0;
    L4:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "getPlayableClickStatus error", th);
        return new JSONObject();
    }

    public void Wyp(String r2) {
        this.so.post(new AnonymousClass2(this));
    }

    public void ZhG() {
        this.thO = true;
    }

    public void ae() {
        int r0 = this.HWd;
        if (r0 == 0) goto L7;
        if (r0 == 1) goto L7;
        if (r0 == 2) goto L7;
        return;
    L7:
        if (this.RgU == false) goto L10;
        this.so.postDelayed(this.Mxy, this.dX * 1000);
    L10:
        if (this.VXe == true) goto L12;
    L13:
        int r1 = this.HWd;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L16;
        return;
    L16:
        this.so.postDelayed(this.Wyp, this.CvL * 1000);
        return;
    L12:
        if (qh(this.FN) == true) goto L16;
        goto L13
    }

    public JSONObject bNS() {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L4
        r0.put("scene_type", this.Ayu.ordinal());     // Catch: Throwable -> L4
        r0.put("safe_area_top_height", this.Tdd);     // Catch: Throwable -> L4
        r0.put("safe_area_bottom_height", this.ABo);     // Catch: Throwable -> L4
        r0.put("playable_enter_from", this.cnN);     // Catch: Throwable -> L4
        r0.put("playable_retry_count", this.BSi);     // Catch: Throwable -> L4
        r0.put("playable_card_session", this.od);     // Catch: Throwable -> L4
        r0.put("playable_video_session", this.OhP);     // Catch: Throwable -> L4
        r0.put("playable_network_type", mnm());     // Catch: Throwable -> L4
        r0.put("aweme_id", this.SE);     // Catch: Throwable -> L4
        return r0;
    L4:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "playableInfo error", th);
        return new JSONObject();
    }

    public JSONObject cR() {
        if (this.yhq.isNull("width") == false) goto L10;
        View r0 = this.tCd.get();
        if (r0 == null) goto L7;
        icD(r0);
        goto L10
    L7:
        return this.yhq;
    L10:
        return this.yhq;
    }

    public void cRf() {
        if (this.cUm == false) goto L5;
        return;
    L5:
        this.cUm = true;
        this.gA = 0;
        this.vA = true;
        Pj();
        View r0 = this.tCd.get();     // Catch: Throwable -> L37
        if (r0 == null) goto L47;
        r0.getViewTreeObserver().removeOnGlobalLayoutListener(this.lHK);     // Catch: Throwable -> L37
    L47:
        this.Wby.icD();     // Catch: Throwable -> L38
    L49:
        icD r1 = this.bNS;     // Catch: Throwable -> L18
        if (r1 == null) goto L14;
        r1.pvs();     // Catch: Throwable -> L18
        this.bNS = null;     // Catch: Throwable -> L18
    L14:
        Handler r2 = this.kj;     // Catch: Throwable -> L18
        if (r2 == null) goto L45;
        r2.removeCallbacksAndMessages(null);     // Catch: Throwable -> L18
    L45:
        if (TextUtils.isEmpty(this.FN) == true) goto L43;
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L39
        r3.put("playable_all_times", this.yWX);     // Catch: Throwable -> L39
        r3.put("playable_hit_times", this.sq);     // Catch: Throwable -> L39
        int r4 = this.yWX;     // Catch: Throwable -> L39
        if (r4 <= 0) goto L27;
        r3.put("playable_hit_ratio", ((double) this.sq) / (((double) r4) * 1.0d));     // Catch: Throwable -> L39
    L28:
        vG("PL_sdk_preload_times", r3);     // Catch: Throwable -> L39
        goto L43
    L27:
        r3.put("playable_hit_ratio", 0);     // Catch: Throwable -> L39
    L43:
        if (TextUtils.isEmpty(this.FN) == true) goto L35;
        if (this.jlb == (-1)) goto L34;
        this.ae += System.currentTimeMillis() - this.jlb;     // Catch: Throwable -> L40
        this.jlb = -1;     // Catch: Throwable -> L40
    L34:
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L40
        r5.put("playable_user_play_duration", this.ae);     // Catch: Throwable -> L40
        vG("PL_sdk_user_play_duration", r5);     // Catch: Throwable -> L40
    L35:
        this.RgU = false;
        this.VXe = false;
        this.so.removeCallbacks(this.Mxy);
        this.so.removeCallbacks(this.Wyp);
        this.so.removeCallbacksAndMessages(null);
        return;
    L18:
        th = move-exception;
        th.toString();
        goto L45
    }

    public void dX() {
        if (this.MY == null) goto L6;
        pvs r0 = pvs.pvs;
        return;
    }

    public void dx() {
        icD r0 = this.bNS;     // Catch: Throwable -> L9
        if (r0 == null) goto L5;
        r0.pvs();     // Catch: Throwable -> L9
    L5:
        Handler r1 = this.kj;     // Catch: Throwable -> L9
        if (r1 == null) goto L14;
        r1.removeCallbacksAndMessages(null);     // Catch: Throwable -> L9
        return;
    L14:
        return;
    L9:
        th = move-exception;
        th.toString();
    }

    public void dyT() {
        if (this.MY == null) goto L6;
        pvs r0 = pvs.pvs;
        return;
    }

    public void gA() {
        this.VXe = false;
        this.so.removeCallbacks(this.Wyp);
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L10
        if (this.Pj <= 0) goto L7;
        r0.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.Pj);     // Catch: JSONException -> L10
    L8:
        vG("PL_sdk_jssdk_load_success", r0);     // Catch: JSONException -> L10
        return;
    L7:
        r0.put("playable_jssdk_load_success_duration", 0);     // Catch: JSONException -> L10
    }

    public so icD(long r4) {
        if (r4 > 0) goto L5;
        r4 = 10;
    L5:
        this.CvL = r4;
        return this;
    }

    public so icD(String r1) {
        this.pR = r1;
        return this;
    }

    public so icD(boolean r7) {
        if (this.wr != r7) goto L5;
        return this;
    L5:
        this.wr = r7;
        JSONObject r8 = new JSONObject();
        if (this.wr == true) goto L12;
        r8.put("playable_background_show_type", this.rW);     // Catch: JSONException -> L10
    L12:
        if (this.wr == false) goto L14;
        String r0 = "PL_sdk_viewable_true";
    L15:
        vG(r0, r8);
        if (this.dx != (-1)) goto L23;
        if (this.wr == false) goto L23;
        this.dx = System.currentTimeMillis();
        JSONObject r1 = new JSONObject();
        r1.put("render_type", 1);     // Catch: JSONException -> L44
    L21:
        vG("PL_sdk_page_show", r1);
    L23:
        if (this.dx == (-1)) goto L30;
        if (this.wr == true) goto L30;
        if (this.MA == true) goto L30;
        this.MA = true;
    L30:
        if (this.wr == false) goto L33;
        this.jlb = System.currentTimeMillis();
    L49:
        JSONObject r9 = new JSONObject();     // Catch: Throwable -> L37
        r9.put("viewStatus", this.wr);     // Catch: Throwable -> L37
        pvs("viewableChange", r9);     // Catch: Throwable -> L37
    L40:
        if (this.wr == false) goto L42;
        jlb();
    L43:
        return this;
    L42:
        dx();
    L37:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "setViewable error", th);
        goto L40
    L33:
        if (this.jlb == (-1)) goto L49;
        this.ae += System.currentTimeMillis() - this.jlb;
        this.jlb = -1;
        goto L49
    L14:
        r0 = "PL_sdk_viewable_false";
        goto L15
    }

    public Map<String, String> icD() {
        return this.sR;
    }

    public void icD(int r6, String r7) {
        this.CjQ = r6;
        if (this.Zm != null) goto L18;
        this.Zm = new JSONObject();
    L18:
        this.Zm.put("playable_stuck_type", r6);     // Catch: Throwable -> L11
        this.Zm.put("playable_stuck_reason", r7);     // Catch: Throwable -> L11
        if (this.gSd <= 0) goto L9;
        long r0 = System.currentTimeMillis() - this.gSd;     // Catch: Throwable -> L11
        this.Zm.put("playable_stuck_duration", r0);     // Catch: Throwable -> L11
        goto L12
    L9:
        this.Zm.put("playable_stuck_duration", 0);     // Catch: Throwable -> L11
    L12:
        vG("PL_sdk_page_stuck", this.Zm);
        dx();
        if (this.MY != null) goto L15;
        return;
    L15:
        if (r6 != 2) goto L20;
        this.Zm = new JSONObject();
        return;
    }

    public void icD(String r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        Bitmap r5 = NB.pvs(r4);
        if (r5 == null) goto L9;
        MediaStore.Images.Media.insertImage(this.tQ.getContentResolver(), r5, r3, "");
        return;
    }

    protected void icD(String r2, JSONObject r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        NB(r2, r3);
    }

    public void icD(JSONObject r3) {
        if (this.MY == null) goto L9;
        r3.optBoolean("isPrevent", false);     // Catch: Exception -> L6
        return;
    L10:
        return;
    }

    public void jlb() {
        if (this.ny == true) goto L5;
        return;
    L5:
        this.gSd = System.currentTimeMillis();
        if (this.Ayu != pvs.Jd) goto L22;
        if (this.wr == true) goto L10;
        return;
    L10:
        if (this.Ye != 3) goto L36;
        icD r0 = this.bNS;
        if (r0 == null) goto L18;
        if (r0.icD() == false) goto L18;
        od();
        return;
    L18:
        if (this.bNS != null) goto L37;
        this.bNS = new icD(this, this.Gp);
        od();
        return;
    L37:
        return;
    L36:
        return;
    L22:
        if (this.wr == true) goto L24;
        return;
    L24:
        if (this.Ye != 2) goto L39;
        icD r1 = this.bNS;
        if (r1 == null) goto L32;
        if (r1.icD() == false) goto L32;
        od();
        return;
    L32:
        if (this.bNS != null) goto L40;
        this.bNS = new icD(this, this.Gp);
        od();
        return;
    L40:
        return;
    }

    public JSONObject kj() {
        boolean r0 = NB.pvs(this.tQ, "android.permission.RECORD_AUDIO");     // Catch: Throwable -> L4
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L4
        r1.put("result", r0);     // Catch: Throwable -> L4
        return r1;
    L4:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "getCameraPermission error", th);
        return new JSONObject();
    }

    public String mnm() {
        if (TextUtils.isEmpty(this.jhZ) == false) goto L8;
        com.bytedance.sdk.openadsdk.kj.pvs r0 = this.MY;
        if (r0 == null) goto L8;
        this.jhZ = r0.pvs().toString();
    L8:
        return this.jhZ;
    }

    public void ny() {
        this.CjQ = 2;
    }

    public Context pvs() {
        return this.tQ;
    }

    public so pvs(int r1) {
        this.HWd = r1;
        return this;
    }

    public so pvs(long r4) {
        if (r4 > 0) goto L5;
        r4 = 10;
    L5:
        this.dX = r4;
        return this;
    }

    public so pvs(String r1) {
        this.wjr = r1;
        return this;
    }

    public so pvs(String r2, String r3) {
        this.sR.put(r2, r3);
        return this;
    }

    public so pvs(boolean r3) {
        this.LHy = r3;
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L5
        r4.put("endcard_mute", this.LHy);     // Catch: Throwable -> L5
        pvs("volumeChange", r4);     // Catch: Throwable -> L5
    L7:
        return this;
    L5:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "setIsMute error", th);
        goto L7
    }

    protected void pvs(int r3, String r4) {
        dx();
        vG(r3, r4);
        JSONObject r0 = new JSONObject();
        r0.put("playable_code", r3);     // Catch: Throwable -> L5
        r0.put("playable_msg", r4);     // Catch: Throwable -> L5
    L7:
        vG("PL_sdk_global_faild", r0);
        return;
    L5:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "reportRenderFatal error", th);
        goto L7
    }

    public void pvs(int r3, String r4, String r5) {
        this.Ye = -1;
        this.mRq = r5;
        JSONObject r0 = new JSONObject();
        r0.put("playable_code", r3);     // Catch: Throwable -> L5
        r0.put("playable_msg", r4);     // Catch: Throwable -> L5
        r0.put("playable_fail_url", r5);     // Catch: Throwable -> L5
    L7:
        vG("PL_sdk_html_load_error", r0);
        if (this.OT == false) goto L13;
        this.OT = false;
        this.RgU = false;
        this.VXe = false;
        this.so.removeCallbacks(this.Mxy);
        this.so.removeCallbacks(this.Wyp);
        pvs(1, "ContainerLoadFail");
        return;
    L13:
        return;
    L5:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "onWebReceivedError error", th);
        goto L7
    }

    public void pvs(View r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        this.tCd = new WeakReference(r3);     // Catch: Throwable -> L6
        icD(r3);     // Catch: Throwable -> L6
        r3.getViewTreeObserver().addOnGlobalLayoutListener(this.lHK);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "setViewForScreenSize error", th);
    }

    public void pvs(String r2, JSONObject r3) {
        if (yiw.pvs() == false) goto L6;
        if (r3 == null) goto L6;
        r3.toString();
    L6:
        vG r0 = this.rcB;
        if (r0 == null) goto L10;
        r0.pvs(r2, r3);
        return;
    }

    public void pvs(JSONObject r5) {
        com.bytedance.sdk.openadsdk.kj.pvs r0 = this.MY;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.icD(r5) == true) goto L15;
        if (r5 == null) goto L16;
        String r1 = r5.optString("resource_base64");
        if (TextUtils.isEmpty(r1) == false) goto L10;
        return;
    L10:
        int r2 = r5.optInt("resource_type", -1);
        String r6 = r5.optString("resource_name", "playable_media");
        if (r2 != 1) goto L17;
        icD(r6, r1);
        return;
    L17:
        return;
    L16:
        return;
    }

    public void pvs(boolean r2, String r3, int r4) {
        if (r2 == false) goto L14;
        this.Ye = -1;
        this.mRq = r3;
        JSONObject r5 = new JSONObject();
        r5.put("playable_code", r4);     // Catch: Throwable -> L6
        r5.put("playable_msg", "url load error");     // Catch: Throwable -> L6
        r5.put("playable_fail_url", r3);     // Catch: Throwable -> L6
    L8:
        vG("PL_sdk_html_load_error", r5);
        if (this.OT == false) goto L15;
        this.OT = false;
        this.RgU = false;
        this.VXe = false;
        this.so.removeCallbacks(this.Mxy);
        this.so.removeCallbacks(this.Wyp);
        pvs(1, "ContainerLoadFail");
        return;
    L15:
        return;
    L6:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "onWebReceivedHttpError error", th);
        goto L8
    }

    public Set<String> qh() {
        return this.Wby.pvs();
    }

    public void rCZ() {
        com.bytedance.sdk.openadsdk.kj.pvs r0 = this.MY;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    public String sP() {
        return "function playable_callJS(){return \"Android call the JS method is callJS\";}";
    }

    public so sUS(String r9) {
        this.ig = r9;
        Uri r2 = Uri.parse(r9);     // Catch: Throwable -> L40
        String r3 = r2.getScheme();     // Catch: Throwable -> L40
        if ("http".equalsIgnoreCase(r3) == false) goto L7;
    L33:
        pvs(0);     // Catch: Throwable -> L40
        if (r9 == null) goto L38;
        int r0 = r9.indexOf("?");     // Catch: Throwable -> L40
        if (r0 == (-1)) goto L38;
        r9 = r9.substring(0, r0);     // Catch: Throwable -> L40
        goto L38
    L7:
        if ("https".equalsIgnoreCase(r3) == true) goto L33;
        String r4 = r2.getHost();     // Catch: Throwable -> L40
        if ("webview".equalsIgnoreCase(r4) == true) goto L25;
        if (r4 == null) goto L16;
        if (r4.contains("webview") == true) goto L25;
    L16:
        if ("lynxview".equalsIgnoreCase(r4) == true) goto L21;
        if (r4 == null) goto L38;
        if (r4.contains("lynxview") == false) goto L38;
    L21:
        if (this.HWd != (-1)) goto L24;
        int r1 = 2;
    L23:
        pvs(r1);     // Catch: Throwable -> L40
        goto L38
    L24:
        r1 = 1;
    L25:
        pvs(0);     // Catch: Throwable -> L40
        String r5 = r2.getQueryParameter(RemoteMessageConst.Notification.URL);     // Catch: Throwable -> L40
        if (TextUtils.isEmpty(r5) == true) goto L38;
        String r6 = Uri.decode(r5);     // Catch: Throwable -> L40
        if (r6 == null) goto L38;
        int r7 = r6.indexOf("?");     // Catch: Throwable -> L40
        if (r7 == (-1)) goto L32;
        r9 = r6.substring(0, r7);     // Catch: Throwable -> L40
        goto L38
    L32:
        r9 = r6;
    L38:
        this.FN = r9;
        return this;
    }

    public String sUS() {
        return this.EFw;
    }

    public void sUS(JSONObject r3) {
        String r0 = "The material directly invokes the exception pocket mask on the client";
        if (r3 == null) goto L5;
        r0 = r3.optString("error_msg", "The material directly invokes the exception pocket mask on the client");
    L5:
        icD(2, r0);
    }

    public JSONObject so(JSONObject r6) {
        if (r6 == null) goto L4;
        int r7 = r6.optInt("type", 0);
        JSONObject r0 = new JSONObject();
        if (r7 == 1) goto L22;
        if (r7 == 2) goto L18;
        if (r7 != 3) goto L25;
        if (Build.VERSION.SDK_INT < 23) goto L16;
        boolean r8 = NB.pvs(this.tQ);     // Catch: JSONException -> L26
    L15:
        r0.put("result", r8);     // Catch: JSONException -> L26
    L16:
        r0.put("result", false);     // Catch: JSONException -> L26
        goto L25
    L18:
        if (Build.VERSION.SDK_INT < 23) goto L16;
        Context r9 = this.tQ;     // Catch: JSONException -> L26
        String r1 = "android.permission.CAMERA";
    L20:
        r8 = NB.icD(r9, r1);     // Catch: JSONException -> L26
        goto L15
    L22:
        if (Build.VERSION.SDK_INT < 23) goto L16;
        r9 = this.tQ;     // Catch: JSONException -> L26
        r1 = "android.permission.RECORD_AUDIO";
    L25:
        return r0;
    L4:
        return new JSONObject();
    }

    public void so(String r11) {
        this.Ye = 2;
        this.mRq = r11;
        JSONObject r12 = new JSONObject();
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L8
        this.cRf = r1;     // Catch: Throwable -> L8
        long r3 = 0;
        long r5 = this.Pj;     // Catch: Throwable -> L8
        if (r5 == (-1)) goto L6;
        r3 = r1 - r5;     // Catch: Throwable -> L8
    L6:
        r12.put("playable_html_load_start_duration", r3);     // Catch: Throwable -> L8
    L10:
        vG("PL_sdk_html_load_finish", r12);
        this.RgU = false;
        this.so.removeCallbacks(this.Mxy);
    L20:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "crashMonitor error", th);
        return;
    L12:
        if (this.HWd == 0) goto L14;
        return;
    L14:
        if (this.mnm == false) goto L18;
        WebView r2 = this.elv;     // Catch: Throwable -> L20
        if (r2 == null) goto L18;
        this.mnm = false;     // Catch: Throwable -> L20
        r2.evaluateJavascript(sP(), new AnonymousClass9(this));     // Catch: Throwable -> L20
    L18:
        jlb();     // Catch: Throwable -> L20
        return;
    L8:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "reportUrlLoadFinish error", th);
        goto L10
    }

    public boolean so() {
        return this.LHy;
    }

    public JSONObject uc() {
        JSONObject r4 = new JSONObject();
        r4.put("devicePixelRatio", this.RKd);     // Catch: Throwable -> L5
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L5
        r5.put("width", this.Oa);     // Catch: Throwable -> L5
        r5.put("height", this.RGX);     // Catch: Throwable -> L5
        r4.put("screen", r5);     // Catch: Throwable -> L5
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L5
        r6.put("x", this.nS);     // Catch: Throwable -> L5
        r6.put("y", this.GcG);     // Catch: Throwable -> L5
        r6.put("width", this.Lxj);     // Catch: Throwable -> L5
        r6.put("height", this.VVr);     // Catch: Throwable -> L5
        r4.put("webview", r6);     // Catch: Throwable -> L5
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L5
        r7.put("x", this.Irm);     // Catch: Throwable -> L5
        r7.put("y", this.BiC);     // Catch: Throwable -> L5
        r7.put("width", this.qVe);     // Catch: Throwable -> L5
        r7.put("height", this.LEC);     // Catch: Throwable -> L5
        r4.put("visible", r7);     // Catch: Throwable -> L5
    L7:
        return r4;
    L5:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "getViewport error", th);
        goto L7
    }

    public com.bytedance.sdk.openadsdk.kj.pvs vA() {
        return this.MY;
    }

    public so vG(String r3) {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L4
        r0.put("playable_style", r3);     // Catch: Throwable -> L4
        this.Mnp = r0;     // Catch: Throwable -> L4
    L6:
        return this;
    L4:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "setPlayableStyle error", th);
        goto L6
    }

    public so vG(JSONObject r1) {
        this.AEt = r1;
        return this;
    }

    public so vG(boolean r3) {
        this.mo = r3;
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L5
        r4.put("send_click", this.mo);     // Catch: Throwable -> L5
        pvs("change_playable_click", r4);     // Catch: Throwable -> L5
    L7:
        return this;
    L5:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "setPlayableClick error", th);
        goto L7
    }

    public JSONObject vG() {
        return this.Mnp;
    }

    public void vG(String r8, JSONObject r9) {
        if (TextUtils.isEmpty(r8) == false) goto L5;
        return;
    L5:
        if (r9 != null) goto L79;
        r9 = new JSONObject();
    L79:
    L76:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "reportEvent error", th);
        return;
    L8:
        if (this.ea == false) goto L10;
    L12:
        r9.put("playable_event", r8);     // Catch: Throwable -> L76
        r9.put("playable_ts", System.currentTimeMillis());     // Catch: Throwable -> L76
        r9.put("playable_viewable", this.wr);     // Catch: Throwable -> L76
        r9.put("playable_session_id", this.uc);     // Catch: Throwable -> L76
        int r10 = this.HWd;     // Catch: Throwable -> L76
        if (r10 != 0) goto L23;
        if (this.Ayu != pvs.pvs) goto L18;
    L20:
        String r11 = this.FN;     // Catch: Throwable -> L76
    L21:
        r9.put("playable_url", r11);     // Catch: Throwable -> L76
    L31:
        r9.put("playable_full_url", this.ig);     // Catch: Throwable -> L76
        r9.put("playable_replay_count", this.ZsW);     // Catch: Throwable -> L76
        r9.put("playable_is_prerender", this.zn);     // Catch: Throwable -> L76
        r9.put("playable_is_preload", this.ea);     // Catch: Throwable -> L76
        r9.put("playable_render_type", this.HWd);     // Catch: Throwable -> L76
        r9.put("playable_scenes_type", this.Ayu.ordinal());     // Catch: Throwable -> L76
        String r6 = "";
        if (TextUtils.isEmpty(this.SLG) == false) goto L35;
        String r4 = "";
    L36:
        r9.put("playable_gecko_key", r4);     // Catch: Throwable -> L76
        if (TextUtils.isEmpty(this.Je) == true) goto L40;
        r6 = this.Je;     // Catch: Throwable -> L76
    L40:
        r9.put("playable_gecko_channel", r6);     // Catch: Throwable -> L76
        r9.put("playable_sdk_version", "6.6.0");     // Catch: Throwable -> L76
        r9.put("playable_minigamelite_id", this.VLm);     // Catch: Throwable -> L76
        r9.put("playable_minigamelite_schema", this.LDD);     // Catch: Throwable -> L76
        r9.put("playable_is_debug", this.eOd);     // Catch: Throwable -> L76
        r9.put("playable_retry_count", this.BSi);     // Catch: Throwable -> L76
        r9.put("playable_enter_from", this.cnN);     // Catch: Throwable -> L76
        r9.put("playable_sequence", this.OyE);     // Catch: Throwable -> L76
        r9.put("playable_current_section", this.joF);     // Catch: Throwable -> L76
        r9.put("is_playable_finish", this.thO);     // Catch: Throwable -> L76
        r9.put("playable_card_session", this.od);     // Catch: Throwable -> L76
        r9.put("playable_video_session", this.OhP);     // Catch: Throwable -> L76
        r9.put("playable_network_type", mnm());     // Catch: Throwable -> L76
        r9.put("playable_lynx_version", this.dyT);     // Catch: Throwable -> L76
        JSONObject r12 = new JSONObject();     // Catch: Throwable -> L76
        r12.put("ad_extra_data", r9);     // Catch: Throwable -> L76
        r12.put(RemoteMessageConst.Notification.TAG, this.rCZ);     // Catch: Throwable -> L76
        r12.put("nt", 4);     // Catch: Throwable -> L76
        r12.put("category", "umeng");     // Catch: Throwable -> L76
        r12.put("is_ad_event", "1");     // Catch: Throwable -> L76
        r12.put("refer", "playable");     // Catch: Throwable -> L76
        r12.put("value", this.AEt.opt("cid"));     // Catch: Throwable -> L76
        r12.put("log_extra", this.AEt.opt("log_extra"));     // Catch: Throwable -> L76
        int r0 = this.HWd;     // Catch: Throwable -> L76
        if (r0 == (-1)) goto L72;
        if (r0 == (-2)) goto L72;
        if (this.MY == null) goto L83;
        List<JSONObject> r13 = this.CSZ;     // Catch: Throwable -> L76
        if (r13 == null) goto L60;
        if (r13.isEmpty() == true) goto L60;
        Iterator<JSONObject> r14 = this.CSZ.iterator();     // Catch: Throwable -> L76
    L53:
        if (r14.hasNext() == false) goto L58;
        JSONObject r1 = r14.next().optJSONObject("ad_extra_data");     // Catch: Throwable -> L76
        if (r1 == null) goto L57;
        r1.put("playable_render_type", this.HWd);     // Catch: Throwable -> L76
        r1.put("playable_url", this.FN);     // Catch: Throwable -> L76
    L57:
        this.MY.pvs(r1);     // Catch: Throwable -> L76
        goto L53
    L58:
        this.CSZ.clear();     // Catch: Throwable -> L76
    L60:
        if (this.HWd != 0) goto L68;
        if (this.Ayu == pvs.pvs) goto L64;
    L65:
        this.MY.pvs(r9);     // Catch: Throwable -> L76
        return;
    L64:
        if (qh(this.FN) == true) goto L65;
    L68:
        if (this.HWd == 0) goto L84;
        this.MY.pvs(r9);     // Catch: Throwable -> L76
        return;
    L84:
        return;
    L83:
        return;
    L72:
        if (this.CSZ != null) goto L74;
        this.CSZ = new ArrayList();     // Catch: Throwable -> L76
    L74:
        this.CSZ.add(r12);     // Catch: Throwable -> L76
        return;
    L35:
        r4 = this.SLG;     // Catch: Throwable -> L76
        goto L36
    L18:
        if (qh(this.FN) == true) goto L20;
        qD();     // Catch: Throwable -> L76
        goto L20
    L23:
        if (r10 == 3) goto L30;
        if (r10 == 4) goto L30;
        if (r10 != 1) goto L28;
    L29:
        r11 = vG(this.SLG, this.Je);     // Catch: Throwable -> L76
        goto L21
    L28:
        if (r10 != 2) goto L31;
    L30:
        r11 = Jd(this.VLm, this.LDD);     // Catch: Throwable -> L76
        goto L21
    L10:
        if (this.sq <= 0) goto L12;
        this.ea = true;     // Catch: Throwable -> L76
        goto L12
    }

    public String yiw() {
        return this.xa;
    }

    public JSONObject yiw(JSONObject r3) {
        if (r3 == null) goto L4;
        int r4 = r3.optInt("type", 0);
        JSONObject r0 = new JSONObject();
        if (r4 == 1) goto L15;
        if (r4 == 2) goto L17;
        if (r4 == 3) goto L16;
        return r0;
    L16:
        return IP();
    L17:
        return Ju();
    L15:
        return kj();
    L4:
        return new JSONObject();
    }

    public void yiw(String r12) {
        this.Ye = 1;
        JSONObject r1 = new JSONObject();
        long r2 = System.currentTimeMillis();     // Catch: Throwable -> L8
        this.Pj = r2;     // Catch: Throwable -> L8
        long r4 = 0;
        long r6 = this.dx;     // Catch: Throwable -> L8
        if (r6 == (-1)) goto L6;
        r4 = r2 - r6;     // Catch: Throwable -> L8
    L6:
        r1.put("playable_page_show_duration", r4);     // Catch: Throwable -> L8
    L10:
        vG("PL_sdk_html_load_start", r1);
        this.RgU = true;
        this.VXe = true;
        if (this.FJ == false) goto L14;
        ae();
        this.RgU = false;
        this.VXe = false;
    L14:
        if (this.vA == false) goto L58;
        StringBuffer r0 = new StringBuffer();     // Catch: Throwable -> L51
        StringBuffer r3 = new StringBuffer();     // Catch: Throwable -> L51
        StringBuffer r5 = new StringBuffer();     // Catch: Throwable -> L51
        if (NB.pvs(this.tQ, NB.kj) == false) goto L22;
        r0.append("Microphone_");     // Catch: Throwable -> L51
        r3.append("1");     // Catch: Throwable -> L51
        if (NB.icD(this.tQ, "android.permission.RECORD_AUDIO") == false) goto L21;
        r5.append("1");     // Catch: Throwable -> L51
    L24:
        if (NB.pvs(this.tQ, NB.qh) == false) goto L26;
        r0.append("Magetometer_");     // Catch: Throwable -> L51
        r3.append("1");     // Catch: Throwable -> L51
        r5.append("1");     // Catch: Throwable -> L51
    L28:
        if (NB.pvs(this.tQ, NB.Wyp) == false) goto L30;
        r0.append("Accelerometer_");     // Catch: Throwable -> L51
        r3.append("1");     // Catch: Throwable -> L51
        r5.append("1");     // Catch: Throwable -> L51
    L32:
        if (NB.pvs(this.tQ, NB.Mxy) == false) goto L34;
        r0.append("Gyro_");     // Catch: Throwable -> L51
        r3.append("1");     // Catch: Throwable -> L51
        r5.append("1");     // Catch: Throwable -> L51
    L36:
        if (NB.pvs(this.tQ, NB.so) == false) goto L41;
        r0.append("Camera_");     // Catch: Throwable -> L51
        r3.append("1");     // Catch: Throwable -> L51
        if (NB.icD(this.tQ, "android.permission.CAMERA") == false) goto L40;
        r5.append("1");     // Catch: Throwable -> L51
    L43:
        if (NB.pvs(this.tQ, NB.yiw) == false) goto L48;
        r0.append("Photo");     // Catch: Throwable -> L51
        r3.append("1");     // Catch: Throwable -> L51
        if (NB.pvs(this.tQ) == false) goto L47;
        r5.append("1");     // Catch: Throwable -> L51
    L49:
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L51
        r7.put("playable_available_hardware_name", r0.toString());     // Catch: Throwable -> L51
        r7.put("playable_available_hardware_code", r3.toString());     // Catch: Throwable -> L51
        r7.put("playable_available_hardware_auth_code", r5.toString());     // Catch: Throwable -> L51
        vG("PL_sdk_hardware_detect", r7);     // Catch: Throwable -> L51
        this.vA = false;     // Catch: Throwable -> L51
        return;
    L47:
        r5.append("0");     // Catch: Throwable -> L51
        goto L49
    L48:
        r3.append("0");     // Catch: Throwable -> L51
    L40:
        r5.append("0");     // Catch: Throwable -> L51
        goto L43
    L41:
        r3.append("0");     // Catch: Throwable -> L51
        goto L40
    L34:
        r3.append("0");     // Catch: Throwable -> L51
        r5.append("0");     // Catch: Throwable -> L51
        goto L36
    L30:
        r3.append("0");     // Catch: Throwable -> L51
        r5.append("0");     // Catch: Throwable -> L51
        goto L32
    L26:
        r3.append("0");     // Catch: Throwable -> L51
        r5.append("0");     // Catch: Throwable -> L51
    L21:
        r5.append("0");     // Catch: Throwable -> L51
        goto L24
    L22:
        r3.append("0");     // Catch: Throwable -> L51
    L51:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "Hardware detect error", th);
        return;
    L58:
        return;
    L8:
        th = move-exception;
        yiw.pvs("PlayablePlugin", "reportUrlLoadStart error", th);
        goto L10
    }

    public JSONObject zM() {
        return this.AEt;
    }
}
