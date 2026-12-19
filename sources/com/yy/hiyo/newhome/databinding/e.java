package com.yy.hiyo.newhome.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.weight.bubble.BubbleTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final BubbleTextView a;

    private e(@NonNull BubbleTextView r1) {
        this.a = r1;
    }

    @NonNull
    public static e a(@NonNull View r1) {
        if (r1 == null) goto L6;
        return new e((BubbleTextView) r1);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.popup_rank_score_tips, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public BubbleTextView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
