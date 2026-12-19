package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class g2 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final View c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final YYRelativeLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYLinearLayout i;

    @NonNull
    public final YYRelativeLayout j;

    private g2(@NonNull YYRelativeLayout r1, @NonNull RecycleImageView r2, @NonNull View r3, @NonNull YYTextView r4, @NonNull YYRecyclerView r5, @NonNull YYRelativeLayout r6, @NonNull YYTextView r7, @NonNull YYLinearLayout r8, @NonNull YYRelativeLayout r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static g2 a(@NonNull View r12) {
        int r0 = R.id.closeBtn;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.closeBtn);
        if (r4 == null) goto L19;
        r0 = R.id.vdsMyRoomIcon;
        View r5 = androidx.viewbinding.b.a(r12, R.id.vdsMyRoomIcon);
        if (r5 == null) goto L19;
        r0 = R.id.vdsg_fast_match;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.vdsg_fast_match);
        if (r6 == null) goto L19;
        r0 = R.id.vdsg_list;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.vdsg_list);
        if (r7 == null) goto L19;
        r0 = R.id.vdsg_my_room;
        YYRelativeLayout r8 = (YYRelativeLayout) androidx.viewbinding.b.a(r12, R.id.vdsg_my_room);
        if (r8 == null) goto L19;
        r0 = R.id.vdsg_tip;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.vdsg_tip);
        if (r9 == null) goto L19;
        r0 = R.id.vdsg_top;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.vdsg_top);
        if (r10 == null) goto L19;
        YYRelativeLayout r11 = (YYRelativeLayout) r12;
        return new g2(r11, r4, r5, r6, r7, r8, r9, r10, r11);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_dress_save_guide, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
