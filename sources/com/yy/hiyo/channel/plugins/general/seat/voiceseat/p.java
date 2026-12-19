package com.yy.hiyo.channel.plugins.general.seat.voiceseat;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.g2;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class p<T extends g2> extends BaseItemBinder.ViewHolder<T> {

    @NotNull
    public static final a g = null;

    @NotNull
    private com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> b;

    @Nullable
    private RoundImageView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private n f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements t {
        final /* synthetic */ boolean a;
        final /* synthetic */ p<T> b;

        b(boolean r1, p<T> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("GroupVoiceSeatItemHolder", "onError " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            com.yy.base.logger.m.l("GroupVoiceSeatItemHolder", "onUISuccess", new Object[0]);
            boolean r1 = this.a;
            p<T> r2 = this.b;
            if (r1 == true) goto L8;
            YYTextView r3 = p.u(r2);
            if (r3 == null) goto L8;
            r3.setText(r5.get(0).nick);
        L8:
            com.yy.base.imageloader.g.Q(p.t(r2), r5.get(0).avatar + x1.s(75));
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.n {
        final /* synthetic */ p<T> a;
        final /* synthetic */ long b;

        c(p<T> r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.n
        public void a(@NotNull ChannelUser r4) {
            Intrinsics.checkNotNullParameter(r4, "user");
            if (r4.isShowChannelNick == true) goto L5;
        L11:
            p<T> r5 = this.a;
            long r0 = this.b;
            boolean r2 = false;
        L12:
            p.v(r5, r0, r2);
            return;
        L5:
            if (CommonExtensionsKt.k(r4.remark) == false) goto L11;
            YYTextView r1 = p.u(this.a);
            if (r1 == null) goto L10;
            r1.setText(r4.remark);
        L10:
            r5 = this.a;
            r0 = this.b;
            r2 = true;
            goto L12
        }

        @Override // com.yy.hiyo.channel.base.service.n
        public void b(long r2, @Nullable String r4) {
            p.v(this.a, this.b, false);
        }
    }

    static {
        g = new a(null);
    }

    public p(@NotNull View r2, @NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r2);
        this.b = r3;
        initView();
    }

    private final void A(long r4) {
        com.yy.hiyo.channel.base.service.o r0 = this.b.getChannel().r3();
        String r1 = this.b.getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r1, "context.channel.channelId");
        r0.z5(r1, r4, new c(this, r4));
    }

    private final void B(g2 r3) {
        if (this.b.getChannel().t().baseInfo.isShowChannelNick == false) goto L5;
        A(r3.a());
        return;
    L5:
        y(r3.a(), false);
    }

    private final void initView() {
        RoundImageView r0 = (RoundImageView) this.itemView.findViewById(R.id.ivAvatar);
        this.c = r0;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new o(this));
    L5:
        this.d = (YYTextView) this.itemView.findViewById(R.id.tvNick);
    }

    public static /* synthetic */ void s(p r0, View r1) {
        w(r0, r1);
    }

    public static final /* synthetic */ RoundImageView t(p r0) {
        return r0.c;
    }

    public static final /* synthetic */ YYTextView u(p r0) {
        return r0.d;
    }

    public static final /* synthetic */ void v(p r0, long r1, boolean r3) {
        r0.y(r1, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void w(p r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        n r4 = r2.f;
        if (r4 == null) goto L6;
        r4.I2(((g2) r2.getData()).a());
        return;
    }

    private final void y(long r3, boolean r5) {
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r3, new b(r5, this));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((g2) r1);
    }

    public void x(@NotNull T r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        B(r2);
    }

    public final void z(@NotNull n r2) {
        Intrinsics.checkNotNullParameter(r2, "onSeatItemListener");
        this.f = r2;
    }
}
