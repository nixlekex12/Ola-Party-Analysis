package com.yy.im.recharge.paylevel;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends com.yy.im.recharge.base.a {

    @Nullable
    private com.yy.im.recharge.paylevel.a h;

    @Nullable
    private e i;
    private long j;

    public interface a {
        void a(@NotNull String r1);
    }

    /* JADX INFO: renamed from: com.yy.im.recharge.paylevel.b$b, reason: collision with other inner class name */
    public static final class C2634b implements com.yy.appbase.callback.b<com.yy.im.recharge.bean.b> {
        final /* synthetic */ b a;

        C2634b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.im.recharge.bean.b r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable com.yy.im.recharge.bean.b r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L6;
            this.a.l(r2);
            return;
        }
    }

    public static final class c implements a {
        c() {
        }

        @Override // com.yy.im.recharge.paylevel.b.a
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "jumpUrl");
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L8;
            i0 r1 = (i0) r0.U(i0.class);
            if (r1 == null) goto L9;
            r1.nO(r3);
            return;
        L9:
            return;
        }
    }

    public b(@NotNull Context r2, @Nullable YYPlaceHolderView r3, @NotNull com.yy.im.recharge.base.c r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "dispatcher");
        super(r2, r3, r4);
        this.h = new com.yy.im.recharge.paylevel.a();
        k();
    }

    private final void k() {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.j) >= 1000) goto L5;
        return;
    L5:
        this.j = r0;
        com.yy.im.recharge.paylevel.a r1 = this.h;
        if (r1 == null) goto L9;
        r1.a(new C2634b(this));
        return;
    }

    @Override // com.yy.im.recharge.base.a
    public void h() {
        super.h();
        k();
    }

    public final void l(@NotNull com.yy.im.recharge.bean.b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        if (f() == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5.a()) == false) goto L8;
        return;
    L8:
        if (this.i != null) goto L12;
        YYPlaceHolderView r0 = e();
        if (r0 == null) goto L12;
        e r1 = new e(d(), new c());
        this.i = r1;
        Intrinsics.e(r1);
        r0.c(r1);
    L12:
        e r2 = this.i;
        if (r2 == null) goto L17;
        r2.setData(r5);
        return;
    }
}
