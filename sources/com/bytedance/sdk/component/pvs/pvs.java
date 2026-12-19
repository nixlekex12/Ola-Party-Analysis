package com.bytedance.sdk.component.pvs;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.component.sdk.annotation.AnyThread;
import com.bytedance.component.sdk.annotation.MainThread;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class pvs {
    protected Handler Jd;
    protected String NB;
    protected Ju icD;
    protected Context pvs;
    protected volatile boolean sUS;
    private final Map<String, yiw> so;
    protected so vG;
    yiw yiw;

    protected pvs() {
        this.Jd = new Handler(Looper.getMainLooper());
        this.sUS = false;
        this.so = new HashMap();
    }

    private yiw icD(String r2) {
        if (TextUtils.equals(r2, this.NB) == true) goto L9;
        if (TextUtils.isEmpty(r2) == true) goto L9;
        return this.so.get(r2);
    L9:
        return this.yiw;
    }

    static /* synthetic */ mnm pvs(pvs r0, JSONObject r1) {
        return r0.pvs(r1);
    }

    private mnm pvs(JSONObject r8) {
        if (this.sUS == false) goto L5;
        return null;
    L5:
        String r1 = r8.optString("__callback_id");
        String r3 = r8.optString("func");
        if (pvs() != null) goto L25;
        return null;
    L25:
        String r2 = r8.getString("__msg_type");     // Catch: JSONException -> L22
        String r4 = "";
        Object r5 = r8.opt("params");     // Catch: Throwable -> L19
        if (r5 != null) goto L12;
    L18:
        String r0 = r4;
    L20:
        String r6 = r8.getString("JSSDK");     // Catch: JSONException -> L22
        String r7 = r8.optString("namespace");     // Catch: JSONException -> L22
        String r9 = r8.optString("__iframe_url");     // Catch: JSONException -> L22
        return mnm.pvs().pvs(r6).icD(r2).vG(r3).Jd(r0).NB(r1).sUS(r7).yiw(r9).pvs();
    L12:
        if ((r5 instanceof JSONObject) == false) goto L15;
        r0 = String.valueOf((JSONObject) r5);     // Catch: Throwable -> L19
        goto L20
    L15:
        if ((r5 instanceof String) == false) goto L17;
        r4 = (String) r5;     // Catch: Throwable -> L19
        goto L18
    L17:
        r4 = String.valueOf(r5);     // Catch: Throwable -> L19
    L19:
        r0 = r8.optString("params");     // Catch: JSONException -> L22
    L23:
        return mnm.pvs(r1, -1);
    }

    protected void icD() {
        this.yiw.pvs();
        Iterator<yiw> r0 = this.so.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().pvs();
        goto L4
    L6:
        this.Jd.removeCallbacksAndMessages(null);
        this.sUS = true;
    }

    protected abstract void icD(Wyp r1);

    final void icD(String r4, mnm r5) {
        if (this.sUS == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r5.sUS) == false) goto L9;
        return;
    L9:
        if (r4.startsWith("{") == true) goto L11;
    L12:
        Mxy.pvs(new IllegalArgumentException("Illegal callback data: ".concat(r4)));
    L18:
        JSONObject r0 = new JSONObject(r4);     // Catch: Exception -> L15
    L16:
        pvs(bNS.pvs().pvs("__msg_type", "callback").pvs("__callback_id", r5.sUS).pvs("__params", r0).icD(), r5);
        return;
    L15:
        r0 = new JSONObject();
        goto L16
    L11:
        if (r4.endsWith("}") == true) goto L18;
        goto L12
    }

    protected void invokeMethod(final String r3) {
        if (this.sUS == false) goto L5;
        return;
    L5:
        this.Jd.post(new AnonymousClass1(this, r3));
    }

    protected abstract Context pvs(Wyp r1);

    protected abstract String pvs();

    final void pvs(Wyp r2, rCZ r3) {
        this.pvs = pvs(r2);
        this.vG = r2.Jd;
        this.icD = r2.Mxy;
        this.yiw = new yiw(r2, this, r3);
        this.NB = r2.qh;
        icD(r2);
    }

    @MainThread
    protected final void pvs(mnm r5) {
        if (this.sUS == false) goto L5;
        return;
    L5:
        String r0 = pvs();
        if (r0 != null) goto L8;
        return;
    L8:
        yiw r1 = icD(r5.yiw);
        if (r1 != null) goto L16;
        r5.toString();
        if (this.icD == null) goto L13;
        pvs();
    L13:
        e = new cR(-4, "Namespace " + r5.yiw + " unknown.");
    L14:
        icD(ZhG.pvs(e), r5);
        return;
    L16:
        sUS r2 = new sUS();
        r2.icD = r0;
        r2.pvs = this.pvs;
        r2.vG = r1;
        yiw.pvs r3 = r1.pvs(r5, r2);     // Catch: Exception -> L31
        if (r3 != null) goto L25;
        r5.toString();     // Catch: Exception -> L31
        if (this.icD == null) goto L22;
        pvs();     // Catch: Exception -> L31
    L22:
        icD(ZhG.pvs(new cR(-2, "Function " + r5.Jd + " is not registered.")), r5);     // Catch: Exception -> L31
        return;
    L25:
        if (r3.pvs == false) goto L28;
        icD(r3.icD, r5);     // Catch: Exception -> L31
    L28:
        if (this.icD == null) goto L34;
        pvs();     // Catch: Exception -> L31
        return;
    L34:
        return;
    L31:
        e = e;
        r5.toString();
        goto L14
    }

    @AnyThread
    protected abstract void pvs(String r1);

    protected void pvs(String r1, mnm r2) {
        pvs(r1);
    }
}
