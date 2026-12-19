package com.yy.hiyo.channel.plugins.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.guide.RoomOwnerGuideIndicator;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final RoomOwnerGuideIndicator c;

    @NonNull
    public final YYViewPager d;

    @NonNull
    public final YYTextView f;

    private g(@NonNull YYRelativeLayout r1, @NonNull YYImageView r2, @NonNull RoomOwnerGuideIndicator r3, @NonNull YYViewPager r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static g a(@NonNull View r8) {
        int r0 = R.id.lirog_close;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.lirog_close);
        if (r4 == null) goto L13;
        r0 = R.id.lirog_indicator;
        RoomOwnerGuideIndicator r5 = (RoomOwnerGuideIndicator) androidx.viewbinding.b.a(r8, R.id.lirog_indicator);
        if (r5 == null) goto L13;
        r0 = R.id.lirog_pager;
        YYViewPager r6 = (YYViewPager) androidx.viewbinding.b.a(r8, R.id.lirog_pager);
        if (r6 == null) goto L13;
        r0 = R.id.lirog_text;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.lirog_text);
        if (r7 == null) goto L13;
        return new g((YYRelativeLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_interactive_room_owner_guide, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
