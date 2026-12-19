package com.yy.hiyo.login.relogin;

import android.content.DialogInterface;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class g0 {

    public static final class a implements com.yy.appbase.ui.dialog.x {
        final /* synthetic */ com.yy.base.callback.a<Boolean> a;

        a(com.yy.base.callback.a<Boolean> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            this.a.onResponse(Boolean.TRUE);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            this.a.onResponse(Boolean.TRUE);
        }
    }

    public g0() {
    }

    public static /* synthetic */ void a(com.yy.base.callback.a r0, DialogInterface r1) {
        c(r0, r1);
    }

    private static final void c(com.yy.base.callback.a r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "$next");
        r0.onResponse(Boolean.TRUE);
    }

    public final void b(@NotNull final com.yy.base.callback.a<Boolean> r3) {
        Intrinsics.checkNotNullParameter(r3, "next");
        com.yy.appbase.ui.dialog.e0 r0 = new com.yy.appbase.ui.dialog.e0();
        r0.p(true);
        r0.f();
        r0.t(new f0(r3));
        r0.n(new a(r3));
        String r4 = x0.k(R.string.login_untrust_device_content);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.login_untrust_device_content)");
        r0.q(r4);
        new com.yy.framework.core.ui.dialog.frame.h(((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().getContext()).x(r0);
    }
}
