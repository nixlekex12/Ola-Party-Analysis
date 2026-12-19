package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.widget.MarqueeTextView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class h0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final MarqueeTextView i;

    private h0(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull RecycleImageView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull MarqueeTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static h0 a(@NonNull View r11) {
        int r0 = R.id.ivCover;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.ivCover);
        if (r4 == null) goto L19;
        r0 = R.id.ivFlag;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.ivFlag);
        if (r5 == null) goto L19;
        r0 = R.id.ivLiveIcon;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.ivLiveIcon);
        if (r6 == null) goto L19;
        r0 = R.id.ivOnline;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.ivOnline);
        if (r7 == null) goto L19;
        r0 = R.id.tvName;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvName);
        if (r8 == null) goto L19;
        r0 = R.id.tvOnline;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvOnline);
        if (r9 == null) goto L19;
        r0 = R.id.tvSinging;
        MarqueeTextView r10 = (MarqueeTextView) androidx.viewbinding.b.a(r11, R.id.tvSinging);
        if (r10 == null) goto L19;
        return new h0((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_more_list_radio_live_channel, r3, false);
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
