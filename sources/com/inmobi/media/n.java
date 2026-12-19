package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.ads.exceptions.VastException;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    @NotNull
    public static final n a = null;
    public static final String b = null;

    static {
        a = new n();
        b = e.class.getSimpleName();
    }

    public n() {
    }

    @JvmStatic
    @Nullable
    public static final e a(@NotNull e r21, @NotNull AdConfig r22, @Nullable l5 r23) throws JSONException, VastException {
        String r3 = "pages.getJSONObject(i)\n …Model.KEY_ROOT_CONTAINER)";
        Intrinsics.checkNotNullParameter(r21, "ad");
        Intrinsics.checkNotNullParameter(r22, "adConfig");
        if (Intrinsics.c("inmobiJson", r21.u()) == true) goto L5;
        return r21;
    L5:
        JSONObject r6 = new JSONObject(r21.x());
        JSONObject r0 = r6.getJSONObject("rootContainer");
        n r8 = a;
        Intrinsics.checkNotNullExpressionValue(r0, "root");
        String r1 = r8.c(r0, r23);
        int r9 = r1.length() - 1;
        int r11 = 0;
        boolean r12 = false;
    L7:
        if (r11 > r9) goto L23;
        if (r12 == true) goto L10;
        int r14 = r11;
    L12:
        if (Intrinsics.h(r1.charAt(r14), 32) > 0) goto L14;
        boolean r15 = true;
    L15:
        if (r12 == false) goto L16;
        if (r15 == false) goto L23;
        r9 = r9 - 1;
        goto L7
    L16:
        if (r15 == false) goto L17;
        r11 = r11 + 1;
        goto L7
    L17:
        r12 = true;
        goto L7
    L14:
        r15 = false;
        goto L15
    L10:
        r14 = r9;
    L23:
        if (r1.subSequence(r11, r9 + 1).toString().length() != 0) goto L25;
        boolean r10 = true;
    L27:
        if (r10 == false) goto L32;
        if (r23 == null) goto L31;
        String r2 = b;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r23.b(r2, "Missing VAST video XML in the ad markup");
    L31:
        return r21;
    L32:
        ue r13 = new re(r22.getVastVideo(), r23).a(r1);
        JSONArray r16 = r21.k();
        if (r13.m == 0) goto L39;
        if (r23 == null) goto L38;
        String r4 = b;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r23.b(r4, "Processing VAST XML to build a video descriptor failed");
    L38:
        throw new VastException(r13.m);
    L39:
        String r5 = r13.a();
        if (r5 != null) goto L42;
    L45:
        boolean r17 = true;
    L46:
        if (r17 == false) goto L52;
        if (r23 == null) goto L51;
        String r7 = b;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r23.b(r7, "No Media URL to download.Returning..");
    L51:
        throw new VastException(401);
    L52:
        if (r16 == null) goto L54;
        a.a(r16, r5, (byte) 0);
    L54:
        n r18 = a;
        AdConfig.VastVideoConfig r19 = r22.getVastVideo();
        ArrayList r110 = new ArrayList();
        JSONArray r111 = r6.getJSONArray("pages");     // Catch: JSONException -> L110
        int r112 = r111.length();     // Catch: JSONException -> L110
        if (r112 <= 0) goto L109;
        int r20 = 0;
    L58:
        int r24 = r20 + 1;
        ue r113 = r13;
    L107:
        e = e;
        r3 = r3;
    L112:
        if (r23 == null) goto L115;
        String r25 = b;
        Intrinsics.checkNotNullExpressionValue(r25, "TAG");
        r23.a(r25, "JSONException in getPagesVideo", e);
    L115:
        if (r23 == null) goto L118;
        String r26 = b;
        Intrinsics.checkNotNullExpressionValue(r26, "TAG");
        r23.c(r26, Intrinsics.o("Media size for pages ", Integer.valueOf(r110.size())));
    L118:
        Iterator r27 = r110.iterator();
    L120:
        if (r27.hasNext() == false) goto L124;
        String r28 = (String) r27.next();
        if (r16 == null) goto L120;
        a.a(r16, r28, (byte) 0);
        goto L120
    L124:
        n r29 = a;
        ArrayList r30 = new ArrayList();
        JSONArray r31 = r6.getJSONArray("pages");     // Catch: JSONException -> L141
        int r32 = r31.length();     // Catch: JSONException -> L141
        if (r32 <= 0) goto L140;
        int r33 = 0;
    L128:
        int r114 = r33 + 1;     // Catch: JSONException -> L141
        if (r31.getJSONObject(r33).isNull("rootContainer") == true) goto L136;
        JSONObject r34 = r31.getJSONObject(r33).getJSONObject("rootContainer");     // Catch: JSONException -> L141
        String r115 = r3;
        Intrinsics.checkNotNullExpressionValue(r34, r115);     // Catch: JSONException -> L134
        r30.addAll(r29.b(r34, r23));     // Catch: JSONException -> L134
    L137:
        if (r114 >= r32) goto L146;
        r33 = r114;
        r3 = r115;
    L146:
        Iterator r35 = r30.iterator();
    L148:
        if (r35.hasNext() == false) goto L152;
        String r36 = (String) r35.next();
        if (r16 == null) goto L148;
        a.a(r16, r36, (byte) 2);
        goto L148
    L152:
        n r37 = a;
        ArrayList r38 = new ArrayList();
        JSONArray r39 = r6.getJSONArray("pages");     // Catch: JSONException -> L162
        int r40 = r39.length();     // Catch: JSONException -> L162
        if (r40 <= 0) goto L166;
        int r116 = 0;
    L156:
        int r41 = r116 + 1;     // Catch: JSONException -> L162
        if (r39.getJSONObject(r116).isNull("rootContainer") == true) goto L159;
        JSONObject r42 = r39.getJSONObject(r116).getJSONObject("rootContainer");     // Catch: JSONException -> L162
        Intrinsics.checkNotNullExpressionValue(r42, r115);     // Catch: JSONException -> L162
        r38.addAll(r37.a(r42, r23));     // Catch: JSONException -> L162
    L159:
        if (r41 >= r40) goto L166;
        r116 = r41;
    L166:
        Iterator r43 = r38.iterator();
    L168:
        if (r43.hasNext() == false) goto L172;
        String r44 = (String) r43.next();
        if (r16 == null) goto L168;
        a.a(r16, r44, (byte) 1);
        goto L168
    L172:
        String r45 = r113.a();
        ue r46 = r113;
        String r47 = r46.h;
        if (r45 == null) goto L176;
        if (r47 == null) goto L176;
        return new r9(r21, r16, r45, r47, r46.l, r46.i, r46.j);
    L176:
        return null;
    L162:
        e = move-exception;
        if (r23 == null) goto L166;
        String r48 = b;
        Intrinsics.checkNotNullExpressionValue(r48, "TAG");
        r23.a(r48, "JSONException in getPagesGif", e);
    L134:
        e = e;
    L143:
        if (r23 == null) goto L146;
        String r49 = b;
        Intrinsics.checkNotNullExpressionValue(r49, "TAG");
        r23.a(r49, "JSONException in getPagesImage", e);
        goto L146
    L136:
        r115 = r3;
        goto L137
    L140:
        r115 = r3;
    L141:
        e = e;
        r115 = r3;
        goto L143
    L60:
        if (r111.getJSONObject(r20).isNull("rootContainer") == true) goto L103;
        JSONObject r50 = r111.getJSONObject(r20).getJSONObject("rootContainer");     // Catch: JSONException -> L107
        Intrinsics.checkNotNullExpressionValue(r50, "pages.getJSONObject(i).g…Model.KEY_ROOT_CONTAINER)");     // Catch: JSONException -> L107
        String r51 = r18.c(r50, r23);     // Catch: JSONException -> L107
        int r52 = r51.length() - 1;     // Catch: JSONException -> L107
        n r117 = r18;
        int r53 = 0;
        boolean r118 = false;
    L62:
        if (r53 > r52) goto L81;
        r111 = r111;
        if (r118 == true) goto L66;
        int r119 = r53;
    L67:
        r3 = r3;
        if (Intrinsics.h(r51.charAt(r119), 32) > 0) goto L72;
        boolean r120 = true;
    L73:
        if (r118 == true) goto L77;
        if (r120 == false) goto L75;
        r53 = r53 + 1;     // Catch: JSONException -> L101
        goto L62
    L75:
        r118 = true;
        goto L62
    L77:
        if (r120 == false) goto L83;
        r52 = r52 - 1;     // Catch: JSONException -> L101
    L83:
        if (r51.subSequence(r53, r52 + 1).toString().length() != 0) goto L85;
        boolean r54 = true;
    L86:
        if (r54 == false) goto L90;
        if (r23 == null) goto L104;
        String r55 = b;     // Catch: JSONException -> L101
        Intrinsics.checkNotNullExpressionValue(r55, "TAG");     // Catch: JSONException -> L101
        r23.b(r55, "Missing VAST video XML in the ad markup");     // Catch: JSONException -> L101
    L104:
        if (r24 >= r112) goto L115;
        r111 = r111;
        r20 = r24;
        r13 = r113;
        r18 = r117;
        r3 = r3;
        goto L58
    L90:
        ue r56 = new re(r19, r23).a(r51);     // Catch: JSONException -> L101
        if (r56.m == 0) goto L95;
        if (r23 == null) goto L104;
        String r57 = b;     // Catch: JSONException -> L101
        Intrinsics.checkNotNullExpressionValue(r57, "TAG");     // Catch: JSONException -> L101
        r23.b(r57, "No video present of error for video descriptor in pages array");     // Catch: JSONException -> L101
        goto L104
    L95:
        String r58 = r56.a();     // Catch: JSONException -> L101
        if (r58 == null) goto L104;
        if ((!r110.isEmpty()) == false) goto L104;
        r110.add(r58);     // Catch: JSONException -> L101
        goto L104
    L85:
        r54 = false;
        goto L86
    L72:
        r120 = false;
    L101:
        e = e;
        goto L112
    L66:
        r119 = r52;
        goto L67
    L81:
        r3 = r3;
        r111 = r111;
        goto L83
    L103:
        r117 = r18;
        r3 = r3;
        r111 = r111;
        goto L104
    L109:
        r3 = "pages.getJSONObject(i)\n …Model.KEY_ROOT_CONTAINER)";
        r113 = r13;
    L110:
        e = e;
        r3 = "pages.getJSONObject(i)\n …Model.KEY_ROOT_CONTAINER)";
        r113 = r13;
        goto L112
    L42:
        if (r5.length() == 0) goto L45;
        r17 = false;
        goto L46
    L25:
        r10 = false;
        goto L27
    }

    public final List<String> a(JSONObject r6, l5 r7) {
        ArrayList r0 = new ArrayList();
        JSONArray r1 = r6.getJSONArray("assetValue");     // Catch: JSONException -> L17
        Intrinsics.checkNotNullExpressionValue(r1, "values");     // Catch: JSONException -> L17
        if (r2.a(r1) == false) goto L6;
        return r0;
    L6:
        String r8 = r6.getString("assetType");     // Catch: JSONException -> L17
        int r4 = 0;
        if (kotlin.text.h.z("gif", r8, true) == false) goto L10;
        String r9 = r1.getString(0);     // Catch: JSONException -> L17
        Intrinsics.checkNotNullExpressionValue(r9, "values.getString(0)");     // Catch: JSONException -> L17
        r0.add(r9);     // Catch: JSONException -> L17
    L22:
    L21:
        return r0;
    L10:
        if (kotlin.text.h.z("container", r8, true) == false) goto L22;
        int r10 = r1.length();     // Catch: JSONException -> L17
        if (r10 <= 0) goto L22;
    L13:
        int r2 = r4 + 1;     // Catch: JSONException -> L17
        JSONObject r3 = r1.getJSONObject(r4);     // Catch: JSONException -> L17
        Intrinsics.checkNotNullExpressionValue(r3, "value");     // Catch: JSONException -> L17
        r0.addAll(a(r3, r7));     // Catch: JSONException -> L17
        if (r2 >= r10) goto L22;
        r4 = r2;
    L17:
        e = move-exception;
        if (r7 == null) goto L21;
        String r5 = b;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r7.b(r5, "Error getting getGifAssetUrls (" + e.getMessage() + ')');
        goto L21
    }

    public final void a(@NotNull e r6, @NotNull JSONObject r7, @Nullable String r8, long r9, @Nullable l5 r11) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(r6, "ad");
        Intrinsics.checkNotNullParameter(r7, "adJson");
        r6.a();
        long r10 = r7.optLong("expiry", TimeUnit.MILLISECONDS.toSeconds(r9));
        if (r10 > 0) goto L5;
        long r12 = -1;
    L6:
        r6.a(r7, r8, r12);
        if (Intrinsics.c("inmobiJson", r6.u()) == false) goto L33;
        JSONObject r13 = r7.getJSONObject("pubContent");     // Catch: Exception -> L27
        if (r11 == null) goto L13;
        String r14 = b;     // Catch: Exception -> L27
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");     // Catch: Exception -> L27
        String r15 = r13.toString();     // Catch: Exception -> L27
        Intrinsics.checkNotNullExpressionValue(r15, "adMarkup.toString()");     // Catch: Exception -> L27
        r11.c(r14, r15);     // Catch: Exception -> L27
    L13:
        if (r13.isNull("rootContainer") == false) goto L17;
        if (r11 == null) goto L34;
        String r16 = b;     // Catch: Exception -> L27
        Intrinsics.checkNotNullExpressionValue(r16, "TAG");     // Catch: Exception -> L27
        r11.b(r16, "Missing key (rootContainer) in the ad markup");     // Catch: Exception -> L27
        return;
    L34:
        return;
    L17:
        JSONObject r17 = r13.getJSONObject("rootContainer");     // Catch: Exception -> L27
        JSONArray r18 = new JSONArray();     // Catch: Exception -> L27
        Intrinsics.checkNotNullExpressionValue(r17, "root");     // Catch: Exception -> L27
        Iterator r19 = ((ArrayList) b(r17, r11)).iterator();     // Catch: Exception -> L27
    L19:
        if (r19.hasNext() == false) goto L21;
        String r110 = (String) r19.next();     // Catch: Exception -> L27
        a.a(r18, r110, (byte) 2);     // Catch: Exception -> L27
        goto L19
    L21:
        Iterator r20 = ((ArrayList) a(r17, r11)).iterator();     // Catch: Exception -> L27
    L23:
        if (r20.hasNext() == false) goto L25;
        String r111 = (String) r20.next();     // Catch: Exception -> L27
        a.a(r18, r111, (byte) 1);     // Catch: Exception -> L27
        goto L23
    L25:
        boolean r21 = d(r17, r11);     // Catch: Exception -> L27
        r6.a(r18);     // Catch: Exception -> L27
        r6.a(r21);     // Catch: Exception -> L27
        return;
    L27:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue(b, "TAG");
        Intrinsics.o("Error parsing ad markup; ", e.getMessage());
        w5.a.a(new g2(e));
        return;
    L33:
        return;
    L5:
        r12 = TimeUnit.SECONDS.toMillis(r10);
        goto L6
    }

    public final void a(JSONArray r3, String r4, byte r5) throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("type", r5);
        r0.put(RemoteMessageConst.Notification.URL, r4);
        r3.put(r0);
    }

    public final List<String> b(JSONObject r8, l5 r9) {
        ArrayList r1 = new ArrayList();
        JSONArray r2 = r8.getJSONArray("assetValue");     // Catch: JSONException -> L21
        Intrinsics.checkNotNullExpressionValue(r2, "values");     // Catch: JSONException -> L21
        if (r2.a(r2) == false) goto L6;
        return r1;
    L6:
        String r3 = r8.getString("assetType");     // Catch: JSONException -> L21
        int r6 = 0;
        if (kotlin.text.h.z("image", r3, true) == false) goto L14;
        if (r8.isNull("preload") == false) goto L11;
    L26:
    L25:
        return r1;
    L11:
        if (r8.getBoolean("preload") == false) goto L26;
        String r10 = r2.getString(0);     // Catch: JSONException -> L21
        Intrinsics.checkNotNullExpressionValue(r10, "values.getString(0)");     // Catch: JSONException -> L21
        r1.add(r10);     // Catch: JSONException -> L21
        goto L26
    L14:
        if (kotlin.text.h.z("container", r3, true) == false) goto L26;
        int r11 = r2.length();     // Catch: JSONException -> L21
        if (r11 <= 0) goto L26;
    L17:
        int r0 = r6 + 1;     // Catch: JSONException -> L21
        JSONObject r4 = r2.getJSONObject(r6);     // Catch: JSONException -> L21
        Intrinsics.checkNotNullExpressionValue(r4, "value");     // Catch: JSONException -> L21
        r1.addAll(b(r4, r9));     // Catch: JSONException -> L21
        if (r0 >= r11) goto L26;
        r6 = r0;
    L21:
        e = move-exception;
        if (r9 == null) goto L25;
        String r5 = b;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r9.b(r5, "Error getting getImageAssetUrls (" + e.getMessage() + ')');
        goto L25
    }

    public final String c(JSONObject r12, l5 r13) {
        JSONArray r1 = r12.getJSONArray("assetValue");     // Catch: JSONException -> L44
        Intrinsics.checkNotNullExpressionValue(r1, "values");     // Catch: JSONException -> L44
        if (r2.a(r1) == false) goto L6;
        return "";
    L6:
        String r14 = r12.getString("assetType");     // Catch: JSONException -> L44
        if (kotlin.text.h.z("video", r14, true) == false) goto L10;
        String r15 = r1.getString(0);     // Catch: JSONException -> L44
    L41:
        String r2 = r15;
    L42:
        Intrinsics.checkNotNullExpressionValue(r2, "{\n            val values…}\n            }\n        }");     // Catch: JSONException -> L44
        return r2;
    L10:
        if (kotlin.text.h.z("container", r14, true) == false) goto L40;
        int r16 = r1.length();     // Catch: JSONException -> L44
        if (r16 <= 0) goto L39;
        int r3 = 0;
    L14:
        int r5 = r3 + 1;     // Catch: JSONException -> L44
        JSONObject r4 = r1.getJSONObject(r3);     // Catch: JSONException -> L44
        Intrinsics.checkNotNullExpressionValue(r4, "value");     // Catch: JSONException -> L44
        r2 = c(r4, r13);     // Catch: JSONException -> L44
        int r6 = r2.length() - 1;     // Catch: JSONException -> L44
        int r7 = 0;
        boolean r8 = false;
    L15:
        if (r7 > r6) goto L31;
        if (r8 == true) goto L18;
        int r9 = r7;
    L20:
        if (Intrinsics.h(r2.charAt(r9), 32) > 0) goto L22;
        boolean r10 = true;
    L23:
        if (r8 == false) goto L24;
        if (r10 == false) goto L31;
        r6 = r6 - 1;     // Catch: JSONException -> L44
        goto L15
    L24:
        if (r10 == false) goto L25;
        r7 = r7 + 1;     // Catch: JSONException -> L44
        goto L15
    L25:
        r8 = true;
        goto L15
    L22:
        r10 = false;
        goto L23
    L18:
        r9 = r6;
    L31:
        if (r2.subSequence(r7, r6 + 1).toString().length() <= 0) goto L33;
        boolean r11 = true;
    L34:
        if (r11 == true) goto L42;
        if (r5 >= r16) goto L42;
        r3 = r5;
        goto L14
    L33:
        r11 = false;
        goto L34
    L39:
        r2 = "";
        goto L42
    L40:
        r15 = "";
    L44:
        e = move-exception;
        if (r13 == null) goto L48;
        String r17 = b;
        Intrinsics.checkNotNullExpressionValue(r17, "TAG");
        r13.b(r17, "Error getting VAST video XML (" + e.getMessage() + ')');
    L48:
        w5.a.a(new g2(e));
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008a -> B:31:0x008b). Please report as a decompilation issue!!! */
    public final boolean d(JSONObject r7, l5 r8) {
        boolean r1 = true;
        JSONArray r3 = r7.getJSONArray("assetValue");     // Catch: JSONException -> L24
        Intrinsics.checkNotNullExpressionValue(r3, "values");     // Catch: JSONException -> L24
        if (r2.a(r3) == false) goto L6;
        return false;
    L6:
        String r4 = r7.getString("assetType");     // Catch: JSONException -> L24
        if (kotlin.text.h.z("webview", r4, true) == false) goto L13;
        ?? r9 = r8;
        if (r7.isNull("preload") == true) goto L29;
        r9 = r8;
        if (r7.getBoolean("preload") == false) goto L29;
        r8 = r8;
    L31:
        return r1;
    L29:
        r1 = false;
        r8 = r9;
        goto L31
    L13:
        r9 = r8;
        if (kotlin.text.h.z("container", r4, true) == false) goto L29;
        int r10 = r3.length();     // Catch: JSONException -> L24
        r9 = r8;
        if (r10 <= 0) goto L29;
        int r0 = 0;
    L18:
        int r2 = r0 + 1;     // Catch: JSONException -> L24
        JSONObject r5 = r3.getJSONObject(r0);     // Catch: JSONException -> L24
        Intrinsics.checkNotNullExpressionValue(r5, "value");     // Catch: JSONException -> L24
        boolean r6 = d(r5, r8);     // Catch: JSONException -> L24
        if (r6 == true) goto L22;
        if (r2 >= r10) goto L22;
        r0 = r2;
    L22:
        r1 = r6;
        r8 = r8;
    L24:
        e = move-exception;
        if (r8 == 0) goto L28;
        String r11 = b;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        r8.b(r11, "Error getting preload webview flag (" + e.getMessage() + ')');
    L28:
        w5 r12 = w5.a;
        r12.a(new g2(e));
        r9 = r12;
        goto L29
    }
}
