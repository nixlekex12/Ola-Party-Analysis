package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class v1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final FamilyBadgeView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private v1(@NonNull View r1, @NonNull RoundImageView r2, @NonNull FamilyBadgeView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static v1 a(@NonNull View r9) {
        int r0 = R.id.imFamily;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.imFamily);
        if (r4 == null) goto L15;
        r0 = R.id.lvIv;
        FamilyBadgeView r5 = (FamilyBadgeView) androidx.viewbinding.b.a(r9, R.id.lvIv);
        if (r5 == null) goto L15;
        r0 = R.id.tvMember;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvMember);
        if (r6 == null) goto L15;
        r0 = R.id.tvName;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvName);
        if (r7 == null) goto L15;
        r0 = R.id.tvScore;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvScore);
        if (r8 == null) goto L15;
        return new v1(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_family_group, r2);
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
