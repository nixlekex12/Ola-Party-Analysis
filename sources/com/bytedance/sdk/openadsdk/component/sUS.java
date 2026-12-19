package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.so.so;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.bNS;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.ny;
import com.bytedance.sdk.openadsdk.core.model.uc;
import com.bytedance.sdk.openadsdk.core.vA;
import com.bytedance.sdk.openadsdk.utils.Ju;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.gA;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sUS {
    private static volatile sUS pvs;
    private final Context Jd;
    private final Map<String, AtomicInteger> NB;
    private final com.bytedance.sdk.openadsdk.pvs.icD icD;
    private final vA<com.bytedance.sdk.openadsdk.icD.pvs> vG;

    public interface Jd {
        void pvs(Bitmap r1);
    }

    public interface icD {
        void pvs();

        void pvs(@Nullable com.bytedance.sdk.openadsdk.qh.pvs.icD r1);
    }

    private class pvs extends so {
        private final com.bytedance.sdk.openadsdk.component.NB.pvs icD;
        final /* synthetic */ sUS pvs;

        public pvs(sUS r1, com.bytedance.sdk.openadsdk.component.NB.pvs r2) {
            this.pvs = r1;
            super("App Open Ad Write Cache");
            this.icD = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad_materialMeta", "material" + this.icD.pvs(), com.bytedance.sdk.component.utils.pvs.pvs(this.icD.icD().wjr()).toString());     // Catch: Throwable -> L4
            return;
        }
    }

    interface vG {
        void pvs();

        void pvs(int r1, String r2);
    }

    private sUS(Context r4) {
        this.NB = new ConcurrentHashMap();
        if (r4 == null) goto L5;
        Context r5 = r4.getApplicationContext();
    L6:
        this.Jd = r5;
        this.icD = new com.bytedance.sdk.openadsdk.pvs.icD(10, 8, true);
        this.vG = mnm.vG();
        return;
    L5:
        r5 = mnm.pvs();
        goto L6
    }

    private void icD(AdSlot r3) {
        AtomicInteger r0 = this.NB.get(r3.getCodeId());
        if (r0 != null) goto L5;
        r0 = new AtomicInteger(0);
    L6:
        this.NB.put(r3.getCodeId(), r0);
        return;
    L5:
        r0.decrementAndGet();
        goto L6
    }

    private void icD(com.bytedance.sdk.openadsdk.component.NB.pvs r2) {
        ae.pvs(new pvs(this, r2), 5);
    }

    static /* synthetic */ void icD(sUS r0, cR r1, AdSlot r2, ny r3) {
        r0.icD(r1, r2, r3);
    }

    private void icD(@NonNull final cR r8, final AdSlot r9, final ny r10) {
        final int r2 = r8.yTz();
        pvs(r8, r10, new AnonymousClass5(this, r2, r8, r10, r9));
    }

    public static sUS pvs(Context r2) {
        if (pvs != null) goto L15;
        monitor-enter(sUS.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new sUS(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(sUS.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    static /* synthetic */ void pvs(sUS r0, AdSlot r1) {
        r0.icD(r1);
    }

    static /* synthetic */ void pvs(sUS r0, cR r1, AdSlot r2, ny r3) {
        r0.pvs(r1, r2, r3);
    }

    private void pvs(@NonNull final cR r8, final AdSlot r9, final ny r10) {
        final int r2 = r8.yTz();
        pvs(r8, r9, r10, new AnonymousClass4(this, r2, r8, r10, r9));
    }

    public static void pvs(cR r1, Jd r2) {
        pvs(r1, r2, 0);
    }

    public static void pvs(cR r3, final Jd r4, final int r5) {
        String r0 = r3.od().Wyp();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r0).pvs(r3.od().vG()).icD(r3.od().icD()).NB(Pj.Jd(mnm.pvs())).Jd(Pj.vG(mnm.pvs())).vG(2).pvs(new AnonymousClass2(r5)).pvs(new com.bytedance.sdk.openadsdk.sUS.icD(r3, r0, new AnonymousClass1(r4)));
    }

    private int vG(AdSlot r6) {
        if (com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad", "material_expiration_time" + r6.getCodeId(), -1) != (-1)) goto L6;
        return 0;
    L6:
        return 1;
    }

    public boolean Jd(int r3) {
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad", "image_has_cached".concat(String.valueOf(r3)), false);
    }

    @Nullable
    public cR NB(int r10) {
        long r0 = com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad", "material_expiration_time".concat(String.valueOf(r10)), -1);
        cR r4 = sUS(r10);
        if ((System.currentTimeMillis() / 1000) >= r0) goto L6;
        if (r4 == null) goto L6;
        return r4;
    L6:
        if (r4 == null) goto L8;
    L9:
        yiw(r10);
        if (r4 == null) goto L15;
        com.bytedance.sdk.openadsdk.component.Jd.pvs.pvs(r4);
        return null;
    L15:
        return null;
    L8:
        if (r0 != (-1)) goto L9;
        return null;
    }

    public String icD() {
        String r0 = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L5;
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        String r2 = "/openad_image_cache/";
    L6:
        r1.append(r2);
        return r1.toString();
    L5:
        r1 = new StringBuilder();
        r1.append(r0);
        r2 = "//openad_image_cache/";
        goto L6
    }

    public boolean icD(int r3) {
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad", "video_has_cached".concat(String.valueOf(r3)), false);
    }

    public boolean icD(cR r3) {
        if (r3 != null) goto L5;
    L13:
        return false;
    L5:
        if (r3.BSi() == null) goto L13;
        if (r3.BSi().size() == 0) goto L13;
        if (TextUtils.isEmpty(r3.BSi().get(0).pvs()) == true) goto L13;
        bNS r4 = r3.BSi().get(0);
        String r0 = r4.yiw();
        return pvs(r4.pvs(), r0);
    }

    @Nullable
    public String pvs(cR r4) {
        if (r4 != null) goto L5;
    L18:
        return null;
    L5:
        if (r4.od() == null) goto L18;
        if (TextUtils.isEmpty(r4.od().qh()) == true) goto L18;
        String r1 = r4.od().qh();
        String r5 = r4.od().IP();
        if (TextUtils.isEmpty(r5) == false) goto L12;
        r5 = com.bytedance.sdk.component.utils.NB.pvs(r1);
    L12:
        File r6 = com.bytedance.sdk.openadsdk.component.yiw.pvs.pvs(r5);
        if (r6.exists() == false) goto L18;
        if (r6.isFile() == false) goto L18;
        return r6.getAbsolutePath();
    }

    public void pvs() {
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad_materialMeta");     // Catch: Throwable -> L17
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad");     // Catch: Throwable -> L17
    L22:
        File r0 = this.Jd.getCacheDir();     // Catch: Throwable -> L19
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.exists() == true) goto L8;
        return;
    L8:
        if (r0.isDirectory() == false) goto L29;
        File[] r1 = r0.listFiles(new AnonymousClass8(this));     // Catch: Throwable -> L19
        if (r1 == null) goto L30;
        int r2 = r1.length;     // Catch: Throwable -> L19
        int r3 = 0;
    L12:
        if (r3 >= r2) goto L32;
        com.bytedance.sdk.component.utils.sUS.vG(r1[r3]);     // Catch: Throwable -> L18
    L15:
        r3 = r3 + 1;
        goto L12
    L32:
        return;
    L30:
        return;
    L29:
        return;
    }

    public void pvs(int r3) {
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad", "video_has_cached".concat(String.valueOf(r3)), Boolean.TRUE);
    }

    public void pvs(final AdSlot r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r6.getBidAdm()) == false) goto L15;
        AtomicInteger r0 = this.NB.get(r6.getCodeId());
        if (r0 != null) goto L10;
        r0 = new AtomicInteger(0);
    L10:
        if ((r0.get() + vG(r6)) <= 0) goto L12;
        return;
    L12:
        r0.incrementAndGet();
        this.NB.put(r6.getCodeId(), r0);
        final ny r1 = new ny();
        r1.pvs(gA.pvs());
        uc r2 = new uc();
        r2.Wyp = r1;
        r2.Jd = 2;
        r2.so = 2;
        this.vG.pvs(r6, r2, 3, new AnonymousClass3(this, r6, r1));
        return;
    }

    public void pvs(com.bytedance.sdk.openadsdk.component.NB.pvs r5) {
        if (r5.icD() == null) goto L6;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad", "material_expiration_time" + r5.pvs(), Long.valueOf(r5.icD().elv()));
        icD(r5);
        return;
    }

    public void pvs(@NonNull final cR r17, AdSlot r18, final ny r19, final vG r20) {
        final gA r11 = gA.pvs();
        final int r12 = r17.yTz();
        com.bykv.vk.openvk.component.video.api.vG.icD r0 = r17.od();
        String r1 = r0.qh();
        String r2 = r0.IP();
        if (TextUtils.isEmpty(r2) == false) goto L5;
        r2 = com.bytedance.sdk.component.utils.NB.pvs(r1);
    L5:
        final File r7 = com.bytedance.sdk.openadsdk.component.yiw.pvs.pvs(r2);
        if (r7.exists() == false) goto L13;
        com.bytedance.sdk.openadsdk.component.yiw.pvs.pvs(r7);
        pvs(r12);
        long r3 = r11.vG();
        if (r19 == null) goto L10;
        r19.pvs(r3);
        r19.pvs(1);
    L10:
        r20.pvs();
        pvs(r17, null);
        return;
    L13:
        if (mnm.Jd().CvL(String.valueOf(r12)) == true) goto L15;
    L18:
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r6 = cR.pvs(r7.getParent(), r17);
        r6.pvs("material_meta", r17);
        r6.pvs("ad_slot", r18);
        com.bytedance.sdk.openadsdk.core.video.Jd.pvs.pvs(r6, new AnonymousClass6(this, r12, r11, r17, r19, r20, r7));
        if (Build.VERSION.SDK_INT >= 23) goto L25;
        pvs(new File(com.bykv.vk.openvk.component.video.api.vG.pvs().getCacheDir(), "proxy_cache"));
        pvs(r12);
        long r4 = r11.vG();
        com.bytedance.sdk.openadsdk.component.Jd.pvs.icD(r17, r4, true);
        if (r19 == null) goto L23;
        r19.pvs(r4);
        r19.pvs(2);
    L23:
        r20.pvs();
        pvs(r17, null);
        return;
    L25:
        return;
    L15:
        if (com.bytedance.sdk.component.utils.mnm.Jd(mnm.pvs()) == true) goto L18;
        r20.pvs(100, "OnlyWifi");
    }

    public void pvs(final cR r13, final ny r14, final icD r15) {
        final gA r3 = gA.pvs();
        final int r2 = r13.yTz();
        bNS r0 = r13.BSi().get(0);
        String r1 = r0.yiw();
        String r4 = r0.pvs();
        int r7 = r0.icD();
        int r8 = r0.vG();
        if (TextUtils.isEmpty(r1) == false) goto L5;
        String r5 = com.bytedance.sdk.component.utils.NB.pvs(r4);
    L7:
        if (TextUtils.isEmpty(r5) == false) goto L11;
        if (r15 == null) goto L20;
        r15.pvs();
        return;
    L20:
        return;
    L11:
        File r9 = com.bytedance.sdk.openadsdk.component.yiw.pvs.icD(r5);
        if (pvs(r4, r1) == false) goto L18;
        vG(r2);
        long r6 = r3.vG();
        if (r14 == null) goto L16;
        r14.pvs(r6);
        r14.pvs(1);
    L16:
        r15.pvs(null);
        return;
    L18:
        Ju.pvs(new com.bytedance.sdk.openadsdk.qh.pvs(r4, r0.yiw()), r7, r8, new AnonymousClass7(this, r2, r3, r13, r14, r15), r9.getParent());
        return;
    L5:
        r5 = r1;
        goto L7
    }

    public void pvs(File r3) {
        this.icD.pvs(r3);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAppOpenAdCacheManager", "trimFileCache fail", e);
    }

    public boolean pvs(String r7, String r8) {
    L24:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAppOpenAdCacheManager", e.getMessage());
        return false;
    L4:
        if (TextUtils.isEmpty(r8) == false) goto L6;
        r8 = com.bytedance.sdk.component.utils.NB.pvs(r7);     // Catch: Exception -> L24
    L6:
        File r2 = com.bytedance.sdk.openadsdk.component.yiw.pvs.icD(r8);     // Catch: Exception -> L24
        InputStream r3 = com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r7, r8);     // Catch: Exception -> L24
        if (r3 != null) goto L29;
        boolean r4 = false;
    L15:
        if (r4 == true) goto L23;
        if (com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r7, r8, r2.getParent()) == true) goto L31;
        if (new File(r2.getPath() + ".0").exists() == false) goto L23;
        return true;
    L31:
        return true;
    L23:
        return r4;
    L29:
        r3.close();     // Catch: IOException -> L11 Exception -> L24
    L13:
        r4 = true;
        goto L15
    L11:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAppOpenAdCacheManager", e.getMessage());     // Catch: Exception -> L24
        goto L13
    }

    @Nullable
    public cR sUS(int r4) {
        String r5 = com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD("tt_openad_materialMeta", "material".concat(String.valueOf(r4)), null);
        if (TextUtils.isEmpty(r5) == false) goto L18;
    L15:
        return null;
    L18:
        String r6 = com.bytedance.sdk.component.utils.pvs.vG(new JSONObject(r5).optString(CrashHianalyticsData.MESSAGE));     // Catch: JSONException -> L6
    L9:
        if (TextUtils.isEmpty(r6) == true) goto L15;
        cR r7 = com.bytedance.sdk.openadsdk.core.icD.pvs(new JSONObject(r6));     // Catch: JSONException -> L13
        if (r7 == null) goto L15;
        return r7;
    L13:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAppOpenAdCacheManager", e.getMessage());
    L6:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAppOpenAdCacheManager", e.getMessage());
        r6 = null;
        goto L9
    }

    public void vG(int r3) {
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad", "image_has_cached".concat(String.valueOf(r3)), Boolean.TRUE);
    }

    public void yiw(int r4) {
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad_materialMeta", "material".concat(String.valueOf(r4)));
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad", "material_expiration_time".concat(String.valueOf(r4)));
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad", "video_has_cached".concat(String.valueOf(r4)));
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_openad", "image_has_cached".concat(String.valueOf(r4)));
    }
}
