package com.yy.hiyo.channel.plugins.pickme.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final Space d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final Space g;

    private e(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull YYImageView r3, @NonNull Space r4, @NonNull YYTextView r5, @NonNull Space r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static e a(@NonNull View r9) {
        int r0 = R.id.level_item_effect_iv;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.level_item_effect_iv);
        if (r4 == null) goto L15;
        r0 = R.id.level_item_iv;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.level_item_iv);
        if (r5 == null) goto L15;
        r0 = R.id.level_item_iv_sp;
        Space r6 = (Space) androidx.viewbinding.b.a(r9, R.id.level_item_iv_sp);
        if (r6 == null) goto L15;
        r0 = R.id.level_item_num_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.level_item_num_tv);
        if (r7 == null) goto L15;
        r0 = R.id.level_item_num_tv_sp;
        Space r8 = (Space) androidx.viewbinding.b.a(r9, R.id.level_item_num_tv_sp);
        if (r8 == null) goto L15;
        return new e((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_pick_me_cp_level_intro_item, r3, false);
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
