package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.guide;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class RoomAudienceGuideIndicator extends YYLinearLayout {

    public static final class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ RoomAudienceGuideIndicator a;

        a(RoomAudienceGuideIndicator r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r6) {
            int r0 = this.a.getChildCount();
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L9;
            View r3 = this.a.getChildAt(r2);
            if (r2 != r6) goto L7;
            boolean r4 = true;
        L8:
            r3.setSelected(r4);
            r2 = r2 + 1;
            goto L3
        L7:
            r4 = false;
            goto L8
        }
    }

    public RoomAudienceGuideIndicator(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        setOrientation(0);
    }

    public RoomAudienceGuideIndicator(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        setOrientation(0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setViewPager(@NotNull ViewPager r8) {
        Intrinsics.checkNotNullParameter(r8, "viewPager");
        PagerAdapter r0 = r8.getAdapter();
        removeAllViews();
        if (r0 == null) goto L20;
        int r1 = r0.getCount();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L15;
        View r3 = new RecycleImageView(getContext());
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(w0.d(6.0f), w0.d(6.0f));
        r4.gravity = 16;
        if (r2 != 0) goto L9;
        int r5 = 0;
    L10:
        r4.setMarginStart(r5);
        r3.setBackgroundResource(R.drawable.selector_interactive_audience_guide_indicator);
        if (r2 != 0) goto L13;
        boolean r6 = true;
    L14:
        r3.setSelected(r6);
        addView(r3, r4);
        r2 = r2 + 1;
        goto L5
    L13:
        r6 = false;
        goto L14
    L9:
        r5 = w0.d(5.0f);
        goto L10
    L15:
        r8.addOnPageChangeListener(new a(this));
        return;
    }
}
