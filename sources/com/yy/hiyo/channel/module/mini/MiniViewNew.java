package com.yy.hiyo.channel.module.mini;

import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MiniViewNew extends YYConstraintLayout {

    @NotNull
    public static final a h = null;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements a0 {
        final /* synthetic */ MiniViewNew a;
        final /* synthetic */ long b;

        b(MiniViewNew r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r3, @Nullable String r4, @Nullable String r5) {
            com.yy.base.logger.m.l("MiniViewNew", "setAvatar onFail userInfo.uid=%d, msg=%s, response=%s", new Object[]{Long.valueOf(this.b), r4, r5});
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r4, @Nullable List<? extends UserInfoKS> r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            if (r5.size() <= 0) goto L12;
            UserInfoKS r6 = r5.get(0);
            if (r6 != null) goto L8;
            return;
        L8:
            if (p1.E(r6.avatar) == true) goto L14;
            com.yy.base.logger.m.l("MiniViewNew", "setAvatar userInfo.uid=%d", new Object[]{Long.valueOf(r6.uid)});
            com.yy.base.imageloader.g.Q(MiniViewNew.v3(this.a), r6.avatar + x1.s(75));
            return;
        L14:
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    static {
        h = new a(null);
    }

    public MiniViewNew(@NotNull Context r2, @NotNull final m r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "presenter");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r2);
        this.d = kotlin.k.b(new MiniViewNew$avatar$2(this));
        this.f = kotlin.k.b(new MiniViewNew$closeImg$2(this));
        this.g = kotlin.k.b(new MiniViewNew$tvContent$2(this));
        View.inflate(getContext(), R.layout.layout_channel_entrance_item, this);
        setOnClickListener(new s(r3));
        getCloseImg().setOnClickListener(new t(r3));
    }

    private final CircleImageView getAvatar() {
        Object r0 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-avatar>(...)");
        return (CircleImageView) r0;
    }

    private final YYImageView getCloseImg() {
        Object r0 = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-closeImg>(...)");
        return (YYImageView) r0;
    }

    private final YYTextView getTvContent() {
        Object r0 = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-tvContent>(...)");
        return (YYTextView) r0;
    }

    public static /* synthetic */ void r3(m r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(m r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(m r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$presenter");
        r1.pB();
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L7;
        com.yy.hiyo.mixmodule.base.minilist.b r4 = (com.yy.hiyo.mixmodule.base.minilist.b) r3.U(com.yy.hiyo.mixmodule.base.minilist.b.class);
        if (r4 == null) goto L7;
        r4.V7(true);
    L7:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mini_agg_click"));
    }

    private static final void u3(m r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$presenter");
        r1.P();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "close_min_agg_cliclk"));
    }

    public static final /* synthetic */ CircleImageView v3(MiniViewNew r0) {
        return r0.getAvatar();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setChannelCover(@Nullable ChannelDetailInfo r7) {
        com.yy.hiyo.channel.base.utils.a r0 = com.yy.hiyo.channel.base.utils.a.a;
        if (r7 == null) goto L7;
        ChannelInfo r1 = r7.baseInfo;
        if (r1 == null) goto L7;
        int r2 = r1.version;
    L8:
        if (r7 == null) goto L12;
        ChannelInfo r3 = r7.baseInfo;
        if (r3 == null) goto L12;
        String r4 = r3.avatar;
    L13:
        if (r7 == null) goto L17;
        ChannelInfo r8 = r7.baseInfo;
        if (r8 == null) goto L17;
        long r5 = r8.ownerUid;
    L18:
        r0.b(r2, r4, r5, getAvatar());
        return;
    L17:
        r5 = 0;
    L12:
        r4 = null;
    L7:
        r2 = 0;
        goto L8
    }

    public final void setChannelInfo(@Nullable ChannelInfo r2) {
        if (r2 == null) goto L5;
        getTvContent().setText(r2.name);
        return;
    }

    public final void setCover(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        com.yy.base.imageloader.g.C(getAvatar(), r3, 52, 52);
    }

    public final void w3(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        if (p1.E(r2) == true) goto L5;
        com.yy.base.imageloader.g.Q(getAvatar(), r2 + x1.s(75));
        return;
    L5:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r3, new b(this, r3));
    }
}
