package com.yy.hiyo.login.phone.views;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.TouchDelegate;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.phone.windows.v;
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
public final class PhoneNumberItem extends YYConstraintLayout implements com.yy.hiyo.login.phone.a {

    @NotNull
    public static final a p = null;

    @NotNull
    private View d;

    @NotNull
    private YYTextView f;
    private YYEditText g;
    private YYTextView h;
    private YYView i;

    @Nullable
    private String j;

    @Nullable
    private String k;

    @Nullable
    private com.yy.hiyo.login.phone.b l;
    private boolean m;

    @NotNull
    private final j n;

    @NotNull
    private final j o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        p = new a(null);
    }

    @JvmOverloads
    public PhoneNumberItem(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PhoneNumberItem(@NotNull Context r8, @Nullable AttributeSet r9, int r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, r9, r10);
        this.m = true;
        LazyThreadSafetyMode r11 = LazyThreadSafetyMode.NONE;
        this.n = k.a(r11, new PhoneNumberItem$mPhoneWatcher$2(this));
        this.o = k.a(r11, new PhoneNumberItem$mCountryWatcher$2(this));
        View.inflate(getContext(), R.layout.layout_phone_number_item, this);
        View r12 = findViewById(R.id.codeBodyCl);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.codeBodyCl)");
        this.d = r12;
        View r13 = findViewById(R.id.phoneCountryTv);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.phoneCountryTv)");
        YYTextView r14 = (YYTextView) r13;
        this.f = r14;
        FontUtils.FontType r15 = FontUtils.FontType.HagoNumber;
        r14.setTypeface(FontUtils.b(r15));
        View r16 = findViewById(R.id.phoneNumEt);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.phoneNumEt)");
        YYEditText r17 = (YYEditText) r16;
        this.g = r17;
        YYEditText r0 = null;
        if (r17 != null) goto L5;
        Intrinsics.x("mPhoneNumEt");
        r17 = null;
    L5:
        r17.setTypeface(FontUtils.b(r15));
        YYEditText r18 = this.g;
        if (r18 != null) goto L8;
        Intrinsics.x("mPhoneNumEt");
        r18 = null;
    L8:
        r18.setBackgroundToNull();
        YYEditText r19 = this.g;
        if (r19 != null) goto L11;
        Intrinsics.x("mPhoneNumEt");
        r19 = null;
    L11:
        float r3 = r19.getTextSize();
        boolean r5 = false;
        if (r19.getText() == null) goto L24;
        Editable r4 = r19.getText();
        Intrinsics.checkNotNullExpressionValue(r4, "text");
        if (r4.length() <= 0) goto L16;
        boolean r6 = true;
    L17:
        if (r6 == false) goto L24;
        if (r3 != 22.0f) goto L21;
        r5 = true;
    L21:
        if (r5 == true) goto L28;
        r19.setTextSize(22.0f);
    L28:
        View r20 = findViewById(R.id.phoneNoticeTv);
        Intrinsics.checkNotNullExpressionValue(r20, "findViewById(R.id.phoneNoticeTv)");
        this.h = (YYTextView) r20;
        View r21 = findViewById(R.id.phoneLine);
        Intrinsics.checkNotNullExpressionValue(r21, "findViewById(R.id.phoneLine)");
        this.i = (YYView) r21;
        if (com.yy.appbase.util.c.c() == true) goto L34;
        YYEditText r22 = this.g;
        if (r22 != null) goto L33;
        Intrinsics.x("mPhoneNumEt");
        r22 = null;
    L33:
        r22.setInputType(3);
    L39:
        if (isInEditMode() == true) goto L45;
        YYEditText r23 = this.g;
        if (r23 != null) goto L43;
        Intrinsics.x("mPhoneNumEt");
    L44:
        r0.setHint(x0.k(R.string.login_phone_num_tips));
        goto L45
    L43:
        r0 = r23;
    L45:
        D3();
        this.m = true;
        return;
    L34:
        YYEditText r24 = this.g;
        if (r24 != null) goto L37;
        Intrinsics.x("mPhoneNumEt");
        r24 = null;
    L37:
        r24.setFilters(com.yy.appbase.util.c.b());
        goto L39
    L16:
        r6 = false;
    L24:
        if (r3 != 17.0f) goto L26;
        r5 = true;
    L26:
        if (r5 == true) goto L28;
        r19.setTextSize(17.0f);
        goto L28
    }

    public /* synthetic */ PhoneNumberItem(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void J3(PhoneNumberItem r0, boolean r1, CharSequence r2, View.OnClickListener r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.H3(r1, r2, r3);
    }

    private final v getMCountryWatcher() {
        return (v) this.o.getValue();
    }

    private final v getMPhoneWatcher() {
        return (v) this.n.getValue();
    }

    public static /* synthetic */ void r3(PhoneNumberItem r0) {
        setCountryClick$lambda$0(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.login.phone.b s3(PhoneNumberItem r0) {
        return r0.l;
    }

    private static final void setCountryClick$lambda$0(PhoneNumberItem r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Rect r0 = new Rect();
        r4.f.getHitRect(r0);
        float r2 = 8;
        r0.top -= w0.d(r2);
        r0.bottom += w0.d(r2);
        r0.left -= w0.d(15);
        r4.findViewById(R.id.codeBodyCl).setTouchDelegate(new TouchDelegate(r0, r4.f));
    }

    public static final /* synthetic */ YYEditText t3(PhoneNumberItem r0) {
        return r0.g;
    }

    private final int u3(String r3) {
        if (r3 == null) goto L34;
        int r0 = r3.hashCode();
        if (r0 == 49) goto L31;
        if (r0 == 1724) goto L27;
        if (r0 == 1790) goto L23;
        if (r0 == 1816) goto L19;
        if (r0 != 55509) goto L34;
        if (r3.equals("852") == false) goto L34;
        return R.drawable.hongkong;
    L19:
        if (r3.equals("91") == false) goto L34;
        return R.drawable.india;
    L23:
        if (r3.equals("86") == false) goto L34;
        return R.drawable.china;
    L27:
        if (r3.equals("62") == false) goto L34;
        return R.drawable.indonesia;
    L31:
        if (r3.equals("1") == false) goto L34;
        return R.drawable.us;
    L34:
        return 0;
    }

    public final void B3(@Nullable String r3, @Nullable String r4) {
        this.k = r3;
        this.j = r4;
        int r5 = u3(r3);
        if (r5 == 0) goto L6;
        String r6 = kotlin.text.h.f1("  +" + this.k).toString();
    L9:
        this.f.setText(r6);
        this.f.setCompoundDrawablesRelativeWithIntrinsicBounds(r5, 0, 0, 0);
        this.m = false;
        return;
    L6:
        if (e0.i() == true) goto L8;
        r6 = this.j + "  +" + this.k;
        goto L9
    L8:
        r6 = this.k + "+ " + this.j;
        goto L9
    }

    public final void C3(@Nullable String r2, @Nullable String r3) {
        if (TextUtils.isEmpty(this.f.getText()) == true) goto L7;
        if (this.m == true) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r2) == true) goto L11;
        B3(r2, r3);
        return;
    }

    public final void D3() {
        com.yy.appbase.ui.country.a r0 = com.yy.appbase.ui.country.a.a();
        B3(r0.b, r0.a);
    }

    public final void H3(boolean r6, @Nullable CharSequence r7, @Nullable View.OnClickListener r8) {
        if (r7 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        w3();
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
        r10.setTextColor(-48029);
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
        r12.setTextColor(-3617583);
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
        YYEditText r0 = this.g;
        YYEditText r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mPhoneNumEt");
        r0 = null;
    L5:
        boolean r2 = r0.requestFocus();
        YYEditText r3 = this.g;
        if (r3 != null) goto L8;
        Intrinsics.x("mPhoneNumEt");
        r3 = null;
    L8:
        YYEditText r4 = this.g;
        if (r4 != null) goto L11;
        Intrinsics.x("mPhoneNumEt");
        r4 = null;
    L11:
        r3.setSelection(r4.getText().length());
        if (r2 == true) goto L14;
    L20:
        return r2;
    L14:
        if ((r6 instanceof Activity) == false) goto L20;
        Activity r7 = (Activity) r6;
        YYEditText r5 = this.g;
        if (r5 != null) goto L18;
        Intrinsics.x("mPhoneNumEt");
    L19:
        a0.c(r7, r1);
        goto L20
    L18:
        r1 = r5;
        goto L19
    }

    @NotNull
    public final String getCountry() {
        String r0 = this.j;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @NotNull
    public final String getCountryCode() {
        String r0 = this.k;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @NotNull
    public final YYEditText getEditText() {
        YYEditText r0 = this.g;
        if (r0 != null) goto L6;
        Intrinsics.x("mPhoneNumEt");
        return null;
    L6:
        return r0;
    }

    @NotNull
    public final YYTextView getMCountryView() {
        return this.f;
    }

    @NotNull
    public final String getPhoneNum() {
        YYEditText r0 = this.g;
        if (r0 != null) goto L6;
        Intrinsics.x("mPhoneNumEt");
        r0 = null;
    L6:
        return r0.getText().toString();
    }

    @NotNull
    public final String getPhoneNumFormat() {
        String r0 = com.yy.appbase.util.c.f(getPhoneNum());
        Intrinsics.checkNotNullExpressionValue(r0, "transformArToNormalNumInArLocal(getPhoneNum())");
        return r0;
    }

    @NotNull
    public final String getPhoneNumFull() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.f.getText());
        r0.append(' ');
        YYEditText r1 = this.g;
        if (r1 != null) goto L5;
        Intrinsics.x("mPhoneNumEt");
        r1 = null;
    L5:
        r0.append(r1.getText());
        return r0.toString();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        YYEditText r0 = this.g;
        YYEditText r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mPhoneNumEt");
        r0 = null;
    L5:
        r0.addTextChangedListener(getMPhoneWatcher());
        this.f.addTextChangedListener(getMCountryWatcher());
        YYEditText r2 = this.g;
        if (r2 != null) goto L8;
        Intrinsics.x("mPhoneNumEt");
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
        YYEditText r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("mPhoneNumEt");
        r0 = null;
    L5:
        r0.removeTextChangedListener(getMPhoneWatcher());
        this.f.removeTextChangedListener(getMCountryWatcher());
    }

    public final void setCountryClick(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.f.setOnClickListener(r2);
        findViewById(R.id.countryFlagIv).setOnClickListener(r2);
        this.f.post(new d(this));
    }

    public final void setHint(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        YYEditText r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("mPhoneNumEt");
        r0 = null;
    L5:
        r0.setHint(r2);
    }

    public final void setPhoneNumIfNeed(@Nullable String r2) {
        YYEditText r0 = this.g;
        if (r0 != null) goto L6;
        Intrinsics.x("mPhoneNumEt");
        r0 = null;
    L6:
        if (TextUtils.isEmpty(r0.getText()) == true) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        setPhoneNumber(r2);
        return;
    }

    public final void setPhoneNumber(@Nullable String r4) {
        YYEditText r0 = this.g;
        YYEditText r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mPhoneNumEt");
        r0 = null;
    L5:
        r0.setText(com.yy.appbase.util.c.h(r4));
        YYEditText r5 = this.g;
        if (r5 != null) goto L8;
        Intrinsics.x("mPhoneNumEt");
        r5 = null;
    L8:
        YYEditText r2 = this.g;
        if (r2 != null) goto L11;
        Intrinsics.x("mPhoneNumEt");
    L12:
        r5.setSelection(r1.getText().length());
        return;
    L11:
        r1 = r2;
        goto L12
    }

    public final void v3() {
        YYEditText r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("mPhoneNumEt");
        r0 = null;
    L5:
        f.b(r0);
    }

    public final void w3() {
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

    public boolean y3() {
        if (TextUtils.isEmpty(this.f.getText()) == true) goto L10;
        YYEditText r0 = this.g;
        if (r0 != null) goto L8;
        Intrinsics.x("mPhoneNumEt");
        r0 = null;
    L8:
        if (TextUtils.isEmpty(r0.getText()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public void z3(@NotNull com.yy.hiyo.login.phone.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.l = r2;
    }
}
