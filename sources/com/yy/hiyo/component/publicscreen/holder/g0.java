package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PlanTicketMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.TicketContent;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.image.RoundConerImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends e<PlanTicketMsg> {

    @NotNull
    public static final a x = null;

    @Nullable
    private YYTextView s;

    @Nullable
    private YYTextView t;

    @Nullable
    private YYTextView u;

    @Nullable
    private YYTextView v;

    @Nullable
    private RoundConerImageView w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ g0 a;
        final /* synthetic */ TicketContent b;

        @SourceDebugExtension
        public static final class a implements com.yy.appbase.service.callback.a0 {
            final /* synthetic */ g0 a;
            final /* synthetic */ TicketContent b;
            final /* synthetic */ long c;

            a(g0 r1, TicketContent r2, long r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.service.callback.a0
            public void a(int r3, @Nullable String r4, @Nullable String r5) {
                com.yy.base.logger.m.d("ChannelPlanTicketHolder", "onFail id:" + r3 + ", msg:" + r4 + ", response:" + r5, new Object[0]);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.yy.appbase.service.callback.a0
            public void b(int r7, @Nullable List<UserInfoKS> r8) {
                TicketContent r9 = ((PlanTicketMsg) this.a.E()).getContent();
                Object r0 = null;
                if (r9 == null) goto L5;
                String r10 = r9.getCid();
            L7:
                if (Intrinsics.c(r10, this.b.getCid()) == false) goto L30;
                if (r8 == null) goto L31;
                long r1 = this.c;
                Iterator<T> r11 = r8.iterator();
            L11:
                if (r11.hasNext() == false) goto L18;
                Object r12 = r11.next();
                if (((UserInfoKS) r12).uid != r1) goto L15;
                boolean r3 = true;
            L16:
                if (r3 == false) goto L11;
                r0 = r12;
                goto L18
            L15:
                r3 = false;
            L18:
                UserInfoKS r2 = (UserInfoKS) r0;
                if (r2 == null) goto L32;
                g0 r13 = this.a;
                com.yy.base.imageloader.g.Q(g0.l0(r13), r2.avatar);
                YYTextView r14 = g0.m0(r13);
                if (r14 == null) goto L33;
                r14.setText(r2.nick);
                return;
            L33:
                return;
            L32:
                return;
            L31:
                return;
            L30:
                return;
            L5:
                r10 = null;
                goto L7
            }

            @Override // com.yy.appbase.service.callback.a0
            public /* synthetic */ int id() {
                return com.yy.appbase.service.callback.z.a(this);
            }
        }

        b(g0 r1, TicketContent r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            com.yy.base.logger.m.d("ChannelPlanTicketHolder", "fetchChannelDetailInfo onError:" + r3 + ", code:" + r4 + ", errorTips:" + r5 + ", e:" + r6, new Object[0]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r5, @Nullable ChannelDetailInfo r6) {
            TicketContent r7 = ((PlanTicketMsg) this.a.E()).getContent();
            String r0 = null;
            if (r7 == null) goto L5;
            String r8 = r7.getCid();
        L7:
            if (Intrinsics.c(r8, this.b.getCid()) == false) goto L26;
            YYTextView r9 = g0.k0(this.a);
            if (r9 == null) goto L17;
            if (r6 == null) goto L15;
            ChannelInfo r1 = r6.baseInfo;
            if (r1 == null) goto L15;
            r0 = r1.name;
        L15:
            r9.setText(r0);
        L17:
            if (r6 == null) goto L21;
            ChannelInfo r10 = r6.baseInfo;
            if (r10 == null) goto L21;
            long r11 = r10.ownerUid;
        L23:
            if (r11 <= 0) goto L27;
            ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r11, new a(this.a, this.b, r11));
            return;
        L27:
            return;
        L21:
            r11 = 0;
            goto L23
        L26:
            return;
        L5:
            r8 = null;
            goto L7
        }
    }

    static {
        x = new a(null);
    }

    public g0(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2, r3);
        this.s = (YYTextView) r2.findViewById(R.id.tv_title);
        this.t = (YYTextView) r2.findViewById(R.id.tv_up);
        this.u = (YYTextView) r2.findViewById(R.id.tv_down);
        this.v = (YYTextView) r2.findViewById(R.id.tv_enter);
        this.w = (RoundConerImageView) r2.findViewById(R.id.iv_avatar);
        YYTextView r4 = this.s;
        if (r4 == null) goto L6;
        r4.setText(com.yy.base.utils.x0.k(R.string.title_send_a_channel));
    L6:
        YYTextView r5 = this.v;
        if (r5 == null) goto L10;
        r5.setOnClickListener(new f0(this));
        return;
    }

    public static /* synthetic */ void i0(g0 r0, View r1) {
        j0(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void j0(g0 r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        TicketContent r8 = ((PlanTicketMsg) r6.E()).getContent();
        if (r8 == null) goto L5;
        String r9 = r8.getCid();
    L7:
        if (CommonExtensionsKt.k(r9) == false) goto L10;
        TicketContent r10 = ((PlanTicketMsg) r6.E()).getContent();
        Intrinsics.e(r10);
        EnterParam r11 = EnterParam.of(r10.getCid()).Z(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "15", null, 4, null)).V();
        Message r12 = Message.obtain();
        r12.what = com.yy.appbase.a.d.f;
        r12.obj = r11;
        com.yy.framework.core.v.r().v(r12);
        return;
    L10:
        return;
    L5:
        r9 = null;
        goto L7
    }

    public static final /* synthetic */ YYTextView k0(g0 r0) {
        return r0.u;
    }

    public static final /* synthetic */ RoundConerImageView l0(g0 r0) {
        return r0.w;
    }

    public static final /* synthetic */ YYTextView m0(g0 r0) {
        return r0.t;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        n0((PlanTicketMsg) r1, r2);
    }

    public void n0(@Nullable PlanTicketMsg r4, int r5) {
        super.A(r4, r5);
        if (r4 == null) goto L23;
        TicketContent r6 = r4.getContent();
        if (r6 == null) goto L24;
        YYTextView r7 = this.v;
        if (r7 == null) goto L17;
        String r1 = r6.getCid();
        com.yy.hiyo.channel.base.service.j r2 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r2 == null) goto L11;
        String r3 = r2.e();
    L13:
        if (Intrinsics.c(r1, r3) == false) goto L15;
        int r8 = 4;
    L16:
        r7.setVisibility(r8);
        goto L17
    L15:
        r8 = 0;
        goto L16
    L11:
        r3 = null;
    L17:
        com.yy.hiyo.channel.base.service.j r9 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r6.getCid());
        if (r9 == null) goto L25;
        com.yy.hiyo.channel.base.service.y r10 = r9.x();
        if (r10 == null) goto L26;
        r10.zb(new b(this, r6));
        return;
    L26:
        return;
    L25:
        return;
    L24:
        return;
    }
}
