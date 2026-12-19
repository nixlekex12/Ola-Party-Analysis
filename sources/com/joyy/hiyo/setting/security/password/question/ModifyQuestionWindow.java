package com.joyy.hiyo.setting.security.password.question;

import android.content.Context;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.joyy.hiyo.setting.security.password.Question;
import com.joyy.hiyo.setting.security.password.ui.setpassword.SecurityQuestionPage;
import com.yy.appbase.service.EmptyWindow;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class ModifyQuestionWindow extends EmptyWindow {

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.password.question.ModifyQuestionWindow$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0586a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C0586a(Function1 r1) {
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
            r4.d(ISecurityPasswordService.class, new C0586a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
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

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(ISecurityPasswordService.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public ModifyQuestionWindow() {
        super("ModifyQuestion", null, null, null, 14, null);
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        final SecurityQuestionPage r0 = new SecurityQuestionPage(r1, null, 2, null);
        r0.setDoneBtn(false);
        r0.setOnNextClick(new AnonymousClass1(this));
        r0.setBtnEnable(AnonymousClass2.INSTANCE);
        getBaseLayer().addView(r0);
        ServiceManagerProxy.b(new b(new AnonymousClass3(r0)));
    }

    public static final /* synthetic */ void Cc(ModifyQuestionWindow r0, List r1) {
        r0.Ec(r1);
    }

    private final void Ec(final List<Question> r2) {
        ServiceManagerProxy.b(new a(new ModifyQuestionWindow$modifyQuestion$1(r2)));
    }
}
