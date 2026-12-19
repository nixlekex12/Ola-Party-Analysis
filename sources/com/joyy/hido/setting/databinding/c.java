package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final FrameLayout a;

    @NonNull
    public final TextView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final TextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final LinearLayout j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final LinearLayout l;

    private c(@NonNull FrameLayout r1, @NonNull TextView r2, @NonNull TextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull RecycleImageView r6, @NonNull TextView r7, @NonNull YYTextView r8, @NonNull LinearLayout r9, @NonNull YYTextView r10, @NonNull LinearLayout r11) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
    }

    @NonNull
    public static c a(@NonNull View r14) {
        int r0 = R.id.answerA;
        TextView r4 = (TextView) androidx.viewbinding.b.a(r14, R.id.answerA);
        if (r4 == null) goto L25;
        r0 = R.id.answerB;
        TextView r5 = (TextView) androidx.viewbinding.b.a(r14, R.id.answerB);
        if (r5 == null) goto L25;
        r0 = R.id.btnNo;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.btnNo);
        if (r6 == null) goto L25;
        r0 = R.id.btnOK;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.btnOK);
        if (r7 == null) goto L25;
        r0 = R.id.closeIcon;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.closeIcon);
        if (r8 == null) goto L25;
        r0 = R.id.confirm_question_title;
        TextView r9 = (TextView) androidx.viewbinding.b.a(r14, R.id.confirm_question_title);
        if (r9 == null) goto L25;
        r0 = R.id.questionA;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.questionA);
        if (r10 == null) goto L25;
        r0 = R.id.questionAContainer;
        LinearLayout r11 = (LinearLayout) androidx.viewbinding.b.a(r14, R.id.questionAContainer);
        if (r11 == null) goto L25;
        r0 = R.id.questionB;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.questionB);
        if (r12 == null) goto L25;
        r0 = R.id.questionBContainer;
        LinearLayout r13 = (LinearLayout) androidx.viewbinding.b.a(r14, R.id.questionBContainer);
        if (r13 == null) goto L25;
        return new c((FrameLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_confirm_questions_dialog, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public FrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
