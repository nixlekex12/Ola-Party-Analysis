package com.yy.hiyo.gamelist.home.data.parse;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.x2c.X2CUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class FlipperEntryPresenter extends com.yy.hiyo.gamelist.home.adapter.item.a<w> {

    @NotNull
    private final List<String> a;

    @NotNull
    private final List<String> b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ FlipperEntry a;
        final /* synthetic */ FlipperEntryPresenter b;

        public a(FlipperEntry r1, FlipperEntryPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.updateFlips(FlipperEntryPresenter.j(this.b));
        }
    }

    public FlipperEntryPresenter() {
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public static /* synthetic */ void h(FlipperEntryPresenter r0, FlipperEntry r1, com.yy.hiyo.bbs.base.service.j r2) {
        n(r0, r1, r2);
    }

    public static final /* synthetic */ void i(FlipperEntryPresenter r0, FlipperEntry r1) {
        r0.m(r1);
    }

    public static final /* synthetic */ List j(FlipperEntryPresenter r0) {
        return r0.b;
    }

    public static final /* synthetic */ void k(FlipperEntryPresenter r0) {
        r0.p();
    }

    public static final /* synthetic */ void l(FlipperEntryPresenter r0) {
        r0.q();
    }

    private final void m(final FlipperEntry r4) {
        if (this.b.isEmpty() == false) goto L7;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L9;
        r0.d(com.yy.hiyo.bbs.base.service.j.class, new x(this, r4));
        return;
    L9:
        return;
    L7:
        com.yy.base.taskexecutor.u.X(new a(r4, this), 0);
    }

    private static final void n(final FlipperEntryPresenter r1, final FlipperEntry r2, com.yy.hiyo.bbs.base.service.j r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        r3.su(3, new FlipperEntryPresenter$fetchBbsInfo$1$1(r1, r2));
    }

    private final void p() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(INewHomeService::class.java)");
        com.yy.hiyo.newhome.v5.d.a.d((com.yy.hiyo.newhome.v5.d) r0, null, 1, null);
    }

    private final void q() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(INewHomeService::class.java)");
        com.yy.hiyo.newhome.v5.d.a.b((com.yy.hiyo.newhome.v5.d) r0, null, null, 3, null);
    }

    private final void r(View r4) {
        int r0 = (com.yy.hiyo.gamelist.home.ui.k.d() - com.yy.base.utils.w0.d(40.0f)) / 2;
        int r1 = (r0 * 3) / 8;
        ViewGroup.LayoutParams r2 = r4.getLayoutParams();
        if (r2 != null) goto L5;
        r2 = new ViewGroup.LayoutParams(r0, r1);
    L6:
        r4.setLayoutParams(r2);
        return;
    L5:
        r2.width = r0;
        r2.height = r1;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return o(r1, r2);
    }

    @NotNull
    public w o(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = X2CUtils.inflate(r3.getContext(), R.layout.home_item_channel_bbs_entry, r3, false);
        com.yy.hiyo.gamelist.databinding.j r6 = com.yy.hiyo.gamelist.databinding.j.a(r5);
        Intrinsics.checkNotNullExpressionValue(r6, "bind(itemView)");
        Intrinsics.checkNotNullExpressionValue(r5, "itemView");
        r(r5);
        return new w(r6, new FlipperEntryPresenter$onCreateViewHolder$1(this), new FlipperEntryPresenter$onCreateViewHolder$2(this));
    }
}
