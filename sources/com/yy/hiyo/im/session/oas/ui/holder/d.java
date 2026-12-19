package com.yy.hiyo.im.session.oas.ui.holder;

import android.view.View;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.w0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.im.session.oas.data.msg.a;
import com.yy.hiyo.im.view.ImTimeView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d<T extends com.yy.hiyo.im.session.oas.data.msg.a> extends BaseItemBinder.ViewHolder<T> {

    @NotNull
    private final com.yy.hiyo.im.session.oas.ui.a b;

    @Nullable
    private final ImTimeView c;

    @Nullable
    private final GameDownloadingView d;

    @Nullable
    private final View f;
    private boolean g;

    public d(@NotNull View r2, @NotNull com.yy.hiyo.im.session.oas.ui.a r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.b = r3;
        this.c = (ImTimeView) r2.findViewById(R.id.imTime);
        this.d = (GameDownloadingView) r2.findViewById(R.id.gameDownloadView);
        this.f = r2.findViewById(R.id.buttonMark);
        r2.setOnClickListener(new b(this));
        r2.setOnLongClickListener(new c(this));
    }

    private final void A(boolean r2) {
        View r0 = this.f;
        if (r0 == null) goto L10;
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    public static /* synthetic */ void s(d r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void t(d r0, boolean r1) {
        y(r0, r1);
    }

    public static /* synthetic */ boolean u(d r0, View r1) {
        return w(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void v(d r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.im.session.oas.ui.a r3 = r1.b;
        T r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.sa((com.yy.hiyo.im.session.oas.data.msg.a) r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final boolean w(d r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.im.session.oas.ui.a r3 = r1.b;
        T r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        return r3.v2((com.yy.hiyo.im.session.oas.data.msg.a) r4);
    }

    private final void x() {
        if (this.g == false) goto L5;
        return;
    L5:
        this.g = true;
        GameDownloadingView r1 = this.d;
        if (r1 == null) goto L9;
        r1.setMarkBackground(-1291845632);
        int r2 = com.yy.appbase.f.k;
        int r3 = com.yy.appbase.f.c;
        r1.setType(1);
        r1.setProgressBarWidth(r2);
        r1.setBorderRadius(2);
        r1.setDefaultProgressBarWidth(r2);
        r1.setPauseImgSize(r3);
        r1.setProgressBarDrawable(R.drawable.download_oa_progress_bar);
        r1.setPauseTextVisibility(8);
        r1.setProgressShow(false);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-2, -2);
        r4.addRule(12);
        r4.addRule(14);
        r4.bottomMargin = w0.d(17.0f);
        r1.setProgressBarLP(r4);
        r1.setBubbleSvga(com.yy.hiyo.im.session.f.e);
        r1.setMarkBackground(0);
        r1.setDownloadViewType(1);
        r1.setDownloadViewListener(new a(this));
        return;
    }

    private static final void y(d r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.A(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.hiyo.im.session.oas.data.msg.a) r1);
    }

    public void z(@NotNull T r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.b.Y3(r5);
        ImTimeView r0 = this.c;
        if (r0 == null) goto L6;
        r0.b(r5.f(), r5.g());
    L6:
        if ((r5.a() instanceof GameInfo) == false) goto L10;
        x();
        GameDownloadingView r1 = this.d;
        if (r1 == null) goto L14;
        Object r6 = r5.a();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.game.base.bean.GameInfo");
        r1.setGameInfo((GameInfo) r6);
        r1.setVisibility(0);
        return;
    L14:
        return;
    L10:
        GameDownloadingView r7 = this.d;
        if (r7 == null) goto L16;
        r7.setGameInfo(null);
        r7.setVisibility(8);
        return;
    }
}
