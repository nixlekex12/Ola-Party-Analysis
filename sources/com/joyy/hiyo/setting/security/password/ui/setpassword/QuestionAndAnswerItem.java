package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.app.DatePickerDialog;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.DatePicker;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.ViewCompat;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.joyy.hiyo.setting.security.password.Question;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class QuestionAndAnswerItem extends YYFrameLayout {

    @NotNull
    private final com.joyy.hido.setting.databinding.b0 a;
    private Question b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;
    private s d;

    @SourceDebugExtension
    public static final class a implements TextWatcher {
        final /* synthetic */ QuestionAndAnswerItem a;
        final /* synthetic */ Question b;
        final /* synthetic */ Question c;
        final /* synthetic */ Function1 d;

        public a(QuestionAndAnswerItem r1, Question r2, Question r3, Function1 r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r7) {
            s r0 = QuestionAndAnswerItem.mc(this.a);
            if (r0 != null) goto L5;
            Intrinsics.x("pageType");
            r0 = null;
        L5:
            boolean r1 = false;
            if (Intrinsics.c(r0, s.a.b) == false) goto L8;
            QuestionAndAnswerItem.qc(this.a, false);
        L8:
            String r2 = String.valueOf(r7);
            if (QuestionAndAnswerItem.pc(this.a) == true) goto L11;
        L19:
            this.c.setAnswer(r2);
        L20:
            this.c.setAnswer(String.valueOf(r7));
            this.d.invoke(this.c);
            return;
        L11:
            if (this.b.getAnswer().length() <= 0) goto L13;
            r1 = true;
        L13:
            if (r1 == false) goto L19;
            boolean r3 = Intrinsics.c(r2, this.b.getAnswer());
            this.c.setAnswerPassed(new Pair(Long.valueOf(System.currentTimeMillis()), Boolean.valueOf(r3)));
            Question r4 = this.c;
            if (r3 == true) goto L18;
            r2 = "";
        L18:
            r4.setAnswer(r2);
            goto L20
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    @JvmOverloads
    public QuestionAndAnswerItem(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.joyy.hido.setting.databinding.b0 r7 = com.joyy.hido.setting.databinding.b0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Que…ndAnswerBinding::inflate)");
        this.a = r7;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.joyy.hido.setting.databinding.b0.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ QuestionAndAnswerItem(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private static final void Bc(final Function0 r1, final QuestionAndAnswerItem r2, final Question r3, final s r4, final Function1 r5, View r6) {
        Intrinsics.checkNotNullParameter(r1, "$currentQuestions");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$question");
        Intrinsics.checkNotNullParameter(r4, "$pageType");
        Intrinsics.checkNotNullParameter(r5, "$onQuestionOrAnswerChanged");
        List<Question> r7 = kotlin.collections.r.X0((Collection) r1.invoke());
        kotlin.collections.r.H(r7, new QuestionAndAnswerItem$setData$1$1(r3));
        r2.Fc(r3, r7, new QuestionAndAnswerItem$setData$1$2(r2, r4, r1, r5));
    }

    private final void Cc(Question r12, final Function1<? super String, Unit> r13) {
        com.yy.base.logger.m.l("QuestionAndAnswerItem", "showDatePicker " + r12, new Object[0]);
        String r4 = r12.getAnswer();
        final String r14 = "-";
        List r0 = kotlin.text.h.J0(r4, new String[]{"-"}, false, 0, 6, null);
        int r8 = w.a((String) kotlin.collections.r.k0(r0, 0), Calendar.getInstance().get(1));
        int r1 = w.a((String) kotlin.collections.r.k0(r0, 1), Calendar.getInstance().get(2) + 1);
        new DatePickerDialog(getContext(), R.style.SecurityDatePickerStyle, new o(r13, r14), r8, r1 - 1, w.a((String) kotlin.collections.r.k0(r0, 2), Calendar.getInstance().get(5))).show();
    }

    private static final void Ec(Function1 r0, String r1, DatePicker r2, int r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r0, "$onChanged");
        Intrinsics.checkNotNullParameter(r1, "$splitBy");
        r0.invoke(r3 + r1 + (r4 + 1) + r1 + r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Fc(Question r5, List<Question> r6, final Function1<? super Question, Unit> r7) {
        com.yy.base.logger.m.l("QuestionAndAnswerItem", "showQuestionList question = " + r5, new Object[0]);
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        QuestionListPanel r0 = new QuestionListPanel(r1, null, 2, 0 == true ? 1 : 0);
        r0.pc(r5, r6, new QuestionAndAnswerItem$showQuestionList$1(r7));
        r0.show();
        r0.setOnDismiss(new QuestionAndAnswerItem$showQuestionList$2(this));
        ViewCompat.e(this.a.f).f(180.0f).i(400).j(new DecelerateInterpolator()).o();
    }

    public static /* synthetic */ void gc(Function1 r0, String r1, DatePicker r2, int r3, int r4, int r5) {
        Ec(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void hc(Function0 r0, QuestionAndAnswerItem r1, Question r2, s r3, Function1 r4, View r5) {
        Bc(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void jc(QuestionAndAnswerItem r0, Question r1, View r2) {
        wc(r0, r1, r2);
    }

    public static final /* synthetic */ com.joyy.hido.setting.databinding.b0 lc(QuestionAndAnswerItem r0) {
        return r0.a;
    }

    public static final /* synthetic */ s mc(QuestionAndAnswerItem r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean pc(QuestionAndAnswerItem r0) {
        return r0.xc();
    }

    public static final /* synthetic */ void qc(QuestionAndAnswerItem r0, boolean r1) {
        r0.setAnswerError(r1);
    }

    private final void setAnswerError(boolean r2) {
        YYTextView r0 = this.a.c;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 4;
        goto L6
    }

    private final void uc(final Question r4, Question r5, Function1<? super Question, Unit> r6) {
        if (xc() == false) goto L5;
        this.c.d(r4);
    L6:
        this.a.b.setText("");
        this.a.b.setHint(r4.getHint());
        if ((r4.getInputType() instanceof com.joyy.hiyo.setting.security.password.h.a) == false) goto L9;
        this.a.b.setFocusableInTouchMode(false);
        this.a.b.clearFocus();
        this.a.b.setOnClickListener(new n(this, r4));
    L10:
        AppCompatEditText r0 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.answer");
        r0.addTextChangedListener(new a(this, r5, r4, r6));
        return;
    L9:
        this.a.b.setOnClickListener(null);
        this.a.b.setFocusableInTouchMode(true);
        goto L10
    L5:
        setAnswerError(false);
        goto L6
    }

    private static final void wc(final QuestionAndAnswerItem r0, Question r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$question");
        r0.Cc(r1, new QuestionAndAnswerItem$initAnswer$1$1(r0));
    }

    private final boolean xc() {
        s r0 = this.d;
        s r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("pageType");
        r0 = null;
    L6:
        if ((r0 instanceof s.c) == false) goto L15;
        s r2 = this.d;
        if (r2 != null) goto L10;
        Intrinsics.x("pageType");
    L12:
        if (r1.a() == true) goto L29;
    L25:
        return true;
    L29:
        return false;
    L10:
        r1 = r2;
        goto L12
    L15:
        if ((r0 instanceof s.b) == false) goto L24;
        s r3 = this.d;
        if (r3 != null) goto L19;
        Intrinsics.x("pageType");
    L21:
        if (r1.a() == false) goto L25;
        return false;
    L19:
        r1 = r3;
        goto L21
    L24:
        if ((r0 instanceof s.a) == true) goto L25;
        throw new NoWhenBranchMatchedException();
    }

    public final void Ac(@NotNull final Question r12, @NotNull final s r13, @NotNull final Function0<? extends List<Question>> r14, @NotNull final Function1<? super Question, Unit> r15) {
        Intrinsics.checkNotNullParameter(r12, "question");
        Intrinsics.checkNotNullParameter(r13, "pageType");
        Intrinsics.checkNotNullParameter(r14, "currentQuestions");
        Intrinsics.checkNotNullParameter(r15, "onQuestionOrAnswerChanged");
        com.yy.base.logger.m.l("QuestionAndAnswerItem", "setData pageType " + r13 + ", question = " + r12, new Object[0]);
        this.b = Question.copy$default(r12, null, null, null, "", 7, null);
        this.d = r13;
        Question r2 = null;
        if ((r12.getInputType() instanceof com.joyy.hiyo.setting.security.password.h.b) == false) goto L5;
        this.a.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(4), new f(r12.getDigits())});
        this.a.b.setKeyListener(DigitsKeyListener.getInstance(r12.getDigits()));
        this.a.b.setInputType(1);
    L6:
        this.a.d.setText(r12.getQuestion());
        RecycleImageView r0 = this.a.f;
        if (r13.a() == false) goto L9;
        int r3 = 0;
    L10:
        r0.setVisibility(r3);
        if (r13.a() == false) goto L13;
        this.a.d.setOnClickListener(new m(r14, this, r12, r13, r15));
        com.yy.weight.e.d(this.a.d, w0.d(15), 0, w0.d(35), 0);
    L14:
        Question r16 = this.b;
        if (r16 != null) goto L17;
        Intrinsics.x("uiQuestion");
    L18:
        uc(r2, r12, r15);
        return;
    L17:
        r2 = r16;
        goto L18
    L13:
        float r17 = 15;
        com.yy.weight.e.d(this.a.d, w0.d(r17), 0, w0.d(r17), 0);
        goto L14
    L9:
        r3 = 8;
        goto L10
    L5:
        this.a.b.setFilters(new InputFilter[0]);
        this.a.b.setKeyListener(null);
        goto L6
    }

    @NotNull
    public final Question getQuestion() {
        Question r0 = this.b;
        if (r0 != null) goto L6;
        Intrinsics.x("uiQuestion");
        return null;
    L6:
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "answerPassed", sourceClass = Question.class, thread = 1)
    public final void onAnswerPassedChanged(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Question r7 = this.b;
        if (r7 != null) goto L5;
        Intrinsics.x("uiQuestion");
        r7 = null;
    L5:
        Pair<Long, Boolean> r8 = r7.getAnswerPassed();
        long r0 = r8.component1().longValue();
        boolean r9 = r8.component2().booleanValue();
        com.yy.base.logger.m.l("QuestionAndAnswerItem", "onAnswerPassedChanged time = " + r0 + ", passed = " + r9, new Object[0]);
        if (r0 <= 0) goto L9;
        setAnswerError(!r9);
        return;
    }
}
