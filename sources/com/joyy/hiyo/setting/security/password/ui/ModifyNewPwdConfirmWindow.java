package com.joyy.hiyo.setting.security.password.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.joyy.hiyo.setting.security.password.ui.setpassword.BasePasswordWindow;
import com.joyy.hiyo.setting.security.password.ui.setpassword.PasswordPage;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ModifyNewPwdConfirmWindow extends BasePasswordWindow {

    @NotNull
    private final String b;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.password.ui.ModifyNewPwdConfirmWindow$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0587a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C0587a(Function1 r1) {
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
            r4.d(ISecurityPasswordService.class, new C0587a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public ModifyNewPwdConfirmWindow(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "pwd");
        super("ModifyNewPwdConfirm", null, null, null, 14, null);
        this.b = r9;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        final PasswordPage r10 = new PasswordPage(r0, null, 2, null);
        r10.setTips(R.string.account_security_set_pwd_input_new_pwd_confirm);
        r10.setNext(new AnonymousClass1(this, r10));
        getBaseLayer().addView(r10);
    }

    public static final /* synthetic */ void Cc(ModifyNewPwdConfirmWindow r0, String r1, PasswordPage r2) {
        r0.Ec(r1, r2);
    }

    private final void Ec(final String r2, final PasswordPage r3) {
        ServiceManagerProxy.b(new a(new ModifyNewPwdConfirmWindow$modifyPwd$1(r2, r3)));
    }

    @NotNull
    public final String getPwd() {
        return this.b;
    }
}
