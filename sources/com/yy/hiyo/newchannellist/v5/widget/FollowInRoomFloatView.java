package com.yy.hiyo.newchannellist.v5.widget;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.live.party.R;
import com.yy.appbase.ui.toast.h;
import com.yy.base.ani.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.i;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.v;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.newchannellist.databinding.z;
import com.yy.weight.RoundFrameLayout;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class FollowInRoomFloatView extends YYConstraintLayout {

    @NotNull
    public static final a o = null;

    @NotNull
    private final z d;

    @NotNull
    private final List<com.yy.hiyo.newchannellist.data.a> f;
    private i g;
    private i h;

    @NotNull
    private final List<View> i;

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.d j;
    private boolean k;
    private int l;
    private int m;

    @Nullable
    private Runnable n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        o = new a(null);
    }

    @JvmOverloads
    public FollowInRoomFloatView(@NotNull Context r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        z r8 = z.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…oomFloatBinding::inflate)");
        this.d = r8;
        this.f = new ArrayList();
        this.i = new ArrayList();
        RoundFrameLayout r9 = r8.c;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        LayoutInflater r1 = LayoutInflater.from(r3);     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L10
        com.yy.hiyo.newchannellist.databinding.d r10 = com.yy.hiyo.newchannellist.databinding.d.c(r1, r9, false);     // Catch: Exception -> L10
    L12:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(binding.r…oomSweepBinding::inflate)");
        this.j = r10;
        H3();
        return;
    L10:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r4 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        r10 = com.yy.hiyo.newchannellist.databinding.d.c(r4, r9, false);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = z.c(r11, this, true);
        goto L7
    }

    public /* synthetic */ FollowInRoomFloatView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final void B3() {
        ViewParent r0 = this.j.b().getParent();
        if (r0 == null) goto L5;
        ((ViewGroup) r0).removeView(this.j.b());
    L5:
        this.d.c.addView(this.j.b());
        u.X(new e(this), 1500);
    }

    private static final void C3(FollowInRoomFloatView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.c.removeAllViews();
    }

    private final void D3() {
        RoundFrameLayout r0 = this.d.c;
        LayoutTransition r1 = new LayoutTransition();
        if (e0.i() == false) goto L5;
        float r2 = -w0.d(200.0f);
    L7:
        if (e0.i() == false) goto L9;
        float r3 = w0.d(130.0f);
    L10:
        r1.setAnimator(2, g.a(null, View.TRANSLATION_X, new float[]{r3, r2}));
        r1.setDuration(2, 1500);
        r1.disableTransitionType(3);
        r1.disableTransitionType(0);
        r1.disableTransitionType(1);
        r1.disableTransitionType(4);
        r0.setLayoutTransition(r1);
        RoundFrameLayout r4 = this.d.b;
        LayoutTransition r5 = new LayoutTransition();
        if (e0.i() == false) goto L13;
        float r8 = w0.d(32.0f);
    L14:
        r5.setAnimator(3, g.a(null, View.TRANSLATION_X, new float[]{0.0f, r8}));
        r5.setDuration(3, 300);
        r5.disableTransitionType(2);
        r5.disableTransitionType(0);
        r5.disableTransitionType(1);
        r5.disableTransitionType(4);
        r4.setLayoutTransition(r5);
        return;
    L13:
        r8 = -w0.d(32.0f);
        goto L14
    L9:
        r3 = -w0.d(130.0f);
        goto L10
    L5:
        r2 = w0.d(200.0f);
        goto L7
    }

    private final void H3() {
        i r0 = u.j(new b(this), 1300, true);
        Intrinsics.checkNotNullExpressionValue(r0, "createAPollExecuter({\n  …()\n        }, 1300, true)");
        this.g = r0;
        i r1 = u.j(new c(this), 4500, true);
        Intrinsics.checkNotNullExpressionValue(r1, "createAPollExecuter({\n  …()\n        }, 4500, true)");
        this.h = r1;
        i r2 = this.g;
        i r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("avatarAnimExecutor");
        r2 = null;
    L5:
        r2.c(this);
        i r4 = this.h;
        if (r4 != null) goto L8;
        Intrinsics.x("sweepAnimExecutor");
    L9:
        r3.c(this);
        setOnClickListener(new d());
        D3();
        return;
    L8:
        r3 = r4;
        goto L9
    }

    private static final void J3(FollowInRoomFloatView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.y3();
    }

    private static final void K3(FollowInRoomFloatView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.B3();
    }

    private static final void L3(View r1) {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L5:
        v.r().a(com.yy.hiyo.channel.b.C);
        com.yy.hiyo.newchannellist.hiido.a.a.c();
    }

    private final boolean M3(List<com.yy.hiyo.newchannellist.data.a> r10) {
        if (this.f.size() == r10.size()) goto L5;
        return false;
    L5:
        Iterator<T> r11 = r10.iterator();
        int r0 = 0;
    L7:
        if (r11.hasNext() == false) goto L15;
        Object r1 = r11.next();
        int r3 = r0 + 1;
        if (r0 >= 0) goto L11;
        r.v();
    L11:
        com.yy.hiyo.newchannellist.data.a r2 = (com.yy.hiyo.newchannellist.data.a) r1;
        com.yy.hiyo.newchannellist.data.a r4 = this.f.get(r0);
        if (r4.c() != r2.c()) goto L13;
        r4.d(r2.a());
        r4.e(r2.b());
        r0 = r3;
        goto L7
    L13:
        return false;
    L15:
        return true;
    }

    private final void P3() {
        this.d.b.removeAllViews();
        this.i.clear();
        Iterator<T> r1 = this.f.iterator();
        int r3 = 0;
    L4:
        if (r1.hasNext() == false) goto L20;
        Object r4 = r1.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L8;
        r.v();
    L8:
        com.yy.hiyo.newchannellist.data.a r6 = (com.yy.hiyo.newchannellist.data.a) r4;
        if (r3 != 0) goto L11;
    L13:
        this.m = r3;
        RoundFrameLayout r7 = this.d.b;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L16
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L16
        com.yy.hiyo.newchannellist.databinding.c r10 = com.yy.hiyo.newchannellist.databinding.c.c(r9, r7, false);     // Catch: Exception -> L16
    L18:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(binding.r…omAvatarBinding::inflate)");
        com.yy.base.imageloader.g.C(r10.b(), r6.a(), 32, 32);
        this.d.b.addView(r10.b(), 0);
        List<View> r11 = this.i;
        CircleImageView r12 = r10.b();
        Intrinsics.checkNotNullExpressionValue(r12, "view.root");
        r11.add(r12);
    L19:
        r3 = r5;
    L16:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r13 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r10 = com.yy.hiyo.newchannellist.databinding.c.c(r13, r7, false);
        goto L18
    L11:
        if (r3 == 1) goto L13;
    }

    private static final void R3(List r6, int r7, FollowInRoomFloatView r8) {
        Intrinsics.checkNotNullParameter(r6, "$list");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        m.l("FollowInRoomFloatView", "setData list.size = " + r6.size() + ", allFollowCount = " + r7, new Object[0]);
        i r0 = r8.g;
        i r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("avatarAnimExecutor");
        r0 = null;
    L5:
        r0.stop();
        LayoutTransition r1 = r8.d.b.getLayoutTransition();
        if (r1 == null) goto L8;
        r1.disableTransitionType(3);
    L8:
        r8.k = true;
        YYTextView r3 = r8.d.g;
        d0 r4 = d0.a;
        String r5 = x0.k(R.string.short_tips_follow_in_room_followers);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.short…follow_in_room_followers)");
        String r9 = String.format(r5, Arrays.copyOf(new Object[]{Integer.valueOf(r7)}, 1));
        Intrinsics.checkNotNullExpressionValue(r9, "format(format, *args)");
        r3.setText(r9);
        DyResLoader r10 = DyResLoader.a;
        YYSvgaImageView r11 = r8.d.d;
        com.yy.hiyo.dyres.inner.d r12 = com.yy.hiyo.newchannellist.e.h;
        Intrinsics.checkNotNullExpressionValue(r12, "svga_follow_in_room_live");
        r10.l(r11, r12, null, true);
        i r13 = r8.h;
        if (r13 != null) goto L11;
        Intrinsics.x("sweepAnimExecutor");
    L12:
        r2.start();
        if (r8.M3(r6) == true) goto L18;
        r8.f.clear();
        r8.f.addAll(r6);
        r8.P3();
        if (r6.size() <= 1) goto L21;
        r8.l = 0;
    L19:
        r8.S3();
        return;
    L21:
        return;
    L18:
        if (r6.size() > 1) goto L19;
        return;
    L11:
        r2 = r13;
        goto L12
    }

    private final void S3() {
        LayoutTransition r0 = this.d.b.getLayoutTransition();
        if (r0 == null) goto L5;
        r0.enableTransitionType(3);
    L5:
        i r1 = this.g;
        if (r1 != null) goto L8;
        Intrinsics.x("avatarAnimExecutor");
        r1 = null;
    L8:
        r1.start();
        this.k = false;
    }

    private final void T3() {
        i r0 = this.g;
        i r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("avatarAnimExecutor");
        r0 = null;
    L5:
        r0.stop();
        i r2 = this.h;
        if (r2 != null) goto L8;
        Intrinsics.x("sweepAnimExecutor");
    L9:
        r1.stop();
        this.k = true;
        return;
    L8:
        r1 = r2;
        goto L9
    }

    public static /* synthetic */ void r3(View r0) {
        L3(r0);
    }

    public static /* synthetic */ void s3(View r0, FollowInRoomFloatView r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void t3(FollowInRoomFloatView r0) {
        J3(r0);
    }

    public static /* synthetic */ void u3(FollowInRoomFloatView r0) {
        C3(r0);
    }

    public static /* synthetic */ void v3(FollowInRoomFloatView r0) {
        K3(r0);
    }

    public static /* synthetic */ void w3(List r0, int r1, FollowInRoomFloatView r2) {
        R3(r0, r1, r2);
    }

    private final void y3() {
        if (this.k == false) goto L6;
        return;
    L6:
        if (this.i.isEmpty() == false) goto L8;
        return;
    L8:
        final View r0 = (View) r.I(this.i);
        RoundFrameLayout r1 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.rflAvatars");
        if (r1.indexOfChild(r0) == (-1)) goto L11;
        boolean r2 = true;
    L12:
        if (r2 == false) goto L14;
        this.d.b.removeView(r0);
    L14:
        i r5 = null;
        if (this.l != (this.f.size() - 1)) goto L21;
        this.l = 0;
        i r3 = this.g;
        if (r3 != null) goto L19;
        Intrinsics.x("avatarAnimExecutor");
    L20:
        int r4 = 4300;
    L26:
        r5.b(r4);
        if (this.m != (this.f.size() - 1)) goto L29;
        this.m = 0;
    L30:
        postDelayed(new f(r0, this), 300);
        return;
    L29:
        this.m++;
        goto L30
    L19:
        r5 = r3;
        goto L20
    L21:
        this.l++;
        i r6 = this.g;
        if (r6 != null) goto L24;
        Intrinsics.x("avatarAnimExecutor");
    L25:
        r4 = 1300;
        goto L26
    L24:
        r5 = r6;
        goto L25
    L11:
        r2 = false;
        goto L12
    }

    private static final void z3(View r3, FollowInRoomFloatView r4) {
        Intrinsics.checkNotNullParameter(r3, "$view");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        ViewParent r1 = r3.getParent();     // Catch: Exception -> L8
        if (r1 == null) goto L6;
        ((ViewGroup) r1).removeView(r3);     // Catch: Exception -> L8
    L6:
        r4.d.b.addView(r3, 0);     // Catch: Exception -> L8
        r4.i.add(r3);     // Catch: Exception -> L8
        com.yy.base.imageloader.g.C((CircleImageView) r3, r4.f.get(r4.m).a(), 32, 32);     // Catch: Exception -> L8
        ((CircleImageView) r3).setTranslationX(0.0f);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.d("FollowInRoomFloatView", "doAvatarAnim,ex:" + e, new Object[0]);
    }

    public final void N3() {
        com.yy.hiyo.newchannellist.hiido.a.a.d();
    }

    public final void O3() {
        T3();
    }

    public final void Q3(@NotNull final List<com.yy.hiyo.newchannellist.data.a> r2, final int r3) {
        Intrinsics.checkNotNullParameter(r2, "list");
        u.Z(this.n);
        Runnable r0 = new com.yy.hiyo.newchannellist.v5.widget.a(r2, r3, this);
        this.n = r0;
        u.X(r0, 1000);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
