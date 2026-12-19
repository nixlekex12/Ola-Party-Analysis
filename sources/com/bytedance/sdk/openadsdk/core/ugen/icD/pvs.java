package com.bytedance.sdk.openadsdk.core.ugen.icD;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.IP;
import com.bytedance.adsdk.ugeno.core.Ju;
import com.bytedance.adsdk.ugeno.core.Wyp;
import com.bytedance.adsdk.ugeno.core.qh;
import com.bytedance.sdk.openadsdk.core.ugen.Jd.Jd;
import com.bytedance.sdk.openadsdk.utils.ae;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs implements IP, Ju {
    private IP Jd;
    private com.bytedance.adsdk.ugeno.component.icD<View> icD;
    private final Context pvs;
    private InterfaceC0244pvs vG;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ugen.icD.pvs$pvs, reason: collision with other inner class name */
    interface InterfaceC0244pvs {
        void pvs(qh r1);
    }

    public pvs(Context r1) {
        this.pvs = r1;
    }

    private void icD(JSONObject r4, JSONObject r5, Jd r6) {
        Wyp r1 = new Wyp(this.pvs);     // Catch: Exception -> L18
        com.bytedance.adsdk.ugeno.component.icD<View> r7 = r1.pvs(r4);     // Catch: Exception -> L18
        this.icD = r7;     // Catch: Exception -> L18
        if (r7 != null) goto L8;
        if (r6 == null) goto L26;
        r6.pvs(3000, "ugen render fail");     // Catch: Exception -> L18
        return;
    L26:
        return;
    L8:
        View r8 = r7.Mxy();     // Catch: Exception -> L18
        if (r8 == null) goto L11;
        r8.setOnClickListener(new AnonymousClass2(this));     // Catch: Exception -> L18
    L11:
        r1.pvs(this);     // Catch: Exception -> L18
        r1.pvs(this);     // Catch: Exception -> L18
        if (r5 != null) goto L24;
    L14:
        r1.icD(r5);     // Catch: Exception -> L18
        if (r6 == null) goto L27;
        r6.pvs(this.icD);
        return;
    L27:
        return;
    L24:
        r5.put("language", com.bytedance.sdk.openadsdk.core.qh.pvs());     // Catch: JSONException -> L22 Exception -> L18
        r5.put("os", "Android");     // Catch: JSONException -> L22 Exception -> L18
    L18:
        e = move-exception;
        if (r6 == null) goto L28;
        r6.pvs(3000, "ugen render fail exception is" + e.getMessage());
        return;
    }

    static /* synthetic */ void pvs(pvs r0, JSONObject r1, JSONObject r2, Jd r3) {
        r0.icD(r1, r2, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.core.IP
    public void pvs(com.bytedance.adsdk.ugeno.component.icD r2, MotionEvent r3) {
        IP r0 = this.Jd;
        if (r0 == null) goto L6;
        r0.pvs(r2, r3);
        return;
    }

    public void pvs(IP r1) {
        this.Jd = r1;
    }

    @Override // com.bytedance.adsdk.ugeno.core.Ju
    public void pvs(qh r2, Ju.icD r3, Ju.pvs r4) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.icD() != 1) goto L7;
    L8:
        InterfaceC0244pvs r5 = this.vG;
        if (r5 == null) goto L11;
        r5.pvs(r2);
    L11:
        if (r3 != null) goto L13;
        return;
    L13:
        if (r2.Jd() == null) goto L17;
        r3.pvs(r2.Jd());
        return;
    L17:
        return;
    L7:
        if (r2.icD() != 4) goto L11;
        goto L8
    }

    public void pvs(InterfaceC0244pvs r1) {
        this.vG = r1;
    }

    public void pvs(final JSONObject r3, final JSONObject r4, final Jd r5) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        icD(r3, r4, r5);
        return;
    L6:
        ae.pvs(new AnonymousClass1(this, r3, r4, r5));
    }
}
