package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.widget.MultiAvatarView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class z implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final Space f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final MultiAvatarView i;

    @NonNull
    public final BubbleFrameLayout j;

    @NonNull
    public final YYView k;

    private z(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull RecycleImageView r3, @NonNull YYLinearLayout r4, @NonNull Space r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull MultiAvatarView r8, @NonNull BubbleFrameLayout r9, @NonNull YYView r10) {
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
    public static z a(@NonNull View r13) {
        int r0 = R.id.ivIcon;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.ivIcon);
        if (r4 == null) goto L23;
        r0 = R.id.ivTag;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.ivTag);
        if (r5 == null) goto L23;
        r0 = R.id.llOnline;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.llOnline);
        if (r6 == null) goto L23;
        r0 = R.id.spaceAvatars;
        Space r7 = (Space) androidx.viewbinding.b.a(r13, R.id.spaceAvatars);
        if (r7 == null) goto L23;
        r0 = R.id.tvName;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvName);
        if (r8 == null) goto L23;
        r0 = R.id.tvOnlineCount;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvOnlineCount);
        if (r9 == null) goto L23;
        r0 = R.id.viewAvatars;
        MultiAvatarView r10 = (MultiAvatarView) androidx.viewbinding.b.a(r13, R.id.viewAvatars);
        if (r10 == null) goto L23;
        r0 = R.id.viewCard;
        BubbleFrameLayout r11 = (BubbleFrameLayout) androidx.viewbinding.b.a(r13, R.id.viewCard);
        if (r11 == null) goto L23;
        r0 = R.id.viewIconBg;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r13, R.id.viewIconBg);
        if (r12 == null) goto L23;
        return new z((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_official_channel_base, r3, false);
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
