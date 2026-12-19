package com.tp.ads;

import android.util.Log;
import com.tp.vast.VastAbsoluteProgressTracker;
import com.tp.vast.VastCompanionAdConfig;
import com.tp.vast.VastFractionalProgressTracker;
import com.tp.vast.VastManager;
import com.tp.vast.VastTracker;
import com.tp.vast.VastVideoConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class h0 {
    public static h0 a;

    public h0() {
    }

    public static h0 a() {
        if (a != null) goto L6;
        a = new h0();
    L6:
        return a;
    }

    public final void b(float r5, ArrayList<VastFractionalProgressTracker> r6, VastVideoConfig r7) {
        int r0 = 0;
    L4:
        if (r0 >= r6.size()) goto L11;
        VastFractionalProgressTracker r1 = r6.get(r0);
        if (r1 == null) goto L10;
        if (r1.getTrackingFraction() != r5) goto L10;
        StringBuilder r2 = b.a("sendProgressNotification ");
        r2.append(r1.getTrackingFraction());
        r2.append(" = ");
        r2.append(r1.getContent());
        Log.i("InnerVastNotification", r2.toString());
        g0.d(r1.getContent(), VastManager.getVastNetworkMediaUrl(r7));
    L10:
        r0 = r0 + 1;
        goto L4
    }

    public void c(int r5, VastVideoConfig r6) {
        Log.i("InnerVastNotification", "sendProgressNotification = " + r5);
        if (r6 != null) goto L5;
        return;
    L5:
        int r0 = 0;
        if (r5 != 0) goto L15;
        ArrayList<VastAbsoluteProgressTracker> r7 = r6.getAbsoluteTrackers();
        if (r7 != null) goto L10;
        return;
    L10:
        if (r7.size() <= 0) goto L44;
        StringBuilder r2 = b.a("sendProgressNotification start = ");
        r2.append(r7.get(0).getContent());
        Log.i("InnerVastNotification", r2.toString());
        g0.d(r7.get(0).getContent(), VastManager.getVastNetworkMediaUrl(r6));
        return;
    L44:
        return;
    L15:
        if (r5 != 100) goto L21;
        ArrayList<VastTracker> r8 = r6.getCompleteTrackers();
        if (r8 != null) goto L19;
        return;
    L19:
        if (r0 >= r8.size()) goto L51;
        Log.i("InnerVastNotification", "sendProgressNotification complete i = " + r0 + " url = " + r8.get(r0).getContent());
        g0.d(r8.get(r0).getContent(), VastManager.getVastNetworkMediaUrl(r6));
        r0 = r0 + 1;
        goto L19
    L51:
        return;
    L21:
        ArrayList<VastFractionalProgressTracker> r1 = r6.getFractionalTrackers();
        if (r1 != null) goto L24;
        return;
    L24:
        if (r1.size() > 0) goto L27;
        return;
    L27:
        if (r5 != 25) goto L33;
        if (r1.size() <= 0) goto L33;
        float r9 = 0.25f;
    L31:
        b(r9, r1, r6);
        return;
    L33:
        if (r5 != 50) goto L38;
        if (r1.size() <= 1) goto L38;
        r9 = 0.5f;
    L38:
        if (r5 == 75) goto L40;
        return;
    L40:
        if (r1.size() <= 2) goto L49;
        r9 = 0.75f;
        goto L31
    }

    public void d(VastVideoConfig r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        Set<VastCompanionAdConfig> r0 = r6.getVastCompanionAdConfigs();
        if (r0 == null) goto L17;
        Iterator<VastCompanionAdConfig> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L25;
        VastCompanionAdConfig r2 = r1.next();
        if (r2 == null) goto L8;
        List<VastTracker> r3 = r2.getClickTrackers();
        if (r3 == null) goto L8;
        int r4 = 0;
    L15:
        if (r4 >= r3.size()) goto L8;
        Log.i("InnerVastNotification", "sendCompanionClickNotification companionClick i = " + r4 + " url = " + r3.get(r4).getContent());
        g0.d(r3.get(r4).getContent(), VastManager.getVastNetworkMediaUrl(r6));
        r4 = r4 + 1;
        goto L15
    L25:
        return;
    }

    public void e(VastVideoConfig r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        Set<VastCompanionAdConfig> r0 = r6.getVastCompanionAdConfigs();
        if (r0 == null) goto L17;
        Iterator<VastCompanionAdConfig> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L25;
        VastCompanionAdConfig r2 = r1.next();
        if (r2 == null) goto L8;
        List<VastTracker> r3 = r2.getCreativeViewTrackers();
        if (r3 == null) goto L8;
        int r4 = 0;
    L15:
        if (r4 >= r3.size()) goto L8;
        Log.i("InnerVastNotification", "sendCompanionImpNotification companionImp i = " + r4 + " url = " + r3.get(r4).getContent());
        g0.d(r3.get(r4).getContent(), VastManager.getVastNetworkMediaUrl(r6));
        r4 = r4 + 1;
        goto L15
    L25:
        return;
    }

    public void f(VastVideoConfig r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        ArrayList<VastTracker> r0 = r5.getPauseTrackers();
        if (r0 == null) goto L10;
        int r1 = 0;
    L8:
        if (r1 >= r0.size()) goto L12;
        Log.i("InnerVastNotification", "sendPauseNotification pause i = " + r1 + " url = " + r0.get(r1).getContent());
        g0.d(r0.get(r1).getContent(), VastManager.getVastNetworkMediaUrl(r5));
        r1 = r1 + 1;
        goto L8
    L12:
        return;
    }

    public void g(VastVideoConfig r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        ArrayList<VastTracker> r0 = r5.getResumeTrackers();
        if (r0 == null) goto L10;
        int r1 = 0;
    L8:
        if (r1 >= r0.size()) goto L12;
        Log.i("InnerVastNotification", "sendResumeNotification resume i = " + r1 + " url = " + r0.get(r1).getContent());
        g0.d(r0.get(r1).getContent(), VastManager.getVastNetworkMediaUrl(r5));
        r1 = r1 + 1;
        goto L8
    L12:
        return;
    }

    public void h(VastVideoConfig r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        ArrayList<VastTracker> r0 = r5.getSkipTrackers();
        if (r0 == null) goto L10;
        int r1 = 0;
    L8:
        if (r1 >= r0.size()) goto L12;
        Log.i("InnerVastNotification", "sendSkipNotification skip i = " + r1 + " url = " + r0.get(r1).getContent());
        g0.d(r0.get(r1).getContent(), VastManager.getVastNetworkMediaUrl(r5));
        r1 = r1 + 1;
        goto L8
    L12:
        return;
    }
}
