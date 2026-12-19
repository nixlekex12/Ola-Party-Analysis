package com.tp.ads;

import android.util.DisplayMetrics;
import android.view.View;
import com.tp.adx.sdk.InnerBannerMgr;
import com.tp.adx.sdk.util.InnerLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class s implements Runnable {
    public final /* synthetic */ InnerBannerMgr a;

    public s(InnerBannerMgr r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        InnerBannerMgr r0 = this.a;
        if ((r0.i instanceof com.tp.adx.sdk.ui.c) == false) goto L6;
        DisplayMetrics r1 = r0.h.getResources().getDisplayMetrics();
        String r2 = r1.widthPixels + "," + r1.heightPixels;
        int[] r3 = new int[2];
        View r4 = this.a.h.getRootView();
        r4.getLocationOnScreen(r3);
        String r5 = r3[0] + "," + r3[1] + "," + r4.getWidth() + "," + r4.getHeight();
        this.a.h.getLocationOnScreen(r3);
        String r6 = r3[0] + "," + r3[1] + "," + this.a.h.getWidth() + "," + this.a.h.getHeight();
        this.a.i.getLocationOnScreen(r3);
        String r7 = r3[0] + "," + r3[1] + "," + this.a.i.getWidth() + "," + this.a.i.getHeight();
        com.tp.adx.sdk.ui.c r8 = (com.tp.adx.sdk.ui.c) this.a.i;
        r8.getClass();
        r8.c("mraidbridge.setSupports(false,false,false,false,false)");
        StringBuilder r9 = new StringBuilder();
        r9.append("handlePageLoad viewable: ");
        r9.append(r8.d);
        InnerLog.i(r9.toString());
        boolean r10 = r8.d;
        StringBuilder r11 = b.a("mraidbridge.setPlacementType(");
        r11.append(JSONObject.quote("inline"));
        r11.append(")");
        r8.c(r11.toString());
        r8.c("mraidbridge.fireReadyEvent()");
        r8.c("mraidbridge.setIsViewable(" + r10 + ")");
        r8.c("mraidbridge.setState(" + JSONObject.quote("expanded") + ")");
        r8.c("mraidbridge.setScreenSize(" + r2 + ");mraidbridge.setMaxSize(" + r5 + ");mraidbridge.setCurrentPosition(" + r7 + ");mraidbridge.setDefaultPosition(" + r6 + ")");
        StringBuilder r12 = new StringBuilder();
        r12.append("mraidbridge.notifySizeChangeEvent(");
        r12.append(r7);
        r12.append(")");
        r8.c(r12.toString());
        StringBuilder r13 = new StringBuilder();
        r13.append("mraidbridge.setState(");
        r13.append(JSONObject.quote("default"));
        r13.append(")");
        r8.c(r13.toString());
        r8.c("mraidbridge.notifyReadyEvent();");
        return;
    }
}
