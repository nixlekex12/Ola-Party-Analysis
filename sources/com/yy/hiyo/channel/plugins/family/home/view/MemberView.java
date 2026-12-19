package com.yy.hiyo.channel.plugins.family.home.view;

import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.plugins.family.databinding.n;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MemberView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.databinding.h d;
    private String f;
    private me.drakeet.multitype.f g;

    @Nullable
    private com.yy.hiyo.channel.component.setting.viewmodel.j h;

    public static final class a implements d1.f {
        final /* synthetic */ Function1<Integer, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Integer, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r1, int r2) {
            this.a.invoke(Integer.valueOf(r2));
        }
    }

    @SourceDebugExtension
    public static final class b extends BaseItemBinder<com.yy.hiyo.channel.component.setting.data.i, f> {
        final /* synthetic */ MemberView b;

        b(MemberView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(com.yy.hiyo.channel.component.setting.data.i r0, MemberView r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(com.yy.hiyo.channel.component.setting.data.i r2, MemberView r3, View r4) {
            Intrinsics.checkNotNullParameter(r2, "$item");
            Intrinsics.checkNotNullParameter(r3, "this$0");
            if (r2.d() != 2) goto L5;
            MemberView.w3(r3);
            return;
        L5:
            UserInfoKS r5 = r2.c().c();
            if (r5 == null) goto L10;
            MemberView.y3(r3, r5.uid);
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((f) r1, (com.yy.hiyo.channel.component.setting.data.i) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.channel.component.setting.data.i r2) {
            r((f) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull f r3, @NotNull final com.yy.hiyo.channel.component.setting.data.i r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final MemberView r0 = this.b;
            r3.u(new h(r4, r0));
        }

        @NotNull
        protected f t(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r7 = this.b.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            n r8 = n.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
            return new f(r8);
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r9 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
            r8 = n.c(r9, r6, false);
            goto L7
        }
    }

    @JvmOverloads
    public MemberView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.family.databinding.h r7 = com.yy.hiyo.channel.plugins.family.databinding.h.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ListViewBinding::inflate)");
        this.d = r7;
        C3();
        r7.f.setOnClickListener(new g(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.family.databinding.h.c(r8, this, true);
        goto L7
    }

    private final void B3(Function1<? super Integer, Unit> r3) {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        String r1 = this.f;
        if (r1 != null) goto L5;
        Intrinsics.x("cid");
        r1 = null;
    L5:
        r0.tm(r1).t3().wd(new a(r3));
    }

    private final void C3() {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.g = r0;
        r0.w(com.yy.hiyo.channel.component.setting.data.i.class, new b(this));
        YYRecyclerView r1 = this.d.b;
        me.drakeet.multitype.f r2 = this.g;
        if (r2 != null) goto L5;
        Intrinsics.x("memberAdapter");
        r2 = null;
    L5:
        r1.setAdapter(r2);
        GridLayoutManager r3 = new GridLayoutManager(getContext(), 1, 0, false);
        this.d.b.setLayoutManager(r3);
    }

    private final void J3() {
        v r0 = v.r();
        int r1 = com.yy.appbase.a.d.L;
        String r2 = this.f;
        if (r2 != null) goto L5;
        Intrinsics.x("cid");
        r2 = null;
    L5:
        r0.d(r1, -1, -1, r2);
        com.yy.hiyo.channel.plugins.family.base.g.a.w();
    }

    private final void K3(long r5) {
        if (r5 <= 0) goto L24;
        ProfileReportBean r1 = new ProfileReportBean();
        r1.setUid(Long.valueOf(r5));
        r1.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.h()));
        com.yy.hiyo.channel.base.service.j r6 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        String r7 = null;
        if (r6 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r8 = r6.R2();
        if (r8 == null) goto L11;
        ChannelPluginData r9 = r8.yf();
        if (r9 == null) goto L11;
        Boolean r10 = Boolean.valueOf(r9.isVideoMode());
    L12:
        if (r10 == null) goto L14;
        boolean r11 = r10.booleanValue();
    L15:
        r1.setVideoMode(r11);
        com.yy.hiyo.channel.base.service.j r12 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r12 == null) goto L22;
        com.yy.hiyo.channel.base.service.plugin.a r13 = r12.R2();
        if (r13 == null) goto L22;
        ChannelPluginData r14 = r13.yf();
        if (r14 == null) goto L22;
        r7 = r14.getPluginId();
    L22:
        r1.setGid(r7);
        r1.setSource(20);
        v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r1);
        return;
    L14:
        r11 = false;
    L11:
        r10 = null;
        goto L12
    }

    private final void L3() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.j1;
        String r1 = this.f;
        if (r1 != null) goto L5;
        Intrinsics.x("cid");
        r1 = null;
    L5:
        r0.obj = r1;
        v.r().v(r0);
    }

    private final void M3(List<com.yy.hiyo.channel.component.setting.data.i> r4) {
        me.drakeet.multitype.f r0 = this.g;
        me.drakeet.multitype.f r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("memberAdapter");
        r0 = null;
    L5:
        r0.y(r4);
        me.drakeet.multitype.f r5 = this.g;
        if (r5 != null) goto L8;
        Intrinsics.x("memberAdapter");
    L9:
        r1.notifyDataSetChanged();
        return;
    L8:
        r1 = r5;
        goto L9
    }

    public static /* synthetic */ void r3(MemberView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(MemberView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.L3();
        com.yy.hiyo.channel.plugins.family.base.g.a.x();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.family.databinding.h t3(MemberView r0) {
        return r0.d;
    }

    public static final /* synthetic */ String u3(MemberView r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.viewmodel.j v3(MemberView r0) {
        return r0.h;
    }

    public static final /* synthetic */ void w3(MemberView r0) {
        r0.J3();
    }

    public static final /* synthetic */ void y3(MemberView r0, long r1) {
        r0.K3(r1);
    }

    public static final /* synthetic */ void z3(MemberView r0, List r1) {
        r0.M3(r1);
    }

    public final void D3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.f = r2;
        this.h = new com.yy.hiyo.channel.component.setting.viewmodel.j(r2);
    }

    public final void H3() {
        B3(new MemberView$requestMemberList$1(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
