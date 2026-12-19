package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.edit.FixEditTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final FixEditTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private s(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYImageView r3, @NonNull FixEditTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static s a(@NonNull View r9) {
        int r0 = R.id.input_push_send_btn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.input_push_send_btn);
        if (r4 == null) goto L15;
        r0 = R.id.input_push_text_edit_bg_v;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.input_push_text_edit_bg_v);
        if (r5 == null) goto L15;
        r0 = R.id.input_push_text_edit_v;
        FixEditTextView r6 = (FixEditTextView) androidx.viewbinding.b.a(r9, R.id.input_push_text_edit_v);
        if (r6 == null) goto L15;
        r0 = R.id.input_push_text_surplus_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.input_push_text_surplus_tv);
        if (r7 == null) goto L15;
        r0 = R.id.input_push_title_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.input_push_title_tv);
        if (r8 == null) goto L15;
        return new s((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_diy_push_input, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
