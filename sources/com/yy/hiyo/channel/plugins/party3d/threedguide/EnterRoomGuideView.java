package com.yy.hiyo.channel.plugins.party3d.threedguide;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.plugins.party3d.databinding.v;
import com.yy.weight.extensions.k;
import com.yy.weight.viewpager.YYViewPager;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class EnterRoomGuideView extends YYRelativeLayout {

    @NotNull
    public static final b h = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final d c;

    @NotNull
    private final v d;

    @NotNull
    private final List<e> f;
    private float g;

    @SourceDebugExtension
    public static final class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ EnterRoomGuideView a;

        a(EnterRoomGuideView r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r5) {
            Iterator r0 = EnterRoomGuideView.W(this.a).iterator();
            int r1 = 0;
        L4:
            if (r0.hasNext() == false) goto L13;
            Object r2 = r0.next();
            int r3 = r1 + 1;
            if (r1 >= 0) goto L8;
            r.v();
        L8:
            e r4 = (e) r2;
            if (r1 != r5) goto L11;
            r4.T();
        L12:
            r1 = r3;
            goto L4
        L11:
            r4.S();
            goto L12
        L13:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "animation_expose").p("room_id", EnterRoomGuideView.T(this.a)).p("pop_up_type", String.valueOf(r5 + 1)).p("game_id", EnterRoomGuideView.V(this.a)));
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c extends PagerAdapter {
        final /* synthetic */ EnterRoomGuideView h;

        c(EnterRoomGuideView r1) {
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
            return EnterRoomGuideView.W(this.h).size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "container");
            e r4 = (e) EnterRoomGuideView.W(this.h).get(r3);
            r2.addView(r4);
            return r4;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "item");
            return Intrinsics.c(r2, r3);
        }
    }

    static {
        h = new b(null);
    }

    public EnterRoomGuideView(@NotNull String r22, @NotNull String r23, @NotNull Context r24, @NotNull d r25) {
        Intrinsics.checkNotNullParameter(r22, "mCid");
        Intrinsics.checkNotNullParameter(r23, "mPluginId");
        Intrinsics.checkNotNullParameter(r24, "context");
        Intrinsics.checkNotNullParameter(r25, "mListener");
        super(r24);
        this.a = r22;
        this.b = r23;
        this.c = r25;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r0 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L5
        v r1 = v.c(r0, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r1, "bindingInflate(this, Vie…oomGuideBinding::inflate)");
        this.d = r1;
        ResPersistUtils.Dir r13 = ResPersistUtils.Dir.SPLASH;
        String r7 = ResPersistUtils.f(r13, "https://o-static.ihago.net/ikxd/2ac209e978caf58fff3b33358c1d6e99/zuoyou.mp4");
        Intrinsics.checkNotNullExpressionValue(r7, "fetchFilePath(ResPersist…33358c1d6e99/zuoyou.mp4\")");
        String r8 = ResPersistUtils.f(r13, "https://o-static.ihago.net/ikxd/d796f1c5da6168ba0e8490c744bc1050/fangdasuoxiao.mp4");
        Intrinsics.checkNotNullExpressionValue(r8, "fetchFilePath(ResPersist…c1050/fangdasuoxiao.mp4\")");
        String r9 = ResPersistUtils.f(r13, "https://o-static.ihago.net/ikxd/bb4ed935da1d619e574513a9ee703d13/fangxiangpan.mp4");
        Intrinsics.checkNotNullExpressionValue(r9, "fetchFilePath(ResPersist…703d13/fangxiangpan.mp4\")");
        this.f = r.r(new e[]{new e(0, r24, R.string.party3d_guide_text_one, R.drawable.bg_3d_enter_guide_three, r7), new e(1, r24, R.string.party3d_guide_text_two, R.drawable.bg_3d_enter_guide_two, r8), new e(2, r24, R.string.party3d_guide_text_three, R.drawable.bg_3d_enter_guide_one, r9)});
        d1.u("has_3d_enter_room_guide_show_" + com.yy.appbase.account.b.n(), true);
        k.k(r1.b, 0, new AnonymousClass1(this), 1, null);
        int r3 = (int) ((((float) w0.i()) - ((float) w0.d(250.0f))) / ((float) 2));
        r1.d.setPaddingRelative(r3, 0, r3, 0);
        r1.d.setOffscreenPageLimit(3);
        r1.d.setPageMargin(w0.d(20.0f));
        r1.d.setPageTransformer(true, new f());
        r1.d.setAdapter(new c(this));
        r1.d.addOnPageChangeListener(new a(this));
        EnterRoomGuideIndicator r4 = r1.c;
        YYViewPager r5 = r1.d;
        Intrinsics.checkNotNullExpressionValue(r5, "mBinding.vergPager");
        r4.setViewPager(r5);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "animation_expose").p("room_id", this.a).p("pop_up_type", "1").p("game_id", this.b));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r6 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");
        r1 = v.c(r6, this, true);
        goto L7
    }

    public static final /* synthetic */ v S(EnterRoomGuideView r0) {
        return r0.d;
    }

    public static final /* synthetic */ String T(EnterRoomGuideView r0) {
        return r0.a;
    }

    public static final /* synthetic */ d U(EnterRoomGuideView r0) {
        return r0.c;
    }

    public static final /* synthetic */ String V(EnterRoomGuideView r0) {
        return r0.b;
    }

    public static final /* synthetic */ List W(EnterRoomGuideView r0) {
        return r0.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r5) {
        if (r5 == null) goto L15;
        if (this.d.d.getCurrentItem() != 2) goto L15;
        int r0 = r5.getAction();
        if (r0 != 0) goto L8;
        m.l("EnterRoomGuideView", "dispatchTouchEvent down " + r5, new Object[0]);
        this.g = r5.getX();
        goto L15
    L8:
        if (r0 != 1) goto L15;
        m.l("EnterRoomGuideView", "dispatchTouchEvent up " + r5, new Object[0]);
        if ((this.g - r5.getX()) < 70.0f) goto L15;
        this.c.close();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "animation_stop_click").p("room_id", this.a).p("pop_up_type", "3").p("game_id", this.b));
    L15:
        return super.dispatchTouchEvent(r5);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator<T> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((e) r0.next()).destroy();
        goto L4
    }
}
