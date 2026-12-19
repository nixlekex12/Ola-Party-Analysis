package com.yy.hiyo.linkmic.business.receiveinvite;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.weight.span.ChainSpan;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ReceiveInviteView extends YYFrameLayout implements com.yy.hiyo.mvp.base.g {

    @NotNull
    private final Dialog a;
    private long b;

    @NotNull
    private final com.yy.hiyo.linkmic.databinding.k c;

    public static final class a implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ ReceiveInviteView b;

        a(Function0<Unit> r1, ReceiveInviteView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            ToastUtils.l(this.b.getContext(), R.string.tips_no_audio_permission);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            this.a.invoke();
        }
    }

    public static final class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ ReceiveInviteView a;
        final /* synthetic */ Function0<Unit> b;

        b(ReceiveInviteView r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            ToastUtils.l(this.a.getContext(), R.string.tips_no_video_permission);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            ReceiveInviteView.wc(this.a, this.b);
        }
    }

    @JvmOverloads
    public ReceiveInviteView(@NotNull Dialog r3, @NotNull Context r4, long r5, @Nullable AttributeSet r7, int r8) {
        Intrinsics.checkNotNullParameter(r3, "dialog");
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r7, r8);
        this.a = r3;
        this.b = r5;
        LayoutInflater r6 = LayoutInflater.from(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.linkmic.databinding.k r9 = com.yy.hiyo.linkmic.databinding.k.c(r6, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(context, …teDialogBinding::inflate)");
        this.c = r9;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r4, e);
        LayoutInflater r10 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.linkmic.databinding.k.c(r10, this, true);
        goto L7
    }

    public /* synthetic */ ReceiveInviteView(Dialog r8, Context r9, long r10, AttributeSet r12, int r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 8) == 0) goto L5;
        r12 = null;
    L5:
        AttributeSet r5 = r12;
        if ((r14 & 16) == 0) goto L8;
        int r6 = 0;
    L9:
        this(r8, r9, r10, r5, r6);
        return;
    L8:
        r6 = r13;
        goto L9
    }

    public static final /* synthetic */ void Ac(ReceiveInviteView r0, long r1) {
        r0.Oc(r1);
    }

    private final boolean Bc() {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 != null) goto L8;
        return false;
    L8:
        return com.yy.appbase.permission.helper.e.z(r1);
    L5:
        r1 = null;
        goto L6
    }

    private final boolean Cc() {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 != null) goto L8;
        return false;
    L8:
        return com.yy.appbase.permission.helper.e.q(r1);
    L5:
        r1 = null;
        goto L6
    }

    private final void Ec(Function0<Unit> r3) {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 == null) goto L9;
        com.yy.appbase.permission.helper.e.J(r1, new a(r3, this));
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void Fc(Function0<Unit> r3) {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 == null) goto L9;
        com.yy.appbase.permission.helper.e.D(r1, new b(this, r3));
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void Ic(final ReceiveInviteView r3, final com.yy.hiyo.linkmic.business.receiveinvite.a r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$presenter");
        final Function2<Integer, Long, Unit> r6 = new ReceiveInviteView$setPresenter$3$callback$1(r3);
        if (r3.Cc() == true) goto L5;
    L9:
        r3.Fc(new ReceiveInviteView$setPresenter$3$1(r4, r3, r6));
        return;
    L5:
        if (r3.Bc() == false) goto L9;
        r4.L4(false, r3.b, r6);
        com.yy.hiyo.linkmic.report.a.a.k(r4.c(), r4.l1());
    }

    private static final void Jc(final ReceiveInviteView r3, final com.yy.hiyo.linkmic.business.receiveinvite.a r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$presenter");
        final Function2<Integer, Long, Unit> r6 = new ReceiveInviteView$setPresenter$4$callback$1(r3);
        if (r3.Bc() == true) goto L6;
        r3.Ec(new ReceiveInviteView$setPresenter$4$1(r4, r3, r6));
        return;
    L6:
        r4.I8(false, r3.b, r6);
        com.yy.hiyo.linkmic.report.a.a.i(r4.c(), r4.l1());
    }

    private static final void Kc(ReceiveInviteView r2, com.yy.hiyo.linkmic.business.receiveinvite.a r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$presenter");
        r2.a.dismiss();
        r3.We();
        com.yy.hiyo.linkmic.report.a.a.j(r3.c(), r3.l1());
    }

    private static final void Mc(ReceiveInviteView r3, String r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        RecycleImageView r5 = r3.c.f;
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        com.yy.base.imageloader.g.s0(r5, r4).h(R.drawable.icon_avatar_default_female).C(new com.bumptech.glide.load.resource.bitmap.e[]{new com.yy.base.imageloader.transform.e(), new com.yy.base.imageloader.transform.c(CommonExtensionsKt.d(60).intValue())}).m();
    }

    private static final void Nc(ReceiveInviteView r3, String r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        RecycleImageView r5 = r3.c.g;
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        com.yy.base.imageloader.g.s0(r5, r4).h(R.drawable.icon_avatar_default_female).C(new com.bumptech.glide.load.resource.bitmap.e[]{new com.yy.base.imageloader.transform.e(), new com.yy.base.imageloader.transform.c(CommonExtensionsKt.d(60).intValue())}).m();
    }

    private final void Oc(long r6) {
        if (r6 <= 0) goto L5;
        YYTextView r2 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.audioPriceTv");
        com.yy.weight.extensions.k.Y(r2);
        YYTextView r1 = this.c.n;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.videoPriceTv");
        com.yy.weight.extensions.k.Y(r1);
        this.c.d.setText(String.valueOf(r6));
        this.c.n.setText(String.valueOf(r6));
        return;
    L5:
        YYTextView r7 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.audioPriceTv");
        com.yy.weight.extensions.k.E(r7);
        YYTextView r8 = this.c.n;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.videoPriceTv");
        com.yy.weight.extensions.k.E(r8);
    }

    public static /* synthetic */ void gc(ReceiveInviteView r0, com.yy.hiyo.linkmic.business.receiveinvite.a r1, View r2) {
        Jc(r0, r1, r2);
    }

    public static /* synthetic */ void hc(ReceiveInviteView r0, String r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void jc(ReceiveInviteView r0, com.yy.hiyo.linkmic.business.receiveinvite.a r1, View r2) {
        Ic(r0, r1, r2);
    }

    public static /* synthetic */ void lc(ReceiveInviteView r0, String r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void mc(ReceiveInviteView r0, com.yy.hiyo.linkmic.business.receiveinvite.a r1, View r2) {
        Kc(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.linkmic.databinding.k pc(ReceiveInviteView r0) {
        return r0.c;
    }

    public static final /* synthetic */ Dialog qc(ReceiveInviteView r0) {
        return r0.a;
    }

    public static final /* synthetic */ long uc(ReceiveInviteView r2) {
        return r2.b;
    }

    public static final /* synthetic */ void wc(ReceiveInviteView r0, Function0 r1) {
        r0.Ec(r1);
    }

    public static final /* synthetic */ void xc(ReceiveInviteView r0, long r1) {
        r0.b = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setPresenter(@NotNull final com.yy.hiyo.linkmic.business.receiveinvite.a r10) {
        Intrinsics.checkNotNullParameter(r10, "presenter");
        ChainSpan.b r0 = ChainSpan.h;
        ChainSpan.b.c(r0, null, 1, null).q(R.drawable.icon_link_mic_video, com.yy.weight.span.d.a(CommonExtensionsKt.d(20).intValue(), CommonExtensionsKt.d(20).intValue()), com.yy.weight.span.c.g(CommonExtensionsKt.d(4).intValue())).append(x0.k(R.string.btn_video_join)).h(new AnonymousClass1(this));
        ChainSpan.b.c(r0, null, 1, null).q(R.drawable.icon_input_black_voice_on, com.yy.weight.span.d.a(CommonExtensionsKt.d(20).intValue(), CommonExtensionsKt.d(20).intValue()), com.yy.weight.span.c.g(CommonExtensionsKt.d(4).intValue())).append(x0.k(R.string.btn_audio_join)).h(new AnonymousClass2(this));
        Oc(this.b);
        this.c.l.setOnClickListener(new com.yy.hiyo.linkmic.business.receiveinvite.b(this, r10));
        this.c.b.setOnClickListener(new c(this, r10));
        this.c.i.setOnClickListener(new d(this, r10));
        r10.r7().j(r10.mo770getLifeCycleOwner(), new e(this));
        r10.V2().j(r10.mo770getLifeCycleOwner(), new f(this));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.linkmic.business.receiveinvite.a) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
