package com.yy.hiyo.tools.revenue.point.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.tools.revenue.point.GrabReward;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PkPointGiftResultView extends YYFrameLayout {

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Function0 a;

        public a(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    @JvmOverloads
    public PkPointGiftResultView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkPointGiftResultView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View.inflate(r2, R.layout.pk_point_gift_result, this);
    }

    public /* synthetic */ PkPointGiftResultView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(PkPointGiftResultView r0, ViewGroup r1, View r2, Function0 r3, Function0 r4) {
        lc(r0, r1, r2, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void jc(PkPointGiftResultView r6, com.yy.hiyo.tools.revenue.point.f r7, View r8, Map r9, Function0 r10, Function0 r11, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        r10 = null;
    L5:
        r6.hc(r7, r8, r9, r10, r11);
    }

    private static final void lc(PkPointGiftResultView r1, ViewGroup r2, View r3, Function0 r4, Function0 r5) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$giftIcon");
        Intrinsics.checkNotNullParameter(r4, "$onEnd");
        Intrinsics.checkNotNullExpressionValue(r2, "giftContainer");
        r1.pc(kotlin.sequences.k.C(com.yy.weight.extensions.l.b(r2)), r3, r4);
        if (r5 == null) goto L6;
        r5.invoke();
        return;
    }

    private final void mc(List<? extends View> r8) {
        Iterator<T> r9 = r8.iterator();
        int r0 = 0;
    L4:
        if (r9.hasNext() == false) goto L9;
        Object r1 = r9.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        View r3 = (View) r1;
        r3.setScaleX(0.2f);
        r3.setScaleY(0.2f);
        r3.setAlpha(0.0f);
        ViewCompat.e(r3).g(1.0f).h(1.0f).b(1.0f).i(500).m(((long) r0) * 500).o();
        r0 = r2;
        goto L4
    }

    private final void pc(List<? extends View> r4, View r5, Function0<Unit> r6) {
        com.yy.base.logger.m.l("PkPointGiftResultView", "startFloatToGiftAnim", new Object[0]);
        Iterator<T> r7 = r4.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        PkPointAnimKt.j((View) r7.next(), r5);
        goto L4
    L6:
        com.yy.base.taskexecutor.u.X(new a(r6), 2000);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hc(@NotNull com.yy.hiyo.tools.revenue.point.f r18, @NotNull final View r19, @NotNull Map<String, ? extends List<GrabReward>> r20, @Nullable final Function0<Unit> r21, @NotNull final Function0<Unit> r22) {
        Intrinsics.checkNotNullParameter(r18, "viewModel");
        Intrinsics.checkNotNullParameter(r19, "giftIcon");
        Intrinsics.checkNotNullParameter(r20, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r22, "onEnd");
        final ViewGroup r2 = (ViewGroup) findViewById(R.id.giftContainer);
        Iterator<Map.Entry<String, ? extends List<GrabReward>>> r0 = r20.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<String, ? extends List<GrabReward>> r1 = r0.next();
        com.yy.base.logger.m.l("PkPointGiftResultView", "rewards " + kotlin.collections.r.r0(r1.getValue(), null, null, null, 0, null, null, 63, null), new Object[0]);
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        PkPointGiftResultItemView r5 = new PkPointGiftResultItemView(r11, null, 0, 6, null);
        r5.r(r1.getValue().size(), r1.getValue().get(0).getIcon());
        r2.addView(r5, -2, -2);
        goto L4
    L6:
        Intrinsics.checkNotNullExpressionValue(r2, "giftContainer");
        mc(kotlin.sequences.k.C(com.yy.weight.extensions.l.b(r2)));
        postDelayed(new c(this, r2, r19, r22, r21), 3000);
    }
}
