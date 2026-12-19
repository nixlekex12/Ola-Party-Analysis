package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYScrollView a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private k(@NonNull YYScrollView r1, @NonNull YYRecyclerView r2, @NonNull YYView r3, @NonNull YYImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static k a(@NonNull View r11) {
        int r0 = R.id.floatGameRecy;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r11, R.id.floatGameRecy);
        if (r4 == null) goto L19;
        r0 = R.id.historyBg;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r11, R.id.historyBg);
        if (r5 == null) goto L19;
        r0 = R.id.historyImg;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.historyImg);
        if (r6 == null) goto L19;
        r0 = R.id.historyTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.historyTv);
        if (r7 == null) goto L19;
        r0 = R.id.ruleContentTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.ruleContentTv);
        if (r8 == null) goto L19;
        r0 = R.id.ruleTitleTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.ruleTitleTv);
        if (r9 == null) goto L19;
        r0 = R.id.selectTitleTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.selectTitleTv);
        if (r10 == null) goto L19;
        return new k((YYScrollView) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_float_game_select_item, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYScrollView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
