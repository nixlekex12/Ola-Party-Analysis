package com.yy.hiyo.wallet.pay.request;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.revenue.proto.RevenueProtoRes;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    public static String a(int r2, double r3, String r5, String r6, String r7, Map<String, Object> r8) {
        com.yy.appbase.data.f r0 = com.yy.appbase.data.f.e();
        r0.f("quantity", String.valueOf(r2));
        r0.f("unitPrice", Double.valueOf(r3));
        r0.f("product_id", r5);
        r0.f("hdid", r6);
        r0.f("srcCurrencySymbol", r7);
        if (r.g(r8) == true) goto L6;
        r0.g(r8);
    L6:
        return r0.a();
    }

    @Nullable
    @WorkerThread
    public static <T> T b(String r3, Class<T> r4) {
        if (TextUtils.isEmpty(r3) == false) goto L12;
        return null;
    L12:
        return (T) com.yy.base.utils.json.a.j(r3, r4);
    L7:
        e = move-exception;
        m.c("PayRequestUtils", "parseResponse", e, new Object[0]);
        if (g.f == true) goto L11;
        return null;
    L11:
        throw e;
    }

    @Nullable
    @WorkerThread
    public static <T> T c(RevenueProtoRes r1, Class<T> r2) {
        if (r1 != null) goto L4;
        return null;
    L4:
        if (TextUtils.isEmpty(r1.jsonMsg) == false) goto L7;
        return null;
    L7:
        return (T) b(r1.jsonMsg, r2);
    }
}
