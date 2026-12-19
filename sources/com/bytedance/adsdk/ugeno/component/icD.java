package com.bytedance.adsdk.ugeno.component;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.core.IP;
import com.bytedance.adsdk.ugeno.core.Ju;
import com.bytedance.adsdk.ugeno.core.Mxy;
import com.bytedance.adsdk.ugeno.core.icD.NB;
import com.bytedance.adsdk.ugeno.core.icD.vG;
import com.bytedance.adsdk.ugeno.core.kj;
import com.bytedance.adsdk.ugeno.core.mnm;
import com.bytedance.adsdk.ugeno.core.qh;
import com.bytedance.adsdk.ugeno.core.sUS;
import com.bytedance.adsdk.ugeno.core.so;
import com.bytedance.adsdk.ugeno.core.yiw;
import com.bytedance.adsdk.ugeno.icD.Jd;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class icD<T extends View> implements Ju.icD, Ju.pvs, com.bytedance.adsdk.ugeno.icD {
    private JSONObject Ayu;
    private com.bytedance.adsdk.ugeno.core.pvs BSi;
    private boolean Ca;
    private com.bytedance.adsdk.ugeno.icD.pvs.C0200pvs CjQ;
    protected boolean CvL;
    private boolean Cwg;
    protected int Gp;
    private boolean HWd;
    protected float IP;
    protected JSONObject Jd;
    protected float Ju;
    protected Mxy Mxy;
    protected T NB;
    protected float OT;
    protected boolean OhP;
    private com.bytedance.adsdk.ugeno.core.icD.icD OyE;
    protected float Pj;
    protected Ju SE;
    private float Wby;
    protected String Wyp;
    private boolean Ye;
    protected boolean ZhG;
    private boolean Zm;
    private boolean ZsW;
    protected String ae;
    protected float bNS;
    private boolean cGU;
    protected float cR;
    protected float cRf;
    private NB cnN;
    protected boolean dX;
    protected float dx;
    protected boolean dyT;
    private String ea;
    private boolean elv;
    protected float gA;
    protected int gSd;
    protected Context icD;
    protected yiw jhZ;
    protected float jlb;
    private com.bytedance.adsdk.ugeno.core.icD.pvs joF;
    protected float kj;
    protected float mnm;
    private mnm neB;
    protected float ny;
    protected float od;
    private GradientDrawable pvs;
    protected int qD;
    private String qd;
    protected String qh;
    protected float rCZ;
    private boolean rW;
    protected float sP;
    protected pvs<ViewGroup> sUS;
    protected sUS.pvs so;
    protected Map<Integer, qh> sq;
    private float tCd;
    private boolean tQ;
    private so thO;
    protected float uc;
    protected float vA;
    protected JSONObject vG;
    protected IP yWX;
    protected pvs<ViewGroup> yiw;
    protected float zM;

    public icD(Context r2) {
        this(r2, null);
    }

    public icD(Context r2, pvs<ViewGroup> r3) {
        this.kj = -2.0f;
        this.Ju = -2.0f;
        this.OhP = true;
        this.Ye = true;
        this.tCd = 1.0f;
        this.Wby = 12.0f;
        this.icD = r2;
        this.sUS = r3;
        this.sq = new HashMap();
        this.pvs = new GradientDrawable();
        this.NB = (T) vG();
    }

    static /* synthetic */ boolean Jd(icD r0) {
        return r0.rW;
    }

    private void pvs() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.Wyp);
        r0.append(":");
        r0.append(this.qh);
        r0.append(":");
        if (pvs(1) == false) goto L9;
        r0.append("1:");
        qh r1 = this.sq.get(1);
        if (r1 != null) goto L7;
    L11:
        this.NB.setContentDescription(r0);
        return;
    L7:
        if (r1.vG() == null) goto L11;
        String r2 = r1.vG().optString("type");
    L10:
        r0.append(r2);
        goto L11
    L9:
        r2 = "0";
        goto L10
    }

    private void so() {
        if (TextUtils.isEmpty(this.ae) == false) goto L16;
        this.pvs.setShape(0);
        if (this.ZsW == false) goto L12;
        com.bytedance.adsdk.ugeno.icD.pvs.C0200pvs r0 = this.CjQ;
        if (r0 == null) goto L13;
        this.pvs.setOrientation(r0.pvs);
        if (Build.VERSION.SDK_INT < 29) goto L11;
        GradientDrawable r1 = this.pvs;
        com.bytedance.adsdk.ugeno.icD.pvs.C0200pvs r2 = this.CjQ;
        a.a(r1, r2.icD, r2.vG);
        goto L13
    L11:
        this.pvs.setColors(this.CjQ.icD);
    L13:
        this.pvs.setCornerRadius(this.gA);
        this.pvs.setStroke((int) this.sP, this.gSd);
        this.NB.setBackground(this.pvs);
        return;
    L12:
        this.pvs.setColor(this.Gp);
        goto L13
    L16:
        if (this.ae.startsWith("local://") == false) goto L23;
        String r3 = this.ae.replace("local://", "");
        BitmapFactory.Options r4 = new BitmapFactory.Options();     // Catch: Throwable -> L20
        r4.inPreferredConfig = Bitmap.Config.RGB_565;     // Catch: Throwable -> L20
        r4.inPurgeable = true;     // Catch: Throwable -> L20
        r4.inInputShareable = true;     // Catch: Throwable -> L20
        Bitmap r5 = BitmapFactory.decodeStream(this.icD.getResources().openRawResource(Jd.icD(this.icD, r3)), null, r4);     // Catch: Throwable -> L20
        BitmapDrawable r6 = new BitmapDrawable(this.icD.getResources(), r5);     // Catch: Throwable -> L20
        this.NB.setBackground(r6);     // Catch: Throwable -> L20
        return;
    L24:
        return;
    }

    static /* synthetic */ boolean vG(icD r0) {
        return r0.Ye;
    }

    public String IP() {
        return this.qh;
    }

    @Override // com.bytedance.adsdk.ugeno.icD
    public void Jd() {
        if (this.neB != null) goto L5;
        return;
    L5:
        if (this.cGU == true) goto L9;
        this.cGU = true;
        return;
    }

    public void Jd(String r1) {
        this.qh = r1;
    }

    public String Ju() {
        return this.Wyp;
    }

    public T Mxy() {
        return this.NB;
    }

    @Override // com.bytedance.adsdk.ugeno.icD
    public void NB() {
        if (this.neB != null) goto L5;
        return;
    L5:
        if (this.Zm == true) goto L9;
        this.Zm = true;
        return;
    }

    public JSONObject Wyp() {
        return this.Jd;
    }

    public int bNS() {
        return (int) this.kj;
    }

    public icD icD(icD r2) {
        if (r2.kj() != null) goto L8;
        if ((r2 instanceof pvs) == false) goto L8;
        return r2;
    L8:
        return icD(r2.kj());
    }

    public icD<T> icD(String r1) {
        return pvs(r1);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void icD() {
        so();
        this.NB.setAlpha(this.tCd);
        if (this.ZhG == false) goto L5;
        float r0 = this.uc;
    L7:
        if (this.dyT == false) goto L9;
        float r1 = this.rCZ;
    L11:
        if (this.dX == false) goto L13;
        float r2 = this.OT;
    L15:
        if (this.CvL == false) goto L17;
        float r3 = this.ny;
    L18:
        this.NB.setPadding((int) r0, (int) r2, (int) r1, (int) r3);
        this.NB.setVisibility(this.qD);
        sUS.pvs r4 = this.so;
        if (r4 == null) goto L25;
        if (TextUtils.isEmpty(r4.icD()) == false) goto L25;
        T r5 = this.NB;
        View.OnClickListener r6 = new AnonymousClass1(this);
    L23:
        r5.setOnClickListener(r6);
    L29:
        final vG r7 = null;
        if (this.SE != null) goto L32;
    L37:
        final com.bytedance.adsdk.ugeno.core.icD.Jd r8 = null;
    L39:
        if (this.SE == null) goto L46;
        if (pvs(1) == false) goto L46;
        if (this.rW == false) goto L46;
        r7 = new vG(this.icD, this.sq.get(1));
    L46:
        if (this.SE == null) goto L51;
        if (pvs(3) == false) goto L51;
        this.joF = new com.bytedance.adsdk.ugeno.core.icD.pvs(this.icD);
        new AnonymousClass3(this);
    L51:
        if (this.SE == null) goto L56;
        if (pvs(9) == false) goto L56;
        NB r9 = new NB(this.icD, this.sq.get(9), this);
        this.cnN = r9;
        r9.pvs(this.SE);
    L56:
        if (pvs(10) == false) goto L58;
        com.bytedance.adsdk.ugeno.core.icD.icD r10 = new com.bytedance.adsdk.ugeno.core.icD.icD(this.icD, this.sq.get(10), this);
        this.OyE = r10;
        r10.pvs(this.SE);
    L58:
        this.NB.setOnTouchListener(new AnonymousClass4(this, r7, r8));
        pvs();
        return;
    L32:
        if (pvs(4) == false) goto L37;
        if (pvs(1) == false) goto L36;
        this.Cwg = true;
        r8 = new com.bytedance.adsdk.ugeno.core.icD.Jd(this.icD, this.sq.get(4), this.sq.get(1), this.Cwg);
        goto L39
    L36:
        r8 = new com.bytedance.adsdk.ugeno.core.icD.Jd(this.icD, this.sq.get(4), this.Cwg);
    L25:
        if (pvs(1) == false) goto L29;
        if (this.rW == true) goto L29;
        r5 = this.NB;
        r6 = new AnonymousClass2(this);
        goto L23
    L17:
        r3 = this.zM;
        goto L18
    L13:
        r2 = this.zM;
        goto L15
    L9:
        r1 = this.zM;
        goto L11
    L5:
        r0 = this.zM;
        goto L7
    }

    public void icD(int r2) {
        this.NB.setVisibility(r2);
    }

    @Override // com.bytedance.adsdk.ugeno.icD
    public void icD(int r1, int r2, int r3, int r4) {
        so r5 = this.thO;
        if (r5 == null) goto L6;
        r5.pvs(r1, r2);
        return;
    }

    protected void icD(String r4, String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        if (this.sq == null) goto L29;
        int r6 = kj.pvs(r4).pvs();     // Catch: JSONException -> L24
        qh r0 = new qh();     // Catch: JSONException -> L24
        r0.pvs(r6);     // Catch: JSONException -> L24
        r0.pvs(this);     // Catch: JSONException -> L24
        JSONObject r1 = new JSONObject(r5);     // Catch: JSONException -> L24
        if (r6 != 3) goto L14;
        String r7 = r1.optString("shakeAmplitude");     // Catch: JSONException -> L24
        this.Wby = Float.parseFloat(com.bytedance.adsdk.ugeno.pvs.vG.pvs(r7, this.Jd));     // Catch: NumberFormatException -> L12 JSONException -> L24
    L13:
        this.Wby = 12.0f;     // Catch: JSONException -> L24
    L14:
        Ju r8 = this.SE;     // Catch: JSONException -> L24
        if ((r8 instanceof com.bytedance.adsdk.ugeno.core.pvs.pvs) == true) goto L19;
        pvs(r6, r1, r0);     // Catch: JSONException -> L24
        return;
    L19:
        if (((com.bytedance.adsdk.ugeno.core.pvs.pvs) r8).pvs() == true) goto L22;
        pvs(r6, r1, r0);     // Catch: JSONException -> L24
        return;
    L22:
        r0.pvs(r1);     // Catch: JSONException -> L24
        this.sq.put(Integer.valueOf(r6), r0);     // Catch: JSONException -> L24
        return;
    L30:
        return;
    }

    public void icD(JSONObject r1) {
        this.vG = r1;
    }

    public pvs kj() {
        return this.sUS;
    }

    public int mnm() {
        return (int) this.Ju;
    }

    protected icD<T> pvs(String r2) {
        if (TextUtils.isEmpty(this.Wyp) == false) goto L5;
        return null;
    L5:
        if (TextUtils.equals(this.Wyp, r2) == false) goto L9;
        return this;
    L9:
        return null;
    }

    @Override // com.bytedance.adsdk.ugeno.icD
    public void pvs(int r1, int r2, int r3, int r4) {
        if (this.neB != null) goto L5;
        return;
    L5:
        if (this.HWd == true) goto L9;
        this.HWd = true;
        return;
    }

    @Deprecated
    protected void pvs(int r3, JSONObject r4, qh r5) {
        JSONObject r0 = r4.optJSONObject("success");
        if (r0 == null) goto L5;
        qh r1 = new qh();
        r1.pvs(r0);
        r1.pvs(this);
        r5.pvs(r1);
    L5:
        JSONObject r2 = r4.optJSONObject("fail");
        if (r2 == null) goto L8;
        qh r6 = new qh();
        r6.pvs(r2);
        r6.pvs(this);
        r5.icD(r6);
    L8:
        r5.pvs(r4);
        this.sq.put(Integer.valueOf(r3), r5);
    }

    @Override // com.bytedance.adsdk.ugeno.icD
    public void pvs(Canvas r2, IAnimation r3) {
        so r0 = this.thO;
        if (r0 == null) goto L6;
        r0.pvs(r2, r3);
        return;
    }

    public void pvs(ViewGroup.LayoutParams r2) {
        T r0 = this.NB;
        if (r0 == null) goto L6;
        r0.setLayoutParams(r2);
        return;
    }

    public void pvs(pvs r1) {
        this.sUS = r1;
    }

    public void pvs(IP r1) {
        this.yWX = r1;
    }

    public void pvs(Ju r1) {
        this.SE = r1;
    }

    public void pvs(Mxy r1) {
        this.Mxy = r1;
    }

    public void pvs(mnm r1) {
        this.neB = r1;
    }

    @Override // com.bytedance.adsdk.ugeno.core.Ju.icD
    public void pvs(qh r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.vG() != null) goto L7;
        return;
    L7:
        if (TextUtils.equals(r3.vG().optString("type"), "onDismiss") == false) goto L17;
        String r4 = r3.vG().optString("nodeId");
        icD(8);
        this.yiw = (pvs) icD(this);
        if (TextUtils.isEmpty(r4) == true) goto L18;
        pvs<ViewGroup> r1 = this.yiw;
        if (r1 == null) goto L19;
        icD<T> r5 = r1.icD(r4);
        if (r5 == null) goto L20;
        r5.icD(8);
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    }

    public void pvs(sUS.pvs r1) {
        this.so = r1;
    }

    public void pvs(yiw r1) {
        this.jhZ = r1;
    }

    public void pvs(String r10, String r11) {
        if (TextUtils.isEmpty(r10) == false) goto L5;
        return;
    L5:
        r10.hashCode();
        byte r0 = -1;
        switch(r10.hashCode()) {
            case -1964681502: goto L181;
            case -1501175880: goto L177;
            case -1351184668: goto L173;
            case -1337252761: goto L169;
            case -1337126126: goto L165;
            case -1336288090: goto L161;
            case -1332194002: goto L157;
            case -1267206133: goto L153;
            case -1221029593: goto L149;
            case -1081309778: goto L145;
            case -1055029545: goto L141;
            case -1044792121: goto L137;
            case -1013407967: goto L133;
            case -933876756: goto L129;
            case -806339567: goto L125;
            case -681357156: goto L121;
            case -289173127: goto L117;
            case -179345264: goto L113;
            case 3355: goto L109;
            case 3176990: goto L105;
            case 3373707: goto L101;
            case 90130308: goto L97;
            case 94750088: goto L93;
            case 105871684: goto L89;
            case 108285963: goto L85;
            case 113126854: goto L81;
            case 202355100: goto L77;
            case 320386138: goto L73;
            case 713848971: goto L69;
            case 722830999: goto L65;
            case 741115130: goto L61;
            case 843948038: goto L57;
            case 975087886: goto L53;
            case 1087723621: goto L49;
            case 1151851515: goto L45;
            case 1158381436: goto L41;
            case 1259700532: goto L37;
            case 1349188574: goto L33;
            case 1490730380: goto L29;
            case 1685004456: goto L25;
            case 1691835405: goto L21;
            case 1941332754: goto L17;
            case 1970934485: goto L13;
            case 1997542747: goto L9;
            default: goto L185;
        };
    L9:
        if (r10.equals("availability") == false) goto L185;
        r0 = 43;
        goto L185
    L13:
        if (r10.equals("marginLeft") == false) goto L185;
        r0 = 42;
        goto L185
    L17:
        if (r10.equals(RemoteMessageConst.Notification.VISIBILITY) == false) goto L185;
        r0 = 41;
        goto L185
    L21:
        if (r10.equals("borderRightBottomRadius") == false) goto L185;
        r0 = 40;
        goto L185
    L25:
        if (r10.equals("onLongTap") == false) goto L185;
        r0 = 39;
        goto L185
    L29:
        if (r10.equals("onScroll") == false) goto L185;
        r0 = 38;
        goto L185
    L33:
        if (r10.equals("borderRadius") == false) goto L185;
        r0 = 37;
        goto L185
    L37:
        if (r10.equals("borderLeftTopRadius") == false) goto L185;
        r0 = 36;
        goto L185
    L41:
        if (r10.equals("onPullToRefresh") == false) goto L185;
        r0 = 35;
        goto L185
    L45:
        if (r10.equals("animatorSet") == false) goto L185;
        r0 = 34;
        goto L185
    L49:
        if (r10.equals("onAnimation") == false) goto L185;
        r0 = 33;
        goto L185
    L53:
        if (r10.equals("marginRight") == false) goto L185;
        r0 = 32;
        goto L185
    L57:
        if (r10.equals("onExposure") == false) goto L185;
        r0 = 31;
        goto L185
    L61:
        if (r10.equals("borderWidth") == false) goto L185;
        r0 = 30;
        goto L185
    L65:
        if (r10.equals("borderColor") == false) goto L185;
        r0 = 29;
        goto L185
    L69:
        if (r10.equals("paddingRight") == false) goto L185;
        r0 = 28;
        goto L185
    L73:
        if (r10.equals("onLoadMore") == false) goto L185;
        r0 = 27;
        goto L185
    L77:
        if (r10.equals("paddingBottom") == false) goto L185;
        r0 = 26;
        goto L185
    L81:
        if (r10.equals("width") == false) goto L185;
        r0 = 25;
        goto L185
    L85:
        if (r10.equals("ratio") == false) goto L185;
        r0 = 24;
        goto L185
    L89:
        if (r10.equals("onTap") == false) goto L185;
        r0 = 23;
        goto L185
    L93:
        if (r10.equals("click") == false) goto L185;
        r0 = 22;
        goto L185
    L97:
        if (r10.equals("paddingTop") == false) goto L185;
        r0 = 21;
        goto L185
    L101:
        if (r10.equals("name") == false) goto L185;
        r0 = 20;
        goto L185
    L105:
        if (r10.equals("i18n") == false) goto L185;
        r0 = 19;
        goto L185
    L109:
        if (r10.equals("id") == false) goto L185;
        r0 = 18;
        goto L185
    L113:
        if (r10.equals("borderLeftBottomRadius") == false) goto L185;
        r0 = 17;
        goto L185
    L117:
        if (r10.equals("marginBottom") == false) goto L185;
        r0 = 16;
        goto L185
    L121:
        if (r10.equals("triggerFunc") == false) goto L185;
        r0 = 15;
        goto L185
    L125:
        if (r10.equals("padding") == false) goto L185;
        r0 = 14;
        goto L185
    L129:
        if (r10.equals("backgroundDrawable") == false) goto L185;
        r0 = 13;
        goto L185
    L133:
        if (r10.equals("onDown") == false) goto L185;
        r0 = 12;
        goto L185
    L137:
        if (r10.equals("marginTop") == false) goto L185;
        r0 = 11;
        goto L185
    L141:
        if (r10.equals("borderRightTopRadius") == false) goto L185;
        r0 = 10;
        goto L185
    L145:
        if (r10.equals("margin") == false) goto L185;
        r0 = 9;
        goto L185
    L149:
        if (r10.equals("height") == false) goto L185;
        r0 = 8;
        goto L185
    L153:
        if (r10.equals("opacity") == false) goto L185;
        r0 = 7;
        goto L185
    L157:
        if (r10.equals("background") == false) goto L185;
        r0 = 6;
        goto L185
    L161:
        if (r10.equals("onTimer") == false) goto L185;
        r0 = 5;
        goto L185
    L165:
        if (r10.equals("onSlide") == false) goto L185;
        r0 = 4;
        goto L185
    L169:
        if (r10.equals("onShake") == false) goto L185;
        r0 = 3;
        goto L185
    L173:
        if (r10.equals("onDelay") == false) goto L185;
        r0 = 2;
        goto L185
    L177:
        if (r10.equals("paddingLeft") == false) goto L185;
        r0 = 1;
        goto L185
    L181:
        if (r10.equals("clickable") == false) goto L185;
        r0 = 0;
    L185:
        switch(r0) {
            case 0: goto L279;
            case 1: goto L277;
            case 2: goto L275;
            case 3: goto L275;
            case 4: goto L275;
            case 5: goto L275;
            case 6: goto L270;
            case 7: goto L267;
            case 8: goto L259;
            case 9: goto L256;
            case 10: goto L254;
            case 11: goto L252;
            case 12: goto L275;
            case 13: goto L250;
            case 14: goto L248;
            case 15: goto L246;
            case 16: goto L244;
            case 17: goto L242;
            case 18: goto L240;
            case 19: goto L238;
            case 20: goto L236;
            case 21: goto L234;
            case 22: goto L232;
            case 23: goto L275;
            case 24: goto L230;
            case 25: goto L222;
            case 26: goto L219;
            case 27: goto L275;
            case 28: goto L217;
            case 29: goto L215;
            case 30: goto L213;
            case 31: goto L275;
            case 32: goto L211;
            case 33: goto L275;
            case 34: goto L209;
            case 35: goto L275;
            case 36: goto L207;
            case 37: goto L205;
            case 38: goto L275;
            case 39: goto L275;
            case 40: goto L203;
            case 41: goto L192;
            case 42: goto L189;
            case 43: goto L187;
            default: goto L282;
        };
    L187:
        this.OhP = !TextUtils.equals(r11, "unavailable");
        return;
    L189:
        this.bNS = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        return;
    L203:
        this.cRf = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        return;
    L205:
        this.gA = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        return;
    L207:
        this.jlb = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        return;
    L209:
        this.BSi = com.bytedance.adsdk.ugeno.core.pvs.pvs(r11, this);
        return;
    L211:
        this.mnm = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        return;
    L213:
        this.sP = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        return;
    L215:
        this.gSd = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r11);
        return;
    L217:
        this.rCZ = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        this.dyT = true;
        return;
    L219:
        this.ny = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        this.CvL = true;
        return;
    L230:
        this.od = com.bytedance.adsdk.ugeno.icD.vG.pvs(r11, 0.0f);
        return;
    L232:
        this.ea = r11;
        return;
    L234:
        this.OT = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        this.dX = true;
        return;
    L236:
        this.qh = r11;
        return;
    L238:
        this.Ayu = com.bytedance.adsdk.ugeno.icD.icD.pvs(r11, null);
        return;
    L240:
        this.Wyp = r11;
        return;
    L242:
        this.dx = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        return;
    L244:
        this.cR = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        return;
    L246:
        this.qd = r11;
        return;
    L248:
        this.zM = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        return;
    L250:
        this.ae = r11;
        return;
    L252:
        this.vA = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        return;
    L254:
        this.Pj = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        return;
    L256:
        this.IP = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        return;
    L267:
        this.tCd = com.bytedance.adsdk.ugeno.icD.vG.pvs(r11, 1.0f);
        return;
    L275:
        icD(r10, r11);
        return;
    L277:
        this.uc = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        this.ZhG = true;
        return;
    L279:
        this.Ye = com.bytedance.adsdk.ugeno.icD.vG.pvs(r11, true);
        return;
    L282:
        return;
    L192:
        if (TextUtils.equals("visible", r11) == false) goto L196;
        this.qD = 0;
        return;
    L196:
        if (TextUtils.equals("invisible", r11) == false) goto L200;
        this.qD = 4;
        return;
    L200:
        if (TextUtils.equals("gone", r11) == false) goto L281;
        this.qD = 8;
        return;
    L281:
        return;
    L222:
        if (TextUtils.equals(r11, "match_parent") == false) goto L225;
        this.kj = -1.0f;
    L228:
        this.tQ = true;
        return;
    L225:
        if (TextUtils.equals(r11, "wrap_content") == false) goto L227;
        this.kj = -2.0f;
        goto L228
    L227:
        this.kj = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        goto L228
    L259:
        if (TextUtils.equals(r11, "match_parent") == false) goto L262;
        this.Ju = -1.0f;
    L265:
        this.elv = true;
        return;
    L262:
        if (TextUtils.equals(r11, "wrap_content") == false) goto L264;
        this.Ju = -2.0f;
        goto L265
    L264:
        this.Ju = com.bytedance.adsdk.ugeno.icD.so.pvs(this.icD, r11);
        goto L265
    L270:
        if (com.bytedance.adsdk.ugeno.icD.pvs.vG(r11) == false) goto L273;
        this.ZsW = true;
        this.CjQ = com.bytedance.adsdk.ugeno.icD.pvs.icD(r11);
        return;
    L273:
        this.Gp = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r11);
        this.ZsW = false;
    }

    public void pvs(JSONObject r6) {
        this.Jd = r6;
        JSONObject r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<String> r1 = r0.keys();
        pvs.C0197pvs r2 = null;
        pvs<ViewGroup> r3 = this.sUS;
        if ((r3 instanceof pvs) == false) goto L9;
        r2 = r3.so();
    L9:
        if (r1.hasNext() == false) goto L13;
        String r4 = r1.next();
        String r5 = com.bytedance.adsdk.ugeno.pvs.vG.pvs(this.vG.optString(r4), r6);
        pvs(r4, r5);
        if (r2 == null) goto L9;
        r2.pvs(this.icD, r4, r5);
        goto L9
    L13:
        if (r2 == null) goto L15;
        pvs(r2.pvs());
    L15:
        JSONObject r7 = this.Ayu;
        if (r7 == null) goto L30;
        JSONObject r8 = this.Jd;
        if (r8 == null) goto L31;
        r8.put("i18n", r7);     // Catch: JSONException -> L21
        return;
    L32:
        return;
    L31:
        return;
    }

    public boolean pvs(int r2) {
        Map<Integer, qh> r0 = this.sq;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.containsKey(Integer.valueOf(r2)) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.icD
    public int[] pvs(int r5, int r6) {
        if (this.od <= 0.0f) goto L15;
        if (this.tQ == false) goto L10;
        int r0 = View.MeasureSpec.getSize(r5);
        float r3 = this.od;
        if (r3 == 0.0f) goto L15;
        r6 = View.MeasureSpec.makeMeasureSpec((int) (r0 / r3), 1073741824);
        goto L15
    L10:
        if (this.elv == false) goto L15;
        int r1 = View.MeasureSpec.getSize(r6);
        float r4 = this.od;
        if (r4 == 0.0f) goto L15;
        r5 = View.MeasureSpec.makeMeasureSpec((int) (r1 * r4), 1073741824);
    L15:
        if (this.neB == null) goto L20;
        if (this.Ca == true) goto L20;
        this.Ca = true;
    L20:
        return new int[]{r5, r6};
    }

    public JSONObject qh() {
        return this.vG;
    }

    @Override // com.bytedance.adsdk.ugeno.icD
    public void sUS() {
        com.bytedance.adsdk.ugeno.core.pvs r0 = this.BSi;
        if (r0 == null) goto L6;
        so r1 = new so(this.NB, r0);
        this.thO = r1;
        r1.pvs();
    L6:
        if (this.OyE == null) goto L11;
        if (pvs(10) == false) goto L11;
        this.OyE.pvs();
    L11:
        if (this.cnN != null) goto L13;
        return;
    L13:
        if (pvs(9) == false) goto L17;
        this.cnN.pvs();
        return;
    }

    public boolean vA() {
        return this.OhP;
    }

    public T vG() {
        return null;
    }

    public void vG(String r1) {
        this.Wyp = r1;
    }

    @Override // com.bytedance.adsdk.ugeno.icD
    public void yiw() {
        so r0 = this.thO;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }
}
