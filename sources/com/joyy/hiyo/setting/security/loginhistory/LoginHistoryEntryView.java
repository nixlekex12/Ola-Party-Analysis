package com.joyy.hiyo.setting.security.loginhistory;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.joyy.hido.setting.databinding.f0;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.joyy.hiyo.setting.security.password.SecurityPasswordData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.security.setting.g;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class LoginHistoryEntryView extends YYLinearLayout {

    @NotNull
    private final f0 a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.loginhistory.LoginHistoryEntryView$1, reason: invalid class name */
    @SourceDebugExtension
    static final class AnonymousClass1 extends Lambda implements Function1<ISecurityPasswordService, Unit> {
        final /* synthetic */ LoginHistoryEntryView this$0;

        AnonymousClass1(LoginHistoryEntryView r1) {
            this.this$0 = r1;
            super(1);
        }

        public static /* synthetic */ void a(View r0) {
            invoke$lambda$0(r0);
        }

        private static final void invoke$lambda$0(View r2) {
            ((g) ServiceManagerProxy.getService(g.class)).rC();
            com.joyy.hiyo.setting.a.b("securitycenter_pg_history_login_click", null, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ISecurityPasswordService r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull ISecurityPasswordService r2) {
            Intrinsics.checkNotNullParameter(r2, "$this$serviceOf");
            LoginHistoryEntryView.r(this.this$0).d(r2.M());
            this.this$0.setOnClickListener(new b());
        }
    }

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.loginhistory.LoginHistoryEntryView$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0581a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C0581a(Function1 r1) {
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
            r4.d(ISecurityPasswordService.class, new C0581a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @JvmOverloads
    public LoginHistoryEntryView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        f0 r7 = f0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Sim…EntryRowBinding::inflate)");
        this.a = r7;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        setOrientation(0);
        setBackgroundResource(R.drawable.setting_item_selector);
        float r0 = 15;
        setPadding(w0.d(r0), 0, w0.d(r0), 0);
        setGravity(16);
        r7.b.setText(x0.k(R.string.account_security_login_history));
        ServiceManagerProxy.b(new a(new AnonymousClass1(this)));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = f0.b(r8, this);
        goto L7
    }

    @KvoMethodAnnotation(name = "isSecurityPasswordEnable", sourceClass = SecurityPasswordData.class, thread = 1)
    private final void onSecurityPasswordEnableChanged(com.yy.base.event.kvo.b r4) {
        int r0 = 0;
        m.l("LoginHistoryEntryView", "onSecurityPasswordEnableChanged isSecurityPasswordEnable " + r4.o(), new Object[0]);
        if (com.yy.appbase.account.b.r() == false) goto L6;
        r0 = 8;
    L6:
        setVisibility(r0);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a r(LoginHistoryEntryView r0) {
        return r0.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
