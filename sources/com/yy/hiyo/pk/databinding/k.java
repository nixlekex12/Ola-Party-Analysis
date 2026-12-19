package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final Space g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYConstraintLayout l;

    private k(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull Space r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYConstraintLayout r11) {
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
    public static k a(@NonNull View r14) {
        int r0 = R.id.reward_record_cur_pk_win_rate_tips_tv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.reward_record_cur_pk_win_rate_tips_tv);
        if (r4 == null) goto L25;
        r0 = R.id.reward_record_cur_pk_win_rate_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.reward_record_cur_pk_win_rate_tv);
        if (r5 == null) goto L25;
        r0 = R.id.reward_record_cur_tips_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.reward_record_cur_tips_tv);
        if (r6 == null) goto L25;
        r0 = R.id.reward_record_cur_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.reward_record_cur_tv);
        if (r7 == null) goto L25;
        r0 = R.id.reward_record_top_info_sp;
        Space r8 = (Space) androidx.viewbinding.b.a(r14, R.id.reward_record_top_info_sp);
        if (r8 == null) goto L25;
        r0 = R.id.reward_record_total_pk_win_rate_tips_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.reward_record_total_pk_win_rate_tips_tv);
        if (r9 == null) goto L25;
        r0 = R.id.reward_record_total_pk_win_rate_tv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.reward_record_total_pk_win_rate_tv);
        if (r10 == null) goto L25;
        r0 = R.id.reward_record_total_tips_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.reward_record_total_tips_tv);
        if (r11 == null) goto L25;
        r0 = R.id.reward_record_total_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.reward_record_total_tv);
        if (r12 == null) goto L25;
        r0 = R.id.reward_top_info_ly;
        YYConstraintLayout r13 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.reward_top_info_ly);
        if (r13 == null) goto L25;
        return new k((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_pk_history_record_top_item, r3, false);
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
