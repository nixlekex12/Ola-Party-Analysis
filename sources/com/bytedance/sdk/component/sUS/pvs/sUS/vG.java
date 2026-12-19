package com.bytedance.sdk.component.sUS.pvs.sUS;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.sUS.pvs.so;
import com.inmobi.commons.core.configs.CrashConfig;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class vG implements icD {
    private final NB icD;
    private final Context pvs;

    @SuppressLint({"StaticFieldLeak"})
    private class pvs extends com.bytedance.sdk.component.sUS.pvs.NB.NB {
        private final Map<String, String> Jd;
        private final Jd icD;
        final /* synthetic */ vG pvs;
        private final String vG;

        private pvs(vG r1, Jd r2, String r3, Map<String, String> r4) {
            this.pvs = r1;
            super("AdsStats");
            this.icD = r2;
            this.vG = r3;
            this.Jd = r4;
        }

        /* synthetic */ pvs(vG r1, Jd r2, String r3, Map r4, AnonymousClass1 r5) {
            this(r1, r2, r3, r4);
        }

        private String vG(String r6) {
            if (TextUtils.isEmpty(r6) == false) goto L5;
            return r6;
        L5:
            if (r6.contains("{TS}") == false) goto L7;
        L8:
            long r3 = System.currentTimeMillis();
            r6 = r6.replace("{TS}", String.valueOf(r3)).replace("__TS__", String.valueOf(r3));
        L10:
            if (r6.contains("{UID}") == true) goto L14;
            if (r6.contains("__UID__") == true) goto L14;
            return r6;
        L14:
            if (TextUtils.isEmpty(this.vG) == false) goto L16;
            return r6;
        L16:
            return r6.replace("{UID}", this.vG).replace("__UID__", this.vG);
        L7:
            if (r6.contains("__TS__") == false) goto L10;
            goto L8
        }

        String icD(String r5) {
            if (TextUtils.isEmpty(r5) == true) goto L9;
            return r5.replace("[ss_random]", String.valueOf(vG.icD().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
        L10:
            return r5;
        L9:
            return r5;
        }

        boolean pvs(String r2) {
            if (TextUtils.isEmpty(r2) == false) goto L5;
            return false;
        L5:
            if (r2.startsWith("http://") == false) goto L7;
            return true;
        L7:
            if (r2.startsWith("https://") == false) goto L13;
            return true;
        L13:
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.sUS.pvs.NB r1 = so.yiw().mnm();
            if (r1 != null) goto L5;
            return;
        L5:
            if (so.yiw().sUS() != null) goto L8;
            return;
        L8:
            if (r1.vG() == true) goto L11;
            return;
        L11:
            if (pvs(this.icD.icD()) == true) goto L14;
            return;
        L14:
            if (this.icD.Jd() < r1.vG(this.icD.sUS())) goto L61;
            vG.pvs(this.pvs).vG(this.icD);
            return;
        L61:
            r1.Ju();     // Catch: Throwable -> L60
            if (this.icD.qh() == false) goto L21;
            vG.pvs(this.pvs).pvs(this.icD);     // Catch: Throwable -> L60
        L21:
            if (r1.pvs(this.pvs.pvs()) == true) goto L23;
            return;
        L23:
            long r2 = System.currentTimeMillis();     // Catch: Throwable -> L60
            String r0 = this.icD.icD();     // Catch: Throwable -> L60
            if (r1.sUS() != 0) goto L28;
            r0 = vG(this.icD.icD());     // Catch: Throwable -> L60
            if (this.icD.vG() == false) goto L28;
            r0 = icD(r0);     // Catch: Throwable -> L60
        L28:
            com.bytedance.sdk.component.sUS.pvs.NB.vG r4 = r1.Wyp();     // Catch: Throwable -> L60
            if (r4 != null) goto L31;
            return;
        L31:
            r4.pvs("User-Agent", r1.Mxy());     // Catch: Throwable -> L60
            r4.pvs("csj_client_source_from", "1");     // Catch: Throwable -> L60
            if (this.Jd == null) goto L38;
            JSONObject r5 = new JSONObject();     // Catch: Throwable -> L60
            Iterator<Map.Entry<String, String>> r6 = this.Jd.entrySet().iterator();     // Catch: Throwable -> L60
        L35:
            if (r6.hasNext() == false) goto L37;
            Map.Entry<String, String> r7 = r6.next();     // Catch: Throwable -> L60
            r5.put(r7.getKey(), r7.getValue());     // Catch: Throwable -> L60
            goto L35
        L37:
            r4.pvs("csj_extra_info", r5.toString());     // Catch: Throwable -> L60
        L38:
            r4.pvs(r0);     // Catch: Throwable -> L60
            com.bytedance.sdk.component.sUS.pvs.NB.Jd r3 = null;
            r3 = r4.pvs();     // Catch: Throwable -> L59
            r1.pvs(r3.pvs());     // Catch: Throwable -> L59
        L41:
            Jd r8 = this.icD;     // Catch: Throwable -> L60
            r8.pvs(r8.Jd() + 1);     // Catch: Throwable -> L60
            if (r3 != null) goto L44;
        L47:
            if (r3 == null) goto L49;
            this.icD.icD(r3.icD());     // Catch: Throwable -> L60
            this.icD.vG(r3.vG());     // Catch: Throwable -> L60
        L49:
            if (r3 != null) goto L51;
        L53:
            this.icD.icD();     // Catch: Throwable -> L60
            if (this.icD.Jd() < r1.vG(this.icD.sUS())) goto L56;
            vG.pvs(this.pvs).vG(this.icD);     // Catch: Throwable -> L60
            this.icD.icD();     // Catch: Throwable -> L60
        L57:
            r1.pvs(false, this.icD.so(), System.currentTimeMillis() - r2, this.icD);     // Catch: Throwable -> L60
            return;
        L56:
            vG.pvs(this.pvs).icD(this.icD);     // Catch: Throwable -> L60
            goto L57
        L51:
            if (r3.icD() != 8848) goto L53;
            r3.vG();     // Catch: Throwable -> L60
            vG.pvs(this.pvs).vG(this.icD);     // Catch: Throwable -> L60
            goto L57
        L44:
            if (r3.pvs() == false) goto L47;
            vG.pvs(this.pvs).vG(this.icD);     // Catch: Throwable -> L60
            this.icD.icD();     // Catch: Throwable -> L60
            r1.pvs(true, CrashConfig.DEFAULT_MAX_NO_OF_LINES, System.currentTimeMillis() - r2, this.icD);     // Catch: Throwable -> L60
            return;
        }
    }

    public vG(Context r1, NB r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    static /* synthetic */ Random icD() {
        return vG();
    }

    static /* synthetic */ NB pvs(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ void pvs(vG r0, List r1, String r2, boolean r3) {
        r0.pvs(r1, r2, r3);
    }

    private void pvs(List<Jd> r9, String r10, boolean r11) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (r9.size() == 0) goto L21;
        com.bytedance.sdk.component.sUS.pvs.NB r0 = so.yiw().mnm();
        Iterator<Jd> r12 = r9.iterator();
    L7:
        if (r12.hasNext() == false) goto L22;
        Jd r4 = r12.next();
        if (r0 == null) goto L7;
        if (r0.Jd() == null) goto L7;
        r4.pvs(r11);
        pvs r1 = new pvs(this, r4, r10, null, null);
        r0.Jd().execute(r1);
        goto L7
    L22:
        return;
    }

    private static Random vG() {
        if (Build.VERSION.SDK_INT < 26) goto L9;
        return a.a();
    L7:
        return new SecureRandom();
    L9:
        return new SecureRandom();
    }

    public Context pvs() {
        Context r0 = this.pvs;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return so.yiw().sUS();
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS.icD
    public Runnable pvs(final Jd r2, final String r3, final Map<String, String> r4) {
        if (r2 != null) goto L4;
        return null;
    L4:
        if (TextUtils.isEmpty(r2.pvs()) == false) goto L7;
        return null;
    L7:
        return new AnonymousClass1(this, r2, r3, r4);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS.icD
    public void pvs(String r13, List<String> r14, boolean r15, Map<String, String> r16, int r17, String r18) {
        com.bytedance.sdk.component.sUS.pvs.NB r0 = so.yiw().mnm();
        if (r0 != null) goto L5;
        return;
    L5:
        if (so.yiw().sUS() != null) goto L7;
        return;
    L7:
        if (r0.Jd() != null) goto L10;
        return;
    L10:
        if (r0.vG() == true) goto L12;
        return;
    L12:
        if (r14 != null) goto L14;
        return;
    L14:
        if (r14.size() == 0) goto L23;
        Iterator<String> r1 = r14.iterator();
    L17:
        if (r1.hasNext() == false) goto L25;
        r0.Jd().execute(new pvs(this, new Jd(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), r1.next(), r15, r17, r18), r13, r16, null));
        goto L17
    L25:
        return;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS.icD
    public void pvs(final String r4, final boolean r5) {
        com.bytedance.sdk.component.sUS.pvs.NB r0 = so.yiw().mnm();
        if (r0 != null) goto L5;
        return;
    L5:
        if (so.yiw().sUS() != null) goto L8;
        return;
    L8:
        if (r0.vG() == true) goto L10;
        return;
    L10:
        final String r2 = "trackFailedUrls";
        com.bytedance.sdk.component.sUS.pvs.NB.NB r1 = new AnonymousClass2(this, r2, r4, r5);
        r1.pvs(1);
        if (r0.Jd() == null) goto L15;
        r0.Jd().execute(r1);
        return;
    }
}
