package com.yy.im.parse;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.push.NotificationManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.p1;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.hiyo.im.base.o;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MsgParseHandler implements b, t {

    @NotNull
    public static final a c = null;

    @NotNull
    private final Context a;
    private boolean b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public MsgParseHandler(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        this.a = r2;
        this.b = true;
        k.w(this, new AnonymousClass1(this));
    }

    private final void d(o r4, String r5) {
        if (Intrinsics.c("6", r5) == false) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.ADD_FLOAT_WINDOW;
        r0.obj = r4;
        Bundle r6 = new Bundle();
        r6.putString("type", r5);
        r0.setData(r6);
        r0.arg1 = Integer.parseInt(r5);
        v.r().v(r0);
        return;
    L6:
        com.yy.appbase.push.t r1 = new com.yy.appbase.push.t();
        r1.i(r4.j());
        r1.e("256");
        r1.j(r5);
        r1.m(r4.b());
        r1.h(r4.h());
        if (p1.G(r4.g()) == false) goto L9;
    L10:
        r1.l(r4.i());
        r1.c(r4.g());
        r1.b(r4.a());
    L11:
        NotificationManager.Instance.showNotification(this.a, r1);
        return;
    L9:
        if (p1.G(r4.i()) == false) goto L11;
        goto L10
    }

    @Override // com.yy.im.parse.b
    public void a(@Nullable o r2, @NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "type");
        if (r2 == null) goto L9;
        if (r4 == false) goto L7;
    L5:
        d(r2, r3);
        return;
    L7:
        if (this.b == false) goto L5;
        return;
    }

    @Override // com.yy.im.parse.b
    public void b(@Nullable ImMessageDBBean r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        c0 r0 = ServiceManagerProxy.d();
        j r1 = null;
        if (r0 == null) goto L9;
        com.yy.appbase.service.o r2 = (com.yy.appbase.service.o) r0.U(com.yy.appbase.service.o.class);
        if (r2 == null) goto L9;
        j r3 = r2.Pk(ImMessageDBBean.class);
    L11:
        if ((r3 instanceof j) == false) goto L13;
        r1 = r3;
    L13:
        if (r1 == null) goto L16;
        r1.U(r4, true);
        return;
    L16:
        return;
    L9:
        r3 = null;
        goto L11
    }

    @Override // com.yy.im.parse.b
    public void c(@Nullable o r4, @Nullable String r5, @Nullable String r6, @Nullable String r7) {
        if (this.b == true) goto L13;
        if (r4 == null) goto L14;
        com.yy.appbase.push.t r0 = new com.yy.appbase.push.t();
        r0.e("256");
        r0.j(r7);
        r0.h(r4.h());
        r0.m(r4.b());
        r0.f(r6);
        if (TextUtils.isEmpty(r4.g()) == true) goto L8;
    L10:
        r0.l(r4.i());
        r0.c(r5);
    L11:
        r0.b(r4.a());
        NotificationManager.Instance.showNotification(this.a, r0);
        return;
    L8:
        if (TextUtils.isEmpty(r4.i()) == false) goto L10;
    L14:
        return;
    }

    @Override // com.yy.im.parse.b
    @Nullable
    public c0 getServiceManager() {
        return ServiceManagerProxy.d();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L12;
        Object r5 = r4.b;
        if ((r5 instanceof Boolean) == false) goto L13;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        this.b = ((Boolean) r5).booleanValue();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        if (r4.a != com.yy.framework.core.e.e) goto L7;
        r0 = true;
        goto L7
    }
}
