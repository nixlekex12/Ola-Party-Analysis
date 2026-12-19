package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.guide;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.game.databinding.g;
import com.yy.weight.viewpager.YYViewPager;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RoomOwnerGuideView extends YYRelativeLayout {

    @NotNull
    private final Function0<Unit> a;

    @NotNull
    private final g b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    public static final class a extends PagerAdapter {
        final /* synthetic */ RoomOwnerGuideView h;

        a(RoomOwnerGuideView r1) {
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
            RecycleImageView r4 = RoomOwnerGuideView.X(this.h);
        L9:
            r2.addView(r4);
            return r4;
        L5:
            if (r3 == 1) goto L7;
            r4 = RoomOwnerGuideView.Y(this.h);
            goto L9
        L7:
            r4 = RoomOwnerGuideView.Z(this.h);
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
        final /* synthetic */ RoomOwnerGuideView a;

        b(RoomOwnerGuideView r1) {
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
            YYTextView r0 = RoomOwnerGuideView.W(this.a).f;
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

    public RoomOwnerGuideView(@NotNull final Context r5, @NotNull Function0<Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super(r5);
        this.a = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        g r8 = g.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…nerGuideBinding::inflate)");
        this.b = r8;
        this.c = k.b(new RoomOwnerGuideView$mImageViewOne$2(r5));
        this.d = k.b(new RoomOwnerGuideView$mImageViewTwo$2(r5));
        this.f = k.b(new RoomOwnerGuideView$mImageViewThree$2(r5));
        setOnClickListener(new c());
        r8.b.setOnClickListener(new d(this));
        r8.d.setAdapter(new a(this));
        RoomOwnerGuideIndicator r9 = r8.c;
        YYViewPager r0 = r8.d;
        Intrinsics.checkNotNullExpressionValue(r0, "mBinding.lirogPager");
        r9.setViewPager(r0);
        r8.d.addOnPageChangeListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = g.c(r10, this, true);
        goto L7
    }

    public static /* synthetic */ void S(View r0) {
        U(r0);
    }

    public static /* synthetic */ void T(RoomOwnerGuideView r0, View r1) {
        V(r0, r1);
    }

    private static final void U(View r0) {
    }

    private static final void V(RoomOwnerGuideView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.invoke();
    }

    public static final /* synthetic */ g W(RoomOwnerGuideView r0) {
        return r0.b;
    }

    public static final /* synthetic */ RecycleImageView X(RoomOwnerGuideView r0) {
        return r0.getMImageViewOne();
    }

    public static final /* synthetic */ RecycleImageView Y(RoomOwnerGuideView r0) {
        return r0.getMImageViewThree();
    }

    public static final /* synthetic */ RecycleImageView Z(RoomOwnerGuideView r0) {
        return r0.getMImageViewTwo();
    }

    private final RecycleImageView getMImageViewOne() {
        return (RecycleImageView) this.c.getValue();
    }

    private final RecycleImageView getMImageViewThree() {
        return (RecycleImageView) this.f.getValue();
    }

    private final RecycleImageView getMImageViewTwo() {
        return (RecycleImageView) this.d.getValue();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
