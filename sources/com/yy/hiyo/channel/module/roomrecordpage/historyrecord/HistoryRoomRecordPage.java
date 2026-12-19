package com.yy.hiyo.channel.module.roomrecordpage.historyrecord;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.databinding.o3;
import com.yy.hiyo.mvp.base.ExitRecyclePageContext;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import net.ihago.channel.srv.mgr.HistoryChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class HistoryRoomRecordPage extends YYConstraintLayout implements t {

    @NotNull
    private final o3 d;

    @NotNull
    private final String f;
    private boolean g;

    @NotNull
    private PageMvpContext h;

    @NotNull
    private final List<Object> i;

    @NotNull
    private final f j;

    @Nullable
    private a k;

    @NotNull
    private final com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model.a l;

    public HistoryRoomRecordPage(@Nullable Context r4) {
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        o3 r6 = o3.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…cordPageBinding::inflate)");
        this.d = r6;
        this.f = "HistoryRecordPage";
        this.h = ExitRecyclePageContext.l.a(this);
        ArrayList r7 = new ArrayList();
        this.i = r7;
        this.j = new f(r7);
        this.l = new com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model.a(this.h);
        C3();
        w3();
        D3();
        t1();
        B3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r6 = o3.b(r8, this);
        goto L7
    }

    public HistoryRoomRecordPage(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        o3 r7 = o3.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…cordPageBinding::inflate)");
        this.d = r7;
        this.f = "HistoryRecordPage";
        this.h = ExitRecyclePageContext.l.a(this);
        ArrayList r8 = new ArrayList();
        this.i = r8;
        this.j = new f(r8);
        this.l = new com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model.a(this.h);
        C3();
        w3();
        D3();
        t1();
        B3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = o3.b(r9, this);
        goto L7
    }

    public HistoryRoomRecordPage(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        o3 r7 = o3.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…cordPageBinding::inflate)");
        this.d = r7;
        this.f = "HistoryRecordPage";
        this.h = ExitRecyclePageContext.l.a(this);
        ArrayList r8 = new ArrayList();
        this.i = r8;
        this.j = new f(r8);
        this.l = new com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model.a(this.h);
        C3();
        w3();
        D3();
        t1();
        B3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = o3.b(r9, this);
        goto L7
    }

    private final void B3() {
        z.i().p(com.yy.appbase.notify.a.X, this);
        z.i().p(com.yy.appbase.notify.a.Y, this);
    }

    private final void C3() {
        this.j.w(HistoryChannel.class, new HistoryRoomRecordPage$initRecyclerView$1(this));
        this.j.w(com.yy.hiyo.channel.module.roomrecordpage.historyrecord.bean.a.class, com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.a.c.a());
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        r0.setOrientation(1);
        this.d.c.setLayoutManager(r0);
        this.d.c.setAdapter(this.j);
        YYRecyclerView r1 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.recyclerView");
        this.k = new a(r1);
    }

    private final void D3() {
        this.l.e().j(this.h.G2(), new e(this));
    }

    private static final void H3(HistoryRoomRecordPage r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L7;
        r2.d.d.showError();
        YYTextView r4 = r2.d.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.deleteBtn");
        k.E(r4);
        return;
    L7:
        if (r3.isEmpty() == false) goto L10;
        r2.d.d.showNoData(R.string.r_r_p_history_page_empty_tips);
        YYTextView r5 = r2.d.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.deleteBtn");
        k.E(r5);
        return;
    L10:
        r2.i.clear();
        r2.i.addAll(r3);
        r2.j.notifyDataSetChanged();
        YYTextView r6 = r2.d.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.deleteBtn");
        k.Y(r6);
        r2.d.d.showContent();
    }

    public static /* synthetic */ void r3(HistoryRoomRecordPage r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void s3(HistoryRoomRecordPage r0, List r1) {
        H3(r0, r1);
    }

    private final void t1() {
        this.d.d.showLoading();
        this.l.g();
    }

    public static /* synthetic */ void t3(HistoryRoomRecordPage r0, int r1) {
        z3(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model.a u3(HistoryRoomRecordPage r0) {
        return r0.l;
    }

    private final void w3() {
        this.d.b.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        this.d.b.getPaint().setStrokeWidth(1.0f);
        this.d.b.setOnClickListener(new c(this));
        this.d.d.setRequestCallback(new d(this));
    }

    private static final void y3(HistoryRoomRecordPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.l.h();
    }

    private static final void z3(HistoryRoomRecordPage r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != 1) goto L6;
        r1.t1();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        String r0 = this.f;
        StringBuilder r1 = new StringBuilder();
        r1.append("notify ");
        if (r4 == null) goto L5;
        Integer r5 = Integer.valueOf(r4.a);
    L6:
        r1.append(r5);
        m.b(r0, r1.toString(), new Object[0]);
        if (this.g == false) goto L9;
        return;
    L9:
        t1();
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g = true;
        z.i().t(com.yy.appbase.notify.a.X, this);
        z.i().t(com.yy.appbase.notify.a.Y, this);
    }

    public final void v3(@NotNull HistoryChannel r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        int r0 = this.i.indexOf(r6);
        if (r6.plugin_info.__isDefaultInstance() == true) goto L7;
        Integer r1 = r6.plugin_info.type;
        Intrinsics.checkNotNullExpressionValue(r1, "data.plugin_info.type");
        if (r1.intValue() <= 1) goto L7;
        Object r2 = r6.onlines;
    L8:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "me_tab_morerecord_room_click").p("room_type", "2").p("history_row_num", String.valueOf(r0)).p("me_online_numbers", r2.toString()).p("room_id", r6.cid).p("gid", r6.plugin_info.pid));
        return;
    L7:
        r2 = r6.top_onlines;
        goto L8
    }
}
