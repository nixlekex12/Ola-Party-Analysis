package com.yy.hiyo.cactivity.list;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x0;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import com.yy.hiyo.cactivity.base.view.BookStatusView;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.channel.srv.callact.ActStatus;
import net.ihago.channel.srv.callact.AwardConfig;
import net.ihago.channel.srv.callact.BookCancelRes;
import net.ihago.channel.srv.callact.BookRes;
import net.ihago.channel.srv.callact.CancelRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActItemVH extends BaseVH<com.yy.hiyo.cactivity.base.bean.a> {

    @NotNull
    public static final Companion l = null;

    @NotNull
    private final ActItemSource d;

    @Nullable
    private final String f;

    @NotNull
    private final com.yy.hiyo.cactivity.databinding.h g;

    @NotNull
    private final Function2<com.yy.hiyo.cactivity.base.bean.a, Integer, Unit> h;

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.d i;

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.h j;

    @Nullable
    private Function1<? super com.yy.hiyo.cactivity.base.bean.a, Unit> k;

    /* JADX INFO: renamed from: com.yy.hiyo.cactivity.list.ActItemVH$1, reason: invalid class name */
    final class AnonymousClass1 extends Lambda implements Function2<com.yy.hiyo.cactivity.base.bean.a, Integer, Unit> {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        AnonymousClass1() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(com.yy.hiyo.cactivity.base.bean.a r1, Integer r2) {
            invoke(r1, r2.intValue());
            return Unit.a;
        }

        public final void invoke(@NotNull com.yy.hiyo.cactivity.base.bean.a r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "<anonymous parameter 0>");
        }
    }

    public static final class Companion {

        @SourceDebugExtension
        public static final class a extends BaseItemBinder<com.yy.hiyo.cactivity.base.bean.a, ActItemVH> {
            final /* synthetic */ ActItemSource b;
            final /* synthetic */ String c;
            final /* synthetic */ Function2<com.yy.hiyo.cactivity.base.bean.a, Integer, Unit> d;
            final /* synthetic */ Function1<com.yy.hiyo.cactivity.base.bean.a, Unit> f;

            /* JADX WARN: Multi-variable type inference failed */
            a(ActItemSource r1, String r2, Function2<? super com.yy.hiyo.cactivity.base.bean.a, ? super Integer, Unit> r3, Function1<? super com.yy.hiyo.cactivity.base.bean.a, Unit> r4) {
                this.b = r1;
                this.c = r2;
                this.d = r3;
                this.f = r4;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected ActItemVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.cactivity.databinding.h r8 = com.yy.hiyo.cactivity.databinding.h.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…lActItemBinding::inflate)");
                ActItemVH r9 = new ActItemVH(this.b, this.c, r8, this.d);
                ActItemVH.J(r9, this.f);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.cactivity.databinding.h.c(r10, r6, false);
                goto L7
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BaseItemBinder b(Companion r0, ActItemSource r1, String r2, Function1 r3, Function2 r4, int r5, Object r6) {
            if ((r5 & 4) == 0) goto L6;
            r3 = null;
        L6:
            if ((r5 & 8) == 0) goto L9;
            r4 = ActItemVH$Companion$getBinder$1.INSTANCE;
        L9:
            return r0.a(r1, r2, r3, r4);
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.cactivity.base.bean.a, ?> a(@NotNull ActItemSource r2, @Nullable String r3, @Nullable Function1<? super com.yy.hiyo.cactivity.base.bean.a, Unit> r4, @NotNull Function2<? super com.yy.hiyo.cactivity.base.bean.a, ? super Integer, Unit> r5) {
            Intrinsics.checkNotNullParameter(r2, "source");
            Intrinsics.checkNotNullParameter(r5, "onItemClick");
            return new a(r2, r3, r5, r4);
        }
    }

    public static final class a implements h0 {
        final /* synthetic */ ActItemVH a;

        /* JADX INFO: renamed from: com.yy.hiyo.cactivity.list.ActItemVH$a$a, reason: collision with other inner class name */
        public static final class C1185a extends com.yy.appbase.callback.a<CancelRes> {
            final /* synthetic */ ActItemVH a;

            C1185a(ActItemVH r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
                a((CancelRes) r1, r2);
            }

            public void a(@NotNull CancelRes r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r2, "res");
                Intrinsics.checkNotNullParameter(r3, "ext");
                Function1 r4 = ActItemVH.G(this.a);
                if (r4 == null) goto L6;
                com.yy.hiyo.cactivity.base.bean.a r5 = this.a.getData();
                Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
                r4.invoke(r5);
                return;
            }
        }

        a(ActItemVH r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            ActItemVH.I(this.a).d(this.a.getData().a(), new C1185a(this.a));
        }
    }

    public static final class b extends com.yy.appbase.callback.a<BookCancelRes> {
        final /* synthetic */ ActItemVH a;

        b(ActItemVH r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((BookCancelRes) r1, r2);
        }

        public void a(@NotNull BookCancelRes r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, "res");
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.getData().r(false);
            ActItemVH.K(this.a);
        }
    }

    public static final class c extends com.yy.appbase.callback.a<BookRes> {
        final /* synthetic */ ActItemVH a;

        c(ActItemVH r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((BookRes) r1, r2);
        }

        public void a(@NotNull BookRes r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, "res");
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.getData().r(true);
            ActItemVH.K(this.a);
        }
    }

    static {
        l = new Companion(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActItemVH(@NotNull ActItemSource r5, @Nullable String r6, @NotNull com.yy.hiyo.cactivity.databinding.h r7, @NotNull Function2<? super com.yy.hiyo.cactivity.base.bean.a, ? super Integer, Unit> r8) {
        Intrinsics.checkNotNullParameter(r5, "source");
        Intrinsics.checkNotNullParameter(r7, "binding");
        Intrinsics.checkNotNullParameter(r8, "onItemClick");
        YYConstraintLayout r1 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.root");
        super(r1, null, 2, null);
        this.d = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        this.i = (com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class);
        this.j = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG();
        YYTextView r9 = r7.o;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tvBookNum");
        com.yy.weight.extensions.k.H(r9);
        YYTextView r10 = r7.p;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.tvMember");
        com.yy.weight.extensions.k.H(r10);
        r7.f.setOnClickListener(new com.yy.hiyo.cactivity.list.a(this));
        r7.h.setOnClickListener(new com.yy.hiyo.cactivity.list.b(this));
        r7.g.setOnClickListener(new com.yy.hiyo.cactivity.list.c(this));
        r7.d.setOnClickListener(new d(this));
        r7.b().setOnClickListener(new e(this));
    }

    public static /* synthetic */ void A(ActItemVH r0, View r1) {
        D(r0, r1);
    }

    private static final void B(ActItemVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        f0 r4 = new f0.e().e(x0.k(R.string.ca_confirm_cancel_activity_tip)).c(true).g(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new a(r2)).a();
        new com.yy.framework.core.ui.dialog.frame.h(r3.getContext()).x(r4);
    }

    private static final void C(ActItemVH r17, View r18) {
        Intrinsics.checkNotNullParameter(r17, "this$0");
        r17.j.l(r17.getData().d(), r17.getData().a(), r17.getData().n(), r17.getData().e(), r17.getData().f());
        com.yy.hiyo.cactivity.base.report.a r1 = com.yy.hiyo.cactivity.base.report.a.a;
        com.yy.hiyo.cactivity.base.report.a.l(r1, "activity_share_click", r17.f, r17.getData().a(), r17.d.getValue(), null, 16, null);
        if (r17.d != ActItemSource.Discover) goto L5;
        String r0 = "6";
    L6:
        r1.n(r0, null);
        return;
    L5:
        r0 = "4";
        goto L6
    }

    private static final void D(ActItemVH r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        r7.j.h(r7.getData().d());
        com.yy.hiyo.cactivity.base.report.a r1 = com.yy.hiyo.cactivity.base.report.a.a;
        String r3 = r7.f;
        String r4 = r7.getData().a();
        int r5 = r7.d.getValue();
        com.yy.hiyo.cactivity.base.bean.a r9 = r7.getData();
        Intrinsics.checkNotNullExpressionValue(r9, RemoteMessageConst.DATA);
        r1.k("activity_enter_room_click", r3, r4, r5, com.yy.hiyo.cactivity.base.bean.b.b(r9));
    }

    private static final void E(ActItemVH r10, View r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        if (r10.getData().p() == false) goto L5;
        r10.j.a(r10.getData().a(), new b(r10));
        com.yy.hiyo.cactivity.base.report.a.l(com.yy.hiyo.cactivity.base.report.a.a, "activity_cancel_click", r10.f, r10.getData().a(), r10.d.getValue(), null, 16, null);
        return;
    L5:
        r10.j.g(r10.getData().a(), new c(r10));
        com.yy.hiyo.cactivity.base.service.h r12 = r10.j;
        com.yy.hiyo.cactivity.base.bean.a r0 = r10.getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        r12.i(r0);
        com.yy.hiyo.cactivity.base.report.a r2 = com.yy.hiyo.cactivity.base.report.a.a;
        String r4 = r10.f;
        String r5 = r10.getData().a();
        int r6 = r10.d.getValue();
        com.yy.hiyo.cactivity.base.bean.a r13 = r10.getData();
        Intrinsics.checkNotNullExpressionValue(r13, RemoteMessageConst.DATA);
        r2.k("activity_join_click", r4, r5, r6, com.yy.hiyo.cactivity.base.bean.b.b(r13));
    }

    private static final void F(ActItemVH r19, View r20) {
        Intrinsics.checkNotNullParameter(r19, "this$0");
        r19.j.b(r19.getData().a(), r19.d.getValue());
        ActItemSource r1 = r19.d;
        if (r1 != ActItemSource.RoomList) goto L5;
        com.yy.hiyo.cactivity.base.report.a r4 = com.yy.hiyo.cactivity.base.report.a.a;
        String r6 = r19.f;
        String r7 = r19.getData().a();
        com.yy.hiyo.cactivity.base.bean.a r2 = r19.getData();
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
        com.yy.hiyo.cactivity.base.report.a.l(r4, "activity_list_click", r6, r7, 0, com.yy.hiyo.cactivity.base.bean.b.b(r2), 8, null);
    L22:
        Function2<com.yy.hiyo.cactivity.base.bean.a, Integer, Unit> r3 = r19.h;
        com.yy.hiyo.cactivity.base.bean.a r5 = r19.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        r3.invoke(r5, Integer.valueOf(r19.getBindingAdapterPosition()));
        return;
    L5:
        ActItemSource r8 = ActItemSource.MineBook;
        if (r1 != r8) goto L8;
    L11:
        com.yy.hiyo.cactivity.base.report.a r13 = com.yy.hiyo.cactivity.base.report.a.a;
        String r15 = r19.getData().d();
        String r16 = r19.getData().a();
        Pair[] r9 = new Pair[5];
        String r10 = "2";
        r9[0] = o.a("enter_source", "2");
        if (r19.getData().l() != ActStatus.ACT_STATUS_PROCESSING.getValue()) goto L15;
        String r11 = "1";
    L18:
        r9[1] = o.a("act_status", r11);
        if (r19.d != r8) goto L21;
        r10 = "1";
    L21:
        r9[2] = o.a("my_act_tag_id", r10);
        r9[3] = o.a("item_num", String.valueOf(r19.getBindingAdapterPosition()));
        r9[4] = o.a("line_num", String.valueOf((r19.getBindingAdapterPosition() / 2) + 1));
        r13.k("my_activity_list_activity_click", r15, r16, 4, j0.k(r9));
        goto L22
    L15:
        if (r19.getData().l() != ActStatus.ACT_STATUS_END.getValue()) goto L17;
        r11 = "2";
        goto L18
    L17:
        r11 = "0";
        goto L18
    L8:
        if (r1 == ActItemSource.MineCreate) goto L11;
        com.yy.hiyo.cactivity.base.report.a r12 = com.yy.hiyo.cactivity.base.report.a.a;
        String r14 = r19.getData().a();
        com.yy.hiyo.cactivity.base.bean.a r17 = r19.getData();
        Intrinsics.checkNotNullExpressionValue(r17, RemoteMessageConst.DATA);
        com.yy.hiyo.cactivity.base.report.a.l(r12, "discover_activity_list_activity_click", null, r14, 0, com.yy.hiyo.cactivity.base.bean.b.b(r17), 8, null);
        goto L22
    }

    public static final /* synthetic */ Function1 G(ActItemVH r0) {
        return r0.k;
    }

    public static final /* synthetic */ com.yy.hiyo.cactivity.databinding.h H(ActItemVH r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.cactivity.base.service.h I(ActItemVH r0) {
        return r0.j;
    }

    public static final /* synthetic */ void J(ActItemVH r0, Function1 r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void K(ActItemVH r0) {
        r0.M();
    }

    private final void M() {
        this.g.d.r(getData().p());
    }

    private final void N(com.yy.hiyo.cactivity.base.bean.a r3) {
        if (this.d != ActItemSource.Discover) goto L5;
    L7:
        YYView r4 = this.g.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.btnCancel");
        com.yy.weight.extensions.k.E(r4);
        YYImageView r5 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ivCancel");
        com.yy.weight.extensions.k.E(r5);
        return;
    L5:
        if (r3.l() != ActStatus.ACT_STATUS_PLANNING.getValue()) goto L7;
        this.i.Q().c(r3.d(), new ActItemVH$updateCancelBtn$1(this));
    }

    private final void O() {
        com.yy.base.imageloader.g.D(this.g.l, getData().j().a(), 40, 40, R.drawable.ico_default_channel_cover);
        this.g.q.setText(getData().j().b());
        this.g.p.setText(String.valueOf(getData().j().c()));
    }

    private final void P(final com.yy.hiyo.cactivity.base.bean.a r4) {
        this.i.Q().a(r4.m(), new ActItemVH$updateTheme$1(this, r4));
    }

    public static /* synthetic */ void w(ActItemVH r0, View r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void x(ActItemVH r0, View r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void y(ActItemVH r0, View r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void z(ActItemVH r0, View r1) {
        E(r0, r1);
    }

    public void L(@NotNull com.yy.hiyo.cactivity.base.bean.a r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        if (r10.o() == false) goto L5;
        this.g.s.setText(x0.k(R.string.ca_violations_deleted));
        this.g.j.setImageResource(R.drawable.ca_bg_f3f4f7_5_corner);
    L6:
        P(r10);
        this.g.n.r3(r10.l(), r10.k());
        this.g.o.setText(String.valueOf(r10.b()));
        YYTextView r0 = this.g.o;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvBookNum");
        if (r10.b() <= 0) goto L9;
        boolean r1 = true;
    L10:
        int r2 = 8;
        if (r1 == false) goto L13;
        int r3 = 0;
    L14:
        r0.setVisibility(r3);
        YYLinearLayout r4 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.btnEnterRoom");
        if (this.d == ActItemSource.Discover) goto L17;
    L19:
        boolean r5 = false;
    L20:
        if (r5 == false) goto L22;
        int r6 = 0;
    L23:
        r4.setVisibility(r6);
        BookStatusView r7 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.btnBook");
        if (com.yy.appbase.account.b.n() != r10.f()) goto L26;
    L28:
        boolean r8 = false;
    L29:
        if (r8 == false) goto L31;
        int r9 = 0;
    L32:
        r7.setVisibility(r9);
        YYLinearLayout r11 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.btnShare");
        int r12 = r10.l();
        ActStatus r13 = ActStatus.ACT_STATUS_END;
        if (r12 >= r13.getValue()) goto L35;
        boolean r14 = true;
    L36:
        if (r14 == false) goto L38;
        int r15 = 0;
    L39:
        r11.setVisibility(r15);
        YYTextView r16 = this.g.m;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.statusEnded");
        if (r10.l() < r13.getValue()) goto L42;
        boolean r17 = true;
    L43:
        if (r17 == false) goto L45;
        r2 = 0;
    L45:
        r16.setVisibility(r2);
        YYTextView r18 = this.g.m;
        int r19 = r10.l();
        if (r19 != r13.getValue()) goto L49;
    L47:
        String r20 = x0.k(R.string.ca_status_ended);
    L61:
        r18.setText(r20);
        N(r10);
        M();
        O();
        YYPlaceHolderView r21 = this.g.b;
        Intrinsics.checkNotNullExpressionValue(r21, "binding.actAward");
        List<AwardConfig> r110 = r10.i().award_config;
        Intrinsics.checkNotNullExpressionValue(r110, "data.info.award_config");
        com.yy.hiyo.cactivity.base.view.a.b(r21, !r110.isEmpty(), 0, 2, null);
        return;
    L49:
        if (r19 != ActStatus.ACT_STATUS_CANCELED.getValue()) goto L53;
        int r22 = R.string.ca_status_canceled;
    L51:
        r20 = x0.k(r22);
        goto L61
    L53:
        if (r19 != ActStatus.ACT_STATUS_DELETE.getValue()) goto L59;
        if (r10.o() == false) goto L57;
        r22 = R.string.ca_violations;
        goto L51
    L57:
        r22 = R.string.ca_status_deleted;
        goto L51
    L59:
        if (r19 != ActStatus.ACT_STATUS_AUDIT.getValue()) goto L47;
        r22 = R.string.ca_activity_under_review;
        goto L51
    L42:
        r17 = false;
        goto L43
    L38:
        r15 = 8;
        goto L39
    L35:
        r14 = false;
        goto L36
    L31:
        r9 = 8;
        goto L32
    L26:
        if (r10.l() != ActStatus.ACT_STATUS_PLANNING.getValue()) goto L28;
        r8 = true;
        goto L29
    L22:
        r6 = 8;
        goto L23
    L17:
        if (r10.l() != ActStatus.ACT_STATUS_PROCESSING.getValue()) goto L19;
        r5 = true;
        goto L20
    L13:
        r3 = 8;
        goto L14
    L9:
        r1 = false;
        goto L10
    L5:
        this.g.s.setText(r10.n());
        com.yy.base.imageloader.g.C(this.g.j, r10.e(), 330, 180);
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        YYLinearLayout r0 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.btnEnterRoom");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        com.yy.hiyo.cactivity.base.report.a.l(com.yy.hiyo.cactivity.base.report.a.a, "activity_enter_room_show", this.f, getData().a(), this.d.getValue(), null, 16, null);
    L8:
        com.yy.hiyo.cactivity.base.report.a r9 = com.yy.hiyo.cactivity.base.report.a.a;
        String r11 = this.f;
        String r12 = getData().a();
        int r13 = this.d.getValue();
        Map r2 = j0.e(new Pair("item_num", String.valueOf(getBindingAdapterPosition())));
        com.yy.hiyo.cactivity.base.bean.a r3 = getData();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        r9.k("act_item_show", r11, r12, r13, j0.o(r2, com.yy.hiyo.cactivity.base.bean.b.b(r3)));
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        L((com.yy.hiyo.cactivity.base.bean.a) r1);
    }
}
