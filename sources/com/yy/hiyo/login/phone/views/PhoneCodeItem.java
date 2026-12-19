package com.yy.hiyo.login.phone.views;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.phone.windows.u;
import com.yy.hiyo.login.phone.windows.v;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PhoneCodeItem extends YYConstraintLayout implements com.yy.hiyo.login.phone.a {

    @NotNull
    public static final a m = null;

    @NotNull
    private View d;
    private YYEditText f;
    private YYTextView g;
    private YYTextView h;
    private YYView i;

    @Nullable
    private com.yy.hiyo.login.phone.b j;

    @NotNull
    private final j k;

    @NotNull
    private final j l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ Function1<Boolean, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Boolean, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r2) {
            this.a.invoke(Boolean.valueOf(r2));
        }
    }

    static {
        m = new a(null);
    }

    @JvmOverloads
    public PhoneCodeItem(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PhoneCodeItem(@NotNull Context r8, @Nullable AttributeSet r9, int r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, r9, r10);
        LazyThreadSafetyMode r11 = LazyThreadSafetyMode.NONE;
        this.k = k.a(r11, new PhoneCodeItem$mCodeWatcher$2(this));
        this.l = k.a(r11, new PhoneCodeItem$mSendCodeShakeAnim$2(this));
        View.inflate(getContext(), R.layout.layout_phone_code_item, this);
        View r12 = findViewById(R.id.codeBodyCl);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.codeBodyCl)");
        this.d = r12;
        View r13 = findViewById(R.id.codeInputEt);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.codeInputEt)");
        YYEditText r14 = (YYEditText) r13;
        this.f = r14;
        YYEditText r15 = null;
        if (r14 != null) goto L5;
        Intrinsics.x("mCodeEt");
        r14 = null;
    L5:
        r14.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        YYEditText r16 = this.f;
        if (r16 != null) goto L8;
        Intrinsics.x("mCodeEt");
        r16 = null;
    L8:
        float r2 = r16.getTextSize();
        boolean r4 = true;
        if (r16.getText() == null) goto L22;
        Editable r3 = r16.getText();
        Intrinsics.checkNotNullExpressionValue(r3, "text");
        if (r3.length() <= 0) goto L13;
        boolean r5 = true;
    L14:
        if (r5 == false) goto L22;
        if (r2 == 22.0f) goto L19;
        r4 = false;
    L19:
        if (r4 == true) goto L27;
        r16.setTextSize(22.0f);
    L27:
        View r17 = findViewById(R.id.codeBtn);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.codeBtn)");
        YYTextView r18 = (YYTextView) r17;
        this.g = r18;
        if (r18 != null) goto L30;
        Intrinsics.x("mCodeBtn");
        r18 = null;
    L30:
        r18.setTypeface(Typeface.DEFAULT_BOLD);
        View r19 = findViewById(R.id.codeNoticeTv);
        Intrinsics.checkNotNullExpressionValue(r19, "findViewById(R.id.codeNoticeTv)");
        this.h = (YYTextView) r19;
        View r20 = findViewById(R.id.codeLine);
        Intrinsics.checkNotNullExpressionValue(r20, "findViewById(R.id.codeLine)");
        this.i = (YYView) r20;
        if (com.yy.appbase.util.c.c() == true) goto L39;
        YYEditText r21 = this.f;
        if (r21 != null) goto L35;
        Intrinsics.x("mCodeEt");
        r21 = null;
    L35:
        r21.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
        YYEditText r22 = this.f;
        if (r22 != null) goto L38;
        Intrinsics.x("mCodeEt");
        r22 = null;
    L38:
        r22.setInputType(2);
    L44:
        if (Build.VERSION.SDK_INT < 26) goto L51;
        YYEditText r23 = this.f;
        if (r23 != null) goto L48;
        Intrinsics.x("mCodeEt");
    L49:
        r15.setAutofillHints(new String[]{"smsOTPCode"});
        return;
    L48:
        r15 = r23;
        goto L49
    L51:
        return;
    L39:
        YYEditText r24 = this.f;
        if (r24 != null) goto L42;
        Intrinsics.x("mCodeEt");
        r24 = null;
    L42:
        r24.setFilters(com.yy.appbase.util.c.b());
        goto L44
    L13:
        r5 = false;
    L22:
        if (r2 == 17.0f) goto L25;
        r4 = false;
    L25:
        if (r4 == true) goto L27;
        r16.setTextSize(17.0f);
        goto L27
    }

    public /* synthetic */ PhoneCodeItem(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void J3(PhoneCodeItem r0, boolean r1, CharSequence r2, View.OnClickListener r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.H3(r1, r2, r3);
    }

    private final v getMCodeWatcher() {
        return (v) this.k.getValue();
    }

    private final u getMSendCodeShakeAnim() {
        Object r0 = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mSendCodeShakeAnim>(...)");
        return (u) r0;
    }

    public static final /* synthetic */ YYTextView r3(PhoneCodeItem r0) {
        return r0.g;
    }

    public static final /* synthetic */ YYEditText s3(PhoneCodeItem r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.login.phone.b t3(PhoneCodeItem r0) {
        return r0.j;
    }

    public final void B3(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "onComplete");
        z3(new b(r2));
    }

    public final void C3() {
        YYTextView r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("mCodeBtn");
        r0 = null;
    L5:
        r0.performClick();
    }

    public final void D3(@Nullable CharSequence r7) {
        J3(this, false, r7, null, 4, null);
    }

    public final void H3(boolean r6, @Nullable CharSequence r7, @Nullable View.OnClickListener r8) {
        if (r7 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        v3();
        return;
    L12:
        YYTextView r3 = this.h;
        YYView r4 = null;
        if (r3 != null) goto L15;
        Intrinsics.x("mNoticeTv");
        r3 = null;
    L15:
        com.yy.weight.extensions.k.Y(r3);
        YYTextView r5 = this.h;
        if (r5 != null) goto L18;
        Intrinsics.x("mNoticeTv");
        r5 = null;
    L18:
        r5.setText(r7);
        YYTextView r9 = this.h;
        if (r9 != null) goto L21;
        Intrinsics.x("mNoticeTv");
        r9 = null;
    L21:
        r9.setOnClickListener(r8);
        if (r6 == false) goto L31;
        YYTextView r10 = this.h;
        if (r10 != null) goto L26;
        Intrinsics.x("mNoticeTv");
        r10 = null;
    L26:
        r10.setTextColor(x0.b(R.color.red_ff4a6d));
        YYView r11 = this.i;
        if (r11 != null) goto L29;
        Intrinsics.x("mLineView");
    L30:
        r4.setBackgroundColor(x0.b(R.color.red_ff4a6d));
        this.d.setEnabled(false);
        return;
    L29:
        r4 = r11;
        goto L30
    L31:
        YYTextView r12 = this.h;
        if (r12 != null) goto L34;
        Intrinsics.x("mNoticeTv");
        r12 = null;
    L34:
        r12.setTextColor(x0.b(R.color.color_999999));
        YYView r13 = this.i;
        if (r13 != null) goto L37;
        Intrinsics.x("mLineView");
    L38:
        r4.setBackgroundColor(x0.b(R.color.login_line_color));
        this.d.setEnabled(true);
        return;
    L37:
        r4 = r13;
        goto L38
    L5:
        if (r7.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @Override // com.yy.hiyo.login.phone.a
    public boolean O(@NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        YYEditText r0 = this.f;
        YYEditText r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mCodeEt");
        r0 = null;
    L5:
        boolean r2 = r0.requestFocus();
        YYEditText r3 = this.f;
        if (r3 != null) goto L8;
        Intrinsics.x("mCodeEt");
        r3 = null;
    L8:
        YYEditText r4 = this.f;
        if (r4 != null) goto L11;
        Intrinsics.x("mCodeEt");
        r4 = null;
    L11:
        r3.setSelection(r4.getText().length());
        if (r2 == true) goto L14;
    L20:
        return r2;
    L14:
        if ((r6 instanceof Activity) == false) goto L20;
        Activity r7 = (Activity) r6;
        YYEditText r5 = this.f;
        if (r5 != null) goto L18;
        Intrinsics.x("mCodeEt");
    L19:
        a0.c(r7, r1);
        goto L20
    L18:
        r1 = r5;
        goto L19
    }

    @NotNull
    public final String getCode() {
        YYEditText r0 = this.f;
        if (r0 != null) goto L6;
        Intrinsics.x("mCodeEt");
        r0 = null;
    L6:
        return r0.getText().toString();
    }

    @NotNull
    public final String getCodeFormat() {
        YYEditText r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("mCodeEt");
        r0 = null;
    L5:
        String r1 = com.yy.appbase.util.c.f(r0.getText().toString());
        Intrinsics.checkNotNullExpressionValue(r1, "transformArToNormalNumIn…(mCodeEt.text.toString())");
        return r1;
    }

    @NotNull
    public final YYTextView getNoticeView() {
        YYTextView r0 = this.h;
        if (r0 != null) goto L6;
        Intrinsics.x("mNoticeTv");
        return null;
    L6:
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        YYEditText r0 = this.f;
        YYEditText r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mCodeEt");
        r0 = null;
    L5:
        r0.addTextChangedListener(getMCodeWatcher());
        YYEditText r2 = this.f;
        if (r2 != null) goto L8;
        Intrinsics.x("mCodeEt");
    L9:
        float r3 = r1.getTextSize();
        boolean r5 = true;
        if (r1.getText() == null) goto L23;
        Editable r4 = r1.getText();
        Intrinsics.checkNotNullExpressionValue(r4, "text");
        if (r4.length() <= 0) goto L14;
        boolean r6 = true;
    L15:
        if (r6 == false) goto L23;
        if (r3 == 22.0f) goto L20;
        r5 = false;
    L20:
        if (r5 == true) goto L29;
        r1.setTextSize(22.0f);
        return;
    L29:
        return;
    L14:
        r6 = false;
    L23:
        if (r3 == 17.0f) goto L26;
        r5 = false;
    L26:
        if (r5 == true) goto L31;
        r1.setTextSize(17.0f);
        return;
    L31:
        return;
    L8:
        r1 = r2;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        YYEditText r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("mCodeEt");
        r0 = null;
    L5:
        r0.removeTextChangedListener(getMCodeWatcher());
        getMSendCodeShakeAnim().n(false);
    }

    public final void setButtonContent(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        YYTextView r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("mCodeBtn");
        r0 = null;
    L5:
        r0.setText(r2);
    }

    public final void setCode(@Nullable String r4) {
        YYEditText r0 = this.f;
        YYEditText r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mCodeEt");
        r0 = null;
    L5:
        r0.setText(com.yy.appbase.util.c.h(r4));
        YYEditText r5 = this.f;
        if (r5 != null) goto L8;
        Intrinsics.x("mCodeEt");
        r5 = null;
    L8:
        YYEditText r2 = this.f;
        if (r2 != null) goto L11;
        Intrinsics.x("mCodeEt");
    L12:
        r5.setSelection(r1.getText().length());
        return;
    L11:
        r1 = r2;
        goto L12
    }

    public final void setCodeBtnClick(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        YYTextView r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("mCodeBtn");
        r0 = null;
    L5:
        r0.setOnClickListener(r2);
    }

    public final void setCodeBtnEnable(boolean r2) {
        YYTextView r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("mCodeBtn");
        r0 = null;
    L5:
        r0.setEnabled(r2);
        if (r2 == false) goto L8;
        getMSendCodeShakeAnim().l();
        return;
    L8:
        getMSendCodeShakeAnim().n(true);
    }

    public final void setCodeIfNeed(@Nullable String r2) {
        YYEditText r0 = this.f;
        if (r0 != null) goto L6;
        Intrinsics.x("mCodeEt");
        r0 = null;
    L6:
        if (TextUtils.isEmpty(r0.getText()) == true) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        setCode(r2);
        return;
    }

    public final void setHint(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        YYEditText r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("mCodeEt");
        r0 = null;
    L5:
        r0.setHint(r2);
    }

    public final void setOnEditorActionListener(@NotNull TextView.OnEditorActionListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        YYEditText r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("mCodeEt");
        r0 = null;
    L5:
        r0.setOnEditorActionListener(r2);
    }

    public final void u3() {
        YYEditText r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("mCodeEt");
        r0 = null;
    L5:
        f.b(r0);
    }

    public final void v3() {
        YYTextView r0 = this.h;
        YYView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mNoticeTv");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.E(r0);
        YYView r2 = this.i;
        if (r2 != null) goto L8;
        Intrinsics.x("mLineView");
    L9:
        r1.setBackgroundColor(x0.b(R.color.login_line_color));
        this.d.setEnabled(true);
        return;
    L8:
        r1 = r2;
        goto L9
    }

    public final boolean w3() {
        YYTextView r0 = this.g;
        if (r0 != null) goto L6;
        Intrinsics.x("mCodeBtn");
        r0 = null;
    L6:
        return r0.isEnabled();
    }

    public boolean y3() {
        YYEditText r0 = this.f;
        if (r0 != null) goto L6;
        Intrinsics.x("mCodeEt");
        r0 = null;
    L6:
        return !TextUtils.isEmpty(r0.getText());
    }

    public void z3(@NotNull com.yy.hiyo.login.phone.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.j = r2;
    }
}
