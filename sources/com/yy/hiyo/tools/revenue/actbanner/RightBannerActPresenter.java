package com.yy.hiyo.tools.revenue.actbanner;

import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.f3;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.s;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.act.ActivityContainer;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityActionList;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class RightBannerActPresenter extends BasePresenter<PageMvpContext> implements com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a.InterfaceC1242a, com.yy.hiyo.channel.component.act.rightbanner.b, com.yy.hiyo.channel.cbase.tools.actweb.b {

    @NotNull
    public static final a p = null;

    @Nullable
    private t<RoomActivityActionList> a;

    @Nullable
    private t<Boolean> b;

    @Nullable
    private com.yy.hiyo.wallet.base.e.a c;

    @Nullable
    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a<?> d;

    @Nullable
    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a<?> f;

    @NotNull
    private final List<com.yy.base.callback.a<int[]>> g;

    @Nullable
    private int[] h;
    private s i;

    @Nullable
    private ActivityContainer j;

    @Nullable
    private FrameLayout k;

    @Nullable
    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b l;

    @NotNull
    private com.yy.hiyo.channel.component.act.webact.data.b m;

    @NotNull
    private final com.yy.hiyo.wallet.base.e.c n;

    @NotNull
    private final Runnable o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.component.act.webact.data.b {
        final /* synthetic */ RightBannerActPresenter a;

        b(RightBannerActPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.web.b
        @Nullable
        public c0 getService() {
            return ServiceManagerProxy.d();
        }

        @Override // com.yy.hiyo.channel.component.act.webact.data.b
        public void lg(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r3, "webId");
            com.yy.hiyo.channel.cbase.tools.actweb.data.b r0 = new com.yy.hiyo.channel.cbase.tools.actweb.data.b();
            r0.c(r3);
            r0.d(r2);
            v.r().e(com.yy.hiyo.channel.cbase.d.y, r0);
        }

        @Override // com.yy.appbase.web.b
        public boolean yl(@NotNull Message r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            v.r().v(r2);
            return true;
        }
    }

    public static final class c implements com.yy.hiyo.wallet.base.e.c {
        final /* synthetic */ RightBannerActPresenter a;

        c(RightBannerActPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.e.c
        @NotNull
        public String a() {
            return this.a.getRoomId();
        }

        @Override // com.yy.hiyo.wallet.base.e.c
        @Nullable
        public com.yy.hiyo.wallet.base.action.c h(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "roomId");
            if (Intrinsics.c(this.a.getRoomId(), r2) == true) goto L7;
            return null;
        L7:
            return RightBannerActPresenter.cf(this.a);
        }
    }

    public static final class d implements com.yy.hiyo.wallet.base.e.a {
        final /* synthetic */ RightBannerActPresenter a;
        final /* synthetic */ boolean b;

        d(RightBannerActPresenter r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.wallet.base.e.a
        public /* synthetic */ void E3(List r1) {
            com.yy.hiyo.wallet.base.d.b(this, r1);
        }

        @Override // com.yy.hiyo.wallet.base.e.a
        public void ce(@NotNull List<? extends com.yy.hiyo.wallet.base.action.b<RoomActivityActionList>> r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            String r0 = this.a.getRoomId();
            com.yy.hiyo.wallet.base.action.c r1 = RightBannerActPresenter.cf(this.a);
            c0 r2 = ServiceManagerProxy.d();
            Intrinsics.e(r2);
            com.yy.hiyo.wallet.base.action.b r3 = ((com.yy.hiyo.wallet.base.e) r2.U(com.yy.hiyo.wallet.base.e.class)).nk(r6, r0, r1);
            StringBuilder r4 = new StringBuilder();
            r4.append("location: ");
            s r5 = RightBannerActPresenter.af(this.a);
            RoomActivityActionList r7 = null;
            if (r5 != null) goto L5;
            Intrinsics.x("mCallback");
            r5 = null;
        L5:
            r4.append(r5.getLocation());
            r4.append(" onRoomActivityUpdate list size %d, item %s");
            m.l("FTVoiceRoom RightBannerActivityPresenter", r4.toString(), new Object[]{Integer.valueOf(r.t(r6)), r3});
            RightBannerActPresenter r8 = this.a;
            boolean r9 = this.b;
            if (r3 == null) goto L8;
            r7 = (RoomActivityActionList) r3.d;
        L8:
            RightBannerActPresenter.ef(r8, r9, r7);
        }

        @Override // com.yy.hiyo.wallet.base.e.a
        public void k3(@Nullable List<com.yy.hiyo.wallet.base.action.b<ActivityActionList>> r7) {
            com.yy.hiyo.wallet.base.d.a(this, r7);
            String r0 = this.a.getRoomId();
            com.yy.hiyo.wallet.base.action.c r1 = RightBannerActPresenter.cf(this.a);
            c0 r2 = ServiceManagerProxy.d();
            Intrinsics.e(r2);
            com.yy.hiyo.wallet.base.e r3 = (com.yy.hiyo.wallet.base.e) r2.U(com.yy.hiyo.wallet.base.e.class);
            s r4 = RightBannerActPresenter.af(this.a);
            RoomActivityActionList r5 = null;
            if (r4 != null) goto L5;
            Intrinsics.x("mCallback");
            r4 = null;
        L5:
            com.yy.hiyo.wallet.base.action.b r6 = r3.Uk(r7, r0, r1, r4.getLocation());
            StringBuilder r8 = new StringBuilder();
            r8.append("location: ");
            s r9 = RightBannerActPresenter.af(this.a);
            if (r9 != null) goto L8;
            Intrinsics.x("mCallback");
            r9 = null;
        L8:
            r8.append(r9.getLocation());
            r8.append(" onActivityBannerUpdate list size %d, item %s");
            m.l("FTVoiceRoom RightBannerActivityPresenter", r8.toString(), new Object[]{Integer.valueOf(r.t(r7)), r6});
            if (r6 == null) goto L13;
            ActivityActionList r10 = (ActivityActionList) r6.d;
            if (r10 == null) goto L13;
            r5 = RoomActivityActionList.from(r10);
        L13:
            RightBannerActPresenter.ef(this.a, this.b, r5);
        }

        @Override // com.yy.hiyo.wallet.base.e.a
        public /* synthetic */ void x4(List r1) {
            com.yy.hiyo.wallet.base.d.d(this, r1);
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ RightBannerActPresenter a;
        final /* synthetic */ RoomActivityActionList b;

        public e(RightBannerActPresenter r1, RoomActivityActionList r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RightBannerActPresenter.df(this.a, this.b);
        }
    }

    static {
        p = new a(null);
    }

    public RightBannerActPresenter() {
        this.g = new ArrayList();
        this.m = new b(this);
        this.n = new c(this);
        this.o = new com.yy.hiyo.tools.revenue.actbanner.a(this);
    }

    public static /* synthetic */ void Xe(RightBannerActPresenter r0, RoomActivityActionList r1) {
        pf(r0, r1);
    }

    public static /* synthetic */ void Ye(RightBannerActPresenter r0) {
        lf(r0);
    }

    public static final /* synthetic */ List Ze(RightBannerActPresenter r0, List r1) {
        return r0.ff(r1);
    }

    public static final /* synthetic */ s af(RightBannerActPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ t bf(RightBannerActPresenter r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.base.action.c cf(RightBannerActPresenter r0) {
        return r0.m3();
    }

    public static final /* synthetic */ void df(RightBannerActPresenter r0, RoomActivityActionList r1) {
        r0.kf(r1);
    }

    public static final /* synthetic */ void ef(RightBannerActPresenter r0, boolean r1, RoomActivityActionList r2) {
        r0.nf(r1, r2);
    }

    private final List<com.yy.hiyo.wallet.base.bean.c> ff(List<? extends RoomActivityAction> r10) {
        ArrayList r0 = new ArrayList();
        if (r10 == null) goto L18;
        Iterator<? extends RoomActivityAction> r11 = r10.iterator();
    L6:
        if (r11.hasNext() == false) goto L18;
        RoomActivityAction r1 = r11.next();
        if (TextUtils.isEmpty(r1.tabIcon) == true) goto L12;
        String r2 = r1.tabIcon;
    L10:
        String r8 = r2;
        int r4 = r1.originType;
        String r5 = r1.linkUrl;
        Intrinsics.checkNotNullExpressionValue(r5, "activityAction.linkUrl");
        ActivityAction.LinkShowType r6 = r1.linkType;
        Intrinsics.checkNotNullExpressionValue(r6, "activityAction.linkType");
        Boolean r3 = r1.disableTab;
        Intrinsics.checkNotNullExpressionValue(r3, "activityAction.disableTab");
        r0.add(new com.yy.hiyo.channel.cbase.tools.actweb.data.a(r4, r5, r6, r3.booleanValue(), r8));
        goto L6
    L12:
        if (r1.pictureType == ActivityAction.PictureType.IMAGE) goto L14;
    L16:
        r2 = r1.lowEndUrl;
        goto L10
    L14:
        if (TextUtils.isEmpty(r1.iconUrl) == true) goto L16;
        r2 = r1.iconUrl;
    L18:
        return r0;
    }

    private final com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a<?> gf() {
        if (this.d != null) goto L5;
        this.d = new com.yy.hiyo.channel.component.act.rightbanner.viewmanager.c(this);
    L5:
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a<?> r0 = this.d;
        Intrinsics.e(r0);
        return r0;
    }

    private final com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a<?> hf() {
        if (this.f != null) goto L5;
        this.f = new com.yy.hiyo.channel.component.act.rightbanner.viewmanager.d(this);
    L5:
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a<?> r0 = this.f;
        Intrinsics.e(r0);
        return r0;
    }

    private final void jf(RoomActivityActionList r6) {
        if (r6 == null) goto L4;
        CopyOnWriteArrayList<RoomActivityAction> r0 = r6.list;
    L5:
        if (r0 != null) goto L7;
        return;
    L7:
        int r1 = 0;
        int r2 = r6.list.size();
    L8:
        if (r1 >= r2) goto L19;
        RoomActivityAction r3 = r6.list.get(r1);
        if (r3.pictureType != ActivityAction.PictureType.H5) goto L18;
        if (p1.G(r3.lowEndUrl) == false) goto L18;
        if (g.a() > 1) goto L16;
    L17:
        r3.iconUrl = r3.lowEndUrl;
        r3.pictureType = ActivityAction.PictureType.IMAGE;
        goto L18
    L16:
        if (f3.b.a() == true) goto L17;
    L18:
        r1 = r1 + 1;
        goto L8
    L19:
        return;
    L4:
        r0 = null;
        goto L5
    }

    private final void kf(RoomActivityActionList r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("location: ");
        s r1 = this.i;
        if (r1 != null) goto L5;
        Intrinsics.x("mCallback");
        r1 = null;
    L5:
        r0.append(r1.getLocation());
        r0.append(" onRoomActionUpdate ");
        r0.append(r4);
        m.l("FTVoiceRoom RightBannerActivityPresenter", r0.toString(), new Object[0]);
        if (r4 == null) goto L8;
        com.yy.hiyo.channel.component.act.a r2 = com.yy.hiyo.channel.component.act.a.a;
        CopyOnWriteArrayList<RoomActivityAction> r3 = r4.list;
        Intrinsics.checkNotNullExpressionValue(r3, "data.list");
        r2.a(r3);
    L8:
        final RoomActivityActionList r5 = com.yy.hiyo.channel.component.act.a.a.b(r4);
        jf(r5);
        k.w(this, new RightBannerActPresenter$onRoomActionUpdate$1(this, r5));
    }

    private static final void lf(RightBannerActPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        StringBuilder r0 = new StringBuilder();
        r0.append("location: ");
        s r1 = r3.i;
        if (r1 != null) goto L5;
        Intrinsics.x("mCallback");
        r1 = null;
    L5:
        r0.append(r1.getLocation());
        r0.append(" refreshTask");
        m.l("FTVoiceRoom RightBannerActivityPresenter", r0.toString(), new Object[0]);
        r3.mf();
    }

    private final com.yy.hiyo.wallet.base.action.c m3() {
        s r0 = this.i;
        if (r0 != null) goto L6;
        Intrinsics.x("mCallback");
        r0 = null;
    L6:
        return r0.m3();
    }

    private final void mf() {
        com.yy.hiyo.channel.cbase.tools.actweb.b.a.a(this, false, false, 2, null);
    }

    private final void nf(boolean r4, final RoomActivityActionList r5) {
        if (r4 == false) goto L5;
        u.r(new com.yy.hiyo.tools.revenue.actbanner.b(this, r5), 100);
    L8:
        u.Z(this.o);
        if (r5 == null) goto L19;
        int r6 = r5.getMiniRefreshMin();
        StringBuilder r7 = new StringBuilder();
        r7.append("location: ");
        s r0 = this.i;
        if (r0 != null) goto L13;
        Intrinsics.x("mCallback");
        r0 = null;
    L13:
        r7.append(r0.getLocation());
        r7.append(" getMiniRefreshMin=%d");
        m.l("FTVoiceRoom RightBannerActivityPresenter", r7.toString(), new Object[]{Integer.valueOf(r6)});
        if (r6 > 0) goto L16;
        return;
    L16:
        if (r6 >= Integer.MAX_VALUE) goto L21;
        u.X(this.o, (r6 * 60) * 1000);
        return;
    L21:
        return;
    L19:
        return;
    L5:
        if (u.O() == false) goto L7;
        u.S(new e(this, r5));
        goto L8
    L7:
        df(this, r5);
        goto L8
    }

    private static final void pf(RightBannerActPresenter r1, RoomActivityActionList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.kf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.b
    public void C2(@NotNull com.yy.base.callback.a<int[]> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g.add(r2);
        int[] r0 = this.h;
        if (r0 == null) goto L6;
        r2.onResponse(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    @Nullable
    public LiveData<RoomActivityActionList> Id() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a.InterfaceC1242a
    public void J1(@Nullable ActivityAction r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("location: ");
        s r1 = this.i;
        if (r1 != null) goto L5;
        Intrinsics.x("mCallback");
        r1 = null;
    L5:
        r0.append(r1.getLocation());
        r0.append(" onActivityActionClick %s");
        m.l("FTVoiceRoom RightBannerActivityPresenter", r0.toString(), new Object[]{r5});
        if (r5 != null) goto L8;
        return;
    L8:
        com.yy.hiyo.channel.cbase.tools.actweb.a r2 = (com.yy.hiyo.channel.cbase.tools.actweb.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.tools.actweb.a.class);
        if (r2 != null) goto L11;
    L13:
        com.yy.hiyo.wallet.base.action.a.a().b(r5);
    L14:
        com.yy.hiyo.channel.cbase.utils.preference.a.b().edit().putLong("room_activity_click_at" + r5.id, System.currentTimeMillis()).apply();
        RoomTrack.INSTANCE.roomRightBottomActClick(getRoomId(), r5.id, r5.linkUrl);
        return;
    L11:
        if (r2.DF(r5.originType + "") == false) goto L13;
        com.yy.hiyo.channel.cbase.tools.actweb.data.b r3 = new com.yy.hiyo.channel.cbase.tools.actweb.data.b();
        r3.c(String.valueOf(r5.originType));
        String r4 = r5.linkUrl;
        Intrinsics.checkNotNullExpressionValue(r4, "action.linkUrl");
        r3.d(r4);
        v.r().e(com.yy.hiyo.channel.cbase.d.y, r3);
        goto L14
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.b
    public void K0() {
        if (this.j != null) goto L6;
        ActivityContainer r0 = new ActivityContainer(getMvpContext().getContext());
        this.j = r0;
        Intrinsics.e(r0);
        r0.setPresenter(this);
    L6:
        if (this.k == null) goto L11;
        ActivityContainer r1 = this.j;
        Intrinsics.e(r1);
        if (r1.getParent() != null) goto L12;
        FrameLayout r2 = this.k;
        Intrinsics.e(r2);
        r2.addView(this.j);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    @Nullable
    public LiveData<Boolean> Lc() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.b
    @Nullable
    public FrameLayout Ta() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    public void U7(@Nullable int[] r3) {
        this.h = r3;
        Iterator<com.yy.base.callback.a<int[]>> r4 = this.g.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().onResponse(this.h);
        goto L4
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    public void Ub(@Nullable ActivityAction r1) {
        J1(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.b
    public void f() {
        FrameLayout r0 = this.k;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        r0.removeAllViews();
        ActivityContainer r1 = this.j;
        if (r1 == null) goto L9;
        Intrinsics.e(r1);
        r1.onDestroy();
        this.j = null;
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    @NotNull
    public String getRoomId() {
        s r0 = this.i;
        if (r0 != null) goto L5;
        Intrinsics.x("mCallback");
        r0 = null;
    L5:
        String r1 = r0.getRoomId();
        if (r1 != null) goto L9;
        return "";
    L9:
        return r1;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.b
    public void h3(@NotNull com.yy.base.callback.a<int[]> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g.add(r2);
    }

    @NotNull
    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b m804if() {
        if (this.l != null) goto L9;
        s r1 = null;
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r0 = new com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b(null);
        s r2 = this.i;
        if (r2 != null) goto L7;
        Intrinsics.x("mCallback");
    L8:
        r0.f(r1.C8());
        r0.g(this.m);
        this.l = r0;
        goto L9
    L7:
        r1 = r2;
    L9:
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r3 = this.l;
        Intrinsics.e(r3);
        return r3;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        StringBuilder r1 = new StringBuilder();
        r1.append("location: ");
        s r2 = this.i;
        if (r2 != null) goto L5;
        Intrinsics.x("mCallback");
        r2 = null;
    L5:
        r1.append(r2.getLocation());
        r1.append(" onDestroy");
        m.b("FTVoiceRoom RightBannerActivityPresenter", r1.toString(), new Object[0]);
        f();
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r3 = this.l;
        if (r3 == null) goto L8;
        r3.b();
    L8:
        this.l = null;
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a<?> r4 = this.d;
        if (r4 == null) goto L11;
        Intrinsics.e(r4);
        r4.b();
        this.d = null;
    L11:
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a<?> r5 = this.f;
        if (r5 == null) goto L14;
        Intrinsics.e(r5);
        r5.b();
        this.f = null;
    L14:
        c0 r6 = ServiceManagerProxy.d();
        Intrinsics.e(r6);
        ((com.yy.hiyo.wallet.base.e) r6.U(com.yy.hiyo.wallet.base.e.class)).S7(this.c);
        u.Z(this.o);
        c0 r7 = ServiceManagerProxy.d();
        Intrinsics.e(r7);
        ((com.yy.hiyo.wallet.base.e) r7.U(com.yy.hiyo.wallet.base.e.class)).SA(null);
        ActivityContainer r0 = this.j;
        if (r0 == null) goto L22;
        Intrinsics.e(r0);
        r0.onDestroy();
        FrameLayout r8 = this.k;
        if (r8 == null) goto L23;
        Intrinsics.e(r8);
        if (r8.getChildCount() <= 0) goto L24;
        FrameLayout r9 = this.k;
        Intrinsics.e(r9);
        r9.removeAllViews();
        return;
    L24:
        return;
    L23:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.b
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        StringBuilder r0 = new StringBuilder();
        r0.append("location: ");
        s r1 = this.i;
        if (r1 != null) goto L5;
        Intrinsics.x("mCallback");
        r1 = null;
    L5:
        r0.append(r1.getLocation());
        r0.append(" onPause %s");
        m.b("FTVoiceRoom RightBannerActivityPresenter", r0.toString(), new Object[]{this});
        ActivityContainer r2 = this.j;
        if (r2 == null) goto L9;
        r2.onPause();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.b
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        StringBuilder r0 = new StringBuilder();
        r0.append("location: ");
        s r1 = this.i;
        if (r1 != null) goto L5;
        Intrinsics.x("mCallback");
        r1 = null;
    L5:
        r0.append(r1.getLocation());
        r0.append(" onResume %s");
        m.b("FTVoiceRoom RightBannerActivityPresenter", r0.toString(), new Object[]{this});
        ActivityContainer r2 = this.j;
        if (r2 == null) goto L9;
        r2.onResume();
        return;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    public /* synthetic */ void p2(int r1, RoomActivityAction r2) {
        com.yy.hiyo.channel.component.act.rightbanner.a.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.b
    public void r6(boolean r8, boolean r9) {
        com.yy.hiyo.wallet.base.action.c r3 = m3();
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        com.yy.hiyo.wallet.base.e r2 = (com.yy.hiyo.wallet.base.e) r1.U(com.yy.hiyo.wallet.base.e.class);
        String r4 = getRoomId();
        s r5 = this.i;
        if (r5 != null) goto L5;
        Intrinsics.x("mCallback");
        r5 = null;
    L5:
        r2.v4(r4, r3, r5.getLocation(), null, r9);
        c0 r10 = ServiceManagerProxy.d();
        Intrinsics.e(r10);
        ((com.yy.hiyo.wallet.base.e) r10.U(com.yy.hiyo.wallet.base.e.class)).SA(this.n);
        if (this.c != null) goto L9;
        this.c = new d(this, r8);
        c0 r11 = ServiceManagerProxy.d();
        Intrinsics.e(r11);
        ((com.yy.hiyo.wallet.base.e) r11.U(com.yy.hiyo.wallet.base.e.class)).o9(this.c);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.b
    public void sa(boolean r2) {
        t<Boolean> r0 = this.b;
        if (r0 == null) goto L7;
        r0.q(Boolean.valueOf(!r2));
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.b
    public void se() {
        FrameLayout r0 = this.k;
        if (r0 == null) goto L5;
        r0.removeAllViews();
    L5:
        FrameLayout r1 = this.k;
        if (r1 == null) goto L9;
        k.E(r1);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.b
    public void setVisible(boolean r2) {
        ActivityContainer r0 = this.j;
        if (r0 == null) goto L6;
        r0.setVisible(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        if ((r3 instanceof YYPlaceHolderView) == false) goto L9;
        if (this.k != null) goto L7;
        this.k = new YYFrameLayout(getMvpContext().getContext());
    L7:
        FrameLayout r0 = this.k;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r3).c(r0);
    L16:
        if (this.j == null) goto L19;
        FrameLayout r4 = this.k;
        Intrinsics.e(r4);
        r4.addView(this.j);
        return;
    L19:
        return;
    L9:
        if (this.k != null) goto L16;
        if ((r3 instanceof YYFrameLayout) == false) goto L16;
        FrameLayout r5 = (FrameLayout) r3;
        this.k = r5;
        Intrinsics.e(r5);
        if (r5.getChildCount() <= 0) goto L16;
        FrameLayout r6 = this.k;
        Intrinsics.e(r6);
        r6.removeAllViews();
        goto L16
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.b
    public void u5(@NotNull s r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.i = r4;
        this.a = new com.yy.hiyo.channel.component.seat.d();
        this.b = new com.yy.hiyo.channel.component.seat.d();
        com.yy.hiyo.channel.cbase.tools.actweb.b.a.a(this, true, false, 2, null);
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    public boolean ve() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    @Nullable
    public com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a<?> x9(@NotNull ActivityAction.PictureType r2) {
        Intrinsics.checkNotNullParameter(r2, "pictureType");
        if (r2 != ActivityAction.PictureType.IMAGE) goto L7;
        return gf();
    L7:
        if (r2 != ActivityAction.PictureType.SVGA) goto L11;
        return hf();
    L11:
        if (r2 == ActivityAction.PictureType.H5) goto L13;
        return null;
    L13:
        return m804if();
    }
}
