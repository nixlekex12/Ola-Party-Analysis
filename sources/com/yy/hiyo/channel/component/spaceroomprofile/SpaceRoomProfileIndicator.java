package com.yy.hiyo.channel.component.spaceroomprofile;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.databinding.q5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SpaceRoomProfileIndicator extends YYLinearLayout {

    @NotNull
    public static final a i = null;

    @NotNull
    private final q5 a;
    private final float b;
    private final float c;
    private final float d;
    private final float f;

    @Nullable
    private String g;

    @NotNull
    private final l h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ SpaceRoomProfileIndicator a;
        final /* synthetic */ TextPaint b;
        final /* synthetic */ TextPaint c;

        b(SpaceRoomProfileIndicator r1, TextPaint r2, TextPaint r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r4, float r5, int r6) {
            float r7 = 1;
            float r8 = r4;
            float r1 = r5 + r8;
            float r0 = ((SpaceRoomProfileIndicator.A(this.a) - r7) * r1) + r7;
            SpaceRoomProfileIndicator.u(this.a).c.setScaleX(r0);
            SpaceRoomProfileIndicator.u(this.a).c.setScaleY(r0);
            float r9 = (r7 - r5) - r8;
            SpaceRoomProfileIndicator.u(this.a).b.setScaleX(((SpaceRoomProfileIndicator.A(this.a) - r7) * r9) + r7);
            SpaceRoomProfileIndicator.u(this.a).b.setScaleY(r7 + ((SpaceRoomProfileIndicator.A(this.a) - r7) * r9));
            SpaceRoomProfileIndicator.u(this.a).f.setTranslationX(SpaceRoomProfileIndicator.C(this.a) + (SpaceRoomProfileIndicator.B(this.a) * r1));
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r5) {
            YYTextView r0 = SpaceRoomProfileIndicator.u(this.a).b;
            boolean r1 = false;
            if (r5 != 0) goto L5;
            boolean r3 = true;
        L6:
            r0.setSelected(r3);
            YYTextView r2 = SpaceRoomProfileIndicator.u(this.a).c;
            if (r5 != 1) goto L9;
            r1 = true;
        L9:
            r2.setSelected(r1);
            float r6 = r5;
            this.b.setStrokeWidth(1 - r6);
            this.c.setStrokeWidth(r6);
            return;
        L5:
            r3 = false;
            goto L6
        }
    }

    static {
        i = new a(null);
    }

    public SpaceRoomProfileIndicator(@Nullable Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        q5 r7 = q5.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…ndicatorBinding::inflate)");
        this.a = r7;
        this.b = 1.1428572f;
        float r8 = (w0.i() / 4) - w0.d(10.0f);
        this.c = r8;
        float r0 = (w0.i() - r8) - w0.d(20.0f);
        this.d = r0;
        this.f = r0 - r8;
        this.h = new l(this);
        setOrientation(1);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = q5.c(r9, this, true);
        goto L7
    }

    public SpaceRoomProfileIndicator(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        q5 r8 = q5.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…ndicatorBinding::inflate)");
        this.a = r8;
        this.b = 1.1428572f;
        float r9 = (w0.i() / 4) - w0.d(10.0f);
        this.c = r9;
        float r10 = (w0.i() - r9) - w0.d(20.0f);
        this.d = r10;
        this.f = r10 - r9;
        this.h = new l(this);
        setOrientation(1);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = q5.c(r11, this, true);
        goto L7
    }

    public static final /* synthetic */ float A(SpaceRoomProfileIndicator r0) {
        return r0.b;
    }

    public static final /* synthetic */ float B(SpaceRoomProfileIndicator r0) {
        return r0.f;
    }

    public static final /* synthetic */ float C(SpaceRoomProfileIndicator r0) {
        return r0.c;
    }

    private static final void D(ViewPager r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$viewPager");
        r0.setCurrentItem(1);
    }

    private static final void E(ViewPager r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$viewPager");
        r0.setCurrentItem(0);
    }

    public static /* synthetic */ void r(ViewPager r0, View r1) {
        E(r0, r1);
    }

    public static /* synthetic */ void s(ViewPager r0, View r1) {
        D(r0, r1);
    }

    public static final /* synthetic */ q5 u(SpaceRoomProfileIndicator r0) {
        return r0.a;
    }

    public static final /* synthetic */ String z(SpaceRoomProfileIndicator r0) {
        return r0.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setChannelInfo(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        this.g = r5;
        YYTextView r6 = this.a.c;
        Object[] r1 = new Object[1];
        ChannelDetailInfo r2 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.g).x().a1();
        if (r2 == null) goto L7;
        ChannelDynamicInfo r3 = r2.dynamicInfo;
        if (r3 == null) goto L7;
        long r4 = r3.onlines;
    L8:
        r1[0] = String.valueOf(r4);
        r6.setText(x0.l(R.string.text_space_room_profile_activity, r1));
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).wD(this.h);
        return;
    L7:
        r4 = 0;
        goto L8
    }

    public final void setViewPager(@NotNull final ViewPager r4) {
        Intrinsics.checkNotNullParameter(r4, "viewPager");
        this.a.b.setSelected(true);
        this.a.b.setScaleX(this.b);
        this.a.b.setScaleY(this.b);
        this.a.f.setTranslationX(this.c);
        TextPaint r0 = this.a.b.getPaint();
        r0.setStyle(Paint.Style.FILL_AND_STROKE);
        r0.setStrokeWidth(1.0f);
        TextPaint r1 = this.a.c.getPaint();
        r1.setStyle(Paint.Style.FILL_AND_STROKE);
        r1.setStrokeWidth(0.0f);
        r4.addOnPageChangeListener(new b(this, r0, r1));
        this.a.c.setOnClickListener(new j(r4));
        this.a.b.setOnClickListener(new k(r4));
    }
}
