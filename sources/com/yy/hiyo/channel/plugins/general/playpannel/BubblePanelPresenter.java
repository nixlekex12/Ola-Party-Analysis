package com.yy.hiyo.channel.plugins.general.playpannel;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.channel.base.bean.BubbleData;
import com.yy.hiyo.channel.base.service.u0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class BubblePanelPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a k = null;

    @Nullable
    private b h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public BubblePanelPresenter() {
        this.i = kotlin.k.b(new BubblePanelPresenter$mBinder$2(this));
        this.j = kotlin.k.b(new BubblePanelPresenter$msgBubbleService$2(this));
    }

    public static /* synthetic */ void jf(BubblePanelPresenter r0, View r1) {
        nf(r0, r1);
    }

    private final void kf() {
        com.yy.base.logger.m.l("BubblePanelPresenter", "bindObserver", new Object[0]);
        lf().d(mf().a());
    }

    private final com.yy.base.event.kvo.helper.a lf() {
        return (com.yy.base.event.kvo.helper.a) this.i.getValue();
    }

    private final u0 mf() {
        return (u0) this.j.getValue();
    }

    private static final void nf(BubblePanelPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getChannel().v3().Z(false);
        RoomTrack.INSTANCE.msgBubbleClick();
    }

    private final void pf() {
        com.yy.base.logger.m.l("BubblePanelPresenter", "unBindObserver", new Object[0]);
        lf().a();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        pf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        b r0 = new b(r1);
        this.h = r0;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.general.playpannel.BubblePanelView");
        ((YYPlaceHolderView) r4).c(r0);
        kf();
        b r5 = this.h;
        if (r5 == null) goto L9;
        r5.setOnClickListener(new com.yy.hiyo.channel.plugins.general.playpannel.a(this));
        return;
    }

    @KvoMethodAnnotation(name = "kvo_bubble_msg", sourceClass = BubbleData.class)
    public final void updateMsg(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        BaseImMsg r3 = (BaseImMsg) r2.o();
        if (r3 != null) goto L7;
        b r4 = this.h;
        if (r4 == null) goto L12;
        r4.hide();
        return;
    L12:
        return;
    L7:
        b r0 = this.h;
        if (r0 == null) goto L10;
        r0.t3(r3);
    L10:
        RoomTrack.INSTANCE.msgBubbleShow();
    }

    @KvoMethodAnnotation(name = "kvo_bubble_state", sourceClass = BubbleData.class)
    public final void updateState(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (((BubbleData.State) r2.o()) != BubbleData.State.HIDE) goto L8;
        b r3 = this.h;
        if (r3 == null) goto L9;
        r3.hide();
        return;
    L9:
        return;
    }
}
