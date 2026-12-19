package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class k8 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public k8() {
    }

    private final List<String> b(String r4, UserInfoKS r5, UserInfoKS r6) {
        ArrayList r0 = new ArrayList();
        String r7 = r4 + '_' + g(r5, r6);     // Catch: Exception -> L12
        String r8 = r4 + "_default";     // Catch: Exception -> L12
        Object r9 = this.mKeyAndValues.get(r7);     // Catch: Exception -> L12
        if ((r9 instanceof List) == false) goto L7;
        r0.addAll((List) r9);     // Catch: Exception -> L12
    L7:
        if (Intrinsics.c(r7, r8) == true) goto L14;
        Object r10 = this.mKeyAndValues.get(r8);     // Catch: Exception -> L12
        if ((r10 instanceof List) == false) goto L14;
        r0.addAll((List) r10);     // Catch: Exception -> L12
    L14:
        return r0;
    L12:
        e = move-exception;
        com.yy.base.logger.m.c("NoSocialGuideConfig", "getHiTemplates error", e, new Object[0]);
        goto L14
    }

    private final String g(UserInfoKS r3, UserInfoKS r4) {
        if (r3 == null) goto L20;
        if (r4 == null) goto L20;
        int r5 = r3.sex;
        if (r5 != 0) goto L11;
        if (r4.sex != 0) goto L11;
        return "female_female";
    L11:
        if (r5 == 0) goto L13;
    L15:
        if (r5 == 1) goto L17;
    L19:
        return "male_male";
    L17:
        if (r4.sex != 0) goto L19;
        return "male_female";
    L13:
        if (r4.sex != 1) goto L15;
        return "female_male";
    L20:
        return "default";
    }

    @NotNull
    public final String a() {
        Object r0 = this.mKeyAndValues.get("emotion_guide_template");
        if ((r0 instanceof String) == false) goto L5;
        String r1 = (String) r0;
    L6:
        if (r1 != null) goto L9;
        return "";
    L9:
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    @NotNull
    public final List<String> c(@Nullable UserInfoKS r2, @Nullable UserInfoKS r3) {
        return b("bbs", r2, r3);
    }

    @NotNull
    public final List<String> d(@Nullable UserInfoKS r2, @Nullable UserInfoKS r3) {
        return b("channel", r2, r3);
    }

    @NotNull
    public final List<String> e(@Nullable UserInfoKS r2, @Nullable UserInfoKS r3) {
        return b("game", r2, r3);
    }

    @NotNull
    public final List<String> f(@Nullable UserInfoKS r2, @Nullable UserInfoKS r3) {
        return b("normal", r2, r3);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.NOSOCIAL_GUIDE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r18) {
        if (r18 != null) goto L5;
        return;
    L5:
        if (r18.length() != 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == false) goto L48;
        return;
    L48:
        JSONObject r4 = com.yy.base.utils.json.a.f(r18);     // Catch: Exception -> L45
        JSONObject r5 = r4.optJSONObject("language_guide_template");     // Catch: Exception -> L45
        if (r5 == null) goto L13;
        JSONObject r6 = r5.optJSONObject(SystemUtils.n());     // Catch: Exception -> L45
    L14:
        com.yy.base.logger.m.m("NoSocialGuideConfig", "parseConfig hiJson: " + r6, new Object[0]);     // Catch: Exception -> L45
        if (r6 == null) goto L17;
        Iterator<String> r7 = r6.keys();     // Catch: Exception -> L45
    L18:
        if (r7 != null) goto L20;
    L41:
        String r8 = r4.optString("emotion_guide_template");     // Catch: Exception -> L45
        if (r8 == null) goto L62;
        Intrinsics.checkNotNullExpressionValue(r8, "optString(KEY_EMOTION_GUIDE)");     // Catch: Exception -> L45
        this.mKeyAndValues.put("emotion_guide_template", r8);     // Catch: Exception -> L45
        return;
    L62:
        return;
    L20:
        if (r7.hasNext() == false) goto L41;
        String r9 = r7.next();     // Catch: Exception -> L45
        JSONArray r10 = r6.optJSONArray(r9);     // Catch: Exception -> L45
        if (r10 == null) goto L20;
        if (r10.length() <= 0) goto L20;
        int r11 = r10.length();     // Catch: Exception -> L45
        int r12 = 0;
    L26:
        if (r12 >= r11) goto L20;
        JSONObject r13 = r10.optJSONObject(r12);     // Catch: Exception -> L45
        if (r13 == null) goto L40;
        Intrinsics.checkNotNullExpressionValue(r13, "optJSONObject(i)");     // Catch: Exception -> L45
        Iterator<String> r14 = r13.keys();     // Catch: Exception -> L45
    L31:
        if (r14.hasNext() == false) goto L40;
        String r15 = r14.next();     // Catch: Exception -> L45
        Object r16 = this.mKeyAndValues.get(r9 + '_' + r15);     // Catch: Exception -> L45
        if (kotlin.jvm.internal.e0.n(r16) == false) goto L35;
        List r17 = (List) r16;     // Catch: Exception -> L45
    L36:
        if (r17 != null) goto L39;
        r17 = new ArrayList();     // Catch: Exception -> L45
        HashMap<String, Object> r19 = this.mKeyAndValues;     // Catch: Exception -> L45
        Intrinsics.checkNotNullExpressionValue(r19, "mKeyAndValues");     // Catch: Exception -> L45
        r19.put(r9 + '_' + r15, r17);     // Catch: Exception -> L45
    L39:
        String r20 = r13.optString(r15);     // Catch: Exception -> L45
        Intrinsics.checkNotNullExpressionValue(r20, "it.optString(k)");     // Catch: Exception -> L45
        r17.add(r20);     // Catch: Exception -> L45
        r6 = r6;
        goto L31
    L35:
        r17 = null;
    L40:
        r12 = r12 + 1;     // Catch: Exception -> L45
        r6 = r6;
        goto L26
    L17:
        r7 = null;
        goto L18
    L13:
        r6 = null;
    L45:
        e = move-exception;
        com.yy.base.logger.m.c("NoSocialGuideConfig", "parseConfig error", e, new Object[0]);
        Unit r0 = Unit.a;
        return;
    L7:
        r3 = false;
        goto L8
    }
}
