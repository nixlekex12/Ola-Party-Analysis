package com.yy.hiyo.driftbottle.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.weight.edit.FixEditTextView;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class DriftBottleEditView extends YYConstraintLayout {
    private int d;

    @Nullable
    private View.OnClickListener f;
    private boolean g;
    private boolean h;

    @NotNull
    private final com.yy.hiyo.driftbottle.databinding.a i;

    public static final class a implements TextWatcher {
        final /* synthetic */ DriftBottleEditView a;

        a(DriftBottleEditView r1) {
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
            DriftBottleEditView r5 = this.a;
            if (r1 == null) goto L5;
            int r6 = r1.length();
        L6:
            DriftBottleEditView.s3(r5, r6);
            return;
        L5:
            r6 = 0;
            goto L6
        }
    }

    @JvmOverloads
    public DriftBottleEditView(@NotNull Context r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6);
        this.d = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.driftbottle.databinding.a r9 = com.yy.hiyo.driftbottle.databinding.a.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…EditViewBinding::inflate)");
        this.i = r9;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        r9.d.setFilters(new InputFilter[]{p1.i(), new InputFilter.LengthFilter(this.d)});
        r9.h.setClickable(false);
        YYTextView r10 = r9.g;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.driftBottleLimitTv");
        k.H(r10);
        r9.g.setText("0/" + this.d);
        u3();
        setSupportSendMsg(true);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = com.yy.hiyo.driftbottle.databinding.a.b(r11, this);
        goto L7
    }

    public static final /* synthetic */ View.OnClickListener r3(DriftBottleEditView r0) {
        return r0.f;
    }

    public static final /* synthetic */ void s3(DriftBottleEditView r0, int r1) {
        r0.v3(r1);
    }

    private final void u3() {
        a r0 = new a(this);
        FixEditTextView r1 = this.i.d;
        r1.addTextChangedListener(r0);
        r1.setInputType(131072);
        r1.setHorizontallyScrolling(false);
        r1.setSingleLine(false);
        k.k(this.i.h, 0, new DriftBottleEditView$initListener$2(this), 1, null);
    }

    @SuppressLint({"SetTextI18n"})
    private final void v3(int r3) {
        boolean r0 = this.h;
        if (r0 == true) goto L7;
        if (r3 <= 0) goto L7;
        boolean r1 = this.g;
    L6:
        w3(r1);
    L10:
        YYTextView r2 = this.i.g;
        StringBuilder r4 = new StringBuilder();
        r4.append(r3);
        r4.append('/');
        r4.append(this.d);
        r2.setText(r4.toString());
        return;
    L7:
        if (r0 == false) goto L10;
        if (r3 != 0) goto L10;
        r1 = false;
        goto L6
    }

    private final void w3(boolean r2) {
        this.h = r2;
        this.i.h.setClickable(r2);
        if (r2 == false) goto L5;
        this.i.h.setBackgroundResource(R.drawable.drift_bottle_page_send_btn_selected);
        YYTextView r3 = this.i.h;
        String r0 = "#072C27";
    L6:
        r3.setTextColor(i.e(r0));
        return;
    L5:
        this.i.h.setBackgroundResource(R.drawable.drift_bottle_page_send_btn_unselected);
        r3 = this.i.h;
        r0 = "#588A8D";
        goto L6
    }

    @NotNull
    public final EditText getEditText() {
        FixEditTextView r0 = this.i.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.driftBottleEditText");
        return r0;
    }

    @NotNull
    public final View getEditTextClickView() {
        YYView r0 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.driftBottleContentV");
        return r0;
    }

    @NotNull
    public final String getText() {
        Editable r0 = this.i.d.getText();
        if (r0 == null) goto L6;
        String r1 = r0.toString();
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setInputEditTextFocusable(boolean r2) {
        if (r2 == false) goto L5;
        YYView r3 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.driftBottleContentV");
        k.E(r3);
        return;
    L5:
        YYView r4 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.driftBottleContentV");
        k.Y(r4);
    }

    public final void setOnSendClickListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "clickListener");
        this.f = r2;
    }

    public final void setSupportSendMsg(boolean r1) {
        this.g = r1;
        if (r1 == true) goto L6;
        w3(false);
        return;
    }

    public final void t3() {
        this.i.d.setText("");
    }
}
