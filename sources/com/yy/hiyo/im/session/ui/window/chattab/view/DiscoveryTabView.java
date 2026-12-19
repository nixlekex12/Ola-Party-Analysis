package com.yy.hiyo.im.session.ui.window.chattab.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.callback.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x1;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.im.session.f;
import com.yy.weight.extensions.k;
import com.yy.weight.image.NiceImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class DiscoveryTabView extends TabView {

    @NotNull
    public static final b v = null;

    @NotNull
    private List<String> o;
    private boolean p;
    private boolean q;

    @NotNull
    private final j r;
    private int s;

    @NotNull
    private final SVGAImageView t;

    @NotNull
    private final NiceImageView u;

    public static final class a extends g {
        final /* synthetic */ DiscoveryTabView a;

        a(DiscoveryTabView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            m.l("DiscoveryTabView", "onFinished", new Object[0]);
            k.Y(DiscoveryTabView.C3(this.a));
            k.E(DiscoveryTabView.D3(this.a));
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.base.imageloader.g.d {
        final /* synthetic */ String a;
        final /* synthetic */ DiscoveryTabView b;

        c(String r1, DiscoveryTabView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            m.l("DiscoveryTabView", "gameIcon loadFial:" + this.a + ", count:" + DiscoveryTabView.H3(this.b) + '!', new Object[0]);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r5) {
            m.l("DiscoveryTabView", "gameIcon loadSuccess:" + this.a + ", count:" + DiscoveryTabView.H3(this.b) + '!', new Object[0]);
            if (r5 == null) goto L5;
            DiscoveryTabView r0 = this.b;
            DiscoveryTabView.J3(r0).n(r5, "key" + (DiscoveryTabView.H3(r0) + 1));
        L5:
            DiscoveryTabView r6 = this.b;
            DiscoveryTabView.M3(r6, DiscoveryTabView.H3(r6) + 1);
            DiscoveryTabView.H3(r6);
            if (DiscoveryTabView.H3(this.b) >= 4) goto L8;
            return;
        L8:
            if (DiscoveryTabView.D3(this.b).m() == false) goto L10;
            return;
        L10:
            if (DiscoveryTabView.B3(this.b) == true) goto L12;
            return;
        L12:
            if (DiscoveryTabView.K3(this.b) == true) goto L18;
            DiscoveryTabView.L3(this.b);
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

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ DiscoveryTabView a;

        d(DiscoveryTabView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.l("DiscoveryTabView", "startIconsSvgaReal loadSvgaCover fail!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r4) {
            Intrinsics.checkNotNullParameter(r4, "svgaVideoEntity");
            m.l("DiscoveryTabView", "startIconsSvgaReal loadSvgaCover success!", new Object[0]);
            DiscoveryTabView.D3(this.a).x(r4, DiscoveryTabView.J3(this.a));
            DiscoveryTabView.D3(this.a).A();
            k.Y(DiscoveryTabView.D3(this.a));
            k.E(DiscoveryTabView.C3(this.a));
            DiscoveryTabView.N3(this.a, true);
        }
    }

    static {
        v = new b(null);
    }

    @JvmOverloads
    public DiscoveryTabView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public DiscoveryTabView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.o = new ArrayList();
        this.r = kotlin.k.a(LazyThreadSafetyMode.NONE, DiscoveryTabView$svgaDynamicEntity$2.INSTANCE);
        View r5 = findViewById(R.id.iv_svga);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.iv_svga)");
        SVGAImageView r6 = (SVGAImageView) r5;
        this.t = r6;
        View r7 = findViewById(R.id.icon);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.icon)");
        this.u = (NiceImageView) r7;
        r6.setCallback(new a(this));
    }

    public /* synthetic */ DiscoveryTabView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ boolean B3(DiscoveryTabView r0) {
        return r0.p;
    }

    public static final /* synthetic */ NiceImageView C3(DiscoveryTabView r0) {
        return r0.u;
    }

    public static final /* synthetic */ SVGAImageView D3(DiscoveryTabView r0) {
        return r0.t;
    }

    public static final /* synthetic */ int H3(DiscoveryTabView r0) {
        return r0.s;
    }

    public static final /* synthetic */ SVGADynamicEntity J3(DiscoveryTabView r0) {
        return r0.getSvgaDynamicEntity();
    }

    public static final /* synthetic */ boolean K3(DiscoveryTabView r0) {
        return r0.q;
    }

    public static final /* synthetic */ void L3(DiscoveryTabView r0) {
        r0.Q3();
    }

    public static final /* synthetic */ void M3(DiscoveryTabView r0, int r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void N3(DiscoveryTabView r0, boolean r1) {
        r0.q = r1;
    }

    private final void P3(Context r3, String r4) {
        com.yy.base.imageloader.g.H(r3, r4 + x1.s(75), new c(r4, this));
    }

    private final void Q3() {
        DyResLoader r0 = DyResLoader.a;
        SVGAImageView r1 = this.t;
        com.yy.hiyo.dyres.inner.d r2 = f.a;
        Intrinsics.checkNotNullExpressionValue(r2, "discovery_channel_guide");
        r0.k(r1, r2, new d(this));
    }

    private final SVGADynamicEntity getSvgaDynamicEntity() {
        return (SVGADynamicEntity) this.r.getValue();
    }

    public final void O3(boolean r2, boolean r3) {
        boolean r0 = this.p;
        this.p = r2;
        if (r2 == r0) goto L9;
        if (r2 == false) goto L7;
        if (r3 == false) goto L10;
        R3();
        return;
    L10:
        return;
    L7:
        S3();
        return;
    }

    public final void R3() {
        if (this.t.m() == false) goto L5;
        return;
    L5:
        if (this.o.isEmpty() == false) goto L7;
        return;
    L7:
        if (this.p == true) goto L9;
        return;
    L9:
        if (this.q == true) goto L22;
        m.l("DiscoveryTabView", "startAnim", new Object[0]);
        if (this.s != 0) goto L21;
        Iterator<T> r0 = this.o.iterator();
    L15:
        if (r0.hasNext() == false) goto L23;
        String r1 = (String) r0.next();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        P3(r2, r1);
        goto L15
    L23:
        return;
    L21:
        return;
    }

    public final void S3() {
        m.l("DiscoveryTabView", "stopAnim", new Object[0]);
        this.t.I();
    }

    @Override // com.yy.hiyo.im.session.ui.window.chattab.view.TabView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setAvatars(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "avatars");
        this.o.clear();
        this.o.addAll(r2);
    }

    @Override // com.yy.hiyo.im.session.ui.window.chattab.view.TabView
    public void v3() {
        super.v3();
        if (this.q == false) goto L6;
        this.t.I();
        k.Y(this.u);
        k.E(this.t);
        return;
    }
}
