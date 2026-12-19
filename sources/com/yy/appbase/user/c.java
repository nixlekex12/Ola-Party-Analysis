package com.yy.appbase.user;

import android.text.TextUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @NotNull
    public static final c a = null;

    public static final class a implements t {
        final /* synthetic */ Function1<UserInfoKS, Unit> a;
        final /* synthetic */ UserInfoKS b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super UserInfoKS, Unit> r1, UserInfoKS r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            this.a.invoke(this.b);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            if ((!r3.isEmpty()) == false) goto L5;
            this.a.invoke(r3.get(0));
            return;
        L5:
            this.a.invoke(this.b);
        }
    }

    static {
        a = new c();
    }

    private c() {
    }

    public final void a(long r4, @NotNull Function1<? super UserInfoKS, Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        UserInfoKS r1 = ((g0) ServiceManagerProxy.c().U(g0.class)).u3(r4);
        Intrinsics.checkNotNullExpressionValue(r1, "getInstance().getService…ss.java).getUserInfo(uid)");
        if (TextUtils.isEmpty(r1.avatar) == true) goto L5;
    L7:
        r6.invoke(r1);
        return;
    L5:
        if (TextUtils.isEmpty(r1.nick) == false) goto L7;
        ((g0) ServiceManagerProxy.c().U(g0.class)).EB(r4, new a(r6, r1));
    }
}
