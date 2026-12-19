package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final Guideline c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final RoundConerImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private f(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull Guideline r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull RoundConerImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static f a(@NonNull View r11) {
        int r0 = R.id.bg_channel;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r11, R.id.bg_channel);
        if (r4 == null) goto L19;
        r0 = R.id.guideline;
        Guideline r5 = (Guideline) androidx.viewbinding.b.a(r11, R.id.guideline);
        if (r5 == null) goto L19;
        r0 = R.id.icon_station;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.icon_station);
        if (r6 == null) goto L19;
        r0 = R.id.iv_cd;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.iv_cd);
        if (r7 == null) goto L19;
        r0 = R.id.iv_cover;
        RoundConerImageView r8 = (RoundConerImageView) androidx.viewbinding.b.a(r11, R.id.iv_cover);
        if (r8 == null) goto L19;
        r0 = R.id.tv_listen_count;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_listen_count);
        if (r9 == null) goto L19;
        r0 = R.id.tv_song_name;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_song_name);
        if (r10 == null) goto L19;
        return new f((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_listen_together, r3, false);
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
