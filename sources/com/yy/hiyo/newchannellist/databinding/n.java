package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager2.widget.ViewPager2;
import com.live.party.R;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.holder.EventBannerWrapper;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.views.EventIndicator;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final EventBannerWrapper a;

    @NonNull
    public final EventIndicator b;

    @NonNull
    public final TextView c;

    @NonNull
    public final ViewPager2 d;

    private n(@NonNull EventBannerWrapper r1, @NonNull EventIndicator r2, @NonNull TextView r3, @NonNull ViewPager2 r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static n a(@NonNull View r4) {
        int r0 = R.id.indicator;
        EventIndicator r1 = (EventIndicator) androidx.viewbinding.b.a(r4, R.id.indicator);
        if (r1 == null) goto L11;
        r0 = R.id.title;
        TextView r2 = (TextView) androidx.viewbinding.b.a(r4, R.id.title);
        if (r2 == null) goto L11;
        r0 = R.id.view_pager;
        ViewPager2 r3 = (ViewPager2) androidx.viewbinding.b.a(r4, R.id.view_pager);
        if (r3 == null) goto L11;
        return new n((EventBannerWrapper) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_my_event_container, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public EventBannerWrapper b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
