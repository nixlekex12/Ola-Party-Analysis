package com.yy.hiyo.game.framework.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYLinearLayout h;

    private b(@NonNull YYLinearLayout r1, @NonNull YYLinearLayout r2, @NonNull YYTextView r3, @NonNull RoundImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYLinearLayout r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static b a(@NonNull View r10) {
        int r0 = R.id.add_pic_container;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.add_pic_container);
        if (r4 == null) goto L15;
        r0 = R.id.feedback_agreement;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.feedback_agreement);
        if (r5 == null) goto L15;
        r0 = R.id.fk_select_img;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.fk_select_img);
        if (r6 == null) goto L15;
        r0 = R.id.image_del;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.image_del);
        if (r7 == null) goto L15;
        r0 = R.id.imgFeedback;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.imgFeedback);
        if (r8 == null) goto L15;
        YYLinearLayout r9 = (YYLinearLayout) r10;
        return new b(r9, r4, r5, r6, r7, r8, r9);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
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
