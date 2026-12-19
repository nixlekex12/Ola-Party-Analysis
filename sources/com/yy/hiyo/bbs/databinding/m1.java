package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BottomView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewNewStyle;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TopView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BannerSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.TextSectionView;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import com.yy.hiyo.bbs.widget.ticker.DoubleClickGuideAnimView;

/* JADX INFO: loaded from: classes6.dex */
public final class m1 implements androidx.viewbinding.a {

    @NonNull
    private final DoubleClickToLikeRelativeLayout a;

    @NonNull
    public final BannerSectionView b;

    @NonNull
    public final BottomView c;

    @NonNull
    public final DoubleClickGuideAnimView d;

    @NonNull
    public final DoubleClickToLikeRelativeLayout f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final TagViewNewStyle h;

    @NonNull
    public final TagView i;

    @NonNull
    public final TextSectionView j;

    @NonNull
    public final TopView k;

    private m1(@NonNull DoubleClickToLikeRelativeLayout r1, @NonNull BannerSectionView r2, @NonNull BottomView r3, @NonNull DoubleClickGuideAnimView r4, @NonNull DoubleClickToLikeRelativeLayout r5, @NonNull YYLinearLayout r6, @NonNull TagViewNewStyle r7, @NonNull TagView r8, @NonNull TextSectionView r9, @NonNull TopView r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
    }

    @NonNull
    public static m1 a(@NonNull View r13) {
        int r0 = R.id.bannerSectionView;
        BannerSectionView r4 = (BannerSectionView) androidx.viewbinding.b.a(r13, R.id.bannerSectionView);
        if (r4 == null) goto L21;
        r0 = R.id.bottomView;
        BottomView r5 = (BottomView) androidx.viewbinding.b.a(r13, R.id.bottomView);
        if (r5 == null) goto L21;
        r0 = R.id.doubleClickGuideAnimView;
        DoubleClickGuideAnimView r6 = (DoubleClickGuideAnimView) androidx.viewbinding.b.a(r13, R.id.doubleClickGuideAnimView);
        if (r6 == null) goto L21;
        DoubleClickToLikeRelativeLayout r7 = (DoubleClickToLikeRelativeLayout) r13;
        r0 = R.id.rootView;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.rootView);
        if (r8 == null) goto L21;
        r0 = R.id.tagNewStyleView;
        TagViewNewStyle r9 = (TagViewNewStyle) androidx.viewbinding.b.a(r13, R.id.tagNewStyleView);
        if (r9 == null) goto L21;
        r0 = R.id.tagView;
        TagView r10 = (TagView) androidx.viewbinding.b.a(r13, R.id.tagView);
        if (r10 == null) goto L21;
        r0 = R.id.textSectionView;
        TextSectionView r11 = (TextSectionView) androidx.viewbinding.b.a(r13, R.id.textSectionView);
        if (r11 == null) goto L21;
        r0 = R.id.topView;
        TopView r12 = (TopView) androidx.viewbinding.b.a(r13, R.id.topView);
        if (r12 == null) goto L21;
        return new m1(r7, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_post_text, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public DoubleClickToLikeRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
