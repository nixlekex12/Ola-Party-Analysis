package com.yy.hiyo.channel.plugins.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.guide.RoomAudienceGuideIndicator;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RoomAudienceGuideIndicator b;

    @NonNull
    public final YYViewPager c;

    @NonNull
    public final YYTextView d;

    private e(@NonNull YYRelativeLayout r1, @NonNull RoomAudienceGuideIndicator r2, @NonNull YYViewPager r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static e a(@NonNull View r4) {
        int r0 = R.id.liag_indicator;
        RoomAudienceGuideIndicator r1 = (RoomAudienceGuideIndicator) androidx.viewbinding.b.a(r4, R.id.liag_indicator);
        if (r1 == null) goto L11;
        r0 = R.id.liag_pager;
        YYViewPager r2 = (YYViewPager) androidx.viewbinding.b.a(r4, R.id.liag_pager);
        if (r2 == null) goto L11;
        r0 = R.id.liag_text;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.liag_text);
        if (r3 == null) goto L11;
        return new e((YYRelativeLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_interactive_audience_guide, r3, false);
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
