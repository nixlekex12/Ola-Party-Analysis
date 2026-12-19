package com.yy.hiyo.channel.module.notice.newnotice;

import android.content.Context;
import android.content.DialogInterface;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.helper.i;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.game.group.n;
import com.yy.hiyo.channel.databinding.h0;
import com.yy.hiyo.channel.module.notice.newnotice.holder.ChannelNoticeMsgItemVH;
import com.yy.hiyo.channel.module.notice.newnotice.holder.ChannelNoticeReqLoadMoreItemVH;
import com.yy.hiyo.channel.module.notice.newnotice.holder.ChannelNoticeRequestItemVH;
import com.yy.hiyo.channel.module.notice.newnotice.model.ChannelNoticeListModel;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.im.base.ChannelNoticeMessage;
import com.yy.weight.extensions.k;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelNoticeWindowNew extends DefaultWindow {

    @NotNull
    private final ChannelNoticeControllerNew a;

    @NotNull
    private final h0 b;

    @NotNull
    private h c;

    @NotNull
    private final List<Object> d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final ChannelNoticeListModel g;

    @NotNull
    private final a h;

    @NotNull
    private final b i;
    private boolean j;
    private boolean k;

    @Nullable
    private ChannelNoticeReqLoadMoreItemVH.b l;

    @Nullable
    private com.yy.appbase.page.a<List<ChannelNoticeMessage>> m;

    @Nullable
    private com.yy.appbase.page.a<List<ChannelNoticeMessage>> n;
    private int o;

    @NotNull
    private com.yy.appbase.common.helper.f p;
    private boolean q;

    @Nullable
    private ChannelNoticeMessage r;

    public final class a implements n<com.yy.appbase.page.a<List<? extends ChannelNoticeMessage>>> {
        final /* synthetic */ ChannelNoticeWindowNew a;

        public a(ChannelNoticeWindowNew r1) {
            this.a = r1;
        }

        @Override // com.yy.game.group.n
        public /* bridge */ /* synthetic */ void a(com.yy.appbase.page.a<List<? extends ChannelNoticeMessage>> r1) {
            k(r1);
        }

        @Override // com.yy.game.group.n
        public /* bridge */ /* synthetic */ void b(com.yy.appbase.page.a<List<? extends ChannelNoticeMessage>> r1, boolean r2) {
            i(r1, r2);
        }

        @Override // com.yy.game.group.n
        public void c() {
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            ChannelNoticeWindowNew.Fc(this.a).c.K(false);
        }

        @Override // com.yy.game.group.n
        public /* bridge */ /* synthetic */ void d(com.yy.appbase.page.a<List<? extends ChannelNoticeMessage>> r1) {
            j(r1);
        }

        @Override // com.yy.game.group.n
        public void e() {
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            ChannelNoticeWindowNew.Fc(this.a).c.K(false);
        }

        @Override // com.yy.game.group.n
        public void f() {
        }

        @Override // com.yy.game.group.n
        public void g(boolean r2) {
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            if (r2 == false) goto L7;
            ChannelNoticeWindowNew.Fc(this.a).c.w();
        L8:
            m.s("cpt", "msg finishLoading: ");
            return;
        L7:
            ChannelNoticeWindowNew.Fc(this.a).c.r();
            goto L8
        }

        @Override // com.yy.game.group.n
        public void h() {
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            ChannelNoticeWindowNew.Vc(this.a, true);
            ChannelNoticeWindowNew.Ec(this.a);
        }

        public void i(@NotNull com.yy.appbase.page.a<List<ChannelNoticeMessage>> r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            ChannelNoticeWindowNew.Vc(this.a, true);
            ChannelNoticeWindowNew.Uc(this.a, r3);
            StringBuilder r0 = new StringBuilder();
            r0.append("msg firstSetData size = ");
            List<ChannelNoticeMessage> r5 = r3.a();
            if (r5 == null) goto L8;
            Integer r6 = Integer.valueOf(r5.size());
        L9:
            r0.append(r6);
            r0.append(' ');
            r0.append(r4);
            m.b("cpt", r0.toString(), new Object[0]);
            ChannelNoticeWindowNew.Fc(this.a).c.K(r4);
            ChannelNoticeWindowNew.Ec(this.a);
            return;
        L8:
            r6 = null;
            goto L9
        }

        public void j(@NotNull com.yy.appbase.page.a<List<ChannelNoticeMessage>> r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            StringBuilder r0 = new StringBuilder();
            r0.append("msg normalSetData size = ");
            List<ChannelNoticeMessage> r1 = r4.a();
            if (r1 == null) goto L8;
            Integer r2 = Integer.valueOf(r1.size());
        L9:
            r0.append(r2);
            m.b("cpt", r0.toString(), new Object[0]);
            List<ChannelNoticeMessage> r5 = r4.a();
            if (r5 == null) goto L13;
            ChannelNoticeWindowNew r3 = this.a;
            ChannelNoticeWindowNew.Jc(r3).addAll(r5);
            ChannelNoticeWindowNew.Ic(r3).notifyDataSetChanged();
            return;
        L13:
            return;
        L8:
            r2 = null;
            goto L9
        }

        public void k(@NotNull com.yy.appbase.page.a<List<ChannelNoticeMessage>> r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            StringBuilder r0 = new StringBuilder();
            r0.append("msg setDataAndBanLoadMore  size = ");
            List<ChannelNoticeMessage> r1 = r5.a();
            if (r1 == null) goto L8;
            Integer r2 = Integer.valueOf(r1.size());
        L9:
            r0.append(r2);
            m.b("cpt", r0.toString(), new Object[0]);
            List<ChannelNoticeMessage> r6 = r5.a();
            if (r6 == null) goto L12;
            ChannelNoticeWindowNew r3 = this.a;
            ChannelNoticeWindowNew.Jc(r3).addAll(r6);
            ChannelNoticeWindowNew.Ic(r3).notifyDataSetChanged();
        L12:
            ChannelNoticeWindowNew.Fc(this.a).c.K(false);
            return;
        L8:
            r2 = null;
            goto L9
        }
    }

    @SourceDebugExtension
    public final class b implements n<com.yy.appbase.page.a<List<? extends ChannelNoticeMessage>>> {
        final /* synthetic */ ChannelNoticeWindowNew a;

        public b(ChannelNoticeWindowNew r1) {
            this.a = r1;
        }

        @Override // com.yy.game.group.n
        public /* bridge */ /* synthetic */ void a(com.yy.appbase.page.a<List<? extends ChannelNoticeMessage>> r1) {
            k(r1);
        }

        @Override // com.yy.game.group.n
        public /* bridge */ /* synthetic */ void b(com.yy.appbase.page.a<List<? extends ChannelNoticeMessage>> r1, boolean r2) {
            i(r1, r2);
        }

        @Override // com.yy.game.group.n
        public void c() {
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            ChannelNoticeWindowNew.Jc(this.a).remove(ChannelNoticeWindowNew.Nc(this.a));
        }

        @Override // com.yy.game.group.n
        public /* bridge */ /* synthetic */ void d(com.yy.appbase.page.a<List<? extends ChannelNoticeMessage>> r1) {
            j(r1);
        }

        @Override // com.yy.game.group.n
        public void e() {
            this.a.isAttachToWindow();
        }

        @Override // com.yy.game.group.n
        public void f() {
            ToastUtils.l(com.yy.base.g.b, R.string.channel_notice_req_load_more_fail);
        }

        @Override // com.yy.game.group.n
        public void g(boolean r2) {
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            m.s("cpt", "req finishLoading: ");
            ChannelNoticeWindowNew.Sc(this.a);
        }

        @Override // com.yy.game.group.n
        public void h() {
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            ChannelNoticeWindowNew.bd(this.a, true);
            ChannelNoticeWindowNew.Ec(this.a);
        }

        public void i(@NotNull com.yy.appbase.page.a<List<ChannelNoticeMessage>> r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            StringBuilder r0 = new StringBuilder();
            r0.append("req firstSetData size = ");
            List<ChannelNoticeMessage> r1 = r3.a();
            if (r1 == null) goto L8;
            Integer r2 = Integer.valueOf(r1.size());
        L9:
            r0.append(r2);
            r0.append(' ');
            r0.append(r4);
            m.b("cpt", r0.toString(), new Object[0]);
            ChannelNoticeWindowNew.bd(this.a, true);
            ChannelNoticeWindowNew.ad(this.a, r3);
            ChannelNoticeWindowNew.Ec(this.a);
            return;
        L8:
            r2 = null;
            goto L9
        }

        public void j(@NotNull com.yy.appbase.page.a<List<ChannelNoticeMessage>> r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            StringBuilder r0 = new StringBuilder();
            r0.append("req normalSetData size = ");
            List<ChannelNoticeMessage> r1 = r4.a();
            if (r1 == null) goto L8;
            Integer r2 = Integer.valueOf(r1.size());
        L9:
            r0.append(r2);
            m.b("cpt", r0.toString(), new Object[0]);
            if (r4.a() != null) goto L12;
            return;
        L12:
            List<ChannelNoticeMessage> r3 = r4.a();
            Intrinsics.e(r3);
            Iterator<T> r5 = r3.iterator();
        L14:
            if (r5.hasNext() == false) goto L16;
            ((ChannelNoticeMessage) r5.next()).setWhetherRequest(true);
            goto L14
        L16:
            List r6 = ChannelNoticeWindowNew.Jc(this.a);
            int r7 = ChannelNoticeWindowNew.Nc(this.a);
            List<ChannelNoticeMessage> r8 = r4.a();
            Intrinsics.e(r8);
            r6.addAll(r7, r8);
            ChannelNoticeWindowNew.Ic(this.a).notifyDataSetChanged();
            ChannelNoticeWindowNew r9 = this.a;
            int r10 = ChannelNoticeWindowNew.Nc(r9);
            List<ChannelNoticeMessage> r11 = r4.a();
            Intrinsics.e(r11);
            ChannelNoticeWindowNew.cd(r9, r10 + r11.size());
            return;
        L8:
            r2 = null;
            goto L9
        }

        public void k(@NotNull com.yy.appbase.page.a<List<ChannelNoticeMessage>> r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            StringBuilder r0 = new StringBuilder();
            r0.append("req setDataAndBanLoadMore  size = ");
            List<ChannelNoticeMessage> r1 = r4.a();
            if (r1 == null) goto L8;
            Integer r2 = Integer.valueOf(r1.size());
        L9:
            r0.append(r2);
            m.b("cpt", r0.toString(), new Object[0]);
            if (r4.a() != null) goto L12;
            return;
        L12:
            List<ChannelNoticeMessage> r3 = r4.a();
            Intrinsics.e(r3);
            Iterator<T> r5 = r3.iterator();
        L14:
            if (r5.hasNext() == false) goto L16;
            ((ChannelNoticeMessage) r5.next()).setWhetherRequest(true);
            goto L14
        L16:
            ChannelNoticeWindowNew.Jc(this.a).remove(ChannelNoticeWindowNew.Nc(this.a));
            List r6 = ChannelNoticeWindowNew.Jc(this.a);
            int r7 = ChannelNoticeWindowNew.Nc(this.a);
            List<ChannelNoticeMessage> r8 = r4.a();
            Intrinsics.e(r8);
            r6.addAll(r7, r8);
            ChannelNoticeWindowNew.Ic(this.a).notifyDataSetChanged();
            ChannelNoticeWindowNew r9 = this.a;
            int r10 = ChannelNoticeWindowNew.Nc(r9);
            List<ChannelNoticeMessage> r11 = r4.a();
            Intrinsics.e(r11);
            ChannelNoticeWindowNew.cd(r9, r10 + r11.size());
            return;
        L8:
            r2 = null;
            goto L9
        }
    }

    public static final class c implements com.yy.appbase.common.helper.c {
        final /* synthetic */ ChannelNoticeWindowNew a;

        c(ChannelNoticeWindowNew r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.helper.c
        public void E3(int r2, @NotNull i r3) {
            Intrinsics.checkNotNullParameter(r3, "info");
            Object r4 = ChannelNoticeWindowNew.Jc(this.a).get(r2);
            if ((r4 instanceof ChannelNoticeMessage) == false) goto L6;
            com.yy.hiyo.channel.module.notice.newnotice.a.a.c((ChannelNoticeMessage) r4);
            return;
        }
    }

    public ChannelNoticeWindowNew(@NotNull Context r3, @NotNull ChannelNoticeControllerNew r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "controller");
        super(r3, r4, "ChannelNoticeNew");
        this.a = r4;
        LayoutInflater r5 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L5
        h0 r6 = h0.c(r5);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …ePageNewBinding::inflate)");
        this.b = r6;
        this.c = new h(r3);
        ArrayList r7 = new ArrayList();
        this.d = r7;
        this.f = new me.drakeet.multitype.f(r7);
        this.g = new ChannelNoticeListModel();
        this.h = new a(this);
        this.i = new b(this);
        this.o = -1;
        this.p = new com.yy.appbase.common.helper.f(500);
        getBaseLayer().addView(r6.b());
        Unit r8 = Unit.a;
        initView();
        pd();
        id();
        hd();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r9 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r6 = h0.c(r9);
        goto L7
    }

    public static /* synthetic */ void Ac(ChannelNoticeWindowNew r0, DialogInterface r1) {
        wd(r0, r1);
    }

    public static /* synthetic */ void Bc(ChannelNoticeWindowNew r0, View r1) {
        rd(r0, r1);
    }

    public static /* synthetic */ void Cc(ChannelNoticeWindowNew r0, com.scwang.smartrefresh.layout.api.i r1) {
        od(r0, r1);
    }

    public static final /* synthetic */ void Ec(ChannelNoticeWindowNew r0) {
        r0.ed();
    }

    public static final /* synthetic */ h0 Fc(ChannelNoticeWindowNew r0) {
        return r0.b;
    }

    public static final /* synthetic */ me.drakeet.multitype.f Ic(ChannelNoticeWindowNew r0) {
        return r0.f;
    }

    public static final /* synthetic */ List Jc(ChannelNoticeWindowNew r0) {
        return r0.d;
    }

    public static final /* synthetic */ h Kc(ChannelNoticeWindowNew r0) {
        return r0.c;
    }

    public static final /* synthetic */ ChannelNoticeListModel Mc(ChannelNoticeWindowNew r0) {
        return r0.g;
    }

    public static final /* synthetic */ int Nc(ChannelNoticeWindowNew r0) {
        return r0.o;
    }

    public static final /* synthetic */ b Oc(ChannelNoticeWindowNew r0) {
        return r0.i;
    }

    public static final /* synthetic */ void Sc(ChannelNoticeWindowNew r0) {
        r0.gd();
    }

    public static final /* synthetic */ void Tc(ChannelNoticeWindowNew r0, boolean r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ void Uc(ChannelNoticeWindowNew r0, com.yy.appbase.page.a r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void Vc(ChannelNoticeWindowNew r0, boolean r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void Yc(ChannelNoticeWindowNew r0, ChannelNoticeMessage r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void ad(ChannelNoticeWindowNew r0, com.yy.appbase.page.a r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void bd(ChannelNoticeWindowNew r0, boolean r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void cd(ChannelNoticeWindowNew r0, int r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void dd(ChannelNoticeWindowNew r0) {
        r0.xd();
    }

    private final void ed() {
        if (this.k == true) goto L5;
        return;
    L5:
        if (this.j == false) goto L45;
        ArrayList r0 = new ArrayList();
        com.yy.appbase.page.a<List<ChannelNoticeMessage>> r1 = this.n;
        if (r1 == null) goto L24;
        Intrinsics.e(r1);
        List<ChannelNoticeMessage> r2 = r1.a();
        if (r2 == null) goto L12;
        int r3 = r2.size();
    L13:
        if (r3 <= 0) goto L24;
        com.yy.appbase.page.a<List<ChannelNoticeMessage>> r4 = this.n;
        Intrinsics.e(r4);
        Page r5 = r4.b();
        Intrinsics.e(r5);
        Long r6 = r5.total;
        Intrinsics.checkNotNullExpressionValue(r6, "mReqFirstData!!.resPage!!.total");
        long r7 = r6.longValue();
        String r8 = x0.l(R.string.channel_notice_req_title, new Object[]{Long.valueOf(r7)});
        Intrinsics.checkNotNullExpressionValue(r8, "getString(\n             …tice_req_title, reqCount)");
        r0.add(new com.yy.hiyo.channel.module.notice.newnotice.holder.a.b(r8, false));
        com.yy.appbase.page.a<List<ChannelNoticeMessage>> r9 = this.n;
        Intrinsics.e(r9);
        List<ChannelNoticeMessage> r10 = r9.a();
        Intrinsics.e(r10);
        Iterator<T> r11 = r10.iterator();
    L16:
        if (r11.hasNext() == false) goto L18;
        ChannelNoticeMessage r12 = (ChannelNoticeMessage) r11.next();
        r12.setWhetherRequest(true);
        r0.add(r12);
        goto L16
    L18:
        this.o = r0.size();
        com.yy.appbase.page.a<List<ChannelNoticeMessage>> r13 = this.n;
        Intrinsics.e(r13);
        if (r13.c() == false) goto L21;
    L25:
        com.yy.appbase.page.a<List<ChannelNoticeMessage>> r14 = this.m;
        if (r14 == null) goto L36;
        Intrinsics.e(r14);
        List<ChannelNoticeMessage> r15 = r14.a();
        if (r15 == null) goto L30;
        int r16 = r15.size();
    L31:
        if (r16 <= 0) goto L36;
        if (r7 == 0) goto L35;
        String r17 = x0.k(R.string.channel_notice_msg_title);
        Intrinsics.checkNotNullExpressionValue(r17, "getString(\n             …channel_notice_msg_title)");
        r0.add(new com.yy.hiyo.channel.module.notice.newnotice.holder.a.b(r17, false, 2, null));
    L35:
        com.yy.appbase.page.a<List<ChannelNoticeMessage>> r18 = this.m;
        Intrinsics.e(r18);
        List<ChannelNoticeMessage> r19 = r18.a();
        Intrinsics.e(r19);
        r0.addAll(r19);
    L38:
        if (r0.isEmpty() == false) goto L40;
        YYTextView r20 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r20, "binding.tvChannelNoticeNull");
        k.Y(r20);
        return;
    L40:
        this.d.clear();
        this.d.addAll(r0);
        this.f.notifyDataSetChanged();
        return;
    L30:
        r16 = 0;
    L36:
        this.b.c.K(false);
        goto L38
    L21:
        if (this.l != null) goto L23;
        this.l = new ChannelNoticeReqLoadMoreItemVH.b();
    L23:
        ChannelNoticeReqLoadMoreItemVH.b r21 = this.l;
        Intrinsics.e(r21);
        r0.add(r21);
        goto L25
    L12:
        r3 = 0;
    L24:
        r7 = 0;
        goto L25
    }

    private final void gd() {
        this.c.a();
    }

    private static final void kd(ChannelNoticeWindowNew r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.hd();
    }

    private static final void od(ChannelNoticeWindowNew r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.g.u(false, r1.h);
    }

    private static final void qd(ChannelNoticeWindowNew r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    private static final void rd(ChannelNoticeWindowNew r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.vd();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.q1();
        com.yy.hiyo.channel.module.notice.newnotice.a.a.a();
    }

    private static final int sd(int r0, ChannelNoticeMessage r1) {
        Intrinsics.checkNotNullParameter(r1, "item");
        if (r1.getWhetherRequest() != true) goto L6;
        return 0;
    L6:
        return 1;
    }

    public static /* synthetic */ void uc(ChannelNoticeWindowNew r0, com.scwang.smartrefresh.layout.api.i r1) {
        kd(r0, r1);
    }

    private final void vd() {
        f0 r7 = new f0(x0.k(R.string.tips_channel_notice_clean), x0.k(R.string.btn_voice_room_history_sure), x0.k(R.string.btn_voice_room_history_cancel), true, false, new ChannelNoticeWindowNew$showCleanDialog$okCancelDialog$1(this));
        r7.c(new g(this));
        this.c.x(r7);
    }

    public static /* synthetic */ void wc(ChannelNoticeWindowNew r0, View r1) {
        qd(r0, r1);
    }

    private static final void wd(ChannelNoticeWindowNew r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.a();
    }

    public static /* synthetic */ int xc(int r0, ChannelNoticeMessage r1) {
        return sd(r0, r1);
    }

    private final void xd() {
        m0 r0 = new m0("", true, false, null);
        this.c.x(r0);
    }

    @NotNull
    public final ChannelNoticeControllerNew getController() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.b.d;
    }

    public final void hd() {
        this.g.u(true, this.h);
        this.g.w(true, this.i);
    }

    public final void id() {
        this.b.c.T(new e(this));
        this.b.c.R(new f(this));
        this.p.d(new c(this));
        com.yy.appbase.common.helper.f r0 = this.p;
        YYRecyclerView r1 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.recyclerView");
        r0.m(r1);
        this.p.t();
        z.i().p(v2.i, this);
    }

    public final void initView() {
        this.b.c.L(false);
        this.b.b.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.b.b.setAdapter(this.f);
        this.f.w(com.yy.hiyo.channel.module.notice.newnotice.holder.a.b.class, com.yy.hiyo.channel.module.notice.newnotice.holder.a.f.a());
        this.f.w(ChannelNoticeReqLoadMoreItemVH.b.class, ChannelNoticeReqLoadMoreItemVH.f.a(new AnonymousClass1(this)));
        this.f.v(ChannelNoticeMessage.class).c(new me.drakeet.multitype.d[]{ChannelNoticeRequestItemVH.g.a(new AnonymousClass2(this)), ChannelNoticeMsgItemVH.h.a(new AnonymousClass3(this), new AnonymousClass4(this))}).a(new d());
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.framework.core.t
    public void notify(@Nullable y r6) {
        super.notify(r6);
        if (r6 == null) goto L40;
        Object r7 = r6.b;
        if ((r7 instanceof Pair) == false) goto L41;
        Pair r8 = (Pair) r7;
        Object r0 = r8.first;
        if ((r0 instanceof String) == false) goto L9;
        String r1 = (String) r0;
    L11:
        if (r1 != null) goto L13;
    L16:
        boolean r2 = true;
    L17:
        if (r2 == false) goto L19;
        return;
    L19:
        gd();
        if (this.q == true) goto L22;
        return;
    L22:
        this.q = false;
        ChannelNoticeMessage r3 = this.r;
        if (r3 == null) goto L38;
        Object r9 = r8.second;
        if ((r9 instanceof Long) == false) goto L27;
        Long r10 = (Long) r9;
    L28:
        if (r10 == null) goto L30;
        long r4 = r10.longValue();
    L31:
        int r11 = (int) r4;
        if (r11 != ECode.OK.getValue()) goto L36;
        com.yy.hiyo.channel.module.notice.newnotice.a r12 = com.yy.hiyo.channel.module.notice.newnotice.a.a;
        String r5 = "2";
    L34:
        r12.d(r5, r3);
        goto L38
    L36:
        if (r11 != ECode.CHANNEL_NOT_EXISTS.getValue()) goto L38;
        r12 = com.yy.hiyo.channel.module.notice.newnotice.a.a;
        r5 = "0";
        goto L34
    L30:
        r4 = 0;
        goto L31
    L27:
        r10 = null;
    L38:
        this.r = null;
        return;
    L13:
        if (r1.length() == 0) goto L16;
        r2 = false;
        goto L17
    L9:
        r1 = null;
        goto L11
    L41:
        return;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.channel.module.notice.newnotice.model.d.a.i();
        z.i().t(v2.i, this);
        this.p.j();
    }

    public final void pd() {
        this.b.d.setLeftTitle(x0.k(R.string.title_channle_notice));
        this.b.d.C3(R.drawable.icon_nav_back, new com.yy.hiyo.channel.module.notice.newnotice.b(this));
        this.b.d.H3(x0.k(R.string.title_channel_notice_clean), new com.yy.hiyo.channel.module.notice.newnotice.c(this));
    }
}
