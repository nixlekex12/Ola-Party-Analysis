package com.yy.hiyo.channel.plugins.family.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final FamilyBadgeView g;

    @NonNull
    public final RoundedImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    private o(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull CircleImageView r3, @NonNull YYTextView r4, @NonNull YYView r5, @NonNull FamilyBadgeView r6, @NonNull RoundedImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11) {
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
    }

    @NonNull
    public static o a(@NonNull View r14) {
        int r0 = R.id.avatar1;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.avatar1);
        if (r4 == null) goto L25;
        r0 = R.id.avatar2;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.avatar2);
        if (r5 == null) goto L25;
        r0 = R.id.btn_join;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.btn_join);
        if (r6 == null) goto L25;
        r0 = R.id.divider;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r14, R.id.divider);
        if (r7 == null) goto L25;
        r0 = R.id.family_badge;
        FamilyBadgeView r8 = (FamilyBadgeView) androidx.viewbinding.b.a(r14, R.id.family_badge);
        if (r8 == null) goto L25;
        r0 = R.id.family_cover;
        RoundedImageView r9 = (RoundedImageView) androidx.viewbinding.b.a(r14, R.id.family_cover);
        if (r9 == null) goto L25;
        r0 = R.id.family_type;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.family_type);
        if (r10 == null) goto L25;
        r0 = R.id.follower_desc;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.follower_desc);
        if (r11 == null) goto L25;
        r0 = R.id.member_info;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.member_info);
        if (r12 == null) goto L25;
        r0 = R.id.title;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.title);
        if (r13 == null) goto L25;
        return new o((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_item_family_square, r3, false);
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
