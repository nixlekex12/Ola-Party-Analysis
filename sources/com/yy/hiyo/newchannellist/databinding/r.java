package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundedImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RoundedImageView c;

    @NonNull
    public final RoundedImageView d;

    @NonNull
    public final RoundedImageView f;

    @NonNull
    public final RoundedImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final RoundedImageView i;

    private r(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull RoundedImageView r3, @NonNull RoundedImageView r4, @NonNull RoundedImageView r5, @NonNull RoundedImageView r6, @NonNull YYTextView r7, @NonNull RoundedImageView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static r a(@NonNull View r11) {
        int r0 = R.id.btnMatch;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.btnMatch);
        if (r4 == null) goto L19;
        r0 = R.id.cover;
        RoundedImageView r5 = (RoundedImageView) androidx.viewbinding.b.a(r11, R.id.cover);
        if (r5 == null) goto L19;
        r0 = R.id.fourIcon;
        RoundedImageView r6 = (RoundedImageView) androidx.viewbinding.b.a(r11, R.id.fourIcon);
        if (r6 == null) goto L19;
        r0 = R.id.oneIcon;
        RoundedImageView r7 = (RoundedImageView) androidx.viewbinding.b.a(r11, R.id.oneIcon);
        if (r7 == null) goto L19;
        r0 = R.id.threeIcon;
        RoundedImageView r8 = (RoundedImageView) androidx.viewbinding.b.a(r11, R.id.threeIcon);
        if (r8 == null) goto L19;
        r0 = R.id.title;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.title);
        if (r9 == null) goto L19;
        r0 = R.id.twoIcon;
        RoundedImageView r10 = (RoundedImageView) androidx.viewbinding.b.a(r11, R.id.twoIcon);
        if (r10 == null) goto L19;
        return new r((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_quick_join, r3, false);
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
