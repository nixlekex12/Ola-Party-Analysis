package com.bytedance.sdk.openadsdk.core.ugen.vG;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.IP;
import com.bytedance.adsdk.ugeno.core.Ju;
import com.bytedance.adsdk.ugeno.core.Wyp;
import com.bytedance.adsdk.ugeno.core.qh;
import com.bytedance.sdk.component.adexpress.Jd.sUS;
import com.bytedance.sdk.component.adexpress.dynamic.Jd;
import com.bytedance.sdk.component.adexpress.icD.so;
import com.bytedance.sdk.component.adexpress.icD.yiw;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG implements IP, Ju, Jd, com.bytedance.sdk.component.adexpress.icD.Jd<View> {
    private static float CvL = 0.0f;
    private static float Gp = 0.0f;
    private static long ZhG = 0;
    private static float dX = 0.0f;
    private static float dyT = 0.0f;
    protected static int qh = 24;
    private JSONObject IP;
    protected cR Jd;
    public SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> Ju;
    protected com.bytedance.adsdk.ugeno.component.icD Mxy;
    protected pvs NB;
    private long OT;
    private boolean Pj;
    protected boolean Wyp;
    private NativeExpressView ae;
    private so bNS;
    private float cR;
    private final Runnable dx;
    private String gA;
    protected Context icD;
    private final com.bytedance.sdk.component.so.so jlb;
    protected WeakReference<View> kj;
    private yiw mnm;
    private long ny;
    protected Wyp pvs;
    private float rCZ;
    protected FrameLayout sUS;
    protected AtomicBoolean so;
    private float uc;
    private final boolean vA;
    protected com.bytedance.adsdk.ugeno.component.icD<View> vG;
    protected com.bytedance.sdk.component.adexpress.icD.IP yiw;
    private float zM;

    static {
        if (mnm.pvs() == null) goto L6;
        qh = mnm.icD();
        return;
    }

    public vG(Context r3, cR r4, boolean r5, pvs r6, ViewGroup r7) {
        this.Wyp = true;
        this.Ju = new SparseArray();
        this.gA = "";
        final String r1 = "ugen_render_template";
        this.jlb = new AnonymousClass1(this, r1);
        this.dx = new AnonymousClass2(this);
        this.Pj = false;
        this.icD = r3;
        this.vA = r5;
        this.pvs = new Wyp(r3);
        this.Jd = r4;
        this.NB = r6;
        this.sUS = new FrameLayout(r3);
        this.so = new AtomicBoolean(false);
        if ((r7 instanceof NativeExpressView) == false) goto L6;
        this.ae = (NativeExpressView) r7;
        return;
    }

    static /* synthetic */ Runnable icD(vG r0) {
        return r0.dx;
    }

    private void icD(yiw r9) {
        this.NB.ae().pvs();
        JSONObject r0 = this.NB.Gp();
        if (this.IP != null) goto L6;
        r9.pvs(133, "ugen template is null real reason is " + this.gA);
        return;
    L6:
        if (r0 != null) goto L9;
        r9.pvs(133, "ugen data is null");
        return;
    L9:
        this.pvs.pvs(this);
        this.pvs.pvs(this);
        this.vG = this.pvs.pvs(this.IP);
        this.NB.ae().icD();
        this.NB.ae().vG();
        this.pvs.icD(r0);
        if (this.vG == null) goto L37;
        icD r1 = new icD();
        this.yiw = r1;
        r1.pvs(true);
        this.yiw.pvs(vG());
        setSoundMute(this.vA);
        com.bytedance.adsdk.ugeno.component.icD<T> r2 = this.vG.icD("video");
        this.Mxy = r2;
        if (r2 != 0) goto L14;
    L16:
        com.bytedance.adsdk.ugeno.component.icD<T> r3 = this.vG.icD("feedback");
        if (r3 != 0) goto L19;
    L21:
        this.sUS.addView(this.vG.Mxy(), new FrameLayout.LayoutParams(this.vG.bNS(), this.vG.mnm()));
        float r4 = this.NB.dX();
        float r5 = this.NB.CvL();
        float r6 = Pj.icD(this.icD, r4);
        float r7 = Pj.icD(this.icD, r5);
        if (r5 > 0.0f) goto L24;
        this.sUS.setLayoutParams(new FrameLayout.LayoutParams((int) r6, -2));
    L25:
        if (r5 > 0.0f) goto L27;
    L30:
        this.sUS.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int r8 = Pj.vG(this.icD, this.sUS.getMeasuredWidth());
        int r10 = Pj.vG(this.icD, this.sUS.getMeasuredHeight());
        this.yiw.pvs(r8);
        com.bytedance.sdk.component.adexpress.icD.IP r11 = this.yiw;
        double r12 = r10;
    L31:
        r11.icD(r12);
        if (this.so.get() == false) goto L35;
        r9.pvs(137, "ugen render timeout");
        return;
    L35:
        r9.pvs(this.sUS, this.yiw);
        return;
    L27:
        if (r4 <= 0.0f) goto L30;
        this.yiw.pvs(r4);
        r11 = this.yiw;
        r12 = r5;
        goto L31
    L24:
        this.sUS.setLayoutParams(new FrameLayout.LayoutParams((int) r6, (int) r7));
        goto L25
    L19:
        if (r3.Mxy() == null) goto L21;
        this.kj = new WeakReference(r3.Mxy());
        goto L21
    L14:
        if ((r2 instanceof com.bytedance.sdk.openadsdk.core.ugen.component.video.pvs) == false) goto L16;
        ((icD) this.yiw).pvs(((com.bytedance.sdk.openadsdk.core.ugen.component.video.pvs) r2).zM());
        goto L16
    L37:
        r9.pvs(138, "ugen render error");
    }

    private void icD(CharSequence r1, boolean r2, int r3, boolean r4) {
        com.bytedance.adsdk.ugeno.component.icD<T> r5 = this.vG.icD("skip");
        if (r5 != 0) goto L5;
        return;
    L5:
        View r6 = r5.Mxy();
        if (r6 != null) goto L8;
        return;
    L8:
        int r7 = 0;
        if (r2 == true) goto L14;
        if (r4 == true) goto L14;
        r7 = 8;
    L14:
        r6.setVisibility(r7);
    }

    static /* synthetic */ NativeExpressView pvs(vG r0) {
        return r0.ae;
    }

    static /* synthetic */ String pvs(vG r0, String r1) {
        r0.gA = r1;
        return r1;
    }

    static /* synthetic */ JSONObject pvs(vG r0, JSONObject r1) {
        r0.IP = r1;
        return r1;
    }

    private void pvs(qh r12) {
        if (this.bNS != null) goto L5;
        return;
    L5:
        String r0 = r12.vG().optString("type");
        r0.hashCode();
        byte r1 = -1;
        int r3 = 5;
        switch(r0.hashCode()) {
            case -314498168: goto L29;
            case -191501435: goto L25;
            case 3363353: goto L21;
            case 3532159: goto L17;
            case 112202875: goto L13;
            case 1820422063: goto L9;
            default: goto L32;
        };
    L32:
        switch(r1) {
            case 0: goto L38;
            case 1: goto L37;
            case 2: goto L39;
            case 3: goto L36;
            case 4: goto L35;
            case 5: goto L34;
            default: goto L33;
        };
    L33:
        r3 = 0;
        goto L39
    L34:
        r3 = 2;
        goto L39
    L35:
        r3 = 4;
        goto L39
    L36:
        r3 = 6;
        goto L39
    L37:
        r3 = 3;
        goto L39
    L38:
        r3 = 7;
    L39:
        com.bytedance.adsdk.ugeno.component.icD r2 = r12.pvs();
        int[] r4 = new int[2];
        int[] r5 = new int[2];
        WeakReference<View> r6 = this.kj;
        if (r6 == null) goto L47;
        int[] r7 = Pj.pvs(r6.get());
        if (r7 == null) goto L44;
        r4 = r7;
    L44:
        int[] r8 = Pj.vG(this.kj.get());
        if (r8 == null) goto L47;
        r5 = r8;
    L47:
        com.bytedance.sdk.openadsdk.core.model.IP.pvs r9 = new com.bytedance.sdk.openadsdk.core.model.IP.pvs().Jd(this.cR).vG(this.zM).icD(this.uc).pvs(this.rCZ).icD(this.OT).pvs(this.ny).vG(r4[0]).Jd(r4[1]).NB(r5[0]).sUS(r5[1]).pvs(this.Ju).pvs(this.Wyp);
        if (r2 != null) goto L50;
        String r10 = "";
    L51:
        this.bNS.pvs(r12.pvs().Mxy(), r3, r9.pvs(r10).pvs());
        return;
    L50:
        r10 = r2.IP() + "_" + r2.Ju();
        goto L51
    L9:
        if (r0.equals("creative") == false) goto L32;
        r1 = 5;
        goto L32
    L13:
        if (r0.equals("video") == false) goto L32;
        r1 = 4;
        goto L32
    L17:
        if (r0.equals("skip") == false) goto L32;
        r1 = 3;
        goto L32
    L21:
        if (r0.equals("mute") == false) goto L32;
        r1 = 2;
        goto L32
    L25:
        if (r0.equals("feedback") == false) goto L32;
        r1 = 1;
        goto L32
    L29:
        if (r0.equals("privacy") == false) goto L32;
        r1 = 0;
        goto L32
    }

    static /* synthetic */ void pvs(vG r0, yiw r1) {
        r0.icD(r1);
    }

    private void pvs(CharSequence r6, boolean r7, int r8, boolean r9) {
        com.bytedance.adsdk.ugeno.component.icD<T> r0 = this.vG.icD("countdown");
        if (r0 != 0) goto L5;
        return;
    L5:
        View r1 = r0.Mxy();
        if ((r1 instanceof TextView) == true) goto L36;
        return;
    L36:
        int r3 = Integer.parseInt((String) r6);     // Catch: Exception -> L11
    L13:
        if (r9 == true) goto L34;
        if (r3 <= 0) goto L34;
        if (this.Pj == true) goto L34;
        r1.setVisibility(0);
        if (r7 == true) goto L27;
        if (this.NB.pvs() == false) goto L27;
        if (sUS.icD(this.NB.Jd()) == false) goto L27;
        ((TextView) r1).setText(String.format(uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_full_skip"), new Object[]{Integer.valueOf(r8)}));
        return;
    L27:
        if ("open_ad".equals(this.NB.Jd()) == false) goto L29;
    L32:
        ((TextView) r1).setText(r6 + "s");
        return;
    L29:
        if (this.NB.pvs() == false) goto L32;
        this.Pj = true;
        r1.setVisibility(8);
        return;
    L34:
        r1.setVisibility(8);
        return;
    L11:
        com.bytedance.sdk.component.utils.Ju.pvs("UGenRender", new Object[]{"parse duration exception", r6});
        r3 = 0;
        goto L13
    }

    private void pvs(JSONObject r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        String r0 = r3.optString("type");
        String r4 = r3.optString("nodeId");
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return;
    L7:
        com.bytedance.adsdk.ugeno.component.icD<T> r5 = this.vG.icD(r4);
        if (r5 != 0) goto L10;
        return;
    L10:
        if (TextUtils.equals(r0, "onShow") == false) goto L14;
        r5.icD(0);
        return;
    L14:
        if (TextUtils.equals(r0, "onDismiss") == false) goto L18;
        r5.icD(8);
        return;
    }

    static /* synthetic */ yiw vG(vG r0) {
        return r0.mnm;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Jd
    public View NB() {
        return this.sUS;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd
    public void d_() {
    }

    @Override // com.bytedance.adsdk.ugeno.core.IP
    public void pvs(com.bytedance.adsdk.ugeno.component.icD r12, MotionEvent r13) {
        int r14 = r13.getAction();
        int r1 = 1;
        int r2 = -1;
        if (r14 == 0) goto L28;
        if (r14 != 1) goto L6;
    L22:
        this.uc = r13.getRawX();
        this.rCZ = r13.getRawY();
        if (Math.abs(this.uc - this.cR) < qh) goto L25;
    L26:
        this.Wyp = false;
    L27:
        this.ny = System.currentTimeMillis();
        int r4 = r2;
    L29:
        this.Ju.put(r13.getActionMasked(), new com.bytedance.sdk.openadsdk.core.icD.vG.pvs(r4, r13.getSize(), r13.getPressure(), System.currentTimeMillis()));
        return;
    L25:
        if (Math.abs(this.rCZ - this.zM) < qh) goto L27;
    L6:
        if (r14 == 2) goto L8;
        r4 = -1;
        goto L29
    L8:
        CvL += Math.abs(r13.getX() - dyT);
        Gp += Math.abs(r13.getY() - dX);
        dyT = r13.getX();
        dX = r13.getY();
        if ((System.currentTimeMillis() - ZhG) <= 200) goto L15;
        float r15 = CvL;
        int r3 = qh;
        if (r15 > r3) goto L17;
        if (Gp <= r3) goto L15;
    L17:
        if (Math.abs(r13.getRawX() - this.cR) < qh) goto L19;
    L20:
        this.Wyp = false;
    L21:
        r2 = r1;
        goto L22
    L19:
        if (Math.abs(r13.getRawY() - this.zM) < qh) goto L21;
    L15:
        r1 = 2;
        goto L17
    L28:
        this.OT = System.currentTimeMillis();
        this.cR = r13.getRawX();
        this.zM = r13.getRawY();
        this.Wyp = true;
        ZhG = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.NB.vG.pvs(r13);
        r4 = 0;
        goto L29
    }

    @Override // com.bytedance.adsdk.ugeno.core.Ju
    public void pvs(qh r2, Ju.icD r3, Ju.pvs r4) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.icD() != 1) goto L7;
    L8:
        pvs(r2);
    L10:
        if (r2.icD() != 10) goto L12;
        pvs(r2.vG());
    L12:
        if (r3 != null) goto L14;
        return;
    L14:
        if (r2.Jd() == null) goto L18;
        r3.pvs(r2.Jd());
        return;
    L18:
        return;
    L7:
        if (r2.icD() != 4) goto L10;
        goto L8
    }

    public void pvs(so r1) {
        this.bNS = r1;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Jd
    public void pvs(yiw r1) {
        this.mnm = r1;
        ae.icD(this.jlb);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd
    public void pvs(CharSequence r2, int r3, int r4, boolean r5) {
        if (this.vG != null) goto L5;
        return;
    L5:
        boolean r0 = true;
        if (r3 == 1) goto L9;
        r0 = false;
    L9:
        pvs(r2, r0, r4, r5);
        icD(r2, r0, r4, r5);
    }

    public void pvs(boolean r2) {
        this.so.set(r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd
    public void setSoundMute(boolean r3) {
        com.bytedance.adsdk.ugeno.component.icD<View> r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        com.bytedance.adsdk.ugeno.component.icD<T> r1 = r0.icD("mute");
        if (r1 == 0) goto L12;
        if (r3 == false) goto L9;
        com.bytedance.adsdk.ugeno.component.image.icD r4 = (com.bytedance.adsdk.ugeno.component.image.icD) r1;
        String r2 = "local://tt_reward_full_mute";
    L10:
        r4.NB(r2);
        r1.icD();
        return;
    L9:
        r4 = (com.bytedance.adsdk.ugeno.component.image.icD) r1;
        r2 = "local://tt_reward_full_unmute";
        goto L10
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd
    public void setTimeUpdate(int r1) {
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Jd
    public int vG() {
        return 7;
    }
}
