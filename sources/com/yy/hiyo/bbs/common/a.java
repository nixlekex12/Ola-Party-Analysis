package com.yy.hiyo.bbs.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.h;
import com.yy.hiyo.bbs.base.bean.q0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.ReccUser;
import net.ihago.bbs.srv.mgr.ReccUserTab;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @NotNull
    public final h a(@NotNull ReccUserTab r24, @NotNull String r25) {
        Intrinsics.checkNotNullParameter(r24, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r25, "token");
        h r2 = new h();
        String r3 = r24.title;
        Intrinsics.checkNotNullExpressionValue(r3, "from.title");
        r2.f(r3);
        r2.e(r25);
        List<ReccUser> r4 = r24.users;
        Intrinsics.checkNotNullExpressionValue(r4, "from.users");
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        ReccUser r6 = (ReccUser) r5.next();
        List<q0> r7 = r2.d();
        q0 r15 = new q0(null, 0, null, null, 0, false, null, null, null, 511, null);
        String r8 = r6.user.avatar;
        Intrinsics.checkNotNullExpressionValue(r8, "it.user.avatar");
        r15.l(r8);
        String r9 = r6.user.nick;
        Intrinsics.checkNotNullExpressionValue(r9, "it.user.nick");
        r15.n(r9);
        Long r10 = r6.user.uid;
        Intrinsics.checkNotNullExpressionValue(r10, "it.user.uid");
        r15.q(r10.longValue());
        Boolean r11 = r6.is_fan;
        Intrinsics.checkNotNullExpressionValue(r11, "it.is_fan");
        r15.k(r11.booleanValue());
        String r12 = r6.reason;
        Intrinsics.checkNotNullExpressionValue(r12, "it.reason");
        r15.o(r12);
        String r13 = r6.user.birthday;
        Intrinsics.checkNotNullExpressionValue(r13, "it.user.birthday");
        r15.j(r13);
        Long r14 = r6.user.sex;
        Intrinsics.checkNotNullExpressionValue(r14, "it.user.sex");
        r15.p(r14.longValue());
        String r16 = r24.title;
        Intrinsics.checkNotNullExpressionValue(r16, "from.title");
        r15.m(r16);
        r15.i(r25);
        r7.add(r15);
        goto L4
    L6:
        return r2;
    }
}
