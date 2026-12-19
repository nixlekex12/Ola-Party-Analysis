package com.yy.hiyo.gamelist.home.tag;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.p1;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class x extends CommonStatusLayout implements androidx.lifecycle.u<List<? extends AItemData>> {

    @Nullable
    private Integer a;
    private int b;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.b c;

    @NotNull
    private final RecyclerView d;

    @NotNull
    private List<? extends AItemData> f;

    @Nullable
    private Integer g;
    private boolean h;

    @Nullable
    private LiveData<List<AItemData>> i;

    @NotNull
    private String j;

    @NotNull
    private String k;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.gamelist.home.adapter.b {
        final /* synthetic */ com.yy.hiyo.gamelist.base.bean.f l;

        a(com.yy.hiyo.gamelist.base.bean.f r1, RecyclerView r2, boolean r3) {
            this.l = r1;
            super(r2, r3);
        }

        public static /* synthetic */ void D(com.yy.hiyo.gamelist.home.adapter.item.b r0, com.yy.hiyo.gamelist.base.bean.f r1, View r2) {
            E(r0, r1, r2);
        }

        private static final void E(com.yy.hiyo.gamelist.home.adapter.item.b r6, com.yy.hiyo.gamelist.base.bean.f r7, View r8) {
            Intrinsics.checkNotNullParameter(r6, "$holder");
            int r9 = p1.V(((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).k().currentSubTabId());
            String r0 = r6.w().itemId;
            AModuleData r1 = r6.w().moduleData;
            long r2 = 0;
            if (r1 == null) goto L5;
            long r4 = r1.tabId;
        L7:
            if (r4 > 0) goto L15;
            if (r7 == null) goto L12;
            GameExtraInfo r3 = r7.b();
            if (r3 == null) goto L12;
            int r5 = r3.getGameThirdEntType();
        L13:
            r4 = r5;
        L12:
            r5 = 0;
        L15:
            if (r4 > 0) goto L19;
            if (r7 == null) goto L18;
            r2 = r7.d();
        L18:
            r4 = r2;
        L19:
            ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(com.yy.base.env.a.a() + "game/jumpGame?scrollTo=false&jumpHome=false&openGameSource=20&gameId=" + r0 + "&first_ent_type=12&second_ent_type=" + r9 + "&third_ent_type=" + r4 + "&comment_field=2");
            com.yy.hiyo.gamelist.home.statistics.h.f.x(r6.w());
            return;
        L5:
            r4 = 0;
            goto L7
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.b, androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
            w((com.yy.hiyo.gamelist.home.adapter.item.b) r1, r2);
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.b
        public void w(@NotNull final com.yy.hiyo.gamelist.home.adapter.item.b<?> r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            super.w(r3, r4);
            View r5 = r3.itemView;
            final com.yy.hiyo.gamelist.base.bean.f r0 = this.l;
            r5.setOnClickListener(new w(r3, r0));
        }
    }

    public static final class b extends GridLayoutManager.b {
        final /* synthetic */ x a;

        b(x r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r3) {
            if (com.yy.base.utils.r.f(((a) x.jc(this.a)).getData()) == false) goto L6;
            return 1;
        L6:
            if ((((a) x.jc(this.a)).getData().get(r3) instanceof CommonGameCardItemData) == true) goto L10;
            return 2;
        L10:
            return 1;
        }
    }

    public x(@NotNull Context r4, @NotNull String r5, @Nullable Integer r6, @Nullable RecyclerView.r r7, @Nullable com.yy.hiyo.gamelist.base.bean.f r8) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
        super(r4, null, 0);
        this.a = r6;
        this.b = 2;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "getContext()");
        YYRecyclerView r9 = new YYRecyclerView(r0, "InnerTagPage");
        this.d = r9;
        this.f = kotlin.collections.r.m();
        this.j = r5;
        this.k = "";
        if (r7 == null) goto L6;
        r9.setRecycledViewPool(r7);
    L6:
        if (r7 != null) goto L8;
        boolean r10 = true;
    L9:
        a r1 = new a(r8, r9, r10);
        this.c = r1;
        GridLayoutManager r11 = new GridLayoutManager(r4, this.b, 1, false);
        r11.t(new b(this));
        r9.setLayoutManager(r11);
        addView(r9, -1, -1);
        r9.setAdapter(r1);
        r9.addItemDecoration(new t(this.b, r11));
        r9.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.a(false));
        return;
    L8:
        r10 = false;
        goto L9
    }

    public static /* synthetic */ void gc(x r0) {
        pc(r0);
    }

    public static /* synthetic */ void hc(x r0) {
        qc(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.adapter.b jc(x r0) {
        return r0.c;
    }

    private final List<AItemData> lc(int r2, Integer r3) {
        this.g = r3;
        if (r3 != null) goto L5;
        int r4 = this.f.size();
    L7:
        if (r4 >= this.f.size()) goto L9;
        boolean r0 = true;
    L10:
        this.h = r0;
        if (r4 <= this.f.size()) goto L15;
        List<? extends AItemData> r5 = this.f;
        return r5.subList(r2, r5.size());
    L15:
        return this.f.subList(r2, r4);
    L9:
        r0 = false;
        goto L10
    L5:
        r4 = r3.intValue() * this.b;
        goto L7
    }

    private static final void pc(x r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.xc(r1.k);
    }

    private static final void qc(x r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c.e(r1.d);
    }

    @NotNull
    public final RecyclerView getRecyclerView() {
        return this.d;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void mc(@Nullable List<? extends AItemData> r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onChanged tag: ");
        r0.append(this.j);
        r0.append(", dataList: ");
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.size());
    L6:
        r0.append(r1);
        boolean r2 = false;
        com.yy.base.logger.m.b("Home_InnerTagPage", r0.toString(), new Object[0]);
        if (r5 != null) goto L9;
        r5 = kotlin.collections.r.m();
    L9:
        this.f = r5;
        List<AItemData> r6 = lc(0, this.a);
        this.c.setData(r6);
        if (r6 != null) goto L12;
    L15:
        boolean r7 = true;
    L16:
        if (r7 == false) goto L18;
        showNoData();
    L20:
        if (this.k.length() <= 0) goto L22;
        r2 = true;
    L22:
        if (r2 == false) goto L25;
        com.yy.base.taskexecutor.u.X(new v(this), 2000);
        return;
    L25:
        return;
    L18:
        showContent();
        goto L20
    L12:
        if (r6.isEmpty() == true) goto L15;
        r7 = false;
        goto L16
    L5:
        r1 = null;
        goto L6
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(List<? extends AItemData> r1) {
        mc(r1);
    }

    public final void onHide() {
        LiveData<List<AItemData>> r0 = this.i;
        if (r0 == null) goto L5;
        r0.o(this);
    L5:
        this.c.l(this.d, 1);
    }

    public final void onShow() {
        StringBuilder r0 = new StringBuilder();
        r0.append("onShow adapter: ");
        r0.append(this.c.getItemCount());
        r0.append(", liveData: ");
        LiveData<List<AItemData>> r1 = this.i;
        if (r1 == null) goto L7;
        List<AItemData> r2 = r1.f();
        if (r2 == null) goto L7;
        Integer r3 = Integer.valueOf(r2.size());
    L8:
        r0.append(r3);
        com.yy.base.logger.m.b("Home_InnerTagPage", r0.toString(), new Object[0]);
        LiveData<List<AItemData>> r4 = this.i;
        if (r4 == null) goto L11;
        r4.j(com.yy.hiyo.mvp.base.x.c.a(this), this);
    L11:
        this.d.postDelayed(new u(this), 500);
        return;
    L7:
        r3 = null;
        goto L8
    }

    public final void setData(@NotNull LiveData<List<AItemData>> r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        StringBuilder r0 = new StringBuilder();
        r0.append("setData value: ");
        List<AItemData> r1 = r4.f();
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.size());
    L6:
        r0.append(r2);
        com.yy.base.logger.m.b("Home_InnerTagPage", r0.toString(), new Object[0]);
        this.i = r4;
        return;
    L5:
        r2 = null;
        goto L6
    }

    public final void uc() {
        LiveData<List<AItemData>> r0 = this.i;
        if (r0 == null) goto L6;
        r0.o(this);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void wc(@Nullable AModuleData r5) {
        List<? super com.yy.hiyo.gamelist.base.bean.d> r0 = this.c.getData();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        Intrinsics.checkNotNullExpressionValue(r0, "list");
        Iterator<T> r2 = r0.iterator();
    L13:
        if (r2.hasNext() == false) goto L17;
        Object r3 = r2.next();
        if ((r3 instanceof AItemData) == false) goto L13;
        ((AItemData) r3).moduleData = r5;
        goto L13
    L17:
        com.yy.hiyo.gamelist.home.statistics.h.f.A(r0);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    public final boolean xc(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "gid");
        List<? super com.yy.hiyo.gamelist.base.bean.d> r0 = this.c.getData();
        Intrinsics.checkNotNullExpressionValue(r0, "adapter.data");
        if ((!r0.isEmpty()) == false) goto L23;
        List<? super com.yy.hiyo.gamelist.base.bean.d> r1 = this.c.getData();
        Intrinsics.checkNotNullExpressionValue(r1, "adapter.data");
        Iterator<? super com.yy.hiyo.gamelist.base.bean.d> r2 = r1.iterator();
        int r3 = 0;
    L6:
        if (r2.hasNext() == false) goto L16;
        com.yy.hiyo.gamelist.base.bean.d r4 = r2.next();
        if ((r4 instanceof AGameItemData) == true) goto L10;
    L12:
        boolean r5 = false;
    L13:
        if (r5 == true) goto L17;
        r3 = r3 + 1;
    L17:
        com.yy.base.logger.m.l("Home_InnerTagPage", "scrollTo gid: " + r7 + ", index " + r3, new Object[0]);
        if (r3 < 0) goto L20;
        com.yy.weight.extensions.k.b0(this.d, r3);
    L20:
        this.k = "";
        if (r3 >= 0) goto L28;
    L24:
        return false;
    L28:
        return true;
    L10:
        if (Intrinsics.c(((AGameItemData) r4).getGid(), r7) == false) goto L12;
        r5 = true;
        goto L13
    L16:
        r3 = -1;
        goto L17
    L23:
        this.k = r7;
        goto L24
    }
}
