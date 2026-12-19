package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cR implements vA<com.bytedance.sdk.openadsdk.icD.pvs> {
    private final Context pvs;

    public static class icD {
        public final boolean icD;
        public final int pvs;
        public final com.bytedance.sdk.openadsdk.core.model.ZhG vG;

        private icD(int r1, boolean r2, com.bytedance.sdk.openadsdk.core.model.ZhG r3) {
            this.pvs = r1;
            this.icD = r2;
            this.vG = r3;
        }

        public static icD pvs(JSONObject r4) {
            if (r4 != null) goto L5;
            return null;
        L5:
            int r0 = r4.optInt("code");
            boolean r1 = r4.optBoolean("verify");
            JSONObject r5 = r4.optJSONObject(RemoteMessageConst.DATA);
            com.bytedance.sdk.openadsdk.core.model.ZhG r2 = new com.bytedance.sdk.openadsdk.core.model.ZhG();
            if (r5 == null) goto L12;
            r2.pvs(r5.optInt("reason"));     // Catch: Throwable -> L9
            r2.icD(r5.optInt("corp_type"));     // Catch: Throwable -> L9
            r2.vG(r5.optInt("reward_amount"));     // Catch: Throwable -> L9
            r2.pvs(r5.optString("reward_name"));     // Catch: Throwable -> L9
        L9:
            th = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", th.getMessage());
        L12:
            return new icD(r0, r1, r2);
        }
    }

    public static class pvs {
        final int Jd;
        final String Mxy;
        final String NB;
        final ArrayList<Integer> Wyp;
        final long icD;
        final int pvs;
        final int sUS;

        @Nullable
        public final com.bytedance.sdk.openadsdk.core.model.pvs so;
        final long vG;
        final String yiw;

        private pvs(String r1, int r2, int r3, String r4, int r5, String r6, @Nullable com.bytedance.sdk.openadsdk.core.model.pvs r7, long r8, long r10, ArrayList<Integer> r12) {
            this.pvs = r2;
            this.Jd = r3;
            this.NB = r4;
            this.yiw = r6;
            this.so = r7;
            this.Mxy = r1;
            this.sUS = r5;
            this.icD = r8;
            this.vG = r10;
            this.Wyp = r12;
        }

        public static pvs pvs(JSONObject r21, AdSlot r22, com.bytedance.sdk.openadsdk.core.model.uc r23) {
            String r3 = r21.optString("did");
            int r4 = r21.optInt("processing_time_ms");
            long r10 = r21.optLong("s_receive_ts");
            long r12 = r21.optLong("s_send_ts");
            int r5 = r21.optInt("status_code");
            String r6 = r21.optString("desc");
            String r8 = r21.optString("request_id");
            int r7 = r21.optInt("reason");
            if (r22 == null) goto L38;
            if (r22.getBiddingTokens() == null) goto L38;
            JSONArray r0 = r21.optJSONArray("adn_bid_result");
            com.bytedance.sdk.openadsdk.core.model.pvs r9 = new com.bytedance.sdk.openadsdk.core.model.pvs();
            if (r0 == null) goto L36;
            int r2 = 0;
        L10:
            if (r2 >= r0.length()) goto L36;
            JSONObject r14 = r0.optJSONObject(r2);
            if (r14 == null) goto L34;
            String r15 = r14.optString("name");
            String r1 = r14.optString("render_data");
            String r11 = r14.optString("price");
            JSONArray r13 = r14.optJSONArray("win_notice");
            JSONArray r16 = r14.optJSONArray("loss_notice");
            String r17 = r14.optString("cid");
            String r18 = r14.optString("crid");
            JSONArray r19 = r14.optJSONArray("adomain");
            String r20 = r14.optString("adn_response_id");
            com.bytedance.sdk.openadsdk.core.model.so r110 = new com.bytedance.sdk.openadsdk.core.model.so();
            r110.pvs(r15);
            r110.icD(r1);
            r110.vG(r11);
            r110.Jd(r17);
            r110.NB(r18);
            r110.sUS(r20);
            if (r19 == null) goto L20;
            ArrayList r24 = new ArrayList();
            int r25 = 0;
        L17:
            if (r25 >= r19.length()) goto L19;
            r24.add(r19.optString(r25));
            r25 = r25 + 1;
            goto L17
        L19:
            r110.vG(r24);
        L20:
            if (r13 == null) goto L26;
            ArrayList r26 = new ArrayList();
            int r27 = 0;
        L23:
            if (r27 >= r13.length()) goto L25;
            r26.add(r13.optString(r27));
            r27 = r27 + 1;
            goto L23
        L25:
            r110.pvs(r26);
        L26:
            if (r16 == null) goto L32;
            ArrayList r28 = new ArrayList();
            int r29 = 0;
        L29:
            if (r29 >= r16.length()) goto L31;
            r28.add(r16.optString(r29));
            r29 = r29 + 1;
            goto L29
        L31:
            r110.icD(r28);
        L32:
            r9.pvs(r110);
        L34:
            r2 = r2 + 1;
            r0 = r0;
            r8 = r8;
            r12 = r12;
            r10 = r10;
            r7 = r7;
        L36:
            return new pvs(r3, r4, r5, r6, r7, r8, r9, r10, r12, null);
        L38:
            return new pvs(r3, r4, r5, r6, r7, r8, null, r10, r12, null);
        }

        public static pvs pvs(JSONObject r16, AdSlot r17, com.bytedance.sdk.openadsdk.core.model.uc r18, com.bytedance.sdk.openadsdk.core.model.icD r19) {
            String r3 = r16.optString("did");
            int r4 = r16.optInt("processing_time_ms");
            long r10 = r16.optLong("s_receive_ts");
            long r12 = r16.optLong("s_send_ts");
            int r5 = r16.optInt("status_code");
            String r6 = r16.optString("desc");
            String r8 = r16.optString("request_id");
            int r7 = r16.optInt("reason");
            Pair<com.bytedance.sdk.openadsdk.core.model.pvs, ArrayList<Integer>> r1 = com.bytedance.sdk.openadsdk.core.icD.pvs(r16, r17, r18, r19);
            if (r1 == null) goto L8;
            Object r2 = r1.first;
            if (r2 == null) goto L8;
            ((com.bytedance.sdk.openadsdk.core.model.pvs) r2).pvs(r16.optLong("request_after"));
        L8:
            if (r1 != null) goto L12;
            return new pvs(r3, r4, r5, r6, r7, r8, null, r10, r12, null);
        L12:
            return new pvs(r3, r4, r5, r6, r7, r8, (com.bytedance.sdk.openadsdk.core.model.pvs) r1.first, r10, r12, (ArrayList) r1.second);
        }
    }

    cR(Context r1) {
        this.pvs = r1;
    }

    @NonNull
    private Map<String, String> Jd(JSONObject r4) {
        HashMap r0 = new HashMap();
        r0.put("Content-Type", "application/json; charset=utf-8");
        if (vG(r4) == false) goto L5;
        r0.put("Content-Encoding", "union_sdk_encode");
    L5:
        return r0;
    }

    private boolean Jd(String r5) {
        if (com.bytedance.sdk.openadsdk.core.Jd.icD.pvs() == false) goto L6;
        return true;
    L6:
        if (com.bytedance.sdk.openadsdk.core.Jd.icD.pvs(r5) == false) goto L11;
        String r6 = com.bytedance.sdk.openadsdk.core.Jd.icD.icD();
        if (TextUtils.isEmpty(r6) == true) goto L10;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r6, System.currentTimeMillis());
    L10:
        return true;
    L11:
        return false;
    }

    private boolean NB(JSONObject r2) {
        if (r2 != null) goto L8;
        return false;
    L8:
        return r2.optString(CrashHianalyticsData.MESSAGE).equalsIgnoreCase("success");
    L10:
        return false;
    }

    private byte[] NB(String r6) {
        GZIPOutputStream r1 = null;
        if (r6 != null) goto L5;
    L54:
        return null;
    L5:
        if (r6.length() == 0) goto L54;
        byte[] r2 = new byte[0];
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: Throwable -> L28 IOException -> L30
        GZIPOutputStream r4 = new GZIPOutputStream(r3);     // Catch: Throwable -> L24 IOException -> L26
        r4.write(r6.getBytes("utf-8"));     // Catch: Throwable -> L20 IOException -> L22
        r4.close();     // Catch: IOException -> L13
    L15:
        r2 = r3.toByteArray();
        r3.close();     // Catch: IOException -> L18
    L55:
    L41:
        return r2;
    L13:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", e.toString());
        goto L15
    L22:
        e = e;
        r1 = r4;
    L32:
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", e.toString());     // Catch: Throwable -> L24
        if (r1 != null) goto L67;
    L38:
        if (r3 == null) goto L41;
        r2 = r3.toByteArray();
        r3.close();     // Catch: IOException -> L18
        goto L55
    L67:
        r1.close();     // Catch: IOException -> L36
    L36:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", e.toString());
    L20:
        th = th;
        r1 = r4;
    L42:
        if (r1 != null) goto L65;
    L47:
        if (r3 == null) goto L72;
        r3.toByteArray();
        r3.close();     // Catch: IOException -> L51
        throw th;
    L51:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", e.toString());
        throw th;
    L72:
        throw th;
    L65:
        r1.close();     // Catch: IOException -> L45
    L45:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", e.toString());
    L26:
        e = e;
    L24:
        th = th;
        goto L42
    L18:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", e.toString());
    L30:
        e = e;
        r3 = null;
    L28:
        th = th;
        r3 = null;
        goto L42
    }

    @Nullable
    private static String icD(int r1, String r2) {
        if (r1 != 3) goto L6;
        return com.bytedance.sdk.component.utils.pvs.vG(r2);
    L6:
        if (r1 != 4) goto L16;
        Pair<Integer, String> r3 = PangleEncryptManager.decryptType4(r2);
        if (r3 == null) goto L12;
        Object r4 = r3.second;
        if (r4 == null) goto L12;
        String r5 = (String) r4;
        uc.pvs(true);
        return r5;
    L12:
        int r6 = 0;
        uc.pvs(false);
        if (r3 == null) goto L15;
        r6 = ((Integer) r3.first).intValue();
    L15:
        uc.pvs(2, PangleEncryptConstant.CryptDataScene.GET_ADS, r6);
    L16:
        return null;
    }

    private static String icD(AdSlot r9) {
        String r0 = so.icD().kj();
        if (r9 == null) goto L5;
        String r10 = r9.getUserData();
        if (TextUtils.isEmpty(r0) == false) goto L13;
        return r10;
    L13:
        if (TextUtils.isEmpty(r10) == false) goto L15;
        return r0;
    L15:
        HashSet r1 = new HashSet();
        JSONArray r2 = new JSONArray(r10);     // Catch: Throwable -> L34
        int r3 = r2.length();     // Catch: Throwable -> L34
        int r4 = 0;
        int r5 = 0;
    L19:
        if (r5 >= r3) goto L36;
        JSONObject r8 = r2.getJSONObject(r5);     // Catch: Throwable -> L34
        if (r8 == null) goto L23;
        r1.add(r8.optString("name", null));     // Catch: Throwable -> L34
    L23:
        r5 = r5 + 1;
        goto L19
    L36:
        JSONArray r6 = new JSONArray(r0);     // Catch: Throwable -> L35
        int r7 = r6.length();     // Catch: Throwable -> L35
    L25:
        if (r4 >= r7) goto L32;
        JSONObject r11 = r6.getJSONObject(r4);     // Catch: Throwable -> L35
        if (r11 == null) goto L31;
        if (r1.contains(r11.optString("name", null)) == true) goto L31;
        r2.put(r11);     // Catch: Throwable -> L35
    L31:
        r4 = r4 + 1;     // Catch: Throwable -> L35
        goto L25
    L32:
        return r2.toString();
    L46:
        return r10;
    L34:
        return r0;
    L5:
        if (TextUtils.isEmpty(r0) == false) goto L8;
        return "";
    L8:
        return r0;
    }

    @NonNull
    private Map<String, String> icD() {
        HashMap r0 = new HashMap();
        r0.put("Content-Type", "application/octet-stream;tt-data=a");
        return r0;
    }

    public static JSONArray icD(String r6) {
        Set<String> r7 = com.bytedance.sdk.component.adexpress.pvs.icD.icD.icD(r6);     // Catch: Exception -> L17
        if (r7 != null) goto L6;
    L16:
        return null;
    L6:
        if (r7.size() == 0) goto L16;
        JSONArray r1 = new JSONArray();     // Catch: Exception -> L17
        Iterator<String> r8 = r7.iterator();     // Catch: Exception -> L17
    L10:
        if (r8.hasNext() == false) goto L15;
        com.bytedance.sdk.component.adexpress.pvs.vG.icD r2 = com.bytedance.sdk.component.adexpress.pvs.icD.icD.pvs(r8.next());     // Catch: Exception -> L17
        if (r2 == null) goto L10;
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L17
        r3.put("id", r2.icD());     // Catch: Exception -> L17
        r3.put("md5", r2.vG());     // Catch: Exception -> L17
        r1.put(r3);     // Catch: Exception -> L17
        goto L10
    L15:
        return r1;
    L17:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", "getParentTplIds: ", e);
        return null;
    }

    @DungeonFlag
    private JSONObject icD(@NonNull String r6, List<FilterWord> r7, String r8, String r9, String r10) {
        JSONObject r0 = new JSONObject();
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L12
        r1.put("timestamp", System.currentTimeMillis());     // Catch: Exception -> L12
        r1.put("ad_sdk_version", BuildConfig.VERSION_NAME);     // Catch: Exception -> L12
        r1.put("extra", r6);     // Catch: Exception -> L12
        r1.put("filter_words", pvs(r7));     // Catch: Exception -> L12
        r1.put("dislike_source", r10);     // Catch: Exception -> L12
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().CjQ() == true) goto L6;
    L10:
        JSONArray r11 = new JSONArray();     // Catch: Exception -> L12
        r11.put(r1);     // Catch: Exception -> L12
        r0.put("actions", r11);     // Catch: Exception -> L12
        goto L11
    L6:
        if (TextUtils.isEmpty(r8) == true) goto L10;
        if (TextUtils.isEmpty(r9) == true) goto L10;
        r1.put("creative_info", com.bytedance.sdk.component.utils.pvs.pvs(new JSONObject(r8)).toString());     // Catch: Exception -> L12
        r1.put("feedback_type", 1);     // Catch: Exception -> L12
        r1.put("user_description", r9);     // Catch: Exception -> L12
    L11:
        return r0;
    }

    private void icD(final AdSlot r16, final com.bytedance.sdk.openadsdk.core.model.uc r17, final int r18, final vA.pvs r19) {
        Ju.sUS();
        final com.bytedance.sdk.openadsdk.core.model.icD r7 = new com.bytedance.sdk.openadsdk.core.model.icD();
        r7.pvs(r16);
        if (com.bytedance.sdk.openadsdk.core.settings.kj.pvs() == true) goto L8;
        if (r19 == null) goto L110;
        r19.pvs(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
        r7.pvs(1000);
        com.bytedance.sdk.openadsdk.core.model.icD.pvs(r7);
        return;
    L110:
        return;
    L8:
        if (mnm.Jd().yWX() == true) goto L12;
        if (r19 == null) goto L111;
        r19.pvs(-16, yiw.pvs(-16));
        r7.pvs(1001);
        com.bytedance.sdk.openadsdk.core.model.icD.pvs(r7);
        return;
    L111:
        return;
    L12:
        if (r19 != null) goto L15;
        return;
    L15:
        if (Jd(r16.getCodeId()) == false) goto L19;
        r19.pvs(-8, yiw.pvs(-8));
        return;
    L19:
        if (TextUtils.isEmpty(r16.getBidAdm()) == false) goto L21;
    L55:
        JSONObject r6 = pvs(r16, r17, r18);
        if (r6 != null) goto L60;
        r19.pvs(-9, yiw.pvs(-9));
        r7.pvs(-9);
        com.bytedance.sdk.openadsdk.core.model.icD.pvs(r7);
        return;
    L60:
        if (mnm.Jd().BSi() == false) goto L65;
        if (dyT.pvs().yiw() != 1) goto L65;
        jlb.pvs("Pangle_Debug_Mode", r6.toString(), this.pvs);
    L65:
        if (r16.getBiddingTokens() == null) goto L67;
        String r0 = "/api/ad/union/mediation/get_ads/";
    L68:
        String r1 = jlb.pvs(r0, true);
        com.bytedance.sdk.component.yiw.icD.Jd r13 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().icD();
        final com.bytedance.sdk.openadsdk.Wyp.pvs.NB r3 = new com.bytedance.sdk.openadsdk.Wyp.pvs.NB(2);
        String r4 = com.bytedance.sdk.openadsdk.NB.Jd.pvs(r13, r1);     // Catch: Exception -> L71
        r13.icD(r4);     // Catch: Exception -> L71
        r3.pvs(r4);     // Catch: Exception -> L71
    L72:
        r13.pvs(r6.toString(), mnm.Jd().cR());
        r3.pvs(r13.vG()).pvs();
        Map<String, String> r5 = com.bytedance.sdk.openadsdk.core.NB.vG.pvs(r1, r6.toString());
        if (r5 != null) goto L75;
    L102:
        r13.icD("User-Agent", jlb.vG());     // Catch: Exception -> L86
        pvs(r13, r6);     // Catch: Exception -> L86
    L87:
        final com.bytedance.sdk.openadsdk.utils.gA r2 = com.bytedance.sdk.openadsdk.utils.gA.pvs();
        final Map<String, Object> r8 = r16.getRequestExtraMap();
        if (so.icD().vA() == false) goto L91;
        if (r8 == null) goto L91;
        boolean r10 = true;
    L92:
        if (r10 == false) goto L95;
        r8.put("pgad_start", r2);
    L95:
        if (r16.getBiddingTokens() == null) goto L98;
        pvs(r16, r17, r13, r8, r10, r2, r19);
        return;
    L98:
        r13.pvs(10);
        r13.pvs("get_ad");
        final boolean r9 = r10;
        r13.pvs(new AnonymousClass2(this, r3, r9, r8, r2, r7, r19, r16, r18, r17));
        return;
    L91:
        r10 = false;
        goto L92
    L75:
        if (r5.size() <= 0) goto L102;
        Iterator<String> r11 = r5.keySet().iterator();
    L78:
        if (r11.hasNext() == false) goto L102;
        String r12 = r11.next();
        r13.icD(r12, r5.get(r12));     // Catch: Exception -> L82
    L82:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", e.getMessage());
        goto L78
    L67:
        r0 = "/api/ad/union/sdk/get_ads/";
        goto L68
    L21:
        if (r17.sUS == true) goto L55;
        r7.icD(2);
        r7.pvs(r16.getBidAdm());
        if (com.bytedance.sdk.component.utils.Ju.Jd() == false) goto L26;
        com.bykv.vk.openvk.component.video.api.sUS.icD.pvs(r16.getBidAdm());
    L26:
        if (mnm.Jd().BSi() == true) goto L28;
    L106:
        JSONObject r14 = icD(new JSONObject(r16.getBidAdm()));     // Catch: Throwable -> L52
        if (r14 != null) goto L34;
        pvs(r19, r7);     // Catch: Throwable -> L52
        return;
    L34:
        pvs r15 = pvs.pvs(r14, r16, r17, r7);     // Catch: Throwable -> L52
        r7.pvs(r15.Wyp);     // Catch: Throwable -> L52
        qh.pvs(this.pvs, r15.Mxy);     // Catch: Throwable -> L52
        int r20 = r15.Jd;     // Catch: Throwable -> L52
        if (r20 == 20000) goto L38;
        r19.pvs(r20, r15.NB);     // Catch: Throwable -> L52
        r7.pvs(r15.Jd);     // Catch: Throwable -> L52
        com.bytedance.sdk.openadsdk.core.model.icD.pvs(r7);     // Catch: Throwable -> L52
        return;
    L38:
        com.bytedance.sdk.openadsdk.core.model.pvs r21 = r15.so;     // Catch: Throwable -> L52
        if (r21 != null) goto L43;
        pvs(r19, r7);     // Catch: Throwable -> L52
        return;
    L43:
        if (r21.vG() != null) goto L45;
    L47:
        r15.so.vG(r14.toString());     // Catch: Throwable -> L52
        r19.pvs(r15.so, r7);     // Catch: Throwable -> L52
        Map<String, com.bytedance.sdk.openadsdk.core.model.cR> r22 = com.bytedance.sdk.openadsdk.core.model.pvs.pvs(r15.so);     // Catch: Throwable -> L52
        if (r22 == null) goto L50;
        com.bytedance.sdk.openadsdk.Jd.icD.pvs().pvs(r22);     // Catch: Throwable -> L52
    L50:
        pvs(r15.so);     // Catch: Throwable -> L52
        return;
    L45:
        if (r15.so.vG().size() <= 0) goto L47;
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs(r15.so.vG().get(0));     // Catch: Throwable -> L52
    L52:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", "get ad error: ", th);
        pvs(r19, r7);
        return;
    L28:
        if (dyT.pvs().yiw() != 1) goto L106;
        jlb.pvs("Pangle_Debug_Mode", r16.getBidAdm(), this.pvs);
        goto L106
    }

    static /* synthetic */ Context pvs(cR r0) {
        return r0.pvs;
    }

    static /* synthetic */ String pvs(int r0, String r1) {
        return icD(r0, r1);
    }

    private JSONArray pvs(List<FilterWord> r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.isEmpty() == true) goto L14;
        JSONArray r0 = new JSONArray();
        Iterator<FilterWord> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        r0.put(r4.next().getId());
        goto L8
    L10:
        return r0;
    L14:
        return null;
    }

    private static JSONObject pvs(PangleEncryptConstant.CryptDataScene r1, JSONObject r2) {
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().pvs(r1) == false) goto L6;
        JSONObject r3 = PangleEncryptManager.encryptType4(r2, new zM(r1));
        uc.pvs(r3);
        return r3;
    L6:
        return com.bytedance.sdk.component.utils.pvs.pvs(r2);
    }

    public static JSONObject pvs(AdSlot r4) {
        JSONObject r0 = new JSONObject();
        r0.put("personalized_ad", mnm.Jd().sq());     // Catch: Exception -> L12
        r0.put("lmt", DeviceUtils.vG());     // Catch: Exception -> L12
        r0.put("coppa", so.icD().Mxy());     // Catch: Exception -> L12
        r0.put("gdpr", so.icD().so());     // Catch: Exception -> L12
        r0.put("is_gdpr_user", mnm.Jd().jhZ());     // Catch: Exception -> L12
        r0.put("ccpa", so.icD().uc());     // Catch: Exception -> L12
        if (r4 != null) goto L6;
    L10:
        pvs(r0, "keywords", so.icD().qh());     // Catch: Exception -> L12
        pvs(r0, RemoteMessageConst.DATA, icD(r4));     // Catch: Exception -> L12
        goto L11
    L6:
        if (rCZ.pvs.containsKey(Integer.valueOf(r4.getCodeId())) == false) goto L10;
        rCZ r1 = rCZ.pvs.get(Integer.valueOf(r4.getCodeId()));     // Catch: Exception -> L12
        if (r1 == null) goto L10;
        r0.put("lastadomain", r1.icD());     // Catch: Exception -> L12
        r0.put("lastbundle", r1.vG());     // Catch: Exception -> L12
        r0.put("lastclick", r1.Jd());     // Catch: Exception -> L12
        r0.put("lastskip", r1.NB());     // Catch: Exception -> L12
    L11:
        return r0;
    }

    private JSONObject pvs(AdSlot r6, int r7, com.bytedance.sdk.openadsdk.core.model.uc r8) {
        JSONObject r0 = new JSONObject();
        r0.put("id", r6.getCodeId());     // Catch: Exception -> L57
        r0.put("adtype", r7);     // Catch: Exception -> L57
        if (TextUtils.isEmpty(r6.getAdId()) == true) goto L6;
    L9:
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L57
        if (TextUtils.isEmpty(r6.getAdId()) == true) goto L13;
        r1.put("ad_id", r6.getAdId());     // Catch: Exception -> L57
    L13:
        if (TextUtils.isEmpty(r6.getCreativeId()) == true) goto L16;
        r1.put("creative_id", r6.getCreativeId());     // Catch: Exception -> L57
    L16:
        if (r6.getExt() == null) goto L18;
        r1.put("ext", r6.getExt());     // Catch: Exception -> L57
    L18:
        r0.put("preview_ads", r1);     // Catch: Exception -> L57
    L20:
        if (r8 == null) goto L28;
        r0.put("render_method", r8.so);     // Catch: Exception -> L57
        int r2 = r8.so;     // Catch: Exception -> L57
        if (r2 != 1) goto L26;
        int r3 = r6.getImgAcceptedWidth();     // Catch: Exception -> L57
    L24:
        pvs(r0, "accepted_size", r3, r6.getImgAcceptedHeight());     // Catch: Exception -> L57
    L29:
        r0.put("ptpl_ids", icD(r6.getCodeId()));     // Catch: Exception -> L57
        r0.put("ugen_ptpl_ids", vG(r6.getCodeId()));     // Catch: Exception -> L57
        r0.put("pos", AdSlot.getPosition(r7));     // Catch: Exception -> L57
        r0.put("is_support_dpl", r6.isSupportDeepLink());     // Catch: Exception -> L57
        if (r6.getNativeAdType() <= 0) goto L32;
    L33:
        r0.put("is_origin_ad", true);     // Catch: Exception -> L57
    L34:
        if (r8 == null) goto L38;
        Object r4 = r8.yiw;     // Catch: Exception -> L57
        if (r4 == null) goto L38;
        r0.put("session_params", r4);     // Catch: Exception -> L57
    L38:
        int r5 = r6.getAdCount();     // Catch: Exception -> L57
        if (r5 > 0) goto L42;
        r5 = 1;
    L42:
        if (r5 <= 3) goto L45;
        r5 = 3;
    L45:
        if (r7 != 7) goto L47;
    L48:
        r5 = 1;
    L49:
        if (r8 != null) goto L51;
    L53:
        r0.put("ad_count", r5);     // Catch: Exception -> L57
        if (r7 != 1) goto L56;
        JSONObject r9 = new JSONObject();     // Catch: Exception -> L57
        r9.put("is_rotate_banner", r6.getIsRotateBanner());     // Catch: Exception -> L57
        r9.put("rotate_time", r6.getRotateTime());     // Catch: Exception -> L57
        r9.put("rotate_order", r6.getRotateOrder());     // Catch: Exception -> L57
        r0.put("banner", r9);     // Catch: Exception -> L57
        goto L56
    L51:
        if (r8.NB == null) goto L53;
        r5 = r6.getAdCount();     // Catch: Exception -> L57
        goto L53
    L47:
        if (r7 != 8) goto L49;
    L32:
        if (r7 != 5) goto L34;
    L26:
        if (r2 != 2) goto L29;
        pvs(r0, "accepted_size", r6.getExpressViewAcceptedWidth(), r6.getExpressViewAcceptedHeight());     // Catch: Exception -> L57
        goto L29
    L28:
        r0.put("render_method", 1);     // Catch: Exception -> L57
        r3 = r6.getImgAcceptedWidth();     // Catch: Exception -> L57
        goto L24
    L6:
        if (TextUtils.isEmpty(r6.getCreativeId()) == false) goto L9;
        if (TextUtils.isEmpty(r6.getExt()) == true) goto L20;
    L56:
        return r0;
    }

    @DungeonFlag
    private JSONObject pvs(AdSlot r13, com.bytedance.sdk.openadsdk.core.model.uc r14, int r15) {
        JSONObject r3 = new JSONObject();
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L53
        if (r14 != null) goto L6;
    L9:
        String r7 = jlb.Jd();     // Catch: Throwable -> L53
    L11:
        if (r15 != 7) goto L17;
        if (r14 == null) goto L56;
        int r8 = r14.icD;     // Catch: Throwable -> L53
        if (r8 <= 0) goto L56;
    L15:
        r6.put("req_type", r8);     // Catch: Throwable -> L53
    L56:
        String r9 = mnm.Jd().Wyp();     // Catch: Throwable -> L33
        String r10 = mnm.Jd().rCZ();     // Catch: Throwable -> L33
        if (r9 == null) goto L34;
        if (r10 == null) goto L34;
        JSONObject r11 = new JSONObject();     // Catch: Throwable -> L33
        r11.put("version", r9);     // Catch: Throwable -> L33
        r11.put(RemoteMessageConst.MessageBody.PARAM, r10);     // Catch: Throwable -> L33
        r6.put("abtest", r11);     // Catch: Throwable -> L33
    L34:
        if (r13 != null) goto L36;
    L38:
        r6.put("request_id", r7);     // Catch: Throwable -> L53
        r6.put("ad_sdk_version", BuildConfig.VERSION_NAME);     // Catch: Throwable -> L53
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Mnp() == false) goto L41;
        int r12 = 1;
    L42:
        r6.put("rewardedfull_link", r12);     // Catch: Throwable -> L53
        r6.put("js_render_ver", com.bytedance.sdk.openadsdk.core.nativeexpress.Wyp.icD());     // Catch: Throwable -> L53
        r6.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.nativeexpress.Wyp.vG());     // Catch: Throwable -> L53
        r6.put("source_type", "app");     // Catch: Throwable -> L53
        r6.put("app", vG());     // Catch: Throwable -> L53
        r6.put("device", DeviceUtils.pvs(this.pvs, true));     // Catch: Throwable -> L53
        r6.put("user", pvs(r13));     // Catch: Throwable -> L53
        r6.put("ua", jlb.vG());     // Catch: Throwable -> L53
        r6.put("channel", "main");     // Catch: Throwable -> L53
        JSONArray r0 = new JSONArray();     // Catch: Throwable -> L53
        r0.put(pvs(r13, r15, r14));     // Catch: Throwable -> L53
        r6.put("adslots", r0);     // Catch: Throwable -> L53
        pvs(r6, r14);     // Catch: Throwable -> L53
        long r16 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L53
        r6.put("ts", r16);     // Catch: Throwable -> L53
        String r1 = "";
        if (r13.getCodeId() == null) goto L46;
        if (r7 == null) goto L46;
        r1 = String.valueOf(r16).concat(r13.getCodeId()).concat(r7);     // Catch: Throwable -> L53
    L46:
        r6.put("req_sign", com.bytedance.sdk.component.utils.NB.pvs(r1));     // Catch: Throwable -> L53
        if (com.bytedance.sdk.openadsdk.core.NB.vG.NB() == 0) goto L49;
        r6.put("pglx", String.valueOf(com.bytedance.sdk.openadsdk.core.NB.vG.NB()));     // Catch: Throwable -> L53
    L49:
        r3 = pvs(PangleEncryptConstant.CryptDataScene.GET_ADS, r6);     // Catch: Throwable -> L53
        if (r3 == null) goto L55;
        r3.put("ad_sdk_version", BuildConfig.VERSION_NAME);     // Catch: Throwable -> L53
        r3.put("oversea_version_type", 1);     // Catch: Throwable -> L53
    L55:
        return r3;
    L41:
        r12 = 0;
        goto L42
    L36:
        if (r13.getBiddingTokens() == null) goto L38;
        r6.put("bidding_param", r13.getBiddingTokens());     // Catch: Throwable -> L53
        com.bytedance.sdk.openadsdk.core.settings.icD r17 = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Gp(r13.getCodeId());     // Catch: Throwable -> L53
        r6.put("waterfall_id", r17.OhP);     // Catch: Throwable -> L53
        r6.put("waterfall_version", r17.jhZ);     // Catch: Throwable -> L53
        r6.put("link_id", r13.getLinkId());     // Catch: Throwable -> L53
        goto L38
    L17:
        if (r15 != 8) goto L23;
        if (r14 == null) goto L56;
        r8 = r14.vG;     // Catch: Throwable -> L53
        if (r8 <= 0) goto L56;
    L23:
        if (r15 != 3) goto L56;
        if (r14 == null) goto L56;
        r8 = r14.Jd;     // Catch: Throwable -> L53
        if (r8 <= 0) goto L56;
    L6:
        if (TextUtils.isEmpty(r14.pvs) == true) goto L9;
        r7 = r14.pvs;     // Catch: Throwable -> L53
    L53:
        th = move-exception;
        com.bytedance.sdk.openadsdk.utils.zM.icD("body data exception", new Object[]{th});
        goto L55
    }

    private void pvs(com.bytedance.sdk.component.icD.pvs.Wyp r13, com.bytedance.sdk.openadsdk.core.model.uc r14, com.bytedance.sdk.openadsdk.utils.gA r15, com.bytedance.sdk.openadsdk.utils.gA r16, int r17, com.bytedance.sdk.openadsdk.utils.gA r18, com.bytedance.sdk.openadsdk.core.model.cR r19, String r20, boolean r21) {
        if (mnm.Jd().OyE() == true) goto L5;
        return;
    L5:
        JSONObject r5 = new JSONObject();
        if (r14 != null) goto L27;
    L10:
        long r8 = 0;
    L11:
        r5.put("network_time", r16.pvs(r15));     // Catch: Exception -> L26
        r5.put("sever_time", r17);     // Catch: Exception -> L26
        r5.put("client_end_time", r18.pvs(r16));     // Catch: Exception -> L26
        int r1 = 1;
        if (r21 == false) goto L15;
        r5.put("is_choose_ad", true);     // Catch: Exception -> L26
    L15:
        if (r20.equals("open_ad") == true) goto L17;
    L21:
        long r2 = r13.icD;     // Catch: Exception -> L26
        if (r2 <= 0) goto L24;
        r5.put("enqueue_2_run_ts", r13.vG - r2);     // Catch: Exception -> L26
        r5.put("run_2_connect_end_ts", r13.NB - r13.icD);     // Catch: Exception -> L26
        r5.put("connect_end_2_response_end_ts", r13.sUS - r13.NB);     // Catch: Exception -> L26
        r5.put("response_end_2_callback_end_ts", SystemClock.elapsedRealtime() - r13.sUS);     // Catch: Exception -> L26
    L24:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r19, r20, "load_ad_time", r8, r5);     // Catch: Exception -> L26
        return;
    L29:
        return;
    L17:
        if (r19.OUT() == true) goto L20;
        r1 = 0;
    L20:
        r5.put("is_icon_only", r1);     // Catch: Exception -> L26
        goto L21
    L27:
        com.bytedance.sdk.openadsdk.utils.gA r9 = r14.Mxy;     // Catch: Exception -> L26
        if (r9.pvs <= 0) goto L10;
        r5.put("client_start_time", r15.pvs(r9));     // Catch: Exception -> L26
        r8 = r18.pvs(r14.Mxy);     // Catch: Exception -> L26
        goto L11
    }

    private void pvs(com.bytedance.sdk.component.yiw.icD.Jd r2, JSONObject r3) {
        if (vG(r3) == true) goto L5;
        return;
    L5:
        if (r3.optInt("cypher") != 4) goto L12;
        r2.icD("x-pgli18n", "4");     // Catch: Exception -> L8
        r2.icD("Content-Type", "application/json; charset=utf-8");     // Catch: Exception -> L8
        return;
    L12:
        return;
    }

    private void pvs(final AdSlot r10, final com.bytedance.sdk.openadsdk.core.model.uc r11, com.bytedance.sdk.component.yiw.icD.Jd r12, final Map<String, Object> r13, final boolean r14, final com.bytedance.sdk.openadsdk.utils.gA r15, final vA.pvs r16) {
        r12.pvs(new AnonymousClass3(this, r14, r13, r15, r16, r10, r11));
    }

    static /* synthetic */ void pvs(cR r0, com.bytedance.sdk.component.icD.pvs.Wyp r1, com.bytedance.sdk.openadsdk.core.model.uc r2, com.bytedance.sdk.openadsdk.utils.gA r3, com.bytedance.sdk.openadsdk.utils.gA r4, int r5, com.bytedance.sdk.openadsdk.utils.gA r6, com.bytedance.sdk.openadsdk.core.model.cR r7, String r8, boolean r9) {
        r0.pvs(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    static /* synthetic */ void pvs(cR r0, AdSlot r1, com.bytedance.sdk.openadsdk.core.model.uc r2, int r3, vA.pvs r4) {
        r0.icD(r1, r2, r3, r4);
    }

    static /* synthetic */ void pvs(cR r0, com.bytedance.sdk.openadsdk.core.model.pvs r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ void pvs(cR r0, vA.icD r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ void pvs(cR r0, vA.pvs r1, com.bytedance.sdk.openadsdk.core.model.icD r2) {
        r0.pvs(r1, r2);
    }

    private void pvs(com.bytedance.sdk.openadsdk.core.model.cR r4, com.bytedance.sdk.openadsdk.core.model.bNS r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r5).vG(2).pvs(new com.bytedance.sdk.openadsdk.sUS.icD(r4, r5.pvs(), new AnonymousClass4(this)), 4);
    }

    private void pvs(com.bytedance.sdk.openadsdk.core.model.pvs r10) {
        List<com.bytedance.sdk.openadsdk.core.model.cR> r11 = r10.vG();
        if (r11 != null) goto L5;
        return;
    L5:
        if (r11.size() == 0) goto L33;
        int r1 = 0;
    L9:
        if (r1 >= r11.size()) goto L34;
        com.bytedance.sdk.openadsdk.core.model.cR r2 = r11.get(r1);
        if (r2 == null) goto L25;
        if (r2.qh() != null) goto L25;
        pvs("", 0, 0, r2.ea(), r2);
        pvs("", 0, 0, r2.ZsW(), r2);
        List<com.bytedance.sdk.openadsdk.core.model.bNS> r3 = r2.BSi();
        if (r3 == null) goto L23;
        if (r3.size() <= 0) goto L23;
        int r4 = 0;
    L20:
        if (r4 >= r3.size()) goto L23;
        pvs(r2, r3.get(r4));
        r4 = r4 + 1;
    L23:
        if (r2.od() == null) goto L25;
        pvs(r2.od().Wyp(), r2.od().vG(), r2.od().icD(), null, r2);
    L25:
        r1 = r1 + 1;
        goto L9
    L34:
        return;
    }

    private void pvs(vA.icD r3) {
        r3.pvs(-1, yiw.pvs(-1));
    }

    private void pvs(vA.pvs r3, com.bytedance.sdk.openadsdk.core.model.icD r4) {
        r3.pvs(-1, yiw.pvs(-1));
        r4.pvs(-1);
        com.bytedance.sdk.openadsdk.core.model.icD.pvs(r4);
    }

    private void pvs(String r5, int r6, int r7, com.bytedance.sdk.openadsdk.core.model.bNS r8, com.bytedance.sdk.openadsdk.core.model.cR r9) {
        if (TextUtils.isEmpty(r5) == true) goto L6;
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r5).pvs(r6).icD(r7).NB(Pj.Jd(mnm.pvs())).Jd(Pj.vG(mnm.pvs())).vG(2).pvs(new com.bytedance.sdk.openadsdk.sUS.icD(r9, r5, null), 4);
        return;
    L6:
        if (r8 != null) goto L8;
        return;
    L8:
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r8).vG(2).pvs(new com.bytedance.sdk.openadsdk.sUS.icD(r9, r8.pvs(), null), 4);
    }

    private void pvs(Map<String, String> r8, com.bytedance.sdk.component.yiw.icD.Jd r9) {
        if (r8 == null) goto L19;
        Iterator<Map.Entry<String, String>> r10 = r8.entrySet().iterator();
    L6:
        if (r10.hasNext() == false) goto L19;
        Map.Entry<String, String> r5 = r10.next();
        r9.icD(r5.getKey(), r5.getValue());     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", new Object[]{"ADD header exceptopn", e.getMessage()});
    L19:
        r9.icD("User-Agent", jlb.vG());     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", new Object[]{"ADD header exceptopn", e.getMessage()});
    }

    private void pvs(JSONObject r2, com.bytedance.sdk.openadsdk.core.model.uc r3) {
        if (r3 == null) goto L11;
        JSONArray r4 = r3.NB;
        if (r4 == null) goto L12;
        r2.put("source_temai_product_ids", r4);     // Catch: Exception -> L8
        return;
    L13:
        return;
    L12:
        return;
    }

    private void pvs(JSONObject r4, String r5, float r6, float r7) {
        if (r6 >= 0.0f) goto L5;
        return;
    L5:
        if (r7 < 0.0f) goto L13;
        JSONObject r0 = new JSONObject();
        JSONArray r1 = new JSONArray();
        r0.put("width", (int) r6);     // Catch: Exception -> L9
        r0.put("height", (int) r7);     // Catch: Exception -> L9
        r1.put(r0);     // Catch: Exception -> L9
        r4.put(r5, r1);     // Catch: Exception -> L9
        return;
    L14:
        return;
    }

    private void pvs(JSONObject r4, String r5, int r6, int r7) {
        if (r6 <= 0) goto L10;
        if (r7 <= 0) goto L11;
        JSONObject r0 = new JSONObject();
        JSONArray r1 = new JSONArray();
        r0.put("width", r6);     // Catch: Exception -> L7
        r0.put("height", r7);     // Catch: Exception -> L7
        r1.put(r0);     // Catch: Exception -> L7
        r4.put(r5, r1);     // Catch: Exception -> L7
        return;
    L12:
        return;
    L11:
        return;
    }

    private static void pvs(JSONObject r1, String r2, String r3) throws JSONException {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        r1.put(r2, r3);
        return;
    }

    private void pvs(JSONObject r10, boolean r11) {
        if (so.icD().vA() == true) goto L40;
        return;
    L40:
        r10.getJSONObject("header").put("aid", "4562");     // Catch: Exception -> L8
    L10:
        com.bytedance.sdk.component.yiw.icD.Jd r3 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().icD();
        r3.icD(jlb.Ju());
        byte[] r4 = null;
        if (r11 == false) goto L32;
        com.bytedance.sdk.openadsdk.core.settings.sUS r12 = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj();
        PangleEncryptConstant.CryptDataScene r5 = PangleEncryptConstant.CryptDataScene.APP_LOG;
        boolean r13 = r12.pvs(r5);
        byte[] r6 = NB(r10.toString());
        if (r13 == false) goto L26;
        Pair<Integer, byte[]> r14 = PangleEncryptManager.encryptType4WithoutBase64(r6);
        if (r14 == null) goto L21;
        Object r7 = r14.second;
        if (r7 == null) goto L21;
        if (((byte[]) r7).length <= 0) goto L21;
        uc.icD(true);
        r4 = (byte[]) r7;
    L21:
        if (r14 == null) goto L23;
        int r15 = ((Integer) r14.first).intValue();
    L24:
        uc.icD(false);
        uc.pvs(1, r5, r15);
        goto L26
    L23:
        r15 = 0;
    L26:
        if (r4 == null) goto L28;
        r3.icD("Content-Encoding", "union_sdk_encode");
        r3.icD("x-pgli18n", "4");
        r3.pvs("application/octet-stream;tt-data=a", r4);
        goto L32
    L28:
        r4 = PangleEncryptManager.encryptV3(r6);
        if (r4 == null) goto L31;
        pvs(icD(), r3);
        r3.pvs("application/octet-stream;tt-data=a", r4);
        goto L32
    L31:
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", "V3 encrypt failed");
    L32:
        if (r4 != null) goto L38;
        JSONObject r16 = com.bytedance.sdk.component.utils.pvs.pvs(r10);
        if (vG(r16) == false) goto L37;
        r10 = r16;
    L37:
        pvs(Jd(r10), r3);
        r3.pvs(r10.toString(), mnm.Jd().cR());
    L38:
        r3.pvs(7);
        r3.pvs("et_applog");
        r3.pvs(new AnonymousClass5(this));
        return;
    L8:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", new Object[]{"reportETEvent error", e.getMessage()});
        goto L10
    }

    @DungeonFlag
    private void sUS(JSONObject r3) {
        r3.put("package_name", jlb.NB());     // Catch: Exception -> L4
        r3.put("version_code", jlb.sUS());     // Catch: Exception -> L4
        r3.put("version", jlb.yiw());     // Catch: Exception -> L4
        return;
    }

    public static JSONArray vG(String r7) {
        Set<com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs> r8 = com.bytedance.sdk.openadsdk.core.ugen.pvs.icD.pvs().pvs(r7);     // Catch: Exception -> L21
        if (r8 != null) goto L6;
    L20:
        return null;
    L6:
        if (r8.size() == 0) goto L20;
        JSONArray r1 = new JSONArray();     // Catch: Exception -> L21
        Iterator<com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs> r9 = r8.iterator();     // Catch: Exception -> L21
    L10:
        if (r9.hasNext() == false) goto L19;
        com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs r2 = r9.next();     // Catch: Exception -> L21
        if (r2 == null) goto L10;
        if (TextUtils.isEmpty(r2.NB()) == true) goto L10;
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L21
        String[] r4 = r2.pvs().split("_");     // Catch: Exception -> L21
        if (r4.length != 2) goto L10;
        r3.put("id", r4[1]);     // Catch: Exception -> L21
        r3.put("md5", r2.icD());     // Catch: Exception -> L21
        r1.put(r3);     // Catch: Exception -> L21
        goto L10
    L19:
        return r1;
    L21:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", "getUgenParentTplIds: ", e);
        return null;
    }

    @DungeonFlag
    private JSONObject vG() {
        JSONObject r0 = new JSONObject();
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, so.icD().Jd());     // Catch: JSONException -> L27
        r0.put("name", so.icD().NB());     // Catch: JSONException -> L27
        sUS(r0);     // Catch: JSONException -> L27
        Context r1 = mnm.pvs();     // Catch: JSONException -> L27
        String r2 = "";
        if (r1 != null) goto L28;
    L9:
        r0.put("package_install_path", r2);     // Catch: JSONException -> L27
        r0.put("is_paid_app", so.icD().Wyp());     // Catch: JSONException -> L27
        r0.put("apk_sign", com.bytedance.sdk.openadsdk.common.pvs.yiw());     // Catch: JSONException -> L27
        r0.put("app_running_time", (System.currentTimeMillis() - Ju.pvs()) / 1000);     // Catch: JSONException -> L27
        r0.put("fmwname", DeviceUtils.Mxy(this.pvs));     // Catch: JSONException -> L27
        int r4 = 0;
        if (Ju.NB() == false) goto L12;
        int r3 = 1;
    L13:
        r0.put("is_init", r3);     // Catch: JSONException -> L27
        if (r1 == null) goto L26;
        int r5 = ((WindowManager) r1.getSystemService("window")).getDefaultDisplay().getRotation();     // Catch: JSONException -> L27
        if (r5 == 0) goto L24;
        if (r5 == 1) goto L23;
        if (r5 == 2) goto L22;
        if (r5 != 3) goto L25;
        r4 = 4;
    L25:
        r0.put("orientation_support", new JSONArray().put(r4));     // Catch: JSONException -> L27
        goto L26
    L22:
        r4 = 2;
        goto L25
    L23:
        r4 = 3;
        goto L25
    L24:
        r4 = 1;
        goto L25
    L12:
        r3 = 0;
        goto L13
    L28:
        r2 = r1.getPackageResourcePath();     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", "failed to get the application installation package path. error: " + th.getMessage());     // Catch: JSONException -> L27
    L26:
        return r0;
    }

    private boolean vG(JSONObject r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.length() <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    public JSONObject icD(JSONObject r5) {
        if (r5 != null) goto L15;
        return r5;
    L15:
        int r1 = r5.optInt("cypher", -1);     // Catch: Throwable -> L12
        String r2 = r5.optString(CrashHianalyticsData.MESSAGE);     // Catch: Throwable -> L12
        String r3 = r5.optString("auction_price", "");     // Catch: Throwable -> L12
        String r4 = icD(r1, r2);     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r4) == true) goto L17;
        JSONObject r6 = new JSONObject(r4);
        r6.put("auction_price", r3);     // Catch: Throwable -> L11
    L10:
        return r6;
    L17:
        return r5;
    L18:
        return r5;
    }

    @Override // com.bytedance.sdk.openadsdk.core.vA
    public com.bytedance.sdk.component.adexpress.pvs.vG.pvs pvs() {
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r1 = null;
        if (com.bytedance.sdk.openadsdk.core.settings.kj.pvs() == true) goto L5;
        return null;
    L5:
        long r2 = (System.currentTimeMillis() / 1000) - com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tpl_fetch_model", "date", 0);
        String r10 = mnm.Jd().od();
        String r12 = com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD("tpl_fetch_model", "last_url", "");
        if (r2 <= mnm.Jd().ae()) goto L8;
    L16:
        com.bytedance.sdk.component.yiw.icD.icD r3 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().vG();
        r3.icD(com.bytedance.sdk.openadsdk.NB.Jd.pvs(r3, r10));     // Catch: Exception -> L19
    L21:
        com.bytedance.sdk.component.yiw.icD r0 = r3.pvs();
        if (r0 == null) goto L35;
        if (r0.sUS() == false) goto L36;
        String r4 = r0.Jd();     // Catch: Exception -> L28
        r1 = com.bytedance.sdk.component.adexpress.pvs.vG.pvs.Jd(r4);     // Catch: Exception -> L28
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tpl_fetch_model", "date", Long.valueOf(System.currentTimeMillis() / 1000));     // Catch: Exception -> L28
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tpl_fetch_model", "model", r4);     // Catch: Exception -> L28
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tpl_fetch_model", "last_url", r10);     // Catch: Exception -> L28
        return r1;
    L36:
        return null;
    L37:
        return r1;
    L35:
        return null;
    L19:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", e.getMessage());
        goto L21
    L8:
        if (r2 < 0) goto L16;
        if (TextUtils.equals(r10, r12) == false) goto L16;
        String r5 = com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD("tpl_fetch_model", "model", "");
        if (TextUtils.isEmpty(r5) == true) goto L16;
        return com.bytedance.sdk.component.adexpress.pvs.vG.pvs.Jd(r5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.vA
    public com.bytedance.sdk.openadsdk.icD.NB pvs(JSONObject r13) {
        String r0 = "error unknown";
        long r1 = System.currentTimeMillis();
        String r4 = null;
        if (com.bytedance.sdk.openadsdk.core.settings.kj.pvs() == true) goto L5;
        return null;
    L5:
        if (r13 != null) goto L7;
    L63:
        return null;
    L7:
        if (r13.length() <= 0) goto L63;
        com.bytedance.sdk.openadsdk.Wyp.pvs.NB r3 = new com.bytedance.sdk.openadsdk.Wyp.pvs.NB(4);
        JSONObject r14 = pvs(PangleEncryptConstant.CryptDataScene.STATS_LOG, r13);
        com.bytedance.sdk.component.yiw.icD.Jd r5 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().icD();
        boolean r6 = false;
        r5.pvs(r14.toString(), mnm.Jd().cR());     // Catch: Throwable -> L61
        String r7 = jlb.Jd("/api/ad/union/sdk/stats/batch/");     // Catch: Throwable -> L61
        r3.pvs(r7).pvs(r5.vG()).pvs();     // Catch: Throwable -> L61
        r5.icD(r7);     // Catch: Throwable -> L61
        pvs(r5, r14);     // Catch: Throwable -> L61
        r5.icD("User-Agent", jlb.vG());     // Catch: Throwable -> L61
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().MY() == false) goto L13;
        r5.icD("_disable_retry", "1");     // Catch: Throwable -> L61
    L13:
        com.bytedance.sdk.component.yiw.icD r15 = r5.pvs();
        if (r15 != null) goto L18;
        return new com.bytedance.sdk.openadsdk.icD.NB(false, 0, "error unknown", false);
    L18:
        if (r15.sUS() == true) goto L20;
    L29:
        boolean r8 = false;
    L30:
        boolean r9 = false;
    L68:
        int r10 = r15.pvs();     // Catch: Throwable -> L37
        if (r15.sUS() == true) goto L40;
        r0 = r15.icD();     // Catch: Throwable -> L36
    L40:
        if (r15 != null) goto L42;
        boolean r11 = true;
    L43:
        if (r11 == false) goto L45;
    L47:
        com.bytedance.sdk.openadsdk.Wyp.pvs.NB r12 = r3.pvs(r6);
        if (r11 == false) goto L50;
        String r16 = null;
    L51:
        com.bytedance.sdk.openadsdk.Wyp.pvs.NB r17 = r12.vG(r16);
        if (r11 == false) goto L54;
        int r18 = com.bytedance.sdk.openadsdk.Wyp.pvs.NB.pvs;
    L55:
        com.bytedance.sdk.openadsdk.Wyp.pvs.NB r19 = r17.pvs(r18);
        if (r11 == true) goto L59;
        r4 = r15.icD();
    L59:
        r19.Jd(r4).vG();
        com.bytedance.sdk.openadsdk.icD.pvs.pvs.pvs(com.bytedance.sdk.openadsdk.icD.pvs.pvs.icD, r8, r10, System.currentTimeMillis() - r1);
        return new com.bytedance.sdk.openadsdk.icD.NB(r8, r10, r0, r9);
    L54:
        r18 = r10;
        goto L55
    L50:
        r16 = r15.Jd();
        goto L51
    L45:
        if (r15.sUS() == false) goto L47;
        r6 = true;
        goto L47
    L42:
        r11 = false;
    L39:
        r10 = 0;
        goto L40
    L20:
        if (TextUtils.isEmpty(r15.Jd()) == true) goto L29;
        JSONObject r20 = new JSONObject(r15.Jd());     // Catch: Throwable -> L38
        int r21 = r20.optInt("code", -1);     // Catch: Throwable -> L38
        r0 = r20.optString(RemoteMessageConst.DATA, "");     // Catch: Throwable -> L38
        if (r21 != 20000) goto L25;
        r8 = true;
    L27:
        if (r21 != 60005) goto L30;
        r9 = true;
        goto L68
    L25:
        r8 = false;
    L38:
        r8 = false;
        r9 = false;
    L61:
        com.bytedance.sdk.openadsdk.icD.pvs.pvs.pvs(com.bytedance.sdk.openadsdk.icD.pvs.pvs.icD, false, 0, System.currentTimeMillis() - r1);
        return new com.bytedance.sdk.openadsdk.icD.NB(false, 0, "error unknown", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.vA
    @WorkerThread
    @DungeonFlag
    public com.bytedance.sdk.openadsdk.icD.NB pvs(JSONObject r17, String r18, boolean r19) {
        long r5 = System.currentTimeMillis();     // Catch: Throwable -> L81
        String r8 = null;
        if (com.bytedance.sdk.openadsdk.core.settings.kj.pvs() == true) goto L6;
        return null;
    L6:
        com.bytedance.sdk.component.yiw.icD.Jd r7 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().icD();     // Catch: Throwable -> L81
        r7.icD(r18);     // Catch: Throwable -> L81
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Wby() == false) goto L9;
        r7.icD("_disable_retry", "1");     // Catch: Throwable -> L81
    L9:
        boolean r9 = true;
        if (r19 == false) goto L32;
        com.bytedance.sdk.openadsdk.core.settings.sUS r10 = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj();     // Catch: Throwable -> L81
        PangleEncryptConstant.CryptDataScene r11 = PangleEncryptConstant.CryptDataScene.APP_LOG;     // Catch: Throwable -> L81
        boolean r12 = r10.pvs(r11);     // Catch: Throwable -> L81
        byte[] r13 = NB(r17.toString());     // Catch: Throwable -> L81
        if (r12 == false) goto L24;
        Pair<Integer, byte[]> r14 = PangleEncryptManager.encryptType4WithoutBase64(r13);     // Catch: Throwable -> L81
        if (r14 == null) goto L20;
        Object r15 = r14.second;     // Catch: Throwable -> L81
        if (r15 == null) goto L20;
        if (((byte[]) r15).length <= 0) goto L20;
        byte[] r16 = (byte[]) r15;     // Catch: Throwable -> L81
        uc.icD(true);     // Catch: Throwable -> L81
    L26:
        if (r16 == null) goto L28;
        r7.icD("Content-Encoding", "union_sdk_encode");     // Catch: Throwable -> L81
        r7.icD("x-pgli18n", "4");     // Catch: Throwable -> L81
        r7.pvs("application/octet-stream;tt-data=a", r16);     // Catch: Throwable -> L81
    L33:
        if (r16 != null) goto L38;
        JSONObject r110 = com.bytedance.sdk.component.utils.pvs.pvs(r17);     // Catch: Throwable -> L81
        if (vG(r110) == true) goto L37;
        r110 = r17;
    L37:
        pvs(Jd(r110), r7);     // Catch: Throwable -> L81
        r7.pvs(r110.toString(), mnm.Jd().cR());     // Catch: Throwable -> L81
    L38:
        com.bytedance.sdk.openadsdk.Wyp.pvs.NB r111 = new com.bytedance.sdk.openadsdk.Wyp.pvs.NB(3);     // Catch: Throwable -> L81
        r111.pvs(r18).pvs(r7.vG()).pvs();     // Catch: Throwable -> L81
        com.bytedance.sdk.component.yiw.icD r0 = r7.pvs();     // Catch: Throwable -> L81
        if (r0 != null) goto L41;
    L45:
        boolean r20 = false;
    L46:
        String r112 = "error unknown";
        if (r0 == null) goto L49;
        int r113 = r0.pvs();     // Catch: Throwable -> L81
    L50:
        if (r20 == false) goto L52;
    L54:
        if (r0 != null) goto L56;
    L58:
        boolean r114 = false;
    L59:
        if (r0 != null) goto L61;
        boolean r115 = true;
    L62:
        if (r115 == false) goto L64;
    L66:
        r9 = false;
    L67:
        com.bytedance.sdk.openadsdk.Wyp.pvs.NB r21 = r111.pvs(r9);     // Catch: Throwable -> L81
        if (r115 == false) goto L70;
        String r116 = null;
    L71:
        com.bytedance.sdk.openadsdk.Wyp.pvs.NB r22 = r21.vG(r116);     // Catch: Throwable -> L81
        if (r115 == false) goto L74;
        int r117 = com.bytedance.sdk.openadsdk.Wyp.pvs.NB.pvs;     // Catch: Throwable -> L81
    L75:
        com.bytedance.sdk.openadsdk.Wyp.pvs.NB r23 = r22.pvs(r117);     // Catch: Throwable -> L81
        if (r115 == true) goto L79;
        r8 = r0.icD();     // Catch: Throwable -> L81
    L79:
        r23.Jd(r8).vG();     // Catch: Throwable -> L81
        pvs(r17, r19);     // Catch: Throwable -> L81
        com.bytedance.sdk.openadsdk.icD.pvs.pvs.pvs(com.bytedance.sdk.openadsdk.icD.pvs.pvs.pvs, r20, r113, System.currentTimeMillis() - r5);     // Catch: Throwable -> L81
        return new com.bytedance.sdk.openadsdk.icD.NB(r20, r113, r112, r114);
    L74:
        r117 = r113;
        goto L75
    L70:
        r116 = r0.Jd();     // Catch: Throwable -> L81
        goto L71
    L64:
        if (r0.sUS() == false) goto L66;
    L61:
        r115 = false;
        goto L62
    L56:
        if (r0.icD() == null) goto L58;
        r112 = r0.icD();     // Catch: Throwable -> L81
        goto L58
    L52:
        if (r113 != 200) goto L54;
        r112 = "server say not success";
        r114 = true;
        goto L59
    L49:
        r113 = 0;
        goto L50
    L41:
        if (r0.sUS() == false) goto L45;
        if (TextUtils.isEmpty(r0.Jd()) == true) goto L45;
        r20 = NB(new JSONObject(r0.Jd()));     // Catch: Throwable -> L81
        goto L46
    L28:
        r16 = PangleEncryptManager.encryptV3(r13);     // Catch: Throwable -> L81
        if (r16 == null) goto L31;
        pvs(icD(), r7);     // Catch: Throwable -> L81
        r7.pvs("application/octet-stream;tt-data=a", r16);     // Catch: Throwable -> L81
        goto L33
    L31:
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", "V3 encrypt failed");     // Catch: Throwable -> L81
    L20:
        if (r14 == null) goto L22;
        int r118 = ((Integer) r14.first).intValue();     // Catch: Throwable -> L81
    L23:
        uc.icD(false);     // Catch: Throwable -> L81
        uc.pvs(1, r11, r118);     // Catch: Throwable -> L81
        goto L24
    L22:
        r118 = 0;
    L24:
        r16 = null;
        goto L26
    L32:
        r16 = null;
    L81:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", "uploadEvent error", th);
        return new com.bytedance.sdk.openadsdk.icD.NB(false, 509, "service_busy", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.vA
    public void pvs(final AdSlot r9, final com.bytedance.sdk.openadsdk.core.model.uc r10, final int r11, vA.pvs r12) {
        final com.bytedance.sdk.openadsdk.core.pvs.pvs r6 = new com.bytedance.sdk.openadsdk.core.pvs.pvs(r12);
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        final String r2 = "getAd";
        Ju.icD().post(new AnonymousClass1(this, r2, r9, r10, r11, r6));
        return;
    L6:
        icD(r9, r10, r11, r6);
    }

    @Override // com.bytedance.sdk.openadsdk.core.vA
    public void pvs(String r2) {
        com.bytedance.sdk.component.yiw.icD.icD r0 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().vG();
        r0.icD(r2);
        r0.pvs("upload_bidding");
        r0.pvs(7);
        r0.pvs(new AnonymousClass8(this));
    }

    @Override // com.bytedance.sdk.openadsdk.core.vA
    public void pvs(@NonNull String r2, List<FilterWord> r3, String r4, String r5, String r6) {
        if (com.bytedance.sdk.openadsdk.core.settings.kj.pvs() == true) goto L5;
        return;
    L5:
        JSONObject r7 = icD(r2, r3, r4, r5, r6);
        if (r7 != null) goto L8;
        return;
    L8:
        com.bytedance.sdk.component.yiw.icD.Jd r8 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().icD();
        String r9 = jlb.Jd("/api/ad/union/dislike_event/");
        JSONObject r10 = pvs(PangleEncryptConstant.CryptDataScene.DISLIKE, r7);
        String r11 = null;
        if (r10 == null) goto L11;
        r11 = r10.toString();
    L11:
        pvs(r8, r10);
        r8.icD(r9);
        r8.Jd(r11);
        final com.bytedance.sdk.openadsdk.Wyp.pvs.NB r12 = new com.bytedance.sdk.openadsdk.Wyp.pvs.NB(6);
        r12.pvs(r9).icD(r11).pvs();
        r8.pvs(7);
        r8.pvs("dislike");
        r8.pvs(new AnonymousClass6(this, r12));
    }

    @Override // com.bytedance.sdk.openadsdk.core.vA
    public void pvs(JSONObject r5, final vA.icD r6) {
        if (com.bytedance.sdk.openadsdk.core.settings.kj.pvs() == true) goto L7;
        if (r6 == null) goto L23;
        r6.pvs(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
        return;
    L23:
        return;
    L7:
        if (r5 == null) goto L24;
        if (r6 == null) goto L25;
        JSONObject r7 = pvs(PangleEncryptConstant.CryptDataScene.REWARD_VERIFY, r5);
        final com.bytedance.sdk.openadsdk.Wyp.pvs.NB r0 = new com.bytedance.sdk.openadsdk.Wyp.pvs.NB(5);
        com.bytedance.sdk.component.yiw.icD.Jd r1 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().icD();
        String r2 = com.bytedance.sdk.openadsdk.NB.Jd.pvs(r1, jlb.Jd("/api/ad/union/sdk/reward_video/reward/"));     // Catch: Exception -> L13
        r1.icD(r2);     // Catch: Exception -> L13
        r0.pvs(r2);     // Catch: Exception -> L13
    L15:
        pvs(r1, r7);
        if (r7 == null) goto L18;
        String r8 = r7.toString();
    L19:
        r1.Jd(r8);
        r0.pvs(r1.vG()).pvs();
        r1.pvs(10);
        r1.pvs("reward");
        r1.pvs(new AnonymousClass7(this, r0, r6));
        return;
    L18:
        r8 = "";
    L13:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NetApiImpl", e.getMessage());
        goto L15
    L25:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.vA
    public void pvs(JSONObject r2, String r3) {
        com.bytedance.sdk.component.yiw.icD.Jd r0 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().icD();
        r0.icD(r3);
        r0.pvs(r2);
        r0.pvs(5);
        r0.pvs("apm_pv");
        r0.pvs(new AnonymousClass9(this));
    }
}
