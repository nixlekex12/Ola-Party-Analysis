package com.yy.hiyo.bbs.me;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.y;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.b1;
import com.yy.hiyo.bbs.databinding.z2;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetSquareTagEnterRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pageitem.Banner;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class MeTagEntranceView extends YYRelativeLayout implements com.yy.framework.core.t {

    @NotNull
    public static final a b = null;

    @NotNull
    private final z2 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<GetSquareTagEnterRes> {
        final /* synthetic */ MeTagEntranceView a;

        public static final class a extends com.google.gson.reflect.a<ArrayList<String>> {
            a() {
            }
        }

        b(MeTagEntranceView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetSquareTagEnterRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.l("MeTagEntranceView", "initTagEntranceInfo error code: " + r2 + ",  msg: " + r3, new Object[0]);
        }

        public void a(@Nullable GetSquareTagEnterRes r10, @NotNull Object... r11) {
            Intrinsics.checkNotNullParameter(r11, "ext");
            boolean r1 = false;
            com.yy.base.logger.m.l("MeTagEntranceView", "initTagEntranceInfo " + r10, new Object[0]);
            String r12 = null;
            String r2 = d1.p("tagEntranceBannerIds", "");     // Catch: Throwable -> L36
            if (TextUtils.isEmpty(r2) == true) goto L6;
            Object r3 = new com.google.gson.e().m(r2, new a().getType());     // Catch: Throwable -> L36
        L7:
            if (r10 == null) goto L9;
            List<Banner> r4 = r10.banner;     // Catch: Throwable -> L36
        L10:
            boolean r5 = true;
            if (r4 == null) goto L31;
            List<Banner> r6 = r10.banner;     // Catch: Throwable -> L36
            if (r6 == null) goto L15;
            int r7 = r6.size();     // Catch: Throwable -> L36
        L16:
            if (r7 <= 0) goto L31;
            if (r3 != null) goto L19;
        L59:
            com.yy.base.logger.m.l("MeTagEntranceView", "show bannerId: " + r3, new Object[0]);     // Catch: Throwable -> L34
        L39:
            if (r5 == false) goto L44;
            if (r10 == null) goto L70;
            List<Banner> r13 = r10.banner;
            if (r13 == null) goto L71;
            MeTagEntranceView.X(this.a, r13);
            return;
        L71:
            return;
        L70:
            return;
        L44:
            if (r10 == null) goto L46;
            r1 = Intrinsics.c(r10.follow_tag, Boolean.TRUE);
        L46:
            if (r1 == false) goto L48;
            MeTagEntranceView.Z(this.a, "");
            return;
        L48:
            if (r10 == null) goto L50;
            String r0 = r10.new_tag;
        L52:
            if (TextUtils.isEmpty(r0) == true) goto L57;
            MeTagEntranceView r8 = this.a;
            if (r10 == null) goto L56;
            r12 = r10.new_tag;
        L56:
            MeTagEntranceView.Z(r8, r12);
            return;
        L57:
            MeTagEntranceView.Y(this.a);
            return;
        L50:
            r0 = null;
        L34:
            th = th;
            boolean r9 = r5;
        L38:
            com.yy.base.logger.m.c("MeTagEntranceView", "initTagEntranceInfo format bannerId error", th, new Object[0]);
            r5 = r9;
            goto L39
        L19:
            if (((ArrayList) r3).size() == 0) goto L59;
            List<Banner> r14 = r10.banner;     // Catch: Throwable -> L36
            Intrinsics.checkNotNullExpressionValue(r14, "data.banner");     // Catch: Throwable -> L36
            Iterator<T> r15 = r14.iterator();     // Catch: Throwable -> L36
            r9 = false;
        L63:
        L29:
            th = th;
            goto L38
        L24:
            if (r15.hasNext() == false) goto L28;
            if (((ArrayList) r3).contains(((Banner) r15.next()).bid) == true) goto L63;
            r9 = true;
            goto L63
        L28:
            r5 = r9;
            goto L59
        L15:
            r7 = 0;
        L31:
            r5 = false;
            goto L59
        L9:
            r4 = null;
            goto L10
        L6:
            r3 = null;
        L36:
            th = th;
            r9 = false;
            goto L38
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ MeTagEntranceView a;
        final /* synthetic */ List<Banner> b;

        c(MeTagEntranceView r1, List<Banner> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "entity");
            MeTagEntranceView.W(this.a, this.b);
            MeTagEntranceView.V(this.a).d.A();
        }
    }

    static {
        b = new a(null);
    }

    public MeTagEntranceView(@Nullable Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        z2 r7 = z2.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…EntranceBinding::inflate)");
        this.a = r7;
        g0();
        com.yy.framework.core.z.i().p(a0.X, this);
        b0();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = z2.c(r8, this, true);
        goto L7
    }

    public MeTagEntranceView(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        z2 r8 = z2.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…EntranceBinding::inflate)");
        this.a = r8;
        g0();
        com.yy.framework.core.z.i().p(a0.X, this);
        b0();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = z2.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void S(String r0, MeTagEntranceView r1, View r2) {
        j0(r0, r1, r2);
    }

    public static /* synthetic */ void T(View r0) {
        h0(r0);
    }

    public static /* synthetic */ void U(List r0, MeTagEntranceView r1, View r2) {
        d0(r0, r1, r2);
    }

    public static final /* synthetic */ z2 V(MeTagEntranceView r0) {
        return r0.a;
    }

    public static final /* synthetic */ void W(MeTagEntranceView r0, List r1) {
        r0.c0(r1);
    }

    public static final /* synthetic */ void X(MeTagEntranceView r0, List r1) {
        r0.f0(r1);
    }

    public static final /* synthetic */ void Y(MeTagEntranceView r0) {
        r0.g0();
    }

    public static final /* synthetic */ void Z(MeTagEntranceView r0, String r1) {
        r0.i0(r1);
    }

    private final void b0() {
        com.yy.hiyo.bbs.home.b.a.i();
        com.yy.hiyo.bbs.base.service.b r0 = (com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class);
        if (r0 == null) goto L6;
        r0.un(new b(this));
        return;
    }

    private final void c0(final List<Banner> r3) {
        this.a.c.setVisibility(8);
        this.a.b.setVisibility(8);
        this.a.d.setVisibility(0);
        setOnClickListener(new v(r3, this));
    }

    private static final void d0(List r10, MeTagEntranceView r11, View r12) {
        Intrinsics.checkNotNullParameter(r10, "$bannerList");
        Intrinsics.checkNotNullParameter(r11, "this$0");
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L9
        Iterator r13 = r10.iterator();     // Catch: Throwable -> L9
    L5:
        if (r13.hasNext() == false) goto L7;
        r1.add(((Banner) r13.next()).bid);     // Catch: Throwable -> L9
        goto L5
    L7:
        com.yy.base.logger.m.l("MeTagEntranceView", "click bannerId: " + r1, new Object[0]);     // Catch: Throwable -> L9
        d1.y("tagEntranceBannerIds", r1.toString());     // Catch: Throwable -> L9
    L11:
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.l, new b1(FromType.TAG_ENTER, null, false, null, null, null, 62, null));
        r11.g0();
        com.yy.hiyo.bbs.home.b.a.h();
        return;
    L9:
        th = move-exception;
        com.yy.base.logger.m.c("MeTagEntranceView", "cache banner id error", th, new Object[0]);
        goto L11
    }

    private final void f0(List<Banner> r5) {
        if (this.a.d.getVisibility() != 8) goto L5;
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.a.d;
        com.yy.hiyo.dyres.inner.d r2 = e1.s;
        Intrinsics.checkNotNullExpressionValue(r2, "square_tag_entrance_activity");
        r0.k(r1, r2, new c(this, r5));
        return;
    L5:
        c0(r5);
    }

    private final void g0() {
        if (this.a.d.m() == false) goto L5;
        this.a.d.I();
    L5:
        this.a.d.setVisibility(8);
        this.a.c.setVisibility(8);
        this.a.b.setVisibility(0);
        setOnClickListener(new u());
    }

    private static final void h0(View r11) {
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.l, new b1(FromType.TAG_ENTER, null, false, null, null, null, 62, null));
        com.yy.hiyo.bbs.home.b.a.h();
    }

    private final void i0(final String r3) {
        if (this.a.d.m() == false) goto L5;
        this.a.d.I();
    L5:
        this.a.d.setVisibility(8);
        this.a.c.setVisibility(0);
        this.a.b.setVisibility(0);
        setOnClickListener(new t(r3, this));
    }

    private static final void j0(String r10, MeTagEntranceView r11, View r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        if (TextUtils.isEmpty(r10) == true) goto L5;
        com.yy.framework.core.v r13 = com.yy.framework.core.v.r();
        int r14 = com.yy.appbase.a.s.l;
        b1 r9 = new b1(FromType.TAG_ENTER, null, false, null, null, null, 62, null);
    L6:
        r13.e(r14, r9);
        r11.g0();
        com.yy.hiyo.bbs.home.b.a.h();
        return;
    L5:
        r13 = com.yy.framework.core.v.r();
        r14 = com.yy.appbase.a.s.l;
        r9 = new b1(FromType.TAG_ENTER, "FOLLOWED", false, null, null, null, 60, null);
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.a != a0.X) goto L8;
        b0();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.framework.core.z.i().t(a0.X, this);
    }
}
