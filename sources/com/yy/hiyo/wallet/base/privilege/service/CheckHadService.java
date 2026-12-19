package com.yy.hiyo.wallet.base.privilege.service;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.utils.d1;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.wallet.base.p;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.privilege.HavePrivilegeReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class CheckHadService implements p.b<Boolean> {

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

    public CheckHadService() {
    }

    @Override // com.yy.hiyo.wallet.base.p.b
    public /* bridge */ /* synthetic */ Boolean a(long r1, boolean r3) {
        return e(r1, r3);
    }

    @Override // com.yy.hiyo.wallet.base.p.b
    public void b(@NotNull List<Long> r1, boolean r2, @NotNull com.yy.hiyo.wallet.base.revenue.privilege.c<Map<Long, Boolean>> r3) {
        p.b.a.a(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.wallet.base.p.b
    public void d(long r7, boolean r9, @NotNull final com.yy.hiyo.wallet.base.revenue.privilege.c<Boolean> r10) {
        Intrinsics.checkNotNullParameter(r10, "callback");
        Boolean r8 = (Boolean) p.b.a.d(this, r7, false, 2, null);
        Intrinsics.e(r8);
        if (r8.booleanValue() == false) goto L6;
        r10.b(Boolean.TRUE);
        return;
    L6:
        HavePrivilegeReq r11 = new HavePrivilegeReq.Builder().build();
        p0.a r12 = p0.a;
        Object r13 = net.ihago.money.api.privilege.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r13, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r11, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.money.api.privilege.a) ((l) r13)).a(r11).a().a(new CheckHadService$fetchUserPrivilege$1(r10)).a(new CheckHadService$fetchUserPrivilege$2(r10));
    }

    @Nullable
    public Boolean e(long r3, boolean r5) {
        if (r3 != com.yy.appbase.account.b.n()) goto L7;
        return Boolean.valueOf(d1.g("key_had_privilege", false));
    L7:
        return Boolean.FALSE;
    }
}
