package com.yy.hiyo.user.base.basic;

import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.v;
import com.yy.appbase.service.g0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends com.yy.hiyo.user.base.basic.a {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements v {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(@Nullable String r3, long r4) {
            m.l("DefaultSelectGenderCallback", "update sex error, reason = " + r3 + ", code =" + r4, new Object[0]);
            h r5 = this.a;
            if (r5 == null) goto L5;
            r5.a();
        L5:
            ToastUtils.l(g.b, R.string.login_save_profile_error);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NotNull UserInfoKS r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            m.l("DefaultSelectGenderCallback", "update sex success", new Object[0]);
            h r4 = this.a;
            if (r4 == null) goto L6;
            r4.a();
            return;
        }
    }

    static {
        a = new a(null);
    }

    public c() {
    }

    @Override // com.yy.hiyo.user.base.basic.e
    @NotNull
    public String b() {
        String r0 = x0.k(R.string.gender_fill_tips);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.gender_fill_tips)");
        return r0;
    }

    @Override // com.yy.hiyo.user.base.basic.e
    public void c(int r8, @Nullable h r9) {
        long r2 = 1;
        if (r8 == UserInfoKS.MALE) goto L6;
        r2 = 0;
    L6:
        UserInfoKS r10 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r10, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L12;
        g0 r0 = (g0) r1.U(g0.class);
        if (r0 == null) goto L13;
        r0.ar(new UserInfo.Builder().sex(1L).flag_bit(1L).build(), new UserInfo.Builder().sex(Long.valueOf(r2)).flag_bit(Long.valueOf(r10.flatBit & (-3))).build(), new b(r9));
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.user.base.basic.e
    public void d(@Nullable h r1) {
        if (r1 == null) goto L5;
        r1.a();
        return;
    }
}
