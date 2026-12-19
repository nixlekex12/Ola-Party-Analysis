package com.yy.hiyo.channel.component.channellist.template.manager;

import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.i;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.plugin.b;
import com.yy.hiyo.channel.component.channellist.ChannelDrawerContext;
import com.yy.hiyo.channel.component.channellist.ChannelDrawerOuterLayerLayout;
import com.yy.hiyo.channel.component.channellist.g;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    private ChannelDrawerContext a;

    @Nullable
    private ChannelDrawerOuterLayerLayout b;

    @NotNull
    private YYFrameLayout c;

    @Nullable
    private g d;

    @Nullable
    private String e;

    @NotNull
    private final com.yy.hiyo.channel.base.service.plugin.a.b f;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.channellist.template.manager.a$a, reason: collision with other inner class name */
    public static final class C1274a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ a a;

        C1274a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@Nullable String r1, @Nullable ChannelPluginData r2) {
            a.a(this.a, null);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(@NotNull String r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.CHANNEL_ID);
            a.a(this.a, null);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(@Nullable String r1, @Nullable ChannelPluginData r2, @Nullable ChannelPluginData r3) {
            a.a(this.a, null);
        }
    }

    public a(@NotNull ChannelDrawerContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        this.a = r3;
        this.c = new YYFrameLayout(this.a.getContext());
        C1274a r4 = new C1274a(this);
        this.f = r4;
        this.c.setBackgroundColor(i.e("#F3F4F7"));
        this.a.g().R2().Y2(r4);
    }

    public static final /* synthetic */ void a(a r0, ChannelDrawerOuterLayerLayout r1) {
        r0.b = r1;
    }

    public final void b() {
        this.a.g().R2().k1(this.f);
        c();
    }

    public final void c() {
        ChannelDrawerOuterLayerLayout r0 = this.b;
        if (r0 == null) goto L6;
        r0.Fc();
        return;
    }

    public final void d() {
        ChannelDrawerOuterLayerLayout r0 = this.b;
        if (r0 == null) goto L6;
        r0.Ic();
        return;
    }

    public final void e() {
        ChannelDrawerOuterLayerLayout r0 = this.b;
        if (r0 == null) goto L6;
        r0.Jc();
        return;
    }

    public final void f(@NotNull YYPlaceHolderView r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        r2.c(this.c);
    }

    public final void g(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d = r2;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "bannerIds");
        ChannelDrawerOuterLayerLayout r0 = this.b;
        if (r0 == null) goto L5;
        r0.setupTargetBannerIds(r2);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        this.e = r2;
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void i() {
        ChannelDrawerOuterLayerLayout r0 = this.b;
        if (r0 == null) goto L6;
    L4:
        Intrinsics.e(r0);
        r0.Jc();
        return;
    L6:
        this.c.removeAllViewsInLayout();
        this.b = new ChannelDrawerOuterLayerLayout(this.a, this.d, null, 0, 12, null);
        String r1 = this.e;
        if (r1 != null) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == true) goto L15;
        h(r1);
    L15:
        ChannelDrawerOuterLayerLayout r3 = this.b;
        if (r3 == null) goto L18;
        r3.wc(this.e);
    L18:
        this.e = null;
        this.c.addView(this.b, new ViewGroup.LayoutParams(-1, -1));
        r0 = this.b;
        goto L4
    L9:
        if (r1.length() == 0) goto L12;
        r2 = false;
        goto L13
    }
}
