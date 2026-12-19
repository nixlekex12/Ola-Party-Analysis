package com.yy.hiyo.channel.plugins.multivideo.bottombar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.component.bottombar.InputDialog;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.multivideo.databinding.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class g extends YYConstraintLayout implements BaseQuickAdapter.OnItemClickListener {

    @NotNull
    private final Context d;

    @Nullable
    private InputDialog.a f;

    @Nullable
    private l g;

    @Nullable
    private AbsChannelWindow h;

    @NotNull
    private List<SeatItem> i;

    @NotNull
    private List<Long> j;
    private RecyclerView k;
    private VideoMicAdapter l;

    @NotNull
    private final j m;

    public static final class a extends l.f {
        a() {
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r1, boolean r2) {
        }
    }

    public g(@NotNull Context r4, @NotNull List<? extends SeatItem> r5, @NotNull List<Long> r6) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "datas");
        Intrinsics.checkNotNullParameter(r6, "mutedList");
        super(r4);
        this.d = r4;
        this.i = new ArrayList();
        this.j = new ArrayList();
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        j r8 = j.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…gChannelBinding::inflate)");
        this.m = r8;
        r3(r5, r6);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = j.b(r9, this);
        goto L7
    }

    private final void r3(List<? extends SeatItem> r6, List<Long> r7) {
        this.i.clear();
        Iterator<T> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L10;
        SeatItem r0 = (SeatItem) r8.next();
        if (r0.isMe() == true) goto L4;
        if (e0.i(r0.statusFlag) == false) goto L4;
        this.i.add(r0);
        goto L4
    L10:
        this.j.clear();
        this.j.addAll(r7);
        YYRecyclerView r9 = new YYRecyclerView(this.d, "VideoMicAvatarPanel");
        this.k = r9;
        r9.setBackgroundColor(x0.b(R.color.white));
        RecyclerView r10 = this.k;
        VideoMicAdapter r1 = null;
        if (r10 != null) goto L13;
        Intrinsics.x("mRecyclerView");
        r10 = null;
    L13:
        r10.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        CommonStatusLayout r11 = this.m.b;
        RecyclerView r2 = this.k;
        if (r2 != null) goto L16;
        Intrinsics.x("mRecyclerView");
        r2 = null;
    L16:
        r11.addView(r2);
        this.l = new VideoMicAdapter(this.i, this.j);
        RecyclerView r12 = this.k;
        if (r12 != null) goto L19;
        Intrinsics.x("mRecyclerView");
        r12 = null;
    L19:
        VideoMicAdapter r13 = this.l;
        if (r13 != null) goto L22;
        Intrinsics.x("mAdapter");
        r13 = null;
    L22:
        r12.setAdapter(r13);
        VideoMicAdapter r14 = this.l;
        if (r14 != null) goto L25;
        Intrinsics.x("mAdapter");
    L26:
        r1.setOnItemClickListener(this);
        if (this.i.isEmpty() == false) goto L29;
        this.m.b.showNoData(R.string.multi_video_no_one_in_streaming_video);
        return;
    L29:
        this.m.b.hideAllStatus();
        return;
    L25:
        r1 = r14;
        goto L26
    }

    public final void a0(@Nullable AbsChannelWindow r4) {
        this.h = r4;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.g != null) goto L5;
        l r1 = new l(getContext());
        this.g = r1;
        Intrinsics.e(r1);
        l r2 = this.g;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.g;
        Intrinsics.e(r3);
        l r5 = this.g;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        l r6 = this.g;
        Intrinsics.e(r6);
        r6.setListener(new a());
    L5:
        l r7 = this.g;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        if (r4 == null) goto L11;
        com.yy.framework.core.ui.e0 r8 = r4.getPanelLayer();
        if (r8 == null) goto L12;
        r8.xc(this.g, true);
        return;
    L12:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(@Nullable BaseQuickAdapter<?, ?> r1, @Nullable View r2, int r3) {
        if (r3 >= this.i.size()) goto L8;
        InputDialog.a r4 = this.f;
        if (r4 == null) goto L9;
        r4.r8(r3, this.i.get(r3));
        return;
    L9:
        return;
    }

    public final void s3(@NotNull List<? extends SeatItem> r4, @NotNull List<Long> r5) {
        Intrinsics.checkNotNullParameter(r4, "datas");
        Intrinsics.checkNotNullParameter(r5, "mutedDatas");
        this.i.clear();
        Iterator<T> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        SeatItem r0 = (SeatItem) r6.next();
        if (r0.isMe() == true) goto L4;
        if (e0.i(r0.statusFlag) == false) goto L4;
        this.i.add(r0);
        goto L4
    L10:
        this.j.clear();
        this.j.addAll(r5);
        VideoMicAdapter r7 = this.l;
        if (r7 != null) goto L13;
        Intrinsics.x("mAdapter");
        r7 = null;
    L13:
        r7.notifyDataSetChanged();
        if (this.i.isEmpty() == false) goto L16;
        this.m.b.showNoData(R.string.multi_video_no_one_in_streaming_video);
        return;
    L16:
        this.m.b.hideAllStatus();
    }

    public final void setOnDialogListener(@NotNull InputDialog.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.f = r2;
    }
}
