package com.yy.hiyo.bbs.bussiness.post.channelpost.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.v;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.post.channelpost.ChannelPostVM;
import com.yy.hiyo.bbs.bussiness.tag.bean.u;
import com.yy.hiyo.bbs.databinding.m0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelTag;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.service.y;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChannelPostListPage extends com.yy.architecture.a implements com.yy.hiyo.bbs.base.m, com.yy.hiyo.bbs.base.callback.q {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final ChannelDetailInfo b;
    private final int c;

    @Nullable
    private final Boolean d;

    @NotNull
    private final m0 f;

    @Nullable
    private com.yy.hiyo.bbs.base.l g;
    private ChannelPostVM h;

    @Nullable
    private Boolean i;

    static final class a implements Runnable {
        final /* synthetic */ ChannelPostListPage a;
        final /* synthetic */ u<BasePostInfo> b;

        a(ChannelPostListPage r1, u<BasePostInfo> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.bbs.base.l r0 = ChannelPostListPage.qc(this.a);
            if (r0 == null) goto L10;
            List<BasePostInfo> r1 = this.b.a();
            if (com.yy.hiyo.bbs.bussiness.family.d.c == false) goto L7;
            boolean r2 = false;
        L8:
            r0.G(r1, r2);
            return;
        L7:
            r2 = this.b.b().e();
            goto L8
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        b() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("ChannelPostController", "reportChannelPostListRead error, code=" + r2 + ", msg=" + r3, new Object[0]);
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.l("ChannelPostController", "reportChannelPostListRead success", new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ u a;
        final /* synthetic */ ChannelPostListPage b;

        public c(u r1, ChannelPostListPage r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.a().isEmpty() == false) goto L8;
            com.yy.hiyo.bbs.base.l r0 = ChannelPostListPage.qc(this.b);
            if (r0 == null) goto L18;
            r0.K();
            return;
        L18:
            return;
        L8:
            if (Intrinsics.c(ChannelPostListPage.pc(this.b), Boolean.TRUE) == false) goto L16;
            com.yy.hiyo.bbs.base.l r1 = ChannelPostListPage.qc(this.b);
            if (r1 == null) goto L20;
            List<? extends e0> r2 = this.a.a();
            if (com.yy.hiyo.bbs.bussiness.family.d.c == false) goto L14;
            boolean r3 = false;
        L15:
            r1.G(r2, r3);
            return;
        L14:
            r3 = this.a.b().e();
            goto L15
        L20:
            return;
        L16:
            com.yy.base.taskexecutor.u.X(new a(this.b, this.a), 200);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ ChannelPostListPage a;
        final /* synthetic */ u b;

        public d(ChannelPostListPage r1, u r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.bbs.base.l r0 = ChannelPostListPage.qc(this.a);
            if (r0 == null) goto L15;
            List<? extends e0> r1 = this.b.a();
            boolean r3 = true;
            if (com.yy.hiyo.bbs.bussiness.family.d.c == false) goto L8;
        L6:
            r3 = false;
        L13:
            r0.D(r1, r3);
            return;
        L8:
            if (this.b.b().e() == false) goto L6;
            if (this.b.a() == null) goto L6;
            if ((!this.b.a().isEmpty()) == false) goto L6;
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ ChannelPostListPage a;

        public e(ChannelPostListPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.bbs.base.l r0 = ChannelPostListPage.qc(this.a);
            if (r0 == null) goto L6;
            r0.showError();
            return;
        }
    }

    public static final class f implements y.d {
        final /* synthetic */ ChannelPostListPage a;

        f(ChannelPostListPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("ChannelPostListController", "onPostPublic error:%s", new Object[]{Integer.valueOf(r3)});
            v.r().d(com.yy.appbase.a.v, 6, -1, null);
            com.yy.hiyo.bbs.base.a.v(com.yy.hiyo.bbs.base.a.a, "4", null, 2, null);
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void b(@Nullable String r7, @Nullable ChannelInfo r8) {
            com.yy.base.logger.m.l("ChannelPostListController", "onPostPublic success", new Object[0]);
            if (r8 == null) goto L7;
            ChannelTag r9 = r8.tag;
            if (r9 == null) goto L7;
            ChannelTagItem r10 = r9.getFirstTag();
        L8:
            Message r3 = new Message();
            r3.what = com.yy.appbase.a.v;
            Bundle r4 = new Bundle();
            r3.arg1 = 6;
            r3.arg2 = -1;
            r4.putString(RemoteMessageConst.Notification.CHANNEL_ID, r7);
            r4.putInt("userRole", ChannelPostListPage.uc(this.a));
            r3.setData(r4);
            if (r10 != null) goto L11;
        L22:
            com.yy.base.logger.m.l("ChannelPostListController", "onPostPublic success channel null", new Object[0]);
            r3.obj = null;
        L23:
            v.r().v(r3);
            return;
        L11:
            if (com.yy.base.utils.r.e(r10.getName()) == true) goto L22;
            if (com.yy.base.utils.r.e(r10.getTagId()) == true) goto L22;
            TagBean.a r11 = TagBean.Companion.a();
            String r0 = r10.getName();
            String r1 = "";
            if (r0 != null) goto L17;
            r0 = "";
        L17:
            TagBean.a r12 = r11.o0(r0);
            String r13 = r10.getTagId();
            if (r13 == null) goto L21;
            r1 = r13;
        L21:
            r3.obj = r12.Y(r1).f(true).h();
        L7:
            r10 = null;
            goto L8
        }
    }

    public ChannelPostListPage(@NotNull com.yy.hiyo.mvp.base.h r4, @NotNull ChannelDetailInfo r5, int r6, @Nullable Boolean r7) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "channelInfo");
        super(r4.getContext());
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.d = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        m0 r10 = m0.c(r9, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…ListPageBinding::inflate)");
        this.f = r10;
        Boolean r11 = Boolean.FALSE;
        this.i = r11;
        com.yy.hiyo.bbs.base.service.g r12 = (com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class);
        YYPlaceHolderView r13 = r10.b;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.discoveryFollowPlaceHolder");
        com.yy.hiyo.bbs.base.l r14 = r12.hF(r13, 13, 6, false);
        this.g = r14;
        if (r14 == null) goto L11;
        r14.Q(this);
    L11:
        if (Intrinsics.c(this.d, r11) == true) goto L13;
    L19:
        com.yy.hiyo.bbs.base.l r15 = this.g;
        if (r15 == null) goto L22;
        com.yy.hiyo.bbs.base.l.a.a(r15, 4, null, 2, null);
    L22:
        ChannelPostInfo r16 = new ChannelPostInfo();
        ChannelInfo r17 = this.b.baseInfo;
        if (r17 == null) goto L26;
        String r18 = r17.getChannelId();
        if (r18 == null) goto L26;
    L27:
        r16.setMyChannelId(r18);
        r16.setMyChannelRole(Integer.valueOf(this.c));
        r16.setMyChannelPostOper(Integer.valueOf(this.b.baseInfo.postOperRole));
        com.yy.hiyo.bbs.base.l r19 = this.g;
        if (r19 == null) goto L30;
        r19.setChannelPostInfo(r16);
    L30:
        com.yy.hiyo.bbs.base.l r20 = this.g;
        if (r20 == null) goto L33;
        r20.showLoading();
    L33:
        wc();
        return;
    L26:
        r18 = "";
        goto L27
    L13:
        if (com.yy.hiyo.bbs.bussiness.family.d.c == true) goto L15;
    L16:
        View r21 = View.inflate(this.a.getContext(), R.layout.layout_channel_post_no_data_btn, null);
        r21.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.channelpost.ui.f(this));
        com.yy.hiyo.bbs.base.l r22 = this.g;
        if (r22 == null) goto L19;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r21, "btnView");
        r22.O(true, new NoDataView(r1, r21));
        goto L19
    L15:
        if (com.yy.hiyo.bbs.bussiness.family.d.f < 5) goto L19;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r23 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r23, "from(context)");
        r10 = m0.c(r23, this, true);
        goto L7
    }

    private static final void Ac(ChannelPostListPage r3, u r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L6;
        com.yy.base.taskexecutor.u.X(new d(r3, r4), 0);
        return;
    }

    private static final void Bc(ChannelPostListPage r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L6;
        com.yy.base.taskexecutor.u.X(new e(r2), 0);
        return;
    }

    private final void Cc() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        ChannelDetailInfo r1 = this.b;
        if (r1 == null) goto L7;
        ChannelInfo r2 = r1.baseInfo;
        if (r2 == null) goto L7;
        String r3 = r2.getChannelId();
    L8:
        r0.tm(r3).x().qa(new f(this));
        return;
    L7:
        r3 = null;
        goto L8
    }

    private static final RecyclerView Ec(ViewGroup r4) {
        if ((r4 instanceof RecyclerView) == true) goto L5;
        int r0 = 0;
        int r1 = r4.getChildCount();
    L7:
        if (r0 >= r1) goto L14;
        View r2 = r4.getChildAt(r0);
        Intrinsics.checkNotNullExpressionValue(r2, "getChildAt(index)");
        if ((r2 instanceof ViewGroup) == false) goto L13;
        RecyclerView r3 = Ec((ViewGroup) r2);
        if (r3 == null) goto L13;
        return r3;
    L13:
        r0 = r0 + 1;
        goto L7
    L14:
        return null;
    L5:
        return (RecyclerView) r4;
    }

    public static /* synthetic */ void gc(ChannelPostListPage r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void hc(ChannelPostListPage r0, u r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void jc(ChannelPostListPage r0, Boolean r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void lc(ChannelPostListPage r0, u r1) {
        Ac(r0, r1);
    }

    private static final void mc(ChannelPostListPage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r3 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelInfo r0 = r1.b.baseInfo;
        if (r0 == null) goto L5;
        String r4 = r0.getChannelId();
    L6:
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        r3.n(r4);
        r1.Cc();
        return;
    L5:
        r4 = null;
        goto L6
    }

    public static final /* synthetic */ Boolean pc(ChannelPostListPage r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.l qc(ChannelPostListPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ int uc(ChannelPostListPage r0) {
        return r0.c;
    }

    private final void wc() {
        ChannelPostVM r0 = new ChannelPostVM();
        r0.k().j(this.a.G2(), new g(this));
        r0.j().j(this.a.G2(), new h(this));
        r0.i().j(this.a.G2(), new i(this));
        this.h = r0;
        ChannelInfo r1 = this.b.baseInfo;
        if (r1 == null) goto L5;
        String r2 = r1.getChannelId();
    L6:
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        if (com.yy.hiyo.bbs.bussiness.family.d.c == false) goto L11;
        long r3 = 10;
    L12:
        r0.f(r2, r3);
        return;
    L11:
        r3 = 8;
        goto L12
    L5:
        r2 = null;
        goto L6
    }

    private static final void xc(ChannelPostListPage r3, u r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L24;
        com.yy.base.taskexecutor.u.X(new c(r4, r3), 0);
        BasePostInfo r5 = (BasePostInfo) kotlin.collections.r.j0(r4.a());
        if (r5 == null) goto L25;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L26;
        com.yy.hiyo.bbs.base.service.g r1 = (com.yy.hiyo.bbs.base.service.g) r0.U(com.yy.hiyo.bbs.base.service.g.class);
        if (r1 == null) goto L27;
        ChannelInfo r6 = r3.b.baseInfo;
        if (r6 == null) goto L13;
        String r7 = r6.getChannelId();
    L14:
        String r2 = "";
        if (r7 != null) goto L17;
        r7 = "";
    L18:
        String r8 = r5.getPostId();
        if (r8 == null) goto L22;
        r2 = r8;
    L22:
        r1.lN(r7, r2, new b());
        return;
    L17:
        Intrinsics.checkNotNullExpressionValue(r7, "channelInfo.baseInfo?.channelId ?: \"\"");
        goto L18
    L13:
        r7 = null;
        goto L14
    L27:
        return;
    L26:
        return;
    L25:
        return;
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void C() {
        com.yy.hiyo.bbs.base.callback.q.a.b(this);
        com.yy.hiyo.bbs.base.l r0 = this.g;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        ChannelPostVM r1 = this.h;
        String r2 = null;
        if (r1 != null) goto L8;
        Intrinsics.x("channelPostVM");
        r1 = null;
    L8:
        ChannelInfo r3 = this.b.baseInfo;
        if (r3 == null) goto L11;
        r2 = r3.getChannelId();
    L11:
        if (r2 != null) goto L14;
        r2 = "";
    L14:
        if (com.yy.hiyo.bbs.bussiness.family.d.c == false) goto L16;
        long r4 = 10;
    L17:
        r1.f(r2, r4);
        return;
    L16:
        r4 = 8;
        goto L17
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void T() {
        com.yy.hiyo.bbs.base.callback.q.a.d(this);
        com.yy.hiyo.bbs.base.l r0 = this.g;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        ChannelPostVM r1 = this.h;
        String r2 = null;
        if (r1 != null) goto L8;
        Intrinsics.x("channelPostVM");
        r1 = null;
    L8:
        ChannelInfo r3 = this.b.baseInfo;
        if (r3 == null) goto L11;
        r2 = r3.getChannelId();
    L11:
        if (r2 != null) goto L14;
        r2 = "";
    L14:
        if (com.yy.hiyo.bbs.bussiness.family.d.c == false) goto L16;
        long r4 = 10;
    L17:
        r1.f(r2, r4);
        return;
    L16:
        r4 = 8;
        goto L17
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void disableRefresh() {
        com.yy.hiyo.bbs.base.m.a.a(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    @Nullable
    public a1 getCurrTopic() {
        return null;
    }

    @Override // com.yy.hiyo.bbs.base.m
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void h() {
        com.yy.hiyo.bbs.base.callback.q.a.a(this);
        ChannelPostVM r0 = this.h;
        if (r0 != null) goto L5;
        Intrinsics.x("channelPostVM");
        r0 = null;
    L5:
        com.yy.hiyo.bbs.base.l r1 = this.g;
        if (r1 == null) goto L10;
        List<e0> r2 = r1.C();
        if (r2 == null) goto L10;
        long r3 = r2.size();
    L11:
        r0.m(r3);
        return;
    L10:
        r3 = 0;
        goto L11
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void hide() {
        com.yy.hiyo.bbs.base.l r0 = this.g;
        if (r0 == null) goto L6;
        r0.A();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void i() {
        com.yy.hiyo.bbs.base.callback.q.a.c(this);
        ChannelPostVM r0 = this.h;
        String r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("channelPostVM");
        r0 = null;
    L5:
        ChannelInfo r2 = this.b.baseInfo;
        if (r2 == null) goto L8;
        r1 = r2.getChannelId();
    L8:
        if (r1 != null) goto L11;
        r1 = "";
    L11:
        if (com.yy.hiyo.bbs.bussiness.family.d.c == false) goto L13;
        long r3 = 10;
    L14:
        r0.f(r1, r3);
        return;
    L13:
        r3 = 8;
        goto L14
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void init() {
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r8) {
        BasePostInfo.b r0 = null;
        BasePostInfo r1 = null;
        if (r8 == null) goto L5;
        Integer r2 = Integer.valueOf(r8.a);
    L6:
        com.yy.hiyo.bbs.a1 r3 = com.yy.hiyo.bbs.a1.a;
        int r4 = r3.f();
        if (r2 != null) goto L10;
    L47:
        int r5 = r3.g();
        if (r2 != null) goto L51;
    L55:
        int r6 = r3.e();
        if (r2 != null) goto L59;
    L65:
        int r7 = r3.c();
        if (r2 != null) goto L69;
        return;
    L69:
        if (r2.intValue() != r7) goto L95;
        Object r9 = r8.b;
        if ((r9 instanceof String) == false) goto L96;
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.String");
        String r10 = (String) r9;
        com.yy.hiyo.bbs.base.l r11 = this.g;
        if (r11 == null) goto L75;
        BasePostInfo r12 = r11.z(r10);
    L76:
        if (r12 == null) goto L78;
        r0 = r12.getExtData();
    L78:
        if (r0 == null) goto L81;
        r0.h(false);
    L81:
        if (r12 == null) goto L97;
        com.yy.hiyo.bbs.base.l r13 = this.g;
        if (r13 == null) goto L98;
        r13.M(r12);
        return;
    L98:
        return;
    L97:
        return;
    L75:
        r12 = null;
        goto L76
    L96:
        return;
    L95:
        return;
    L59:
        if (r2.intValue() != r6) goto L65;
        Object r14 = r8.b;
        if ((r14 instanceof String) == false) goto L92;
        com.yy.hiyo.bbs.base.l r15 = this.g;
        if (r15 == null) goto L93;
        Intrinsics.f(r14, "null cannot be cast to non-null type kotlin.String");
        r15.L((String) r14);
        return;
    L93:
        return;
    L92:
        return;
    L51:
        if (r2.intValue() != r5) goto L55;
        if ((r8.b instanceof String) == false) goto L90;
        i();
        return;
    L90:
        return;
    L10:
        if (r2.intValue() != r4) goto L47;
        com.yy.hiyo.bbs.base.l r16 = this.g;
        if (r16 == null) goto L14;
        BasePostInfo r17 = r16.getItem(0);
    L16:
        if (r17 == null) goto L31;
        BasePostInfo.b r18 = r17.getExtData();
        if (r18 != null) goto L20;
    L22:
        boolean r19 = false;
    L23:
        if (r19 == false) goto L31;
        BasePostInfo.b r20 = r17.getExtData();
        if (r20 == null) goto L28;
        r20.i(false);
    L28:
        com.yy.hiyo.bbs.base.l r21 = this.g;
        if (r21 == null) goto L31;
        r21.M(r17);
        goto L31
    L20:
        if (r18.d() != true) goto L22;
        r19 = true;
    L31:
        Object r22 = r8.b;
        if ((r22 instanceof String) == false) goto L86;
        Intrinsics.f(r22, "null cannot be cast to non-null type kotlin.String");
        String r23 = (String) r22;
        com.yy.hiyo.bbs.base.l r24 = this.g;
        if (r24 == null) goto L36;
        r1 = r24.z(r23);
    L36:
        if (r1 == null) goto L87;
        BasePostInfo.b r25 = r1.getExtData();
        if (r25 == null) goto L41;
        r25.i(true);
    L41:
        com.yy.hiyo.bbs.base.l r26 = this.g;
        if (r26 == null) goto L44;
        r26.L(r23);
    L44:
        com.yy.hiyo.bbs.base.l r27 = this.g;
        if (r27 == null) goto L88;
        r27.E(0, r1);
        return;
    L88:
        return;
    L87:
        return;
    L86:
        return;
    L14:
        r17 = null;
        goto L16
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        z r0 = z.i();
        com.yy.hiyo.bbs.a1 r1 = com.yy.hiyo.bbs.a1.a;
        r0.p(r1.f(), this);
        z.i().p(r1.g(), this);
        z.i().p(r1.e(), this);
        z.i().p(r1.c(), this);
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z r0 = z.i();
        com.yy.hiyo.bbs.a1 r1 = com.yy.hiyo.bbs.a1.a;
        r0.t(r1.f(), this);
        z.i().t(r1.g(), this);
        z.i().t(r1.e(), this);
        z.i().t(r1.c(), this);
        com.yy.hiyo.bbs.base.l r2 = this.g;
        if (r2 == null) goto L5;
        r2.Q(null);
    L5:
        com.yy.hiyo.bbs.base.l r3 = this.g;
        if (r3 == null) goto L9;
        r3.R();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void refreshData() {
        com.yy.hiyo.bbs.base.m.a.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void scrollTopRefresh(@Nullable final kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r2, boolean r3) {
        RecyclerView r4 = Ec(this);
        if (r4 == null) goto L6;
        ViewExtensionsKt.n(r4, new AnonymousClass1(r2));
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void show() {
        if (Intrinsics.c(this.i, Boolean.FALSE) == false) goto L5;
        this.i = Boolean.TRUE;
    L5:
        com.yy.hiyo.bbs.base.l r0 = this.g;
        if (r0 == null) goto L8;
        r0.I();
    L8:
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a.s();
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void shown() {
    }
}
