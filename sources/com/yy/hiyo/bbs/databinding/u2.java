package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageButton;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class u2 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final CheckedTextView b;

    @NonNull
    public final YYImageButton c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final YYEditText f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYEditText j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYToolBar m;

    @NonNull
    public final RoundConerImageView n;

    @NonNull
    public final YYImageView o;

    @NonNull
    public final YYTextView p;

    private u2(@NonNull YYLinearLayout r1, @NonNull CheckedTextView r2, @NonNull YYImageButton r3, @NonNull CommonStatusLayout r4, @NonNull YYEditText r5, @NonNull YYView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYEditText r9, @NonNull YYView r10, @NonNull YYTextView r11, @NonNull YYToolBar r12, @NonNull RoundConerImageView r13, @NonNull YYImageView r14, @NonNull YYTextView r15) {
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
        this.l = r11;
        this.m = r12;
        this.n = r13;
        this.o = r14;
        this.p = r15;
    }

    @NonNull
    public static u2 a(@NonNull View r19) {
        int r1 = R.id.createTagBtn;
        CheckedTextView r5 = (CheckedTextView) androidx.viewbinding.b.a(r19, R.id.createTagBtn);
        if (r5 == null) goto L33;
        r1 = R.id.createTagTip;
        YYImageButton r6 = (YYImageButton) androidx.viewbinding.b.a(r19, R.id.createTagTip);
        if (r6 == null) goto L33;
        r1 = R.id.statusLayout;
        CommonStatusLayout r7 = (CommonStatusLayout) androidx.viewbinding.b.a(r19, R.id.statusLayout);
        if (r7 == null) goto L33;
        r1 = R.id.tagIntroduction;
        YYEditText r8 = (YYEditText) androidx.viewbinding.b.a(r19, R.id.tagIntroduction);
        if (r8 == null) goto L33;
        r1 = R.id.tagIntroductionLine;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r19, R.id.tagIntroductionLine);
        if (r9 == null) goto L33;
        r1 = R.id.tagIntroductionTips;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tagIntroductionTips);
        if (r10 == null) goto L33;
        r1 = R.id.tagIntroductionTitle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tagIntroductionTitle);
        if (r11 == null) goto L33;
        r1 = R.id.tagName;
        YYEditText r12 = (YYEditText) androidx.viewbinding.b.a(r19, R.id.tagName);
        if (r12 == null) goto L33;
        r1 = R.id.tagNameLine;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r19, R.id.tagNameLine);
        if (r13 == null) goto L33;
        r1 = R.id.tagNameTitle;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tagNameTitle);
        if (r14 == null) goto L33;
        r1 = R.id.titleBar;
        YYToolBar r15 = (YYToolBar) androidx.viewbinding.b.a(r19, R.id.titleBar);
        if (r15 == null) goto L33;
        r1 = R.id.uploadImg;
        RoundConerImageView r16 = (RoundConerImageView) androidx.viewbinding.b.a(r19, R.id.uploadImg);
        if (r16 == null) goto L33;
        r1 = R.id.uploadImgAdd;
        YYImageView r17 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.uploadImgAdd);
        if (r17 == null) goto L33;
        r1 = R.id.uploadTagCoverTitle;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.uploadTagCoverTitle);
        if (r18 == null) goto L33;
        return new u2((YYLinearLayout) r19, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r1)));
    }

    @NonNull
    public static u2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.topic_tag_create, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
