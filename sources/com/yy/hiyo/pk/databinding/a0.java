package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYRecyclerView d;

    private a0(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYView r3, @NonNull YYRecyclerView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static a0 a(@NonNull View r4) {
        int r0 = R.id.reward_nav_back_iv;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.reward_nav_back_iv);
        if (r1 == null) goto L11;
        r0 = R.id.reward_nav_line_v;
        YYView r2 = (YYView) androidx.viewbinding.b.a(r4, R.id.reward_nav_line_v);
        if (r2 == null) goto L11;
        r0 = R.id.reward_record_rv;
        YYRecyclerView r3 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.reward_record_rv);
        if (r3 == null) goto L11;
        return new a0(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_pk_history_record, r2);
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
