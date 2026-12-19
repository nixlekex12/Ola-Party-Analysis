package com.yy.hiyo.app.handleintent;

import android.content.Intent;
import android.net.Uri;
import com.yy.appbase.growth.l;
import com.yy.appbase.permission.helper.e;
import com.yy.appbase.permission.helper.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.b1;
import com.yy.base.utils.w1;
import com.yy.framework.core.v;
import com.yy.hiyo.app.ServiceManager;
import com.yy.hiyo.share.base.c;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class HandleIntent {

    @NotNull
    public static final HandleIntent a = null;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.app.handleintent.HandleIntent$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1034a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C1034a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(c.class, new C1034a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public static final class b extends j {
        final /* synthetic */ Uri a;

        b(Uri r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            HandleIntent.c(HandleIntent.a, this.a);
        }
    }

    static {
        a = new HandleIntent();
    }

    private HandleIntent() {
    }

    public static /* synthetic */ void a(Uri r0) {
        j(r0);
    }

    public static final /* synthetic */ ShareData b(HandleIntent r0, String r1, boolean r2) {
        return r0.e(r1, r2);
    }

    public static final /* synthetic */ void c(HandleIntent r0, Uri r1) {
        r0.i(r1);
    }

    public static final /* synthetic */ boolean d(HandleIntent r0) {
        return r0.l();
    }

    private final ShareData e(String r25, boolean r26) {
        HagoShareData.c r0 = HagoShareData.Companion;
        HagoShareData.a r15 = new HagoShareData.a(3, "image", com.yy.appbase.account.b.n(), "", "", "", "", "", r25, 0, null, null, null, null, null, null, 0, 0, 261632, null);
        r15.C(3);
        r15.L(r26);
        HagoShareData r1 = r15.a();
        ShareData r2 = ShareData.builder().d(r1).b();
        Intrinsics.checkNotNullExpressionValue(r2, "builder().hagoShareData(hagoShareData).build()");
        return r2;
    }

    private final ShareData f(String r25, boolean r26) {
        HagoShareData.c r0 = HagoShareData.Companion;
        HagoShareData.a r15 = new HagoShareData.a(4, "text", com.yy.appbase.account.b.n(), "", "", "", r25, "", "", 0, null, null, null, null, null, null, 0, 0, 261632, null);
        r15.C(2);
        r15.L(r26);
        HagoShareData r1 = r15.a();
        ShareData r2 = ShareData.builder().d(r1).b();
        Intrinsics.checkNotNullExpressionValue(r2, "builder().hagoShareData(hagoShareData).build()");
        return r2;
    }

    private final void h(Intent r6) {
        Uri r0 = (Uri) r6.getParcelableExtra("android.intent.extra.STREAM");
        String r7 = r6.getType();
        Intrinsics.e(r7);
        if (h.P(r7, "image/", false, 2, null) == true) goto L5;
        return;
    L5:
        if (com.yy.base.startup.a.g().i() != null) goto L7;
        return;
    L7:
        if (b1.c() == false) goto L9;
        i(r0);
        return;
    L9:
        e.e(com.yy.base.startup.a.g().i(), new b(r0));
    }

    private final void i(final Uri r2) {
        u.q(new com.yy.hiyo.app.handleintent.a(r2));
    }

    private static final void j(Uri r4) {
        String r5 = w1.U(r4);
        m.l("vanda", "handle send image path = " + r5, new Object[0]);
        c r0 = (c) ServiceManagerProxy.c().U(c.class);
        if (r0 == null) goto L5;
        HandleIntent r2 = a;
        Intrinsics.checkNotNullExpressionValue(r5, "realImageFilePath");
        r0.iu(13, r2.e(r5, r2.l()));
    L5:
        com.yy.hiyo.camera.base.c.a.f();
    }

    private final void k(Intent r5) {
        String r6 = r5.getStringExtra("android.intent.extra.TEXT");
        if (r6 == null) goto L9;
        c r0 = (c) ServiceManagerProxy.c().U(c.class);
        if (r0 == null) goto L7;
        HandleIntent r2 = a;
        r0.iu(13, r2.f(r6, r2.l()));
    L7:
        com.yy.hiyo.camera.base.c.a.h();
        return;
    }

    private final boolean l() {
        boolean r1 = ((c) ServiceManager.v().U(c.class)).Iw();
        if (r1 == false) goto L5;
        ((c) ServiceManager.v().U(c.class)).FA();
    L5:
        return r1;
    }

    public final void g(@Nullable Intent r6) {
        if (r6 == null) goto L5;
        String r1 = r6.getAction();
    L6:
        if (r1 == null) goto L39;
        int r2 = r1.hashCode();
        if (r2 == (-1173264947)) goto L23;
        if (r2 == (-1173171990)) goto L13;
        return;
    L13:
        if (r1.equals("android.intent.action.VIEW") == false) goto L50;
        String r7 = r6.getDataString();
        if (r7 == null) goto L40;
        v.r().e(l.M, r7);
        com.yy.hiyo.camera.base.c.a.k();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L41;
        h0 r3 = (h0) r0.U(h0.class);
        if (r3 == null) goto L42;
        r3.sw(r7, "");
        return;
    L42:
        return;
    L41:
        return;
    L40:
        return;
    L50:
        return;
    L23:
        if (r1.equals("android.intent.action.SEND") == true) goto L26;
        return;
    L26:
        if (r6.hasExtra("send_from_viewer") == false) goto L30;
        final String r8 = r6.getDataString();
        if (r8 == null) goto L44;
        ServiceManagerProxy.b(new a(new HandleIntent$handleIntent$2$1(r8)));
        return;
    L44:
        return;
    L30:
        String r4 = r6.getType();
        if (r4 != null) goto L33;
        return;
    L33:
        if (h.P(r4, "image/", false, 2, null) == false) goto L36;
        a.h(r6);
        return;
    L36:
        if (h.P(r4, "text/", false, 2, null) == false) goto L48;
        a.k(r6);
        return;
    L48:
        return;
    L39:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
