package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final View c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final View i;

    @NonNull
    public final YYTextView j;

    private q(@NonNull YYConstraintLayout r1, @NonNull YYPlaceHolderView r2, @NonNull View r3, @NonNull RoundImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull View r8, @NonNull YYTextView r9) {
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
    public static q a(@NonNull View r12) {
        int r0 = R.id.actAward;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r12, R.id.actAward);
        if (r4 == null) goto L21;
        r0 = R.id.bottomBg;
        View r5 = androidx.viewbinding.b.a(r12, R.id.bottomBg);
        if (r5 == null) goto L21;
        r0 = R.id.cover;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.cover);
        if (r6 == null) goto L21;
        r0 = R.id.event_name;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.event_name);
        if (r7 == null) goto L21;
        r0 = R.id.participate_count;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.participate_count);
        if (r8 == null) goto L21;
        r0 = R.id.startTime;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.startTime);
        if (r9 == null) goto L21;
        r0 = R.id.status_bg_bar;
        View r10 = androidx.viewbinding.b.a(r12, R.id.status_bg_bar);
        if (r10 == null) goto L21;
        r0 = R.id.theme_name;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.theme_name);
        if (r11 == null) goto L21;
        return new q((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_preview_event, r3, false);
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
