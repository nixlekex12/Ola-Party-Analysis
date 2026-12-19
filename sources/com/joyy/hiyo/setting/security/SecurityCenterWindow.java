package com.joyy.hiyo.setting.security;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.joyy.hido.setting.databinding.g0;
import com.yy.appbase.service.EmptyWindow;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.extension.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class SecurityCenterWindow extends EmptyWindow {

    @NotNull
    private final g0 b;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.SecurityCenterWindow$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0571a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C0571a(Function1 r1) {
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
            r4.d(com.joyy.hiyo.setting.security.delaccount.service.a.class, new C0571a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public SecurityCenterWindow() {
        super("SecurityCenter", null, null, null, 14, null);
        ViewGroup r1 = getBaseLayer();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r3 = true;
        LayoutInflater r5 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r1 == null) goto L6;
        boolean r6 = true;
    L7:
        g0 r0 = g0.c(r5, r1, r6);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(baseLayer…tyCenterBinding::inflate)");
        this.b = r0;
        ServiceManagerProxy.b(new a(new AnonymousClass1(this)));
        return;
    L6:
        r6 = false;
    L9:
        e = move-exception;
        c.b.a(r2, e);
        LayoutInflater r4 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        if (r1 != null) goto L14;
        r3 = false;
    L14:
        r0 = g0.c(r4, r1, r3);
        goto L15
    }

    @NotNull
    public final g0 getBinding() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        com.joyy.hiyo.setting.a.b("securitycenter_pg_show", null, 2, null);
    }
}
