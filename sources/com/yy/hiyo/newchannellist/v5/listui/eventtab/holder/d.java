package com.yy.hiyo.newchannellist.v5.listui.eventtab.holder;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.l;
import com.yy.hiyo.newchannellist.v5.listui.holder.m;
import com.yy.hiyo.newchannellist.v5.listui.n;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActStatus;
import net.ihago.channel.srv.callact.AwardConfig;
import net.ihago.channel.srv.callact.BookCancelRes;
import net.ihago.channel.srv.callact.BookRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class d extends m<l> {

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.m c;

    public static final class a implements com.yy.appbase.callback.b<BookCancelRes> {
        final /* synthetic */ l a;
        final /* synthetic */ d b;
        final /* synthetic */ boolean c;
        final /* synthetic */ boolean d;

        a(l r1, d r2, boolean r3, boolean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(BookCancelRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable BookCancelRes r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            this.a.K(Boolean.FALSE);
            d.E(this.b, false, this.c, this.d);
        }
    }

    public static final class b implements com.yy.appbase.callback.b<BookRes> {
        final /* synthetic */ l a;
        final /* synthetic */ d b;
        final /* synthetic */ boolean c;
        final /* synthetic */ boolean d;

        b(l r1, d r2, boolean r3, boolean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(BookRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable BookRes r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            this.a.K(Boolean.TRUE);
            d.E(this.b, true, this.c, this.d);
        }
    }

    public d(@NotNull ViewGroup r2, @NotNull n r3, @NotNull com.yy.hiyo.newchannellist.databinding.m r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r5 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.root");
        super(r5, r3);
        this.c = r4;
        YYTextView r6 = r4.d;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.bookCount");
        k.H(r6);
    }

    public /* synthetic */ d(ViewGroup r1, n r2, com.yy.hiyo.newchannellist.databinding.m r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = com.yy.hiyo.newchannellist.databinding.m.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void D(l r0, d r1, View r2) {
        H(r0, r1, r2);
    }

    public static final /* synthetic */ void E(d r0, boolean r1, boolean r2, boolean r3) {
        r0.I(r1, r2, r3);
    }

    private static final void H(l r12, d r13, View r14) {
        Intrinsics.checkNotNullParameter(r12, "$data");
        Intrinsics.checkNotNullParameter(r13, "this$0");
        Long r0 = r12.I().act_info.uid;
        long r1 = com.yy.appbase.account.b.n();
        boolean r3 = true;
        if (r0 != null) goto L6;
    L8:
        boolean r2 = false;
    L9:
        Integer r4 = r12.I().act_info.status;
        int r5 = ActStatus.ACT_STATUS_PROCESSING.getValue();
        if (r4 != null) goto L13;
    L15:
        r3 = false;
    L16:
        if (r2 == true) goto L23;
        if (r3 == true) goto L23;
        Boolean r6 = r12.J();
        Intrinsics.checkNotNullExpressionValue(r6, "data.isBooked");
        boolean r7 = r6.booleanValue();
        com.yy.hiyo.cactivity.base.service.h r15 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG();
        if (r7 == false) goto L22;
        String r8 = r12.I().act_info.act_id;
        Intrinsics.checkNotNullExpressionValue(r8, "data.detail.act_info.act_id");
        r15.a(r8, new a(r12, r13, r2, r3));
        com.yy.hiyo.cactivity.base.report.a.l(com.yy.hiyo.cactivity.base.report.a.a, "activity_cancel_click", r12.g(), r12.H(), ActItemSource.PartyEventTabList.getValue(), null, 16, null);
        return;
    L22:
        String r9 = r12.I().act_info.act_id;
        Intrinsics.checkNotNullExpressionValue(r9, "data.detail.act_info.act_id");
        r15.g(r9, new b(r12, r13, r2, r3));
        com.yy.hiyo.cactivity.base.report.a.a.k("activity_join_click", r12.g(), r12.H(), ActItemSource.PartyEventTabList.getValue(), com.yy.hiyo.cactivity.base.bean.b.c(r12.I().act_info));
        return;
    L23:
        EnterParam r16 = EnterParam.obtain(r12.I().cinfo.cid, 0);
        r16.entryInfo = new EntryInfo(FirstEntType.V5_CHANNEL_LIST, null, null, 6, null);
        ((t) ServiceManagerProxy.getService(t.class)).zd(r16);
        com.yy.hiyo.cactivity.base.report.a.a.k("activity_enter_room_click", r12.g(), r12.H(), ActItemSource.PartyEventTabList.getValue(), com.yy.hiyo.cactivity.base.bean.b.c(r12.I().act_info));
        return;
    L13:
        if (r4.intValue() != r5) goto L15;
    L6:
        if (r0.longValue() != r1) goto L8;
        r2 = true;
        goto L9
    }

    private final void I(boolean r9, boolean r10, boolean r11) {
        com.yy.base.logger.m.l("MyEvenInnerHolder", "updateBookBtn isBooked: " + r9 + ", isMyCreate: " + r10 + ", isStarted: " + r11, new Object[0]);
        if (r10 == true) goto L10;
        if (r11 == true) goto L10;
        if (r9 == false) goto L8;
        YYTextView r12 = this.c.h;
        int r13 = R.string.ca_status_booked;
    L9:
        r12.setText(x0.k(r13));
        return;
    L8:
        r12 = this.c.h;
        r13 = R.string.ca_status_book;
    L10:
        this.c.h.setText(x0.k(R.string.btn_channel_enter));
        com.yy.hiyo.cactivity.base.report.a.l(com.yy.hiyo.cactivity.base.report.a.a, "activity_enter_room_show", getData().g(), getData().H(), ActItemSource.PartyEventTabList.getValue(), null, 16, null);
    }

    protected void F(@NotNull l r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.x(r4, r5);
        com.yy.hiyo.newchannellist.v5.listui.eventtab.d r6 = com.yy.hiyo.newchannellist.v5.listui.eventtab.d.a;
        String r0 = r4.I().cinfo.cid;
        String r1 = "";
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        String r2 = r4.I().act_info.act_id;
        if (r2 == null) goto L9;
        r1 = r2;
    L9:
        r6.c(r0, r1, com.yy.hiyo.cactivity.base.bean.b.c(r4.I().act_info));
    }

    @SuppressLint({"SetTextI18n"})
    public void G(@NotNull final l r14) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
        super.setData(r14);
        RoundImageView r0 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.cover");
        k.q(r0, r14.I().act_info.cover, 126, 70);
        Integer r1 = r14.I().act_info.status;
        ActStatus r2 = ActStatus.ACT_STATUS_PROCESSING;
        int r3 = r2.getValue();
        int r4 = 8;
        if (r1 != null) goto L6;
    L10:
        this.c.d.setText(String.valueOf(r14.I().book_total));
        YYTextView r5 = this.c.d;
        Long r6 = r14.I().book_total;
        Intrinsics.checkNotNullExpressionValue(r6, "data.detail.book_total");
        if (r6.longValue() <= 0) goto L13;
    L12:
        r4 = 0;
    L13:
        r5.setVisibility(r4);
        YYTextView r7 = this.c.j;
        Integer r8 = r14.I().act_info.status;
        int r9 = r2.getValue();
        if (r8 != null) goto L17;
    L19:
        com.yy.base.utils.d r10 = com.yy.base.utils.d.a;
        Long r11 = r14.I().act_info.start_at;
        Intrinsics.checkNotNullExpressionValue(r11, "data.detail.act_info.start_at");
        String r12 = r10.e(r11.longValue(), "yyyyMMdd HHmm");
    L20:
        r7.setText(r12);
        this.c.i.setText(r14.I().act_info.name);
        ImageListView r13 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.avatarList");
        List<UserInfo> r15 = r14.I().book_users;
        Intrinsics.checkNotNullExpressionValue(r15, "data.detail.book_users");
        ArrayList r16 = new ArrayList(r.w(r15, 10));
        Iterator<T> r17 = r15.iterator();
    L22:
        if (r17.hasNext() == false) goto L27;
        String r18 = ((UserInfo) r17.next()).avatar;
        if (r18 != null) goto L26;
        r18 = "";
    L26:
        r16.add(r18);
        goto L22
    L27:
        ImageListView.i(r13, r.X0(r16), null, 0, 6, null);
        this.c.h.setOnClickListener(new c(r14, this));
        Boolean r19 = r14.J();
        Intrinsics.checkNotNullExpressionValue(r19, "data.isBooked");
        boolean r20 = r19.booleanValue();
        Long r21 = r14.I().act_info.uid;
        long r22 = com.yy.appbase.account.b.n();
        if (r21 != null) goto L31;
    L33:
        boolean r23 = false;
    L34:
        Long r24 = r14.I().act_info.start_at;
        Intrinsics.checkNotNullExpressionValue(r24, "data.detail.act_info.start_at");
        if (r24.longValue() > (System.currentTimeMillis() / ((long) 1000))) goto L37;
        boolean r25 = true;
    L38:
        I(r20, r23, r25);
        YYPlaceHolderView r26 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r26, "binding.actAward");
        List<AwardConfig> r110 = r14.I().act_info.award_config;
        Intrinsics.checkNotNullExpressionValue(r110, "data.detail.act_info.award_config");
        com.yy.hiyo.cactivity.base.view.a.b(r26, !r110.isEmpty(), 0, 2, null);
        return;
    L37:
        r25 = false;
        goto L38
    L31:
        if (r21.longValue() != r22) goto L33;
        r23 = true;
        goto L34
    L17:
        if (r8.intValue() != r9) goto L19;
        StringBuilder r27 = new StringBuilder();
        r27.append(x0.k(R.string.title_discover_activity_processing));
        r27.append(' ');
        com.yy.base.utils.d r28 = com.yy.base.utils.d.a;
        Long r29 = r14.I().act_info.end_at;
        Intrinsics.checkNotNullExpressionValue(r29, "data.detail.act_info.end_at");
        r27.append(r28.e(r29.longValue(), "yyyyMMdd HHmm"));
        r12 = r27.toString();
        goto L20
    L6:
        if (r1.intValue() != r3) goto L10;
        this.c.d.setText(String.valueOf(r14.I().onlines));
        r5 = this.c.d;
        Long r30 = r14.I().onlines;
        Intrinsics.checkNotNullExpressionValue(r30, "data.detail.onlines");
        if (r30.longValue() <= 0) goto L13;
        goto L13
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        G((l) r1);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m
    public /* bridge */ /* synthetic */ void x(l r1, int r2) {
        F(r1, r2);
    }
}
