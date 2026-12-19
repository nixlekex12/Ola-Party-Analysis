package com.bytedance.sdk.component.adexpress.dynamic.Jd;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.icD.Ju;
import com.bytedance.sdk.component.utils.uc;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qh {
    private static String icD;
    private static final Set<String> pvs = null;

    static {
        pvs = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"dislike", "close", "close-fill", "webview-close"})));
    }

    public static double icD(String r2) {
        return Double.parseDouble(new JSONObject(r2).optString("fontSize"));
    L4:
        return 0.0d;
    }

    public static boolean icD() {
        if (TextUtils.isEmpty(icD) == false) goto L6;
        return false;
    L6:
        return true;
    }

    public static int[] icD(String r3, float r4, boolean r5) {
        TextView r1 = new TextView(com.bytedance.sdk.component.adexpress.Jd.pvs());     // Catch: Exception -> L8
        r1.setTextSize(r4);     // Catch: Exception -> L8
        r1.setText(r3);     // Catch: Exception -> L8
        r1.setIncludeFontPadding(false);     // Catch: Exception -> L8
        if (r5 == false) goto L6;
        r1.setSingleLine();     // Catch: Exception -> L8
    L6:
        r1.measure(-2, -2);     // Catch: Exception -> L8
        return new int[]{r1.getMeasuredWidth() + 2, r1.getMeasuredHeight() + 2};
    L9:
        return new int[]{0, 0};
    }

    private static icD.vG pvs(icD.vG r2, String r3, String r4, String r5) {
        if (r3.contains("union") == false) goto L6;
    L4:
        r2.pvs = 0.0f;
        r2.icD = 0.0f;
        return r2;
    L6:
        if (TextUtils.isEmpty(r5) == false) goto L9;
        r5 = pvs(r3);
    L9:
        if (TextUtils.isEmpty(r5) == true) goto L4;
        return pvs(r5, r4);
    }

    public static icD.vG pvs(String r1, String r2) {
        return pvs(r1, r2, false);
    }

    public static icD.vG pvs(String r19, String r20, String r21, boolean r22, boolean r23, int r24, com.bytedance.sdk.component.adexpress.dynamic.vG.so r25, double r26, int r28, double r29, String r31, Ju r32) {
        String r0 = r19;
        int r3 = r24;
        String r5 = r32.Jd();
        int r6 = r32.yiw();
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L15;
        if (r28 == 4) goto L15;
        if (TextUtils.equals(r20, "text_star") == true) goto L14;
        if (TextUtils.equals(r20, "score-count") == true) goto L14;
        if (TextUtils.equals(r20, "score-count-type-1") == true) goto L14;
        if (TextUtils.equals(r20, "score-count-type-2") == false) goto L15;
    L14:
        return new icD.vG(0.0f, 0.0f);
    L15:
        icD.vG r7 = new icD.vG();
        if (r0.startsWith("<svg") == false) goto L18;
    L248:
        if ("close".equals(r20) == false) goto L242;
        float r1 = (float) new JSONObject(r21).optDouble("fontSize");     // Catch: Exception -> L247
        r7.pvs = r1;     // Catch: Exception -> L247
        r7.icD = r1;     // Catch: Exception -> L247
        return r7;
    L242:
        r7.pvs = 10.0f;
        r7.icD = 10.0f;
        return r7;
    L18:
        if (pvs.contains(r20) == true) goto L248;
        if ("logo".equals(r20) == false) goto L49;
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == true) goto L37;
        if (TextUtils.isEmpty(r19) == true) goto L29;
        if (r0.contains("adx:") == false) goto L29;
    L31:
        if (icD() == false) goto L35;
        return pvs(r7, r0, r21, icD);
    L35:
        return pvs(r7, r0, r21, "");
    L29:
        if (icD() == true) goto L31;
    L37:
        if ("union".equals(r0) == false) goto L39;
        float r4 = 10.0f;
    L40:
        r7.pvs = r4;
        r7.icD = 10.0f;
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L47;
        String r2 = r20 + r0;
        float r8 = (float) icD(r21);
        if (r2.contains("logoad") == true) goto L45;
        r7.icD = r8;
        goto L47
    L45:
        return pvs(uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_logo_en"), r21);
    L47:
        return r7;
    L39:
        r4 = 20.0f;
        goto L40
    L49:
        if ("development-name".equals(r20) == false) goto L53;
        r0 = uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_text_privacy_development") + r0;
    L53:
        if ("app-version".equals(r20) == false) goto L57;
        r0 = uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_text_privacy_app_version") + r0;
    L57:
        if ("score-count".equals(r20) == false) goto L69;
        int r9 = Integer.parseInt(r0);     // Catch: NumberFormatException -> L60
    L62:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L67;
        if (r9 >= 0) goto L67;
        return new icD.vG(0.0f, 0.0f);
    L67:
        return pvs("(" + String.format(uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_comment_num"), new Object[]{Integer.valueOf(r9)}) + ")", r21);
    L60:
        r9 = 0;
        goto L62
    L69:
        if ("score-count-type-2".equals(r20) == false) goto L81;
        int r10 = Integer.parseInt(r0);     // Catch: NumberFormatException -> L72
    L74:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L79;
        if (r10 >= 0) goto L79;
        return new icD.vG(0.0f, 0.0f);
    L79:
        return pvs("(" + String.format(new DecimalFormat("###,###,###").format(r10), new Object[]{Integer.valueOf(r10)}) + ")", r21);
    L72:
        r10 = 0;
        goto L74
    L81:
        if ("feedback-dislike".equals(r20) == false) goto L89;
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L87;
        icD.vG r11 = new icD.vG();
        float r12 = (float) icD(r21);
        r11.pvs = r12;
        r11.icD = r12;
        return r11;
    L87:
        return pvs(uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_feedback"), r21);
    L89:
        if ("skip-with-time-countdown".equals(r20) == true) goto L223;
        if (TextUtils.equals("skip-with-countdowns-video-countdown", r20) == true) goto L223;
        if (TextUtils.equals("skip-with-countdowns-skip-btn", r20) == false) goto L98;
        return pvs("| " + uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_screen_skip_tx"), r21);
    L98:
        if (TextUtils.equals("skip-with-countdowns-skip-countdown", r20) == false) goto L102;
        return pvs("| ".concat(String.valueOf(String.format(uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_full_skip_count_down"), new Object[]{"00"}))), r21);
    L102:
        if ("skip-with-time-skip-btn".equals(r20) == false) goto L109;
        icD.vG r13 = pvs("| " + uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_screen_skip_tx"), r21);
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == true) goto L252;
    L107:
        return r13;
    L252:
        r13.icD = (float) ((((double) r13.icD) * new JSONObject(r21).optDouble("lineHeight")) / 1.2d);     // Catch: Throwable -> L244
    L106:
        r13.pvs = r13.icD;
        goto L107
    L109:
        if ("skip".equals(r20) == false) goto L113;
        return pvs(uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_screen_skip_tx"), r21);
    L113:
        if ("timedown".equals(r20) == false) goto L117;
        return pvs("0.0", r21);
    L117:
        if ("text_star".equals(r20) == false) goto L129;
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L127;
        if (r29 < 0.0d) goto L125;
        if (r29 <= 5.0d) goto L127;
    L125:
        return new icD.vG(0.0f, 0.0f);
    L127:
        return pvs("0.0", r21);
    L129:
        if (TextUtils.equals("privacy-detail", r20) == false) goto L133;
        return pvs("Permission list | Privacy policy", r21);
    L133:
        if ("arrowButton".equals(r20) == false) goto L137;
        return pvs("Download", r21);
    L137:
        if ("text".equals(r20) == false) goto L149;
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L149;
        if (TextUtils.isEmpty(r0) == false) goto L149;
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r14 = r25.Wyp().NB();
        if (r14 == null) goto L149;
        if (r14.HWd() == null) goto L147;
        r0 = r25.Wyp().NB().HWd().optString(com.bytedance.sdk.component.adexpress.Jd.yiw.vG(com.bytedance.sdk.component.adexpress.Jd.pvs()));
        goto L149
    L147:
        r0 = "";
    L149:
        if ("fillButton".equals(r20) == true) goto L221;
        if ("text".equals(r20) == true) goto L221;
        if ("button".equals(r20) == true) goto L221;
        if ("downloadWithIcon".equals(r20) == true) goto L221;
        if ("downloadButton".equals(r20) == true) goto L221;
        if ("laceButton".equals(r20) == true) goto L221;
        if ("cardButton".equals(r20) == true) goto L221;
        if ("colourMixtureButton".equals(r20) == true) goto L221;
        if ("arrowButton".equals(r20) == true) goto L221;
        if ("source".equals(r20) == true) goto L221;
        if (TextUtils.equals("app-version", r20) == true) goto L221;
        if (TextUtils.equals("development-name", r20) == true) goto L221;
        JSONObject r15 = new JSONObject(r21);     // Catch: JSONException -> L246
        int r16 = r0.length();     // Catch: JSONException -> L246
        float r17 = (float) r15.optDouble("fontSize");     // Catch: JSONException -> L246
        float r18 = (float) r15.optDouble("letterSpacing");     // Catch: JSONException -> L246
        float r27 = (float) r15.optDouble("lineHeight");     // Catch: JSONException -> L246
        float r30 = (float) r15.optDouble("maxWidth");     // Catch: JSONException -> L246
        float r33 = (r16 * (r17 + r18)) - r18;     // Catch: JSONException -> L246
        com.bytedance.sdk.component.utils.Ju.pvs("DynamicBaseWidget", "getDomSizeFromNative letterSpacing==" + r18 + ",lineHeight==" + r27 + ",maxWidth ==" + r30 + ",totalStrLength" + r33);     // Catch: JSONException -> L246
        if ("muted".equals(r20) == false) goto L178;
        r7.pvs = r17;     // Catch: JSONException -> L246
        r7.icD = r17;     // Catch: JSONException -> L246
        return r7;
    L178:
        if ("star".equals(r20) == false) goto L192;
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == true) goto L182;
    L189:
        icD.vG r34 = pvs("str", r21);     // Catch: JSONException -> L246
        r34.pvs = r17 * 5.0f;     // Catch: JSONException -> L246
        return r34;
    L182:
        if (r29 < 0.0d) goto L188;
        if (r29 > 5.0d) goto L188;
        if (r28 == 4) goto L189;
    L188:
        return new icD.vG(0.0f, 0.0f);
    L192:
        if (RemoteMessageConst.Notification.ICON.equals(r20) == false) goto L195;
        r7.pvs = r17;     // Catch: JSONException -> L246
        r7.icD = r17;     // Catch: JSONException -> L246
        return r7;
    L195:
        if (r22 == false) goto L202;
        int r35 = ((int) (r33 / r30)) + 1;     // Catch: JSONException -> L246
        if (r23 == false) goto L200;
        if (r35 < r3) goto L200;
        r35 = r3;
    L200:
        float r36 = (float) (((double) ((r27 * r17) * r35)) * 1.2d);     // Catch: JSONException -> L246
    L201:
        float r37 = r30;
    L207:
        if ("title".equals(r20) == true) goto L255;
    L218:
        r7.pvs = r37;     // Catch: JSONException -> L246
        r7.icD = r36;     // Catch: JSONException -> L246
        goto L219
    L255:
        icD.vG r38 = pvs(r0.replace('\n', ' '), r21, false);     // Catch: Exception -> L245
        if (r22 == false) goto L217;
        int r39 = ((int) (r33 / r30)) + 1;     // Catch: Exception -> L245
        if (r23 == false) goto L215;
        if (r39 < r3) goto L215;
    L216:
        r38.icD *= r3;     // Catch: Exception -> L245
    L215:
        r3 = r39;
    L217:
        return r38;
    L202:
        r36 = (float) (((double) (r27 * r17)) * 1.2d);     // Catch: JSONException -> L246
        if (r33 > r30) goto L201;
        r37 = r33;
    L219:
        return r7;
    L221:
        return pvs(r0, r21);
    L223:
        if (r32.pvs() == false) goto L233;
        if (com.bytedance.sdk.component.adexpress.Jd.sUS.icD(r5) == false) goto L233;
        if ((((int) (r26 + 0.5d)) - r6) >= 10) goto L231;
        return pvs(String.format(uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_full_skip"), new Object[]{"0"}), r21);
    L231:
        return pvs(String.format(uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_full_skip"), new Object[]{"00"}), r21);
    L233:
        if (r26 >= 10.0d) goto L237;
        return pvs("0S", r21);
    L237:
        return pvs("00S", r21);
    }

    public static icD.vG pvs(String r4, String r5, boolean r6) {
        icD.vG r0 = new icD.vG();
        JSONObject r1 = new JSONObject(r5);     // Catch: Exception -> L7
        int[] r7 = pvs(r4, (float) icD(r5), r6);     // Catch: Exception -> L7
        r0.pvs = r7[0];     // Catch: Exception -> L7
        r0.icD = r7[1];     // Catch: Exception -> L7
        if (r1.optDouble("lineHeight", 1.0d) != 0.0d) goto L6;
        r0.icD = 0.0f;     // Catch: Exception -> L7
    L6:
        return r0;
    }

    public static String pvs() {
        return icD;
    }

    public static String pvs(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "";
    L5:
        String[] r4 = r3.split("adx:");
        if (r4 != null) goto L8;
    L12:
        return "";
    L8:
        if (r4.length < 2) goto L12;
        return r4[1];
    }

    public static int[] pvs(String r2, float r3, boolean r4) {
        int[] r5 = icD(r2, r3, r4);
        return new int[]{com.bytedance.sdk.component.adexpress.Jd.yiw.icD(com.bytedance.sdk.component.adexpress.Jd.pvs(), r5[0]), com.bytedance.sdk.component.adexpress.Jd.yiw.icD(com.bytedance.sdk.component.adexpress.Jd.pvs(), r5[1])};
    }
}
