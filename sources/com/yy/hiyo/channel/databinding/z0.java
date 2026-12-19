package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundConerImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class z0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RoundConerImageView c;

    @NonNull
    public final ViewStub d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private z0(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull RoundConerImageView r3, @NonNull ViewStub r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static z0 a(@NonNull View r9) {
        int r0 = R.id.icon_tag;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.icon_tag);
        if (r4 == null) goto L15;
        r0 = R.id.iv_game_cover;
        RoundConerImageView r5 = (RoundConerImageView) androidx.viewbinding.b.a(r9, R.id.iv_game_cover);
        if (r5 == null) goto L15;
        r0 = R.id.layout_game_download_view_stub;
        ViewStub r6 = (ViewStub) androidx.viewbinding.b.a(r9, R.id.layout_game_download_view_stub);
        if (r6 == null) goto L15;
        r0 = R.id.tv_game_name;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_game_name);
        if (r7 == null) goto L15;
        r0 = R.id.tv_label;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_label);
        if (r8 == null) goto L15;
        return new z0((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_group_game_list_channel, r3, false);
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
