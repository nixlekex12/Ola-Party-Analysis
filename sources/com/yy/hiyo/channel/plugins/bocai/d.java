package com.yy.hiyo.channel.plugins.bocai;

import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.f;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements f {

    public static final class a implements com.yy.hiyo.channel.plugins.bocai.data.proto.c.o {
        final /* synthetic */ BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> a;
        final /* synthetic */ Function1<Boolean, Unit> b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.d$a$a, reason: collision with other inner class name */
        public static final class C1552a implements com.yy.hiyo.channel.plugins.bocai.data.proto.c.r {
            final /* synthetic */ Function1<Boolean, Unit> a;
            final /* synthetic */ BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> b;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.d$a$a$a, reason: collision with other inner class name */
            public static final class C1553a implements com.yy.hiyo.channel.plugins.bocai.data.proto.c.p {
                final /* synthetic */ Function1<Boolean, Unit> a;
                final /* synthetic */ BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> b;

                /* JADX WARN: Multi-variable type inference failed */
                C1553a(Function1<? super Boolean, Unit> r1, BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2) {
                    this.a = r1;
                    this.b = r2;
                }

                @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.p
                public void a(@NotNull String r1, long r2, long r4, @NotNull com.yy.hiyo.channel.plugins.bocai.data.bean.d r6, @NotNull List<? extends com.yy.hiyo.channel.plugins.bocai.data.bean.a> r7, int r8, int r9) {
                    Intrinsics.checkNotNullParameter(r1, "roomId");
                    Intrinsics.checkNotNullParameter(r6, "wealthConfigData");
                    Intrinsics.checkNotNullParameter(r7, "list");
                    WealthDataService r3 = WealthDataService.INSTANCE;
                    r3.getWealthDataModel().p(r6);
                    r3.getWealthDataModel().t(r9);
                    if (4 != r8) goto L5;
                L8:
                    this.a.invoke(Boolean.TRUE);
                    return;
                L5:
                    if (1 == r8) goto L8;
                    if (3 == r8) goto L8;
                }

                @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.p
                public void b(long r1, @NotNull String r3) {
                    Intrinsics.checkNotNullParameter(r3, "reason");
                    ToastUtils.l(this.b.getMvpContext().getContext(), R.string.check_network_and_retry);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C1552a(Function1<? super Boolean, Unit> r1, BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.r
            public void a(@NotNull String r1, int r2, long r3) {
                Intrinsics.checkNotNullParameter(r1, "roomId");
                WealthDataService.INSTANCE.getWealthDataModel().v(r3);
                this.a.invoke(Boolean.TRUE);
            }

            @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.r
            public void b(long r3, @NotNull String r5) {
                Intrinsics.checkNotNullParameter(r5, "reason");
                WealthDataService.INSTANCE.getProtoServiceManager().e(this.b.e(), new C1553a(this.a, this.b));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r1, Function1<? super Boolean, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void c(BaseChannelPresenter r0, Function1 r1, com.yy.hiyo.channel.plugins.bocai.data.bean.d r2) {
            d(r0, r1, r2);
        }

        private static final void d(BaseChannelPresenter r3, Function1 r4, com.yy.hiyo.channel.plugins.bocai.data.bean.d r5) {
            Intrinsics.checkNotNullParameter(r3, "$presenter");
            Intrinsics.checkNotNullParameter(r4, "$callback");
            com.yy.hiyo.channel.plugins.bocai.base.b.i(r3.e(), r5.d());
            com.yy.base.featurelog.d.b("FTWealth", "onConfigSelected:%s", new Object[]{r5});
            WealthDataService r0 = WealthDataService.INSTANCE;
            r0.getWealthDataModel().p(r5);
            r0.getProtoServiceManager().g(r3.e(), r5.c(), new C1552a(r4, r3));
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.o
        public void a(@NotNull List<? extends com.yy.hiyo.channel.plugins.bocai.data.bean.d> r4, int r5, int r6) {
            Intrinsics.checkNotNullParameter(r4, "list");
            com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting.c r7 = new com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting.c();
            AbsChannelWindow r8 = this.a.ef();
            final BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r0 = this.a;
            final Function1<Boolean, Unit> r1 = this.b;
            r7.a(r8, r4, new c(r0, r1));
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.o
        public void b(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            ToastUtils.l(this.a.getMvpContext().getContext(), R.string.check_network_and_retry);
        }
    }

    public d() {
    }

    @Override // com.yy.hiyo.channel.cbase.module.f
    public boolean a(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        return Intrinsics.c("dayingjia", r2.gid);
    }

    @Override // com.yy.hiyo.channel.cbase.module.f
    public void b(@NotNull BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2, @NotNull GameInfo r3, @NotNull Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, "callback");
        WealthDataService.INSTANCE.getProtoServiceManager().c(new a(r2, r4));
    }
}
