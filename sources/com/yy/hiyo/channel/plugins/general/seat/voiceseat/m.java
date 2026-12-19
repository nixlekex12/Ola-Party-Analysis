package com.yy.hiyo.channel.plugins.general.seat.voiceseat;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.widget.StrokeTextView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class m<T extends SeatItem> extends BaseItemBinder.ViewHolder<T> {

    @NotNull
    public static final a k = null;

    @NotNull
    private com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> b;

    @Nullable
    private RoundImageView c;

    @Nullable
    private RecycleImageView d;

    @Nullable
    private RecycleImageView f;

    @Nullable
    private StrokeTextView g;

    @Nullable
    private com.yy.hiyo.channel.component.seat.k.a h;

    @Nullable
    private SVGAImageView i;
    private boolean j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements t {
        final /* synthetic */ boolean a;
        final /* synthetic */ m<T> b;

        b(boolean r1, m<T> r2) {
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
            m<T> r2 = this.b;
            if (r1 == true) goto L8;
            StrokeTextView r3 = m.u(r2);
            if (r3 == null) goto L8;
            r3.setText(r5.get(0).nick);
        L8:
            com.yy.base.imageloader.g.Q(m.t(r2), r5.get(0).avatar + x1.s(75));
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.n {
        final /* synthetic */ m<T> a;
        final /* synthetic */ long b;

        c(m<T> r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.n
        public void a(@NotNull ChannelUser r4) {
            Intrinsics.checkNotNullParameter(r4, "user");
            if (r4.isShowChannelNick == true) goto L5;
        L11:
            m<T> r5 = this.a;
            long r0 = this.b;
            boolean r2 = false;
        L12:
            m.v(r5, r0, r2);
            return;
        L5:
            if (CommonExtensionsKt.k(r4.remark) == false) goto L11;
            StrokeTextView r1 = m.u(this.a);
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
            m.v(this.a, this.b, false);
        }
    }

    static {
        k = new a(null);
    }

    public m(@NotNull View r2, @NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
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

    private final void B(long r2) {
        if (this.b.getChannel().t().baseInfo.isShowChannelNick == false) goto L5;
        A(r2);
        return;
    L5:
        y(r2, false);
    }

    private final void E(T r3) {
        RecycleImageView r0 = this.d;
        if (r3.isMicForbidden() == false) goto L6;
        int r1 = R.drawable.group_forbidden_mic;
    L9:
        com.yy.base.imageloader.g.P(r0, r1);
        if (r3.isMicOpen() == true) goto L12;
    L15:
        this.j = true;
        D();
        return;
    L12:
        if (r3.isMicForbidden() == true) goto L15;
        this.j = false;
        return;
    L6:
        if (r3.isMicOpen() == false) goto L8;
        r1 = R.drawable.group_open_mic;
        goto L9
    L8:
        r1 = R.drawable.group_close_mic;
        goto L9
    }

    private final void F(boolean r2) {
        RecycleImageView r0 = this.f;
        if (r0 == null) goto L10;
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    private final void initView() {
        RoundImageView r0 = (RoundImageView) this.itemView.findViewById(R.id.iv_avatar);
        this.c = r0;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new l(this));
    L5:
        this.d = (RecycleImageView) this.itemView.findViewById(R.id.mic_status);
        this.f = (RecycleImageView) this.itemView.findViewById(R.id.owner_flag);
        this.g = (StrokeTextView) this.itemView.findViewById(R.id.nick_name);
        SVGAImageView r1 = (SVGAImageView) this.itemView.findViewById(R.id.svgaSpeaking);
        this.i = r1;
        DyResLoader r2 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.plugins.general.a.b;
        Intrinsics.checkNotNullExpressionValue(r3, "group_user_speaking");
        r2.m(r1, r3, false);
        SVGAImageView r4 = this.i;
        if (r4 == null) goto L10;
        r4.setVisibility(4);
        return;
    }

    public static /* synthetic */ void s(m r0, View r1) {
        w(r0, r1);
    }

    public static final /* synthetic */ RoundImageView t(m r0) {
        return r0.c;
    }

    public static final /* synthetic */ StrokeTextView u(m r0) {
        return r0.g;
    }

    public static final /* synthetic */ void v(m r0, long r1, boolean r3) {
        r0.y(r1, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void w(m r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.seat.k.a r2 = r0.h;
        if (r2 == null) goto L6;
        r2.a1((SeatItem) r0.getData());
        return;
    }

    private final void y(long r3, boolean r5) {
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r3, new b(r5, this));
    }

    public final void C() {
        SVGAImageView r0 = this.i;
        boolean r1 = false;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        SVGAImageView r2 = this.i;
        if (r2 != null) goto L9;
    L11:
        if (r1 == true) goto L13;
        return;
    L13:
        if (this.j == true) goto L19;
        SVGAImageView r3 = this.i;
        if (r3 == null) goto L20;
        r3.A();
        return;
    L20:
        return;
    L19:
        return;
    L9:
        if (r2.m() == true) goto L11;
        r1 = true;
        goto L11
    }

    public final void D() {
        SVGAImageView r0 = this.i;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        SVGAImageView r1 = this.i;
        if (r1 == null) goto L10;
        r1.I();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((SeatItem) r1);
    }

    public void x(@NotNull T r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        B(r3.uid);
        E(r3);
        if (r3.roleType != 15) goto L5;
        boolean r4 = true;
    L6:
        F(r4);
        return;
    L5:
        r4 = false;
        goto L6
    }

    public final void z(@NotNull com.yy.hiyo.channel.component.seat.k.a r2) {
        Intrinsics.checkNotNullParameter(r2, "onSeatItemListener");
        this.h = r2;
    }
}
