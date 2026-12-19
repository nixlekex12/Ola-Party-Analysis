package com.joyy.hiyo.setting.security.password.ui.setpassword;

import com.joyy.hiyo.setting.security.password.Question;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
final class SecurityQuestionPage$setData$2$2 extends Lambda implements Function1<Question, Unit> {
    final /* synthetic */ Ref$ObjectRef<Runnable> $hiidoDelayTask;
    final /* synthetic */ Question $it;
    final /* synthetic */ s $pageType;
    final /* synthetic */ SecurityQuestionPage this$0;

    SecurityQuestionPage$setData$2$2(SecurityQuestionPage r1, s r2, Ref$ObjectRef<Runnable> r3, Question r4) {
        this.this$0 = r1;
        this.$pageType = r2;
        this.$hiidoDelayTask = r3;
        this.$it = r4;
        super(1);
    }

    public static /* synthetic */ void a(Question r0, Question r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(Question r3, Question r4) {
        Intrinsics.checkNotNullParameter(r3, "$answer");
        Intrinsics.checkNotNullParameter(r4, "$it");
        Pair[] r0 = new Pair[2];
        r0[0] = kotlin.o.a("question_id", r3.getId());
        if (Intrinsics.c(r4.getAnswer(), r3.getAnswer()) == false) goto L5;
        String r5 = "1";
    L6:
        r0[1] = kotlin.o.a("securitypasswordset_questionverify_result", r5);
        com.joyy.hiyo.setting.a.a("securitypasswordset_questionverify_pg_result", r0);
        return;
    L5:
        r5 = "0";
        goto L6
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Question r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.joyy.hiyo.setting.security.password.ui.setpassword.v, java.lang.Runnable] */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull final Question r5) {
        Intrinsics.checkNotNullParameter(r5, "answer");
        SecurityQuestionPage r0 = this.this$0;
        SecurityQuestionPage.jc(r0, SecurityQuestionPage.lc(r0));
        s r1 = this.$pageType;
        if ((r1 instanceof s.c) == true) goto L5;
        return;
    L5:
        if (r1.a() == false) goto L7;
        return;
    L7:
        if (r5.getAnswer().length() <= 0) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L19;
        com.yy.base.taskexecutor.u.Y(this.$hiidoDelayTask.element);
        final Question r3 = this.$it;
        ?? r4 = new v(r5, r3);
        this.$hiidoDelayTask.element = r4;
        if (r5.getAnswer().length() == this.$it.getAnswer().length()) goto L14;
        long r6 = 10000;
    L15:
        com.yy.base.taskexecutor.u.X(r4, r6);
        return;
    L14:
        r6 = 4000;
        goto L15
    L19:
        return;
    L9:
        r2 = false;
        goto L10
    }
}
