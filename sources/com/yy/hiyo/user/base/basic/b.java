package com.yy.hiyo.user.base.basic;

import android.app.Dialog;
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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements d {

    public static final class a implements v {
        final /* synthetic */ Dialog a;

        a(Dialog r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(@Nullable String r3, long r4) {
            m.l("DefaultSelectGenderCallback", "update birth error, reason = " + r3 + ", code =" + r4, new Object[0]);
            Dialog r5 = this.a;
            if (r5 == null) goto L5;
            r5.dismiss();
        L5:
            ToastUtils.l(g.b, R.string.login_save_profile_error);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NotNull UserInfoKS r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            m.l("DefaultSelectGenderCallback", "update birth success", new Object[0]);
            Dialog r4 = this.a;
            if (r4 == null) goto L6;
            r4.dismiss();
            return;
        }
    }

    public b() {
    }

    @Override // com.yy.hiyo.user.base.basic.d
    public void a(@Nullable Dialog r1) {
        if (r1 == null) goto L5;
        r1.dismiss();
        return;
    }

    @Override // com.yy.hiyo.user.base.basic.d
    public void b(@NotNull String r8, @Nullable Dialog r9) {
        Intrinsics.checkNotNullParameter(r8, "birth");
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L8;
        g0 r0 = (g0) r2.U(g0.class);
        if (r0 == null) goto L9;
        r0.ar(new UserInfo.Builder().birthday(r8).flag_bit(1L).build(), new UserInfo.Builder().birthday(r8).flag_bit(Long.valueOf(r1.flatBit & (-2))).build(), new a(r9));
        return;
    L9:
        return;
    }
}
