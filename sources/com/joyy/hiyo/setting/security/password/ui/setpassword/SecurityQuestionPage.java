package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.joyy.hiyo.setting.security.password.Question;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.span.ChainSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class SecurityQuestionPage extends YYFrameLayout {

    @NotNull
    private final com.joyy.hido.setting.databinding.z a;

    @Nullable
    private Function1<? super List<Question>, Unit> b;

    @NotNull
    private Function1<? super List<Question>, Boolean> c;
    private boolean d;

    @JvmOverloads
    public SecurityQuestionPage(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.joyy.hido.setting.databinding.z r7 = com.joyy.hido.setting.databinding.z.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Acc…QuestionBinding::inflate)");
        this.a = r7;
        this.c = SecurityQuestionPage$isBtnEnable$1.INSTANCE;
        this.d = true;
        String r8 = x0.k(R.string.account_security_set_question_tips);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.accou…curity_set_question_tips)");
        setTopTips(r8);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = com.joyy.hido.setting.databinding.z.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ SecurityQuestionPage(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void gc(SecurityQuestionPage r0, View r1) {
        uc(r0, r1);
    }

    public static /* synthetic */ void hc(View r0) {
        setHelpCenterVisible$lambda$3(r0);
    }

    public static final /* synthetic */ void jc(SecurityQuestionPage r0, List r1) {
        r0.mc(r1);
    }

    public static final /* synthetic */ List lc(SecurityQuestionPage r0) {
        return r0.pc();
    }

    private final void mc(List<Question> r3) {
        boolean r4 = this.c.invoke(r3).booleanValue();
        this.a.b.setEnabled(r4);
        com.yy.base.logger.m.l("SecurityQuestionPage", "checkBtnEnable: " + r4, new Object[0]);
    }

    private final List<Question> pc() {
        YYLinearLayout r0 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.questionList");
        return kotlin.sequences.k.C(kotlin.sequences.k.y(com.yy.weight.extensions.l.b(r0), SecurityQuestionPage$currentQuestions$1.INSTANCE));
    }

    private static final void setHelpCenterVisible$lambda$3(View r0) {
        ((com.joyy.hiyo.setting.security.password.b) ServiceManagerProxy.getService(com.joyy.hiyo.setting.security.password.b.class)).Re();
    }

    private static final void uc(SecurityQuestionPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function1<? super List<Question>, Unit> r2 = r0.b;
        if (r2 == null) goto L6;
        r2.invoke(r0.pc());
        return;
    }

    @Nullable
    public final Function1<List<Question>, Unit> getOnNextClick() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void qc(@NotNull s r9, @NotNull String r10, @NotNull List<Question> r11) {
        Intrinsics.checkNotNullParameter(r9, "pageType");
        Intrinsics.checkNotNullParameter(r10, "title");
        Intrinsics.checkNotNullParameter(r11, "questionList");
        com.yy.base.logger.m.l("AccountSecurity.SecurityQuestionPage", "setData: pageType=" + r9 + ", title=" + r10 + ", questionList=" + r11, new Object[0]);
        this.a.f.setLeftTitle(r10);
        this.a.d.removeAllViews();
        ArrayList r12 = new ArrayList(kotlin.collections.r.w(r11, 10));
        Iterator<T> r13 = r11.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        r12.add(Question.copy$default((Question) r13.next(), null, null, null, null, 15, null));
        goto L4
    L6:
        Iterator r14 = r12.iterator();
    L8:
        if (r14.hasNext() == false) goto L10;
        Question r15 = (Question) r14.next();
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        QuestionAndAnswerItem r1 = new QuestionAndAnswerItem(r2, null, 2, 0 == true ? 1 : 0);
        r1.Ac(r15, r9, new SecurityQuestionPage$setData$2$1(this), new SecurityQuestionPage$setData$2$2(this, r9, r0, r15));
        this.a.d.addView(r1);
        goto L8
    L10:
        this.a.b.setOnClickListener(new t(this));
    }

    public final void setBtnEnable(@NotNull Function1<? super List<Question>, Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void setDoneBtn(boolean r2) {
        this.d = r2;
        YYTextView r0 = this.a.b;
        if (r2 == false) goto L5;
        int r3 = R.string.edit_done;
    L6:
        r0.setText(x0.k(r3));
        return;
    L5:
        r3 = R.string.login_phone_window_next_btn;
        goto L6
    }

    public final void setHelpCenterVisible(boolean r3) {
        YYTextView r0 = this.a.c;
        if (r3 == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        this.a.c.getPaint().setUnderlineText(r3);
        this.a.c.setOnClickListener(new u());
        return;
    L5:
        r1 = 8;
        goto L6
    }

    public final void setOnNextClick(@Nullable Function1<? super List<Question>, Unit> r1) {
        this.b = r1;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void setTopTips(@NotNull String r13) {
        Intrinsics.checkNotNullParameter(r13, "tips");
        int r0 = r13.length();
        int r2 = 0;
    L3:
        int r4 = -1;
        if (r2 >= r0) goto L12;
        if (r13.charAt(r2) != '#') goto L8;
        boolean r6 = true;
    L9:
        if (r6 == true) goto L13;
        r2 = r2 + 1;
    L13:
        int r1 = r13.length() - 1;
        if (r1 < 0) goto L24;
    L15:
        int r7 = r1 - 1;
        if (r13.charAt(r1) != '#') goto L18;
        boolean r8 = true;
    L19:
        if (r8 == true) goto L20;
        if (r7 < 0) goto L24;
        r1 = r7;
        goto L15
    L20:
        r4 = r1;
        goto L24
    L18:
        r8 = false;
    L24:
        int r5 = r4 - 1;
        CharSequence r14 = r13;
        r14 = r13;
        if (r2 < 0) goto L28;
        if (r5 < 0) goto L28;
        SpannableString r15 = SpannableString.valueOf(kotlin.text.h.J(r13, "#", "", false, 4, null));
        Intrinsics.checkNotNullExpressionValue(r15, "valueOf(this)");
        r15.setSpan(new ForegroundColorSpan(-16640), r2, r5, 33);
        r15.setSpan(new ChainSpan.ClickSpan(AnonymousClass1.INSTANCE, true, -16640), r2, r5, 33);
        this.a.g.setMovementMethod(LinkMovementMethod.getInstance());
        r14 = r15;
    L28:
        this.a.g.setText(r14);
        return;
    L8:
        r6 = false;
        goto L9
    L12:
        r2 = -1;
        goto L13
    }
}
