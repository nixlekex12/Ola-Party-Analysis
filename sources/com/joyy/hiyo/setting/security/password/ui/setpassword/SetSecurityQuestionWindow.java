package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.annotation.SuppressLint;
import android.content.Context;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class SetSecurityQuestionWindow extends BasePasswordWindow {

    @NotNull
    private final String b;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.password.ui.setpassword.SetSecurityQuestionWindow$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0589a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C0589a(Function1 r1) {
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
            r4.d(ISecurityPasswordService.class, new C0589a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public SetSecurityQuestionWindow(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "password");
        super("SetSecurityQuestion", null, null, null, 14, null);
        this.b = r9;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        final SecurityQuestionPage r10 = new SecurityQuestionPage(r0, null, 2, null);
        r10.setDoneBtn(false);
        r10.setOnNextClick(new AnonymousClass1(this));
        r10.setBtnEnable(AnonymousClass2.INSTANCE);
        getBaseLayer().addView(r10);
        ServiceManagerProxy.b(new a(new AnonymousClass3(r10)));
        com.joyy.hiyo.setting.a.b("securitypasswordset_questionset_pg_show", null, 2, null);
    }

    public static final /* synthetic */ String Cc(SetSecurityQuestionWindow r0) {
        return r0.b;
    }
}
