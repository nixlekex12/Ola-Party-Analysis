package com.yy.hiyo.login.phone.views;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.widget.TextView;
import androidx.appcompat.widget.j0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.phone.windows.v;
import java.util.regex.Pattern;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PhonePasswordItem extends YYConstraintLayout implements com.yy.hiyo.login.phone.a {

    @NotNull
    private static final a q = null;

    @NotNull
    private View d;
    private YYEditText f;
    private YYImageView g;
    private YYTextView h;
    private YYView i;

    @Nullable
    private com.yy.hiyo.login.phone.b j;
    private boolean k;
    private boolean l;

    @NotNull
    private final j m;

    @NotNull
    private Pattern n;

    @Nullable
    private CharSequence o;

    @NotNull
    private final com.yy.hiyo.login.phone.views.a p;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        q = new a(null);
    }

    @JvmOverloads
    public PhonePasswordItem(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PhonePasswordItem(@NotNull final Context r10, @Nullable AttributeSet r11, int r12) {
        Intrinsics.checkNotNullParameter(r10, "context");
        super(r10, r11, r12);
        boolean r13 = true;
        this.l = true;
        this.m = k.a(LazyThreadSafetyMode.NONE, new PhonePasswordItem$mPasswordWatcher$2(this));
        Pattern r14 = Pattern.compile("(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}");
        Intrinsics.checkNotNullExpressionValue(r14, "compile(\"(?=.*[A-Za-z])(?=.*\\\\d)[A-Za-z\\\\d]{8,}\")");
        this.n = r14;
        com.yy.hiyo.login.phone.views.a r15 = new com.yy.hiyo.login.phone.views.a(false);
        this.p = r15;
        View.inflate(getContext(), R.layout.layout_phone_password_item, this);
        View r1 = findViewById(R.id.pwdBodyCl);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.pwdBodyCl)");
        this.d = r1;
        View r2 = findViewById(R.id.pwdInputEt);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.pwdInputEt)");
        YYEditText r3 = (YYEditText) r2;
        this.f = r3;
        YYEditText r4 = null;
        if (r3 != null) goto L5;
        Intrinsics.x("mPasswordEt");
        r3 = null;
    L5:
        float r6 = r3.getTextSize();
        if (r3.getText() == null) goto L19;
        Editable r7 = r3.getText();
        Intrinsics.checkNotNullExpressionValue(r7, "text");
        if (r7.length() <= 0) goto L10;
        boolean r8 = true;
    L11:
        if (r8 == false) goto L19;
        if (r6 == 22.0f) goto L16;
        r13 = false;
    L16:
        if (r13 == true) goto L24;
        r3.setTextSize(22.0f);
    L24:
        View r16 = findViewById(R.id.pwdShowIv);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.pwdShowIv)");
        this.g = (YYImageView) r16;
        View r17 = findViewById(R.id.pwdNoticeTv);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.pwdNoticeTv)");
        this.h = (YYTextView) r17;
        View r18 = findViewById(R.id.pwdLine);
        Intrinsics.checkNotNullExpressionValue(r18, "findViewById(R.id.pwdLine)");
        this.i = (YYView) r18;
        YYImageView r19 = this.g;
        if (r19 != null) goto L27;
        Intrinsics.x("mDisplayBtn");
        r19 = null;
    L27:
        r19.setOnClickListener(new h(this));
        YYEditText r110 = this.f;
        if (r110 != null) goto L30;
        Intrinsics.x("mPasswordEt");
        r110 = null;
    L30:
        r110.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        YYEditText r111 = this.f;
        if (r111 != null) goto L33;
        Intrinsics.x("mPasswordEt");
        r111 = null;
    L33:
        r111.setTransformationMethod(r15);
        setPasswordVisible(false);
        y3();
        YYEditText r112 = this.f;
        if (r112 != null) goto L36;
        Intrinsics.x("mPasswordEt");
    L37:
        r4.setOnFocusChangeListener(new i(r10, this));
        return;
    L36:
        r4 = r112;
        goto L37
    L10:
        r8 = false;
    L19:
        if (r6 == 17.0f) goto L22;
        r13 = false;
    L22:
        if (r13 == true) goto L24;
        r3.setTextSize(17.0f);
        goto L24
    }

    public /* synthetic */ PhonePasswordItem(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final boolean H3() {
        return this.p.a();
    }

    public static /* synthetic */ void M3(PhonePasswordItem r0, boolean r1, CharSequence r2, View.OnClickListener r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.L3(r1, r2, r3);
    }

    private final v getMPasswordWatcher() {
        return (v) this.m.getValue();
    }

    public static /* synthetic */ void r3(Context r0, PhonePasswordItem r1, View r2, boolean r3) {
        u3(r0, r1, r2, r3);
    }

    public static /* synthetic */ void s3(PhonePasswordItem r0, View r1) {
        t3(r0, r1);
    }

    private final void setPasswordVisible(boolean r4) {
        this.p.b(r4);
        YYEditText r2 = null;
        if (r4 == false) goto L22;
        YYImageView r5 = this.g;
        if (r5 != null) goto L7;
        Intrinsics.x("mDisplayBtn");
        r5 = null;
    L7:
        r5.setImageResource(R.drawable.login_password_visibile_icon);
        YYEditText r6 = this.f;
        if (r6 != null) goto L10;
        Intrinsics.x("mPasswordEt");
        r6 = null;
    L10:
        r6.setTransformationMethod(this.p);
        YYEditText r7 = this.f;
        if (r7 != null) goto L13;
        Intrinsics.x("mPasswordEt");
        r7 = null;
    L13:
        YYEditText r0 = this.f;
        if (r0 != null) goto L16;
        Intrinsics.x("mPasswordEt");
        r0 = null;
    L16:
        r7.setText(r0.getText());
        YYEditText r8 = this.f;
        if (r8 != null) goto L19;
        Intrinsics.x("mPasswordEt");
        r8 = null;
    L19:
        YYEditText r1 = this.f;
        if (r1 == null) goto L39;
    L40:
        r8.setSelection(r1.getText().length());
        if (Build.VERSION.SDK_INT < 26) goto L48;
        YYEditText r9 = this.f;
        if (r9 != null) goto L45;
        Intrinsics.x("mPasswordEt");
    L46:
        r2.setAutofillHints(new String[]{"password"});
        return;
    L45:
        r2 = r9;
        goto L46
    L48:
        return;
    L39:
        Intrinsics.x("mPasswordEt");
        r1 = null;
        goto L40
    L22:
        YYImageView r10 = this.g;
        if (r10 != null) goto L25;
        Intrinsics.x("mDisplayBtn");
        r10 = null;
    L25:
        r10.setImageResource(R.drawable.login_password_invisible_icon);
        YYEditText r11 = this.f;
        if (r11 != null) goto L28;
        Intrinsics.x("mPasswordEt");
        r11 = null;
    L28:
        r11.setTransformationMethod(this.p);
        YYEditText r12 = this.f;
        if (r12 != null) goto L31;
        Intrinsics.x("mPasswordEt");
        r12 = null;
    L31:
        YYEditText r3 = this.f;
        if (r3 != null) goto L34;
        Intrinsics.x("mPasswordEt");
        r3 = null;
    L34:
        r12.setText(r3.getText());
        r8 = this.f;
        if (r8 != null) goto L37;
        Intrinsics.x("mPasswordEt");
        r8 = null;
    L37:
        r1 = this.f;
        if (r1 != null) goto L40;
        goto L39
    }

    private static final void t3(PhonePasswordItem r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.setPasswordVisible(!r0.H3());
    }

    private static final void u3(Context r0, PhonePasswordItem r1, View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r0, "$context");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r3 == false) goto L18;
    L13:
        e = move-exception;
        m.e("PhonePasswordItem", e);
        return;
    L5:
        if (Build.VERSION.SDK_INT < 28) goto L19;
        AutofillManager r4 = (AutofillManager) j0.a(r0, AutofillManager.class);     // Catch: Exception -> L13
        if (r4 == null) goto L20;
        YYEditText r5 = r1.f;     // Catch: Exception -> L13
        if (r5 != null) goto L11;
        Intrinsics.x("mPasswordEt");     // Catch: Exception -> L13
        r5 = null;
    L11:
        g.a(r4, r5);     // Catch: Exception -> L13
        return;
    L20:
        return;
    L19:
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.login.phone.b v3(PhonePasswordItem r0) {
        return r0.j;
    }

    public static final /* synthetic */ YYEditText w3(PhonePasswordItem r0) {
        return r0.f;
    }

    private final void y3() {
        if (this.l == false) goto L15;
        Pattern r0 = this.n;
        YYEditText r2 = this.f;
        YYEditText r3 = null;
        if (r2 != null) goto L7;
        Intrinsics.x("mPasswordEt");
        r2 = null;
    L7:
        boolean r1 = r0.matcher(r2.getText()).matches();
        this.k = r1;
        if (r1 == false) goto L10;
        M3(this, false, this.o, null, 4, null);
        return;
    L10:
        YYEditText r4 = this.f;
        if (r4 != null) goto L13;
        Intrinsics.x("mPasswordEt");
    L14:
        M3(this, !TextUtils.isEmpty(r3.getText()), this.o, null, 4, null);
        return;
    L13:
        r3 = r4;
        goto L14
    L15:
        this.k = true;
        C3();
    }

    public final void B3() {
        YYEditText r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("mPasswordEt");
        r0 = null;
    L5:
        f.b(r0);
    }

    public final void C3() {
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

    public boolean D3() {
        y3();
        return this.k;
    }

    public void J3(@NotNull com.yy.hiyo.login.phone.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.j = r2;
    }

    public final void K3(@Nullable String r1, @Nullable CharSequence r2) {
        this.o = r2;
        if (r1 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        return;
    L11:
        Pattern r4 = Pattern.compile(r1);
        Intrinsics.checkNotNullExpressionValue(r4, "compile(rule)");
        this.n = r4;
        y3();
        return;
    L5:
        if (r1.length() == 0) goto L8;
        r3 = false;
        goto L9
    }

    public final void L3(boolean r6, @Nullable CharSequence r7, @Nullable View.OnClickListener r8) {
        if (isInEditMode() == false) goto L6;
        return;
    L6:
        if (r7 != null) goto L8;
    L11:
        boolean r2 = true;
    L12:
        if (r2 == false) goto L15;
        C3();
        return;
    L15:
        YYTextView r3 = this.h;
        YYEditText r4 = null;
        if (r3 != null) goto L18;
        Intrinsics.x("mNoticeTv");
        r3 = null;
    L18:
        com.yy.weight.extensions.k.Y(r3);
        YYTextView r5 = this.h;
        if (r5 != null) goto L21;
        Intrinsics.x("mNoticeTv");
        r5 = null;
    L21:
        r5.setText(r7);
        YYTextView r9 = this.h;
        if (r9 != null) goto L24;
        Intrinsics.x("mNoticeTv");
        r9 = null;
    L24:
        r9.setOnClickListener(r8);
        if (r6 == false) goto L33;
        YYTextView r10 = this.h;
        if (r10 != null) goto L29;
        Intrinsics.x("mNoticeTv");
        r10 = null;
    L29:
        r10.setTextColor(x0.b(R.color.red_ff4a6d));
        YYView r11 = this.i;
        if (r11 != null) goto L32;
        Intrinsics.x("mLineView");
        r11 = null;
    L32:
        r11.setBackgroundColor(x0.b(R.color.red_ff4a6d));
        this.d.setEnabled(false);
    L40:
        YYEditText r12 = this.f;
        if (r12 != null) goto L43;
        Intrinsics.x("mPasswordEt");
    L44:
        r4.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        return;
    L43:
        r4 = r12;
        goto L44
    L33:
        YYTextView r13 = this.h;
        if (r13 != null) goto L36;
        Intrinsics.x("mNoticeTv");
        r13 = null;
    L36:
        r13.setTextColor(x0.b(R.color.color_999999));
        YYView r14 = this.i;
        if (r14 != null) goto L39;
        Intrinsics.x("mLineView");
        r14 = null;
    L39:
        r14.setBackgroundColor(x0.b(R.color.login_line_color));
        this.d.setEnabled(true);
        goto L40
    L8:
        if (r7.length() == 0) goto L11;
        r2 = false;
        goto L12
    }

    @Override // com.yy.hiyo.login.phone.a
    public boolean O(@NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        YYEditText r0 = this.f;
        YYEditText r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mPasswordEt");
        r0 = null;
    L5:
        boolean r2 = r0.requestFocus();
        YYEditText r3 = this.f;
        if (r3 != null) goto L8;
        Intrinsics.x("mPasswordEt");
        r3 = null;
    L8:
        YYEditText r4 = this.f;
        if (r4 != null) goto L11;
        Intrinsics.x("mPasswordEt");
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
        Intrinsics.x("mPasswordEt");
    L19:
        a0.c(r7, r1);
        goto L20
    L18:
        r1 = r5;
        goto L19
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

    @NotNull
    public final String getPasswordText() {
        YYEditText r0 = this.f;
        if (r0 != null) goto L6;
        Intrinsics.x("mPasswordEt");
        r0 = null;
    L6:
        return r0.getText().toString();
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
        Intrinsics.x("mPasswordEt");
        r0 = null;
    L5:
        r0.addTextChangedListener(getMPasswordWatcher());
        YYEditText r2 = this.f;
        if (r2 != null) goto L8;
        Intrinsics.x("mPasswordEt");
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
        Intrinsics.x("mPasswordEt");
        r0 = null;
    L5:
        r0.removeTextChangedListener(getMPasswordWatcher());
    }

    public final void setHint(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        YYEditText r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("mPasswordEt");
        r0 = null;
    L5:
        r0.setHint(r2);
    }

    public final void setOnEditorActionListener(@NotNull TextView.OnEditorActionListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        YYEditText r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("mPasswordEt");
        r0 = null;
    L5:
        r0.setOnEditorActionListener(r2);
    }

    public final void setPasswordIcon(int r3) {
        YYEditText r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("mPasswordEt");
        r0 = null;
    L5:
        r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r3, 0, 0, 0);
    }

    public final void setRuleEnable(boolean r1) {
        this.l = r1;
        y3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.View
    public void setVisibility(int r2) {
        super.setVisibility(r2);
        if (r2 == 0) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L12;
        YYEditText r3 = this.f;
        if (r3 != null) goto L9;
        Intrinsics.x("mPasswordEt");
        r3 = null;
    L9:
        r3.setAutofillHints(new String[]{"password"});
        return;
    }

    public final boolean z3() {
        YYEditText r0 = this.f;
        if (r0 != null) goto L6;
        Intrinsics.x("mPasswordEt");
        r0 = null;
    L6:
        return !TextUtils.isEmpty(r0.getText());
    }
}
