package com.yy.hiyo.channel.plugins.family.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.bubble.BubbleFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final BubbleFrameLayout a;

    @NonNull
    public final BubbleFrameLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private a(@NonNull BubbleFrameLayout r1, @NonNull BubbleFrameLayout r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static a a(@NonNull View r7) {
        BubbleFrameLayout r2 = (BubbleFrameLayout) r7;
        int r0 = R.id.content;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r7, R.id.content);
        if (r3 == null) goto L13;
        r0 = R.id.nextStep;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r7, R.id.nextStep);
        if (r4 == null) goto L13;
        r0 = R.id.skip;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r7, R.id.skip);
        if (r5 == null) goto L13;
        r0 = R.id.title;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r7, R.id.title);
        if (r6 == null) goto L13;
        return new a(r2, r2, r3, r4, r5, r6);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r7.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_family_feature_guide_bubble, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public BubbleFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
