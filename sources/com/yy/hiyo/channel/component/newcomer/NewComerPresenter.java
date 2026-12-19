package com.yy.hiyo.channel.component.newcomer;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.newuserlabel.MicGiftMsg;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class NewComerPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a j = null;

    @Nullable
    private h h;

    @NotNull
    private final f<MicGiftMsg> i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements e<GiftItemInfo> {
        final /* synthetic */ NewComerPresenter a;
        final /* synthetic */ long b;
        final /* synthetic */ int c;

        @SourceDebugExtension
        public static final class a implements com.yy.hiyo.channel.component.newcomer.c.a {
            final /* synthetic */ GiftItemInfo a;
            final /* synthetic */ NewComerPresenter b;
            final /* synthetic */ long c;
            final /* synthetic */ int d;

            a(GiftItemInfo r1, NewComerPresenter r2, long r3, int r5) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r5;
            }

            @Override // com.yy.hiyo.channel.component.newcomer.c.a
            public void a() {
                com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
                long r1 = this.c;
                r0.n(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r1, null));
                r0.o(0);
                r0.j(0);
                com.yy.hiyo.wallet.base.revenue.prop.bean.e r2 = new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r.e(r0), this.a, 13, 1, false);
                com.yy.hiyo.wallet.base.revenue.prop.e r3 = ((k) ServiceManagerProxy.getService(k.class)).qm(this.b.e());
                if (r3 == null) goto L5;
                r3.c(r2);
            L5:
                com.yy.hiyo.channel.base.hiido.c.a.e(this.c, this.d, this.b.e(), this.b.cf());
            }

            @Override // com.yy.hiyo.channel.component.newcomer.c.a
            public void b() {
                com.yy.hiyo.channel.base.hiido.c.a.d(this.c, this.d, this.b.e(), this.b.cf());
            }

            @Override // com.yy.hiyo.channel.component.newcomer.c.a
            @NotNull
            public String getGiftIcon() {
                String r0 = this.a.getStaticIcon();
                Intrinsics.checkNotNullExpressionValue(r0, "result.staticIcon");
                return r0;
            }
        }

        b(NewComerPresenter r1, long r2, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        public void a(@Nullable GiftItemInfo r13) {
            String r0 = com.yy.appbase.extensions.b.a(this);
            StringBuilder r1 = new StringBuilder();
            r1.append("handleNewComerGift, getGift=");
            if (r13 == null) goto L5;
            String r2 = r13.getStaticIcon();
        L6:
            r1.append(r2);
            m.l(r0, r1.toString(), new Object[0]);
            if (r13 == null) goto L19;
            NewComerPresenter r3 = this.a;
            long r9 = this.b;
            int r11 = this.c;
            if (r3.isDestroyed() == false) goto L12;
            return;
        L12:
            if (r3.getDialogLinkManager() != null) goto L14;
            r3.Q6(new h(((com.yy.hiyo.channel.cbase.context.c) r3.getMvpContext()).getContext()));
        L14:
            com.yy.hiyo.channel.component.newcomer.c r4 = new com.yy.hiyo.channel.component.newcomer.c(new a(r13, r3, r9, r11));
            h r14 = r3.getDialogLinkManager();
            if (r14 == null) goto L17;
            r14.x(r4);
        L17:
            com.yy.hiyo.channel.base.hiido.c.a.f(r9, r11, r3.e(), r3.cf());
            return;
        L19:
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r4, @Nullable String r5) {
            m.l(com.yy.appbase.extensions.b.a(this), "handleNewComerGift, onFailed code=" + r4 + " msg:" + r5, new Object[0]);
        }
    }

    public static final class c implements f<MicGiftMsg> {
        final /* synthetic */ NewComerPresenter a;

        c(NewComerPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull MicGiftMsg r5) {
            Intrinsics.checkNotNullParameter(r5, "notify");
            m.l(com.yy.appbase.extensions.b.a(this), "micGiftMsg, onNotify:" + r5.uri + " gift:" + r5.gift.reward_id + " uid:" + r5.new_uid, new Object[0]);
            Integer r0 = r5.uri;
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.intValue() != 2) goto L13;
            Reward r1 = r5.gift;
            if (r1 == null) goto L14;
            Integer r2 = r1.reward_id;
            if (r2 == null) goto L15;
            NewComerPresenter r3 = this.a;
            int r4 = r2.intValue();
            Long r6 = r5.new_uid;
            Intrinsics.checkNotNullExpressionValue(r6, "notify.new_uid");
            NewComerPresenter.jf(r3, r4, r6.longValue());
            return;
        L15:
            return;
        L14:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.newuserlabel";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((MicGiftMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        j = new a(null);
    }

    public NewComerPresenter() {
        this.i = new c(this);
    }

    public static final /* synthetic */ void jf(NewComerPresenter r0, int r1, long r2) {
        r0.kf(r1, r2);
    }

    private final void kf(int r3, long r4) {
        ((k) ServiceManagerProxy.c().U(k.class)).K6(r3, new b(this, r4, r3));
    }

    public final void Q6(@Nullable h r1) {
        this.h = r1;
    }

    @Nullable
    public final h getDialogLinkManager() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        com.yy.hiyo.proto.r.o().B(this.i);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.proto.r.o().S(this.i);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
