package com.apm.insight.b;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.l.o;
import com.apm.insight.l.r;
import com.apm.insight.l.v;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.q;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class b {
    static volatile boolean a = true;
    private static volatile boolean f;
    private long A;
    private final Runnable B;
    private int C;
    private List<Pattern> D;
    private File E;
    Pattern b;
    private c c;
    private final Context d;
    private volatile boolean e;
    private long g;
    private File h;
    private boolean i;
    private JSONObject j;
    private JSONObject k;
    private String l;
    private String m;
    private String n;
    private String o;
    private JSONArray p;
    private JSONObject q;
    private int r;
    private long s;
    private JSONArray t;
    private JSONArray u;
    private JSONObject v;
    private boolean w;
    private final Object x;
    private volatile boolean y;
    private long z;

    static {
    }

    public b(Context r4) {
        this.g = -1;
        this.i = true;
        this.l = "unknown";
        this.m = "unknown";
        this.n = "unknown";
        this.o = "npth_inner_default";
        this.s = -1;
        this.x = new Object();
        this.z = -1;
        this.A = 0;
        this.B = new AnonymousClass1(this);
        this.C = 0;
        this.D = null;
        this.b = null;
        this.E = null;
        this.d = r4;
    }

    private static String a(float r1) {
        if (r1 > 0.0f) goto L7;
        return "0%";
    L7:
        if (r1 > 0.1f) goto L11;
        return "0% - 10%";
    L11:
        if (r1 > 0.3f) goto L15;
        return "10% - 30%";
    L15:
        if (r1 > 0.6f) goto L19;
        return "30% - 60%";
    L19:
        if (r1 > 0.9f) goto L22;
        return "60% - 90%";
    L22:
        return "90% - 100%";
    }

    private static String a(float r2, float r3) {
        if (r3 <= 0.0f) goto L7;
        return a(r2 / r3);
    L7:
        if (r2 <= 0.0f) goto L9;
        return "100%";
    L9:
        return "0%";
    }

    private JSONObject a(String r4, JSONArray r5) {
        JSONObject r0 = new JSONObject();
        JSONArray r1 = com.apm.insight.l.l.a(256, TJ.FLAG_FORCESSE3, r5);
        if (r1.length() == r5.length()) goto L9;
        this.r++;
    L9:
        r0.put(CrashHianalyticsData.THREAD_NAME, r4);     // Catch: JSONException -> L7
        r0.put("thread_stack", r1);     // Catch: JSONException -> L7
        return r0;
    L7:
        return null;
    }

    private void a(String r31, JSONObject r32) {
        SystemClock.uptimeMillis();
        String[] r2 = r31.split("\n");
        float[] r4 = {-1.0f, -1.0f, -1.0f};
        HashMap r5 = new HashMap();
        HashMap r6 = new HashMap();
        HashMap r7 = new HashMap();
        HashMap r8 = new HashMap();
        HashMap r9 = new HashMap();
        int r10 = r2.length;
        String r11 = "unknown";
        String r15 = "unknown";
        String r16 = r15;
        int r13 = 0;
        char r14 = 0;
        boolean r17 = false;
    L4:
        if (r13 >= r10) goto L205;
        String r3 = r2[r13];
        if (TextUtils.isEmpty(r3) == false) goto L9;
        r6 = r6;
        HashMap r25 = r7;
        HashMap r26 = r8;
        r9 = r9;
        String r22 = r11;
    L204:
        r13 = r13 + 1;
        r2 = r2;
        r10 = r10;
        r11 = r22;
        r7 = r25;
        r8 = r26;
        r9 = r9;
        r6 = r6;
        goto L4
    L9:
        if (r14 == 0) goto L198;
        if (r14 != 1) goto L12;
        r6 = r6;
        r25 = r7;
        r26 = r8;
        r9 = r9;
        r22 = r11;
        char r23 = r14;
        r3 = r3.trim();
        String r0 = r3.toLowerCase();
        if (r0.startsWith("shortmsg") == false) goto L164;
        r3.substring(r3.indexOf(58));
        boolean r12 = false;
    L167:
        if (r0.contains("input dispatch") == false) goto L171;
        String r1 = "Input dispatching timed out";
    L169:
        r16 = r1;
    L183:
        if (r12 == false) goto L185;
        char r18 = 4;
        r14 = 2;
    L202:
        if (r14 < r18) goto L204;
    L206:
        r32.put("anr_tag", r15);
        r32.put("anr_has_ago", String.valueOf(r17));
        r32.put("anr_reason", r16);
        a(r25, r32, "app");
        a(r5, r32, "total");
        if (r6.isEmpty() == false) goto L209;
        r32.put("npth_anr_systemserver_total", "not found");
    L211:
        if (r9.isEmpty() == false) goto L213;
        r32.put("npth_anr_kswapd_total", "not found");
    L215:
        if (r26.isEmpty() == false) goto L217;
        r32.put("npth_anr_dex2oat_total", "not found");
        return;
    L217:
        r32.put("npth_anr_dex2oat_total", b(r.a(r26).floatValue()));
        return;
    L213:
        r32.put("npth_anr_kswapd_total", b(r.a(r9).floatValue()));
        goto L215
    L209:
        r32.put("npth_anr_systemserver_total", b(r.a(r6).floatValue()));
    L185:
        String r19 = r3.trim();
        if (r19.startsWith("Load:") == false) goto L201;
        String[] r20 = r19.replace("Load:", "").trim().split("/");
        if (3 != r20.length) goto L193;
        int r21 = 0;
    L191:
        if (r21 >= r20.length) goto L193;
        r4[r21] = Float.valueOf(r20[r21]).floatValue();
        r21 = r21 + 1;
    L193:
        r18 = 4;
        r14 = 3;
    L201:
        r14 = r23;
        r18 = 4;
        goto L202
    L171:
        if (r0.contains("broadcast of intent") == false) goto L174;
        r1 = "Broadcast of Intent";
        goto L169
    L174:
        if (r0.contains("executing service") == false) goto L180;
        if ("null".equalsIgnoreCase(r15) == false) goto L178;
        r15 = r3.substring(r3.indexOf("service ") + 8).trim();
    L178:
        r16 = "executing service";
        goto L183
    L180:
        if (r0.contains("service.startforeground") == false) goto L182;
        r1 = "not call Service.startForeground";
        goto L169
    L182:
        r16 = r22;
        goto L183
    L164:
        if (r0.startsWith("reason:") == false) goto L196;
        r3.substring(r3.indexOf(58));
        r12 = true;
        goto L167
    L196:
        if (r0.contains("appfreeze") == false) goto L201;
        r16 = "AppFreeze";
        r18 = 4;
        r14 = '\n';
        goto L202
    L12:
        if (r14 != 2) goto L14;
        r6 = r6;
        r25 = r7;
        r26 = r8;
        r9 = r9;
        r22 = r11;
        r23 = r14;
        goto L185
    L14:
        if (r14 == 3) goto L16;
        r6 = r6;
        r25 = r7;
        r26 = r8;
        r9 = r9;
        r22 = r11;
        r23 = r14;
        goto L201
    L16:
        String[] r110 = r3.split("\\s");
        r22 = r11;
        r23 = r14;
        if (r110.length >= 2) goto L21;
        r25 = r7;
    L19:
        r26 = r8;
        r9 = r9;
        goto L201
    L21:
        if ("CPU".equalsIgnoreCase(r110[0]) == false) goto L41;
        if ("usage".equalsIgnoreCase(r110[1]) == false) goto L41;
        if (r3.contains("ago") == false) goto L28;
        r17 = true;
    L28:
        if (r5.isEmpty() == true) goto L30;
    L39:
        r6 = r6;
        r25 = r7;
        r26 = r8;
        r9 = r9;
        r18 = 4;
        r14 = 4;
        goto L202
    L30:
        if (r6.isEmpty() == false) goto L39;
        if (r7.isEmpty() == false) goto L39;
        if (r9.isEmpty() == false) goto L39;
        if (r8.isEmpty() == false) goto L39;
        r6 = r6;
        r25 = r7;
        r26 = r8;
        r9 = r9;
        r14 = r23;
        r18 = 4;
    L41:
        if (r5.isEmpty() == true) goto L52;
        if (r6.isEmpty() == true) goto L52;
        if (r7.isEmpty() == true) goto L52;
        if (r9.isEmpty() == true) goto L52;
        if (r8.isEmpty() == false) goto L39;
    L52:
        if (r5.isEmpty() == false) goto L57;
        if (r110[1].equalsIgnoreCase("TOTAL:") == false) goto L57;
        String r111 = "";
        HashMap r24 = r5;
        r25 = r7;
    L83:
        if (r24 == null) goto L19;
        int r27 = 0;
    L86:
        if (r110[r27].contains("%") == true) goto L226;
        r27 = r27 + 1;
        if (r27 < r110.length) goto L86;
    L226:
        float r28 = Float.valueOf(r110[r27].replace("%", "")).floatValue();     // Catch: Throwable -> L98
        r26 = r8;
        String r29 = r111 + "total";     // Catch: Throwable -> L221
        if (r24 != r5) goto L95;
    L230:
        r24.put(r29, Float.valueOf(r28));     // Catch: Throwable -> L220
    L101:
        int r30 = r27 + 3;
        char r33 = 0;
    L103:
        if (r30 >= r110.length) goto L157;
        String r34 = "kernel";
        r6 = r6;
        if (r33 == 0) goto L122;
        if (r33 == 1) goto L125;
        if (r33 != 2) goto L111;
        r33 = r33;
    L128:
        if ("iowait".equalsIgnoreCase(r110[r30]) == false) goto L131;
        r34 = "iowait";
        r33 = 3;
    L140:
        if (r34 != null) goto L222;
        r110 = r110;
    L154:
        if (r33 >= 6) goto L201;
        r30 = r30 + 3;
        r110 = r110;
        r6 = r6;
        goto L103
    L222:
        float r35 = Float.valueOf(r110[r30 - 1].replace("%", "")).floatValue();     // Catch: Throwable -> L149
        String r36 = r111 + r34;     // Catch: Throwable -> L149
        if (r24 != r5) goto L146;
    L224:
        r24.put(r36, Float.valueOf(r35));     // Catch: Throwable -> L219
    L150:
        r24.put(r111 + r34, Float.valueOf(-1.0f));
        goto L154
    L146:
        r35 = r35 / com.apm.insight.l.d.e();     // Catch: Throwable -> L219
    L149:
        r110 = r110;
    L131:
        if ("irq".equalsIgnoreCase(r110[r30]) == false) goto L134;
        r34 = "irq";
        r33 = 4;
    L134:
        if ("softirq".equalsIgnoreCase(r110[r30]) == false) goto L137;
        r34 = "softirq";
        r33 = 5;
    L137:
        if ("softirq".equalsIgnoreCase(r110[r30]) == false) goto L139;
        r34 = "softirq";
        r33 = 6;
    L139:
        r33 = r33;
        r34 = null;
        goto L140
    L111:
        if (r33 != 3) goto L113;
        r33 = r33;
        goto L131
    L113:
        if (r33 == 4) goto L117;
        r33 = r33;
        if (r33 == 5) goto L137;
    L117:
        r33 = r33;
    L125:
        if ("kernel".equalsIgnoreCase(r110[r30]) == false) goto L128;
        r33 = 2;
        goto L140
    L122:
        if ("user".equalsIgnoreCase(r110[r30]) == false) goto L125;
        r34 = "user";
        r33 = 1;
        goto L140
    L157:
        r6 = r6;
    L100:
        r24.put(r111 + "total", Float.valueOf(-1.0f));
        goto L101
    L95:
        r28 = r28 / com.apm.insight.l.d.e();     // Catch: Throwable -> L220
    L99:
        r9 = r9;
    L98:
        r26 = r8;
    L57:
        if (r3.contains(this.d.getPackageName()) == false) goto L67;
        r111 = "";
        int r37 = 0;
    L60:
        if (r37 >= r110.length) goto L66;
        String r210 = r111;
        if (r110[r37].contains(this.d.getPackageName()) == false) goto L64;
        StringBuilder r112 = new StringBuilder();
        String r113 = r110[r37];
        r112.append(r113.substring(r113.indexOf(47) + 1, r110[r37].length() - 1));
        r112.append('_');
        r111 = r112.toString();
    L65:
        r37 = r37 + 1;
        b this = this;
        r7 = r7;
        goto L60
    L64:
        r111 = r210;
        goto L65
    L66:
        r25 = r7;
        r24 = r25;
        goto L83
    L67:
        r25 = r7;
        if (r6.isEmpty() == false) goto L73;
        if (r3.contains("system_server:") == false) goto L73;
        r111 = "";
        r24 = r6;
    L73:
        if (r9.isEmpty() == false) goto L78;
        if (r3.contains("kswapd") == false) goto L78;
        r111 = "";
        r24 = r9;
    L78:
        if (r8.isEmpty() == true) goto L80;
    L82:
        r111 = "";
        r24 = null;
        goto L83
    L80:
        if (r3.contains("dex2oat") == false) goto L82;
        r111 = "";
        r24 = r8;
        goto L83
    L198:
        r6 = r6;
        r25 = r7;
        r26 = r8;
        r9 = r9;
        r22 = r11;
        r23 = r14;
        String r38 = r3.trim();
        if (r38.startsWith("tag:") == false) goto L201;
        r15 = r38.replace("tag:", "").trim();
        r18 = 4;
        r14 = 1;
        goto L202
    L205:
        r6 = r6;
        r25 = r7;
        r26 = r8;
        r9 = r9;
        goto L206
    }

    private static void a(HashMap<String, Float> r9, JSONObject r10, String r11) {
        String r12 = "npth_anr_" + r11;
        if (r9.isEmpty() == false) goto L6;
        String r13 = r12 + "_total";
        String r14 = "not found";
    L5:
        r10.put(r13, r14);
        return;
    L6:
        Iterator<Map.Entry<String, Float>> r15 = r9.entrySet().iterator();
        float r0 = 0.0f;
        float r2 = 0.0f;
        float r3 = 0.0f;
        float r4 = 0.0f;
        float r5 = 0.0f;
    L8:
        if (r15.hasNext() == false) goto L24;
        Map.Entry<String, Float> r6 = r15.next();
        String r7 = r6.getKey();
        if (r7.endsWith("user") == true) goto L11;
        if (r7.endsWith("kernel") == true) goto L14;
        if (r7.endsWith("iowait") == true) goto L17;
        if (r7.endsWith("irq") == true) goto L20;
        if (r7.endsWith("softirq") == false) goto L8;
        r5 = r5 + r6.getValue().floatValue();
        goto L8
    L20:
        r4 = r4 + r6.getValue().floatValue();
        goto L8
    L17:
        r3 = r3 + r6.getValue().floatValue();
        goto L8
    L14:
        r2 = r2 + r6.getValue().floatValue();
        goto L8
    L11:
        r0 = r0 + r6.getValue().floatValue();
        goto L8
    L24:
        float r1 = (((r0 + r2) + r3) + r4) + r5;
        r10.put(r12 + "_total", b(r1));
        r10.put(r12 + "_kernel_user_ratio", a(r2, r1));
        r13 = r12 + "_iowait_user_ratio";
        r14 = a(r3, r1);
        goto L5
    }

    private void a(JSONArray r17) {
        if (r17 != null) goto L5;
        return;
    L5:
        this.j = null;
        this.q = null;
        this.r = 0;
        JSONArray r5 = new JSONArray();
        JSONArray r6 = new JSONArray();
        JSONArray r0 = new JSONArray();
        this.l = "unknown";
        this.m = "unknown";
        this.n = "unknown";
        int[] r7 = {0, 0, 0};
        JSONArray r8 = r0;
        String r1 = null;
        int r9 = 0;
        boolean r10 = false;
    L7:
        if (r9 >= r17.length()) goto L108;
        String r11 = r17.optString(r9);
        if (TextUtils.isEmpty(r11) == true) goto L11;
        if (r10 == false) goto L99;
        if (r10 != true) goto L106;
        if (r11.contains(" prio=") == false) goto L96;
        if (r8.length() > 0) goto L56;
    L87:
        String r12 = r11.substring(1, r11.indexOf(34, 1));
        if ("main".equals(r12) == true) goto L90;
        r1 = r12 + "  (" + r11.substring(r11.indexOf(34, 2) + 1) + " )";
    L92:
        if (r8.length() <= 0) goto L94;
        r8 = new JSONArray();
    L94:
        r8.put(r11);
        goto L106
    L90:
        r1 = r12;
        goto L92
    L56:
        if (TextUtils.isEmpty(r1) == true) goto L87;
        if (this.j == null) goto L60;
    L62:
        r5.put(a(r1, r8));
    L117:
        if ("main".equals(r1) == true) goto L68;
        r1 = r1.substring(0, r1.indexOf(40)).trim();     // Catch: Throwable -> L67
    L68:
        String r13 = r1;
        if (a(r13) == true) goto L87;
        int[] r2 = b(r8);     // Catch: Throwable -> L72 IllegalArgumentException -> L73
    L76:
        if (r2 == null) goto L87;
        int r14 = r2[0];
        if (r14 <= r7[0]) goto L81;
        r7[0] = r14;
        this.l = r13;
    L81:
        int r15 = r2[1];
        if (r15 <= r7[1]) goto L84;
        r7[1] = r15;
        this.m = r13;
    L84:
        int r3 = r2[2];
        if (r3 <= r7[2]) goto L87;
        r7[2] = r3;
        this.n = r13;
        goto L87
    L73:
        e = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", e);
    L75:
        r2 = null;
        goto L76
    L60:
        if ("main".equals(r1) == false) goto L62;
        this.j = c(r8);
        goto L117
    L96:
        if (TextUtils.isEmpty(r1) == false) goto L94;
    L105:
        r6.put(r11);
    L106:
        r9 = r9 + 1;
        goto L7
    L99:
        if (r11.startsWith("DALVIK THREADS") == false) goto L101;
    L104:
        r10 = true;
        goto L105
    L101:
        if (r11.startsWith("suspend") == true) goto L104;
        if (r11.startsWith("\"") == false) goto L105;
    L11:
        if (r8.length() <= 0) goto L45;
        if (TextUtils.isEmpty(r1) == true) goto L45;
        if (this.j == null) goto L17;
    L19:
        r5.put(a(r1, r8));
    L119:
        if ("main".equals(r1) == true) goto L25;
        r1 = r1.substring(0, r1.indexOf(40)).trim();     // Catch: Throwable -> L24
    L25:
        String r16 = r1;
        if (a(r16) == true) goto L45;
        int[] r4 = b(r8);     // Catch: Throwable -> L29 IllegalArgumentException -> L30
    L33:
        if (r4 == null) goto L45;
        int r18 = r4[0];
        if (r18 <= r7[0]) goto L38;
        r7[0] = r18;
        this.l = r16;
    L38:
        int r19 = r4[1];
        if (r19 <= r7[1]) goto L41;
        r7[1] = r19;
        this.m = r16;
    L41:
        int r20 = r4[2];
        if (r20 <= r7[2]) goto L45;
        r7[2] = r20;
        this.n = r16;
        goto L45
    L30:
        e = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", e);
    L32:
        r4 = null;
        goto L33
    L17:
        if ("main".equals(r1) == false) goto L19;
        this.j = c(r8);
    L45:
        if (r8.length() <= 0) goto L47;
        r8 = new JSONArray();
    L47:
        r1 = null;
        goto L106
    L108:
        if (r5.length() <= 0) goto L130;
        this.p = r6;
        JSONObject r21 = new JSONObject();     // Catch: JSONException -> L112
        this.q = r21;     // Catch: JSONException -> L112
        r21.put("thread_all_count", r5.length());     // Catch: JSONException -> L112
        this.q.put("thread_stacks", r5);     // Catch: JSONException -> L112
        return;
    L112:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    private boolean a(long r3) {
        if (this.y == false) goto L5;
        this.y = false;
        b(r3);
    L5:
        return false;
    }

    static /* synthetic */ boolean a(b r0) {
        return r0.i;
    }

    private boolean a(String r7) {
        if (this.D != null) goto L14;
        JSONArray r0 = com.apm.insight.runtime.a.c();
        if (r0 == null) goto L12;
        this.D = new LinkedList();
        this.o = r0.optString(0);
        int r3 = 1;
    L8:
        if (r3 >= r0.length()) goto L12;
        this.D.add(Pattern.compile(r0.optString(r3)));     // Catch: Throwable -> L21
    L10:
        r3 = r3 + 1;
    L12:
        if (this.D != null) goto L14;
        LinkedList r1 = new LinkedList();
        this.D = r1;
        r1.add(Pattern.compile("^main$"));
        this.D.add(Pattern.compile("^default_npth_thread$"));
        this.D.add(Pattern.compile("^RenderThread$"));
        this.D.add(Pattern.compile("^Jit thread pool worker thread.*$"));
    L14:
        Iterator<Pattern> r2 = this.D.iterator();
    L16:
        if (r2.hasNext() == false) goto L20;
        if (r2.next().matcher(r7).matches() == false) goto L16;
        return true;
    L20:
        return false;
    }

    private static String b(float r1) {
        return a(r1 / 100.0f);
    }

    private void b(long r14) {
        if (this.A == this.z) goto L43;
        this.s = System.currentTimeMillis();     // Catch: Throwable -> L37
        this.u = g.b().c();     // Catch: Throwable -> L37
        this.t = k.a(100, r14);     // Catch: Throwable -> L37
        this.k = g.b().a(r14).a();     // Catch: Throwable -> L37
        JSONObject r15 = new JSONObject();     // Catch: Throwable -> L37
        this.v = r15;     // Catch: Throwable -> L37
        com.apm.insight.l.a.a(this.d, r15);     // Catch: Throwable -> L37
        this.w = g();     // Catch: Throwable -> L37
        if (Npth.hasCrash() == true) goto L7;
        boolean r16 = true;
    L8:
        this.i = r16;     // Catch: Throwable -> L37
        goto L39
    L7:
        r16 = false;
    L39:
        this.g = this.s;     // Catch: Throwable -> L18
        String r17 = o.b();     // Catch: Throwable -> L18
        File r18 = new File(new File(o.f(this.d), r17), "trace_" + com.apm.insight.l.a.c(this.d).replace(':', '_') + ".txt");     // Catch: Throwable -> L18
        r18.getParentFile().mkdirs();     // Catch: Throwable -> L18
        com.apm.insight.l.i.a(r18, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);     // Catch: Throwable -> L18
        com.apm.insight.runtime.r.a("anr_trace", r17);     // Catch: Throwable -> L18
        NativeImpl.i(r18.getAbsolutePath());     // Catch: Throwable -> L18
        JSONArray r19 = com.apm.insight.l.i.b(r18.getAbsolutePath());     // Catch: Throwable -> L12 IOException -> L38
        this.p = r19;     // Catch: Throwable -> L12 IOException -> L38
        a(r19);     // Catch: Throwable -> L12 IOException -> L38
    L12:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);     // Catch: Throwable -> L18
    L15:
        if (this.j != null) goto L20;
        this.j = d.a(true);     // Catch: Throwable -> L18
    L20:
        com.apm.insight.l.f.a();
    L32:
        long r110 = this.z;
        this.A = r110;
        this.z = -1;
        if (r110 != (-1)) goto L49;
        this.A = (-1) - 1;
        return;
    L49:
        return;
    L18:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L20
    L43:
        this.g = this.s;     // Catch: Throwable -> L30
        String r111 = o.b();     // Catch: Throwable -> L30
        File r112 = new File(new File(o.f(this.d), r111), "trace" + com.apm.insight.l.a.c(this.d).replace(':', '_') + ".txt");     // Catch: Throwable -> L30
        r112.getParentFile().mkdirs();     // Catch: Throwable -> L30
        com.apm.insight.l.i.a(r112, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);     // Catch: Throwable -> L30
        com.apm.insight.runtime.r.a("anr_trace", r111);     // Catch: Throwable -> L30
        NativeImpl.i(r112.getAbsolutePath());     // Catch: Throwable -> L30
        JSONArray r113 = com.apm.insight.l.i.b(r112.getAbsolutePath());     // Catch: Throwable -> L24 IOException -> L36
        this.p = r113;     // Catch: Throwable -> L24 IOException -> L36
        a(r113);     // Catch: Throwable -> L24 IOException -> L36
    L24:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);     // Catch: Throwable -> L30
    L27:
        if (this.j != null) goto L32;
        this.j = d.a(true);     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L32
    }

    private static void b(String r4, JSONArray r5) {
        Iterator<ICrashCallback> r0 = com.apm.insight.runtime.o.a().e().iterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        ICrashCallback r1 = r0.next();
        if ((r1 instanceof com.apm.insight.b) == true) goto L8;
        r1.onCrash(CrashType.ANR, r4, null);     // Catch: Throwable -> L11
        goto L4
    L8:
        ((com.apm.insight.b) r1).a(CrashType.ANR, r4, null, r5);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L4
    }

    @Nullable
    private int[] b(@NonNull JSONArray r7) {
        int r1 = 0;
    L4:
        if (r1 >= r7.length()) goto L32;
        String r2 = r7.optString(r1);
        if (r2 != null) goto L8;
    L10:
        int r3 = -1;
    L11:
        if (r3 > 0) goto L13;
        r1 = r1 + 1;
        goto L4
    L13:
        if (this.b != null) goto L15;
        this.b = Pattern.compile("[^0-9]+");
    L15:
        String[] r8 = this.b.split(r2.substring(r3));
        if (r8 != null) goto L18;
        return null;
    L18:
        if (r8.length >= 2) goto L27;
        return null;
    L27:
        int r4 = Integer.decode(r8[1]).intValue();     // Catch: Throwable -> L22
        int r9 = Integer.decode(r8[2]).intValue();     // Catch: Throwable -> L22
        return new int[]{r4, r9, r4 + r9};
    L23:
        throw new IllegalArgumentException("Err stack line: " + r2);
    L8:
        if (r2.isEmpty() == true) goto L10;
        r3 = r2.indexOf("utm=");
        goto L11
    L32:
        return null;
    }

    private String c(long r4) {
        long r5 = r4 - com.apm.insight.i.j();
        if (r5 >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L7;
        return "0 - 30s";
    L7:
        if (r5 >= 60000) goto L11;
        return "30s - 1min";
    L11:
        if (r5 >= 120000) goto L15;
        return "1min - 2min";
    L15:
        if (r5 >= 300000) goto L19;
        return "2min - 5min";
    L19:
        if (r5 >= 600000) goto L23;
        return "5min - 10min";
    L23:
        if (r5 >= 1800000) goto L27;
        return "10min - 30min";
    L27:
        if (r5 >= 3600000) goto L30;
        return "30min - 1h";
    L30:
        return "1h - ";
    }

    private JSONObject c(@NonNull JSONArray r5) {
        JSONObject r0 = new JSONObject();
        JSONArray r1 = com.apm.insight.l.l.a(256, TJ.FLAG_FORCESSE3, r5);
        if (r1.length() == r5.length()) goto L13;
        this.r++;
    L13:
        r0.put("thread_number", 1);     // Catch: JSONException -> L11
        StringBuilder r6 = new StringBuilder();     // Catch: JSONException -> L11
        int r2 = 0;
    L7:
        if (r2 >= r1.length()) goto L9;
        r6.append(r1.getString(r2));     // Catch: JSONException -> L11
        r6.append('\n');     // Catch: JSONException -> L11
        r2 = r2 + 1;     // Catch: JSONException -> L11
        goto L7
    L9:
        r0.put("mainStackFromTrace", r6.toString());     // Catch: JSONException -> L11
        return r0;
    L11:
        return null;
    }

    private boolean g() {
        boolean r0 = !com.apm.insight.l.a.a(this.d);
        if (r0 == true) goto L5;
        return r0;
    L5:
        if (com.apm.insight.runtime.a.b.d().e() > 2000) goto L9;
        return false;
    L9:
        return r0;
    }

    private File h() {
        if (this.E != null) goto L6;
        this.E = new File(this.d.getFilesDir(), "has_anr_signal_" + com.apm.insight.l.a.c(this.d).replaceAll(":", "_"));
    L6:
        return this.E;
    }

    private boolean i() {
        return com.apm.insight.runtime.a.i();
    }

    public void a() {
        if (this.e == false) goto L5;
        return;
    L5:
        this.c = new c(this);
        this.g = com.apm.insight.i.j();
        this.e = true;
    }

    boolean a(int r26, int r27) {
        boolean r0 = f.a();
        long r2 = SystemClock.uptimeMillis();
        boolean r4 = a(r2);
        String r5 = d.a(this.d, 1);
        final long r7 = System.currentTimeMillis();
        String r9 = "normal";
        if (TextUtils.isEmpty(r5) == false) goto L6;
        if (r4 == false) goto L6;
        boolean r10 = true;
    L8:
        if (r4 == false) goto L10;
    L13:
        Object r6 = this.x;
        monitor-enter(r6);
        if (r10 == true) goto L17;
        boolean r8 = true;
    L157:
        monitor-exit(r6);     // Catch: Throwable -> L145
        if (this.j == null) goto L27;
        boolean r11 = r8;
        if ((System.currentTimeMillis() - this.g) > 20000) goto L29;
        if (r10 == false) goto L25;
        String r12 = "trace_only";
    L26:
        r9 = r12;
    L32:
        JSONObject r13 = this.j;
        String r14 = this.l;
        String r15 = this.m;
        String r16 = this.n;
        JSONArray r17 = this.p;
        JSONArray r18 = this.u;
        JSONArray r19 = this.t;
        JSONObject r110 = this.v;
        JSONObject r111 = r13;
        JSONObject r20 = this.k;
        boolean r21 = this.w;
        long r22 = this.s;
        boolean r23 = r21;
        if (r10 == true) goto L35;
        this.j = null;
        this.p = null;
        this.t = null;
        this.k = null;
        this.u = null;
        this.l = "unknown";
        this.m = "unknown";
        this.n = "unknown";
        this.r = 0;
    L35:
        JSONArray r24 = r17;
        JSONArray r25 = r18;
        String r28 = r9;
        boolean r29 = r11;
        r7 = r22;
        String r30 = r16;
        String r112 = r15;
        String r113 = r14;
        String r114 = r28;
    L36:
        if (r10 == false) goto L38;
    L59:
        if (r111 != null) goto L74;
        if (r19 == null) goto L153;
        JSONArray r115 = r25;
    L155:
        r111 = d.a(a);     // Catch: Throwable -> L72
    L73:
        JSONArray r3 = r115;
        JSONObject r31 = r111;
        JSONObject r32 = r20;
    L75:
        if (r31 != null) goto L77;
    L144:
        return r29;
    L77:
        if (r31.length() <= 0) goto L144;
        r31.put("pid", Process.myPid());     // Catch: Throwable -> L142
        r31.put("package", this.d.getPackageName());     // Catch: Throwable -> L142
        r31.put("is_remote_process", 0);     // Catch: Throwable -> L142
        r31.put("is_new_stack", 10);     // Catch: Throwable -> L142
        com.apm.insight.entity.a r1 = new com.apm.insight.entity.a(new JSONObject());     // Catch: Throwable -> L142
        String r210 = r30;
        r1.a(RemoteMessageConst.DATA, r31.toString());     // Catch: Throwable -> L142
        JSONObject r211 = r31;
        boolean r33 = true;
        r1.a("is_anr", 1);     // Catch: Throwable -> L142
        r1.a("anrType", r114);     // Catch: Throwable -> L142
        r1.a("history_message", r3);     // Catch: Throwable -> L142
        r1.a("current_message", r32);     // Catch: Throwable -> L142
        r1.a("pending_messages", r19);     // Catch: Throwable -> L142
        r1.a("anr_time", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L142
        r1.a("crash_time", Long.valueOf(r7));     // Catch: Throwable -> L142
        com.apm.insight.c.b.b();     // Catch: Throwable -> L142
        r1.c(r110);     // Catch: Throwable -> L142
        if (r10 == false) goto L82;
        String r34 = "Resons for no ANR_INFO:\n1. User click close button too quickly as soon as the ANR dialog appear.\n2. User close the app since can not stand the carton.\n3. Some OS force stop the process group without any hint dialog.\n\nThe ANR will be upload by the follow ways only:\n1. Receive the ANR signal(SIGQUIT).\n2. The app is forground or was forground last 2s.\n3. Happens in main process.\n4. Process was killed exactly.";
    L83:
        r1.a("anr_info", r34);     // Catch: Throwable -> L142
        if (r24 == null) goto L87;
        r1.a("dump_trace", r24);     // Catch: Throwable -> L142
    L87:
        if (r10 == true) goto L93;
        JSONObject r35 = this.q;     // Catch: Throwable -> L142
        if (r35 != null) goto L91;
    L92:
        JSONObject r36 = v.b(null);     // Catch: Throwable -> L142
    L94:
        r1.a("all_thread_stacks", r36);     // Catch: Throwable -> L142
        com.apm.insight.runtime.a.f r37 = com.apm.insight.runtime.a.f.a();     // Catch: Throwable -> L142
        CrashType r38 = CrashType.ANR;     // Catch: Throwable -> L142
        com.apm.insight.entity.a r39 = r37.a(r38, r1);     // Catch: Throwable -> L142
        r39.a("is_background", Boolean.valueOf(r23));     // Catch: Throwable -> L142
        r39.a("logcat", com.apm.insight.runtime.k.b(com.apm.insight.i.f()));     // Catch: Throwable -> L142
        r39.a("has_dump", "true");     // Catch: Throwable -> L142
        r39.a("crash_uuid", com.apm.insight.i.a(r7, r38, false, false));     // Catch: Throwable -> L142
        r39.a("jiffy", Long.valueOf(q.a.a()));     // Catch: Throwable -> L142
        JSONObject r40 = r39.h().optJSONObject("filters");     // Catch: Throwable -> L142
        com.apm.insight.entity.d.b(r39.h());     // Catch: Throwable -> L142
        if (r40 == null) goto L168;
        JSONObject r41 = r40;
    L100:
        r41.put("anrType", r114);     // Catch: Throwable -> L126
        r41.put("max_utm_thread", r113);     // Catch: Throwable -> L126
        r41.put("max_stm_thread", r112);     // Catch: Throwable -> L126
        r41.put("max_utm_stm_thread", r210);     // Catch: Throwable -> L126
        r41.put("max_utm_thread_version", this.o);     // Catch: Throwable -> L126
        r41.put("crash_length", c(r7));     // Catch: Throwable -> L126
        r41.put("disable_looper_monitor", String.valueOf(com.apm.insight.runtime.a.d()));     // Catch: Throwable -> L126
        r41.put("npth_force_apm_crash", String.valueOf(com.apm.insight.c.b.b()));     // Catch: Throwable -> L126
        r41.put(HianalyticsBaseData.SDK_VERSION, "1.3.8.nourl-alpha.19");     // Catch: Throwable -> L126
        r41.put("has_logcat", String.valueOf(r39.a()));     // Catch: Throwable -> L126
        r41.put("memory_leak", String.valueOf(r39.f()));     // Catch: Throwable -> L126
        r41.put("fd_leak", String.valueOf(r39.d()));     // Catch: Throwable -> L126
        r41.put("threads_leak", String.valueOf(r39.e()));     // Catch: Throwable -> L126
        r41.put("is_64_devices", String.valueOf(Header.a()));     // Catch: Throwable -> L126
        r41.put("is_64_runtime", String.valueOf(NativeImpl.e()));     // Catch: Throwable -> L126
        r41.put("is_x86_devices", String.valueOf(Header.b()));     // Catch: Throwable -> L126
        r41.put("has_meminfo_file", String.valueOf(r39.g()));     // Catch: Throwable -> L126
        if (com.apm.insight.nativecrash.c.m() == false) goto L103;
        String r42 = "true";
    L104:
        r41.put("is_root", r42);     // Catch: Throwable -> L126
        if (this.y == false) goto L108;
        r33 = false;
    L108:
        r41.put("anr_normal_trace", String.valueOf(r33));     // Catch: Throwable -> L126
        r41.put("anr_no_run", String.valueOf(r0));     // Catch: Throwable -> L126
        if (Npth.hasCrash() == false) goto L111;
        String r43 = "true";
    L112:
        r41.put("crash_after_crash", r43);     // Catch: Throwable -> L126
        r41.put("from_file", String.valueOf(d.a()));     // Catch: Throwable -> L126
        r41.put("has_dump", "true");     // Catch: Throwable -> L126
        r41.put("from_kill", String.valueOf(r10));     // Catch: Throwable -> L126
        r41.put("last_resume_activity", com.apm.insight.runtime.a.b.d().h());     // Catch: Throwable -> L126
        int r44 = this.r;     // Catch: Throwable -> L126
        if (r44 <= 0) goto L115;
        r41.put("may_have_stack_overflow", String.valueOf(r44));     // Catch: Throwable -> L126
    L115:
        if (r10 == true) goto L123;
        a(r5, r41);     // Catch: Throwable -> L119
    L128:
        if (r10 == false) goto L130;
        String r45 = com.apm.insight.k.e.c();     // Catch: Throwable -> L142
        File r46 = new File(o.a(this.d), com.apm.insight.i.a(r7, CrashType.ANR, false, false));     // Catch: Throwable -> L142
        this.h = r46;     // Catch: Throwable -> L142
        com.apm.insight.l.i.a(r46, r46.getName(), r45, r39.h(), com.apm.insight.k.e.b());     // Catch: Throwable -> L142
        goto L144
    L130:
        File r47 = this.h;     // Catch: Throwable -> L142
        if (r47 == null) goto L133;
        com.apm.insight.l.i.a(r47);     // Catch: Throwable -> L142
        this.h = null;     // Catch: Throwable -> L142
    L133:
        com.apm.insight.a.a.a().a(CrashType.ANR, r7, com.apm.insight.i.e());     // Catch: Throwable -> L142
        if (com.apm.insight.l.f.f().length() <= 1024) goto L166;
        r39.a("has_system_traces", "true");     // Catch: Throwable -> L148
    L166:
        JSONArray r48 = com.apm.insight.nativecrash.d.a(o.e(com.apm.insight.i.f()), o.f(com.apm.insight.i.f()));     // Catch: Throwable -> L149
        r41.put("leak_threads_count", String.valueOf(r48.length()));     // Catch: Throwable -> L149
        if (r48.length() <= 0) goto L140;
        com.apm.insight.l.i.a(o.g(com.apm.insight.i.f()), r48, false);     // Catch: Throwable -> L149
    L140:
        String r49 = r211.optString("mainStackFromTrace");     // Catch: Throwable -> L142
        JSONArray r50 = com.apm.insight.entity.b.a(r49);     // Catch: Throwable -> L142
        com.apm.insight.entity.b.a(r39.h(), r50, new AnonymousClass2(this, r7));     // Catch: Throwable -> L142
        b(r49, r50);     // Catch: Throwable -> L142
        goto L144
    L119:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);     // Catch: Throwable -> L126
    L126:
        r40 = r41;
    L127:
        r41 = r40;
        goto L128
    L123:
        if (i() == true) goto L128;
        r41.put("aid", String.valueOf(r39.i().f().opt("aid")));     // Catch: Throwable -> L126
        r39.i().f().put("aid", 2010);     // Catch: Throwable -> L126
        goto L128
    L111:
        r43 = "false";
        goto L112
    L103:
        r42 = "false";
        goto L104
    L168:
        r41 = new JSONObject();     // Catch: Throwable -> L98
        r39.a("filters", r41);     // Catch: Throwable -> L126
        goto L100
    L91:
        if (r35.length() == 0) goto L92;
    L93:
        r36 = this.q;     // Catch: Throwable -> L142
        goto L94
    L82:
        r34 = r5;
    L142:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L144
    L153:
        r115 = g.b().c();     // Catch: Throwable -> L68
        JSONObject r116 = r110;
        r19 = k.a(100, r2);     // Catch: Throwable -> L67
        r20 = g.b().a(r2).a();     // Catch: Throwable -> L67
        JSONObject r51 = new JSONObject();     // Catch: Throwable -> L67
        com.apm.insight.l.a.a(this.d, r51);     // Catch: Throwable -> L66
        r110 = r51;
    L66:
        r110 = r51;
    L67:
        r110 = r116;
    L68:
        r115 = r25;
        goto L73
    L74:
        r31 = r111;
        r32 = r20;
        r3 = r25;
        goto L75
    L38:
        if (TextUtils.isEmpty(r5) == false) goto L59;
        if (this.j == null) goto L49;
        if ((System.currentTimeMillis() - this.g) <= 20000) goto L49;
        this.j = null;
        this.p = null;
        this.t = null;
        this.k = null;
        this.u = null;
        this.l = "unknown";
        this.m = "unknown";
        this.n = "unknown";
        this.r = 0;
        File r52 = this.h;
        if (r52 == null) goto L46;
        com.apm.insight.l.i.a(r52);
    L46:
        this.h = null;
        return false;
    L49:
        if (this.j != null) goto L51;
        return false;
    L51:
        if ((System.currentTimeMillis() - this.g) > 2000) goto L53;
        return false;
    L53:
        if (NativeImpl.g() == false) goto L170;
        com.apm.insight.l.i.a(h());
        return false;
    L170:
        return false;
    L25:
        r12 = "trace_last";
    L29:
        if (this.y == false) goto L31;
        this.y = false;
        r9 = "trace_after";
    L31:
        b(r2);
        goto L32
    L27:
        r11 = r8;
    L145:
        th = move-exception;
        throw th;
    L17:
        r8 = false;
        goto L157
    L10:
        if (TextUtils.isEmpty(r5) == false) goto L13;
        r30 = "unknown";
        r24 = null;
        r110 = null;
        r19 = null;
        r111 = null;
        r20 = null;
        r25 = null;
        r23 = false;
        r112 = "unknown";
        r113 = "unknown";
        r114 = "normal";
        r29 = false;
    L6:
        r10 = false;
        goto L8
    }

    public void b() {
        if (this.e == true) goto L5;
        return;
    L5:
        this.e = false;
        c r0 = this.c;
        if (r0 == null) goto L8;
        r0.b();
    L8:
        this.c = null;
    }

    public void c() {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public void d() {
        if (f == false) goto L5;
        return;
    L5:
        Object r0 = this.x;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L8:
        if (f == false) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L14
        this.B.run();
    }

    public void e() {
        if (NativeImpl.g() == true) goto L10;
    L8:
        this.z = SystemClock.uptimeMillis();
        this.y = true;
        return;
    L10:
        com.apm.insight.l.i.a(h(), String.valueOf(this.C + 1), false);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L8
    }

    public void f() {
        File r0 = h();
        int r2 = Integer.decode(com.apm.insight.l.i.c(r0.getAbsolutePath())).intValue();     // Catch: Throwable -> L8 IOException -> L9
        this.C = r2;     // Catch: Throwable -> L8 IOException -> L9
        if (r2 < 2) goto L6;
        NativeImpl.a(false);     // Catch: Throwable -> L8 IOException -> L9
    L11:
        return;
    L6:
        NativeImpl.a(true);     // Catch: Throwable -> L8 IOException -> L9
    L9:
        NativeImpl.a(true);
        return;
    L8:
        com.apm.insight.l.i.a(r0);
    }
}
