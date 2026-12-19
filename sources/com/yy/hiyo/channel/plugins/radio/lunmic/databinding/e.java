package com.yy.hiyo.channel.plugins.radio.lunmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.widget.RoomFollowView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final RoomFollowView g;

    @NonNull
    public final YYRecyclerView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private e(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYImageView r3, @NonNull RoundImageView r4, @NonNull YYTextView r5, @NonNull RoomFollowView r6, @NonNull YYRecyclerView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static e a(@NonNull View r12) {
        int r0 = R.id.background;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r12, R.id.background);
        if (r4 == null) goto L21;
        r0 = R.id.btnNoticeEdit;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.btnNoticeEdit);
        if (r5 == null) goto L21;
        r0 = R.id.channelCover;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.channelCover);
        if (r6 == null) goto L21;
        r0 = R.id.channelName;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.channelName);
        if (r7 == null) goto L21;
        r0 = R.id.followView;
        RoomFollowView r8 = (RoomFollowView) androidx.viewbinding.b.a(r12, R.id.followView);
        if (r8 == null) goto L21;
        r0 = R.id.programList;
        YYRecyclerView r9 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.programList);
        if (r9 == null) goto L21;
        r0 = R.id.scheduleEntry;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.scheduleEntry);
        if (r10 == null) goto L21;
        r0 = R.id.tvNotice;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvNotice);
        if (r11 == null) goto L21;
        return new e((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_loop_mic_anchor_program, r3, false);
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
