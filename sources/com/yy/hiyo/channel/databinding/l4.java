package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class l4 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYView f;

    private l4(@NonNull YYConstraintLayout r1, @NonNull YYRecyclerView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static l4 a(@NonNull View r8) {
        int r0 = R.id.group_list;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.group_list);
        if (r4 == null) goto L13;
        r0 = R.id.tv_create_group;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_create_group);
        if (r5 == null) goto L13;
        r0 = R.id.tv_share_title;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_share_title);
        if (r6 == null) goto L13;
        r0 = R.id.view_line;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r8, R.id.view_line);
        if (r7 == null) goto L13;
        return new l4((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l4 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_share_group_panel, r3, false);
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
