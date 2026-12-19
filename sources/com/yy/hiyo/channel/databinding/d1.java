package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class d1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYTextView h;

    private d1(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull RoundImageView r3, @NonNull YYTextView r4, @NonNull YYLinearLayout r5, @NonNull YYImageView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static d1 a(@NonNull View r10) {
        int r0 = R.id.select_channel_categoryTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.select_channel_categoryTv);
        if (r4 == null) goto L17;
        r0 = R.id.select_channel_channelAvatarIv;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.select_channel_channelAvatarIv);
        if (r5 == null) goto L17;
        r0 = R.id.select_channel_channelNameTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.select_channel_channelNameTv);
        if (r6 == null) goto L17;
        r0 = R.id.select_channel_extraInfoContainer;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.select_channel_extraInfoContainer);
        if (r7 == null) goto L17;
        r0 = R.id.select_channel_switch;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.select_channel_switch);
        if (r8 == null) goto L17;
        r0 = R.id.select_channel_totalPeopleTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.select_channel_totalPeopleTv);
        if (r9 == null) goto L17;
        return new d1((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_select_channel_layout, r3, false);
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
