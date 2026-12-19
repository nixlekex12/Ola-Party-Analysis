package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.gridview.MultipleCoverContainer;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.newchannellist.v5.listui.holder.RoomFrameView;
import com.yy.weight.RoundFrameLayout;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.image.RoundedImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundedImageView b;

    @NonNull
    public final RoomFrameView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final MultipleCoverContainer f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final RoundFrameLayout h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private j(@NonNull YYConstraintLayout r1, @NonNull RoundedImageView r2, @NonNull RoomFrameView r3, @NonNull RecycleImageView r4, @NonNull MultipleCoverContainer r5, @NonNull RoundImageView r6, @NonNull RoundFrameLayout r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    }

    @NonNull
    public static j a(@NonNull View r13) {
        int r0 = R.id.coverView;
        RoundedImageView r4 = (RoundedImageView) androidx.viewbinding.b.a(r13, R.id.coverView);
        if (r4 == null) goto L23;
        r0 = R.id.frame;
        RoomFrameView r5 = (RoomFrameView) androidx.viewbinding.b.a(r13, R.id.frame);
        if (r5 == null) goto L23;
        r0 = R.id.ivFlag;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.ivFlag);
        if (r6 == null) goto L23;
        r0 = R.id.multiCover;
        MultipleCoverContainer r7 = (MultipleCoverContainer) androidx.viewbinding.b.a(r13, R.id.multiCover);
        if (r7 == null) goto L23;
        r0 = R.id.multipleBg;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.multipleBg);
        if (r8 == null) goto L23;
        r0 = R.id.multipleCoverContainer;
        RoundFrameLayout r9 = (RoundFrameLayout) androidx.viewbinding.b.a(r13, R.id.multipleCoverContainer);
        if (r9 == null) goto L23;
        r0 = R.id.tvMember;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvMember);
        if (r10 == null) goto L23;
        r0 = R.id.tvNum;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvNum);
        if (r11 == null) goto L23;
        r0 = R.id.tvRoomName;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvRoomName);
        if (r12 == null) goto L23;
        return new j((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_family, r3, false);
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
