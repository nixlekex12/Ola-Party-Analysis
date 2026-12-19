package com.bytedance.sdk.openadsdk.core.widget.pvs;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.huawei.hms.framework.common.ContainerUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class sUS implements dyT.pvs {
    private final String CvL;
    private final String Gp;
    float IP;
    WebView Jd;
    float Ju;
    String Mxy;
    int NB;
    Map<Integer, Long> OT;
    int Wyp;
    pvs ZhG;
    private long ae;
    float bNS;
    boolean cR;
    private final Handler dX;
    GestureDetector dyT;
    private boolean gA;
    cR icD;
    float kj;
    long mnm;
    List<Integer> ny;
    Context pvs;
    float qh;
    Map<Integer, Float> rCZ;
    int sUS;
    boolean so;
    Map<Integer, Long> uc;
    boolean vA;
    String vG;
    boolean yiw;
    long zM;

    public interface pvs {
        void pvs();
    }

    public sUS(WebView r4, cR r5, Context r6) {
        this.dX = new dyT(Ju.icD().getLooper(), this);
        this.vG = "landingpage";
        this.sUS = 0;
        this.CvL = ".*\\/serp\\?sc=.*&clkt=\\d+$";
        this.Gp = ".*\\/\\?caf_results=.*&clkt=\\d+$";
        this.ZhG = new AnonymousClass1(this);
        this.dyT = new GestureDetector(mnm.pvs(), new AnonymousClass2(this));
        this.icD = r5;
        this.Jd = r4;
        this.pvs = r6;
        this.NB = mnm.Jd().yhq();
        this.uc = new HashMap();
        this.rCZ = new HashMap();
        this.OT = new HashMap();
        this.ny = new ArrayList();
    }

    private void Jd() {
        if (yiw() == false) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.Wyp.pvs.pvs r0 = new com.bytedance.sdk.openadsdk.Wyp.pvs.pvs.C0226pvs().pvs(this.Mxy).pvs(this.Wyp).Jd(this.qh).NB(this.kj).sUS(this.bNS).yiw(this.zM).pvs();
        Message r1 = Message.obtain();
        r1.what = 100;
        r1.obj = r0;
        this.dX.sendMessageDelayed(r1, 20);
    }

    private void Jd(String r3) {
        if (yiw() == false) goto L5;
        return;
    L5:
        String r4 = Uri.decode(r3);
        com.bytedance.sdk.openadsdk.Wyp.pvs.pvs r5 = new com.bytedance.sdk.openadsdk.Wyp.pvs.pvs.C0226pvs().pvs(this.Mxy).icD(r4).pvs();
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.icD, r5, this.vG);
    }

    private boolean NB() {
        int r0 = this.Wyp;     // Catch: Throwable -> L12
        if (r0 == 2) goto L7;
        if (r0 == 3) goto L7;
        return false;
    L7:
        if (Pattern.matches(".*\\/serp\\?sc=.*&clkt=\\d+$", this.Mxy) == true) goto L10;
        if (Pattern.matches(".*\\/\\?caf_results=.*&clkt=\\d+$", this.Mxy) == false) goto L20;
        return true;
    L20:
        return false;
    L10:
        return true;
    L12:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("WebArbitrageBehavior", th.toString());
        return false;
    }

    static /* synthetic */ long icD(sUS r2) {
        return r2.ae;
    }

    private void icD(int r6) {
        if (yiw() == false) goto L6;
        return;
    L6:
        if (this.ny.contains(Integer.valueOf(r6)) == false) goto L8;
        return;
    L8:
        this.ny.add(Integer.valueOf(r6));
        long r0 = SystemClock.elapsedRealtime();
        Long r7 = this.OT.get(Integer.valueOf(r6));
        if (r7 == null) goto L11;
        long r2 = r7.longValue();
    L12:
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.icD, new com.bytedance.sdk.openadsdk.Wyp.pvs.pvs.C0226pvs().pvs(this.Mxy).pvs(this.Wyp).Wyp(r0 - r2).pvs(), this.vG);
        return;
    L11:
        r2 = r0;
        goto L12
    }

    private boolean icD(MotionEvent r4) {
        this.Ju = r4.getX();
        float r5 = r4.getY();
        this.IP = r5;
        float r0 = this.kj;
        if ((r5 - r0) == 0.0f) goto L6;
        this.bNS = r5 - r0;
        return true;
    L6:
        return false;
    }

    static /* synthetic */ long pvs(sUS r0, long r1) {
        r0.ae = r1;
        return r1;
    }

    private void pvs(int r7, String r8, int r9) {
        if (yiw() == false) goto L5;
        return;
    L5:
        long r0 = SystemClock.elapsedRealtime();
        Long r2 = this.uc.get(Integer.valueOf(r9));
        if (r2 == null) goto L8;
        long r3 = r2.longValue();
    L9:
        Float r4 = this.rCZ.get(Integer.valueOf(r9));
        if (r4 != null) goto L12;
        float r5 = 0.0f;
    L13:
        com.bytedance.sdk.openadsdk.icD.vG.vG(this.icD, new com.bytedance.sdk.openadsdk.Wyp.pvs.pvs.C0226pvs().pvs(r8).pvs(r9).so(r0 - r3).Mxy(r5).icD(r7).pvs(), this.vG);
        return;
    L12:
        r5 = r4.floatValue();
        goto L13
    L8:
        r3 = r0;
        goto L9
    }

    static /* synthetic */ void pvs(sUS r0) {
        r0.sUS();
    }

    static /* synthetic */ void pvs(sUS r0, int r1, String r2, int r3) {
        r0.pvs(r1, r2, r3);
    }

    @MainThread
    private void sUS() {
        if (this.rCZ.get(Integer.valueOf(this.Wyp)) == null) goto L5;
        return;
    L5:
        float r1 = this.Jd.getHeight() / Pj.icD(this.pvs, this.Jd.getContentHeight());
        if (r1 >= 0.0f) goto L8;
    L9:
        r1 = 0.0f;
    L10:
        this.rCZ.put(Integer.valueOf(this.Wyp), Float.valueOf(r1));
        return;
    L8:
        if (r1 <= 1.0f) goto L10;
        goto L9
    }

    private void so() {
        WebBackForwardList r0 = this.Jd.copyBackForwardList();
        if (r0 == null) goto L6;
        this.Wyp = r0.getCurrentIndex() + 1;
        return;
    }

    private void vG(int r4) {
        if (yiw() == false) goto L5;
        return;
    L5:
        sUS();
        this.yiw = true;
        com.bytedance.sdk.openadsdk.Wyp.pvs.pvs r5 = new com.bytedance.sdk.openadsdk.Wyp.pvs.pvs.C0226pvs().pvs(this.Mxy).pvs(this.Wyp).pvs(this.qh).icD(this.kj).vG(this.zM).vG(r4).pvs();
        if (this.gA == false) goto L9;
        WebView.HitTestResult r0 = this.Jd.getHitTestResult();     // Catch: Throwable -> L11
        r5.pvs(r0.getExtra());     // Catch: Throwable -> L11
        r5.pvs(r0.getType());     // Catch: Throwable -> L11
    L9:
        Message r1 = Message.obtain();
        r1.what = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        r1.obj = r5;
        this.dX.sendMessageDelayed(r1, 100);
    }

    static /* synthetic */ void vG(sUS r0) {
        r0.so();
    }

    private boolean yiw() {
        int r0 = this.sUS + 1;
        this.sUS = r0;
        if (r0 <= this.NB) goto L6;
        return true;
    L6:
        if ("landingpage".equals(this.vG) == false) goto L8;
        return false;
    L8:
        if ("landingpage_endcard".equals(this.vG) == false) goto L10;
        return false;
    L10:
        if ("landingpage_split_screen".equals(this.vG) == false) goto L12;
        return false;
    L12:
        if ("landingpage_direct".equals(this.vG) == true) goto L19;
        return true;
    L19:
        return false;
    }

    public void icD() {
        ViewTreeObserver.OnWindowFocusChangeListener r0 = new AnonymousClass3(this);
        this.Jd.getViewTreeObserver().addOnWindowFocusChangeListener(r0);
    }

    public void icD(String r4) {
        this.Mxy = r4;
        so();
        this.uc.put(Integer.valueOf(this.Wyp), Long.valueOf(SystemClock.elapsedRealtime()));
        this.OT.put(Integer.valueOf(this.Wyp), Long.valueOf(SystemClock.elapsedRealtime()));
        this.gA = NB();
    }

    public void pvs() {
        icD(this.Wyp);
    }

    public void pvs(int r3) {
        float r4 = (r3 + this.Jd.getHeight()) / Pj.icD(this.pvs, this.Jd.getContentHeight());
        Float r0 = this.rCZ.get(Integer.valueOf(this.Wyp));
        if (r0 != null) goto L5;
        float r1 = 0.0f;
    L7:
        if (r4 <= r1) goto L10;
        this.rCZ.put(Integer.valueOf(this.Wyp), Float.valueOf(r4));
        return;
    L10:
        return;
    L5:
        r1 = r0.floatValue();
        goto L7
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r5) {
        int r0 = r5.what;
        com.bytedance.sdk.openadsdk.Wyp.pvs.pvs r6 = (com.bytedance.sdk.openadsdk.Wyp.pvs.pvs) r5.obj;
        int r1 = 1;
        if (r0 != 100) goto L10;
        if (this.vA == false) goto L7;
        r1 = 2;
    L7:
        r6.Jd(r1);
        com.bytedance.sdk.openadsdk.icD.vG.Jd(this.icD, r6, this.vG);
        this.vA = false;
        return;
    L10:
        if (r0 == 200) goto L12;
        return;
    L12:
        if (this.cR == false) goto L14;
        pvs(1, r6.vG(), r6.Jd());
    L14:
        r6.vG(this.cR ? 1 : 0);
        com.bytedance.sdk.openadsdk.icD.vG.NB(this.icD, r6, this.vG);
        this.yiw = false;
        this.cR = false;
    }

    public void pvs(MotionEvent r7) {
        this.dyT.onTouchEvent(r7);
        int r0 = r7.getAction();
        if (r0 != 0) goto L5;
        this.qh = r7.getX();
        this.kj = r7.getY();
        this.mnm = SystemClock.elapsedRealtime();
        return;
    L5:
        if (r0 != 1) goto L7;
        this.zM = SystemClock.elapsedRealtime() - this.mnm;
        if (icD(r7) == false) goto L15;
        Jd();
        return;
    L15:
        vG(1);
        return;
    L7:
        if (r0 != 3) goto L19;
        vG(2);
        return;
    }

    public void pvs(String r1) {
        this.vG = r1;
    }

    public pvs vG() {
        return this.ZhG;
    }

    public void vG(String r3) {
        if (this.yiw == false) goto L6;
        this.cR = true;
    L6:
        if (this.Wyp == 1) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return;
    L10:
        if (r3.contains("query=") == false) goto L15;
        int r0 = r3.indexOf("query=") + 6;
        Jd(r3.substring(r0, r3.indexOf(ContainerUtils.FIELD_DELIMITER, r0)));
        return;
    }
}
