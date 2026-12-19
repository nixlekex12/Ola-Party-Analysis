package com.yy.hiyo.im.session.base.data;

import android.text.TextUtils;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.oas.OfficialAccountsDb;
import com.yy.appbase.data.oas.OfficialAccountsMsgDb;
import com.yy.base.utils.p1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {
    @NotNull
    public static final ImMessageDBBean a(@NotNull b r10) {
        Intrinsics.checkNotNullParameter(r10, "isb");
        OfficialAccountsDb r0 = r10.b();
        String r1 = r0.g();
        int r2 = r0.f();
        String r3 = r0.e();
        int r4 = r0.c();
        List<OfficialAccountsMsgDb> r5 = r0.h();
        ImMessageDBBean r6 = new ImMessageDBBean();
        if (r5 == null) goto L10;
        if (r5.size() <= 0) goto L10;
        OfficialAccountsMsgDb r8 = r5.get(0);
        r6.setJumpUrl(r8.b());
        r6.setTag(r8.f());
        r6.setReserve4(r8.i());
        r6.setExtra(r8.c());
        if (TextUtils.isEmpty(r8.g()) == true) goto L10;
        r6.setReserve2(com.yy.base.utils.json.a.f(r8.g()).optString("title"));
    L10:
        if (p1.E(r1) == true) goto L13;
        if (r5 == null) goto L13;
        r6.setContent(r5.toString());
        r6.setClientSendTime(r10.d());
        r6.setSendTime(r10.d());
        r6.setSendByMe(false);
        r6.setMsgId(p1.P(r10.e()));
        r6.setSessionId(r10.f());
        r6.setMsgType(45);
        r6.setUid(r10.a());
        r6.setReserve1(r1);
        r6.setReserve3(r0.b());
        r6.setReserveInt1(r2);
        r6.setReserve5(r3);
        r6.setJumpType(r4);
    L13:
        return r6;
    }
}
