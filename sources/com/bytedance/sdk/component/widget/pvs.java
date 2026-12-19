package com.bytedance.sdk.component.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.dX;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.component.utils.so;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs implements View.OnTouchListener, dyT.pvs {
    private final List<Integer> IP;
    private final List<Integer> Jd;
    private int Ju;
    private float Mxy;
    private final int NB;
    private int OT;
    private float Wyp;
    private final Handler bNS;
    private float cR;
    private final int icD;
    private long kj;
    private boolean mnm;
    InterfaceC0222pvs pvs;
    private long qh;
    private ViewConfiguration rCZ;
    private final Context sUS;
    private volatile float so;
    private View.OnTouchListener uc;
    private float vA;
    private final int vG;
    private volatile float yiw;
    private String zM;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.widget.pvs$pvs, reason: collision with other inner class name */
    public interface InterfaceC0222pvs {
        void pvs();

        void pvs(int r1);
    }

    public pvs(Context r3, int r4, int r5, List<Integer> r6, int r7) {
        this.Mxy = -1.0f;
        this.Wyp = -1.0f;
        this.bNS = new dyT(so.pvs().getLooper(), this);
        this.pvs = new AnonymousClass1(this);
        this.OT = -1;
        this.sUS = r3;
        this.IP = new ArrayList();
        if (r4 != (-1)) goto L5;
        int r8 = dX.pvs(r3);
    L6:
        this.icD = r8;
        this.vG = dX.pvs(r3, r5);
        this.Jd = r6;
        this.NB = r7;
        return;
    L5:
        r8 = dX.pvs(r3, r4);
        goto L6
    }

    static /* synthetic */ float Jd(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ float NB(pvs r0) {
        return r0.so;
    }

    static /* synthetic */ float icD(pvs r0) {
        return r0.Wyp;
    }

    static /* synthetic */ float icD(pvs r0, float r1) {
        r0.Wyp = r1;
        return r1;
    }

    private void icD() {
        this.Mxy = -1.0f;
        this.Wyp = -1.0f;
        this.kj = -1;
    }

    static /* synthetic */ float pvs(pvs r0) {
        return r0.Mxy;
    }

    static /* synthetic */ float pvs(pvs r0, float r1) {
        r0.Mxy = r1;
        return r1;
    }

    private int pvs(float r6, float r7, long r8) {
        if (this.Mxy != (-1.0f)) goto L11;
        if (this.Wyp != (-1.0f)) goto L11;
        if (this.kj != (-1)) goto L11;
        return 1;
    L11:
        if (this.Jd.contains(Integer.valueOf(this.Ju)) == true) goto L15;
        return 2;
    L15:
        if ((r8 - this.kj) <= this.NB) goto L18;
        icD();
        return 3;
    L18:
        float r9 = Math.abs(r6 - this.Mxy);
        float r10 = Math.abs(r7 - this.Wyp);
        if (r9 <= (this.icD / 2.0f)) goto L21;
    L25:
        icD();
        return 4;
    L21:
        if (r10 > (this.vG / 2.0f)) goto L25;
        return 0;
    }

    static /* synthetic */ int pvs(pvs r0, int r1) {
        r0.Ju = r1;
        return r1;
    }

    static /* synthetic */ long pvs(pvs r0, long r1) {
        r0.kj = r1;
        return r1;
    }

    private void pvs(View r4, MotionEvent r5, int r6, boolean r7) {
        JSONObject r0 = new JSONObject();
        if ((r4 instanceof WebView) == false) goto L5;
        WebView r8 = (WebView) r4;
    L7:
        if (r8 != null) goto L22;
        String r9 = "";
    L10:
        r0.put("arbi_current_url", r9);     // Catch: Throwable -> L21
        r0.put("click_x", r5.getX());     // Catch: Throwable -> L21
        r0.put("click_y", r5.getY());     // Catch: Throwable -> L21
        int r10 = 1;
        if (r6 != 0) goto L13;
        int r2 = 1;
    L14:
        r0.put("is_interceptor", r2);     // Catch: Throwable -> L21
        if (r7 == true) goto L18;
        r10 = 0;
    L18:
        r0.put("is_first_click", r10);     // Catch: Throwable -> L21
        r0.put("click_timestamp", System.currentTimeMillis());     // Catch: Throwable -> L21
        r0.put("arbi_interceptor_type", r6);     // Catch: Throwable -> L21
        r0.put("current_url_index", this.Ju);     // Catch: Throwable -> L21
    L19:
        Message r11 = Message.obtain();
        r11.what = 100;
        r11.obj = r0;
        this.bNS.sendMessageDelayed(r11, 200);
        return;
    L13:
        r2 = 0;
        goto L14
    L22:
        r9 = r8.getUrl();     // Catch: Throwable -> L21
        goto L10
    L5:
        r8 = null;
        goto L7
    }

    private boolean pvs(float r3, float r4) {
        if (this.rCZ != null) goto L6;
        this.rCZ = ViewConfiguration.get(this.sUS);
    L6:
        if (this.OT != (-1)) goto L9;
        this.OT = this.rCZ.getScaledTouchSlop();
    L9:
        if (Math.abs(r3 - this.vA) <= this.OT) goto L11;
        return false;
    L11:
        if (Math.abs(r4 - this.cR) > this.OT) goto L16;
        return true;
    L16:
        return false;
    }

    static /* synthetic */ boolean pvs(pvs r0, boolean r1) {
        r0.mnm = r1;
        return r1;
    }

    static /* synthetic */ long sUS(pvs r2) {
        return r2.qh;
    }

    static /* synthetic */ long vG(pvs r2) {
        return r2.kj;
    }

    static /* synthetic */ void yiw(pvs r0) {
        r0.icD();
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View r7, MotionEvent r8) {
        int r0 = r8.getAction();
        r8.getX();
        r8.getY();
        float r1 = r8.getX();
        float r2 = r8.getY();
        this.qh = SystemClock.elapsedRealtime();
        this.yiw = r1;
        this.so = r2;
        if (r0 != 0) goto L5;
        this.vA = r1;
        this.cR = r2;
    L15:
        View.OnTouchListener r3 = this.uc;
        if (r3 != null) goto L18;
        return false;
    L18:
        return r3.onTouch(r7, r8);
    L5:
        if (r0 != 1) goto L15;
        if (pvs(r1, r2) == false) goto L15;
        int r4 = pvs(this.yiw, this.so, this.qh);
        boolean r5 = !this.IP.contains(Integer.valueOf(this.Ju));
        pvs(r7, r8, r4, r5);
        if (r5 == false) goto L12;
        this.IP.add(Integer.valueOf(this.Ju));
    L12:
        if (r4 != 0) goto L15;
        r8.setAction(3);
        goto L15
    }

    public InterfaceC0222pvs pvs() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r4) {
        int r0 = r4.what;
        Object r5 = r4.obj;
        JSONObject r1 = new JSONObject();
        if (r0 == 100) goto L5;
        return;
    L5:
        if ((r5 instanceof JSONObject) == false) goto L15;
        r1 = (JSONObject) r5;
        if (this.mnm == false) goto L10;
        int r2 = 1;
    L11:
        r1.put("is_trigger_jump", r2);     // Catch: Throwable -> L13
        this.mnm = false;     // Catch: Throwable -> L13
        goto L15
    L10:
        r2 = 0;
    L15:
        if (com.bytedance.sdk.component.widget.pvs.pvs.pvs().icD() == null) goto L21;
        com.bytedance.sdk.component.widget.pvs.pvs.pvs().icD().pvs(this.zM, "arbitrage_click_event", r1);
        return;
    }

    public void pvs(View.OnTouchListener r1) {
        this.uc = r1;
    }

    public void pvs(String r1) {
        this.zM = r1;
    }
}
