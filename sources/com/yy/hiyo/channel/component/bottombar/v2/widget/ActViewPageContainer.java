package com.yy.hiyo.channel.component.bottombar.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.cbase.context.pagelifecycle.d;
import com.yy.hiyo.channel.component.bottombar.d0;
import com.yy.hiyo.channel.databinding.c;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerShake;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActViewPageContainer extends YYConstraintLayout implements d {

    @NotNull
    private final c d;
    public Function0<Unit> f;

    @Nullable
    private d0 g;

    @Nullable
    private Function1<? super Boolean, Unit> h;
    private long i;

    @NotNull
    private final b j;

    public static final class a extends b {
        final /* synthetic */ ActViewPageContainer g;

        a(ActViewPageContainer r1) {
            this.g = r1;
        }

        public static /* synthetic */ void q(ActViewPageContainer r0, ActivityImageLayout r1) {
            r(r0, r1);
        }

        private static final void r(ActViewPageContainer r1, ActivityImageLayout r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$itemView");
            ActViewPageContainer.r3(r1, r2);
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public void g(int r2, @NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemContainer");
            ActivityAction r4 = l(r2);
            if (r4 == null) goto L11;
            ActViewPageContainer r5 = this.g;
            d0 r0 = ActViewPageContainer.s3(r5);
            if (r0 == null) goto L7;
            r0.y(r4);
        L7:
            Function1 r6 = ActViewPageContainer.t3(r5);
            if (r6 == null) goto L12;
            Unit r7 = (Unit) r6.invoke(Boolean.TRUE);
            return;
        L12:
            return;
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public /* bridge */ /* synthetic */ void i(int r1, View r2) {
            o(r1, (ActivityImageLayout) r2);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.v2.widget.b
        public void o(int r2, @NotNull final ActivityImageLayout r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super.o(r2, r3);
            final ActViewPageContainer r4 = this.g;
            u.X(new com.yy.hiyo.channel.component.bottombar.v2.widget.a(r4, r3), 500);
        }
    }

    public ActViewPageContainer(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        c r8 = c.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Bot…ontainerBinding::inflate)");
        this.d = r8;
        this.i = -1;
        r8.b.cd(30000);
        r8.b.dd(6);
        r8.b.Nc(true);
        r8.b.setVisibility(8);
        a r9 = new a(this);
        this.j = r9;
        r8.b.Vc(r9);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = c.b(r10, this);
        goto L7
    }

    public static final /* synthetic */ void r3(ActViewPageContainer r0, ActivityImageLayout r1) {
        r0.u3(r1);
    }

    public static final /* synthetic */ d0 s3(ActViewPageContainer r0) {
        return r0.g;
    }

    public static final /* synthetic */ Function1 t3(ActViewPageContainer r0) {
        return r0.h;
    }

    private final void u3(ActivityImageLayout r6) {
        long r0 = this.i;
        if (r0 <= 0) goto L12;
        ActivityAction r7 = r6.getData();
        boolean r1 = false;
        if (r7 != null) goto L7;
    L9:
        if (r1 == false) goto L17;
        onPause();
        return;
    L17:
        return;
    L7:
        if (r7.originType != this.i) goto L9;
        r1 = true;
        goto L9
    L12:
        if (r0 != 0) goto L19;
        this.i = -1;
        Function1<? super Boolean, Unit> r8 = this.h;
        if (r8 == null) goto L20;
        Unit r9 = r8.invoke(Boolean.FALSE);
        return;
    L20:
        return;
    }

    public final void F3(@Nullable RoomDynamicBannerShake r3) {
        Iterator<T> r0 = this.j.m().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((ActivityImageLayout) r0.next()).F3(r3);
        goto L4
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        this.g = null;
        this.h = null;
    }

    @NotNull
    public final com.yy.hiyo.wallet.base.revenue.gift.param.c getDynamicParam() {
        int[] r0 = new int[2];
        getLocationInWindow(r0);
        com.yy.hiyo.wallet.base.revenue.gift.param.c r1 = com.yy.hiyo.wallet.base.revenue.gift.param.c.e().g(getMeasuredHeight()).h(getMeasuredWidth()).i(r0[0]).j(r0[1]).f();
        Intrinsics.checkNotNullExpressionValue(r1, "newBuilder()\n           …sY(location[1]).builder()");
        return r1;
    }

    @NotNull
    public final Function0<Unit> getMCountdownCompleteCallback() {
        Function0<Unit> r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mCountdownCompleteCallback");
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r3) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.onInterceptTouchEvent(r3);
    }

    public final void onPause() {
        this.i = -1;
        this.d.b.pd();
        Function1<? super Boolean, Unit> r0 = this.h;
        if (r0 == null) goto L6;
        Unit r1 = r0.invoke(Boolean.FALSE);
        return;
    }

    public final void onResume() {
        this.i = -1;
        this.h = null;
        this.d.b.od();
    }

    public final void setMCountdownCompleteCallback(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void v3(long r2, @NotNull Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.h = r4;
        this.i = r2;
        ActivityImageLayout r3 = this.j.k();
        if (r3 == null) goto L6;
        u3(r3);
        return;
    }

    public final void w3(@NotNull List<? extends ActivityAction> r2, @Nullable d0 r3) {
        Intrinsics.checkNotNullParameter(r2, "activityAction");
        this.g = r3;
        this.j.p(r2, getMCountdownCompleteCallback());
        if ((!r2.isEmpty()) == false) goto L6;
        this.d.b.setVisibility(0);
        return;
    }
}
