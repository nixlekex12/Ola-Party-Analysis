package com.yy.hiyo.channel.component.bottombar.v2;

import android.view.View;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.guide.RoomBubblePresenter;
import com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class BottomViewV2$showBubbleWindow$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ BottomViewV2 this$0;

    BottomViewV2$showBubbleWindow$1(BottomViewV2 r1) {
        this.this$0 = r1;
        super(1);
    }

    public static /* synthetic */ void a(BottomViewV2 r0) {
        invoke$lambda$2(r0);
    }

    public static /* synthetic */ void b(BottomViewV2 r0) {
        invoke$lambda$2$lambda$1(r0);
    }

    public static /* synthetic */ void c(BottomViewV2 r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(BottomViewV2 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        BottomPresenter r0 = BottomViewV2.Q3(r3);
        if (r0 == null) goto L8;
        RoomBubblePresenter r1 = (RoomBubblePresenter) r0.getPresenter(RoomBubblePresenter.class);
        if (r1 == null) goto L9;
        View r4 = r3.getShowArrowView();
        Intrinsics.e(r4);
        String r2 = x0.k(R.string.tips_screen_live_guide);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_screen_live_guide)");
        r1.lf(r4, r2, BottomViewV2$showBubbleWindow$1$1$1.INSTANCE);
        return;
    L9:
        return;
    }

    private static final void invoke$lambda$2(final BottomViewV2 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Runnable r0 = new v(r2);
        BottomPresenter r3 = BottomViewV2.Q3(r2);
        if (r3 == null) goto L8;
        RoomGameAndActivityListPresenter r4 = (RoomGameAndActivityListPresenter) r3.getPresenter(RoomGameAndActivityListPresenter.class);
        if (r4 == null) goto L9;
        r4.uf(r0);
        return;
    L9:
        return;
    }

    private static final void invoke$lambda$2$lambda$1(BottomViewV2 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        BottomPresenter r0 = BottomViewV2.Q3(r3);
        if (r0 == null) goto L8;
        RoomBubblePresenter r1 = (RoomBubblePresenter) r0.getPresenter(RoomBubblePresenter.class);
        if (r1 == null) goto L9;
        View r4 = r3.getShowArrowView();
        Intrinsics.e(r4);
        String r2 = x0.k(R.string.tips_room_act_new_tools_guide);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_room_act_new_tools_guide)");
        r1.lf(r4, r2, BottomViewV2$showBubbleWindow$1$2$showBubbleRunnable$1$1.INSTANCE);
        return;
    L9:
        return;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r3) {
        if (r3 == false) goto L6;
        View r4 = this.this$0.getShowArrowView();
        Intrinsics.e(r4);
        final BottomViewV2 r0 = this.this$0;
        Runnable r1 = new w(r0);
    L4:
        r4.post(r1);
        return;
    L6:
        if (BottomViewV2.P3(this.this$0) == false) goto L9;
        r4 = this.this$0.getShowArrowView();
        Intrinsics.e(r4);
        final BottomViewV2 r2 = this.this$0;
        r1 = new x(r2);
        goto L4
    }
}
