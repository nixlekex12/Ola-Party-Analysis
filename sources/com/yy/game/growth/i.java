package com.yy.game.growth;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.EnterParam;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class i extends com.yy.framework.core.ui.l {

    @NotNull
    private final String a;

    @Nullable
    private WeakReference<DefaultWindow> b;

    @NotNull
    private final com.yy.game.databinding.p c;

    public static final class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ i a;
        final /* synthetic */ c b;
        final /* synthetic */ AbstractWindow c;

        a(i r1, c r2, AbstractWindow r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r4, "e");
            com.yy.base.logger.m.c(i.c0(this.a), "show fail, load " + this.b.e() + " fail", r4, new Object[0]);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r8) {
            if (r8 == null) goto L50;
            i r0 = this.a;
            c r1 = this.b;
            AbstractWindow r2 = this.c;
            int r4 = r8.getWidth();     // Catch: Exception -> L45
            int r5 = r8.getHeight();     // Catch: Exception -> L45
            int r6 = w0.i();     // Catch: Exception -> L45
            int r7 = (r5 * r6) / r4;     // Catch: Exception -> L45
            RecycleImageView r9 = i.b0(r0).b;     // Catch: Exception -> L45
            if (r9 == null) goto L7;
            ViewGroup.LayoutParams r10 = r9.getLayoutParams();     // Catch: Exception -> L45
        L8:
            if (r10 == null) goto L11;
            r10.width = r6;     // Catch: Exception -> L45
        L11:
            if (r10 == null) goto L14;
            r10.height = r7;     // Catch: Exception -> L45
        L14:
            RecycleImageView r11 = i.b0(r0).b;     // Catch: Exception -> L45
            if (r11 == null) goto L18;
            r11.setLayoutParams(r10);     // Catch: Exception -> L45
        L18:
            RecycleImageView r12 = i.b0(r0).b;     // Catch: Exception -> L45
            if (r12 == null) goto L21;
            r12.setImageBitmap(r8);     // Catch: Exception -> L45
        L21:
            String r13 = r1.d();     // Catch: Exception -> L45
            if (r13 != null) goto L24;
        L27:
            boolean r14 = true;
        L29:
            if (r14 == false) goto L33;
            YYTextView r15 = i.b0(r0).f;     // Catch: Exception -> L45
            if (r15 == null) goto L43;
            Intrinsics.checkNotNullExpressionValue(r15, "tvContent");     // Catch: Exception -> L45
            com.yy.weight.extensions.k.E(r15);     // Catch: Exception -> L45
        L43:
            ((DefaultWindow) r2).getPanelLayer().xc(r0, true);     // Catch: Exception -> L45
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "home_channel_pop_show"));     // Catch: Exception -> L45
            return;
        L33:
            YYTextView r16 = i.b0(r0).f;     // Catch: Exception -> L45
            if (r16 == null) goto L36;
            Intrinsics.checkNotNullExpressionValue(r16, "tvContent");     // Catch: Exception -> L45
            com.yy.weight.extensions.k.Y(r16);     // Catch: Exception -> L45
        L36:
            YYTextView r17 = i.b0(r0).f;     // Catch: Exception -> L45
            if (r17 == null) goto L40;
            r17.setText(r1.d());     // Catch: Exception -> L45
        L40:
            YYTextView r18 = i.b0(r0).f;     // Catch: Exception -> L45
            if (r18 == null) goto L43;
            r18.setTextColor(com.yy.base.utils.i.f(r1.c(), x0.b(R.color.black_333333)));     // Catch: Exception -> L45
            goto L43
        L24:
            if (r13.length() == 0) goto L27;
            r14 = false;
            goto L29
        L7:
            r10 = null;
        L45:
            e = move-exception;
            com.yy.base.logger.m.c(i.c0(r0), "show fail", e, new Object[0]);
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class b implements com.yy.framework.core.ui.l.e {
        final /* synthetic */ i a;
        final /* synthetic */ c b;

        b(i r1, c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void Yd(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r2) {
            i.d0(this.a, this.b);
        }

        @Override // com.yy.framework.core.ui.l.e
        public void t3(@Nullable com.yy.framework.core.ui.l r1) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public /* synthetic */ void w5() {
            com.yy.framework.core.ui.m.a(this);
        }
    }

    public i(@NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6);
        this.a = "GameGuideChannelPanel";
        LayoutInflater r3 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.game.databinding.p r7 = com.yy.game.databinding.p.c(r3, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …eChannelBinding::inflate)");
        this.c = r7;
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        YYConstraintLayout r0 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        setContent(r0, new RelativeLayout.LayoutParams(-1, -1));
        r0.setOnClickListener(new f());
        r7.c.setOnClickListener(new g(this));
        r0.setOnClickListener(new h(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.game.databinding.p.c(r8, null, false);
        goto L7
    }

    public static /* synthetic */ void U(View r0) {
        X(r0);
    }

    public static /* synthetic */ void V(i r0, View r1) {
        Z(r0, r1);
    }

    public static /* synthetic */ void W(i r0, View r1) {
        Y(r0, r1);
    }

    private static final void X(View r0) {
    }

    private static final void Y(i r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        WeakReference<DefaultWindow> r3 = r1.b;
        if (r3 == null) goto L9;
        DefaultWindow r4 = r3.get();
        if (r4 == null) goto L9;
        e0 r5 = r4.getPanelLayer();
        if (r5 == null) goto L9;
        r5.jc(r1, true);
    L9:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "home_channel_pop_close_click"));
    }

    private static final void Z(i r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        WeakReference<DefaultWindow> r3 = r1.b;
        if (r3 == null) goto L9;
        DefaultWindow r4 = r3.get();
        if (r4 == null) goto L9;
        e0 r5 = r4.getPanelLayer();
        if (r5 == null) goto L9;
        r5.jc(r1, true);
    L9:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "home_channel_pop_creat_click"));
    }

    public static final /* synthetic */ com.yy.game.databinding.p b0(i r0) {
        return r0.c;
    }

    public static final /* synthetic */ String c0(i r0) {
        return r0.a;
    }

    public static final /* synthetic */ void d0(i r0, c r1) {
        r0.f0(r1);
    }

    private final void f0(c r4) {
        String r0 = r4.a();     // Catch: Exception -> L12
        String r1 = "";
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        EnterParam.b r2 = EnterParam.of(r0).Z(1).e0(true);     // Catch: Exception -> L12
        String r5 = r4.b();     // Catch: Exception -> L12
        if (r5 == null) goto L10;
        r1 = r5;
    L10:
        EnterParam r6 = r2.q0(r1).h0("0").V();     // Catch: Exception -> L12
        Intrinsics.checkNotNullExpressionValue(r6, "of(data.channelId ?: \"\")…                 .build()");     // Catch: Exception -> L12
        ((com.yy.hiyo.channel.base.t) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.t.class)).zd(r6);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.c(this.a, "openChannel error", e, new Object[0]);
    }

    public final void g0(@NotNull AbstractWindow r4, @NotNull c r5) {
        Intrinsics.checkNotNullParameter(r4, "window");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        if ((r4 instanceof DefaultWindow) == true) goto L5;
        return;
    L5:
        this.b = new WeakReference(r4);
        com.yy.base.imageloader.g.H(((DefaultWindow) r4).getContext(), r5.e(), new a(this, r5, r4));
        setListener(new b(this, r5));
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
