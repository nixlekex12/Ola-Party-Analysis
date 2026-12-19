package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private c(@NonNull YYConstraintLayout r1, @NonNull YYPlaceHolderView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static c a(@NonNull View r8) {
        int r0 = R.id.belowMsgHolder;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r8, R.id.belowMsgHolder);
        if (r4 == null) goto L13;
        r0 = R.id.msg;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.msg);
        if (r5 == null) goto L13;
        r0 = R.id.negativeBtn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.negativeBtn);
        if (r6 == null) goto L13;
        r0 = R.id.positiveBtn;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.positiveBtn);
        if (r7 == null) goto L13;
        return new c((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_audio_pk_yes_and_no, r3, false);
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
