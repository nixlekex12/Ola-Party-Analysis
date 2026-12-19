package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.gA;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class OT extends cR {
    private JSONObject ABo;
    private int AEt;
    private JSONObject Ayu;
    private String BSi;
    private int BiC;
    private int CSZ;
    private String Ca;
    private cR.pvs CjQ;
    private String CvL;
    private AdSlot Cwg;
    private int EFw;
    private String FFl;
    private boolean FJ;
    private int FN;
    private long GcG;
    private String Gp;
    private int HWd;
    private List<String> IP;
    private String[] Irm;
    private final List<String> Jd;
    private boolean Je;
    private String Ju;
    private com.bytedance.sdk.openadsdk.core.ugen.NB.pvs LDD;
    private String LEC;
    private Jd LHy;
    private int Lxj;
    private String MA;
    private kj MY;
    private com.bytedance.sdk.openadsdk.core.yiw.pvs Mnp;
    private int Mxy;
    private final List<FilterWord> NB;
    private int OBt;
    private String OT;
    private volatile boolean Oa;
    private boolean OhP;
    private int OyE;
    private long Pj;
    private int RGX;
    private int RKd;
    private boolean RgU;
    private boolean SE;
    private vA SJ;
    private String SLG;
    private String Sn;
    private String Tdd;
    private float UYh;
    private NB Uv;
    private com.bytedance.sdk.openadsdk.core.ugen.NB.pvs VLm;
    private int VR;
    private int VVr;
    private boolean VXe;
    private String Wby;
    private bNS Wyp;
    private int Ye;
    private int Yjw;
    private qh ZhG;
    private int Zm;
    private Map<String, Object> ZsW;
    private String ae;
    private int bGM;
    private List<String> bNS;
    private int cGU;
    private String cR;
    private int cRf;
    private boolean cUm;
    private JSONObject cnN;
    private String dX;
    private int dx;
    private int dyT;
    private String eOd;
    private int ea;
    private int elv;
    private int gA;
    private com.bykv.vk.openvk.component.video.api.vG.icD gSd;
    public long icD;
    private rCZ ig;
    private boolean jhZ;
    private int jlb;
    private int joF;
    private String kj;
    private boolean lHK;
    private int mRq;
    private String mnm;
    private int mo;
    private String nS;
    private int neB;
    private vG ny;
    private com.bykv.vk.openvk.component.video.api.vG.icD od;
    private int pR;
    public boolean pvs;
    private com.bykv.vk.openvk.component.video.api.vG.icD qD;
    private Ju qVe;
    private int qd;
    private bNS qh;
    private int rCZ;
    private int rW;
    private int rcB;
    private String sDK;
    private int sP;
    private int sR;
    private final gA sUS;
    private int so;
    private boolean sq;
    private String tCd;
    private int tQ;
    private Mxy thO;
    private String uc;
    private String vA;
    private final List<bNS> vG;
    private int wjr;
    private boolean wr;
    private String xa;
    private int xyK;
    private int yTz;
    private int yWX;
    private int yhq;
    private int yiw;
    private String zM;
    private int zn;

    public OT() {
        this.vG = new ArrayList();
        this.Jd = new ArrayList();
        this.NB = new ArrayList();
        this.sUS = gA.icD();
        this.pvs = false;
        this.IP = new ArrayList();
        this.bNS = new ArrayList();
        this.OT = "0";
        this.ae = "";
        this.gA = 0;
        this.jlb = 2;
        this.dx = 0;
        this.OyE = 0;
        this.joF = 1;
        this.thO = new Mxy();
        this.qd = -200;
        this.rW = 0;
        this.cGU = 1;
        this.Zm = 0;
        this.HWd = 0;
        this.Ye = 0;
        this.tQ = 1;
        this.rcB = 1;
        this.UYh = 100.0f;
        this.sR = 2;
        this.AEt = 1;
        this.FN = 0;
        this.RGX = -1;
        this.GcG = -1;
        this.BiC = 0;
        this.mo = 0;
        this.cUm = false;
        this.CSZ = 0;
        this.yTz = 50;
        this.Yjw = -1;
    }

    private com.bytedance.sdk.openadsdk.core.ugen.NB.pvs KLl() {
        cR.pvs r0 = gSd();
        if (r0 != null) goto L7;
        return null;
    L7:
        return cR.pvs.icD(r0, String.valueOf(yTz()));
    }

    private static double NB(JSONObject r3) {
        if (r3 != null) goto L5;
        return 0.0d;
    L5:
        return r3.optDouble("pack_time", 0.0d);
    }

    private JSONObject icD(FilterWord r5) {
        if (r5 != null) goto L19;
        return null;
    L19:
        if (r5.isValid() == false) goto L17;
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L18
        r1.put("id", r5.getId());     // Catch: Throwable -> L18
        r1.put("name", r5.getName());     // Catch: Throwable -> L18
        r1.put("is_selected", r5.getIsSelected());     // Catch: Throwable -> L18
        if (r5.hasSecondOptions() == false) goto L16;
        JSONArray r2 = new JSONArray();     // Catch: Throwable -> L18
        Iterator<FilterWord> r6 = r5.getOptions().iterator();     // Catch: Throwable -> L18
    L11:
        if (r6.hasNext() == false) goto L14;
        r2.put(icD(r6.next()));     // Catch: Throwable -> L18
        goto L11
    L14:
        if (r2.length() <= 0) goto L16;
        r1.put("options", r2);     // Catch: Throwable -> L18
    L16:
        return r1;
    L17:
        return null;
    }

    public static boolean sUS(cR r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        int r1 = r2.Ye();
        if (r2.SJ() == false) goto L8;
        return true;
    L8:
        if (r1 != 5) goto L10;
        return true;
    L10:
        if (r1 != 15) goto L12;
        return true;
    L12:
        if (r1 == 50) goto L19;
        return false;
    L19:
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int ABo() {
        JSONObject r0 = this.ABo;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.optInt("easy_playable_skip_duration", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int AEt() {
        int r0 = this.wjr;
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        return 20;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public gA AMP() {
        return this.sUS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public List<FilterWord> Ayu() {
        return this.NB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String BHd() {
        return this.eOd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int BHj() {
        JSONObject r1 = Je();     // Catch: Exception -> L7
        if (r1 == null) goto L10;
        return r1.optInt("rec_clk", 0);
    L10:
        return 0;
    L11:
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public List<bNS> BSi() {
        return this.vG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String BiC() {
        String r0 = qd();
        if (Ca() != null) goto L5;
        return r0;
    L5:
        if (TextUtils.isEmpty(Ca().icD()) == false) goto L7;
        return r0;
    L7:
        return Ca().icD();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int CL() {
        return this.CSZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean CSZ() {
        if (VLm() != 3) goto L5;
        return true;
    L5:
        if (VLm() == 4) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public vG Ca() {
        return this.ny;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String CjQ() {
        return this.kj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String CvL() {
        return this.tCd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void CvL(int r1) {
        this.wjr = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void CvL(String r1) {
        this.eOd = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String Cwg() {
        if (TextUtils.isEmpty(this.cR) == false) goto L5;
        Context r0 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
        int r1 = jhZ();
        if (r1 != 2) goto L9;
    L22:
        if (r0 == null) goto L25;
        String r2 = "tt_video_mobile_go_detail";
    L19:
        return com.bytedance.sdk.component.utils.uc.pvs(r0, r2);
    L25:
        return this.cR;
    L9:
        if (r1 == 3) goto L22;
        if (r1 != 4) goto L13;
        if (r0 == null) goto L21;
        r2 = "tt_video_download_apk";
        goto L19
    L21:
        return this.cR;
    L13:
        if (r1 == 8) goto L22;
        return this.cR;
    L5:
        return this.cR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean EAq() {
        return this.lHK;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int EFw() {
        return this.yhq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Es() {
        com.bykv.vk.openvk.component.video.api.vG.icD r1 = this.gSd;
        if (r1 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r1.kj()) == true) goto L17;
    L12:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(th.getMessage());
        return;
    L7:
        if (this.gSd.kj().contains("style_id") == false) goto L10;
        this.Je = true;     // Catch: Throwable -> L12
        this.SLG = Uri.parse(this.gSd.kj()).getQueryParameters("style_id").get(0);     // Catch: Throwable -> L12
        return;
    L10:
        this.Je = false;     // Catch: Throwable -> L12
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int Eyq() {
        return this.yTz;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean FFl() {
        if (this.vG.isEmpty() == false) goto L6;
        return false;
    L6:
        if (this.dyT == 4) goto L8;
    L10:
        Iterator<bNS> r0 = this.vG.iterator();
    L12:
        if (r0.hasNext() == false) goto L16;
        if (r0.next().NB() == true) goto L12;
        return false;
    L16:
        return true;
    L8:
        if (this.vG.size() >= 3) goto L10;
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean FJ() {
        if (VLm() != 7) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int FN() {
        return this.pR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean GcG() {
        return this.Oa;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int Gp() {
        return this.HWd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Gp(int r1) {
        this.pR = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Gp(String r1) {
        this.Sn = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String HWd() {
        return this.Gp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean IL() {
        return this.RgU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public long IP() {
        Jd r0 = this.LHy;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.vG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void IP(int r1) {
        this.tQ = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void IP(String r1) {
        this.Ju = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String[] Irm() {
        String[] r0 = this.Irm;
        if (r0 == null) goto L7;
        if (r0.length <= 0) goto L7;
    L11:
        return this.Irm;
    L7:
        if (TextUtils.isEmpty(qd()) == true) goto L11;
        return new String[]{qd()};
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void JO() {
        this.RgU = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Jd(int r1) {
        this.jlb = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Jd(JSONObject r1) {
        this.ABo = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Jd(boolean r1) {
        this.sq = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean Jd() {
        return this.OhP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public JSONObject Je() {
        if (this.cnN != null) goto L11;
    L8:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("MaterialMeta", e.getMessage());
        goto L11
    L5:
        if (TextUtils.isEmpty(this.Gp) == true) goto L11;
        this.cnN = new JSONObject(this.Gp);     // Catch: JSONException -> L8
    L11:
        return this.cnN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String Jpl() {
        return this.Sn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int Ju() {
        if (OUT() == false) goto L7;
        return 5;
    L7:
        if (SJ() == false) goto L11;
        return 2;
    L11:
        if (Mnp() == false) goto L14;
        return 4;
    L14:
        Jd r0 = this.LHy;
        if (r0 != null) goto L19;
        return 1;
    L19:
        return r0.icD();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Ju(int r1) {
        this.qd = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Ju(String r1) {
        this.kj = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int LDD() {
        return this.RGX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int LEC() {
        return this.yWX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String LGJ() {
        return this.SLG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int LHy() {
        return this.FN;
    }

    public int LmF() {
        return this.cGU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int Lxj() {
        return this.VVr;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bykv.vk.openvk.component.video.api.vG.icD MA() {
        return this.od;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public JSONObject MY() {
        return this.Ayu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean Mnp() {
        if (this.mo != 2) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean Mvw() {
        return this.VXe;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public vA Mxy() {
        return this.SJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Mxy(int r1) {
        this.HWd = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Mxy(String r1) {
        this.tCd = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Mxy(boolean r1) {
        this.lHK = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void NB(int r1) {
        this.Zm = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void NB(String r1) {
        this.LEC = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void NB(boolean r1) {
        this.cUm = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean NB() {
        return this.jhZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bytedance.sdk.openadsdk.core.ugen.NB.pvs NZI() {
        return this.LDD;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean OBt() {
        if (jlb() != null) goto L6;
        return false;
    L6:
        if (jlb().getDurationSlotType() == 8) goto L8;
    L11:
        return false;
    L8:
        if (Mnp() == false) goto L11;
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int OT() {
        int r0 = this.so;
        if (r0 != 5) goto L5;
        return 1;
    L5:
        if (r0 != 6) goto L7;
        return 1;
    L7:
        if (r0 != 33) goto L10;
        return 1;
    L10:
        if (OBt() == false) goto L14;
        return 2;
    L14:
        return this.jlb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void OT(int r1) {
        this.dyT = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void OT(String r1) {
        this.Ca = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean OUT() {
        if (gSd() == null) goto L10;
        List<Integer> r0 = gSd().vG();
        if (r0 != null) goto L7;
        return false;
    L7:
        if (r0.contains(57) == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean Oa() {
        if (this.RKd != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String OhP() {
        return this.dX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void OhP(int r1) {
        this.zn = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public List<String> OyE() {
        return this.IP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String Pj() {
        return this.BSi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Pj(int r1) {
        this.BiC = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public long QnQ() {
        return this.icD;
    }

    public int QoS() {
        return this.cRf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void RGX() {
        this.Oa = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public JSONObject RKd() {
        return this.ABo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean RgU() {
        if (VLm() != 8) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void SE(int r1) {
        this.yTz = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean SE() {
        if (this.xyK != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean SJ() {
        int r0 = this.mo;
        if (r0 == 1) goto L7;
        if (r0 == 3) goto L7;
        return false;
    L7:
        if (ig() == null) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean SLG() {
        com.bykv.vk.openvk.component.video.api.vG.icD r0 = this.gSd;
        if (r0 != null) goto L5;
    L9:
        return true;
    L5:
        if (r0.zM() != 1) goto L9;
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    @Nullable
    public String Sn() {
        vG r0 = Ca();
        if (r0 != null) goto L5;
    L7:
        return null;
    L5:
        if (TextUtils.isEmpty(r0.pvs()) == true) goto L7;
        return r0.pvs();
    }

    public String Sqz() {
        return this.uc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bytedance.sdk.openadsdk.core.ugen.NB.pvs TN() {
        return this.VLm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String Tdd() {
        return this.Tdd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public float UYh() {
        if (this.UYh > 0.0f) goto L6;
        this.UYh = 100.0f;
    L6:
        return (this.UYh * 1000.0f) / 1000.0f;
    }

    public int Utp() {
        return this.elv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean Uv() {
        if (fl() == true) goto L16;
        int r0 = new Random().nextInt(100);
        if (SJ() == false) goto L10;
        Ju r2 = this.qVe;
        if (r2 == null) goto L12;
        int r3 = r2.icD();
    L13:
        if (r0 >= r3) goto L16;
        return true;
    L12:
        r3 = 0;
        goto L13
    L10:
        if (rCZ.icD(this) == true) goto L12;
        r3 = this.zn;
    L16:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int VLm() {
        if (this.RGX >= 0) goto L9;
        JSONObject r0 = Je();
        if (r0 == null) goto L7;
        this.RGX = r0.optInt("ad_slot_type", 0);
        goto L9
    L7:
        this.RGX = 0;
    L9:
        return this.RGX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean VR() {
        int r0 = this.so;
        if (r0 == 2) goto L6;
        if (r0 == 1) goto L6;
        return false;
    L6:
        if (3 != this.yiw) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int VVr() {
        return this.BiC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean VXe() {
        if (VLm() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public Map<String, Object> Wby() {
        return this.ZsW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public NB Wyp() {
        return this.Uv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Wyp(int r1) {
        this.cGU = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Wyp(String r1) {
        this.BSi = r1;
    }

    public int XM() {
        return this.sP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean XPz() {
        return this.Je;
    }

    public int XY() {
        return this.neB;
    }

    public int YQ() {
        return this.tQ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int Ye() {
        return this.dyT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String Yjw() {
        String r0 = this.nS;
        if (TextUtils.isEmpty(r0) == false) goto L7;
        JSONObject r1 = Je();
        if (r1 == null) goto L7;
        r0 = r1.optString("req_id", "");
        ae(r0);
    L7:
        if (r0 != null) goto L9;
        return "";
    L9:
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int ZhG() {
        return this.Ye;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void ZhG(int r1) {
        this.rcB = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void ZhG(String r1) {
        this.zM = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public qh Zm() {
        return this.ZhG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public bNS ZsW() {
        return this.qh;
    }

    public String aSt() {
        return this.FFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int ae() {
        if (SJ() == false) goto L7;
        return 5;
    L7:
        if (UYh() == 100.0f) goto L9;
        return 0;
    L9:
        if (OT() != 2) goto L12;
        return 0;
    L12:
        return this.rW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void ae(int r1) {
        this.EFw = r1;
    }

    public void ae(String r1) {
        this.nS = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean bGM() {
        if (SJ() == true) goto L5;
    L11:
        return false;
    L5:
        if (fl() == true) goto L11;
        Ju r0 = this.qVe;
        if (r0 == null) goto L11;
        if (r0.pvs() != 1) goto L11;
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public rCZ bNS() {
        return this.ig;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void bNS(int r1) {
        this.elv = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void bNS(String r1) {
        this.mnm = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String cGU() {
        return this.CvL;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String cQ() {
        if (this.sDK != null) goto L8;
        JSONObject r0 = Je();
        if (r0 == null) goto L8;
        this.sDK = r0.optString("cid", "");
    L8:
        return this.sDK;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int cR() {
        return this.AEt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void cR(int r1) {
        this.xyK = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void cR(String r1) {
        this.OT = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void cRf(int r1) {
        this.yWX = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean cRf() {
        if (XM() != 100) goto L5;
        return true;
    L5:
        if (this.so == 20) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public long cUm() {
        if (this.GcG >= 0) goto L9;
        JSONObject r0 = Je();
        if (r0 == null) goto L7;
        this.GcG = r0.optLong("ad_id", 0);
        goto L9
    L7:
        this.GcG = 0;
    L9:
        return this.GcG;
    }

    public com.bytedance.sdk.component.adexpress.pvs.vG.Jd cb() {
        cR.pvs r0 = gSd();
        if (r0 != null) goto L7;
        return null;
    L7:
        return cR.pvs.pvs(r0, String.valueOf(yTz()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String cnN() {
        return this.Ju;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int dX() {
        return this.joF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void dX(int r1) {
        this.yhq = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void dX(String r1) {
        this.MA = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int dx() {
        return this.qd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void dx(int r1) {
        this.VVr = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int dyT() {
        return this.OyE;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String dyT(String r3) {
        JSONObject r0 = Je();
        if (r0 != null) goto L5;
        return r3;
    L5:
        return r0.optString("rit", r3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void dyT(int r1) {
        this.dx = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int eOd() {
        return this.rCZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public bNS ea() {
        return this.Wyp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String ekB() {
        return this.MA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public long elv() {
        return this.Pj;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L15;
        cR r6 = (cR) r5;
        if (this.OT.equals(r6.neB()) == false) goto L15;
        if (this.Gp.equals(r6.HWd()) == false) goto L15;
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void fhd() {
        this.FJ = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean fl() {
        if (this.sUS.pvs <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public Mxy gA() {
        return this.thO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void gA(int r1) {
        this.RKd = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean gOj() {
        if (SJ() == true) goto L5;
    L12:
        return false;
    L5:
        if (fl() == true) goto L12;
        int r0 = new Random().nextInt(100);
        Ju r2 = this.qVe;
        if (r2 == null) goto L12;
        if (r0 >= r2.vG()) goto L12;
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public cR.pvs gSd() {
        return this.CjQ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void gSd(int r1) {
        this.mRq = r1;
    }

    public int gjh() {
        return this.xyK;
    }

    public int hoz() {
        return this.dx;
    }

    public String hrr() {
        return this.Ca;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(double r4) {
        if (r4 != 2.0d) goto L5;
    L9:
        int r5 = (int) r4;
    L7:
        this.sR = r5;
        return;
    L5:
        if (r4 == 1.0d) goto L9;
        r5 = 2;
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(int r1) {
        this.so = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(long r1) {
        this.Pj = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(com.bykv.vk.openvk.component.video.api.vG.icD r1) {
        this.od = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(bNS r1) {
        this.qh = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(com.bytedance.sdk.openadsdk.core.ugen.NB.pvs r3) {
        this.LDD = r3;
        com.bytedance.sdk.openadsdk.core.ugen.pvs.icD.pvs().pvs(r3, "endcard");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(JSONObject r1) {
        this.Ayu = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(boolean r1) {
        this.jhZ = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bytedance.sdk.openadsdk.core.yiw.pvs ig() {
        return this.Mnp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int jMV() {
        if (this.Yjw >= 0) goto L12;
        JSONObject r1 = Je();     // Catch: Throwable -> L10
        if (r1 == null) goto L8;
        this.Yjw = r1.optInt("is_drop_to_retargeting_sample", 0);     // Catch: Throwable -> L10
    L13:
        goto L12
    L8:
        this.Yjw = 0;     // Catch: Throwable -> L10
    L10:
        this.Yjw = 0;
    L12:
        return this.Yjw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int jhZ() {
        return this.yiw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void jhZ(int r1) {
        this.CSZ = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public AdSlot jlb() {
        return this.Cwg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void jlb(int r2) {
        this.Lxj = Math.max(0, r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public List<String> joF() {
        return this.bNS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int kj() {
        Jd r0 = this.LHy;
        if (r0 != null) goto L7;
        return 2;
    L7:
        return r0.pvs();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void kj(int r1) {
        this.neB = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void kj(String r1) {
        this.uc = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean lHK() {
        if (VLm() != 5) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int mRq() {
        return this.EFw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int mnm() {
        return this.so;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void mnm(int r1) {
        this.sP = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void mnm(String r1) {
        this.vA = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bykv.vk.openvk.component.video.api.vG.icD mo() {
        return this.qD;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int nS() {
        return this.Lxj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String neB() {
        return this.OT;
    }

    public int nmT() {
        return this.VR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void ny(int r1) {
        this.cRf = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void ny(String r1) {
        this.Tdd = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean ny() {
        if (this.Zm != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bykv.vk.openvk.component.video.api.vG.icD od() {
        return this.gSd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void od(int r1) {
        this.mo = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean pQ() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public JSONObject pR() {
        JSONObject r0 = wjr();
        JSONObject r1 = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().cR(String.valueOf(yTz()));
        JSONObject r2 = new JSONObject();
        JSONArray r4 = new JSONArray();     // Catch: JSONException -> L5
        r4.put(r0);     // Catch: JSONException -> L5
        r2.put("creatives", r4);     // Catch: JSONException -> L5
        r2.put("did", 1);     // Catch: JSONException -> L5
        r2.put("processing_time_ms", 100);     // Catch: JSONException -> L5
        r2.put("request_id", "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");     // Catch: JSONException -> L5
        r2.put("s_receive_ts", 1);     // Catch: JSONException -> L5
        r2.put("s_send_ts", 1);     // Catch: JSONException -> L5
        r2.put("status_code", 20000);     // Catch: JSONException -> L5
        r2.put("core_settings", r1);     // Catch: JSONException -> L5
    L7:
        return r2;
    L5:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("MaterialMeta", new Object[]{"toJsonObjPlus", e.getMessage()});
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean pY() {
        if (this.RGX > 0) goto L5;
        this.RGX = VLm();
    L5:
        int r0 = this.RGX;
        if (r0 == 7) goto L10;
        if (r0 == 8) goto L10;
        return false;
    L10:
        if (sUS(this) == false) goto L12;
        return false;
    L12:
        if (vA() != 21) goto L14;
        return false;
    L14:
        if (this.OBt != 1) goto L20;
        return true;
    L20:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(double r4) {
        if (r4 != 2.0d) goto L5;
    L9:
        int r5 = (int) r4;
    L7:
        this.AEt = r5;
        return;
    L5:
        if (r4 == 1.0d) goto L9;
        r5 = 1;
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(float r1) {
        this.UYh = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(int r2) {
        pvs(r2, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(int r7, int r8) {
        this.Mxy = r7;
        this.so = r7;
        if (this.Cwg != null) goto L6;
        this.so = 0;
        return;
    L6:
        if (r8 > 0) goto L9;
        r8 = VLm();
    L9:
        if (this.Cwg.getNativeAdType() != 3) goto L11;
    L86:
        int r9 = 14;
    L53:
        this.so = r9;
        return;
    L11:
        if (this.Cwg.getDurationSlotType() == 3) goto L86;
        if (r8 == 3) goto L86;
        if (this.Cwg.getNativeAdType() == 7) goto L51;
        if (this.Cwg.getNativeAdType() == 8) goto L51;
        if (this.Cwg.getDurationSlotType() == 7) goto L51;
        if (this.Cwg.getDurationSlotType() == 8) goto L51;
        if (r8 == 7) goto L51;
        if (r8 == 8) goto L51;
        if (rCZ.icD(this) == false) goto L30;
        this.so = 4;
        return;
    L30:
        if (this.Mxy == 4) goto L32;
    L34:
        if (r7 < 5) goto L38;
        this.so = 0;
        return;
    L38:
        if (this.Mxy == 2) goto L40;
    L43:
        if (r7 != 0) goto L45;
    L48:
        this.so = 0;
        return;
    L45:
        if (r7 == 1) goto L47;
        return;
    L47:
        if (jhZ() != 3) goto L48;
        return;
    L40:
        if (jhZ() == 3) goto L43;
        this.so = 0;
        return;
    L32:
        if (rCZ.icD(this) == true) goto L34;
        this.so = 0;
    L51:
        if (rCZ.qh(this) == false) goto L56;
        r9 = 12;
        goto L53
    L56:
        if (rCZ.icD(this) == false) goto L59;
        r9 = 9;
        goto L53
    L59:
        if (this.Mxy != 5) goto L64;
        if (mnm.vG(this) == true) goto L64;
        this.so = 7;
    L64:
        if (this.Mxy != 6) goto L69;
        if (mnm.icD(this) == true) goto L69;
        this.so = 7;
    L69:
        if (this.Mxy != 8) goto L74;
        if (XM() == 100) goto L74;
        this.so = 7;
    L74:
        if (this.Mxy != 19) goto L79;
        if (TextUtils.isEmpty(this.kj) == false) goto L79;
        this.so = 7;
    L79:
        if (this.Mxy == 20) goto L81;
    L83:
        if (r7 >= 5) goto L89;
        this.so = 7;
        return;
    L89:
        return;
    L81:
        if (TextUtils.isEmpty(this.kj) == false) goto L83;
        this.so = 7;
        goto L83
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(com.bykv.vk.openvk.component.video.api.vG.icD r1) {
        this.gSd = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(AdSlot r1) {
        this.Cwg = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(FilterWord r2) {
        this.NB.add(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(Jd r1) {
        this.LHy = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(Ju r1) {
        this.qVe = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(Mxy r1) {
        this.thO = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(NB r1) {
        this.Uv = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(bNS r1) {
        this.Wyp = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(cR.pvs r3) {
        this.CjQ = r3;
        com.bytedance.sdk.component.adexpress.pvs.vG.Jd r0 = cb();
        if (r0 != null) goto L5;
    L7:
        if (r3 != null) goto L9;
        return;
    L9:
        if (TextUtils.isEmpty(r3.IP()) == true) goto L13;
        com.bytedance.sdk.openadsdk.core.ugen.NB.pvs r4 = KLl();
        com.bytedance.sdk.openadsdk.core.ugen.pvs.icD.pvs().pvs(r4, "ad");
        return;
    L13:
        return;
    L5:
        if (this.CjQ.Ju() == true) goto L7;
        com.bytedance.sdk.component.adexpress.pvs.icD.icD.pvs(r0);
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(kj r1) {
        this.MY = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(qh r1) {
        this.ZhG = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(rCZ r1) {
        this.ig = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(vA r1) {
        this.SJ = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(vG r1) {
        this.ny = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(com.bytedance.sdk.openadsdk.core.ugen.NB.pvs r3) {
        this.VLm = r3;
        com.bytedance.sdk.openadsdk.core.ugen.pvs.icD.pvs().pvs(r3, "endcard");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(com.bytedance.sdk.openadsdk.core.yiw.pvs r1) {
        this.Mnp = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(Map<String, Object> r1) {
        this.ZsW = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(boolean r1) {
        this.OhP = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(String[] r1) {
        this.Irm = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int qD() {
        kj r0 = this.MY;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.pvs();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void qD(int r1) {
        this.rCZ = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public Ju qVe() {
        return this.qVe;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String qd() {
        return this.mnm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public Jd qh() {
        return this.LHy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void qh(int r1) {
        this.rW = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void qh(String r1) {
        this.dX = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int rCZ() {
        return this.gA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void rCZ(int r1) {
        this.bGM = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void rCZ(String r1) {
        this.Wby = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String rW() {
        return this.vA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int rcB() {
        if (this.rcB == 2) goto L6;
        this.rcB = 1;
    L6:
        return this.rcB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean reT() {
        return this.FJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public double sDK() {
        return NB(Je());
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int sP() {
        return this.ea;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void sP(int r1) {
        this.FN = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean sR() {
        return this.cUm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String sUS() {
        return this.LEC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void sUS(int r1) {
        this.Ye = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void sUS(String r1) {
        this.xa = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void sUS(boolean r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void so(int r1) {
        this.joF = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void so(String r1) {
        this.FFl = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void so(boolean r1) {
        this.VXe = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean so() {
        if (TextUtils.isEmpty(sUS()) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(yiw()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int sq() {
        return this.bGM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean tCd() {
        return this.sq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String tQ() {
        return this.Wby;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public List<String> thO() {
        return this.Jd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String uc() {
        return this.ae;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void uc(int r1) {
        this.VR = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void uc(String r1) {
        this.Gp = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void udE() {
        this.sUS.Jd();
        yiw(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int vA() {
        return this.Mxy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vA(int r1) {
        this.ea = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vA(String r1) {
        this.cR = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vG(int r1) {
        this.gA = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vG(long r1) {
        this.icD = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vG(com.bykv.vk.openvk.component.video.api.vG.icD r1) {
        this.qD = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vG(bNS r2) {
        this.vG.add(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vG(JSONObject r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.yiw = 4;
        this.OT = r3.optString("id");
        this.dX = r3.optString("source");
        vG r0 = new vG();
        this.ny = r0;
        r0.vG(r3.optString("pkg_name"));
        this.ny.icD(r3.optString("name"));
        this.ny.pvs(r3.optString("download_url"));
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vG(boolean r1) {
        this.SE = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean wS() {
        return this.wr;
    }

    public int wgm() {
        return this.Zm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public JSONObject wjr() {
        JSONObject r1 = new JSONObject();
        r1.put("interaction_type", jhZ());     // Catch: Exception -> L117
        r1.put("is_arbitrage_sample", gjh());     // Catch: Exception -> L117
        r1.put("interaction_method", vA());     // Catch: Exception -> L117
        r1.put("is_arbitrage", nmT());     // Catch: Exception -> L117
        r1.put("arbitrage_strategy", sq());     // Catch: Exception -> L117
        r1.put("target_url", CjQ());     // Catch: Exception -> L117
        r1.put("app_log_url", cGU());     // Catch: Exception -> L117
        r1.put("gecko_id", tQ());     // Catch: Exception -> L117
        r1.put("extension", RKd());     // Catch: Exception -> L117
        r1.put("ad_id", neB());     // Catch: Exception -> L117
        r1.put("source", OhP());     // Catch: Exception -> L117
        r1.put("app_name", Sqz());     // Catch: Exception -> L117
        r1.put("screenshot", tCd());     // Catch: Exception -> L117
        r1.put("dislike_control", hoz());     // Catch: Exception -> L117
        r1.put("play_bar_show_time", dx());     // Catch: Exception -> L117
        r1.put("play_bar_style", ae());     // Catch: Exception -> L117
        r1.put("if_block_lp", wgm());     // Catch: Exception -> L117
        r1.put("cache_sort", YQ());     // Catch: Exception -> L117
        r1.put("if_sp_cache", Utp());     // Catch: Exception -> L117
        r1.put("render_control", OT());     // Catch: Exception -> L117
        r1.put("mrc_report", this.RKd);     // Catch: Exception -> L117
        r1.put("isMrcReportFinish", this.Oa);     // Catch: Exception -> L117
        JSONObject r2 = new JSONObject();     // Catch: Exception -> L117
        r2.put("cta", zM());     // Catch: Exception -> L117
        r2.put("other", cR());     // Catch: Exception -> L117
        r1.put("set_click_type", r2);     // Catch: Exception -> L117
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L117
        r3.put("reward_name", uc());     // Catch: Exception -> L117
        r3.put("reward_amount", rCZ());     // Catch: Exception -> L117
        r1.put("reward_data", r3);     // Catch: Exception -> L117
        if (TextUtils.isEmpty(sUS()) == false) goto L6;
    L8:
        bNS r4 = ea();     // Catch: Exception -> L117
        if (r4 != null) goto L12;
    L14:
        bNS r5 = ZsW();     // Catch: Exception -> L117
        if (r5 != null) goto L17;
    L19:
        Object r6 = MY();     // Catch: Exception -> L117
        if (r6 == null) goto L22;
        r1.put("session_params", r6);     // Catch: Exception -> L117
    L22:
        Mxy r7 = gA();     // Catch: Exception -> L117
        if (r7 == null) goto L25;
        JSONObject r8 = new JSONObject();     // Catch: Exception -> L117
        r8.put("click_upper_content_area", r7.pvs);     // Catch: Exception -> L117
        r8.put("click_upper_non_content_area", r7.icD);     // Catch: Exception -> L117
        r8.put("click_lower_content_area", r7.vG);     // Catch: Exception -> L117
        r8.put("click_lower_non_content_area", r7.Jd);     // Catch: Exception -> L117
        r8.put("click_button_area", r7.NB);     // Catch: Exception -> L117
        r8.put("click_video_area", r7.sUS);     // Catch: Exception -> L117
        r1.put("click_area", r8);     // Catch: Exception -> L117
    L25:
        NB r9 = Wyp();     // Catch: Exception -> L117
        if (r9 == null) goto L28;
        r1.put("arbitrage_interceptor_params", r9.sUS());     // Catch: Exception -> L117
    L28:
        AdSlot r10 = jlb();     // Catch: Exception -> L117
        if (r10 == null) goto L31;
        r1.put("adslot", r10.toJsonObj());     // Catch: Exception -> L117
    L31:
        List<bNS> r11 = BSi();     // Catch: Exception -> L117
        if (r11 == null) goto L38;
        JSONArray r12 = new JSONArray();     // Catch: Exception -> L117
        Iterator<bNS> r13 = r11.iterator();     // Catch: Exception -> L117
    L35:
        if (r13.hasNext() == false) goto L37;
        bNS r14 = r13.next();     // Catch: Exception -> L117
        JSONObject r15 = new JSONObject();     // Catch: Exception -> L117
        r15.put(RemoteMessageConst.Notification.URL, r14.pvs());     // Catch: Exception -> L117
        r15.put("height", r14.vG());     // Catch: Exception -> L117
        r15.put("width", r14.icD());     // Catch: Exception -> L117
        r15.put("image_preview", r14.sUS());     // Catch: Exception -> L117
        r15.put("image_key", r14.yiw());     // Catch: Exception -> L117
        r12.put(r15);     // Catch: Exception -> L117
        goto L35
    L37:
        r1.put("image", r12);     // Catch: Exception -> L117
    L38:
        List<String> r16 = OyE();     // Catch: Exception -> L117
        if (r16 == null) goto L45;
        JSONArray r17 = new JSONArray();     // Catch: Exception -> L117
        Iterator<String> r18 = r16.iterator();     // Catch: Exception -> L117
    L42:
        if (r18.hasNext() == false) goto L44;
        r17.put(r18.next());     // Catch: Exception -> L117
        goto L42
    L44:
        r1.put("show_url", r17);     // Catch: Exception -> L117
    L45:
        List<String> r19 = joF();     // Catch: Exception -> L117
        if (r19 == null) goto L52;
        JSONArray r20 = new JSONArray();     // Catch: Exception -> L117
        Iterator<String> r21 = r19.iterator();     // Catch: Exception -> L117
    L49:
        if (r21.hasNext() == false) goto L51;
        r20.put(r21.next());     // Catch: Exception -> L117
        goto L49
    L51:
        r1.put("click_url", r20);     // Catch: Exception -> L117
    L52:
        List<String> r22 = thO();     // Catch: Exception -> L117
        if (r22 == null) goto L59;
        JSONArray r23 = new JSONArray();     // Catch: Exception -> L117
        Iterator<String> r24 = r22.iterator();     // Catch: Exception -> L117
    L56:
        if (r24.hasNext() == false) goto L58;
        r23.put(r24.next());     // Catch: Exception -> L117
        goto L56
    L58:
        r1.put("play_start", r23);     // Catch: Exception -> L117
    L59:
        r1.put("phone_num", cnN());     // Catch: Exception -> L117
        r1.put("title", qd());     // Catch: Exception -> L117
        r1.put("description", rW());     // Catch: Exception -> L117
        r1.put("ext", HWd());     // Catch: Exception -> L117
        r1.put("image_mode", Ye());     // Catch: Exception -> L117
        r1.put("cover_click_area", XM());     // Catch: Exception -> L117
        r1.put("intercept_flag", XY());     // Catch: Exception -> L117
        r1.put("button_text", Cwg());     // Catch: Exception -> L117
        r1.put("ad_logo", LmF());     // Catch: Exception -> L117
        r1.put("video_adaptation", Gp());     // Catch: Exception -> L117
        r1.put("feed_video_opentype", ZhG());     // Catch: Exception -> L117
        r1.put("orientation", rcB());     // Catch: Exception -> L117
        r1.put("aspect_ratio", UYh());     // Catch: Exception -> L117
        vG r25 = Ca();     // Catch: Exception -> L117
        if (r25 == null) goto L62;
        JSONObject r26 = new JSONObject();     // Catch: Exception -> L117
        r26.put("app_name", r25.icD());     // Catch: Exception -> L117
        r26.put("package_name", r25.vG());     // Catch: Exception -> L117
        r26.put("download_url", r25.pvs());     // Catch: Exception -> L117
        r26.put("score", r25.Jd());     // Catch: Exception -> L117
        r26.put("comment_num", r25.NB());     // Catch: Exception -> L117
        r26.put("app_size", r25.sUS());     // Catch: Exception -> L117
        r26.put("app_category", r25.yiw());     // Catch: Exception -> L117
        r1.put("app", r26);     // Catch: Exception -> L117
    L62:
        qh r0 = Zm();     // Catch: Exception -> L117
        if (r0 == null) goto L65;
        JSONObject r27 = new JSONObject();     // Catch: Exception -> L117
        r27.put("deeplink_url", r0.pvs());     // Catch: Exception -> L117
        r27.put("fallback_url", r0.icD());     // Catch: Exception -> L117
        r27.put("fallback_type", r0.vG());     // Catch: Exception -> L117
        r1.put("deep_link", r27);     // Catch: Exception -> L117
    L65:
        List<FilterWord> r28 = Ayu();     // Catch: Exception -> L117
        if (r28 == null) goto L74;
        JSONArray r29 = new JSONArray();     // Catch: Exception -> L117
        Iterator<FilterWord> r30 = r28.iterator();     // Catch: Exception -> L117
    L69:
        if (r30.hasNext() == false) goto L73;
        JSONObject r31 = icD(r30.next());     // Catch: Exception -> L117
        if (r31 == null) goto L69;
        r29.put(r31);     // Catch: Exception -> L117
        goto L69
    L73:
        r1.put("filter_words", r29);     // Catch: Exception -> L117
    L74:
        bNS().pvs(r1);     // Catch: Exception -> L117
        r1.put("count_down", QoS());     // Catch: Exception -> L117
        r1.put("expiration_time", elv());     // Catch: Exception -> L117
        com.bykv.vk.openvk.component.video.api.vG.icD r32 = MA();     // Catch: Exception -> L117
        if (r32 == null) goto L77;
        r1.put("video", r32.cR());     // Catch: Exception -> L117
    L77:
        com.bykv.vk.openvk.component.video.api.vG.icD r33 = mo();     // Catch: Exception -> L117
        if (r33 == null) goto L80;
        r1.put("h265_video", r33.cR());     // Catch: Exception -> L117
    L80:
        r1.put("video_encode_type", wr());     // Catch: Exception -> L117
        JSONObject r34 = new JSONObject();     // Catch: Exception -> L117
        r34.put("if_send_click", qD());     // Catch: Exception -> L117
        r1.put("download_conf", r34);     // Catch: Exception -> L117
        if (Wby() == null) goto L89;
        JSONObject r35 = new JSONObject();     // Catch: Exception -> L117
        Set<Map.Entry<String, Object>> r36 = Wby().entrySet();     // Catch: Exception -> L117
        if (r36.isEmpty() == true) goto L88;
        Iterator<Map.Entry<String, Object>> r37 = r36.iterator();     // Catch: Exception -> L117
    L86:
        if (r37.hasNext() == false) goto L88;
        Map.Entry<String, Object> r38 = r37.next();     // Catch: Exception -> L117
        r35.put(r38.getKey(), r38.getValue());     // Catch: Exception -> L117
    L88:
        r1.put("media_ext", r35);     // Catch: Exception -> L117
    L89:
        cR.pvs r39 = gSd();     // Catch: Exception -> L117
        if (r39 == null) goto L92;
        JSONObject r40 = new JSONObject();     // Catch: Exception -> L117
        r40.put("id", r39.NB());     // Catch: Exception -> L117
        r40.put("md5", r39.sUS());     // Catch: Exception -> L117
        r40.put(RemoteMessageConst.Notification.URL, r39.yiw());     // Catch: Exception -> L117
        r40.put(RemoteMessageConst.DATA, r39.so());     // Catch: Exception -> L117
        r40.put("diff_data", r39.Mxy());     // Catch: Exception -> L117
        r40.put("version", r39.Jd());     // Catch: Exception -> L117
        r40.put("dynamic_creative", r39.Wyp());     // Catch: Exception -> L117
        r40.put("engine_version", r39.kj());     // Catch: Exception -> L117
        r40.put("ugen_data", r39.mnm());     // Catch: Exception -> L117
        r40.put("ugen_md5", r39.bNS());     // Catch: Exception -> L117
        r40.put("ugen_url", r39.IP());     // Catch: Exception -> L117
        r1.put("tpl_info", r40);     // Catch: Exception -> L117
    L92:
        r1.put("creative_extra", Pj());     // Catch: Exception -> L117
        r1.put("market_url", hrr());     // Catch: Exception -> L117
        r1.put("auction_price", CvL());     // Catch: Exception -> L117
        r1.put("ad_info", aSt());     // Catch: Exception -> L117
        r1.put("is_package_open", EFw());     // Catch: Exception -> L117
        r1.put("playable_duration_time", AEt());     // Catch: Exception -> L117
        r1.put("playable_endcard_close_time", FN());     // Catch: Exception -> L117
        r1.put("endcard_close_time", mRq());     // Catch: Exception -> L117
        JSONObject r41 = new JSONObject();     // Catch: Exception -> L117
        r41.put("render_sequence", dyT());     // Catch: Exception -> L117
        r41.put("backup_render_control", dX());     // Catch: Exception -> L117
        r41.put("reserve_time", nS());     // Catch: Exception -> L117
        r41.put("render_thread", Lxj());     // Catch: Exception -> L117
        r1.put("render", r41);     // Catch: Exception -> L117
        if (this.SJ != null) goto L95;
        vA r42 = new vA();     // Catch: Exception -> L117
        this.SJ = r42;     // Catch: Exception -> L117
        r42.pvs("");     // Catch: Exception -> L117
        this.SJ.pvs(10);     // Catch: Exception -> L117
        this.SJ.icD(20);     // Catch: Exception -> L117
        this.SJ.vG(10);     // Catch: Exception -> L117
        this.SJ.Jd(20);     // Catch: Exception -> L117
    L95:
        JSONObject r43 = new JSONObject();     // Catch: Exception -> L117
        r43.put("onlylp_loading_maxtime", this.SJ.pvs());     // Catch: Exception -> L117
        r43.put("straight_lp_showtime", this.SJ.icD());     // Catch: Exception -> L117
        r43.put("onlyagg_loading_maxtime", this.SJ.vG());     // Catch: Exception -> L117
        r43.put("straight_agg_showtime", this.SJ.Jd());     // Catch: Exception -> L117
        r43.put("loading_text", this.SJ.NB());     // Catch: Exception -> L117
        r1.put("interaction_method_params", r43);     // Catch: Exception -> L117
        JSONObject r44 = new JSONObject();     // Catch: Exception -> L117
        r44.put("splash_clickarea", kj());     // Catch: Exception -> L117
        r44.put("splash_layout_id", Ju());     // Catch: Exception -> L117
        r44.put("load_wait_time", IP());     // Catch: Exception -> L117
        r1.put("splash_control", r44);     // Catch: Exception -> L117
        if (Mnp() == false) goto L99;
        r1.put("dsp_html", this.Tdd);     // Catch: Exception -> L117
    L99:
        if (SJ() == false) goto L101;
        r1.put("vast_json", this.Mnp.Wyp());     // Catch: Exception -> L117
    L101:
        r1.put("dsp_material_type", xyK());     // Catch: Exception -> L117
        JSONObject r45 = new JSONObject();     // Catch: Exception -> L117
        r45.put("loading_landingpage_type", VVr());     // Catch: Exception -> L117
        String[] r46 = this.Irm;     // Catch: Exception -> L117
        if (r46 != null) goto L104;
    L109:
        r1.put("loading_page", r45);     // Catch: Exception -> L117
        r1.put("deep_link_appname", this.zM);     // Catch: Exception -> L117
        r1.put("landing_page_download_clicktype", this.rCZ);     // Catch: Exception -> L117
        Ju r47 = this.qVe;     // Catch: Exception -> L117
        if (r47 == null) goto L112;
        r1.put("dsp_style", r47.NB());     // Catch: Exception -> L117
    L112:
        r1.put("jump_probability", this.zn);     // Catch: Exception -> L117
        r1.put("identificationOverlayContent", this.eOd);     // Catch: Exception -> L117
        if (this.VLm == null) goto L115;
        JSONObject r48 = new JSONObject();     // Catch: Exception -> L117
        r48.put("endcard", this.VLm.pvs(this.LDD));     // Catch: Exception -> L117
        r1.put("ugen", r48);     // Catch: Exception -> L117
    L115:
        r1.put("preload_h5_type", CL());     // Catch: Exception -> L117
        r1.put("hasReportShow", this.VXe);     // Catch: Exception -> L117
        r1.put("endcard_creative", this.Sn);     // Catch: Exception -> L117
        r1.put("image_stay", this.OBt);     // Catch: Exception -> L117
        goto L116
    L104:
        if (r46.length <= 0) goto L109;
        JSONArray r49 = new JSONArray();     // Catch: Exception -> L117
        String[] r50 = this.Irm;     // Catch: Exception -> L117
        int r51 = r50.length;     // Catch: Exception -> L117
        int r52 = 0;
    L106:
        if (r52 >= r51) goto L108;
        r49.put(r50[r52]);     // Catch: Exception -> L117
        r52 = r52 + 1;     // Catch: Exception -> L117
        goto L106
    L108:
        r45.put("landingpage_text", r49);     // Catch: Exception -> L117
        goto L109
    L17:
        if (TextUtils.isEmpty(r5.pvs()) == true) goto L19;
        JSONObject r53 = new JSONObject();     // Catch: Exception -> L117
        r53.put(RemoteMessageConst.Notification.URL, r5.pvs());     // Catch: Exception -> L117
        r53.put("height", r5.vG());     // Catch: Exception -> L117
        r53.put("width", r5.icD());     // Catch: Exception -> L117
        r1.put("cover_image", r53);     // Catch: Exception -> L117
        goto L19
    L12:
        if (TextUtils.isEmpty(r4.pvs()) == true) goto L14;
        JSONObject r54 = new JSONObject();     // Catch: Exception -> L117
        r54.put(RemoteMessageConst.Notification.URL, r4.pvs());     // Catch: Exception -> L117
        r54.put("height", r4.vG());     // Catch: Exception -> L117
        r54.put("width", r4.icD());     // Catch: Exception -> L117
        r1.put(RemoteMessageConst.Notification.ICON, r54);     // Catch: Exception -> L117
        goto L14
    L6:
        if (TextUtils.isEmpty(yiw()) == true) goto L8;
        JSONObject r55 = new JSONObject();     // Catch: Exception -> L117
        r55.put("adchoices_icon", sUS());     // Catch: Exception -> L117
        r55.put("adchoices_url", yiw());     // Catch: Exception -> L117
        r1.put("dsp_adchoices", r55);     // Catch: Exception -> L117
    L116:
        return r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int wr() {
        return this.mRq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bytedance.sdk.component.widget.icD.pvs xa() {
        com.bytedance.sdk.component.widget.icD.pvs r0 = new com.bytedance.sdk.component.widget.icD.pvs();
        r0.pvs(this.ea);
        r0.icD(this.OT);
        r0.pvs(HWd());
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int xyK() {
        return this.mo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int yTz() {
        JSONObject r0 = Je();
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.optInt("rit", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void yWX(int r1) {
        this.OBt = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean yWX() {
        if (this.VR != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean yhq() {
        if (SJ() == false) goto L6;
        return false;
    L6:
        if (hoz() != 1) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String yiw() {
        return this.xa;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void yiw(int r1) {
        this.OyE = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void yiw(String r1) {
        this.ae = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void yiw(boolean r1) {
        this.wr = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int zM() {
        return this.sR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void zM(int r1) {
        this.yiw = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void zM(String r1) {
        this.CvL = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String zn() {
        return this.zM;
    }
}
