package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final BubbleFrameLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final BubbleFrameLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYProgressBar i;

    private o(@NonNull BubbleFrameLayout r1, @NonNull YYLinearLayout r2, @NonNull YYTextView r3, @NonNull RoundImageView r4, @NonNull BubbleFrameLayout r5, @NonNull YYTextView r6, @NonNull RecycleImageView r7, @NonNull YYProgressBar r8) {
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
    public static o a(@NonNull View r11) {
        int r0 = R.id.actionBtn;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.actionBtn);
        if (r4 == null) goto L17;
        r0 = R.id.actionText;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.actionText);
        if (r5 == null) goto L17;
        r0 = R.id.bottomLeftIcon;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.bottomLeftIcon);
        if (r6 == null) goto L17;
        BubbleFrameLayout r7 = (BubbleFrameLayout) r11;
        r0 = R.id.contentText;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.contentText);
        if (r8 == null) goto L17;
        r0 = R.id.normalIcon;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.normalIcon);
        if (r9 == null) goto L17;
        r0 = R.id.progressRing;
        YYProgressBar r10 = (YYProgressBar) androidx.viewbinding.b.a(r11, R.id.progressRing);
        if (r10 == null) goto L17;
        return new o(r7, r4, r5, r6, r7, r8, r9, r10);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_seat_follow_bubble, r3, false);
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
