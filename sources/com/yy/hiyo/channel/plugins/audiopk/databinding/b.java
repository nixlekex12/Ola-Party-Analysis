package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.bubble.BubbleFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final BubbleFrameLayout b;

    @NonNull
    public final YYTextView c;

    private b(@NonNull YYFrameLayout r1, @NonNull BubbleFrameLayout r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static b a(@NonNull View r3) {
        int r0 = R.id.bubbleLayout;
        BubbleFrameLayout r1 = (BubbleFrameLayout) androidx.viewbinding.b.a(r3, R.id.bubbleLayout);
        if (r1 == null) goto L9;
        r0 = R.id.contentText;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.contentText);
        if (r2 == null) goto L9;
        return new b((YYFrameLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.audio_pk_warn_gift_btn_bubble, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
