package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private m(@NonNull View r1, @NonNull RoundImageView r2, @NonNull RoundImageView r3, @NonNull YYConstraintLayout r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static m a(@NonNull View r10) {
        int r0 = R.id.avatar_first_seat;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.avatar_first_seat);
        if (r4 == null) goto L17;
        r0 = R.id.avatar_second_seat;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.avatar_second_seat);
        if (r5 == null) goto L17;
        r0 = R.id.mMiniRoot;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r10, R.id.mMiniRoot);
        if (r6 == null) goto L17;
        r0 = R.id.mini_status_ico;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.mini_status_ico);
        if (r7 == null) goto L17;
        r0 = R.id.play_type_tip;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.play_type_tip);
        if (r8 == null) goto L17;
        r0 = R.id.seat_num;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.seat_num);
        if (r9 == null) goto L17;
        return new m(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_group_play_pannel_mini_view, r2);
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
