package com.joyy.hiyo.setting.security.password.ui.setpassword;

import com.joyy.hiyo.setting.security.password.Question;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
/* synthetic */ class SecurityQuestionPage$setData$2$1 extends FunctionReferenceImpl implements Function0<List<? extends Question>> {
    SecurityQuestionPage$setData$2$1(Object r8) {
        super(0, r8, SecurityQuestionPage.class, "currentQuestions", "currentQuestions()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ List<? extends Question> invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final List<? extends Question> invoke2() {
        return SecurityQuestionPage.lc((SecurityQuestionPage) this.receiver);
    }
}
