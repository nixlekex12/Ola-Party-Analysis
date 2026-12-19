package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private d(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull RoundImageView r3, @NonNull YYImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static d a(@NonNull View r10) {
        int r0 = R.id.ivCountry;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.ivCountry);
        if (r4 == null) goto L17;
        r0 = R.id.ivCover;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.ivCover);
        if (r5 == null) goto L17;
        r0 = R.id.ivPkFlag;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.ivPkFlag);
        if (r6 == null) goto L17;
        r0 = R.id.tvName;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvName);
        if (r7 == null) goto L17;
        r0 = R.id.tvNum;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvNum);
        if (r8 == null) goto L17;
        r0 = R.id.tvTag;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvTag);
        if (r9 == null) goto L17;
        return new d((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_radio_end_page_recommend_item, r3, false);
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
