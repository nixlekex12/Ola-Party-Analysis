package com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab.share;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.bussiness.discovery.bean.n;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.strategy.DiscoverUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements com.yy.base.datamapper.b<DiscoverUser, n> {
    public b() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ n b(DiscoverUser r1, Object[] r2) {
        return d(r1, r2);
    }

    public boolean c(@NotNull DiscoverUser r5) {
        Intrinsics.checkNotNullParameter(r5, "input");
        Long r6 = r5.uid;
        Intrinsics.checkNotNullExpressionValue(r6, "input.uid");
        if (r6.longValue() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public n d(@NotNull DiscoverUser r12, @NotNull Object... r13) {
        Intrinsics.checkNotNullParameter(r12, "input");
        Intrinsics.checkNotNullParameter(r13, "params");
        Object r1 = r13[3];
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
        UserInfoKS r2 = (UserInfoKS) r1;
        String r3 = r12.reason;
        if (r3 != null) goto L5;
        String r4 = "";
    L6:
        String r5 = r12.distance_str;
        if (r5 != null) goto L9;
        String r6 = "";
    L10:
        Boolean r7 = r12.online;
        if (r7 != null) goto L13;
        boolean r8 = false;
    L14:
        Long r9 = r12.type;
        Intrinsics.checkNotNullExpressionValue(r9, "input.type");
        long r10 = r9.longValue();
        Object r14 = r13[0];
        Intrinsics.f(r14, "null cannot be cast to non-null type kotlin.String");
        Long r15 = r12.offline_at;
        Intrinsics.checkNotNullExpressionValue(r15, "input.offline_at");
        String r11 = r4;
        String r16 = r6;
        boolean r17 = r8;
        return new n(r2, r11, r16, r17, r10, (String) r14, r15.longValue());
    L13:
        r8 = r7.booleanValue();
        goto L14
    L9:
        r6 = r5;
        goto L10
    L5:
        r4 = r3;
        goto L6
    }
}
