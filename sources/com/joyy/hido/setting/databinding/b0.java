package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final AppCompatEditText b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RecycleImageView f;

    private b0(@NonNull ConstraintLayout r1, @NonNull AppCompatEditText r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull RecycleImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static b0 a(@NonNull View r8) {
        int r0 = R.id.answer;
        AppCompatEditText r4 = (AppCompatEditText) androidx.viewbinding.b.a(r8, R.id.answer);
        if (r4 == null) goto L13;
        r0 = R.id.answerError;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.answerError);
        if (r5 == null) goto L13;
        r0 = R.id.question;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.question);
        if (r6 == null) goto L13;
        r0 = R.id.rightArrow;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.rightArrow);
        if (r7 == null) goto L13;
        return new b0((ConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.quesiont_and_answer, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
