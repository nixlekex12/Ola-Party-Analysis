package com.yy.hiyo.channel.subpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYProgressBar f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private c(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull RecycleImageView r4, @NonNull YYProgressBar r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static c a(@NonNull View r11) {
        int r0 = R.id.contentText;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.contentText);
        if (r4 == null) goto L19;
        r0 = R.id.descText;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.descText);
        if (r5 == null) goto L19;
        r0 = R.id.icon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.icon);
        if (r6 == null) goto L19;
        r0 = R.id.progress;
        YYProgressBar r7 = (YYProgressBar) androidx.viewbinding.b.a(r11, R.id.progress);
        if (r7 == null) goto L19;
        r0 = R.id.tipsIcon;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.tipsIcon);
        if (r8 == null) goto L19;
        r0 = R.id.tipsText;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tipsText);
        if (r9 == null) goto L19;
        r0 = R.id.title;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.title);
        if (r10 == null) goto L19;
        return new c((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_drawer_live_data_layout_v2_task_item, r3, false);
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
