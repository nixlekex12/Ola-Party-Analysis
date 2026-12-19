package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class x implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    private x(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull YYTextView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static x a(@NonNull View r8) {
        int r0 = R.id.coverIv;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r8, R.id.coverIv);
        if (r4 == null) goto L13;
        r0 = R.id.postCountTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.postCountTv);
        if (r5 == null) goto L13;
        r0 = R.id.tagIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.tagIv);
        if (r6 == null) goto L13;
        r0 = R.id.tagTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tagTv);
        if (r7 == null) goto L13;
        return new x((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_bbs_square_hot_tag, r3, false);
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
