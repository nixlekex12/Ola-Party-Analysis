package com.bytedance.sdk.openadsdk.core.yiw.icD;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ny;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private static final Map<String, icD> NB = null;
    private static final AtomicBoolean sUS = null;
    private boolean Jd;
    private EnumC0252vG icD;
    private final String pvs;
    private boolean vG;

    public static class icD {
        cR icD;
        String pvs;
        float vG;

        public icD(String r2, cR r3) {
            this(r2, r3, -1.0f);
        }

        public icD(String r1, cR r2, float r3) {
            this.pvs = r1;
            this.icD = r2;
            this.vG = r3;
        }
    }

    public static class pvs {
        private EnumC0252vG icD;
        private final String pvs;
        private boolean vG;

        public pvs(String r2) {
            this.icD = EnumC0252vG.pvs;
            this.pvs = r2;
        }

        public pvs pvs(boolean r1) {
            this.vG = r1;
            return this;
        }

        public vG pvs() {
            return new vG(this.pvs, this.icD, Boolean.valueOf(this.vG));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.yiw.icD.vG$vG, reason: collision with other inner class name */
    static final enum EnumC0252vG extends Enum<EnumC0252vG> {
        public static final EnumC0252vG icD = null;
        public static final EnumC0252vG pvs = null;
        private static final /* synthetic */ EnumC0252vG[] vG = null;

        static {
            EnumC0252vG r0 = new EnumC0252vG("TRACKING_URL", 0);
            pvs = r0;
            EnumC0252vG r1 = new EnumC0252vG("QUARTILE_EVENT", 1);
            icD = r1;
            vG = new EnumC0252vG[]{r0, r1};
        }

        private EnumC0252vG(String r1, int r2) {
            super(r1, r2);
        }

        public static EnumC0252vG valueOf(String r1) {
            return (EnumC0252vG) Enum.valueOf(EnumC0252vG.class, r1);
        }

        public static EnumC0252vG[] values() {
            return (EnumC0252vG[]) vG.clone();
        }
    }

    static {
        NB = new ConcurrentHashMap();
        sUS = new AtomicBoolean(false);
        ny.pvs(new AnonymousClass1(), mnm.pvs());
    }

    protected vG(String r1, EnumC0252vG r2, Boolean r3) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3.booleanValue();
    }

    public static List<com.bytedance.sdk.openadsdk.core.yiw.icD.icD> icD(JSONArray r7) {
        ArrayList r0 = new ArrayList();
        if (r7 == null) goto L11;
        int r1 = 0;
    L6:
        if (r1 >= r7.length()) goto L11;
        JSONObject r2 = r7.optJSONObject(r1);
        if (r2 == null) goto L10;
        r0.add(new com.bytedance.sdk.openadsdk.core.yiw.icD.icD.pvs(r2.optString(RemoteMessageConst.Notification.CONTENT), (float) r2.optDouble("trackingFraction", 0.0d)).pvs());
    L10:
        r1 = r1 + 1;
    L11:
        return r0;
    }

    private static void icD() {
        if (sUS.compareAndSet(false, true) == false) goto L17;
        Map<String, icD> r3 = NB;
        HashSet r0 = new HashSet(r3.entrySet());
        r3.clear();
        Iterator r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        Map.Entry r4 = (Map.Entry) r1.next();
        if (r4 == null) goto L6;
        pvs((String) r4.getKey(), (icD) r4.getValue(), true);
        goto L6
    L10:
        sUS.set(false);
        return;
    }

    public static void icD(@NonNull List<vG> r6, @Nullable com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs r7, @Nullable long r8, @Nullable String r10) {
        pvs(r6, r7, r8, r10, null);
    }

    private static void icD(final boolean r9, final String r10, final String r11, final icD r12, final String r13, final boolean r14) {
        final String r1 = "dsp_track_link_result";
        com.bytedance.sdk.openadsdk.icD.vG.pvs(new AnonymousClass3(r1, r12, r9, r10, r13, r14, r11));
    }

    public static List<String> pvs(@NonNull List<vG> r3, @Nullable com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs r4, @Nullable long r5, @Nullable String r7) {
        if (r3 == null) goto L4;
        ArrayList r0 = new ArrayList(r3.size());
        Iterator<vG> r6 = r3.iterator();
    L7:
        if (r6.hasNext() == false) goto L16;
        vG r1 = r6.next();
        if (r1 == null) goto L7;
        if (r1.NB() == false) goto L14;
        if (r1.Jd() == false) goto L7;
    L14:
        r0.add(r1.vG());
        r1.k_();
        goto L7
    L16:
        return new com.bytedance.sdk.openadsdk.core.yiw.vG.vG(r0).pvs(r4).pvs(r5).pvs(r7).pvs();
    L4:
        return new ArrayList();
    }

    public static List<vG> pvs(JSONArray r1) {
        return pvs(r1, false);
    }

    public static List<vG> pvs(JSONArray r4, boolean r5) {
        ArrayList r0 = new ArrayList();
        if (r4 == null) goto L11;
        int r1 = 0;
    L6:
        if (r1 >= r4.length()) goto L11;
        String r2 = r4.optString(r1);
        if (TextUtils.isEmpty(r2) == true) goto L10;
        r0.add(new pvs(r2).pvs(r5).pvs());
    L10:
        r1 = r1 + 1;
    L11:
        return r0;
    }

    public static JSONArray pvs(List<vG> r3) {
        JSONArray r0 = new JSONArray();
        int r1 = 0;
    L4:
        if (r1 >= r3.size()) goto L6;
        r0.put(r3.get(r1).vG());
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    private static void pvs(final String r2, final icD r3, final boolean r4) {
        com.bytedance.sdk.component.yiw.icD.icD r0 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().vG();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs(true);
        r0.icD(r2);
        r0.pvs(new AnonymousClass2(r3, r4, r2));
    }

    public static void pvs(List<String> r4, icD r5) {
        int r1 = 0;
    L4:
        if (r1 >= r4.size()) goto L9;
        String r2 = r4.get(r1);
        if (TextUtils.isEmpty(r2) == true) goto L8;
        pvs(r2, r5, false);
    L8:
        r1 = r1 + 1;
        goto L4
    }

    public static void pvs(@NonNull List<vG> r0, @Nullable com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs r1, @Nullable long r2, @Nullable String r4, icD r5) {
        pvs(pvs(r0, r1, r2, r4), r5);
    }

    static /* synthetic */ void pvs(boolean r0, String r1, String r2, icD r3, String r4, boolean r5) {
        icD(r0, r1, r2, r3, r4, r5);
    }

    static /* synthetic */ Map sUS() {
        return NB;
    }

    public static List<com.bytedance.sdk.openadsdk.core.yiw.icD.pvs> vG(JSONArray r7) {
        ArrayList r0 = new ArrayList();
        if (r7 == null) goto L11;
        int r1 = 0;
    L6:
        if (r1 >= r7.length()) goto L11;
        JSONObject r2 = r7.optJSONObject(r1);
        if (r2 == null) goto L10;
        r0.add(new com.bytedance.sdk.openadsdk.core.yiw.icD.pvs.C0251pvs(r2.optString(RemoteMessageConst.Notification.CONTENT), r2.optLong("trackingMilliseconds", 0)).pvs());
    L10:
        r1 = r1 + 1;
    L11:
        return r0;
    }

    static /* synthetic */ void yiw() {
        icD();
    }

    public boolean Jd() {
        return this.vG;
    }

    public boolean NB() {
        return this.Jd;
    }

    public void k_() {
        this.Jd = true;
    }

    public String vG() {
        return this.pvs;
    }
}
