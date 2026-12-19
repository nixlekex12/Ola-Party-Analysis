package com.joyy.hiyo.setting.security.password;

import com.google.gson.annotations.SerializedName;
import com.live.party.R;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.security.setting.QuestionTypeInfo;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class Question extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String answer;

    @KvoFieldAnnotation(name = "answerPassed")
    @NotNull
    private Pair<Long, Boolean> answerPassed;

    @SerializedName("id")
    @NotNull
    private final String id;

    @NotNull
    private final kotlin.j inputType$delegate;

    @SerializedName("question")
    @NotNull
    private final String question;

    @SerializedName("type")
    @NotNull
    private final String type;

    @NotNull
    private final kotlin.j typeInfo$delegate;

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

    public Question() {
        this(null, null, null, null, 15, null);
    }

    public Question(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "question");
        Intrinsics.checkNotNullParameter(r4, "type");
        Intrinsics.checkNotNullParameter(r5, "answer");
        this.id = r2;
        this.question = r3;
        this.type = r4;
        this.answer = r5;
        this.typeInfo$delegate = kotlin.k.b(new Question$typeInfo$2(this));
        this.inputType$delegate = kotlin.k.b(new Question$inputType$2(this));
        this.answerPassed = new Pair(0L, Boolean.FALSE);
    }

    public /* synthetic */ Question(String r2, String r3, String r4, String r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = "";
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = "";
    L12:
        if ((r6 & 8) == 0) goto L14;
        r5 = "";
    L14:
        this(r2, r3, r4, r5);
    }

    public static /* synthetic */ Question copy$default(Question r0, String r1, String r2, String r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.id;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.question;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.type;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.answer;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    private final QuestionTypeInfo getTypeInfo() {
        return (QuestionTypeInfo) this.typeInfo$delegate.getValue();
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.question;
    }

    @NotNull
    public final String component3() {
        return this.type;
    }

    @NotNull
    public final String component4() {
        return this.answer;
    }

    @NotNull
    public final Question copy(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "question");
        Intrinsics.checkNotNullParameter(r4, "type");
        Intrinsics.checkNotNullParameter(r5, "answer");
        return new Question(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Question) == true) goto L8;
        return false;
    L8:
        Question r6 = (Question) r5;
        if (Intrinsics.c(this.id, r6.id) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.question, r6.question) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.type, r6.type) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.answer, r6.answer) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final String getAnswer() {
        return this.answer;
    }

    @NotNull
    public final Pair<Long, Boolean> getAnswerPassed() {
        return this.answerPassed;
    }

    @NotNull
    public final String getDigits() {
        if ((getInputType() instanceof h.b) == true) goto L5;
        return "";
    L5:
        if (getTypeInfo().getDigits().length() <= 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == true) goto L13;
        return "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    L13:
        return getTypeInfo().getDigits();
    L7:
        r0 = false;
        goto L8
    }

    @NotNull
    public final String getHint() {
        String r0 = getTypeInfo().getTips();
        if (r0.length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L8;
        return r0;
    L8:
        if ((getInputType() instanceof h.a) == false) goto L10;
        int r2 = R.string.account_security_question_hint_date_default;
    L11:
        String r3 = x0.k(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "if (inputType is Questio…nt_default)\n            }");
        return r3;
    L10:
        r2 = R.string.account_security_question_hint_default;
        goto L11
    L5:
        r1 = false;
        goto L6
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final h getInputType() {
        return (h) this.inputType$delegate.getValue();
    }

    @NotNull
    public final String getQuestion() {
        return this.question;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.question.hashCode()) * 31) + this.type.hashCode()) * 31) + this.answer.hashCode();
    }

    public final boolean isAnswerValid() {
        boolean r1 = true;
        if ((getInputType() instanceof h.b) == false) goto L18;
        if (this.answer.length() <= 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == false) goto L18;
        if (getTypeInfo().getRegex().length() > 0) goto L13;
        r1 = false;
    L13:
        if (r1 == false) goto L16;
        return Pattern.matches(getTypeInfo().getRegex(), this.answer);
    L16:
        return Pattern.matches("^[a-zA-Z\\d]{4}$", this.answer);
    L7:
        r0 = false;
    L18:
        if (this.answer.length() > 0) goto L23;
        return false;
    L23:
        return true;
    }

    public final void setAnswer(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.answer = r2;
    }

    public final void setAnswerPassed(@NotNull Pair<Long, Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("answerPassed", r2);
    }

    @NotNull
    public String toString() {
        return "Question(id='" + this.id + "', question='" + this.question + "', type='" + this.type + "', answer='" + this.answer + "', typeInfo=" + getTypeInfo() + ", inputType=" + getInputType() + ')';
    }
}
