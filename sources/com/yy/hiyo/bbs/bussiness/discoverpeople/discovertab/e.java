package com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.bussiness.discovery.bean.i;
import com.yy.hiyo.bbs.bussiness.discovery.bean.q;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.strategy.EDiscoverType;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import net.ihago.bbs.srv.mgr.GameInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements com.yy.base.datamapper.b<DiscoverUser, i> {
    public e() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ i b(DiscoverUser r1, Object[] r2) {
        return d(r1, r2);
    }

    public boolean c(@NotNull DiscoverUser r8) {
        Intrinsics.checkNotNullParameter(r8, "input");
        String r0 = r8.game.medal_id;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L19;
        String r2 = r8.game.medal_id;
        Intrinsics.checkNotNullExpressionValue(r2, "input.game.medal_id");
        if (kotlin.text.h.p(r2) == null) goto L20;
        Long r9 = r8.type;
        long r3 = EDiscoverType.DiscoverGameMedal.getValue();
        if (r9 != null) goto L16;
        return false;
    L16:
        if (r9.longValue() != r3) goto L21;
        return true;
    L21:
        return false;
    L20:
        return false;
    L19:
        return false;
    L5:
        if (kotlin.text.h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    @NotNull
    public i d(@NotNull DiscoverUser r13, @NotNull Object... r14) {
        Intrinsics.checkNotNullParameter(r13, "input");
        Intrinsics.checkNotNullParameter(r14, "params");
        String r0 = r13.game.medal_id;
        Intrinsics.checkNotNullExpressionValue(r0, "input.game.medal_id");
        Long r1 = kotlin.text.h.p(r0);
        if (r1 == null) goto L5;
        long r2 = r1.longValue();
    L6:
        GameInfo r3 = r13.game;
        String r4 = r3.icon;
        String r5 = "";
        if (r4 != null) goto L9;
        r4 = "";
    L9:
        String r6 = r3.desc;
        if (r6 != null) goto L12;
        r6 = "";
    L12:
        q r7 = new q(r2, r4, r6);
        Object r8 = r14[3];
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
        UserInfoKS r9 = (UserInfoKS) r8;
        String r10 = r13.reason;
        if (r10 != null) goto L15;
        String r11 = "";
    L16:
        String r12 = r13.distance;
        if (r12 == null) goto L20;
        r5 = r12;
    L20:
        Boolean r15 = r13.online;
        if (r15 != null) goto L23;
        boolean r16 = false;
    L24:
        Long r17 = r13.type;
        Intrinsics.checkNotNullExpressionValue(r17, "input.type");
        long r18 = r17.longValue();
        Object r19 = r14[0];
        Intrinsics.f(r19, "null cannot be cast to non-null type kotlin.String");
        Long r110 = r13.offline_at;
        Intrinsics.checkNotNullExpressionValue(r110, "input.offline_at");
        boolean r20 = r16;
        return new i(r7, r9, r11, r5, r20, r18, (String) r19, r110.longValue());
    L23:
        r16 = r15.booleanValue();
        goto L24
    L15:
        r11 = r10;
        goto L16
    L5:
        r2 = 0;
        goto L6
    }
}
