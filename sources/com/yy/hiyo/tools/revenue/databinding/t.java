package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private t(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static t a(@NonNull View r11) {
        int r0 = R.id.push_edit_ly;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r11, R.id.push_edit_ly);
        if (r4 == null) goto L19;
        r0 = R.id.push_empty_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.push_empty_tv);
        if (r5 == null) goto L19;
        r0 = R.id.push_send_btn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.push_send_btn);
        if (r6 == null) goto L19;
        r0 = R.id.push_text_edit_v;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.push_text_edit_v);
        if (r7 == null) goto L19;
        r0 = R.id.push_text_surplus_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.push_text_surplus_tv);
        if (r8 == null) goto L19;
        r0 = R.id.push_tips_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.push_tips_tv);
        if (r9 == null) goto L19;
        r0 = R.id.push_title_tv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.push_title_tv);
        if (r10 == null) goto L19;
        return new t((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_diy_push_panel, r3, false);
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
