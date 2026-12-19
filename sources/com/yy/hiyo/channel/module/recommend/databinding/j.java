package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYView i;

    private j(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull RecycleImageView r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYView r8) {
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
    public static j a(@NonNull View r11) {
        int r0 = R.id.ivAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.ivAvatar);
        if (r4 == null) goto L19;
        r0 = R.id.ivTag;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.ivTag);
        if (r5 == null) goto L19;
        r0 = R.id.llOnline;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.llOnline);
        if (r6 == null) goto L19;
        r0 = R.id.tvName;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvName);
        if (r7 == null) goto L19;
        r0 = R.id.tvOnlineCount;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvOnlineCount);
        if (r8 == null) goto L19;
        r0 = R.id.tvTopRightExtra;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvTopRightExtra);
        if (r9 == null) goto L19;
        r0 = R.id.viewCard;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r11, R.id.viewCard);
        if (r10 == null) goto L19;
        return new j((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_group_channel_room, r3, false);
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
