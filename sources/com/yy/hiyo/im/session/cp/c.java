package com.yy.hiyo.im.session.cp;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.hiyo.cp.base.bean.CpModuleData;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class c extends YYFrameLayout {

    @NotNull
    private final j a;

    @Nullable
    private com.yy.appbase.ui.adapter.d b;

    @Nullable
    private CommonStatusLayout c;

    @Nullable
    private SmartRefreshLayout d;

    @Nullable
    private YYRecyclerView f;

    @Nullable
    private YYImageView g;

    @Nullable
    private YYTextView h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;
    private com.yy.appbase.ui.adapter.d j;

    public static final class a implements com.scwang.smartrefresh.layout.listener.e {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NotNull com.scwang.smartrefresh.layout.api.i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            this.a.Cc();
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NotNull com.scwang.smartrefresh.layout.api.i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            this.a.Ec();
        }
    }

    @SourceDebugExtension
    public static final class b extends RecyclerView.l {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            float r6 = 10;
            r2.set(w0.d(r6), w0.d(15), w0.d(r6), 0);
        }
    }

    public c(@NotNull Context r2, @NotNull j r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "clickCallback");
        super(r2);
        this.a = r3;
        com.yy.base.event.kvo.helper.a r4 = new com.yy.base.event.kvo.helper.a(this);
        this.i = r4;
        Bc();
        lc();
        YYImageView r5 = this.g;
        if (r5 == null) goto L5;
        r5.setOnClickListener(new com.yy.hiyo.im.session.cp.a());
    L5:
        YYTextView r6 = this.h;
        if (r6 == null) goto L8;
        k.D(r6, FontUtils.FontType.HagoNumber);
    L8:
        r4.d(((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq());
    }

    public static /* synthetic */ void gc(View r0) {
        jc(r0);
    }

    public static /* synthetic */ void hc(c r0, View r1) {
        mc(r0, r1);
    }

    private static final void jc(View r1) {
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq().getApplyPageUrl());
    }

    private final void lc() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_im_cp_page, this, true);
        this.f = (YYRecyclerView) findViewById(R.id.listView);
        this.c = (CommonStatusLayout) findViewById(R.id.statusLayout);
        this.d = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.g = (YYImageView) findViewById(R.id.bgImg);
        this.h = (YYTextView) findViewById(R.id.cpApplyCountTv);
        SmartRefreshLayout r0 = this.d;
        if (r0 == null) goto L5;
        r0.U(new a(this));
    L5:
        CommonStatusLayout r1 = this.c;
        if (r1 == null) goto L8;
        r1.setOnStatusClickListener(new com.yy.hiyo.im.session.cp.b(this));
    L8:
        YYRecyclerView r2 = this.f;
        if (r2 == null) goto L12;
        r2.setLayoutManager(new LinearLayoutManager(getContext()));
    L12:
        YYRecyclerView r3 = this.f;
        if (r3 == null) goto L15;
        r3.addItemDecoration(new b());
    L15:
        com.yy.appbase.ui.adapter.d r4 = this.j;
        com.yy.appbase.ui.adapter.d r5 = null;
        if (r4 != null) goto L18;
        Intrinsics.x("adapter");
        r4 = null;
    L18:
        r4.w(com.yy.hiyo.cp.base.bean.f.class, i.j.a(this.a));
        com.yy.appbase.ui.adapter.d r6 = this.j;
        if (r6 != null) goto L21;
        Intrinsics.x("adapter");
    L22:
        setListAdapter(r5);
        return;
    L21:
        r5 = r6;
        goto L22
    }

    private static final void mc(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Fc();
    }

    private final void setCount(int r1) {
    }

    private final void setListAdapter(com.yy.appbase.ui.adapter.d r2) {
        this.b = r2;
        YYRecyclerView r0 = this.f;
        if (r0 == null) goto L7;
        r0.setAdapter(r2);
        return;
    }

    public final void Ac() {
        CommonStatusLayout r0 = this.c;
        if (r0 == null) goto L6;
        r0.showNetworkError();
        return;
    }

    public final void Bc() {
        this.j = new com.yy.appbase.ui.adapter.d();
    }

    public final void Cc() {
        this.a.loadMore();
    }

    public final void Ec() {
        this.a.request();
    }

    public final void Fc() {
        this.a.request();
    }

    @NotNull
    public final j getClickCallback() {
        return this.a;
    }

    public final int getContainerLayoutId() {
        return -1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_cp_apply_count", sourceClass = CpModuleData.class)
    public final void onCpApplyCountChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        Long r7 = (Long) r6.o();
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.longValue() <= 0) goto L13;
        YYTextView r0 = this.h;
        if (r0 == null) goto L9;
        k.Y(r0);
    L9:
        YYTextView r1 = this.h;
        if (r1 == null) goto L20;
        r1.setText(String.valueOf(r7.longValue()));
        return;
    L20:
        return;
    L13:
        YYTextView r8 = this.h;
        if (r8 == null) goto L19;
        k.E(r8);
        return;
    }

    public final void pc(boolean r2) {
        SmartRefreshLayout r0 = this.d;
        if (r0 == null) goto L7;
        r0.K(r2);
        return;
    }

    public final void qc() {
        SmartRefreshLayout r0 = this.d;
        if (r0 == null) goto L6;
        r0.w();
        return;
    }

    public final void setCountVisible(int r1) {
    }

    public final void setData(@NotNull List<com.yy.hiyo.cp.base.bean.f> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        com.yy.appbase.ui.adapter.d r0 = this.b;
        if (r0 == null) goto L6;
        r0.A(r2);
    L6:
        if (r2.isEmpty() == false) goto L8;
        xc();
        return;
    L8:
        uc();
    }

    public final void uc() {
        CommonStatusLayout r0 = this.c;
        if (r0 == null) goto L6;
        r0.hideAllStatus();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_totalList", sourceClass = CpModuleData.class)
    public final void updateList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        CpModuleData r3 = ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq();
        setData(r3.getTotalList());
        setCount(r3.getTotalList().size());
    }

    public final void wc() {
        SmartRefreshLayout r0 = this.d;
        if (r0 == null) goto L6;
        r0.r();
        return;
    }

    public final void xc() {
        CommonStatusLayout r0 = this.c;
        if (r0 == null) goto L6;
        r0.showNoData();
        return;
    }
}
