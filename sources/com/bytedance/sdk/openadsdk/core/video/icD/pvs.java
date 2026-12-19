package com.bytedance.sdk.openadsdk.core.video.icD;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.NB;
import com.bytedance.sdk.component.utils.bNS;
import com.bytedance.sdk.component.utils.sUS;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static volatile pvs pvs;
    private final Map<String, JSONObject> Jd;
    private final AtomicBoolean NB;
    private String icD;
    private final Set<String> sUS;
    private final Map<cR, icD> vG;
    private final Map<String, String> yiw;

    private static class icD {
        long Jd;
        long icD;
        long pvs;
        long vG;

        private icD() {
        }

        /* synthetic */ icD(AnonymousClass1 r1) {
            this();
        }

        public icD Jd(long r1) {
            this.Jd = r1;
            return this;
        }

        public long icD() {
            return this.Jd - this.vG;
        }

        public icD icD(long r1) {
            this.icD = r1;
            return this;
        }

        public long pvs() {
            return this.icD - this.pvs;
        }

        public icD pvs(long r1) {
            this.pvs = r1;
            return this;
        }

        public icD vG(long r1) {
            this.vG = r1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.icD.pvs$pvs, reason: collision with other inner class name */
    public interface InterfaceC0246pvs {
    }

    private pvs() {
        this.vG = Collections.synchronizedMap(new HashMap());
        this.Jd = Collections.synchronizedMap(new HashMap());
        this.NB = new AtomicBoolean(false);
        this.sUS = Collections.synchronizedSet(new HashSet());
        this.yiw = Collections.synchronizedMap(new HashMap());
    }

    private String Jd() {
        if (TextUtils.isEmpty(this.icD) == false) goto L12;
        File r1 = new File(mnm.pvs().getCacheDir(), "playable");     // Catch: Throwable -> L9
        if (r1.exists() == true) goto L7;
        r1.mkdirs();     // Catch: Throwable -> L9
    L7:
        this.icD = r1.getAbsolutePath();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        Ju.pvs("PlayableCache", "init root path error: ".concat(String.valueOf(th)));
    L12:
        return this.icD;
    }

    static /* synthetic */ Set Jd(pvs r0) {
        return r0.sUS;
    }

    private void Jd(File r2) {
        NB(r2);
        so.icD().IP().pvs(r2);     // Catch: Throwable -> L5
        return;
    }

    static /* synthetic */ Map NB(pvs r0) {
        return r0.vG;
    }

    private void NB(File r3) {
        if (r3.exists() == true) goto L5;
        return;
    L5:
        if (r3.setLastModified(System.currentTimeMillis()) == true) goto L12;
        r3.renameTo(r3);     // Catch: Throwable -> L8
        r3.lastModified();     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }

    static /* synthetic */ File icD(pvs r0, File r1) {
        return r0.pvs(r1);
    }

    static /* synthetic */ Map icD(pvs r0) {
        return r0.yiw;
    }

    private boolean icD(File r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (r2.exists() == true) goto L6;
        return false;
    L6:
        if (r2.isFile() == true) goto L8;
        return false;
    L8:
        if (r2.canRead() == false) goto L15;
        return true;
    L15:
        return false;
    }

    public static pvs pvs() {
        if (pvs != null) goto L15;
        monitor-enter(pvs.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new pvs();     // Catch: Throwable -> L11
    L9:
        monitor-exit(pvs.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    static /* synthetic */ File pvs(pvs r0, File r1) {
        return r0.vG(r1);
    }

    private File pvs(File r4) {
        File r0 = new File(r4, "tt_open_ad_sdk_check_res.dat");
        if (icD(r0) == false) goto L6;
        return r0;
    L6:
        return new File(r4, "tt_open_ad_sdk_check_res.dat");
    }

    static /* synthetic */ String pvs(pvs r0) {
        return r0.vG();
    }

    private String pvs(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        return null;
    L6:
        String[] r0 = r6.split("\\?");
        if (r0 == null) goto L21;
        if (r0.length != 2) goto L21;
        String r3 = r0[0];
        if (r3 != null) goto L13;
    L15:
        String r4 = r0[0];
        if (r4 == null) goto L21;
        if (r4.endsWith("index.html") == false) goto L21;
        r6 = r0[0];
        goto L21
    L13:
        if (r3.endsWith("/") == false) goto L15;
        r6 = r6.substring(0, r0.length - 1);
    L21:
        return r6.replace("index.html", "");
    }

    static /* synthetic */ JSONObject pvs(pvs r0, File r1, boolean r2) {
        return r0.pvs(r1, r2);
    }

    private JSONObject pvs(File r4, boolean r5) {
        if (icD(r4) == false) goto L20;
        byte[] r0 = sUS.Jd(r4);     // Catch: Throwable -> L22
        if (r0 != null) goto L7;
        return null;
    L7:
        if (r0.length > 0) goto L9;
        return null;
    L9:
        if (TextUtils.equals(r4.getName(), "tt_open_ad_sdk_check_res.dat") == false) goto L11;
        String r1 = com.bytedance.sdk.component.utils.pvs.vG(new String(r0));     // Catch: Throwable -> L22
    L13:
        if (TextUtils.isEmpty(r1) == true) goto L27;
        JSONObject r2 = new JSONObject(r1);     // Catch: Throwable -> L22
        if (r5 == true) goto L17;
    L19:
        return r2;
    L17:
        if (r2.length() <= 0) goto L19;
        this.Jd.put(r4.getParentFile().getName(), r2);     // Catch: Throwable -> L22
    L27:
        return null;
    L11:
        r1 = com.bytedance.sdk.component.Jd.pvs.icD(new String(r0), com.bytedance.sdk.openadsdk.core.pvs.icD());     // Catch: Throwable -> L22
        goto L13
    L20:
        return null;
    L28:
        return null;
    }

    private void pvs(final InterfaceC0246pvs r2, final boolean r3) {
        ae.pvs(new AnonymousClass3(this, r2, r3));
    }

    static /* synthetic */ void pvs(pvs r0, InterfaceC0246pvs r1, boolean r2) {
        r0.pvs(r1, r2);
    }

    private boolean pvs(String r3, String r4, File r5) {
        if (r5 != null) goto L5;
    L15:
        return false;
    L5:
        if (r5.exists() == false) goto L15;
        JSONObject r6 = this.Jd.get(r3);
        if (r6 != null) goto L10;
        return true;
    L10:
        String r7 = r6.optString(r4);
        if (r7 == null) goto L15;
        if (r7.equalsIgnoreCase(NB.pvs(r5)) == false) goto L15;
        return true;
    }

    private boolean sUS(File r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (r2.isDirectory() == false) goto L13;
        String[] r3 = r2.list();
        if (r3 != null) goto L8;
        return false;
    L8:
        if (r3.length > 0) goto L10;
        return false;
    L10:
        return Arrays.asList(r3).contains("index.html");
    L13:
        return false;
    }

    private File vG(File r8) {
        if (r8 != null) goto L5;
    L30:
        return null;
    L5:
        if (r8.isDirectory() == false) goto L30;
        File[] r1 = r8.listFiles();
        if (r1 == null) goto L30;
        if (r1.length == 0) goto L30;
        int r2 = r1.length;
        int r3 = 0;
        int r4 = 0;
    L12:
        if (r4 >= r2) goto L21;
        File r5 = r1[r4];
        if (r5 == null) goto L20;
        if (r5.isFile() == false) goto L20;
        if ("index.html".equals(r5.getName()) == false) goto L20;
        return r8;
    L20:
        r4 = r4 + 1;
        goto L12
    L21:
        int r9 = r1.length;
    L22:
        if (r3 >= r9) goto L30;
        File r6 = r1[r3];
        if (r6 == null) goto L29;
        if (r6.isDirectory() == false) goto L29;
        return vG(r6);
    L29:
        r3 = r3 + 1;
        goto L22
    }

    private String vG() {
        File r0 = new File(Jd(), "games");
        if (r0.exists() == true) goto L6;
        r0.mkdirs();
    L6:
        return r0.getAbsolutePath();
    }

    static /* synthetic */ AtomicBoolean vG(pvs r0) {
        return r0.NB;
    }

    static /* synthetic */ void vG(pvs r0, File r1) {
        r0.Jd(r1);
    }

    public void icD() {
        if (this.NB.get() == true) goto L6;
        final String r1 = "PlayableCache_init";
        ae.pvs(new AnonymousClass1(this, r1));
        return;
    }

    public WebResourceResponse pvs(String r8, String r9, String r10) {
    L58:
        th = move-exception;
        Ju.pvs("PlayableCache", "playable intercept error: ", th);
    L60:
        return null;
    L4:
        if (this.NB.get() == true) goto L7;
        return null;
    L7:
        if (TextUtils.isEmpty(r8) == false) goto L9;
    L57:
        return null;
    L9:
        if (TextUtils.isEmpty(r9) == true) goto L57;
        if (TextUtils.isEmpty(r10) == true) goto L57;
        if (r10.startsWith("http://") == true) goto L18;
        if (r10.startsWith("https://") == false) goto L22;
    L18:
        if (r10.contains("?") == false) goto L22;
        r10 = r10.split("\\?")[0];     // Catch: Throwable -> L61
        if (r10.endsWith("/") == false) goto L22;
        r10 = r10.substring(0, r10.length() - 1);     // Catch: Throwable -> L61
    L22:
        String r3 = bNS.pvs(mnm.pvs(), r10);     // Catch: Throwable -> L58
        if (TextUtils.isEmpty(r3) == false) goto L25;
        return null;
    L25:
        String r11 = NB.pvs(r8);     // Catch: Throwable -> L58
        if (TextUtils.isEmpty(r11) == false) goto L28;
        return null;
    L28:
        String r4 = this.yiw.get(r11);     // Catch: Throwable -> L58
        if (TextUtils.isEmpty(r4) == true) goto L31;
        File r5 = new File(r4);     // Catch: Throwable -> L58
    L36:
        if (r5 == null) goto L60;
        if (r5.exists() == false) goto L60;
        String r12 = pvs(r9);     // Catch: Throwable -> L58
        if (TextUtils.isEmpty(r12) == false) goto L42;
        return null;
    L42:
        String r13 = r10.replace(r12, "");     // Catch: Throwable -> L58
        if (TextUtils.isEmpty(r13) == true) goto L57;
        if (r13.startsWith("https://") == true) goto L57;
        if (r13.startsWith("http://") == true) goto L57;
        File r14 = new File(r5, r13);     // Catch: Throwable -> L58
        if (r14.exists() == false) goto L60;
        if (pvs(r11, r13, r14) == false) goto L60;
        if (r14.getCanonicalPath().startsWith(r5.getCanonicalPath()) == false) goto L60;
        return new WebResourceResponse(r3, "utf-8", new FileInputStream(r14));
    L31:
        r5 = vG(new File(vG(), r11));     // Catch: Throwable -> L58
        if (r5 == null) goto L36;
        if (r5.exists() == false) goto L36;
        this.yiw.put(r11, r5.getAbsolutePath());     // Catch: Throwable -> L58
        goto L36
    }

    @SuppressLint({"[ByDesign4.2]BadDomainNameVerifier"})
    public void pvs(final cR r9, final InterfaceC0246pvs r10) {
        AnonymousClass1 r0 = null;
        if (r9 != null) goto L5;
    L28:
        com.bytedance.sdk.openadsdk.core.video.icD.icD.pvs(r9, -701, null);
        pvs(r10, false);
        return;
    L5:
        if (r9.od() == null) goto L28;
        if (TextUtils.isEmpty(r9.od().Ju()) == true) goto L28;
        final String r4 = r9.od().Ju();
        if (this.sUS.contains(r4) == false) goto L12;
        return;
    L12:
        this.vG.put(r9, new icD(r0).pvs(System.currentTimeMillis()));
        com.bytedance.sdk.openadsdk.core.video.icD.icD.pvs(r9);
        String r1 = NB.pvs(r4);
        final File r6 = new File(vG(), r1);
        String r2 = this.yiw.get(r1);
        if (TextUtils.isEmpty(r2) == false) goto L19;
        File r3 = vG(r6);
        if (r3 != null) goto L17;
    L20:
        if (r3 != null) goto L22;
    L31:
        sUS.vG(r6);     // Catch: Throwable -> L30
    L26:
        this.sUS.add(r4);
        File r5 = new File(Jd(), r1 + ".zip");
        com.bytedance.sdk.component.yiw.icD.pvs r7 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().Jd();
        r7.icD(r4);
        r7.pvs(r5.getParent(), r5.getName());
        r7.pvs(7);
        r7.pvs("playable_download");
        r7.pvs(new AnonymousClass2(this, r4, r9, r6, r10));
        return;
    L22:
        if (r3.exists() == false) goto L31;
        com.bytedance.sdk.openadsdk.core.video.icD.icD.pvs(r9, -702, null);
        NB(r6);
        this.vG.remove(r9);
        pvs(r10, true);
        return;
    L17:
        if (r3.exists() == false) goto L20;
        this.yiw.put(r1, r3.getAbsolutePath());
        goto L20
    L19:
        r3 = new File(r2);
        goto L20
    }

    public boolean pvs(cR r4) {
        if (this.NB.get() == true) goto L5;
        return false;
    L5:
        if (r4 != null) goto L7;
    L16:
        return false;
    L7:
        if (r4.od() == null) goto L16;
        if (r4.od().Ju() == null) goto L16;
        String r5 = NB.pvs(r4.od().Ju());     // Catch: Throwable -> L17
        if (this.Jd.get(r5) != null) goto L14;
        return false;
    L14:
        return sUS(new File(vG(), r5));
    }
}
