package com.yy.hiyo.component.publicscreen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeConstraintLayout;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYThemeConstraintLayout a;

    @NonNull
    public final YYThemeConstraintLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYThemeTextView f;

    private j(@NonNull YYThemeConstraintLayout r1, @NonNull YYThemeConstraintLayout r2, @NonNull RecycleImageView r3, @NonNull RoundImageView r4, @NonNull YYThemeTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static j a(@NonNull View r6) {
        YYThemeConstraintLayout r2 = (YYThemeConstraintLayout) r6;
        int r0 = R.id.icon_arrow;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r6, R.id.icon_arrow);
        if (r3 == null) goto L11;
        r0 = R.id.ivCover;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r6, R.id.ivCover);
        if (r4 == null) goto L11;
        r0 = R.id.tv_c_text;
        YYThemeTextView r5 = (YYThemeTextView) androidx.viewbinding.b.a(r6, R.id.tv_c_text);
        if (r5 == null) goto L11;
        return new j(r2, r2, r3, r4, r5);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r6.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_room_activity_msg, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYThemeConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
