package com.yy.hiyo.wallet.revenuesdk;

import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.hiidostatis.api.StatisContent;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
final class a implements com.yy.mobile.framework.revenuesdk.baseapi.reporter.b {

    @NotNull
    private final String a;

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "appId");
        this.a = r2;
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.reporter.b
    public void a(int r9, @Nullable String r10, long r11, @Nullable String r13, @NotNull Map<String, String> r14) {
        Intrinsics.checkNotNullParameter(r14, "moreinfo");
        HiidoSDK.o().y(r9, r10, r11, r13, r14);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.reporter.b
    public void b(@NotNull String r4, @NotNull Map<String, String> r5) {
        Intrinsics.checkNotNullParameter(r4, "act");
        Intrinsics.checkNotNullParameter(r5, "map");
        StatisContent r0 = new StatisContent();
        Iterator<Map.Entry<String, String>> r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Map.Entry<String, String> r1 = r6.next();
        r0.h(r1.getKey(), r1.getValue());
        goto L4
    L6:
        HiidoSDK.o().z(r4, r0);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.reporter.b
    public void e(int r7, @Nullable String r8, @Nullable String r9, long r10) {
        HiidoSDK.o().u(r7, r8, r9, r10);
    }
}
