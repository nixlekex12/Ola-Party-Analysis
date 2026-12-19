package com.yy.hiyo.wallet.base.revenue.http;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.base.logger.m;
import com.yy.base.utils.n0;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    @NotNull
    public static final a f = null;
    private int a;

    @Nullable
    private JSONObject b;

    @NotNull
    private String c;

    @Nullable
    private Map<String, String> d;

    @Nullable
    private Map<String, String> e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ d b(a r0, int r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = -1;
        L6:
            return r0.a(r1);
        }

        @NotNull
        public final d a(int r1) {
            return new d();
        }
    }

    static {
        f = new a(null);
    }

    public d() {
        this.a = -1;
        this.c = "";
    }

    @NotNull
    public final d a(@NotNull String r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        if (this.b != null) goto L5;
        this.b = com.yy.base.utils.json.a.e();
    L5:
        JSONObject r0 = this.b;
        Intrinsics.e(r0);
        r0.put(r2, r3);
        return this;
    }

    @NotNull
    public final d b(int r1) {
        this.a = r1;
        return this;
    }

    @NotNull
    public final d c() {
        Map<String, String> r0 = CommonHttpHeader.getRevenueHeaderMap();
        Intrinsics.checkNotNullExpressionValue(r0, "getRevenueHeaderMap()");
        this.e = j0.A(r0);
        if (TextUtils.isEmpty(this.c) == true) goto L5;
        Map<String, String> r1 = this.e;
        Intrinsics.e(r1);
        String r2 = this.c;
        Locale r3 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r3, "US");
        String r4 = r2.toUpperCase(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toUpperCase(locale)");
        r1.put("country", r4);
    L5:
        this.d = new HashMap(2);
        JSONObject r5 = this.b;
        String r6 = "";
        if (r5 == null) goto L8;
        String r7 = r5.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "it.toString()");
        String r8 = n0.i("turnover" + r7);
        Intrinsics.checkNotNullExpressionValue(r8, "getMd5StringNew(\"turnover$dataStr\")");
    L9:
        Map<String, String> r9 = this.d;
        Intrinsics.e(r9);
        int r10 = this.a;
        if (r10 == (-1)) goto L13;
        r6 = String.valueOf(r10);
    L13:
        r9.put("appId", r6);
        Map<String, String> r11 = this.d;
        Intrinsics.e(r11);
        r11.put("sign", r8);
        Map<String, String> r12 = this.d;
        Intrinsics.e(r12);
        r12.put(RemoteMessageConst.DATA, r7);
        m.l("RevenueHttpReq", "dataStr: %s, sign: %s", new Object[]{r7, r8});
        return this;
    L8:
        r7 = "";
        r8 = r7;
        goto L9
    }

    @Nullable
    public final Map<String, String> d() {
        return this.e;
    }

    @Nullable
    public final Map<String, String> e() {
        return this.d;
    }
}
