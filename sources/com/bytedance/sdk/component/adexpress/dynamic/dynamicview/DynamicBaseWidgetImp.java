package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.NB.Wyp;
import com.bytedance.sdk.component.NB.mnm;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.Jd.Mxy;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.adexpress.widget.GifView;
import com.bytedance.sdk.component.utils.OT;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DynamicBaseWidgetImp extends DynamicBaseWidget {
    private static String uc = "";
    private ImageView OT;
    private Runnable icD;
    private Runnable pvs;
    private volatile boolean rCZ;
    protected InteractViewContainer zM;

    static {
    }

    public DynamicBaseWidgetImp(Context r3, DynamicRootView r4, so r5) {
        super(r3, r4, r5);
        this.rCZ = true;
        setTag(Integer.valueOf(getClickArea()));
        String r6 = r5.Wyp().icD();
        if ("logo-union".equals(r6) == false) goto L7;
        r4.setLogoUnionHeight(this.so - ((int) yiw.pvs(r3, this.kj.icD() + this.kj.pvs())));
        return;
    L7:
        if ("scoreCountWithIcon".equals(r6) == false) goto L10;
        r4.setScoreCountWithIcon(this.so - ((int) yiw.pvs(r3, this.kj.icD() + this.kj.pvs())));
        return;
    }

    private static String getBuildModel() {
        uc = OT.pvs();     // Catch: Throwable -> L4
    L6:
        if (TextUtils.isEmpty(uc) == false) goto L9;
        uc = Build.MODEL;
    L9:
        return uc;
    L4:
        uc = Build.MODEL;
        goto L6
    }

    private Drawable icD(String r8) {
        JSONArray r1 = new JSONArray(r8);     // Catch: Throwable -> L22
        ArrayList r9 = new ArrayList();     // Catch: Throwable -> L22
        String r2 = "";
        int r4 = 0;
    L5:
        if (r4 >= r1.length()) goto L14;
        if (r1.getString(r4).startsWith("#") == false) goto L10;
        r9.add(r1.getString(r4));     // Catch: Throwable -> L22
    L12:
        r4 = r4 + 1;     // Catch: Throwable -> L22
        goto L5
    L10:
        if (r1.getString(r4).endsWith("deg") == false) goto L12;
        r2 = r1.getString(r4);     // Catch: Throwable -> L22
        goto L12
    L14:
        if (r9.size() > 0) goto L16;
        return null;
    L16:
        int[] r3 = new int[r9.size()];     // Catch: Throwable -> L22
        int r5 = 0;
    L18:
        if (r5 >= r9.size()) goto L20;
        r3[r5] = com.bytedance.sdk.component.adexpress.dynamic.vG.yiw.pvs(((String) r9.get(r5)).substring(0, 7));     // Catch: Throwable -> L22
        r5 = r5 + 1;     // Catch: Throwable -> L22
        goto L18
    L20:
        GradientDrawable r10 = pvs(pvs(r2), r3);     // Catch: Throwable -> L22
        r10.setShape(0);     // Catch: Throwable -> L22
        r10.setCornerRadius(yiw.pvs(this.qh, this.kj.bNS()));     // Catch: Throwable -> L22
        return r10;
    L22:
        return null;
    }

    static /* synthetic */ Drawable pvs(DynamicBaseWidgetImp r0, String r1) {
        return r0.icD(r1);
    }

    static /* synthetic */ ImageView pvs(DynamicBaseWidgetImp r0) {
        return r0.OT;
    }

    private String pvs(Object r2) {
        if ((r2 instanceof String) == false) goto L7;
        return (String) r2;
    L7:
        if ((r2 instanceof JSONArray) == false) goto L12;
        Object r3 = ((JSONArray) r2).opt(0);
    L10:
        return pvs(r3);
    L12:
        if ((r2 instanceof JSONObject) == false) goto L14;
        r3 = ((JSONObject) r2).optString(RemoteMessageConst.Notification.URL);
        goto L10
    L14:
        return null;
    }

    private void pvs() {
        if (this.rCZ == true) goto L5;
        return;
    L5:
        int r0 = this.kj.ZsW();
        int r1 = this.kj.CjQ();
        Runnable r2 = new AnonymousClass10(this);
        this.pvs = r2;
        postDelayed(r2, ((long) r0) * 1000);
        if (this.kj.BSi() == false) goto L8;
        return;
    L8:
        if (r1 >= Integer.MAX_VALUE) goto L14;
        if (r0 >= r1) goto L15;
        Runnable r3 = new AnonymousClass2(this);
        this.icD = r3;
        postDelayed(r3, ((long) r1) * 1000);
        return;
    L15:
        return;
    }

    private void pvs(double r5, final View r7) {
        if (r5 <= 0.0d) goto L6;
        com.bytedance.sdk.component.utils.so.icD().postDelayed(new AnonymousClass9(this, r7), (long) (r5 * 1000.0d));
        return;
    }

    private void pvs(ViewGroup r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getChildCount() <= 0) goto L17;
        int r0 = 0;
    L8:
        if (r0 >= r3.getChildCount()) goto L18;
        if ((r3.getChildAt(r0) instanceof InteractViewContainer) == false) goto L12;
        r3.removeViewAt(r0);
    L12:
        r0 = r0 + 1;
        goto L8
    L18:
        return;
    }

    private static void pvs(Wyp r2) {
        if ("SMARTISAN".equals(Build.BRAND) == true) goto L5;
        return;
    L5:
        if ("SM901".equals(getBuildModel()) == false) goto L9;
        r2.pvs(Bitmap.Config.ARGB_8888);
        return;
    }

    private void pvs(Wyp r2, final View r3) {
        r2.pvs(new AnonymousClass7(this, r3));
    }

    static /* synthetic */ void pvs(DynamicBaseWidgetImp r0, ViewGroup r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ boolean pvs(DynamicBaseWidgetImp r0, boolean r1) {
        r0.rCZ = r1;
        return r1;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        View r0 = this.bNS;
        final View r1 = r0;
        if (r0 != null) goto L5;
        r1 = this;
    L5:
        setContentDescription(this.Ju.pvs(this.kj.CvL()));
        String r2 = this.kj.MY();
        String r3 = null;
        if (TextUtils.isEmpty(r2) == true) goto L16;
        DynamicRootView r4 = this.IP;
        if (r4 == null) goto L16;
        if (r4.getRenderRequest() == null) goto L16;
        if (this.IP.getRenderRequest().vG() == null) goto L16;
        JSONObject r5 = this.IP.getRenderRequest().vG().optJSONObject("creative");
        if (r5 == null) goto L16;
        String r6 = pvs(r5.opt(r2));
    L18:
        if (TextUtils.isEmpty(r6) == false) goto L21;
        r6 = this.kj.rCZ();
    L21:
        if (this.kj.uc() == false) goto L25;
        final int r7 = this.kj.zM();
        Wyp r8 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().NB().pvs(this.kj.icD).vG(2).pvs(new AnonymousClass3(this, r7));
        mnm r9 = new AnonymousClass1(this, r1);
    L23:
        r8.pvs(r9);
    L50:
        if (getBackground() != null) goto L55;
        Drawable r10 = getBackgroundDrawable();
        if (r10 == null) goto L55;
        r1.setBackground(r10);
    L55:
        if (this.kj.ae() <= 0.0d) goto L57;
        postDelayed(new AnonymousClass6(this, r1), (long) (this.kj.ae() * 1000.0d));
    L57:
        View r11 = this.bNS;
        if (r11 == null) goto L61;
        r11.setPadding((int) yiw.pvs(this.qh, this.kj.vG()), (int) yiw.pvs(this.qh, this.kj.icD()), (int) yiw.pvs(this.qh, this.kj.Jd()), (int) yiw.pvs(this.qh, this.kj.pvs()));
    L61:
        if (this.mnm == false) goto L63;
    L64:
        setShouldInvisible(true);
        r1.setVisibility(4);
        setVisibility(4);
    L65:
        return true;
    L63:
        if (this.kj.IP() <= 0.0d) goto L65;
    L25:
        if (TextUtils.isEmpty(r6) == true) goto L50;
        if (r6.startsWith("http:") == false) goto L29;
    L36:
        Wyp r12 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().NB().pvs(r6).vG(2);
        pvs(r12);
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L39;
        r12.pvs(new AnonymousClass5(this, r1));
        goto L50
    L39:
        if ((r1 instanceof FrameLayout) == true) goto L41;
    L47:
        pvs(r12, r1);
        goto L50
    L41:
        if (TextUtils.equals(this.Ju.Wyp().icD(), "vessel") == false) goto L47;
        if (com.bytedance.sdk.component.adexpress.Jd.so.icD(r6) == false) goto L45;
        ImageView r13 = new GifView(this.qh);
    L46:
        this.OT = r13;
        ((FrameLayout) r1).addView(this.OT, new FrameLayout.LayoutParams(-1, -1));
        r8 = r12.vG(3);
        r9 = new AnonymousClass4(this);
        goto L23
    L45:
        r13 = new ImageView(this.qh);
        goto L46
    L29:
        if (r6.startsWith("https:") == true) goto L36;
        DynamicRootView r14 = this.IP;
        if (r14 != null) goto L33;
    L35:
        r6 = Mxy.icD(r6, r3);
        goto L36
    L33:
        if (r14.getRenderRequest() == null) goto L35;
        r3 = this.IP.getRenderRequest().ZhG();
    L16:
        r6 = null;
        goto L18
    }

    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.yiw, this.so);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        View r0 = this.bNS;
        View r1 = r0;
        if (r0 != null) goto L5;
        r1 = this;
    L5:
        double r2 = this.Ju.Wyp().NB().uc();
        if (r2 < 90.0d) goto L8;
    L10:
        pvs(this.Ju.Wyp().NB().zM(), r1);
        if (TextUtils.isEmpty(this.kj.jhZ()) == true) goto L13;
        pvs();
    L13:
        super.onAttachedToWindow();
        return;
    L8:
        if (r2 <= 0.0d) goto L10;
        com.bytedance.sdk.component.utils.so.icD().postDelayed(new AnonymousClass8(this), (long) (r2 * 1000.0d));
        goto L10
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.pvs);     // Catch: Exception -> L5
        removeCallbacks(this.icD);     // Catch: Exception -> L5
        return;
    }
}
