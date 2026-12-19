package com.yy.hiyo.wallet.prop.gift.ui.diy.view.old;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.databinding.m;
import com.yy.weight.edit.FixEditTextView;
import com.yy.weight.extensions.k;
import kotlin.Deprecated;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
@SourceDebugExtension
public final class DiyGiftInputViewOld extends YYConstraintLayout {

    @NotNull
    private final m d;
    private boolean f;
    private int g;

    public static final class a implements TextWatcher {
        final /* synthetic */ DiyGiftInputViewOld a;

        a(DiyGiftInputViewOld r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
            DiyGiftInputViewOld.s3(this.a);
        }
    }

    @JvmOverloads
    public DiyGiftInputViewOld(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        m r8 = m.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…tContentBinding::inflate)");
        this.d = r8;
        this.g = 70;
        if (p1.k("zh", SystemUtils.f()) == false) goto L10;
        this.g = 30;
    L10:
        InputFilter r9 = p1.i();
        r8.i.setFilters(new InputFilter[]{r9, new InputFilter.LengthFilter(this.g)});
        v3();
        w3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = m.b(r10, this);
        goto L7
    }

    public static final /* synthetic */ m r3(DiyGiftInputViewOld r0) {
        return r0.d;
    }

    public static final /* synthetic */ void s3(DiyGiftInputViewOld r0) {
        r0.y3();
    }

    @SuppressLint({"SetTextI18n"})
    private final void t3(String r3) {
        if (r3.length() != this.g) goto L5;
        YYTextView r0 = this.d.d;
        int r1 = i.e("#FF6166");
    L6:
        r0.setTextColor(r1);
        YYTextView r2 = this.d.d;
        StringBuilder r4 = new StringBuilder();
        r4.append(r3.length());
        r4.append('/');
        r4.append(this.g);
        r2.setText(r4.toString());
        if (this.f == false) goto L10;
        this.f = false;
        u3();
        return;
    L10:
        return;
    L5:
        r0 = this.d.d;
        r1 = x0.b(R.color.color_99ffffff);
        goto L6
    }

    private final void u3() {
        if (this.f == false) goto L5;
        YYConstraintLayout r0 = this.d.h;
        int r1 = R.drawable.bg_color_ff6166_4dp;
    L6:
        r0.setBackgroundResource(r1);
        return;
    L5:
        r0 = this.d.h;
        r1 = R.color.color_black_4D;
        goto L6
    }

    private final void v3() {
        a r0 = new a(this);
        FixEditTextView r1 = this.d.i;
        r1.addTextChangedListener(r0);
        r1.setInputType(131072);
        r1.setHorizontallyScrolling(false);
        r1.setSingleLine(false);
    }

    private final void w3() {
        com.yy.appbase.user.c.a.a(com.yy.appbase.account.b.n(), new DiyGiftInputViewOld$setUserInfo$1(this));
    }

    @SuppressLint({"SetTextI18n"})
    private final void y3() {
        Editable r0 = this.d.i.getText();
        if (r0 == null) goto L6;
        String r1 = r0.toString();
        if (r1 == null) goto L6;
    L7:
        t3(r1);
        return;
    L6:
        r1 = "";
        goto L7
    }

    @NotNull
    public final EditText getEditText() {
        FixEditTextView r0 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.diyGiftContentTv");
        return r0;
    }

    @NotNull
    public final View getEditTextClickView() {
        YYView r0 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.diyGiftContentV");
        return r0;
    }

    @NotNull
    public final String getText() {
        Editable r0 = this.d.i.getText();
        if (r0 == null) goto L8;
        String r1 = r0.toString();
        if (r1 == null) goto L8;
        String r2 = h.f1(r1).toString();
        if (r2 == null) goto L8;
        return r2;
    L8:
        return "";
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setBgUrl(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        com.yy.base.imageloader.g.C(this.d.b, r4, 326, 270);
    }

    public final void setInputEditTextFocusable(boolean r2) {
        if (r2 == false) goto L5;
        YYView r3 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.diyGiftContentV");
        k.E(r3);
        return;
    L5:
        YYView r4 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.diyGiftContentV");
        k.Y(r4);
    }

    public final void setLimitStyle(boolean r1) {
        this.f = r1;
        u3();
    }

    public final void setText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.d.i.setText(r2);
        t3(r2);
    }
}
