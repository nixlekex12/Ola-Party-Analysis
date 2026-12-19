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
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final View g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private s(@NonNull YYConstraintLayout r1, @NonNull YYPlaceHolderView r2, @NonNull RoundImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull View r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static s a(@NonNull View r11) {
        int r0 = R.id.actAward;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r11, R.id.actAward);
        if (r4 == null) goto L19;
        r0 = R.id.cover;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.cover);
        if (r5 == null) goto L19;
        r0 = R.id.event_name;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.event_name);
        if (r6 == null) goto L19;
        r0 = R.id.status;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.status);
        if (r7 == null) goto L19;
        r0 = R.id.status_bg_bar;
        View r8 = androidx.viewbinding.b.a(r11, R.id.status_bg_bar);
        if (r8 == null) goto L19;
        r0 = R.id.theme_name;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.theme_name);
        if (r9 == null) goto L19;
        r0 = R.id.tvOnlineCount;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvOnlineCount);
        if (r10 == null) goto L19;
        return new s((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_recommend_event, r3, false);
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
