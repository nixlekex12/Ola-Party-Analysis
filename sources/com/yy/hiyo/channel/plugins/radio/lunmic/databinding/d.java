package com.yy.hiyo.channel.plugins.radio.lunmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYView g;

    private d(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull YYTextView r3, @NonNull YYView r4, @NonNull YYConstraintLayout r5, @NonNull YYView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static d a(@NonNull View r9) {
        int r0 = R.id.anchorListView;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.anchorListView);
        if (r4 == null) goto L15;
        r0 = R.id.btnAddSchedule;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.btnAddSchedule);
        if (r5 == null) goto L15;
        r0 = R.id.dot;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r9, R.id.dot);
        if (r6 == null) goto L15;
        r0 = R.id.emptyContainer;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r9, R.id.emptyContainer);
        if (r7 == null) goto L15;
        r0 = R.id.headLine;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r9, R.id.headLine);
        if (r8 == null) goto L15;
        return new d(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_anchor_schedule_tab_page, r2);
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
