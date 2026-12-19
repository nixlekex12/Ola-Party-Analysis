package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final View c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private y(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull View r3, @NonNull CircleImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static y a(@NonNull View r10) {
        int r0 = R.id.btn_pk;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.btn_pk);
        if (r4 == null) goto L17;
        r0 = R.id.divider;
        View r5 = androidx.viewbinding.b.a(r10, R.id.divider);
        if (r5 == null) goto L17;
        r0 = R.id.iv_avatar;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.iv_avatar);
        if (r6 == null) goto L17;
        r0 = R.id.tv_name;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_name);
        if (r7 == null) goto L17;
        r0 = R.id.tv_win_count;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_win_count);
        if (r8 == null) goto L17;
        r0 = R.id.tv_win_rate;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_win_rate);
        if (r9 == null) goto L17;
        return new y((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_item_rec_user, r3, false);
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
