package com.yy.hiyo.component.publicscreen.reply;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.util.i0;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.bottombar.InputDialog;
import com.yy.hiyo.channel.component.bottombar.c0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ReplyTextMsg;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ReplyDetailWindow extends LifecycleWindow2 implements com.yy.appbase.common.event.c {

    @NotNull
    public static final a t = null;

    @NotNull
    private final com.yy.hiyo.component.publicscreen.reply.a f;

    @NotNull
    private final com.yy.hiyo.component.publicscreen.reply.c g;

    @NotNull
    private final com.yy.hiyo.component.publicscreen.reply.b h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    @NotNull
    private final me.drakeet.multitype.f j;
    private YYImageView k;
    private ViewGroup l;
    private CircleImageView m;
    private YYTextView n;
    private YYTextView o;
    private SmartRefreshLayout p;
    private YYRecyclerView q;
    private CommonStatusLayout r;
    private View s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L18
        L31:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L19
        L43:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L20
        L33:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 4;     // Catch: NoSuchFieldError -> L21
        L35:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 5;     // Catch: NoSuchFieldError -> L22
        L11:
            a = r0;
            int[] r1 = new int[ReplyDetailData.Status.values().length];
            r1[ReplyDetailData.Status.ShowData.ordinal()] = 1;     // Catch: NoSuchFieldError -> L23
        L29:
            r1[ReplyDetailData.Status.Loading.ordinal()] = 2;     // Catch: NoSuchFieldError -> L24
        L37:
            r1[ReplyDetailData.Status.NoData.ordinal()] = 3;     // Catch: NoSuchFieldError -> L25
        L27:
            r1[ReplyDetailData.Status.Error.ordinal()] = 4;     // Catch: NoSuchFieldError -> L26
        L16:
            b = r1;
        }
    }

    public static final class c implements com.yy.appbase.common.event.b {
        final /* synthetic */ ReplyDetailWindow a;

        c(ReplyDetailWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.event.b
        public void ne(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
            Intrinsics.checkNotNullParameter(r1, "event");
            if ((r1 instanceof com.yy.hiyo.component.publicscreen.reply.event.a) == false) goto L6;
            ReplyDetailWindow.Jc(this.a, ((com.yy.hiyo.component.publicscreen.reply.event.a) r1).a());
            return;
        }
    }

    public static final class d extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ ReplyDetailWindow c;

        d(ReplyDetailWindow r2) {
            this.c = r2;
            this.a = w0.d(0.0f);
            this.b = w0.d(0.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = r4.getChildAdapterPosition(r3);
            if (r6 >= 0) goto L5;
        L7:
            boolean r7 = false;
        L8:
            if (r7 == true) goto L10;
            return;
        L10:
            if (e0.i() == false) goto L16;
            if (r6 != 0) goto L14;
        L17:
            int r8 = this.b;
            r2.set(r8, this.a, r8, 0);
            return;
        L14:
            if (r6 != r.o(ReplyDetailWindow.Ic(this.c).a().getDataList())) goto L17;
        L20:
            int r9 = this.b;
            int r10 = this.a;
            r2.set(r9, r10, r9, r10);
            return;
        L16:
            if (r6 == 0) goto L17;
            if (r6 != r.o(ReplyDetailWindow.Ic(this.c).a().getDataList())) goto L17;
        L5:
            if (r6 >= ReplyDetailWindow.Ic(this.c).a().getDataList().size()) goto L7;
            r7 = true;
            goto L8
        }
    }

    public static final class e implements c0 {

        @NotNull
        private final String a;

        @NotNull
        private final String b;
        final /* synthetic */ l c;
        final /* synthetic */ ReplyDetailWindow d;

        e(l r3, ReplyDetailWindow r4) {
            this.c = r3;
            this.d = r4;
            com.yy.hiyo.channel.base.service.j r5 = r3.T0();
            String r0 = null;
            if (r5 == null) goto L5;
            String r6 = r5.e();
        L6:
            String r1 = "";
            if (r6 != null) goto L9;
            r6 = "";
        L9:
            this.a = r6;
            com.yy.hiyo.channel.base.service.j r7 = r3.T0();
            if (r7 == null) goto L16;
            com.yy.hiyo.channel.base.service.plugin.a r8 = r7.R2();
            if (r8 == null) goto L16;
            ChannelPluginData r9 = r8.yf();
            if (r9 == null) goto L16;
            r0 = r9.getId();
        L16:
            if (r0 == null) goto L19;
            r1 = r0;
        L19:
            this.b = r1;
            return;
        L5:
            r6 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        @Nullable
        public FansBadgeBean A8() {
            return c0.a.c(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean F8() {
            return c0.a.l(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean I6() {
            return false;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean J7() {
            return c0.a.k(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public long K() {
            return c0.a.b(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public int La() {
            return 1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean Le() {
            return c0.a.j(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean Na() {
            return c0.a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean Oa() {
            return false;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public long Ob() {
            return 500;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean Sd() {
            return false;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean V7() {
            return true;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean Zb() {
            return c0.a.f(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean ac() {
            return false;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        @NotNull
        public List<FansBadgeBean> b5() {
            return c0.a.e(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean bc(@NotNull BigFaceTabInfoBean r1) {
            return c0.a.i(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void ca(@NotNull com.yy.hiyo.channel.component.bottombar.v2.bigface.b r1) {
            c0.a.m(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        @NotNull
        public String e() {
            return this.a;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void f1(boolean r1) {
            c0.a.o(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public int ge() {
            com.yy.hiyo.channel.base.service.j r0 = this.c.T0();
            if (r0 == null) goto L7;
            d1 r1 = r0.t3();
            if (r1 == null) goto L7;
            return r1.d4();
        L7:
            return -1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean jb() {
            return c0.a.r(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        @NotNull
        public LiveData<Pair<Boolean, List<BigFaceTabInfoBean>>> l2() {
            return c0.a.g(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void o8(int r1) {
            c0.a.n(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void oe(@Nullable String r17, boolean r18, @Nullable String r19, long r20, @Nullable BaseImMsg r22) {
            com.yy.hiyo.mvp.base.h r1 = this.d.getBridge().getMvpContext();
            if (r1 == null) goto L7;
            IPublicScreenModulePresenter r2 = (IPublicScreenModulePresenter) r1.getPresenter(IPublicScreenModulePresenter.class);
            if (r2 == null) goto L7;
            r2.yf(e(), r17, r19, r20, "", r22);
        L7:
            String r10 = e();
            com.yy.hiyo.channel.base.service.j r3 = this.c.T0();
            if (r3 == null) goto L12;
            d1 r4 = r3.t3();
            if (r4 == null) goto L12;
            int r11 = r4.d4();
        L13:
            ReplyTextMsg r5 = com.yy.hiyo.component.publicscreen.j.P(r22, r10, r11, r17, r19, r20);
            com.yy.base.event.kvo.list.a<Object> r6 = ReplyDetailWindow.Ic(this.d).a().getDataList();
            r6.add(r6.size() - 1, r5);
            return;
        L12:
            r11 = 0;
            goto L13
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void p7(@NotNull String r1) {
            c0.a.q(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean qd() {
            return c0.a.h(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public int re() {
            return 100;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public int s1() {
            return c0.a.d(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean u6() {
            return false;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void x2(@Nullable FansBadgeBean r1) {
            c0.a.s(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void y4(int r1, @NotNull String r2, @NotNull String r3, long r4) {
            c0.a.p(this, r1, r2, r3, r4);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        @NotNull
        public String z() {
            return this.b;
        }
    }

    static {
        t = new a(null);
    }

    public ReplyDetailWindow(@NotNull Context r4, @NotNull com.yy.hiyo.component.publicscreen.reply.a r5, @NotNull com.yy.hiyo.component.publicscreen.reply.c r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "bridge");
        Intrinsics.checkNotNullParameter(r6, "uiCallBack");
        super(r4, r6, "ReplyDetailWindow");
        this.f = r5;
        this.g = r6;
        com.yy.hiyo.component.publicscreen.reply.b r7 = (com.yy.hiyo.component.publicscreen.reply.b) ServiceManagerProxy.getService(com.yy.hiyo.component.publicscreen.reply.b.class);
        this.h = r7;
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.i = r8;
        this.j = new me.drakeet.multitype.f(r7.a().getDataList());
        LayoutInflater.from(r4).inflate(R.layout.layout_window_reply_detail, getBaseLayer(), true);
        Mc();
        initView();
        Nc();
        r8.d(r7.a());
    }

    public static /* synthetic */ void Ac(ReplyDetailWindow r0, int r1) {
        Uc(r0, r1);
    }

    public static /* synthetic */ void Bc(ReplyDetailWindow r0) {
        Vc(r0);
    }

    public static /* synthetic */ void Cc(ReplyDetailWindow r0, View r1) {
        Yc(r0, r1);
    }

    public static /* synthetic */ void Ec(ReplyDetailWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Tc(r0, r1);
    }

    public static /* synthetic */ void Fc(ReplyDetailWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Sc(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.component.publicscreen.reply.b Ic(ReplyDetailWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ void Jc(ReplyDetailWindow r0, BaseImMsg r1) {
        r0.ad(r1);
    }

    private final void Kc(long r2) {
        UserInfoKS r3 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "serviceOf<IUserInfoService>().getUserInfo(uid)");
        com.yy.base.event.kvo.a.a(r3, this, "onAvatarChange");
        com.yy.base.event.kvo.a.a(r3, this, "onNickChange");
    }

    private final void Mc() {
        View r0 = findViewById(R.id.iv_back);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.iv_back)");
        this.k = (YYImageView) r0;
        View r1 = findViewById(R.id.title_layout);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.title_layout)");
        this.l = (ViewGroup) r1;
        View r2 = findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.iv_avatar)");
        this.m = (CircleImageView) r2;
        View r3 = findViewById(R.id.tv_nick);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.tv_nick)");
        this.n = (YYTextView) r3;
        View r4 = findViewById(R.id.tv_age);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.tv_age)");
        this.o = (YYTextView) r4;
        View r5 = findViewById(R.id.ly_refresh);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.ly_refresh)");
        this.p = (SmartRefreshLayout) r5;
        View r6 = findViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.rv_list)");
        this.q = (YYRecyclerView) r6;
        View r7 = findViewById(R.id.status_layout);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.status_layout)");
        this.r = (CommonStatusLayout) r7;
        View r8 = findViewById(R.id.input_click_view);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.input_click_view)");
        this.s = r8;
    }

    private final void Nc() {
        this.j.w(ReplyTextMsg.class, com.yy.hiyo.component.publicscreen.reply.vh.d.j.a(this));
        this.j.w(PureTextMsg.class, com.yy.hiyo.component.publicscreen.reply.vh.e.g.a(this));
        this.j.w(ImageMsg.class, com.yy.hiyo.component.publicscreen.reply.vh.b.h.a(this));
        this.j.w(com.yy.hiyo.component.publicscreen.reply.bean.a.class, com.yy.hiyo.component.publicscreen.reply.vh.a.f.a(this));
        this.j.w(com.yy.hiyo.component.publicscreen.reply.bean.b.class, com.yy.hiyo.component.publicscreen.reply.vh.f.d.a(this));
        YYRecyclerView r0 = this.q;
        YYRecyclerView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("recyclerView");
        r0 = null;
    L5:
        r0.setAdapter(this.j);
        YYRecyclerView r2 = this.q;
        if (r2 != null) goto L8;
        Intrinsics.x("recyclerView");
        r2 = null;
    L8:
        r2.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        YYRecyclerView r3 = this.q;
        if (r3 != null) goto L11;
        Intrinsics.x("recyclerView");
    L12:
        r1.addItemDecoration(new d(this));
        return;
    L11:
        r1 = r3;
        goto L12
    }

    private static final void Oc(ReplyDetailWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g.onBack();
    }

    private static final void Sc(ReplyDetailWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.i();
    }

    private static final void Tc(ReplyDetailWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h();
    }

    private static final void Uc(ReplyDetailWindow r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i();
    }

    private static final void Vc(ReplyDetailWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i();
    }

    private static final void Yc(ReplyDetailWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        BaseImMsg r2 = r0.h.a().getRootMsg();
        if (r2 == null) goto L6;
        r0.ad(r2);
        return;
    }

    private final void ad(BaseImMsg r15) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        InputDialog r0 = new InputDialog(r1);
        r0.L1(new e((l) ServiceManagerProxy.getService(l.class), this));
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r15.getFrom());
        Intrinsics.checkNotNullExpressionValue(r2, "serviceOf<IUserInfoServi…etUserInfo(quoteMsg.from)");
        InputDialog.U1(r0, false, '@' + r2.nick + ' ', true, r2.nick, r15.getFrom(), null, false, 0, r15, 224, null);
    }

    private final void h() {
        m.l("ReplyDetailWindow", "onLoadMore", new Object[0]);
        this.h.F1();
    }

    private final void i() {
        m.l("ReplyDetailWindow", "onRefresh", new Object[0]);
        this.h.B();
    }

    private final void initView() {
        YYImageView r0 = this.k;
        View r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("ivBack");
        r0 = null;
    L5:
        r0.setOnClickListener(new com.yy.hiyo.component.publicscreen.reply.e(this));
        SmartRefreshLayout r2 = this.p;
        if (r2 != null) goto L8;
        Intrinsics.x("refreshLayout");
        r2 = null;
    L8:
        r2.T(new f(this));
        SmartRefreshLayout r3 = this.p;
        if (r3 != null) goto L11;
        Intrinsics.x("refreshLayout");
        r3 = null;
    L11:
        r3.R(new g(this));
        CommonStatusLayout r4 = this.r;
        if (r4 != null) goto L14;
        Intrinsics.x("statusLayout");
        r4 = null;
    L14:
        r4.setRequestCallback(new h(this));
        CommonStatusLayout r5 = this.r;
        if (r5 != null) goto L17;
        Intrinsics.x("statusLayout");
        r5 = null;
    L17:
        r5.setNoDataCallback(new i(this));
        View r6 = this.s;
        if (r6 != null) goto L20;
        Intrinsics.x("inputClickView");
    L21:
        r1.setOnClickListener(new j(this));
        return;
    L20:
        r1 = r6;
        goto L21
    }

    private final void showContent() {
        SmartRefreshLayout r0 = this.p;
        SmartRefreshLayout r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("refreshLayout");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.Y(r0);
        CommonStatusLayout r1 = this.r;
        if (r1 != null) goto L8;
        Intrinsics.x("statusLayout");
        r1 = null;
    L8:
        r1.hideAllStatus();
        SmartRefreshLayout r3 = this.p;
        if (r3 != null) goto L11;
        Intrinsics.x("refreshLayout");
    L12:
        r2.w();
        return;
    L11:
        r2 = r3;
        goto L12
    }

    private final void showError() {
        SmartRefreshLayout r0 = this.p;
        SmartRefreshLayout r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("refreshLayout");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.E(r0);
        CommonStatusLayout r1 = this.r;
        if (r1 != null) goto L8;
        Intrinsics.x("statusLayout");
        r1 = null;
    L8:
        r1.showError();
        SmartRefreshLayout r3 = this.p;
        if (r3 != null) goto L11;
        Intrinsics.x("refreshLayout");
    L12:
        r2.w();
        return;
    L11:
        r2 = r3;
        goto L12
    }

    private final void showLoading() {
        SmartRefreshLayout r0 = this.p;
        CommonStatusLayout r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("refreshLayout");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.E(r0);
        CommonStatusLayout r2 = this.r;
        if (r2 != null) goto L8;
        Intrinsics.x("statusLayout");
    L9:
        r1.showLoading();
        return;
    L8:
        r1 = r2;
        goto L9
    }

    private final void showNoData() {
        SmartRefreshLayout r0 = this.p;
        SmartRefreshLayout r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("refreshLayout");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.E(r0);
        CommonStatusLayout r1 = this.r;
        if (r1 != null) goto L8;
        Intrinsics.x("statusLayout");
        r1 = null;
    L8:
        r1.showNoData();
        SmartRefreshLayout r3 = this.p;
        if (r3 != null) goto L11;
        Intrinsics.x("refreshLayout");
    L12:
        r2.w();
        return;
    L11:
        r2 = r3;
        goto L12
    }

    public static /* synthetic */ void xc(ReplyDetailWindow r0, View r1) {
        Oc(r0, r1);
    }

    @NotNull
    public final com.yy.hiyo.component.publicscreen.reply.a getBridge() {
        return this.f;
    }

    @Override // com.yy.appbase.common.event.c
    @NotNull
    public com.yy.appbase.common.event.b getEventHandler() {
        return new c(this);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        ViewGroup r0 = this.l;
        if (r0 != null) goto L6;
        Intrinsics.x("titleLayout");
        return null;
    L6:
        return r0;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public final void onAvatarChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Object r4 = r3.n("");
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(\"\")");
        String r5 = (String) r4;
        CircleImageView r0 = this.m;
        if (r0 != null) goto L5;
        Intrinsics.x("ivAvatar");
        r0 = null;
    L5:
        com.yy.base.imageloader.g.R(r0, r5 + x1.s(75), R.drawable.icon_avatar_default_male);
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onCreate() {
        super.onCreate();
        this.h.a().init(this.f.a());
        this.h.B();
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onDestroy() {
        super.onDestroy();
        this.i.a();
        this.h.a().reset();
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
    public final void onNickChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        YYTextView r0 = this.n;
        YYTextView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("tvNick");
        r0 = null;
    L5:
        r0.setText((CharSequence) r6.n(""));
        UserInfoKS r7 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(this.h.a().getRootMsgUid());
        Intrinsics.checkNotNullExpressionValue(r7, "serviceOf<IUserInfoServi…ervice.data().rootMsgUid)");
        if (r7.sex != ESexType.ESTFemale.getValue()) goto L8;
        Drawable r2 = getResources().getDrawable(R.drawable.icon_girl);
        String r3 = "{\n            resources.…able.icon_girl)\n        }";
    L9:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
        r2.setBounds(0, 0, r2.getMinimumWidth(), r2.getMinimumHeight());
        YYTextView r4 = this.o;
        if (r4 != null) goto L12;
        Intrinsics.x("tvAge");
        r4 = null;
    L12:
        r4.setCompoundDrawablesRelative(r2, null, null, null);
        YYTextView r5 = this.o;
        if (r5 != null) goto L15;
        Intrinsics.x("tvAge");
    L16:
        r1.setText(com.yy.base.utils.m.e(r7.birthday) + ' ' + i0.a.a(r7.birthday));
        return;
    L15:
        r1 = r5;
        goto L16
    L8:
        r2 = getResources().getDrawable(R.drawable.icon_boy);
        r3 = "{\n            resources.…wable.icon_boy)\n        }";
        goto L9
    }

    @KvoMethodAnnotation(name = "kvo_has_more", sourceClass = ReplyDetailData.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L9;
        boolean r4 = r3.booleanValue();
        SmartRefreshLayout r0 = this.p;
        if (r0 != null) goto L7;
        Intrinsics.x("refreshLayout");
        r0 = null;
    L7:
        r0.K(r4);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_loading_more", sourceClass = ReplyDetailData.class)
    public final void updateLoadMore(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L11;
        r3.booleanValue();
        if (r3.booleanValue() == true) goto L12;
        SmartRefreshLayout r4 = this.p;
        if (r4 != null) goto L9;
        Intrinsics.x("refreshLayout");
        r4 = null;
    L9:
        r4.r();
        return;
    L12:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_data_list", sourceClass = ReplyDetailData.class)
    public final void updatePageData(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        if (r3.i() == false) goto L6;
        return;
    L6:
        if (((com.yy.base.event.kvo.list.a) r3.o()) == null) goto L24;
        KvoListHelper.a r0 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = b.a[r4.ordinal()];
        if (r5 != 1) goto L10;
        this.j.notifyItemRangeInserted(r0.a, r0.b);
        return;
    L10:
        if (r5 != 2) goto L12;
        this.j.notifyItemRangeChanged(r0.a, r0.b);
        return;
    L12:
        if (r5 != 3) goto L14;
        this.j.notifyItemRangeRemoved(r0.a, r0.b);
        return;
    L14:
        if (r5 != 4) goto L16;
        this.j.notifyDataSetChanged();
        return;
    L16:
        if (r5 != 5) goto L29;
        me.drakeet.multitype.f r6 = this.j;
        int r1 = r0.a;
        r6.notifyItemMoved(r1, r0.b + r1);
        return;
    L29:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_root_msg_uid", sourceClass = ReplyDetailData.class)
    public final void updateRootUid(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "kvoEvent");
        Object r6 = r5.n(0L);
        Intrinsics.checkNotNullExpressionValue(r6, "kvoEvent.caseNewValue(0L)");
        long r2 = ((Number) r6).longValue();
        if (r2 <= 0) goto L6;
        Kc(r2);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_page_status", sourceClass = ReplyDetailData.class)
    public final void updateStatus(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        ReplyDetailData.Status r3 = (ReplyDetailData.Status) r2.o();
        if (r3 == null) goto L18;
        int r4 = b.b[r3.ordinal()];
        if (r4 != 1) goto L7;
        showContent();
        return;
    L7:
        if (r4 != 2) goto L9;
        showLoading();
        return;
    L9:
        if (r4 != 3) goto L11;
        showNoData();
        return;
    L11:
        if (r4 != 4) goto L22;
        showError();
        return;
    L22:
        return;
    }
}
