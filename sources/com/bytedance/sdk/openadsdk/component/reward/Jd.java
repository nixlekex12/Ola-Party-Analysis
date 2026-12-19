package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.content.f;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class Jd {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Jd pvs;
    private final Map<cR, Long> Jd;
    private final Context icD;
    private final Ju vG;

    interface pvs<T> {
        void pvs(boolean r1, T r2);
    }

    private Jd(Context r2) {
        this.Jd = Collections.synchronizedMap(new HashMap());
        if (r2 != null) goto L5;
        Context r3 = mnm.pvs();
    L6:
        this.icD = r3;
        this.vG = new Ju("sp_full_screen_video");
        return;
    L5:
        r3 = r2.getApplicationContext();
        goto L6
    }

    private boolean icD(cR r6) {
        if (r6 != null) goto L5;
    L16:
        return false;
    L5:
        if (rCZ.qh(r6) == false) goto L7;
        return true;
    L7:
        com.bykv.vk.openvk.component.video.api.vG.icD r1 = r6.od();
        if (r1 == null) goto L16;
        if (Build.VERSION.SDK_INT < 23) goto L12;
        return true;
    L12:
        if (TextUtils.isEmpty(pvs(r1.qh(), r1.IP(), r6.LHy())) == true) goto L14;
        return true;
    L14:
        return false;
    }

    public static Jd pvs(Context r2) {
        if (pvs != null) goto L15;
        monitor-enter(Jd.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new Jd(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(Jd.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    private File pvs(String r2, int r3) {
        return new File(CacheDirFactory.getICacheDir(r3).pvs(), r2);
    }

    static /* synthetic */ void pvs(Jd r0, boolean r1, cR r2, long r3, String r5) {
        r0.pvs(r1, r2, r3, r5);
    }

    private void pvs(final boolean r15, final cR r16, final long r17, String r19) {
        Long r0 = this.Jd.remove(r16);
        if (r0 != null) goto L5;
        final long r4 = 0;
    L6:
        if (r15 == false) goto L8;
        String r1 = "load_video_success";
    L9:
        final String r11 = r1;
        if (r15 == true) goto L13;
        if (r19 == null) goto L13;
        final String r8 = r19;
    L14:
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs(r11, false, new AnonymousClass3(this, r15, r16, r4, r17, r8, r11));
        return;
    L13:
        r8 = null;
        goto L14
    L8:
        r1 = "load_video_error";
        goto L9
    L5:
        r4 = SystemClock.elapsedRealtime() - r0.longValue();
        goto L6
    }

    public com.bytedance.sdk.openadsdk.core.model.pvs icD(String r7) {
        long r0 = this.vG.icD(r7);
        boolean r2 = this.vG.vG(r7);
        if ((System.currentTimeMillis() - r0) >= 10500000) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L28;
        if (r2 == true) goto L28;
        String r8 = this.vG.pvs(r7);     // Catch: Exception -> L29
        if (TextUtils.isEmpty(r8) == true) goto L28;
        JSONObject r3 = new JSONObject(r8);     // Catch: Exception -> L29
        if (r3.has("creatives") == false) goto L14;
        com.bytedance.sdk.openadsdk.core.model.pvs r9 = com.bytedance.sdk.openadsdk.core.model.pvs.icD(r3);     // Catch: Exception -> L29
    L15:
        if (r9 == null) goto L28;
        if (r9.Jd() == false) goto L28;
        Iterator<cR> r4 = r9.vG().iterator();     // Catch: Exception -> L29
    L21:
        if (r4.hasNext() == false) goto L25;
        if (icD(r4.next()) == true) goto L21;
        r4.remove();     // Catch: Exception -> L29
        goto L21
    L25:
        if (r9.Jd() == false) goto L28;
        return r9;
    L14:
        cR r10 = com.bytedance.sdk.openadsdk.core.icD.pvs(r3);     // Catch: Exception -> L29
        com.bytedance.sdk.openadsdk.core.model.pvs r5 = new com.bytedance.sdk.openadsdk.core.model.pvs();     // Catch: Exception -> L29
        r5.pvs(r10);     // Catch: Exception -> L29
        r9 = r5;
    L28:
        return null;
    L5:
        r1 = false;
        goto L7
    }

    public String pvs(cR r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.od() != null) goto L6;
        return null;
    L6:
        if (TextUtils.isEmpty(r3.od().qh()) == false) goto L9;
        return null;
    L9:
        return pvs(r3.od().qh(), r3.od().IP(), r3.LHy());
    }

    public String pvs(String r5, String r6, int r7) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return null;
    L6:
        if (TextUtils.isEmpty(r6) == false) goto L8;
        r6 = com.bytedance.sdk.component.utils.NB.pvs(r5);
    L8:
        File r8 = pvs(r6, r7);
        if (r8 != null) goto L11;
    L18:
        return null;
    L11:
        if (r8.exists() == false) goto L18;
        if (r8.isFile() == false) goto L18;
        if (r8.length() <= 0) goto L18;
        return r8.getAbsolutePath();
    }

    public void pvs() {
        int r0 = 0;
        int r1 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L46
        if (com.bytedance.sdk.openadsdk.core.so.NB("sp_full_screen_video") == false) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L9;
        String r3 = "files";
    L11:
        if (r1 < 24) goto L13;
        File r4 = new File(f.a(this.icD), r3);     // Catch: Throwable -> L46
    L15:
        if (r4.exists() == false) goto L51;
        if (r4.isDirectory() == false) goto L51;
        File[] r5 = r4.listFiles(new AnonymousClass1(this));     // Catch: Throwable -> L46
        if (r5 == null) goto L51;
        int r6 = r5.length;     // Catch: Throwable -> L46
        int r7 = 0;
    L21:
        if (r7 >= r6) goto L51;
        File r8 = r5[r7];     // Catch: Throwable -> L46
        if (r2 == true) goto L53;
        String r9 = r8.getName().replace(".xml", "");     // Catch: Throwable -> L45
        if (Build.VERSION.SDK_INT < 24) goto L28;
        a.a(this.icD, r9);     // Catch: Throwable -> L45
    L30:
        r7 = r7 + 1;
        goto L21
    L28:
        this.icD.getSharedPreferences(r9, 0).edit().clear().apply();     // Catch: Throwable -> L45
    L53:
        com.bytedance.sdk.component.utils.sUS.vG(r8);     // Catch: Throwable -> L45
        goto L30
    L13:
        r4 = new File(this.icD.getDatabasePath("1").getParentFile().getParentFile(), r3);     // Catch: Throwable -> L46
        goto L15
    L9:
        r3 = "shared_prefs";
        goto L11
    L6:
        r2 = false;
    L51:
        File r10 = this.icD.getCacheDir();     // Catch: Throwable -> L48
        if (r10 != null) goto L34;
        return;
    L34:
        if (r10.exists() == true) goto L36;
        return;
    L36:
        if (r10.isDirectory() == false) goto L62;
        File[] r11 = r10.listFiles(new AnonymousClass2(this));     // Catch: Throwable -> L48
        if (r11 == null) goto L63;
        int r12 = r11.length;     // Catch: Throwable -> L48
    L40:
        if (r0 >= r12) goto L65;
        com.bytedance.sdk.component.utils.sUS.vG(r11[r0]);     // Catch: Throwable -> L47
    L43:
        r0 = r0 + 1;
        goto L40
    L65:
        return;
    L63:
        return;
    L62:
        return;
    }

    public void pvs(AdSlot r2, com.bytedance.sdk.openadsdk.core.model.pvs r3) {
        if (r3 == null) goto L12;
        if (r2 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2.getBidAdm()) == false) goto L14;
        String r4 = r2.getCodeId();     // Catch: Throwable -> L9
        this.vG.pvs(r4, r3.kj().toString());     // Catch: Throwable -> L9
        return;
    L15:
        return;
    L14:
        return;
    }

    public void pvs(final cR r9, final pvs<Object> r10) {
        this.Jd.put(r9, Long.valueOf(SystemClock.elapsedRealtime()));
        if (r9.od() != null) goto L5;
    L9:
        if (r10 == null) goto L11;
        r10.pvs(false, null);
    L11:
        pvs(false, r9, -1, null);
        return;
    L5:
        if (TextUtils.isEmpty(r9.od().qh()) == true) goto L9;
        String r0 = r9.od().qh();
        File r1 = pvs(r9.od().IP(), r9.LHy());
        com.bytedance.sdk.component.yiw.icD.pvs r2 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().Jd();
        r2.icD(r0);
        r2.pvs(r1.getParent(), r1.getName());
        r2.pvs(new AnonymousClass4(this, r10, r9));
    }

    public void pvs(String r2) {
        this.vG.Jd(r2);
    }
}
