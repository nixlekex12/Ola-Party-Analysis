package com.yy.hiyo.channel.plugins.family.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final FamilyBadgeView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final RoundedImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    private b(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYView r3, @NonNull FamilyBadgeView r4, @NonNull YYView r5, @NonNull RoundedImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYImageView r9, @NonNull YYTextView r10, @NonNull YYTextView r11) {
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
    public static b a(@NonNull View r14) {
        int r0 = R.id.btn_share;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.btn_share);
        if (r4 == null) goto L25;
        r0 = R.id.divider;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r14, R.id.divider);
        if (r5 == null) goto L25;
        r0 = R.id.family_badge;
        FamilyBadgeView r6 = (FamilyBadgeView) androidx.viewbinding.b.a(r14, R.id.family_badge);
        if (r6 == null) goto L25;
        r0 = R.id.family_bg;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r14, R.id.family_bg);
        if (r7 == null) goto L25;
        r0 = R.id.family_cover;
        RoundedImageView r8 = (RoundedImageView) androidx.viewbinding.b.a(r14, R.id.family_cover);
        if (r8 == null) goto L25;
        r0 = R.id.family_title;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.family_title);
        if (r9 == null) goto L25;
        r0 = R.id.family_type;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.family_type);
        if (r10 == null) goto L25;
        r0 = R.id.icon_member;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.icon_member);
        if (r11 == null) goto L25;
        r0 = R.id.member_info;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.member_info);
        if (r12 == null) goto L25;
        r0 = R.id.title;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.title);
        if (r13 == null) goto L25;
        return new b(r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.dialog_share_family, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
