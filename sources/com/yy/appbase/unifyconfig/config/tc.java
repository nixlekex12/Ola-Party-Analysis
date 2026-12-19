package com.yy.appbase.unifyconfig.config;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.VersionUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class tc extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a l = null;
    private long a;
    private long b;

    @Nullable
    private List<ba> c;

    @Nullable
    private String d;

    @Nullable
    private String e;

    @Nullable
    private List<String> f;

    @NotNull
    private final SimpleDateFormat g;

    @Nullable
    private String h;

    @Nullable
    private String i;

    @Nullable
    private String j;

    @Nullable
    private String k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public tc() {
        this.g = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    }

    @Nullable
    public final String a() {
        return this.k;
    }

    @Nullable
    public final List<ba> b() {
        return this.c;
    }

    public final boolean c() {
        long r0 = com.yy.base.utils.s1.k();
        com.yy.base.logger.m.l("UserGuideConfig", "isTimeValid currServerTime: " + r0, new Object[0]);
        if (r0 != 0) goto L9;
        long r1 = System.currentTimeMillis();
        com.yy.base.logger.m.l("UserGuideConfig", "isTimeValid currentLocalTime: " + r1, new Object[0]);
        long r4 = this.a;
        if (r1 <= this.b) goto L7;
        return false;
    L7:
        if (r4 > r1) goto L16;
    L13:
        return true;
    L16:
        return false;
    L9:
        long r5 = this.a;
        if (r0 <= this.b) goto L12;
        return false;
    L12:
        if (r5 <= r0) goto L13;
        return false;
    }

    public final boolean d() {
        int r2 = VersionUtils.a.h();     // Catch: Exception -> L43
        com.yy.base.logger.m.l("UserGuideConfig", "isVersionValid current: " + r2, new Object[0]);     // Catch: Exception -> L43
        List<String> r3 = this.f;     // Catch: Exception -> L43
        Integer r5 = null;
        if (r3 == null) goto L16;
        Iterator<T> r4 = r3.iterator();     // Catch: Exception -> L43
    L7:
        if (r4.hasNext() == false) goto L14;
        Object r6 = r4.next();     // Catch: Exception -> L43
        if (r2 != VersionUtils.a.j((String) r6).g()) goto L11;
        boolean r7 = true;
    L12:
        if (r7 == false) goto L7;
    L15:
        String r8 = (String) r6;     // Catch: Exception -> L43
    L17:
        if (r8 == null) goto L20;
        return false;
    L20:
        if (CommonExtensionsKt.k(this.d) == false) goto L22;
        Integer r9 = null;
    L24:
        if (CommonExtensionsKt.k(this.e) == true) goto L27;
        VersionUtils.a r10 = VersionUtils.a;     // Catch: Exception -> L43
        String r11 = this.e;     // Catch: Exception -> L43
        Intrinsics.e(r11);     // Catch: Exception -> L43
        r5 = Integer.valueOf(r10.j(r11).g());     // Catch: Exception -> L43
    L27:
        if (r9 != null) goto L29;
    L32:
        boolean r12 = true;
    L33:
        if (r5 == null) goto L38;
        if (r2 <= r5.intValue()) goto L38;
        boolean r0 = false;
    L39:
        if (r12 == false) goto L53;
        if (r0 == false) goto L54;
        return true;
    L54:
        return false;
    L53:
        return false;
    L38:
        r0 = true;
        goto L39
    L29:
        if (r2 >= r9.intValue()) goto L32;
        r12 = false;
        goto L33
    L22:
        VersionUtils.a r13 = VersionUtils.a;     // Catch: Exception -> L43
        String r14 = this.d;     // Catch: Exception -> L43
        Intrinsics.e(r14);     // Catch: Exception -> L43
        r9 = Integer.valueOf(r13.j(r14).g());     // Catch: Exception -> L43
        goto L24
    L11:
        r7 = false;
        goto L12
    L14:
        r6 = null;
        goto L15
    L16:
        r8 = null;
    L43:
        e = move-exception;
        com.yy.base.logger.m.c("UserGuideConfig", "isVersionValid error: ", e, new Object[0]);
        return false;
    }

    @Nullable
    public final String e() {
        return this.j;
    }

    @Nullable
    public final String f() {
        return this.i;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.USER_GUIDE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r24) {
        StringBuilder r5 = new StringBuilder();
        r5.append("configs = ");
        if (r24 != null) goto L5;
        String r6 = "null";
    L6:
        r5.append(r6);
        r5.append(", country: ");
        r5.append(SystemUtils.e());
        com.yy.base.logger.m.l("UserGuideConfig", r5.toString(), new Object[0]);
        this.k = r24;
        if (com.yy.base.utils.p1.E(r24) == false) goto L59;
        return;
    L59:
        JSONObject r0 = com.yy.base.utils.json.a.f(r24);     // Catch: Exception -> L56
        this.h = r0.optString("buttontext");     // Catch: Exception -> L56
        this.i = r0.optString("skiptextcolor");     // Catch: Exception -> L56
        this.j = r0.optString("skipstrokecolor");     // Catch: Exception -> L56
        JSONArray r7 = r0.optJSONArray("images");     // Catch: Exception -> L56
        if (r7 == null) goto L23;
        ArrayList r8 = new ArrayList();     // Catch: Exception -> L56
        int r9 = r7.length();     // Catch: Exception -> L56
        int r10 = 0;
    L12:
        if (r10 >= r9) goto L22;
        JSONObject r11 = r7.optJSONObject(r10);     // Catch: Exception -> L56
        if (r11 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue(r11, "optJSONObject(i)");     // Catch: Exception -> L56
        String r14 = r11.optString("background");     // Catch: Exception -> L56
        String r15 = r11.optString("foreground");     // Catch: Exception -> L56
        if (CommonExtensionsKt.k(r14) == true) goto L18;
    L20:
        com.yy.base.logger.m.d("UserGuideConfig", "image url is invalid please check", new Object[0]);     // Catch: Exception -> L56
        goto L21
    L18:
        if (CommonExtensionsKt.k(r15) == false) goto L20;
        Intrinsics.checkNotNullExpressionValue(r14, "background");     // Catch: Exception -> L56
        Intrinsics.checkNotNullExpressionValue(r15, "foreground");     // Catch: Exception -> L56
        r8.add(new ba(r14, r15, r11.optString("toptitle"), r11.optString("topsubtitle"), r11.optString("toptitletextcolor"), r11.optString("topsubtitletextcolor"), r11.optString("buttontext"), r11.optString("buttontextcolor"), r11.optString("buttonbackgroundcolor")));     // Catch: Exception -> L56
    L21:
        r10 = r10 + 1;     // Catch: Exception -> L56
        goto L12
    L22:
        this.c = r8;     // Catch: Exception -> L56
    L23:
        JSONObject r2 = r0.optJSONObject(CrashHianalyticsData.TIME);     // Catch: Exception -> L56
        if (r2 == null) goto L39;
        String r12 = r2.optString("start");     // Catch: Exception -> L56
        long r13 = 0;
        if (CommonExtensionsKt.k(r12) == false) goto L33;
        Date r16 = this.g.parse(r12);     // Catch: Exception -> L56
        if (r16 == null) goto L31;
        long r17 = r16.getTime();     // Catch: Exception -> L56
    L32:
        this.a = r17;     // Catch: Exception -> L56
        goto L33
    L31:
        r17 = 0;
    L33:
        String r3 = r2.optString("end");     // Catch: Exception -> L56
        if (CommonExtensionsKt.k(r3) == false) goto L39;
        Date r4 = this.g.parse(r3);     // Catch: Exception -> L56
        if (r4 == null) goto L38;
        r13 = r4.getTime();     // Catch: Exception -> L56
    L38:
        this.b = r13;     // Catch: Exception -> L56
    L39:
        JSONObject r1 = r0.optJSONObject("version");     // Catch: Exception -> L56
        if (r1 == null) goto L69;
        this.d = r1.optString("start");     // Catch: Exception -> L56
        this.e = r1.optString("end");     // Catch: Exception -> L56
        JSONArray r18 = r1.optJSONArray("exclude");     // Catch: Exception -> L56
        if (r18 == null) goto L70;
        Intrinsics.checkNotNullExpressionValue(r18, "optJSONArray(\"exclude\")");     // Catch: Exception -> L56
        ArrayList r19 = new ArrayList();     // Catch: Exception -> L56
        int r20 = r1.length();     // Catch: Exception -> L56
        int r21 = 0;
    L44:
        if (r21 >= r20) goto L54;
        String r22 = r18.optString(r21, null);     // Catch: Exception -> L56
        if (r22 == null) goto L53;
        Intrinsics.checkNotNullExpressionValue(r22, "optString(i, null)");     // Catch: Exception -> L56
        if (kotlin.text.h.f1(r22).toString().length() <= 0) goto L50;
        boolean r23 = true;
    L51:
        if (r23 == false) goto L53;
        r19.add(r22);     // Catch: Exception -> L56
        goto L53
    L50:
        r23 = false;
    L53:
        r21 = r21 + 1;     // Catch: Exception -> L56
        goto L44
    L54:
        this.f = r19;     // Catch: Exception -> L56
        return;
    L70:
        return;
    L69:
        return;
    L56:
        e = move-exception;
        com.yy.base.logger.m.c("UserGuideConfig", "parseConfig error", e, new Object[0]);
        return;
    L5:
        r6 = r24;
        goto L6
    }
}
