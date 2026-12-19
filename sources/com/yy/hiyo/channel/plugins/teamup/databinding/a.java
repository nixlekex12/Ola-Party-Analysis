package com.yy.hiyo.channel.plugins.teamup.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYRecyclerView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final YYImageView i;

    private a(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYConstraintLayout r4, @NonNull YYImageView r5, @NonNull YYRecyclerView r6, @NonNull YYConstraintLayout r7, @NonNull YYImageView r8) {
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
    public static a a(@NonNull View r11) {
        int r0 = R.id.btn_join;
        YYImageView r4 = (YYImageView) b.a(r11, R.id.btn_join);
        if (r4 == null) goto L17;
        r0 = R.id.push_left_top_icon;
        YYImageView r5 = (YYImageView) b.a(r11, R.id.push_left_top_icon);
        if (r5 == null) goto L17;
        r0 = R.id.push_match_win;
        YYConstraintLayout r6 = (YYConstraintLayout) b.a(r11, R.id.push_match_win);
        if (r6 == null) goto L17;
        r0 = R.id.push_match_win_bg;
        YYImageView r7 = (YYImageView) b.a(r11, R.id.push_match_win_bg);
        if (r7 == null) goto L17;
        r0 = R.id.recommend_user_list;
        YYRecyclerView r8 = (YYRecyclerView) b.a(r11, R.id.recommend_user_list);
        if (r8 == null) goto L17;
        YYConstraintLayout r9 = (YYConstraintLayout) r11;
        r0 = R.id.win_closed_btn;
        YYImageView r10 = (YYImageView) b.a(r11, R.id.win_closed_btn);
        if (r10 == null) goto L17;
        return new a(r9, r4, r5, r6, r7, r8, r9, r10);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_team_up_push_view, r3, false);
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
