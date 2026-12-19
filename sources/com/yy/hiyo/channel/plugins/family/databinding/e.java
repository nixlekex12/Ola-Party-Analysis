package com.yy.hiyo.channel.plugins.family.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final FamilyBadgeView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYTextView h;

    private e(@NonNull ConstraintLayout r1, @NonNull RoundImageView r2, @NonNull FamilyBadgeView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYImageView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static e a(@NonNull View r10) {
        int r0 = R.id.familyIcon;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.familyIcon);
        if (r4 == null) goto L17;
        r0 = R.id.familyMedal;
        FamilyBadgeView r5 = (FamilyBadgeView) androidx.viewbinding.b.a(r10, R.id.familyMedal);
        if (r5 == null) goto L17;
        r0 = R.id.familyName;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.familyName);
        if (r6 == null) goto L17;
        r0 = R.id.familyTopic;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.familyTopic);
        if (r7 == null) goto L17;
        r0 = R.id.userIcon;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.userIcon);
        if (r8 == null) goto L17;
        r0 = R.id.userNum;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.userNum);
        if (r9 == null) goto L17;
        return new e((ConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_family_card_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
