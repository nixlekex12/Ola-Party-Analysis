package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final HeadFrameImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final RoundImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYRecyclerView j;

    private a0(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull YYTextView r3, @NonNull HeadFrameImageView r4, @NonNull YYTextView r5, @NonNull YYConstraintLayout r6, @NonNull RoundImageView r7, @NonNull RecycleImageView r8, @NonNull YYRecyclerView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static a0 a(@NonNull View r12) {
        int r0 = R.id.ic_tittle;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.ic_tittle);
        if (r4 == null) goto L21;
        r0 = R.id.iv_tittle;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.iv_tittle);
        if (r5 == null) goto L21;
        r0 = R.id.postAvatarIv;
        HeadFrameImageView r6 = (HeadFrameImageView) androidx.viewbinding.b.a(r12, R.id.postAvatarIv);
        if (r6 == null) goto L21;
        r0 = R.id.postContentTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.postContentTv);
        if (r7 == null) goto L21;
        r0 = R.id.postDynamicCl;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.postDynamicCl);
        if (r8 == null) goto L21;
        r0 = R.id.postImageIv;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.postImageIv);
        if (r9 == null) goto L21;
        r0 = R.id.postImagePlayIv;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.postImagePlayIv);
        if (r10 == null) goto L21;
        r0 = R.id.postPairingTagRv;
        YYRecyclerView r11 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.postPairingTagRv);
        if (r11 == null) goto L21;
        return new a0((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_im_item_post_news, r3, false);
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
