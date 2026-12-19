package com.yy.hiyo.channel.plugins.general.info;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.base.x;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.YYPlaceHolderView;
import java.util.HashMap;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GeneralInfoPage extends YYConstraintLayout {

    @NotNull
    public static final a w = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.general.databinding.j d;

    @Nullable
    private Function0<Unit> f;

    @Nullable
    private Function0<Unit> g;

    @Nullable
    private Function1<? super Boolean, Unit> h;

    @Nullable
    private e0 i;
    private boolean j;

    @Nullable
    private ViewGroup k;
    private int l;
    private long m;

    @NotNull
    private String n;

    @Nullable
    private com.yy.hiyo.channel.component.setting.viewmodel.j o;

    @Nullable
    private k p;

    @Nullable
    private com.yy.hiyo.channel.component.setting.manager.d q;
    private View r;

    @NotNull
    private final kotlin.j s;

    @NotNull
    private final kotlin.j t;

    @NotNull
    private final kotlin.j u;

    @NotNull
    private final kotlin.j v;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ GeneralInfoPage a;

        b(GeneralInfoPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r1) {
            com.yy.hiyo.channel.component.setting.viewmodel.j.a.C1360a.a(this, r1);
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            boolean r5 = ViewCompat.a0(this.a);
            m.l("GeneralInfoPage", "fetchMemberByRole success data sie: " + r3.size() + ", attach: " + r5, new Object[0]);
            if (r5 == false) goto L8;
            GeneralInfoPage r6 = this.a;
            GeneralInfoPage.K3(r6, GeneralInfoPage.D3(r6) + r3.size());
            GeneralInfoPage r7 = this.a;
            GeneralInfoPage.L3(r7, GeneralInfoPage.D3(r7), GeneralInfoPage.H3(this.a));
            k r8 = GeneralInfoPage.B3(this.a);
            if (r8 == null) goto L9;
            r8.setData(r3);
            return;
        L9:
            return;
        }
    }

    public static final class c implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ GeneralInfoPage a;

        c(GeneralInfoPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r1) {
            com.yy.hiyo.channel.component.setting.viewmodel.j.a.C1360a.a(this, r1);
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            if (ViewCompat.a0(this.a) == false) goto L8;
            GeneralInfoPage r5 = this.a;
            GeneralInfoPage.K3(r5, GeneralInfoPage.D3(r5) + 1);
            GeneralInfoPage r6 = this.a;
            GeneralInfoPage.L3(r6, GeneralInfoPage.D3(r6), GeneralInfoPage.H3(this.a));
            k r7 = GeneralInfoPage.B3(this.a);
            if (r7 == null) goto L9;
            r7.setData(r3);
            return;
        L9:
            return;
        }
    }

    public static final class d implements com.yy.hiyo.channel.component.setting.manager.d.b {
        final /* synthetic */ ChannelDetailInfo a;

        d(ChannelDetailInfo r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.manager.d.b
        public void a() {
            this.a.dynamicInfo.newPostCount.q(0);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "group_space_click"));
        }
    }

    public static final class e implements y.c {
        final /* synthetic */ GeneralInfoPage a;

        e(GeneralInfoPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (ViewCompat.a0(this.a) == false) goto L8;
            GeneralInfoPage.M3(this.a, r2);
            return;
        }
    }

    public static final class f implements d1.k {
        final /* synthetic */ GeneralInfoPage a;

        f(GeneralInfoPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            m.l("GeneralInfoPage", "joinChannel onError cId: " + r2 + ", errorCode: " + r3 + ", errorTips: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void b(@Nullable String r3, int r4) {
            m.l("GeneralInfoPage", "joinChannel onFailByJoinedFrozeLimit applyCId: " + r3 + ", leftFrozeTime: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void c(@Nullable String r3) {
            m.l("GeneralInfoPage", "joinChannel onHaveJoinedFamily applyCId: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void k(@Nullable String r1, @Nullable String r2, @Nullable ChannelUser r3) {
            m.l("GeneralInfoPage", "joinChannel onSuccess directJoin: " + this.a.getDirectJoin(), new Object[0]);
            if (this.a.getDirectJoin() == false) goto L6;
            this.a.P3(true);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void l(@Nullable String r3) {
            m.l("GeneralInfoPage", "joinChannel onFailByJoinedChannelLimit cId: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void m(@Nullable String r3) {
            m.l("GeneralInfoPage", "joinChannel onAlreadyJoined directJoin: " + this.a.getDirectJoin(), new Object[0]);
            if (this.a.getDirectJoin() == false) goto L6;
            this.a.P3(true);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void n(@Nullable String r2, @Nullable String r3) {
            m.l("GeneralInfoPage", "joinChannel onFailByInOwnerBlackList cId: " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void o(@Nullable String r3) {
            m.l("GeneralInfoPage", "joinChannel onJoinBanForever cId: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void p(@Nullable String r2, @NotNull JoinApplyRes r3) {
            Intrinsics.checkNotNullParameter(r3, "res");
            m.l("GeneralInfoPage", "joinChannel onFailByJoinedLvLimit applyCId: " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void q(@Nullable String r3) {
            m.l("GeneralInfoPage", "joinChannel onFailByMemberReachLimit cId: " + r3, new Object[0]);
        }
    }

    public static final class g implements com.yy.appbase.callback.b<GroupChatClassificationData> {
        final /* synthetic */ GeneralInfoPage a;

        g(GeneralInfoPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GroupChatClassificationData r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable GroupChatClassificationData r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (ViewCompat.a0(this.a) == true) goto L5;
            return;
        L5:
            if (r4 == null) goto L17;
            String r6 = r4.getName();
            if (r6 == null) goto L18;
            GeneralInfoPage r0 = this.a;
            if (GeneralInfoPage.C3(r0).v != null) goto L11;
            return;
        L11:
            if (r6.length() <= 0) goto L13;
            boolean r1 = true;
        L14:
            if (r1 == false) goto L20;
            GeneralInfoPage.C3(r0).v.setVisibility(0);
            GeneralInfoPage.C3(r0).v.setText(r6);
            GeneralInfoPage.C3(r0).v.setTextColor(com.yy.base.utils.i.e(r4.getTextColor()));
            GeneralInfoPage.C3(r0).v.setBackgroundColor(com.yy.base.utils.i.e(r4.getBgColor()));
            return;
        L20:
            return;
        L13:
            r1 = false;
            goto L14
        L18:
            return;
        }
    }

    static {
        w = new a(null);
    }

    public GeneralInfoPage(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "cxt");
        this(r3, null, 0);
    }

    public GeneralInfoPage(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "cxt");
        this(r2, r3, 0);
    }

    public GeneralInfoPage(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "cxt");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.general.databinding.j r8 = com.yy.hiyo.channel.plugins.general.databinding.j.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…InfoPageBinding::inflate)");
        this.d = r8;
        this.n = "";
        LazyThreadSafetyMode r9 = LazyThreadSafetyMode.NONE;
        this.s = kotlin.k.a(r9, GeneralInfoPage$blackBackDrawable$2.INSTANCE);
        this.t = kotlin.k.a(r9, GeneralInfoPage$whiteBackDrawable$2.INSTANCE);
        this.u = kotlin.k.a(r9, GeneralInfoPage$blackShareDrawable$2.INSTANCE);
        this.v = kotlin.k.a(r9, GeneralInfoPage$whiteShareDrawable$2.INSTANCE);
        a4();
        S3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.general.databinding.j.c(r10, this, true);
        goto L7
    }

    public static final /* synthetic */ k B3(GeneralInfoPage r0) {
        return r0.p;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.general.databinding.j C3(GeneralInfoPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ int D3(GeneralInfoPage r0) {
        return r0.l;
    }

    public static final /* synthetic */ long H3(GeneralInfoPage r2) {
        return r2.m;
    }

    public static final /* synthetic */ void J3(GeneralInfoPage r0, long r1) {
        r0.j4(r1);
    }

    public static final /* synthetic */ void K3(GeneralInfoPage r0, int r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void L3(GeneralInfoPage r0, int r1, long r2) {
        r0.p4(r1, r2);
    }

    public static final /* synthetic */ void M3(GeneralInfoPage r0, ChannelDetailInfo r1) {
        r0.u4(r1);
    }

    private final void N3(int r7) {
        com.yy.hiyo.channel.component.setting.viewmodel.j r0 = this.o;
        if (r0 == null) goto L6;
        r0.l(r7, 20, 0, false, new b(this));
        return;
    }

    private final void O3(long r9) {
        ChannelUser r0 = new ChannelUser();
        r0.uid = r9;
        r0.roleType = 15;
        com.yy.hiyo.channel.component.setting.viewmodel.j r2 = this.o;
        if (r2 == null) goto L6;
        r2.o(r.e(r0), 1, r.e(Long.valueOf(r9)), new c(this));
        return;
    }

    private final void Q3(ChannelDetailInfo r6) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        e0 r2 = this.i;
        if (r2 == null) goto L7;
        d1 r3 = r2.t3();
        if (r3 == null) goto L7;
        int r4 = r3.d4();
    L8:
        YYPlaceHolderView r5 = this.d.d;
        if ((r5 instanceof YYPlaceHolderView) == true) goto L12;
        r5 = null;
    L12:
        com.yy.hiyo.channel.component.setting.manager.d r0 = new com.yy.hiyo.channel.component.setting.manager.d(r1, r4, r6, r5);
        this.q = r0;
        r0.l(new d(r6));
        YYPlaceHolderView r7 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.bbsHolderView");
        com.yy.weight.extensions.k.E(r7);
        return;
    L7:
        r4 = 0;
        goto L8
    }

    private final void R3() {
        e0 r0 = this.i;
        if (r0 == null) goto L7;
        y r1 = r0.x();
        if (r1 == null) goto L7;
        r1.C0(new e(this), true);
    L7:
        N3(10);
    }

    private final void S3() {
        this.d.x.setOnClickListener(new com.yy.hiyo.channel.plugins.general.info.b(this));
        this.d.u.setOnClickListener(new com.yy.hiyo.channel.plugins.general.info.c(this));
        l4();
        this.d.c.setOnClickListener(new com.yy.hiyo.channel.plugins.general.info.d(this));
        this.d.o.setOnClickListener(new com.yy.hiyo.channel.plugins.general.info.e(this));
        this.d.l.setOnClickListener(new com.yy.hiyo.channel.plugins.general.info.f(this));
    }

    private static final void T3(GeneralInfoPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "group_enter_detail_group_chat_click"));
        r2.P3(false);
    }

    private static final void V3(GeneralInfoPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f4();
    }

    private static final void W3(GeneralInfoPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.f;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void X3(GeneralInfoPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.g;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void Y3(GeneralInfoPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i4();
    }

    private final void a4() {
        View r0 = findViewById(R.id.bbsHolderView);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.bbsHolderView)");
        this.r = r0;
        this.d.b.addOnOffsetChangedListener(new com.yy.hiyo.channel.plugins.general.info.g(this));
        this.d.f.setContentScrimColor(x0.b(R.color.white));
        this.d.f.setTitle("");
        this.d.p.setTitle("");
        this.d.c.setOnClickListener(new h());
        this.d.o.setOnClickListener(new i());
        YYRecyclerView r1 = this.d.m;
        Context r2 = getContext();
        Intrinsics.e(r2);
        k r3 = new k(r2);
        this.p = r3;
        r3.v(new GeneralInfoPage$initView$4$1(this));
        r1.setAdapter(r3);
        GridLayoutManager r4 = new GridLayoutManager(getContext(), 1, 0, false);
        this.d.m.setLayoutManager(r4);
        this.d.m.addItemDecoration(new com.yy.hiyo.channel.plugins.general.info.a(w0.d(24.0f)));
        this.d.m.setNestedScrollingEnabled(false);
    }

    private static final void c4(GeneralInfoPage r3, AppBarLayout r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L10;
        float r6 = Math.abs(r5 * 1.0f) / r4.getTotalScrollRange();
        r3.d.k.setAlpha(1 - r6);
        r3.d.q.setAlpha(r6);
        double r7 = r6;
        RecycleImageView r8 = r3.d.c;
        if (r7 <= 0.5d) goto L7;
        r8.setImageDrawable(r3.getBlackBackDrawable());
        RecycleImageView r9 = r3.d.o;
        Drawable r10 = r3.getBlackShareDrawable();
    L8:
        r9.setImageDrawable(r10);
        return;
    L7:
        r8.setImageDrawable(r3.getWhiteBackDrawable());
        r9 = r3.d.o;
        r10 = r3.getWhiteShareDrawable();
        goto L8
    }

    private static final void d4(View r0) {
    }

    private static final void e4(View r0) {
    }

    private final void f4() {
        boolean r1 = false;
        m.l("GeneralInfoPage", "joinChannel click directJoin: " + this.j, new Object[0]);
        e0 r0 = this.i;
        if (r0 == null) goto L11;
        ChannelDetailInfo r2 = r0.t();
        if (r2 == null) goto L11;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L11;
        if (r3.joinMode != 2) goto L11;
        boolean r4 = true;
    L12:
        String r5 = "1";
        if (r4 == false) goto L15;
        String r6 = "1";
    L16:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "member_join_click").p("member_join_type", "11");
        e0 r8 = this.i;
        int r9 = -1;
        if (r8 == null) goto L23;
        com.yy.hiyo.channel.base.service.plugin.a r10 = r8.R2();
        if (r10 == null) goto L23;
        ChannelPluginData r11 = r10.yf();
        if (r11 == null) goto L23;
        int r12 = r11.mode;
    L24:
        com.yy.yylite.commonbase.hiido.a r13 = r7.p("mode", String.valueOf(r12));
        e0 r14 = this.i;
        EnterParam r15 = null;
        if (r14 == null) goto L27;
        String r16 = r14.e();
    L28:
        String r17 = "";
        if (r16 != null) goto L31;
        r16 = "";
    L31:
        com.yy.yylite.commonbase.hiido.a r18 = r13.p("room_id", r16);
        e0 r19 = this.i;
        if (r19 == null) goto L38;
        com.yy.hiyo.channel.base.service.plugin.a r20 = r19.R2();
        if (r20 == null) goto L38;
        ChannelPluginData r21 = r20.yf();
        if (r21 == null) goto L38;
        String r22 = r21.getId();
    L39:
        if (r22 == null) goto L42;
        r17 = r22;
    L42:
        com.yy.yylite.commonbase.hiido.a r23 = r18.p("gid", r17);
        e0 r24 = this.i;
        if (r24 == null) goto L47;
        d1 r25 = r24.t3();
        if (r25 == null) goto L47;
        r9 = r25.d4();
    L47:
        com.yy.yylite.commonbase.hiido.a r26 = r23.p("user_role", String.valueOf(r9));
        e0 r27 = this.i;
        if (r27 == null) goto L56;
        com.yy.hiyo.channel.base.service.plugin.a r28 = r27.R2();
        if (r28 == null) goto L56;
        ChannelPluginData r29 = r28.yf();
        if (r29 == null) goto L56;
        if (r29.isVideoMode() != true) goto L56;
        r1 = true;
    L56:
        if (r1 == true) goto L59;
        r5 = "2";
    L59:
        com.yy.yylite.commonbase.hiido.i.O(r26.p("radio_model", r5).p("join_approve", r6));
        e0 r30 = this.i;
        if (r30 == null) goto L68;
        d1 r31 = r30.t3();
        if (r31 == null) goto L69;
        x r32 = x.a;
        e0 r33 = this.i;
        if (r33 == null) goto L66;
        r15 = r33.v();
    L66:
        r31.kg(r32.a(r15), new f(this));
        return;
    L69:
        return;
    L68:
        return;
    L38:
        r22 = null;
        goto L39
    L27:
        r16 = null;
    L23:
        r12 = -1;
        goto L24
    L15:
        r6 = "2";
    L11:
        r4 = false;
        goto L12
    }

    private final Drawable getBlackBackDrawable() {
        return (Drawable) this.s.getValue();
    }

    private final Drawable getBlackShareDrawable() {
        return (Drawable) this.u.getValue();
    }

    private final Drawable getWhiteBackDrawable() {
        return (Drawable) this.t.getValue();
    }

    private final Drawable getWhiteShareDrawable() {
        return (Drawable) this.v.getValue();
    }

    private final void i4() {
        String r0 = this.d.s.getText().toString();
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.w;
        Bundle r2 = new Bundle();
        r2.putString("contentData", r0);
        r1.setData(r2);
        o4(r1);
    }

    private final void j4(long r6) {
        if (r6 <= 0) goto L23;
        boolean r3 = false;
        m.l("ChannelMemberListController", "open profile window:%s", new Object[]{"" + r6});
        ProfileReportBean r1 = new ProfileReportBean();
        r1.setUid(Long.valueOf(r6));
        r1.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.h()));
        com.yy.hiyo.channel.base.service.j r7 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        String r8 = null;
        if (r7 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r9 = r7.R2();
        if (r9 == null) goto L11;
        ChannelPluginData r10 = r9.yf();
        if (r10 == null) goto L11;
        Boolean r11 = Boolean.valueOf(r10.isVideoMode());
    L12:
        if (r11 == null) goto L14;
        r3 = r11.booleanValue();
    L14:
        r1.setVideoMode(r3);
        com.yy.hiyo.channel.base.service.j r12 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r12 == null) goto L21;
        com.yy.hiyo.channel.base.service.plugin.a r13 = r12.R2();
        if (r13 == null) goto L21;
        ChannelPluginData r14 = r13.yf();
        if (r14 == null) goto L21;
        r8 = r14.getPluginId();
    L21:
        r1.setGid(r8);
        r1.setSource(20);
        n4(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r1);
        return;
    L11:
        r11 = null;
        goto L12
    }

    private final void l4() {
        e0 r0 = this.i;
        boolean r1 = true;
        if (r0 == null) goto L11;
        ChannelDetailInfo r2 = r0.t();
        if (r2 == null) goto L11;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L11;
        if (r3.joinMode != 2) goto L11;
        boolean r4 = true;
    L12:
        String r5 = "1";
        if (r4 == false) goto L15;
        String r6 = "1";
    L16:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "member_join_show").p("member_join_type", "11");
        e0 r8 = this.i;
        int r9 = -1;
        if (r8 == null) goto L23;
        com.yy.hiyo.channel.base.service.plugin.a r10 = r8.R2();
        if (r10 == null) goto L23;
        ChannelPluginData r11 = r10.yf();
        if (r11 == null) goto L23;
        int r12 = r11.mode;
    L24:
        com.yy.yylite.commonbase.hiido.a r13 = r7.p("mode", String.valueOf(r12));
        e0 r14 = this.i;
        String r15 = null;
        if (r14 == null) goto L27;
        String r16 = r14.e();
    L28:
        String r17 = "";
        if (r16 != null) goto L31;
        r16 = "";
    L31:
        com.yy.yylite.commonbase.hiido.a r18 = r13.p("room_id", r16);
        e0 r19 = this.i;
        if (r19 == null) goto L38;
        com.yy.hiyo.channel.base.service.plugin.a r20 = r19.R2();
        if (r20 == null) goto L38;
        ChannelPluginData r21 = r20.yf();
        if (r21 == null) goto L38;
        r15 = r21.getId();
    L38:
        if (r15 == null) goto L41;
        r17 = r15;
    L41:
        com.yy.yylite.commonbase.hiido.a r22 = r18.p("gid", r17);
        e0 r23 = this.i;
        if (r23 == null) goto L46;
        d1 r24 = r23.t3();
        if (r24 == null) goto L46;
        r9 = r24.d4();
    L46:
        com.yy.yylite.commonbase.hiido.a r25 = r22.p("user_role", String.valueOf(r9));
        e0 r26 = this.i;
        if (r26 == null) goto L55;
        com.yy.hiyo.channel.base.service.plugin.a r27 = r26.R2();
        if (r27 == null) goto L55;
        ChannelPluginData r28 = r27.yf();
        if (r28 == null) goto L55;
        if (r28.isVideoMode() != true) goto L55;
    L56:
        if (r1 == true) goto L59;
        r5 = "2";
    L59:
        com.yy.yylite.commonbase.hiido.i.O(r25.p("radio_model", r5).p("join_approve", r6));
        return;
    L55:
        r1 = false;
        goto L56
    L27:
        r16 = null;
    L23:
        r12 = -1;
        goto L24
    L15:
        r6 = "2";
    L11:
        r4 = false;
        goto L12
    }

    private final void p4(int r2, long r3) {
        YYTextView r4 = this.d.w;
        if (r4 == null) goto L6;
        StringBuilder r5 = new StringBuilder();
        r5.append('(');
        r5.append(r2);
        r5.append(')');
        r4.setText(r5.toString());
        return;
    }

    public static /* synthetic */ void r3(GeneralInfoPage r0, View r1) {
        X3(r0, r1);
    }

    public static /* synthetic */ void s3(GeneralInfoPage r0, View r1) {
        Y3(r0, r1);
    }

    public static /* synthetic */ void t3(GeneralInfoPage r0, View r1) {
        W3(r0, r1);
    }

    public static /* synthetic */ void u3(View r0) {
        e4(r0);
    }

    private final void u4(ChannelDetailInfo r8) {
        Q3(r8);
        com.yy.base.imageloader.g.R(this.d.i, r8.baseInfo.avatar, R.drawable.ico_default_channel_cover);
        com.yy.base.imageloader.g.R(this.d.j, r8.baseInfo.avatar, R.drawable.ico_default_channel_cover);
        this.d.q.setText(r8.baseInfo.name);
        this.d.y.setText(r8.baseInfo.name);
        this.d.t.setText("ID：" + r8.baseInfo.cvid);
        String r0 = r8.baseInfo.announcement;
        Intrinsics.checkNotNullExpressionValue(r0, "info.baseInfo.announcement");
        boolean r1 = true;
        if (r0.length() <= 0) goto L5;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L9;
        this.d.l.setVisibility(0);
        this.d.s.setText(r8.baseInfo.announcement);
    L10:
        this.d.A.setText(r8.baseInfo.roleCount + " / " + r8.baseInfo.roleLimit);
        ChannelInfo r3 = r8.baseInfo;
        if (r3.joinMode != 2) goto L14;
        r1 = false;
    L14:
        this.j = r1;
        if (r3.isPrivate == false) goto L17;
        this.d.x.setVisibility(8);
    L18:
        ChannelInfo r4 = r8.baseInfo;
        int r5 = r4.secondType;
        if (r5 != 0) goto L22;
        r5 = r4.firstType;
    L22:
        if (r5 == 0) goto L24;
        ((l) ServiceManagerProxy.getService(l.class)).vw(r5, new g(this));
    L24:
        O3(r8.baseInfo.ownerUid);
        return;
    L17:
        this.d.x.setVisibility(0);
        goto L18
    L9:
        this.d.l.setVisibility(8);
        goto L10
    L5:
        r2 = false;
        goto L7
    }

    public static /* synthetic */ void v3(View r0) {
        d4(r0);
    }

    public static /* synthetic */ void w3(GeneralInfoPage r0, View r1) {
        V3(r0, r1);
    }

    public static /* synthetic */ void y3(GeneralInfoPage r0, AppBarLayout r1, int r2) {
        c4(r0, r1, r2);
    }

    public static /* synthetic */ void z3(GeneralInfoPage r0, View r1) {
        T3(r0, r1);
    }

    public final void P3(boolean r2) {
        Function1<? super Boolean, Unit> r0 = this.h;
        if (r0 == null) goto L5;
        r0.invoke(Boolean.valueOf(r2));
    L5:
        ViewGroup r3 = this.k;
        if (r3 == null) goto L9;
        r3.removeView(this);
        return;
    }

    @Nullable
    public final e0 getChannel() {
        return this.i;
    }

    @Nullable
    public final Function0<Unit> getCloseAction() {
        return this.f;
    }

    public final boolean getDirectJoin() {
        return this.j;
    }

    @Nullable
    public final Function0<Unit> getInviteAction() {
        return this.g;
    }

    @Nullable
    public final Function1<Boolean, Unit> getPageHidden() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final boolean n4(int r2, int r3, int r4, @Nullable Object r5) {
        v.r().d(r2, r3, r4, r5);
        return true;
    }

    public final boolean o4(@Nullable Message r2) {
        v.r().v(r2);
        return true;
    }

    public final void setChannel(@Nullable e0 r1) {
        this.i = r1;
    }

    public final void setChannelApi(@Nullable e0 r1) {
        this.i = r1;
    }

    public final void setChannelId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        this.n = r2;
        this.o = new com.yy.hiyo.channel.component.setting.viewmodel.j(r2);
    }

    public final void setCloseAction(@Nullable Function0<Unit> r1) {
        this.f = r1;
    }

    public final void setDirectJoin(boolean r1) {
        this.j = r1;
    }

    public final void setInviteAction(@Nullable Function0<Unit> r1) {
        this.g = r1;
    }

    public final void setPageHidden(@Nullable Function1<? super Boolean, Unit> r1) {
        this.h = r1;
    }

    public final void t4(@NotNull ViewGroup r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        this.k = r3;
        r3.addView(this, new ViewGroup.LayoutParams(-1, -1));
        R3();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "group_enter_detail_show"));
        StatusBarManager r4 = StatusBarManager.INSTANCE;
        Context r0 = getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        r4.offsetView((Activity) r0, this.d.p);
    }

    public final void v4(boolean r2) {
        if (r2 == false) goto L5;
        YYTextView r3 = this.d.u;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tvGroupJoin");
        com.yy.weight.extensions.k.F(r3);
        return;
    L5:
        YYTextView r4 = this.d.u;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvGroupJoin");
        com.yy.weight.extensions.k.Z(r4);
    }
}
