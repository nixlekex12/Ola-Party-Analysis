package com.yy.hiyo.channel.plugins.family.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYTextView g;

    private h(@NonNull YYConstraintLayout r1, @NonNull YYRecyclerView r2, @NonNull YYTextView r3, @NonNull YYConstraintLayout r4, @NonNull YYConstraintLayout r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static h a(@NonNull View r9) {
        int r0 = R.id.channelMemberList;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.channelMemberList);
        if (r4 == null) goto L13;
        r0 = R.id.channelMemberNum;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.channelMemberNum);
        if (r5 == null) goto L13;
        YYConstraintLayout r6 = (YYConstraintLayout) r9;
        r0 = R.id.titleLayout;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r9, R.id.titleLayout);
        if (r7 == null) goto L13;
        r0 = R.id.titleMember;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.titleMember);
        if (r8 == null) goto L13;
        return new h(r6, r4, r5, r6, r7, r8);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_family_member_list_view, r3, false);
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
