package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.edit.FixEditTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final FixEditTextView c;

    private q(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull FixEditTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static q a(@NonNull View r3) {
        int r0 = R.id.btn_submit;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.btn_submit);
        if (r1 == null) goto L9;
        r0 = R.id.input_text;
        FixEditTextView r2 = (FixEditTextView) androidx.viewbinding.b.a(r3, R.id.input_text);
        if (r2 == null) goto L9;
        return new q((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_paid_live_input_dialog, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
