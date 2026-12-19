package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class u3 implements androidx.viewbinding.a {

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

    private u3(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static u3 a(@NonNull View r8) {
        int r0 = R.id.content;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r8, R.id.content);
        if (r4 == null) goto L13;
        r0 = R.id.okBtn;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.okBtn);
        if (r5 == null) goto L13;
        r0 = R.id.tv_content;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_content);
        if (r6 == null) goto L13;
        r0 = R.id.tv_title;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_title);
        if (r7 == null) goto L13;
        return new u3((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u3 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static u3 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_kick_off_tip_dialog, r3, false);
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
