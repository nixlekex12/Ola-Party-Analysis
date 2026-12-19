package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class o1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private o1(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull RoundImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static o1 a(@NonNull View r9) {
        int r0 = R.id.guideClose;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.guideClose);
        if (r4 == null) goto L15;
        r0 = R.id.guideContent;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.guideContent);
        if (r5 == null) goto L15;
        r0 = R.id.guideHeader;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.guideHeader);
        if (r6 == null) goto L15;
        r0 = R.id.guidePost;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.guidePost);
        if (r7 == null) goto L15;
        r0 = R.id.guideTittle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.guideTittle);
        if (r8 == null) goto L15;
        return new o1((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_post_tool_guide_view, r3, false);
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
