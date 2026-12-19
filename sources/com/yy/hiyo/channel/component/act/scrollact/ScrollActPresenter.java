package com.yy.hiyo.channel.component.act.scrollact;

import android.content.Context;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.config.f3;
import com.yy.appbase.web.h;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.component.act.BaseActWebPresenter;
import com.yy.hiyo.channel.component.act.rightbanner.RightBannerActivityPresenter;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import com.yy.webservice.event.NotifyJs;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ScrollActPresenter extends BaseActWebPresenter implements com.yy.base.callback.a<ActivityActionList>, com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a.InterfaceC1242a, com.yy.hiyo.channel.cbase.context.e, com.yy.hiyo.channel.component.act.scrollact.b {

    @NotNull
    public static final a s = null;

    @Nullable
    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.c j;

    @Nullable
    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.d k;

    @Nullable
    private int[] l;

    @Nullable
    private YYFrameLayout m;

    @Nullable
    private f n;

    @Nullable
    private com.yy.hiyo.channel.module.js.a o;

    @Nullable
    private ActivityActionList p;

    @NotNull
    private final c q;

    @NotNull
    private final com.yy.base.callback.a<int[]> r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ActivityAction.PictureType.values().length];
            r0[ActivityAction.PictureType.IMAGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[ActivityAction.PictureType.SVGA.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[ActivityAction.PictureType.H5.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ ScrollActPresenter a;

        c(ScrollActPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@NotNull String r2, @NotNull ChannelPluginData r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r3, "pluginData");
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(@NotNull String r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            f r4 = ScrollActPresenter.pf(this.a);
            if (r4 == null) goto L5;
            r4.d0(r3);
        L5:
            ScrollActPresenter.rf(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(@NotNull String r2, @NotNull ChannelPluginData r3, @NotNull ChannelPluginData r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r3, "pluginData");
            Intrinsics.checkNotNullParameter(r4, "beforePlugin");
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ ScrollActPresenter a;
        final /* synthetic */ ActivityActionList b;

        public d(ScrollActPresenter r1, ActivityActionList r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ScrollActPresenter.qf(this.a, this.b);
            ScrollActPresenter r0 = this.a;
            k.w(r0, new ScrollActPresenter$onResponse$1$1(r0, this.b));
        }
    }

    static {
        s = new a(null);
    }

    public ScrollActPresenter() {
        this.q = new c(this);
        this.r = new com.yy.hiyo.channel.component.act.scrollact.d(this);
    }

    private final void Bf() {
        if (Cf(getChannel().R2().yf().mode) == false) goto L6;
        com.yy.hiyo.wallet.base.action.c r3 = m3();
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).v4(getChannel().e(), r3, 17, this, true);
        return;
    }

    private final boolean Cf(int r2) {
        if (r2 != 12) goto L5;
        return false;
    L5:
        if (r2 != 100) goto L7;
        return false;
    L7:
        if (r2 != 102) goto L9;
        return false;
    L9:
        if (r2 != 200) goto L11;
        return false;
    L11:
        if (r2 == 300) goto L19;
        return true;
    L19:
        return false;
    }

    private final void Df(ActivityActionList r6) {
        this.p = r6;
        float r0 = 10;
        int r1 = w0.d(r0);
        int r2 = w0.d(r0);
        if (r6 == null) goto L10;
        List<ActivityAction> r3 = r6.list;
        if (r3 == null) goto L10;
        Iterator<T> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        ActivityAction r5 = (ActivityAction) r4.next();
        r1 = Math.max(r5.width, r1);
        r2 = Math.max(r5.height, r2);
    L10:
        f r7 = wf(r1, r2);
        List<ActivityAction> r8 = null;
        if (r7 == null) goto L16;
        if (r6 == null) goto L14;
        List<ActivityAction> r9 = r6.list;
    L15:
        r7.X(r9, this);
        goto L16
    L14:
        r9 = null;
    L16:
        if (r6 == null) goto L18;
        r8 = r6.list;
    L18:
        ((com.yy.hiyo.channel.cbase.tools.actweb.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.tools.actweb.a.class)).Fn().getScrollActData().d(jf(r8));
    }

    private final void Ef(int[] r3) {
        if (r3.length <= 1) goto L13;
        int r0 = r3[1];
        if (r0 <= 0) goto L14;
        f r1 = this.n;
        if (r1 == null) goto L11;
        if (r1 == null) goto L10;
        r1.c0(r0);
    L10:
        r3 = null;
    L11:
        this.l = r3;
        return;
    L14:
        return;
    }

    private final com.yy.hiyo.wallet.base.action.c m3() {
        ChannelTagItem r0 = Ze().baseInfo.tag.getFirstTag();
        com.yy.hiyo.wallet.base.action.c r1 = new com.yy.hiyo.wallet.base.action.c("" + r0.getTagId(), r0.getName(), getChannel().T2().Eb(com.yy.appbase.account.b.n()));
        r1.m(getChannel().R2().yf().getMode());
        r1.k(getChannel().R2().yf().getPluginId());
        ChannelPluginData r2 = getChannel().R2().yf();
        Intrinsics.checkNotNullExpressionValue(r2, "channel.pluginService.curPluginData");
        r1.l(com.yy.hiyo.channel.base.bean.plugins.a.a(r2));
        r1.j(getChannel().t3().d4());
        return r1;
    }

    public static /* synthetic */ void mf(ScrollActPresenter r0, int[] r1) {
        yf(r0, r1);
    }

    public static final /* synthetic */ YYFrameLayout nf(ScrollActPresenter r0) {
        return r0.m;
    }

    public static final /* synthetic */ f pf(ScrollActPresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ void qf(ScrollActPresenter r0, ActivityActionList r1) {
        r0.xf(r1);
    }

    public static final /* synthetic */ void rf(ScrollActPresenter r0) {
        r0.Bf();
    }

    public static final /* synthetic */ void sf(ScrollActPresenter r0, ActivityActionList r1) {
        r0.Df(r1);
    }

    private final void tf() {
        ((RightBannerActivityPresenter) getPresenter(RightBannerActivityPresenter.class)).C2(this.r);
    }

    private final String uf(String r5) {
        HashMap r0 = new HashMap(3);
        com.yy.hiyo.channel.module.js.a r1 = this.o;
        Float r2 = null;
        if (r1 == null) goto L5;
        Float r3 = Float.valueOf(r1.e());
    L6:
        r0.put("w", String.valueOf(CommonExtensionsKt.n(r3)));
        com.yy.hiyo.channel.module.js.a r4 = this.o;
        if (r4 == null) goto L9;
        r2 = Float.valueOf(r4.b());
    L9:
        r0.put("h", String.valueOf(CommonExtensionsKt.n(r2)));
        return t1.b(r5, r0);
    L5:
        r3 = null;
        goto L6
    }

    private final String vf(String r4) {
        ActivityActionList r0 = this.p;
        if (r0 == null) goto L17;
        List<ActivityAction> r1 = r0.list;
        if (r1 == null) goto L17;
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L12;
        Object r3 = r2.next();
        if (Intrinsics.c(String.valueOf(((ActivityAction) r3).originType), r4) == false) goto L8;
    L13:
        ActivityAction r5 = (ActivityAction) r3;
        if (r5 == null) goto L17;
        String r6 = Long.valueOf(r5.id).toString();
        if (r6 == null) goto L17;
        return r6;
    L12:
        r3 = null;
    L17:
        return "";
    }

    private final f wf(int r8, int r9) {
        if (this.n != null) goto L17;
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        if (getChannel().R2().yf().mode == 14) goto L7;
    L9:
        boolean r5 = false;
    L10:
        f r0 = new f(r2, r8, r9, r5, new ScrollActPresenter$getActionContainer$1(this));
        this.n = r0;
        r0.setRoomId(e());
        com.yy.hiyo.channel.component.act.b.a.d(e(), "");
        YYFrameLayout r10 = this.m;
        if (r10 == null) goto L13;
        r10.addView(this.n);
    L13:
        int[] r11 = this.l;
        if (r11 == null) goto L17;
        Intrinsics.e(r11);
        Ef(r11);
        goto L17
    L7:
        if (getChannel().R2().yf().isVideoMode() == false) goto L9;
        r5 = true;
    L17:
        return this.n;
    }

    private final com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a<?> x9(ActivityAction.PictureType r2) {
        int r3 = b.a[r2.ordinal()];
        if (r3 == 1) goto L15;
        if (r3 == 2) goto L11;
        if (r3 == 3) goto L20;
        return null;
    L20:
        return kf();
    L11:
        if (this.k != null) goto L21;
        this.k = new com.yy.hiyo.channel.component.act.rightbanner.viewmanager.d(this);
    L21:
        return this.k;
    L15:
        if (this.j != null) goto L18;
        this.j = new com.yy.hiyo.channel.component.act.rightbanner.viewmanager.c(this);
    L18:
        return this.j;
    }

    private final void xf(ActivityActionList r4) {
        if (com.yy.base.g.a() > 1) goto L5;
    L6:
        if (r4 == null) goto L33;
        List<ActivityAction> r5 = r4.list;
        if (r5 == null) goto L34;
        Iterator<T> r6 = r5.iterator();
    L11:
        if (r6.hasNext() == false) goto L35;
        ActivityAction r0 = (ActivityAction) r6.next();
        if (r0.pictureType != ActivityAction.PictureType.H5) goto L11;
        if (p1.G(r0.lowEndUrl) == false) goto L11;
        r0.iconUrl = r0.lowEndUrl;
        r0.pictureType = ActivityAction.PictureType.IMAGE;
        int r1 = r0.lowEndWidth;
        if (r1 <= 0) goto L11;
        if (r0.height <= 0) goto L11;
        r0.width = r1;
        r0.height = r0.lowEndHeight;
        goto L11
    L35:
        return;
    L34:
        return;
    L33:
        return;
    L5:
        if (f3.b.b() == true) goto L6;
    }

    private static final void yf(ScrollActPresenter r1, int[] r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "loction");
        r1.Ef(r2);
    }

    public void Af(@Nullable ActivityActionList r2) {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        u.S(new d(this, r2));
        return;
    L8:
        qf(this, r2);
        k.w(this, new ScrollActPresenter$onResponse$1$1(this, r2));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        Bf();
        getChannel().R2().Y2(this.q);
        tf();
        return;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a.InterfaceC1242a
    public void J1(@Nullable ActivityAction r5) {
        m.l("ScrollActPresenter", "onActivityActionClick " + r5, new Object[0]);
        if (r5 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.act.b.a.b(e(), String.valueOf(r5.id));
        if (((com.yy.hiyo.channel.cbase.tools.actweb.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.tools.actweb.a.class)).DF(String.valueOf(r5.originType)) == false) goto L8;
        com.yy.hiyo.channel.cbase.tools.actweb.data.b r0 = new com.yy.hiyo.channel.cbase.tools.actweb.data.b();
        r0.c(String.valueOf(r5.originType));
        String r6 = r5.linkUrl;
        Intrinsics.checkNotNullExpressionValue(r6, "action.linkUrl");
        r0.d(r6);
        v.r().e(com.yy.hiyo.channel.cbase.d.y, r0);
        return;
    L8:
        com.yy.hiyo.wallet.base.action.a.a().b(r5);
    }

    @Override // com.yy.hiyo.channel.component.act.scrollact.b
    @Nullable
    public View Wa(@Nullable Context r5, @NotNull ActivityAction r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        ActivityAction.PictureType r7 = r6.pictureType;
        Intrinsics.checkNotNullExpressionValue(r7, "data.pictureType");
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a<?> r8 = x9(r7);
        if (r8 != null) goto L6;
        return null;
    L6:
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        RoomActivityAction r1 = RoomActivityAction.from(r6);
        r1.isUpdateSize = false;
        if (r6.pictureType != ActivityAction.PictureType.H5) goto L9;
        String r9 = r6.iconUrl;
        Intrinsics.checkNotNullExpressionValue(r9, "data.iconUrl");
        r1.iconUrl = uf(r9);
    L9:
        Unit r10 = Unit.a;
        com.yy.hiyo.channel.component.act.rightbanner.ui.d r11 = r8.a(r0, r1);
        Intrinsics.checkNotNullExpressionValue(r11, "baseViewManager.getView(…         }\n            })");
        if (com.yy.base.g.f == false) goto L12;
        r11.setBackgroundColor(x0.b(R.color.green_59));
    L12:
        return r11;
    }

    @Override // com.yy.hiyo.channel.component.act.BaseActWebPresenter
    public void lf(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "webId");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        super.lf(r2, r3);
        com.yy.hiyo.channel.component.act.b.a.b(e(), vf(r2));
    }

    @Override // com.yy.hiyo.channel.component.act.BaseActWebPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.c r0 = this.j;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        this.j = null;
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.d r1 = this.k;
        if (r1 == null) goto L8;
        r1.b();
    L8:
        this.k = null;
        ((RightBannerActivityPresenter) getPresenter(RightBannerActivityPresenter.class)).h3(this.r);
        getChannel().R2().k1(this.q);
        YYFrameLayout r2 = this.m;
        if (r2 == null) goto L11;
        r2.removeAllViews();
    L11:
        this.m = null;
    }

    @Override // com.yy.base.callback.a
    public /* bridge */ /* synthetic */ void onResponse(ActivityActionList r1) {
        Af(r1);
    }

    public final void setVisible(boolean r2) {
        YYFrameLayout r0 = this.m;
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

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        if ((r3 instanceof YYPlaceHolderView) == false) goto L9;
        if (this.m != null) goto L7;
        this.m = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L7:
        YYFrameLayout r0 = this.m;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r3).c(r0);
        return;
    L9:
        if (this.m == null) goto L11;
        return;
    L11:
        if ((r3 instanceof YYFrameLayout) == false) goto L16;
        this.m = (YYFrameLayout) r3;
        return;
    }

    @Override // com.yy.hiyo.channel.component.act.scrollact.b
    public void y9(int r2, @NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemContainer");
        ActivityActionList r4 = this.p;
        if (r4 == null) goto L11;
        List<ActivityAction> r5 = r4.list;
        if (r5 == null) goto L12;
        ActivityAction r6 = (ActivityAction) r.k0(r5, r2);
        if (r6 == null) goto L13;
        com.yy.hiyo.channel.cbase.tools.actweb.data.b r7 = new com.yy.hiyo.channel.cbase.tools.actweb.data.b();
        r7.c(String.valueOf(r6.originType));
        String r8 = r6.linkUrl;
        Intrinsics.checkNotNullExpressionValue(r8, "data.linkUrl");
        r7.d(r8);
        v.r().e(com.yy.hiyo.channel.cbase.d.y, r7);
        return;
    L13:
        return;
    L12:
        return;
    }

    public final void zf(@NotNull Message r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
        Object r8 = r7.obj;
        if ((r8 instanceof com.yy.hiyo.channel.module.js.a) == false) goto L71;
        String r3 = null;
        if (this.n == null) goto L57;
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.channel.module.js.ChannelActParam");
        com.yy.hiyo.channel.module.js.a r9 = (com.yy.hiyo.channel.module.js.a) r8;
        String r0 = r9.a();
        com.yy.hiyo.channel.module.js.a r4 = this.o;
        if (r4 == null) goto L9;
        String r5 = r4.a();
    L11:
        if (Intrinsics.c(r0, r5) == false) goto L13;
        return;
    L13:
        this.o = r9;
        ActivityActionList r10 = this.p;
        if (r10 == null) goto L29;
        List<ActivityAction> r11 = r10.list;
        if (r11 == null) goto L29;
        Iterator<T> r12 = r11.iterator();
    L19:
        if (r12.hasNext() == false) goto L27;
        Object r1 = r12.next();
        String r6 = String.valueOf(((ActivityAction) r1).activityType);
        com.yy.hiyo.channel.module.js.a r13 = this.o;
        if (r13 == null) goto L23;
        String r14 = r13.d();
    L25:
        if (Intrinsics.c(r6, r14) == false) goto L19;
    L28:
        ActivityAction r2 = (ActivityAction) r1;
    L30:
        if (r2 != null) goto L36;
        StringBuilder r15 = new StringBuilder();
        r15.append("onJsEvent return ");
        com.yy.hiyo.channel.module.js.a r16 = this.o;
        if (r16 == null) goto L34;
        r3 = r16.d();
    L34:
        r15.append(r3);
        m.d("ScrollActPresenter", r15.toString(), new Object[0]);
        return;
    L36:
        f r17 = this.n;
        if (r17 == null) goto L39;
        com.yy.hiyo.channel.module.js.a r18 = this.o;
        Intrinsics.e(r18);
        r17.setData(r18);
    L39:
        ActivityActionList r19 = this.p;
        if (r19 == null) goto L72;
        List<ActivityAction> r20 = r19.list;
        if (r20 == null) goto L73;
        Iterator<T> r21 = r20.iterator();
    L45:
        if (r21.hasNext() == false) goto L74;
        ActivityAction r22 = (ActivityAction) r21.next();
        String r23 = String.valueOf(r22.originType);
        com.yy.hiyo.channel.module.js.a r24 = this.o;
        if (r24 == null) goto L49;
        String r25 = r24.d();
    L51:
        if (Intrinsics.c(r23, r25) == true) goto L45;
        h0 r26 = (h0) ServiceManagerProxy.getService(h0.class);
        String r27 = String.valueOf(r22.originType);
        NotifyJs r28 = h.z;
        com.yy.hiyo.channel.module.js.a r29 = this.o;
        if (r29 == null) goto L55;
        String r30 = r29.a();
    L56:
        r26.Ih(r27, r28, r30);
        goto L45
    L55:
        r30 = null;
        goto L56
    L49:
        r25 = null;
        goto L51
    L74:
        return;
    L73:
        return;
    L72:
        return;
    L23:
        r14 = null;
        goto L25
    L27:
        r1 = null;
    L29:
        r2 = null;
        goto L30
    L9:
        r5 = null;
        goto L11
    L57:
        this.o = null;
        StringBuilder r31 = new StringBuilder();
        r31.append("onJsEvent  scrollActView is null ");
        if (this.n != null) goto L60;
        boolean r32 = true;
    L61:
        r31.append(r32);
        m.b("ScrollActPresenter", r31.toString(), new Object[0]);
        return;
    L60:
        r32 = false;
        goto L61
    }
}
