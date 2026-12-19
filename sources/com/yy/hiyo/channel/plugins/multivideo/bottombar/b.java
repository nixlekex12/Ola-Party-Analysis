package com.yy.hiyo.channel.plugins.multivideo.bottombar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.multivideo.databinding.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout implements BaseQuickAdapter.OnItemClickListener {

    @NotNull
    public static final a o = null;

    @NotNull
    private final Context d;
    private final boolean f;

    @NotNull
    private final String g;

    @Nullable
    private com.yy.hiyo.channel.plugins.multivideo.c h;

    @Nullable
    private l i;

    @Nullable
    private AbsChannelWindow j;

    @NotNull
    private List<SeatItem> k;
    private RecyclerView l;
    private KtvMuteMicAdapter m;

    @NotNull
    private final k n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.multivideo.bottombar.b$b, reason: collision with other inner class name */
    public static final class C1599b extends l.f {
        C1599b() {
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r1, boolean r2) {
        }
    }

    static {
        o = new a(null);
    }

    public b(@NotNull Context r7, @NotNull List<? extends SeatItem> r8, long r9, long r11, boolean r13, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r7, "mContext");
        Intrinsics.checkNotNullParameter(r8, "datas");
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r7);
        this.d = r7;
        this.f = r13;
        this.g = r14;
        this.k = new ArrayList();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r15 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");     // Catch: Exception -> L5
        k r12 = k.b(r15, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(this, Lay…cChannelBinding::inflate)");
        this.n = r12;
        s3(r8, r9, r11);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r16 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r12 = k.b(r16, this);
        goto L7
    }

    public static /* synthetic */ void r3(b r0, CompoundButton r1, boolean r2) {
        t3(r0, r1, r2);
    }

    private final void s3(List<? extends SeatItem> r7, long r8, long r10) {
        setBackgroundColor(x0.b(R.color.white));
        this.k.clear();
        Iterator<T> r9 = r7.iterator();
    L4:
        if (r9.hasNext() == false) goto L14;
        SeatItem r1 = (SeatItem) r9.next();
        if (r1.isMe() == true) goto L4;
        long r2 = r1.uid;
        if (r2 == r8) goto L4;
        if (r1.roleType == 15) goto L4;
        if (r2 == r10) goto L4;
        this.k.add(r1);
        goto L4
    L14:
        YYRecyclerView r11 = new YYRecyclerView(this.d, "KtvMicPanel");
        this.l = r11;
        r11.setBackgroundColor(x0.b(R.color.white));
        RecyclerView r12 = this.l;
        KtvMuteMicAdapter r13 = null;
        if (r12 != null) goto L17;
        Intrinsics.x("mRecyclerView");
        r12 = null;
    L17:
        r12.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        CommonStatusLayout r14 = this.n.b;
        RecyclerView r15 = this.l;
        if (r15 != null) goto L20;
        Intrinsics.x("mRecyclerView");
        r15 = null;
    L20:
        r14.addView(r15);
        this.m = new KtvMuteMicAdapter(this.k);
        RecyclerView r16 = this.l;
        if (r16 != null) goto L23;
        Intrinsics.x("mRecyclerView");
        r16 = null;
    L23:
        KtvMuteMicAdapter r17 = this.m;
        if (r17 != null) goto L26;
        Intrinsics.x("mAdapter");
        r17 = null;
    L26:
        r16.setAdapter(r17);
        KtvMuteMicAdapter r18 = this.m;
        if (r18 != null) goto L29;
        Intrinsics.x("mAdapter");
    L30:
        r13.setOnItemClickListener(this);
        if (this.k.isEmpty() == false) goto L33;
        this.n.b.showNoData(R.string.multi_video_no_one_in_streaming_video);
    L34:
        this.n.c.setChecked(this.f);
        this.n.c.setOnCheckedChangeListener(new com.yy.hiyo.channel.plugins.multivideo.bottombar.a(this));
        return;
    L33:
        this.n.b.hideAllStatus();
        goto L34
    L29:
        r13 = r18;
        goto L30
    }

    private static final void t3(b r0, CompoundButton r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.plugins.multivideo.c r3 = r0.h;
        if (r2 == false) goto L7;
        if (r3 == null) goto L6;
        r3.Ac();
    L6:
        com.yy.hiyo.channel.cbase.channelhiido.c.a.C(r0.g);
        return;
    L7:
        if (r3 == null) goto L9;
        r3.m7();
    L9:
        com.yy.hiyo.channel.cbase.channelhiido.c.a.i(r0.g);
    }

    public final void a0(@Nullable AbsChannelWindow r4) {
        this.j = r4;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.i != null) goto L5;
        l r1 = new l(getContext());
        this.i = r1;
        Intrinsics.e(r1);
        l r2 = this.i;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.i;
        Intrinsics.e(r3);
        l r5 = this.i;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        l r6 = this.i;
        Intrinsics.e(r6);
        r6.setListener(new C1599b());
    L5:
        l r7 = this.i;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        if (r4 == null) goto L11;
        e0 r8 = r4.getPanelLayer();
        if (r8 == null) goto L12;
        r8.xc(this.i, true);
        return;
    L12:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(@Nullable BaseQuickAdapter<?, ?> r2, @Nullable View r3, int r4) {
        if (r4 >= this.k.size()) goto L8;
        com.yy.hiyo.channel.plugins.multivideo.c r5 = this.h;
        if (r5 == null) goto L9;
        r5.a2(this.k.get(r4), this.k.get(r4).isMicForbidden());
        return;
    L9:
        return;
    }

    public final void setOnMicListener(@NotNull com.yy.hiyo.channel.plugins.multivideo.c r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.h = r2;
    }

    public final void u3(@NotNull List<? extends SeatItem> r6, long r7, long r9) {
        Intrinsics.checkNotNullParameter(r6, "datas");
        this.k.clear();
        Iterator<T> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L14;
        SeatItem r0 = (SeatItem) r8.next();
        if (r0.isMe() == true) goto L4;
        long r1 = r0.uid;
        if (r1 == r7) goto L4;
        if (r0.roleType == 15) goto L4;
        if (r1 == r9) goto L4;
        this.k.add(r0);
        goto L4
    L14:
        KtvMuteMicAdapter r10 = this.m;
        if (r10 != null) goto L17;
        Intrinsics.x("mAdapter");
        r10 = null;
    L17:
        r10.notifyDataSetChanged();
        if (this.k.isEmpty() == false) goto L20;
        this.n.b.showNoData(R.string.multi_video_no_one_in_streaming_video);
        return;
    L20:
        this.n.b.hideAllStatus();
    }
}
