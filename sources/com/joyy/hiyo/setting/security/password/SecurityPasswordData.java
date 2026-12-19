package com.joyy.hiyo.setting.security.password;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.login.security.setting.QuestionTypeInfo;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class SecurityPasswordData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "hasPassword")
    private boolean hasPassword;

    @KvoFieldAnnotation(name = "isSecurityPasswordEnable")
    private final boolean isSecurityPasswordEnable;

    @KvoFieldAnnotation(name = "myQuestionList")
    @NotNull
    private List<Question> myQuestionList;

    @KvoFieldAnnotation(name = "questionList")
    @NotNull
    private List<Question> questionList;

    @NotNull
    private final kotlin.j questionTypeInfo$delegate;

    @KvoFieldAnnotation(name = "securityToken")
    @NotNull
    private String securityToken;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public SecurityPasswordData() {
        this.questionList = kotlin.collections.r.m();
        this.myQuestionList = kotlin.collections.r.m();
        this.securityToken = "";
        this.questionTypeInfo$delegate = kotlin.k.b(SecurityPasswordData$questionTypeInfo$2.INSTANCE);
        this.isSecurityPasswordEnable = true;
    }

    public final boolean getHasPassword() {
        return this.hasPassword;
    }

    @NotNull
    public final List<Question> getMyQuestionList() {
        return this.myQuestionList;
    }

    @NotNull
    public final List<Question> getQuestionList() {
        return this.questionList;
    }

    @NotNull
    public final Map<String, QuestionTypeInfo> getQuestionTypeInfo() {
        return (Map) this.questionTypeInfo$delegate.getValue();
    }

    @NotNull
    public final String getSecurityToken() {
        return this.securityToken;
    }

    public final boolean isSecurityPasswordEnable() {
        return this.isSecurityPasswordEnable;
    }

    public final void setHasPassword(boolean r2) {
        setValue("hasPassword", Boolean.valueOf(r2));
    }

    public final void setMyQuestionList(@NotNull List<Question> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("myQuestionList", r2);
    }

    public final void setQuestionList(@NotNull List<Question> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("questionList", r2);
    }

    public final void setSecurityToken(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("securityToken", r2);
    }
}
