package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.widget.SweepAnimLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final SweepAnimLayout d;

    @NonNull
    public final YYPlaceHolderView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final BubbleFrameLayout j;

    private z(@NonNull View r1, @NonNull CircleImageView r2, @NonNull RecycleImageView r3, @NonNull SweepAnimLayout r4, @NonNull YYPlaceHolderView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull BubbleFrameLayout r9) {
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
    public static z a(@NonNull View r12) {
        int r0 = R.id.ivAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.ivAvatar);
        if (r4 == null) goto L21;
        r0 = R.id.ivTag;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.ivTag);
        if (r5 == null) goto L21;
        r0 = R.id.sweepAnimView;
        SweepAnimLayout r6 = (SweepAnimLayout) androidx.viewbinding.b.a(r12, R.id.sweepAnimView);
        if (r6 == null) goto L21;
        r0 = R.id.tagHolder;
        YYPlaceHolderView r7 = (YYPlaceHolderView) androidx.viewbinding.b.a(r12, R.id.tagHolder);
        if (r7 == null) goto L21;
        r0 = R.id.tvName;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvName);
        if (r8 == null) goto L21;
        r0 = R.id.tvOnlineCount;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvOnlineCount);
        if (r9 == null) goto L21;
        r0 = R.id.tvTopRightExtra;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvTopRightExtra);
        if (r10 == null) goto L21;
        r0 = R.id.viewCard;
        BubbleFrameLayout r11 = (BubbleFrameLayout) androidx.viewbinding.b.a(r12, R.id.viewCard);
        if (r11 == null) goto L21;
        return new z(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_home_room_item_new, r2);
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
