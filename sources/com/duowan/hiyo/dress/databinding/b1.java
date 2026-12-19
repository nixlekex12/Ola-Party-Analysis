package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class b1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final Space d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private b1(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYRecyclerView r3, @NonNull Space r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static b1 a(@NonNull View r10) {
        int r0 = R.id.riv_avatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.riv_avatar);
        if (r4 == null) goto L17;
        r0 = R.id.rv_receive_commodity_list;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.rv_receive_commodity_list);
        if (r5 == null) goto L17;
        r0 = R.id.sp_bottom_line;
        Space r6 = (Space) androidx.viewbinding.b.a(r10, R.id.sp_bottom_line);
        if (r6 == null) goto L17;
        r0 = R.id.tv_btn_give_away;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_btn_give_away);
        if (r7 == null) goto L17;
        r0 = R.id.tv_desc;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_desc);
        if (r8 == null) goto L17;
        r0 = R.id.tv_nickname;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_nickname);
        if (r9 == null) goto L17;
        return new b1((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_mall_received_commodity, r3, false);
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
