package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private k(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYLinearLayout r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    public static k a(@NonNull View r13) {
        int r0 = R.id.channelAvatarIv;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.channelAvatarIv);
        if (r4 == null) goto L23;
        r0 = R.id.channelNameTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.channelNameTv);
        if (r5 == null) goto L23;
        r0 = R.id.distanceTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.distanceTv);
        if (r6 == null) goto L23;
        r0 = R.id.extraInfoContainer;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.extraInfoContainer);
        if (r7 == null) goto L23;
        r0 = R.id.hotActiveTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.hotActiveTv);
        if (r8 == null) goto L23;
        r0 = R.id.joinChannelBtn;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.joinChannelBtn);
        if (r9 == null) goto L23;
        r0 = R.id.newTagTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.newTagTv);
        if (r10 == null) goto L23;
        r0 = R.id.tagTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tagTv);
        if (r11 == null) goto L23;
        r0 = R.id.totalPeopleTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.totalPeopleTv);
        if (r12 == null) goto L23;
        return new k((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_item_channel_new, r3, false);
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
