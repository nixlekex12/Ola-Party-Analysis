package com.yy.hiyo.channel.plugins.multivideo.light;

import android.text.TextUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.v7;
import com.yy.appbase.unifyconfig.config.w7;
import com.yy.appbase.unifyconfig.config.x7;
import com.yy.appbase.unifyconfig.config.z6;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.framework.core.t;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.b0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.multivideo.MultiVideoWatchPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LightPanelPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.plugins.multivideo.light.a, t {

    @NotNull
    public static final a l = null;

    @Nullable
    private com.yy.hiyo.channel.plugins.multivideo.light.b h;

    @NotNull
    private final List<Object> i;

    @NotNull
    private String j;

    @NotNull
    private final com.yy.hiyo.channel.base.callback.h k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.MULTIVIDEO_CHANNEL_LIGHT);
            if ((r0 instanceof v7) == false) goto L14;
            v7 r1 = (v7) r0;
            w7 r2 = r1.a();
            Boolean r3 = null;
            if (r2 == null) goto L7;
            Boolean r4 = Boolean.valueOf(r2.a());
        L8:
            if (r4 == null) goto L16;
            w7 r5 = r1.a();
            if (r5 == null) goto L12;
            r3 = Boolean.valueOf(r5.a());
        L12:
            Intrinsics.e(r3);
            return r3.booleanValue();
        L16:
            return true;
        L7:
            r4 = null;
            goto L8
        L14:
            return true;
        }

        public final boolean b() {
            return a();
        }
    }

    public static final class b implements y.l {
        final /* synthetic */ x7 a;
        final /* synthetic */ LightPanelPresenter b;

        b(x7 r1, LightPanelPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            m.d("LightPanelPresenter", "channelId:" + r2 + ", errorCode:" + r3 + ", errorTips:" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable j r2) {
            if (this.a != null) goto L5;
            ((MultiVideoWatchPresenter) this.b.getPresenter(MultiVideoWatchPresenter.class)).Af();
            return;
        L5:
            ((MultiVideoWatchPresenter) this.b.getPresenter(MultiVideoWatchPresenter.class)).Rf(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            b0.b(this, r1);
        }
    }

    static {
        l = new a(null);
    }

    public LightPanelPresenter() {
        this.i = new ArrayList();
        this.j = "";
        this.k = new c(this);
    }

    public static /* synthetic */ void jf(LightPanelPresenter r0, String r1, q r2) {
        lf(r0, r1, r2);
    }

    private final x7 kf(String r5) {
        Iterator<T> r0 = this.i.iterator();
    L3:
        String r2 = null;
        if (r0.hasNext() == false) goto L13;
        Object r1 = r0.next();
        if ((r1 instanceof x7) == false) goto L3;
        x7 r3 = (x7) r1;
        z6 r4 = r3.a();
        if (r4 == null) goto L11;
        r2 = r4.b();
    L11:
        if (Intrinsics.c(r2, r5) == false) goto L3;
        return r3;
    L13:
        return null;
    }

    private static final void lf(LightPanelPresenter r3, String r4, q r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r5.b != q.b.e0) goto L21;
        StringBuilder r6 = new StringBuilder();
        r6.append("UriChannelLightEffect value:");
        q.a r0 = r5.c;
        if (r0 == null) goto L9;
        NotifyDataDefine.ChannelLightEffect r1 = r0.a0;
        if (r1 == null) goto L9;
        String r2 = r1.lightValue;
    L10:
        r6.append(r2);
        m.l("LightPanelPresenter", r6.toString(), new Object[0]);
        q.a r7 = r5.c;
        if (r7 == null) goto L22;
        NotifyDataDefine.ChannelLightEffect r8 = r7.a0;
        if (r8 == null) goto L23;
        String r9 = r8.lightValue;
        if (r9 != null) goto L17;
        return;
    L17:
        if (TextUtils.isEmpty(r9) == false) goto L19;
        r3.ha(false);
        return;
    L19:
        r3.mf(r9);
        return;
    L23:
        return;
    L22:
        return;
    L9:
        r2 = null;
        goto L10
    }

    private final void pf(x7 r4) {
        if (l.b() == true) goto L5;
        return;
    L5:
        if (r4 == null) goto L10;
        z6 r0 = r4.a();
        if (r0 == null) goto L10;
        String r1 = r0.b();
        if (r1 == null) goto L10;
    L11:
        getChannel().x().ec(r1, new b(r4, this));
        return;
    L10:
        r1 = "";
        goto L11
    }

    private final void sf() {
        com.yy.hiyo.channel.plugins.multivideo.light.b r0 = this.h;
        if (r0 == null) goto L6;
        r0.h7(this.i);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.light.a
    public void h7(@NotNull x7 r5) {
        Intrinsics.checkNotNullParameter(r5, "item");
        if (l.b() == true) goto L5;
        return;
    L5:
        z6 r0 = r5.a();
        String r1 = null;
        if (r0 == null) goto L8;
        String r2 = r0.b();
    L9:
        if (r2 != null) goto L11;
        m.d("LightPanelPresenter", "item.dresource?.md5 is null", new Object[0]);
    L11:
        z6 r3 = r5.a();
        if (r3 == null) goto L14;
        String r4 = r3.b();
    L15:
        if (r4 == null) goto L28;
        String r6 = this.j;
        z6 r7 = r5.a();
        if (r7 == null) goto L20;
        r1 = r7.b();
    L20:
        if (Intrinsics.c(r6, r1) == true) goto L31;
        z6 r8 = r5.a();
        if (r8 == null) goto L29;
        String r9 = r8.b();
        if (r9 == null) goto L30;
        this.j = r9;
        pf(r5);
        com.yy.hiyo.channel.cbase.channelhiido.c.a.r(r5.c());
        return;
    L30:
        return;
    L29:
        return;
    L31:
        return;
    L28:
        return;
    L14:
        r4 = null;
        goto L15
    L8:
        r2 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.light.a
    public void ha(boolean r6) {
        this.j = "";
        if (r.f(this.i) == true) goto L14;
        int r2 = 1;
        if ((this.i.get(0) instanceof com.yy.hiyo.channel.plugins.multivideo.light.item.c) == false) goto L7;
        Object r0 = this.i.get(0);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.multivideo.light.item.CloseLightItemData");
        ((com.yy.hiyo.channel.plugins.multivideo.light.item.c) r0).a = true;
    L7:
        int r1 = this.i.size();
    L8:
        if (r2 >= r1) goto L14;
        Object r3 = this.i.get(r2);
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.appbase.unifyconfig.config.MultiVideoLightItemData");
        if (((x7) r3).d() == false) goto L12;
        Object r4 = this.i.get(r2);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.unifyconfig.config.MultiVideoLightItemData");
        ((x7) r4).e(false);
    L12:
        r2 = r2 + 1;
    L14:
        if (isDestroyed() == true) goto L22;
        if (r6 == false) goto L17;
        pf(null);
        return;
    L17:
        ((MultiVideoWatchPresenter) getPresenter(MultiVideoWatchPresenter.class)).Af();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        if (l.b() == false) goto L6;
        c0 r3 = ServiceManagerProxy.d();
        Intrinsics.e(r3);
        com.hgrouter.service.b r4 = r3.U(l.class);
        Intrinsics.e(r4);
        ((l) r4).Cb(this.k);
        return;
    }

    public void mf(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "lightEffect");
        if (l.b() == true) goto L6;
        return;
    L6:
        if (Intrinsics.c(this.j, r2) == false) goto L8;
        return;
    L8:
        this.j = r2;
        x7 r3 = kf(r2);
        if (r3 == null) goto L12;
        ((MultiVideoWatchPresenter) getPresenter(MultiVideoWatchPresenter.class)).Rf(r3);
        return;
    }

    public final void nf() {
        if (this.i.isEmpty() == false) goto L16;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.MULTIVIDEO_CHANNEL_LIGHT);
        if ((r0 instanceof v7) == false) goto L18;
        v7 r1 = (v7) r0;
        w7 r2 = r1.a();
        List<x7> r3 = null;
        if (r2 == null) goto L9;
        List<x7> r4 = r2.b();
    L10:
        if (r4 == null) goto L15;
        this.i.clear();
        this.i.add(new com.yy.hiyo.channel.plugins.multivideo.light.item.c());
        List<Object> r5 = this.i;
        w7 r6 = r1.a();
        if (r6 == null) goto L14;
        r3 = r6.b();
    L14:
        Intrinsics.e(r3);
        r5.addAll(r3);
        goto L16
    L15:
        m.d("LightPanelPresenter", "onResult,light list is empty ", new Object[0]);
        return;
    L9:
        r4 = null;
        goto L10
    L18:
        return;
    L16:
        sf();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r1) {
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.hgrouter.service.b r1 = r0.U(l.class);
        Intrinsics.e(r1);
        ((l) r1).Fl(this.k);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public void qf(@NotNull com.yy.hiyo.channel.plugins.multivideo.light.b r2) {
        Intrinsics.checkNotNullParameter(r2, "lightView");
        if (l.b() == true) goto L5;
        return;
    L5:
        this.h = r2;
        r2.setPresenter(this);
    }

    public final void rf() {
        if (this.i.isEmpty() == false) goto L5;
        nf();
        return;
    L5:
        sf();
    }
}
