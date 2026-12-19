package com.yy.hiyo.channel.subpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final ImageListView b;

    @NonNull
    public final View c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final FamilyBadgeView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    private e(@NonNull View r1, @NonNull ImageListView r2, @NonNull View r3, @NonNull YYConstraintLayout r4, @NonNull RoundImageView r5, @NonNull FamilyBadgeView r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12) {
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
    }

    @NonNull
    public static e a(@NonNull View r15) {
        int r0 = R.id.avatarList;
        ImageListView r4 = (ImageListView) androidx.viewbinding.b.a(r15, R.id.avatarList);
        if (r4 == null) goto L27;
        r0 = R.id.divider;
        View r5 = androidx.viewbinding.b.a(r15, R.id.divider);
        if (r5 == null) goto L27;
        r0 = R.id.infoLayout;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.infoLayout);
        if (r6 == null) goto L27;
        r0 = R.id.ivAvatar;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.ivAvatar);
        if (r7 == null) goto L27;
        r0 = R.id.ivBadge;
        FamilyBadgeView r8 = (FamilyBadgeView) androidx.viewbinding.b.a(r15, R.id.ivBadge);
        if (r8 == null) goto L27;
        r0 = R.id.ivMember;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivMember);
        if (r9 == null) goto L27;
        r0 = R.id.tvCategory;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvCategory);
        if (r10 == null) goto L27;
        r0 = R.id.tvJoin;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvJoin);
        if (r11 == null) goto L27;
        r0 = R.id.tvMember;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvMember);
        if (r12 == null) goto L27;
        r0 = R.id.tvName;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvName);
        if (r13 == null) goto L27;
        r0 = R.id.tvOnline;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvOnline);
        if (r14 == null) goto L27;
        return new e(r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_drawer_family_module, r2);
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
