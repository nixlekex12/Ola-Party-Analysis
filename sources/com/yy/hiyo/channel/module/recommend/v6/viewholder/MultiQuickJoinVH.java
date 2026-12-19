package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MultiQuickJoinVH extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.j0> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.w0 d;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.w0 f;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.w0 g;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.w0 h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.MultiQuickJoinVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1508a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.j0, MultiQuickJoinVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1508a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected MultiQuickJoinVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.w0 r8 = com.yy.hiyo.channel.module.recommend.databinding.w0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                MultiQuickJoinVH r9 = new MultiQuickJoinVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.w0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.j0, MultiQuickJoinVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1508a(r2);
        }
    }

    static {
        i = new a(null);
    }

    public MultiQuickJoinVH(@NotNull com.yy.hiyo.channel.module.recommend.databinding.w0 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        YYTextView r1 = r4.m;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvChatWithMe");
        com.yy.weight.extensions.k.I(r1);
        YYTextView r2 = r4.o;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvRadio");
        com.yy.weight.extensions.k.I(r2);
        YYTextView r3 = r4.q;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tvVideoChatSmall");
        com.yy.weight.extensions.k.I(r3);
        YYTextView r5 = r4.n;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvChatWithMeSmall");
        com.yy.weight.extensions.k.I(r5);
        YYTextView r6 = r4.p;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tvRadioSmall");
        com.yy.weight.extensions.k.I(r6);
        com.yy.weight.press.d.d(r4.b, true);
        com.yy.weight.press.d.d(r4.d, true);
        com.yy.weight.press.d.d(r4.c, true);
        com.yy.weight.press.d.d(r4.g, true);
        com.yy.weight.press.d.d(r4.f, true);
        r4.b.setOnClickListener(new u0(this));
        r4.c.setOnClickListener(new v0(this));
        r4.d.setOnClickListener(new w0(this));
        r4.f.setOnClickListener(new x0(this));
        r4.g.setOnClickListener(new y0(this));
    }

    public static /* synthetic */ void A(MultiQuickJoinVH r0, View r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void B(MultiQuickJoinVH r0, View r1) {
        E(r0, r1);
    }

    private static final void C(MultiQuickJoinVH r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.hiyo.channel.module.recommend.base.bean.j0 r9 = r7.getData();
        if (r9 != null) goto L5;
        return;
    L5:
        if (r7.h != null) goto L7;
        r7.h = new com.yy.hiyo.channel.module.recommend.base.bean.w0(r9.c(), 5, "multivideo");
    L7:
        com.yy.appbase.common.event.b r10 = r7.t();
        if (r10 == null) goto L12;
        com.yy.hiyo.channel.module.recommend.base.bean.w0 r1 = r7.h;
        Intrinsics.e(r1);
        com.yy.appbase.common.event.b.a.a(r10, new com.yy.hiyo.channel.module.recommend.v2.common.i0(r1, null, r7.getData(), 2, null), null, 2, null);
        return;
    }

    private static final void D(MultiQuickJoinVH r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.hiyo.channel.module.recommend.base.bean.j0 r9 = r7.getData();
        if (r9 != null) goto L5;
        return;
    L5:
        if (r7.f != null) goto L7;
        com.yy.hiyo.channel.module.recommend.base.bean.w0 r0 = new com.yy.hiyo.channel.module.recommend.base.bean.w0(r9.c(), 1, "chat");
        r0.t(com.yy.hiyo.channel.module.recommend.v2.data.l.a.a("chat"));
        r7.f = r0;
    L7:
        com.yy.appbase.common.event.b r10 = r7.t();
        if (r10 == null) goto L12;
        com.yy.hiyo.channel.module.recommend.base.bean.w0 r1 = r7.f;
        Intrinsics.e(r1);
        com.yy.appbase.common.event.b.a.a(r10, new com.yy.hiyo.channel.module.recommend.v2.common.i0(r1, null, r7.getData(), 2, null), null, 2, null);
        return;
    }

    private static final void E(MultiQuickJoinVH r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.hiyo.channel.module.recommend.base.bean.j0 r9 = r7.getData();
        if (r9 != null) goto L5;
        return;
    L5:
        if (r7.f != null) goto L7;
        com.yy.hiyo.channel.module.recommend.base.bean.w0 r0 = new com.yy.hiyo.channel.module.recommend.base.bean.w0(r9.c(), 1, "chat");
        r0.t(com.yy.hiyo.channel.module.recommend.v2.data.l.a.a("chat"));
        r7.f = r0;
    L7:
        com.yy.appbase.common.event.b r10 = r7.t();
        if (r10 == null) goto L12;
        com.yy.hiyo.channel.module.recommend.base.bean.w0 r1 = r7.f;
        Intrinsics.e(r1);
        com.yy.appbase.common.event.b.a.a(r10, new com.yy.hiyo.channel.module.recommend.v2.common.i0(r1, null, r7.getData(), 2, null), null, 2, null);
        return;
    }

    private static final void F(MultiQuickJoinVH r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.hiyo.channel.module.recommend.base.bean.j0 r9 = r7.getData();
        if (r9 != null) goto L5;
        return;
    L5:
        if (r7.g != null) goto L7;
        r7.g = new com.yy.hiyo.channel.module.recommend.base.bean.w0(r9.c(), 4, "radio");
    L7:
        com.yy.appbase.common.event.b r10 = r7.t();
        if (r10 == null) goto L12;
        com.yy.hiyo.channel.module.recommend.base.bean.w0 r1 = r7.g;
        Intrinsics.e(r1);
        com.yy.appbase.common.event.b.a.a(r10, new com.yy.hiyo.channel.module.recommend.v2.common.i0(r1, null, r7.getData(), 2, null), null, 2, null);
        return;
    }

    private static final void G(MultiQuickJoinVH r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.hiyo.channel.module.recommend.base.bean.j0 r9 = r7.getData();
        if (r9 != null) goto L5;
        return;
    L5:
        if (r7.g != null) goto L7;
        r7.g = new com.yy.hiyo.channel.module.recommend.base.bean.w0(r9.c(), 4, "radio");
    L7:
        com.yy.appbase.common.event.b r10 = r7.t();
        if (r10 == null) goto L12;
        com.yy.hiyo.channel.module.recommend.base.bean.w0 r1 = r7.g;
        Intrinsics.e(r1);
        com.yy.appbase.common.event.b.a.a(r10, new com.yy.hiyo.channel.module.recommend.v2.common.i0(r1, null, r7.getData(), 2, null), null, 2, null);
        return;
    }

    public static final /* synthetic */ void H(MultiQuickJoinVH r0, boolean r1) {
        r0.K(r1);
    }

    private static final void J(MultiQuickJoinVH r1, final Ref$ObjectRef r2, com.yy.hiyo.channel.module.recommend.base.i r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$multiQuickJoinVHWeak");
        View r4 = r1.itemView;
        if (r4 == null) goto L6;
        r3.sG().j(com.yy.hiyo.mvp.base.x.c.a(r4), new com.yy.hiyo.mvp.base.a.p(new MultiQuickJoinVH$setData$lambda$13$$inlined$observe$1(r2)));
        return;
    }

    private final void K(boolean r6) {
        if (r6 == false) goto L5;
        YYFrameLayout r7 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.flChatContainerSmall");
        com.yy.weight.extensions.k.Y(r7);
        YYFrameLayout r8 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.flVideoChatContainerSmall");
        com.yy.weight.extensions.k.Y(r8);
        YYFrameLayout r9 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.flRadioContainerSmall");
        com.yy.weight.extensions.k.Y(r9);
        YYFrameLayout r10 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.flChatContainer");
        com.yy.weight.extensions.k.E(r10);
        YYFrameLayout r11 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.flRadioContainer");
        com.yy.weight.extensions.k.E(r11);
        return;
    L5:
        YYFrameLayout r12 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.flChatContainerSmall");
        com.yy.weight.extensions.k.E(r12);
        YYFrameLayout r13 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.flVideoChatContainerSmall");
        com.yy.weight.extensions.k.E(r13);
        YYFrameLayout r14 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.flRadioContainerSmall");
        com.yy.weight.extensions.k.E(r14);
        YYFrameLayout r15 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.flChatContainer");
        com.yy.weight.extensions.k.Y(r15);
        YYFrameLayout r16 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.flRadioContainer");
        com.yy.weight.extensions.k.Y(r16);
    }

    public static /* synthetic */ void w(MultiQuickJoinVH r0, View r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void x(MultiQuickJoinVH r0, Ref$ObjectRef r1, com.yy.hiyo.channel.module.recommend.base.i r2) {
        J(r0, r1, r2);
    }

    public static /* synthetic */ void y(MultiQuickJoinVH r0, View r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void z(MultiQuickJoinVH r0, View r1) {
        G(r0, r1);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.ref.WeakReference] */
    public void I(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.j0 r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        final Ref$ObjectRef r5 = new Ref$ObjectRef();
        r5.element = new WeakReference(this);
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.d(com.yy.hiyo.channel.module.recommend.base.i.class, new t0(this, r5));
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        I((com.yy.hiyo.channel.module.recommend.base.bean.j0) r1);
    }
}
