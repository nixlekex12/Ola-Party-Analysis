package com.duowan.sword.core.util;

import com.duowan.sword.plugin.Issue;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.duowan.sword.utils.m;
import com.google.gson.k;
import com.google.gson.n;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiidostatis.api.StatisContent;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;

    @NotNull
    private static final List<String> b = null;

    static {
        a = new b();
        b = r.p(new String[]{RemoteMessageConst.Notification.TAG, UserInfoKS.kvo_scene});
    }

    private b() {
    }

    private final void b(StatisContent r3, int r4) {
        if (r3.a("i1") == true) goto L7;
        r3.f("i1", r4);
        return;
    L7:
        if (r3.a("i2") == true) goto L11;
        r3.f("i2", r4);
        return;
    L11:
        if (r3.a("i3") == true) goto L15;
        r3.f("i3", r4);
        return;
    L15:
        if (r3.a("i4") == true) goto L19;
        r3.f("i4", r4);
        return;
    L19:
        if (r3.a("i5") == true) goto L23;
        r3.f("i5", r4);
        return;
    L23:
        if (t.a.d() == 1) goto L27;
        s.b("StatUtil", "最多支持5个Int类型字段", new Object[0]);
        return;
    L27:
        throw new UnsupportedOperationException("最多支持5个Int类型字段");
    }

    private final void c(StatisContent r3, String r4) {
        if (r3.a("s1") == true) goto L7;
        r3.h("s1", r4);
        return;
    L7:
        if (r3.a("s2") == true) goto L11;
        r3.h("s2", r4);
        return;
    L11:
        if (r3.a("s3") == true) goto L15;
        r3.h("s3", r4);
        return;
    L15:
        if (r3.a("s4") == true) goto L19;
        r3.h("s4", r4);
        return;
    L19:
        if (r3.a("s5") == true) goto L23;
        r3.h("s5", r4);
        return;
    L23:
        if (r3.a("s6") == true) goto L27;
        r3.h("s6", r4);
        return;
    L27:
        if (r3.a("s7") == true) goto L31;
        r3.h("s7", r4);
        return;
    L31:
        if (r3.a("s8") == true) goto L35;
        r3.h("s8", r4);
        return;
    L35:
        if (r3.a("s9") == true) goto L39;
        r3.h("s9", r4);
        return;
    L39:
        if (r3.a("s10") == true) goto L43;
        r3.h("s10", r4);
        return;
    L43:
        if (t.a.d() == 1) goto L47;
        s.b("StatUtil", "最多支持10个String类型字段", new Object[0]);
        return;
    L47:
        throw new UnsupportedOperationException("最多支持10个String类型字段");
    }

    @Nullable
    public final StatisContent a(@NotNull Issue r5) {
        Intrinsics.checkNotNullParameter(r5, "issue");
        if (r5.isUploadStat() == true) goto L5;
        return null;
    L5:
        JSONObject r0 = r5.getContent();
        if (r0 != null) goto L9;
        return null;
    L9:
        if (Intrinsics.c(r5.getType(), "compact") == false) goto L16;
        Object r6 = r5.compactData;
        if (r6 == null) goto L15;
        return (StatisContent) r6;
    L15:
        throw new NullPointerException("null cannot be cast to non-null type com.yy.hiidostatis.api.StatisContent");
    L16:
        String r1 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObject.toString()");
        if (m.a.a(r1) == false) goto L19;
        return null;
    L19:
        com.google.gson.m r2 = new n().a(r1).e();
        StatisContent r3 = new StatisContent();
        r3.h("act", "hagoapm");
        r3.h("perf_type", r5.getType());
        r3.f("machine", t.s);
        Iterator<Map.Entry<String, k>> r7 = r2.entrySet().iterator();
    L21:
        if (r7.hasNext() == false) goto L43;
        Map.Entry<String, k> r4 = r7.next();
        Intrinsics.checkNotNullExpressionValue(r4, "gsonData.entrySet()");
        String r8 = r4.getKey();
        k r9 = r4.getValue();
        if (r8.equals(CrashHianalyticsData.TIME) == true) goto L21;
        if (r8.equals("device_info") == true) goto L27;
        if (b.contains(r8) == true) goto L31;
        if (r9.k() == true) goto L36;
        if (r9.k() == true) goto L21;
        String r10 = r9.e().toString();
        String r11 = "jsonElement.asJsonObject.toString()";
    L42:
        Intrinsics.checkNotNullExpressionValue(r10, r11);
        c(r3, r10);
        goto L21
    L36:
        if (r9.f().q() == true) goto L37;
        r10 = r9.g();
        r11 = "value";
        goto L42
    L37:
        b(r3, r9.c());
        goto L21
    L31:
        String r12 = r9.g();
    L32:
        r3.h(r8, r12);
        goto L21
    L27:
        if (r9.a() == false) goto L21;
        com.duowan.sword.utils.a r13 = com.duowan.sword.utils.a.a;
        r3.h("cpu_rate", String.valueOf(r13.a()));
        r3.h("mem", String.valueOf(r13.g(t.b)));
        r12 = String.valueOf(r13.f(t.b));
        r8 = "mem_free";
        goto L32
    L43:
        return r3;
    }
}
