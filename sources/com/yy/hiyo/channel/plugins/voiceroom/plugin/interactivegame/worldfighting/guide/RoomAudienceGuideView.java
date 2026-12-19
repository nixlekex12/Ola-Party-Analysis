package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.guide;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.game.databinding.e;
import com.yy.weight.viewpager.YYViewPager;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RoomAudienceGuideView extends YYRelativeLayout {

    @NotNull
    private final e a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    public static final class a extends PagerAdapter {
        final /* synthetic */ RoomAudienceGuideView h;

        a(RoomAudienceGuideView r1) {
            this.h = r1;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r1, "container");
            Intrinsics.checkNotNullParameter(r3, "item");
            r1.removeView((View) r3);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 3;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "container");
            if (r3 != 0) goto L5;
            RecycleImageView r4 = RoomAudienceGuideView.V(this.h);
        L9:
            r2.addView(r4);
            return r4;
        L5:
            if (r3 == 1) goto L7;
            r4 = RoomAudienceGuideView.W(this.h);
            goto L9
        L7:
            r4 = RoomAudienceGuideView.X(this.h);
            goto L9
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "item");
            return Intrinsics.c(r2, r3);
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ RoomAudienceGuideView a;

        b(RoomAudienceGuideView r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            YYTextView r0 = RoomAudienceGuideView.U(this.a).d;
            if (r3 != 0) goto L5;
            int r4 = R.string.text_interactive_room_owner_guide_one;
        L9:
            r0.setText(x0.k(r4));
            return;
        L5:
            if (r3 == 1) goto L7;
            r4 = R.string.text_interactive_room_owner_guide_three;
            goto L9
        L7:
            r4 = R.string.text_interactive_room_owner_guide_two;
            goto L9
        }
    }

    public RoomAudienceGuideView(@Nullable Context r5) {
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        e r7 = e.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…nceGuideBinding::inflate)");
        this.a = r7;
        this.b = k.b(new RoomAudienceGuideView$mImageViewOne$2(this));
        this.c = k.b(new RoomAudienceGuideView$mImageViewTwo$2(this));
        this.d = k.b(new RoomAudienceGuideView$mImageViewThree$2(this));
        setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.guide.b());
        r7.c.setAdapter(new a(this));
        RoomAudienceGuideIndicator r0 = r7.b;
        YYViewPager r1 = r7.c;
        Intrinsics.checkNotNullExpressionValue(r1, "mBinding.liagPager");
        r0.setViewPager(r1);
        r7.c.addOnPageChangeListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = e.c(r8, this, true);
        goto L7
    }

    public RoomAudienceGuideView(@Nullable Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        e r7 = e.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…nceGuideBinding::inflate)");
        this.a = r7;
        this.b = k.b(new RoomAudienceGuideView$mImageViewOne$2(this));
        this.c = k.b(new RoomAudienceGuideView$mImageViewTwo$2(this));
        this.d = k.b(new RoomAudienceGuideView$mImageViewThree$2(this));
        setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.guide.b());
        r7.c.setAdapter(new a(this));
        RoomAudienceGuideIndicator r8 = r7.b;
        YYViewPager r0 = r7.c;
        Intrinsics.checkNotNullExpressionValue(r0, "mBinding.liagPager");
        r8.setViewPager(r0);
        r7.c.addOnPageChangeListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = e.c(r9, this, true);
        goto L7
    }

    public RoomAudienceGuideView(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        e r8 = e.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…nceGuideBinding::inflate)");
        this.a = r8;
        this.b = k.b(new RoomAudienceGuideView$mImageViewOne$2(this));
        this.c = k.b(new RoomAudienceGuideView$mImageViewTwo$2(this));
        this.d = k.b(new RoomAudienceGuideView$mImageViewThree$2(this));
        setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.guide.b());
        r8.c.setAdapter(new a(this));
        RoomAudienceGuideIndicator r9 = r8.b;
        YYViewPager r10 = r8.c;
        Intrinsics.checkNotNullExpressionValue(r10, "mBinding.liagPager");
        r9.setViewPager(r10);
        r8.c.addOnPageChangeListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = e.c(r11, this, true);
        goto L7
    }

    public static /* synthetic */ void S(View r0) {
        T(r0);
    }

    private static final void T(View r0) {
    }

    public static final /* synthetic */ e U(RoomAudienceGuideView r0) {
        return r0.a;
    }

    public static final /* synthetic */ RecycleImageView V(RoomAudienceGuideView r0) {
        return r0.getMImageViewOne();
    }

    public static final /* synthetic */ RecycleImageView W(RoomAudienceGuideView r0) {
        return r0.getMImageViewThree();
    }

    public static final /* synthetic */ RecycleImageView X(RoomAudienceGuideView r0) {
        return r0.getMImageViewTwo();
    }

    private final RecycleImageView getMImageViewOne() {
        return (RecycleImageView) this.b.getValue();
    }

    private final RecycleImageView getMImageViewThree() {
        return (RecycleImageView) this.d.getValue();
    }

    private final RecycleImageView getMImageViewTwo() {
        return (RecycleImageView) this.c.getValue();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
