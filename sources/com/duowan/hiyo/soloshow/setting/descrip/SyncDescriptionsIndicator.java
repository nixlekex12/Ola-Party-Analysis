package com.duowan.hiyo.soloshow.setting.descrip;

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

/* JADX INFO: loaded from: classes2.dex */
public final class SyncDescriptionsIndicator extends YYLinearLayout {

    public static final class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ SyncDescriptionsIndicator a;

        a(SyncDescriptionsIndicator r1) {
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

    public SyncDescriptionsIndicator(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        setOrientation(0);
    }

    public SyncDescriptionsIndicator(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        setOrientation(0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setViewPager(@NotNull ViewPager r9) {
        Intrinsics.checkNotNullParameter(r9, "viewPager");
        PagerAdapter r0 = r9.getAdapter();
        removeAllViews();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getCount() != 1) goto L7;
        return;
    L7:
        int r1 = r0.getCount();
        int r3 = 0;
    L8:
        if (r3 >= r1) goto L18;
        View r4 = new RecycleImageView(getContext());
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(w0.d(8.0f), w0.d(8.0f));
        r5.gravity = 16;
        if (r3 != 0) goto L12;
        int r6 = 0;
    L13:
        r5.setMarginStart(r6);
        r4.setBackgroundResource(R.drawable.selector_sync_setting_indicator);
        if (r3 != 0) goto L16;
        boolean r7 = true;
    L17:
        r4.setSelected(r7);
        addView(r4, r5);
        r3 = r3 + 1;
        goto L8
    L16:
        r7 = false;
        goto L17
    L12:
        r6 = w0.d(10.0f);
        goto L13
    L18:
        r9.addOnPageChangeListener(new a(this));
    }
}
