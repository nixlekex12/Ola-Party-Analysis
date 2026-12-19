package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.widget.MultiAvatarView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final MultiAvatarView c;

    @NonNull
    public final YYRelativeLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private p(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull MultiAvatarView r3, @NonNull YYRelativeLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static p a(@NonNull View r10) {
        int r0 = R.id.ivBg;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.ivBg);
        if (r4 == null) goto L17;
        r0 = R.id.multiAvatar;
        MultiAvatarView r5 = (MultiAvatarView) androidx.viewbinding.b.a(r10, R.id.multiAvatar);
        if (r5 == null) goto L17;
        r0 = R.id.rlInfo;
        YYRelativeLayout r6 = (YYRelativeLayout) androidx.viewbinding.b.a(r10, R.id.rlInfo);
        if (r6 == null) goto L17;
        r0 = R.id.tvChannelCount;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvChannelCount);
        if (r7 == null) goto L17;
        r0 = R.id.tvDesc;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvDesc);
        if (r8 == null) goto L17;
        r0 = R.id.tvName;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvName);
        if (r9 == null) goto L17;
        return new p((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_group_style_3, r3, false);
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
