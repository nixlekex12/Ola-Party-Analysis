package com.yy.hiyo.wallet.pay.request;

import android.text.TextUtils;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.pay.bean.SuperBeanInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f {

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

    public f() {
    }

    public final void a(@Nullable com.yy.hiyo.wallet.base.pay.callback.a<SuperBeanInfo> r7) {
        com.yy.hiyo.wallet.base.revenue.http.c.a r0 = com.yy.hiyo.wallet.base.revenue.http.c.a;
        String r1 = r0.d("hago/account_info");
        if (TextUtils.isEmpty(r1) == false) goto L8;
        m.d("SuperBeansRequest", "url illegal %s", new Object[]{r1});
        if (r7 == null) goto L10;
        r7.onFailed(-1, "url illegal");
        return;
    L10:
        return;
    L8:
        com.yy.hiyo.wallet.base.revenue.http.d r2 = com.yy.hiyo.wallet.base.revenue.http.d.a.b(com.yy.hiyo.wallet.base.revenue.http.d.f, 0, 1, null).b(1802).c();
        Intrinsics.e(r1);
        r0.g(r1, r2, 1, r7);
    }
}
