package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.pagechange.PageStateReportService;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class r8 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    private static final a a = null;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public r8() {
    }

    private final List<Integer> a(List<Integer> r1) {
        return kotlin.collections.r.X0(kotlin.collections.r.I0(kotlin.collections.r.Y0(r1)));
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.PAGE_CHANGE_REPORT;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r13) {
        if (r13 != null) goto L24;
        return;
    L24:
        ArrayList r1 = new ArrayList();     // Catch: Exception -> L21
        JSONArray r2 = com.yy.base.utils.json.a.f(r13).optJSONArray("report_page");     // Catch: Exception -> L21
        if (r2 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r2, "optJSONArray(KEY_REPORT_PAGE)");     // Catch: Exception -> L21
        int r3 = r2.length();     // Catch: Exception -> L21
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L9;
        Object r5 = r2.get(r4);     // Catch: Exception -> L21
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.String");     // Catch: Exception -> L21
        r1.add((String) r5);     // Catch: Exception -> L21
        r4 = r4 + 1;     // Catch: Exception -> L21
    L9:
        HashMap<String, List<Integer>> r6 = new HashMap();     // Catch: Exception -> L21
        JSONArray r14 = com.yy.base.utils.json.a.f(r13).optJSONArray("page_stay_duration");     // Catch: Exception -> L21
        if (r14 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue(r14, "optJSONArray(KEY_PAGE_STAY_DURATION)");     // Catch: Exception -> L21
        int r7 = r14.length();     // Catch: Exception -> L21
        int r8 = 0;
    L12:
        if (r8 >= r7) goto L19;
        Object r9 = r14.get(r8);     // Catch: Exception -> L21
        Intrinsics.f(r9, "null cannot be cast to non-null type org.json.JSONObject");     // Catch: Exception -> L21
        JSONObject r10 = (JSONObject) r9;     // Catch: Exception -> L21
        String r11 = r10.optString("name");     // Catch: Exception -> L21
        ArrayList r12 = new ArrayList();     // Catch: Exception -> L21
        JSONArray r15 = r10.optJSONArray("duration");     // Catch: Exception -> L21
        if (r15 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue(r15, "optJSONArray(KEY_DURATION)");     // Catch: Exception -> L21
        int r16 = r15.length();     // Catch: Exception -> L21
        int r17 = 0;
    L16:
        if (r17 >= r16) goto L18;
        Object r18 = r15.get(r17);     // Catch: Exception -> L21
        Intrinsics.f(r18, "null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L21
        r12.add((Integer) r18);     // Catch: Exception -> L21
        r17 = r17 + 1;     // Catch: Exception -> L21
    L18:
        Intrinsics.checkNotNullExpressionValue(r11, "pageName");     // Catch: Exception -> L21
        r6.put(r11, a(r12));     // Catch: Exception -> L21
        r8 = r8 + 1;     // Catch: Exception -> L21
    L19:
        PageStateReportService.a.l(r1, r6);     // Catch: Exception -> L21
        return;
    L21:
        e = move-exception;
        com.yy.base.logger.m.c("PageChangeReportConfig", "parseConfig error", e, new Object[0]);
    }
}
