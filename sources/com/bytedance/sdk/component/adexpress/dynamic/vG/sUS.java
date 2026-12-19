package com.bytedance.sdk.component.adexpress.dynamic.vG;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class sUS {
    private String ABo;
    private boolean AEt;
    private int Ayu;
    private String BSi;
    private String BiC;
    private int Ca;
    private int CjQ;
    private int CvL;
    private int Cwg;
    private boolean EFw;
    private int FFl;
    private int FN;
    private int GcG;
    private double Gp;
    private int HWd;
    private String IP;
    private int Irm;
    private float Jd;
    private String Je;
    private String Ju;
    private String LEC;
    private int LHy;
    private int Lxj;
    private int MA;
    private int MY;
    private JSONObject Mnp;
    private float Mxy;
    private boolean NB;
    private String OT;
    private JSONObject Oa;
    private int OhP;
    private boolean OyE;
    private String Pj;
    private int RGX;
    private boolean RKd;
    private double SE;
    private double SJ;
    private String SLG;
    private int Tdd;
    private List<pvs> UYh;
    private int VVr;
    private int Wby;
    private float Wyp;
    private int Ye;
    private String ZhG;
    private int Zm;
    private boolean ZsW;
    private double ae;
    private String bNS;
    private int cGU;
    private String cR;
    private String cRf;
    private boolean cnN;
    private int dX;
    private String dx;
    private boolean dyT;
    private long eOd;
    private int ea;
    private String elv;
    private String gA;
    private int gSd;
    private float icD;
    private JSONObject ig;
    private int jhZ;
    private String jlb;
    private boolean joF;
    private double kj;
    private boolean mRq;
    private String mnm;
    private String mo;
    private int nS;
    private boolean neB;
    private String ny;
    private int od;
    private int pR;
    private float pvs;
    private int qD;
    private boolean qVe;
    private String qd;
    private double qh;
    private String rCZ;
    private JSONObject rW;
    private int rcB;
    private boolean sP;
    private boolean sR;
    private float sUS;
    private float so;
    private boolean sq;
    private boolean tCd;
    private String tQ;
    private boolean thO;
    private String uc;
    private String vA;
    private float vG;
    private int wjr;
    private int wr;
    private boolean xa;
    private int yWX;
    private int yhq;
    private float yiw;
    private String zM;
    private String zn;

    public sUS() {
        this.eOd = -1;
    }

    private void CvL(String r1) {
        this.SLG = r1;
    }

    public static sUS pvs(JSONObject r13) {
        if (r13 != null) goto L6;
        return null;
    L6:
        sUS r1 = new sUS();
        r1.icD(r13.optString("adType", "embeded"));
        r1.bNS(r13.optString("clickArea", "creative"));
        r1.mnm(r13.optString("clickTigger", "click"));
        r1.vG(r13.optString("fontFamily", "PingFangSC"));
        r1.Jd(r13.optString("textAlign", "left"));
        r1.NB(r13.optString(RemoteMessageConst.Notification.COLOR, "#999999"));
        r1.sUS(r13.optString("bgColor", "transparent"));
        r1.yiw(r13.optString("bgImgUrl", ""));
        r1.CvL(r13.optString("bgImgData", ""));
        r1.so(r13.optString("borderColor", "#000000"));
        r1.Mxy(r13.optString("borderStyle", "solid"));
        r1.Wyp(r13.optString("heightMode", "auto"));
        r1.qh(r13.optString("widthMode", "fixed"));
        r1.kj(r13.optString("interactText", ""));
        int r5 = 0;
        r1.vG(r13.optBoolean("isShowBgControl", false));
        r1.Ju(r13.optString("interactBgColor", ""));
        JSONObject r2 = r13.optJSONObject("interactPosition");
        if (r2 == null) goto L9;
        r1.yiw(r2.optInt("translateY", 0));
        r1.so(r2.optInt("translateX", 0));
        r1.Jd(r2.optDouble("scaleX", 0.0d));
        r1.NB(r2.optDouble("scaleY", 0.0d));
    L9:
        r1.IP(r13.optString("interactType", ""));
        r1.NB(r13.optInt("interactSlideDirection", -1));
        r1.vA(r13.optString("justifyHorizontal", "space-around"));
        r1.cR(r13.optString("justifyVertical", "flex-start"));
        r1.icD(r13.optDouble("timingStart"));
        r1.vG(r13.optDouble("timingEnd"));
        r1.Jd((float) r13.optDouble("width", 0.0d));
        r1.vG((float) r13.optDouble("height", 0.0d));
        r1.pvs((float) r13.optDouble("borderRadius", 0.0d));
        r1.icD((float) r13.optDouble("borderSize", 0.0d));
        r1.icD(r13.optBoolean("interactValidate", false));
        r1.Mxy((float) r13.optDouble("fontSize", 0.0d));
        r1.NB((float) r13.optDouble("paddingBottom", 0.0d));
        r1.sUS((float) r13.optDouble("paddingLeft", 0.0d));
        r1.yiw((float) r13.optDouble("paddingRight", 0.0d));
        r1.so((float) r13.optDouble("paddingTop", 0.0d));
        r1.Jd(r13.optBoolean("lineFeed", false));
        r1.Mxy(r13.optInt("lineCount", 0));
        r1.sUS(r13.optDouble("lineHeight", 1.2d));
        r1.IP(r13.optInt("letterSpacing", 0));
        r1.NB(r13.optBoolean("isDataFixed", false));
        r1.bNS(r13.optInt("fontWeight"));
        r1.sUS(r13.optBoolean("lineLimit"));
        r1.mnm(r13.optInt("position"));
        r1.zM(r13.optString("align"));
        r1.yiw(r13.optBoolean("useLeft"));
        r1.so(r13.optBoolean("useRight"));
        r1.Mxy(r13.optBoolean("useTop"));
        r1.Wyp(r13.optBoolean("useBottom"));
        r1.uc(r13.optString(RemoteMessageConst.DATA));
        r1.icD(r13.optJSONObject("i18n"));
        r1.kj(r13.optInt("marginLeft"));
        r1.Ju(r13.optInt("marginRight"));
        r1.Wyp(r13.optInt("marginTop"));
        r1.qh(r13.optInt("marginBottom"));
        r1.vA(r13.optInt("tagMaxCount"));
        r1.qh(r13.optBoolean("allowTextFlow"));
        r1.cR(r13.optInt("textFlowType"));
        r1.zM(r13.optInt("textFlowDuration"));
        r1.uc(r13.optInt("left"));
        r1.rCZ(r13.optInt("right"));
        r1.OT(r13.optInt("top"));
        r1.ny(r13.optInt("bottom"));
        r1.rCZ(r13.optString("alignItems", "flex-start"));
        r1.OT(r13.optString(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, ""));
        r1.pvs(r13.optBoolean("loop", false));
        r1.ZhG(r13.optInt("zIndex"));
        r1.ae(r13.optInt("interactVisibleTime"));
        r1.dyT(r13.optInt("interactHiddenTime"));
        r1.Ju(r13.optBoolean("interactEnableMask"));
        r1.IP(r13.optBoolean("interactWontHide"));
        r1.pvs(r13.optString("bgGradient"));
        r1.jlb(r13.optInt("areaType"));
        r1.dx(r13.optInt("interactSlideThreshold", 0));
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L12;
        int r3 = 0;
    L13:
        r1.sP(r13.optInt("interactBottomDistance", r3));
        r1.cR(r13.optBoolean("openPlayableLandingPage", false));
        r1.vG(r13.optJSONObject("video"));
        r1.Jd(r13.optJSONObject("image"));
        r1.Pj(r13.optInt("borderShadowExtent"));
        r1.bNS(r13.optBoolean("bgGauseBlur"));
        r1.cRf(r13.optInt("bgGauseBlurRadius"));
        r1.mnm(r13.optBoolean("showTimeProgress", false));
        r1.vA(r13.optBoolean("showPlayButton", false));
        r1.pvs(r13.optDouble("bgColorCg", 0.0d));
        r1.sUS(r13.optInt("bgMaterialCenterCalcColor", 0));
        r1.icD(r13.optInt("borderTopLeftRadius", 0));
        r1.pvs(r13.optInt("borderTopRightRadius", 0));
        r1.Jd(r13.optInt("borderBottomLeftRadius", 0));
        r1.vG(r13.optInt("borderBottomRightRadius", 0));
        r1.NB(r13.optJSONObject("interactI18n"));
        r1.ZhG(r13.optString("imageObjectFit"));
        r1.dyT(r13.optString("interactTitle"));
        r1.gA(r13.optInt("interactTextPositionTop"));
        r1.ny(r13.optString("imageLottieTosPath"));
        r1.kj(r13.optBoolean("animationsLoop"));
        r1.dX(r13.optInt("lottieAppNameMaxLength"));
        r1.Gp(r13.optInt("lottieAdDescMaxLength"));
        r1.CvL(r13.optInt("lottieAdTitleMaxLength"));
        JSONArray r4 = r13.optJSONArray("animations");     // Catch: Exception -> L28
        if (r4 == null) goto L25;
        ArrayList r6 = new ArrayList();     // Catch: Exception -> L28
    L18:
        if (r5 >= r4.length()) goto L23;
        JSONObject r7 = r4.getJSONObject(r5);     // Catch: Exception -> L28
        pvs r8 = new pvs();     // Catch: Exception -> L28
        r8.vG(r7.optString("animationType"));     // Catch: Exception -> L28
        r8.pvs(r7.optDouble("animationDuration"));     // Catch: Exception -> L28
        r8.icD(r7.optDouble("animationScaleX"));     // Catch: Exception -> L28
        r8.vG(r7.optDouble("animationScaleY"));     // Catch: Exception -> L28
        r8.Jd(r7.optString("animationTimeFunction"));     // Catch: Exception -> L28
        r8.Jd(r7.optDouble("animationDelay"));     // Catch: Exception -> L28
        r8.sUS(r7.optInt("animationIterationCount"));     // Catch: Exception -> L28
        r8.NB(r7.optString("animationDirection"));     // Catch: Exception -> L28
        r8.NB(r7.optDouble("animationInterval"));     // Catch: Exception -> L28
        r8.pvs(r7.optInt("animationBorderWidth"));     // Catch: Exception -> L28
        r8.pvs(r7.optLong("key"));     // Catch: Exception -> L28
        r8.icD(r7.optInt("animationEffectWidth"));     // Catch: Exception -> L28
        r8.vG(r7.optInt("animationSwing", 1));     // Catch: Exception -> L28
        r8.Jd(r7.optInt("animationTranslateX"));     // Catch: Exception -> L28
        r8.NB(r7.optInt("animationTranslateY"));     // Catch: Exception -> L28
        r8.icD(r7.optString("animationRippleBackgroundColor"));     // Catch: Exception -> L28
        r8.pvs(r7.optString("animationScaleDirection"));     // Catch: Exception -> L28
        r8.yiw(r7.optInt("animationFadeStart"));     // Catch: Exception -> L28
        r8.so(r7.optInt("animationFadeEnd"));     // Catch: Exception -> L28
        r8.sUS(r7.optString("animationFillMode"));     // Catch: Exception -> L28
        r8.Mxy(r7.optInt("animationBounceHeight"));     // Catch: Exception -> L28
        if (r1.zM() <= 0.0d) goto L22;
        r8.Jd(r8.IP() + r1.zM());     // Catch: Exception -> L28
    L22:
        r6.add(r8);     // Catch: Exception -> L28
        r5 = r5 + 1;     // Catch: Exception -> L28
        goto L18
    L23:
        r1.pvs(r6);     // Catch: Exception -> L28
    L25:
        if (r13.has("triggerSlideMinDistance") == false) goto L27;
        r1.dX(r13.optString("triggerSlideDirection", "0"));     // Catch: Exception -> L28
        r1.pvs(r13.optLong("triggerSlideMinDistance", 0));     // Catch: Exception -> L28
    L27:
        return r1;
    L12:
        r3 = 120;
        goto L13
    }

    private void pvs(sUS r8, JSONObject r9) {
        if (r8 == null) goto L350;
        if (r9 == null) goto L490;
        Iterator<String> r0 = r9.keys();
    L7:
        if (r0.hasNext() == false) goto L491;
        String r1 = r0.next();
        r1.hashCode();
        byte r2 = -1;
        switch(r1.hashCode()) {
            case -2067713583: goto L276;
            case -1965619659: goto L272;
            case -1912831834: goto L268;
            case -1885934767: goto L264;
            case -1822062213: goto L260;
            case -1821293778: goto L256;
            case -1813937113: goto L252;
            case -1578250488: goto L248;
            case -1501175880: goto L244;
            case -1422965251: goto L240;
            case -1383228885: goto L236;
            case -1224696685: goto L232;
            case -1221029593: goto L228;
            case -1065511464: goto L224;
            case -1063257157: goto L220;
            case -1046708884: goto L216;
            case -1044792121: goto L212;
            case -1019884910: goto L208;
            case -1005195314: goto L204;
            case -962590849: goto L200;
            case -912366651: goto L196;
            case -848877971: goto L192;
            case -836058546: goto L188;
            case -734428249: goto L184;
            case -731417480: goto L180;
            case -709393864: goto L176;
            case -515807685: goto L172;
            case -321658193: goto L168;
            case -295409451: goto L164;
            case -289173127: goto L160;
            case -204859874: goto L156;
            case -148259282: goto L152;
            case -51738487: goto L148;
            case 115029: goto L144;
            case 3076010: goto L140;
            case 3317767: goto L136;
            case 3327652: goto L132;
            case 90130308: goto L128;
            case 92903173: goto L124;
            case 94842723: goto L120;
            case 108511772: goto L116;
            case 113126854: goto L112;
            case 164611121: goto L108;
            case 202355100: goto L104;
            case 247204452: goto L100;
            case 302841174: goto L96;
            case 365601008: goto L92;
            case 428975654: goto L88;
            case 439444041: goto L84;
            case 713848971: goto L80;
            case 722830999: goto L76;
            case 737768677: goto L72;
            case 747804969: goto L68;
            case 791643104: goto L64;
            case 975087886: goto L60;
            case 1110826708: goto L56;
            case 1122368895: goto L52;
            case 1188229042: goto L48;
            case 1332036739: goto L44;
            case 1332055696: goto L40;
            case 1349188574: goto L36;
            case 1360828714: goto L32;
            case 1490178922: goto L28;
            case 1761274325: goto L24;
            case 1824903757: goto L20;
            case 1970934485: goto L16;
            case 2111078717: goto L12;
            default: goto L279;
        };
    L279:
        switch(r2) {
            case 0: goto L349;
            case 1: goto L348;
            case 2: goto L347;
            case 3: goto L346;
            case 4: goto L345;
            case 5: goto L344;
            case 6: goto L343;
            case 7: goto L342;
            case 8: goto L341;
            case 9: goto L340;
            case 10: goto L339;
            case 11: goto L338;
            case 12: goto L337;
            case 13: goto L336;
            case 14: goto L335;
            case 15: goto L334;
            case 16: goto L333;
            case 17: goto L332;
            case 18: goto L331;
            case 19: goto L330;
            case 20: goto L329;
            case 21: goto L328;
            case 22: goto L327;
            case 23: goto L326;
            case 24: goto L325;
            case 25: goto L324;
            case 26: goto L323;
            case 27: goto L322;
            case 28: goto L321;
            case 29: goto L320;
            case 30: goto L319;
            case 31: goto L318;
            case 32: goto L317;
            case 33: goto L316;
            case 34: goto L315;
            case 35: goto L314;
            case 36: goto L313;
            case 37: goto L312;
            case 38: goto L311;
            case 39: goto L310;
            case 40: goto L309;
            case 41: goto L308;
            case 42: goto L307;
            case 43: goto L306;
            case 44: goto L305;
            case 45: goto L304;
            case 46: goto L303;
            case 47: goto L302;
            case 48: goto L301;
            case 49: goto L300;
            case 50: goto L299;
            case 51: goto L298;
            case 52: goto L297;
            case 53: goto L296;
            case 54: goto L295;
            case 55: goto L294;
            case 56: goto L291;
            case 57: goto L290;
            case 58: goto L289;
            case 59: goto L288;
            case 60: goto L287;
            case 61: goto L286;
            case 62: goto L285;
            case 63: goto L284;
            case 64: goto L283;
            case 65: goto L282;
            case 66: goto L281;
            default: goto L7;
        };
    L281:
        r8.IP(r9.optInt(r1));
        goto L7
    L282:
        r8.kj(r9.optInt(r1));
        goto L7
    L283:
        r8.icD((float) r9.optDouble(r1));
        goto L7
    L284:
        r8.cR(r9.optInt(r1));
        goto L7
    L285:
        r8.Wyp(r9.optString(r1));
        goto L7
    L286:
        r8.mnm(r9.optString(r1));
        goto L7
    L287:
        r8.pvs((float) r9.optDouble(r1));
        goto L7
    L288:
        r8.IP(r9.optString(r1));
        goto L7
    L289:
        r8.kj(r9.optString(r1));
        goto L7
    L290:
        r8.Jd(r9.optBoolean(r1));
        goto L7
    L291:
        JSONObject r3 = r9.optJSONObject(r1);
        if (r3 == null) goto L7;
        r8.yiw(r3.optInt("translateY", 0));
        r8.so(r3.optInt("translateX", 0));
        r8.Jd(r3.optDouble("scaleX", 0.0d));
        r8.NB(r3.optDouble("scaleY", 0.0d));
        goto L7
    L294:
        r8.vA(r9.optString(r1));
        goto L7
    L295:
        r8.Ju(r9.optInt(r1));
        goto L7
    L296:
        r8.NB(r9.optBoolean(r1));
        goto L7
    L297:
        r8.mnm(r9.optInt(r1));
        goto L7
    L298:
        r8.Mxy(r9.optString(r1));
        goto L7
    L299:
        r8.so(r9.optString(r1));
        goto L7
    L300:
        r8.yiw((float) r9.optDouble(r1));
        goto L7
    L301:
        r8.ae(r9.optInt(r1));
        goto L7
    L302:
        r8.cR(r9.optString(r1));
        goto L7
    L303:
        r8.Mxy((float) r9.optDouble(r1));
        goto L7
    L304:
        r8.IP(r9.optBoolean(r1));
        goto L7
    L305:
        r8.qh(r9.optBoolean(r1));
        goto L7
    L306:
        r8.NB((float) r9.optDouble(r1));
        goto L7
    L307:
        r8.vG(r9.optDouble(r1));
        goto L7
    L308:
        r8.Jd((float) r9.optDouble(r1));
        goto L7
    L309:
        r8.rCZ(r9.optInt(r1));
        goto L7
    L310:
        r8.NB(r9.optString(r1));
        goto L7
    L311:
        r8.zM(r9.optString(r1));
        goto L7
    L312:
        r8.so((float) r9.optDouble(r1));
        goto L7
    L313:
        r8.pvs(r9.optBoolean(r1));
        goto L7
    L314:
        r8.uc(r9.optInt(r1));
        goto L7
    L315:
        r8.uc(r9.optString(r1));
        goto L7
    L316:
        r8.OT(r9.optInt(r1));
        goto L7
    L317:
        r8.qh(r9.optString(r1));
        goto L7
    L318:
        r8.yiw(r9.optBoolean(r1));
        goto L7
    L319:
        r8.sUS(r9.optString(r1));
        goto L7
    L320:
        r8.qh(r9.optInt(r1));
        goto L7
    L321:
        r8.so(r9.optBoolean(r1));
        goto L7
    L322:
        r8.zM(r9.optInt(r1));
        goto L7
    L323:
        r8.sUS(r9.optDouble(r1));
        goto L7
    L324:
        r8.icD(r9.optDouble(r1));
        goto L7
    L325:
        r8.ZhG(r9.optInt(r1));
        goto L7
    L326:
        r8.bNS(r9.optInt(r1));
        goto L7
    L327:
        r8.Mxy(r9.optBoolean(r1));
        goto L7
    L328:
        r8.dyT(r9.optInt(r1));
        goto L7
    L329:
        r8.vA(r9.optInt(r1));
        goto L7
    L330:
        r8.OT(r9.optString(r1));
        goto L7
    L331:
        r8.pvs(r9.optLong(r1));
        goto L7
    L332:
        r8.Wyp(r9.optBoolean(r1));
        goto L7
    L333:
        r8.Wyp(r9.optInt(r1));
        goto L7
    L334:
        r8.icD(r9.optBoolean(r1));
        goto L7
    L335:
        r8.rCZ(r9.optString(r1));
        goto L7
    L336:
        r8.Jd(r9.optString(r1));
        goto L7
    L337:
        r8.vG((float) r9.optDouble(r1));
        goto L7
    L338:
        r8.vG(r9.optString(r1));
        goto L7
    L339:
        r8.ny(r9.optInt(r1));
        goto L7
    L340:
        r8.icD(r9.optString(r1));
        goto L7
    L341:
        r8.sUS((float) r9.optDouble(r1));
        goto L7
    L342:
        r8.Ju(r9.optString(r1));
        goto L7
    L343:
        r8.sUS(r9.optBoolean(r1));
        goto L7
    L344:
        r8.cR(r9.optBoolean(r1));
        goto L7
    L345:
        r8.Mxy(r9.optInt(r1));
        goto L7
    L346:
        r8.yiw(r9.optString(r1));
        goto L7
    L347:
        r8.dX(r9.optString(r1));
        goto L7
    L348:
        r8.bNS(r9.optString(r1));
        goto L7
    L349:
        r8.vG(r9.optBoolean(r1, false));
        goto L7
    L12:
        if (r1.equals("letterSpacing") == false) goto L279;
        r2 = 66;
        goto L279
    L16:
        if (r1.equals("marginLeft") == false) goto L279;
        r2 = 65;
        goto L279
    L20:
        if (r1.equals("borderSize") == false) goto L279;
        r2 = 64;
        goto L279
    L24:
        if (r1.equals("textFlowType") == false) goto L279;
        r2 = Utf8.REPLACEMENT_BYTE;
        goto L279
    L28:
        if (r1.equals("heightMode") == false) goto L279;
        r2 = 62;
        goto L279
    L32:
        if (r1.equals("clickTigger") == false) goto L279;
        r2 = 61;
        goto L279
    L36:
        if (r1.equals("borderRadius") == false) goto L279;
        r2 = 60;
        goto L279
    L40:
        if (r1.equals("interactType") == false) goto L279;
        r2 = 59;
        goto L279
    L44:
        if (r1.equals("interactText") == false) goto L279;
        r2 = 58;
        goto L279
    L48:
        if (r1.equals("lineFeed") == false) goto L279;
        r2 = 57;
        goto L279
    L52:
        if (r1.equals("interactPosition") == false) goto L279;
        r2 = 56;
        goto L279
    L56:
        if (r1.equals("justifyHorizontal") == false) goto L279;
        r2 = 55;
        goto L279
    L60:
        if (r1.equals("marginRight") == false) goto L279;
        r2 = 54;
        goto L279
    L64:
        if (r1.equals("isDataFixed") == false) goto L279;
        r2 = 53;
        goto L279
    L68:
        if (r1.equals("position") == false) goto L279;
        r2 = 52;
        goto L279
    L72:
        if (r1.equals("borderStyle") == false) goto L279;
        r2 = 51;
        goto L279
    L76:
        if (r1.equals("borderColor") == false) goto L279;
        r2 = 50;
        goto L279
    L80:
        if (r1.equals("paddingRight") == false) goto L279;
        r2 = 49;
        goto L279
    L84:
        if (r1.equals("interactVisibleTime") == false) goto L279;
        r2 = 48;
        goto L279
    L88:
        if (r1.equals("justifyVertical") == false) goto L279;
        r2 = 47;
        goto L279
    L92:
        if (r1.equals("fontSize") == false) goto L279;
        r2 = 46;
        goto L279
    L96:
        if (r1.equals("interactWontHide") == false) goto L279;
        r2 = 45;
        goto L279
    L100:
        if (r1.equals("allowTextFlow") == false) goto L279;
        r2 = 44;
        goto L279
    L104:
        if (r1.equals("paddingBottom") == false) goto L279;
        r2 = 43;
        goto L279
    L108:
        if (r1.equals("timingEnd") == false) goto L279;
        r2 = 42;
        goto L279
    L112:
        if (r1.equals("width") == false) goto L279;
        r2 = 41;
        goto L279
    L116:
        if (r1.equals("right") == false) goto L279;
        r2 = 40;
        goto L279
    L120:
        if (r1.equals(RemoteMessageConst.Notification.COLOR) == false) goto L279;
        r2 = 39;
        goto L279
    L124:
        if (r1.equals("align") == false) goto L279;
        r2 = 38;
        goto L279
    L128:
        if (r1.equals("paddingTop") == false) goto L279;
        r2 = 37;
        goto L279
    L132:
        if (r1.equals("loop") == false) goto L279;
        r2 = 36;
        goto L279
    L136:
        if (r1.equals("left") == false) goto L279;
        r2 = 35;
        goto L279
    L140:
        if (r1.equals(RemoteMessageConst.DATA) == false) goto L279;
        r2 = 34;
        goto L279
    L144:
        if (r1.equals("top") == false) goto L279;
        r2 = 33;
        goto L279
    L148:
        if (r1.equals("widthMode") == false) goto L279;
        r2 = 32;
        goto L279
    L152:
        if (r1.equals("useLeft") == false) goto L279;
        r2 = 31;
        goto L279
    L156:
        if (r1.equals("bgColor") == false) goto L279;
        r2 = 30;
        goto L279
    L160:
        if (r1.equals("marginBottom") == false) goto L279;
        r2 = 29;
        goto L279
    L164:
        if (r1.equals("useRight") == false) goto L279;
        r2 = 28;
        goto L279
    L168:
        if (r1.equals("textFlowDuration") == false) goto L279;
        r2 = 27;
        goto L279
    L172:
        if (r1.equals("lineHeight") == false) goto L279;
        r2 = 26;
        goto L279
    L176:
        if (r1.equals("timingStart") == false) goto L279;
        r2 = 25;
        goto L279
    L180:
        if (r1.equals("zIndex") == false) goto L279;
        r2 = 24;
        goto L279
    L184:
        if (r1.equals("fontWeight") == false) goto L279;
        r2 = 23;
        goto L279
    L188:
        if (r1.equals("useTop") == false) goto L279;
        r2 = 22;
        goto L279
    L192:
        if (r1.equals("interactHiddenTime") == false) goto L279;
        r2 = 21;
        goto L279
    L196:
        if (r1.equals("tagMaxCount") == false) goto L279;
        r2 = 20;
        goto L279
    L200:
        if (r1.equals(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION) == false) goto L279;
        r2 = 19;
        goto L279
    L204:
        if (r1.equals("triggerSlideMinDistance") == false) goto L279;
        r2 = 18;
        goto L279
    L208:
        if (r1.equals("useBottom") == false) goto L279;
        r2 = 17;
        goto L279
    L212:
        if (r1.equals("marginTop") == false) goto L279;
        r2 = 16;
        goto L279
    L216:
        if (r1.equals("interactValidate") == false) goto L279;
        r2 = 15;
        goto L279
    L220:
        if (r1.equals("alignItems") == false) goto L279;
        r2 = 14;
        goto L279
    L224:
        if (r1.equals("textAlign") == false) goto L279;
        r2 = 13;
        goto L279
    L228:
        if (r1.equals("height") == false) goto L279;
        r2 = 12;
        goto L279
    L232:
        if (r1.equals("fontFamily") == false) goto L279;
        r2 = 11;
        goto L279
    L236:
        if (r1.equals("bottom") == false) goto L279;
        r2 = 10;
        goto L279
    L240:
        if (r1.equals("adType") == false) goto L279;
        r2 = 9;
        goto L279
    L244:
        if (r1.equals("paddingLeft") == false) goto L279;
        r2 = 8;
        goto L279
    L248:
        if (r1.equals("interactBgColor") == false) goto L279;
        r2 = 7;
        goto L279
    L252:
        if (r1.equals("lineLimit") == false) goto L279;
        r2 = 6;
        goto L279
    L256:
        if (r1.equals("openPlayableLandingPage") == false) goto L279;
        r2 = 5;
        goto L279
    L260:
        if (r1.equals("lineCount") == false) goto L279;
        r2 = 4;
        goto L279
    L264:
        if (r1.equals("bgImgUrl") == false) goto L279;
        r2 = 3;
        goto L279
    L268:
        if (r1.equals("triggerSlideDirection") == false) goto L279;
        r2 = 2;
        goto L279
    L272:
        if (r1.equals("clickArea") == false) goto L279;
        r2 = 1;
        goto L279
    L276:
        if (r1.equals("isShowBgControl") == false) goto L279;
        r2 = 0;
        goto L279
    L491:
        return;
    L490:
        return;
    }

    public List<pvs> ABo() {
        return this.UYh;
    }

    public int AEt() {
        return this.wr;
    }

    public boolean Ayu() {
        return this.neB;
    }

    public double BSi() {
        return this.SE;
    }

    public boolean BiC() {
        return this.AEt;
    }

    public boolean Ca() {
        return this.thO;
    }

    public int CjQ() {
        return this.jhZ;
    }

    public String CvL() {
        return this.rCZ;
    }

    public void CvL(int r1) {
        this.wr = r1;
    }

    public boolean Cwg() {
        return this.cnN;
    }

    public boolean EFw() {
        return this.xa;
    }

    public String FFl() {
        return this.elv;
    }

    public int FN() {
        return this.MA;
    }

    public int GcG() {
        return this.wjr;
    }

    public String Gp() {
        return this.OT;
    }

    public void Gp(int r1) {
        this.MA = r1;
    }

    public JSONObject HWd() {
        return this.rW;
    }

    public float IP() {
        return this.sUS;
    }

    public void IP(int r1) {
        this.yWX = r1;
    }

    public void IP(String r1) {
        this.gA = r1;
    }

    public void IP(boolean r1) {
        this.RKd = r1;
    }

    public int Irm() {
        return this.FN;
    }

    public int Jd() {
        return this.Lxj;
    }

    public void Jd(double r1) {
        this.Gp = r1;
    }

    public void Jd(float r1) {
        this.Jd = r1;
    }

    public void Jd(int r1) {
        this.VVr = r1;
    }

    public void Jd(String r1) {
        this.bNS = r1;
    }

    public void Jd(JSONObject r1) {
        this.Mnp = r1;
    }

    public void Jd(boolean r1) {
        this.sP = r1;
    }

    public void Ju(int r1) {
        this.jhZ = r1;
    }

    public void Ju(String r1) {
        this.ZhG = r1;
    }

    public void Ju(boolean r1) {
        this.qVe = r1;
    }

    public boolean Ju() {
        return this.NB;
    }

    public boolean LEC() {
        return this.mRq;
    }

    public String LHy() {
        return this.mo;
    }

    public int Lxj() {
        return this.pR;
    }

    public void MA() {
        pvs(this, this.Mnp);
    }

    public int MY() {
        return this.Ye;
    }

    public String Mnp() {
        return this.BiC;
    }

    public int Mxy() {
        return this.RGX;
    }

    public void Mxy(float r1) {
        this.Wyp = r1;
    }

    public void Mxy(int r1) {
        this.gSd = r1;
    }

    public void Mxy(String r1) {
        this.uc = r1;
    }

    public void Mxy(boolean r1) {
        this.joF = r1;
    }

    public int NB() {
        return this.VVr;
    }

    public void NB(double r1) {
        this.ae = r1;
    }

    public void NB(float r1) {
        this.sUS = r1;
    }

    public void NB(int r1) {
        this.Tdd = r1;
    }

    public void NB(String r1) {
        this.mnm = r1;
    }

    public void NB(JSONObject r1) {
        this.Oa = r1;
    }

    public void NB(boolean r1) {
        this.sq = r1;
    }

    public String OT() {
        return this.mnm;
    }

    public void OT(int r1) {
        this.Ye = r1;
    }

    public void OT(String r1) {
        this.elv = r1;
    }

    public int Oa() {
        return this.FFl;
    }

    public String OhP() {
        return this.Pj;
    }

    public boolean OyE() {
        return this.sq;
    }

    public int Pj() {
        return this.CvL;
    }

    public void Pj(int r1) {
        this.wjr = r1;
    }

    public int RGX() {
        return this.yhq;
    }

    public int RKd() {
        List<pvs> r0 = this.UYh;
        if (r0 == null) goto L13;
        Iterator<pvs> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L21;
        pvs r2 = r1.next();
        if ("translate".equals(r2.Mxy()) == false) goto L6;
        if (r2.yiw() >= 0) goto L6;
        return -r2.yiw();
    L21:
        return 0;
    L13:
        return 0;
    }

    public boolean SE() {
        return this.sP;
    }

    public int SJ() {
        return this.rcB;
    }

    public int Tdd() {
        return this.Irm;
    }

    public String UYh() {
        return this.tQ;
    }

    public boolean VVr() {
        return this.sR;
    }

    public int Wby() {
        return this.HWd;
    }

    public String Wyp() {
        return this.Je;
    }

    public void Wyp(int r1) {
        this.qD = r1;
    }

    public void Wyp(String r1) {
        this.rCZ = r1;
    }

    public void Wyp(boolean r1) {
        this.thO = r1;
    }

    public int Ye() {
        return this.Cwg;
    }

    public String ZhG() {
        return this.cR;
    }

    public void ZhG(int r1) {
        this.Wby = r1;
    }

    public void ZhG(String r1) {
        this.BiC = r1;
    }

    public String Zm() {
        return this.qd;
    }

    public int ZsW() {
        return this.OhP;
    }

    public String ae() {
        return this.ny;
    }

    public void ae(int r1) {
        this.rcB = r1;
    }

    public float bNS() {
        return this.yiw;
    }

    public void bNS(int r1) {
        this.ea = r1;
    }

    public void bNS(String r1) {
        this.jlb = r1;
    }

    public void bNS(boolean r1) {
        this.EFw = r1;
    }

    public boolean cGU() {
        return this.joF;
    }

    public float cR() {
        return this.Wyp;
    }

    public void cR(int r1) {
        this.cGU = r1;
    }

    public void cR(String r1) {
        this.cRf = r1;
    }

    public void cR(boolean r1) {
        this.mRq = r1;
    }

    public double cRf() {
        return this.Gp;
    }

    public void cRf(int r1) {
        this.pR = r1;
    }

    public int cnN() {
        return this.yWX;
    }

    public String dX() {
        return this.zM;
    }

    public void dX(int r1) {
        this.LHy = r1;
    }

    public void dX(String r1) {
        this.zn = r1;
    }

    public int dx() {
        return this.dX;
    }

    public void dx(int r1) {
        this.yhq = r1;
    }

    public String dyT() {
        return this.SLG;
    }

    public void dyT(int r1) {
        this.MY = r1;
    }

    public void dyT(String r1) {
        this.mo = r1;
    }

    public int ea() {
        return this.od;
    }

    public int elv() {
        return this.Ca;
    }

    public String gA() {
        return this.ZhG;
    }

    public void gA(int r1) {
        this.Irm = r1;
    }

    public String gSd() {
        return this.gA;
    }

    public int icD() {
        return this.GcG;
    }

    public void icD(double r1) {
        this.qh = r1;
    }

    public void icD(float r1) {
        this.icD = r1;
    }

    public void icD(int r1) {
        this.nS = r1;
    }

    public void icD(String r1) {
        this.Ju = r1;
    }

    public void icD(JSONObject r1) {
        this.rW = r1;
    }

    public void icD(boolean r1) {
        this.NB = r1;
    }

    public boolean ig() {
        return this.RKd;
    }

    public String jhZ() {
        return this.cRf;
    }

    public void jlb(int r1) {
        this.FFl = r1;
    }

    public boolean jlb() {
        return this.dyT;
    }

    public int joF() {
        return this.ea;
    }

    public float kj() {
        return this.icD;
    }

    public void kj(int r1) {
        this.OhP = r1;
    }

    public void kj(String r1) {
        this.ny = r1;
    }

    public void kj(boolean r1) {
        this.xa = r1;
    }

    public boolean mRq() {
        return this.qVe;
    }

    public float mnm() {
        return this.so;
    }

    public void mnm(int r1) {
        this.CjQ = r1;
    }

    public void mnm(String r1) {
        this.dx = r1;
    }

    public void mnm(boolean r1) {
        this.sR = r1;
    }

    public String mo() {
        return this.zn;
    }

    public boolean nS() {
        return this.EFw;
    }

    public boolean neB() {
        return this.OyE;
    }

    public String ny() {
        return this.vA;
    }

    public void ny(int r1) {
        this.Ayu = r1;
    }

    public void ny(String r1) {
        this.LEC = r1;
    }

    public String od() {
        return this.dx;
    }

    public String pR() {
        return this.LEC;
    }

    public void pvs(double r1) {
        this.SJ = r1;
    }

    public void pvs(float r1) {
        this.pvs = r1;
    }

    public void pvs(int r1) {
        this.GcG = r1;
    }

    public void pvs(long r1) {
        this.eOd = r1;
    }

    public void pvs(String r1) {
        this.Je = r1;
    }

    public void pvs(List<pvs> r1) {
        this.UYh = r1;
    }

    public void pvs(boolean r1) {
        this.tCd = r1;
    }

    public boolean pvs() {
        return this.tCd;
    }

    public String qD() {
        return this.jlb;
    }

    public String qVe() {
        return this.ABo;
    }

    public int qd() {
        return this.CjQ;
    }

    public float qh() {
        return this.pvs;
    }

    public void qh(int r1) {
        this.od = r1;
    }

    public void qh(String r1) {
        this.OT = r1;
    }

    public void qh(boolean r1) {
        this.neB = r1;
    }

    public String rCZ() {
        return this.bNS;
    }

    public void rCZ(int r1) {
        this.HWd = r1;
    }

    public void rCZ(String r1) {
        this.tQ = r1;
    }

    public String rW() {
        return this.BSi;
    }

    public int rcB() {
        return this.Ayu;
    }

    public double sP() {
        return this.ae;
    }

    public void sP(int r1) {
        this.FN = r1;
    }

    public int sR() {
        return this.LHy;
    }

    public JSONObject sUS() {
        return this.Oa;
    }

    public void sUS(double r1) {
        this.SE = r1;
    }

    public void sUS(float r1) {
        this.yiw = r1;
    }

    public void sUS(int r1) {
        this.RGX = r1;
    }

    public void sUS(String r1) {
        this.vA = r1;
    }

    public void sUS(boolean r1) {
        this.ZsW = r1;
    }

    public double so() {
        return this.SJ;
    }

    public void so(float r1) {
        this.Mxy = r1;
    }

    public void so(int r1) {
        this.CvL = r1;
    }

    public void so(String r1) {
        this.zM = r1;
    }

    public void so(boolean r1) {
        this.OyE = r1;
    }

    public int sq() {
        return this.qD;
    }

    public int tCd() {
        return this.Zm;
    }

    public int tQ() {
        return this.cGU;
    }

    public boolean thO() {
        return this.ZsW;
    }

    public double uc() {
        return this.kj;
    }

    public void uc(int r1) {
        this.Zm = r1;
    }

    public void uc(String r1) {
        this.qd = r1;
    }

    public float vA() {
        return this.Mxy;
    }

    public void vA(int r1) {
        this.Cwg = r1;
    }

    public void vA(String r1) {
        this.Pj = r1;
    }

    public void vA(boolean r1) {
        this.AEt = r1;
    }

    public int vG() {
        return this.nS;
    }

    public void vG(double r1) {
        this.kj = r1;
    }

    public void vG(float r1) {
        this.vG = r1;
    }

    public void vG(int r1) {
        this.Lxj = r1;
    }

    public void vG(String r1) {
        this.IP = r1;
    }

    public void vG(JSONObject r1) {
        this.ig = r1;
    }

    public void vG(boolean r1) {
        this.dyT = r1;
    }

    public int wjr() {
        return this.MY;
    }

    public void wr() {
        pvs(this, this.ig);
    }

    public JSONObject xa() {
        return this.Mnp;
    }

    public int yWX() {
        return this.gSd;
    }

    public int yhq() {
        return this.Wby;
    }

    public int yiw() {
        return this.Tdd;
    }

    public void yiw(float r1) {
        this.so = r1;
    }

    public void yiw(int r1) {
        this.dX = r1;
    }

    public void yiw(String r1) {
        this.cR = r1;
    }

    public void yiw(boolean r1) {
        this.cnN = r1;
    }

    public double zM() {
        return this.qh;
    }

    public void zM(int r1) {
        this.Ca = r1;
    }

    public void zM(String r1) {
        this.BSi = r1;
    }

    public long zn() {
        return this.eOd;
    }
}
