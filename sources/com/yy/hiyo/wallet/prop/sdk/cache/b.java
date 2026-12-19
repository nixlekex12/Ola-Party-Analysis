package com.yy.hiyo.wallet.prop.sdk.cache;

import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftInfo;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    public static /* synthetic */ void a(String r0, int r1, String r2) {
        c(r0, r1, r2);
    }

    @Nullable
    public static GiftInfo b(String r2, int r3) {
        String r4 = d(r2, r3);
        if (d1.g(r4, false) == false) goto L8;
        GiftInfo r5 = (GiftInfo) com.yy.base.utils.json.a.j(com.yy.base.utils.filestorage.b.l().t(true, r4), GiftInfo.class);
        if (r5 == null) goto L7;
        r5.parse(null);
    L7:
        return r5;
    L8:
        return null;
    }

    private static /* synthetic */ void c(String r1, int r2, String r3) {
        String r4 = d(r1, r2);
        com.yy.base.utils.filestorage.b.l().B(true, r4);
        d1.u(r4, com.yy.base.utils.filestorage.b.l().D(true, r3, r4));
    }

    private static String d(String r2, int r3) {
        return "gift_disk_cache_" + r2 + "_" + r3;
    }

    public static void e(final String r1, final int r2, final String r3) {
        if (p1.E(r3) == false) goto L5;
        return;
    L5:
        u.q(new a(r1, r2, r3));
    }
}
