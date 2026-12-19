package com.yy.hiyo.videorecord.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.mvp.base.x;
import com.yy.hiyo.sticker.StickerData;
import com.yy.hiyo.videorecord.bean.EffectConfig;
import com.yy.hiyo.videorecord.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class n extends YYConstraintLayout implements com.yy.hiyo.videorecord.n {

    @NotNull
    public static final b n = null;

    @NotNull
    private t d;

    @NotNull
    private ArrayList<StickerData> f;

    @Nullable
    private com.yy.framework.core.ui.l g;

    @Nullable
    private DefaultWindow h;

    @Nullable
    private k i;
    private int j;

    @Nullable
    private Integer k;

    @NotNull
    private final com.yy.hiyo.videorecord.databinding.n l;
    private boolean m;

    public static final class a implements k.a {
        final /* synthetic */ n a;

        a(n r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videorecord.view.k.a
        public void a(@NotNull StickerData r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "stickerData");
            if (r3.getIsChecked() != null) goto L5;
        L6:
            r3.setIsChecked(Boolean.TRUE);
            k r0 = n.y3(this.a);
            if (r0 == null) goto L9;
            r0.notifyItemChanged(r4);
        L9:
            ((StickerData) n.v3(this.a).get(n.w3(this.a))).setIsChecked(Boolean.FALSE);
            k r1 = n.y3(this.a);
            if (r1 == null) goto L12;
            r1.notifyItemChanged(n.w3(this.a));
        L12:
            n.B3(this.a, r4);
            if (n.w3(this.a) != 0) goto L15;
            this.a.J3();
            return;
        L15:
            this.a.H3(r3);
            return;
        L5:
            if (r3.getIsChecked().booleanValue() == false) goto L6;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.hiyo.sticker.d {
        final /* synthetic */ n a;
        final /* synthetic */ StickerData b;

        public static final class a implements t.b {
            final /* synthetic */ n a;

            a(n r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.videorecord.t.b
            public void a(int r3) {
                com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), String.valueOf(r3), new Object[0]);
            }

            @Override // com.yy.hiyo.videorecord.t.b
            public void onSuccess(int r2) {
                n.z3(this.a, Integer.valueOf(r2));
            }
        }

        c(n r1, StickerData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.sticker.d
        public void a() {
        }

        @Override // com.yy.hiyo.sticker.d
        public void success(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "path");
            com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), r4, new Object[0]);
            k r0 = n.y3(this.a);
            if (r0 == null) goto L5;
            r0.notifyDataSetChanged();
        L5:
            Boolean r1 = this.b.getIsChecked();
            Intrinsics.checkNotNullExpressionValue(r1, "stickerData.isChecked");
            if (r1.booleanValue() == false) goto L9;
            this.a.J3();
            EffectConfig r2 = new EffectConfig();
            r2.m(r4);
            this.a.getIVideoRecord().Sl(r2, new a(this.a));
            return;
        }
    }

    public static final class d implements com.yy.hiyo.sticker.c {
        final /* synthetic */ n a;

        d(n r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.sticker.c
        public void a(int r2) {
            n.u3(this.a).c.setVisibility(8);
            n.u3(this.a).b.b().setVisibility(0);
        }

        @Override // com.yy.hiyo.sticker.c
        public void b(@NotNull List<? extends StickerData> r3) {
            Intrinsics.checkNotNullParameter(r3, "dataList");
            n.u3(this.a).c.setVisibility(8);
            n.v3(this.a).add(new StickerData());
            n.v3(this.a).addAll(r3);
            this.a.C3(r3);
            k r4 = n.y3(this.a);
            if (r4 == null) goto L6;
            r4.notifyDataSetChanged();
            return;
        }
    }

    static {
        n = new b(null);
    }

    public n(@NotNull Context r5, @NotNull t r6) {
        Intrinsics.checkNotNullParameter(r5, "mContext");
        Intrinsics.checkNotNullParameter(r6, "iVideoRecord");
        super(r5);
        this.d = r6;
        this.f = new ArrayList();
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.videorecord.databinding.n r8 = com.yy.hiyo.videorecord.databinding.n.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…dStickerBinding::inflate)");
        this.l = r8;
        this.i = new k(r5, this.f);
        r8.d.setLayoutManager(new GridLayoutManager(r5, 5));
        r8.d.setAdapter(this.i);
        r8.d.addItemDecoration(new i(5, 10));
        k r9 = this.i;
        if (r9 == null) goto L11;
        r9.w(new a(this));
    L11:
        r8.b.b().setOnClickListener(new m(this));
        setBackgroundColor(x0.b(R.color.color_272735));
        K3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.videorecord.databinding.n.c(r10, this, true);
        goto L7
    }

    public static final /* synthetic */ void B3(n r0, int r1) {
        r0.j = r1;
    }

    private static final void D3(List r0, StickerData r1, n r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r0, "$arrayList");
        Intrinsics.checkNotNullParameter(r1, "$it");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r0.indexOf(r1) < 0) goto L8;
        k r4 = r2.i;
        if (r4 == null) goto L9;
        r4.notifyDataSetChanged();
        return;
    L9:
        return;
    }

    private final void K3() {
        this.l.c.setVisibility(0);
        this.l.b.b().setVisibility(8);
        ((com.yy.hiyo.sticker.a) ServiceManagerProxy.c().U(com.yy.hiyo.sticker.a.class)).um(new d(this));
    }

    public static /* synthetic */ void r3(n r0, View r1) {
        t3(r0, r1);
    }

    public static /* synthetic */ void s3(List r0, StickerData r1, n r2, Integer r3) {
        D3(r0, r1, r2, r3);
    }

    private static final void t3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.K3();
    }

    public static final /* synthetic */ com.yy.hiyo.videorecord.databinding.n u3(n r0) {
        return r0.l;
    }

    public static final /* synthetic */ ArrayList v3(n r0) {
        return r0.f;
    }

    public static final /* synthetic */ int w3(n r0) {
        return r0.j;
    }

    public static final /* synthetic */ k y3(n r0) {
        return r0.i;
    }

    public static final /* synthetic */ void z3(n r0, Integer r1) {
        r0.k = r1;
    }

    public final synchronized void C3(@NotNull final List<? extends StickerData> r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r6, "arrayList");     // Catch: Throwable -> L12
        if (this.m == true) goto L10;
        Iterator<T> r0 = r6.iterator();     // Catch: Throwable -> L12
    L7:
        if (r0.hasNext() == false) goto L9;
        final StickerData r1 = (StickerData) r0.next();     // Catch: Throwable -> L12
        r1.getDownloadStatus().j(x.c.a(this), new l(r6, r1, this));     // Catch: Throwable -> L12
        goto L7
    L9:
        this.m = true;     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public final void H3(@NotNull StickerData r4) {
        Intrinsics.checkNotNullParameter(r4, "stickerData");
        ((com.yy.hiyo.sticker.a) ServiceManagerProxy.c().U(com.yy.hiyo.sticker.a.class)).Qg(r4.getId(), new c(this, r4));
    }

    public final void J3() {
        Integer r0 = this.k;
        if (r0 == null) goto L6;
        t r1 = this.d;
        Intrinsics.e(r0);
        r1.o0(r0.intValue());
        return;
    }

    public final boolean getHasBind() {
        return this.m;
    }

    @NotNull
    public final t getIVideoRecord() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.videorecord.n
    public void o3() {
        int r0 = this.j;
        if (r0 == 0) goto L7;
        this.f.get(r0).setIsChecked(Boolean.FALSE);
        k r1 = this.i;
        if (r1 == null) goto L7;
        r1.notifyItemChanged(this.j);
    L7:
        J3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if ((!this.f.isEmpty()) == false) goto L6;
        C3(this.f);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.m = false;
    }

    public final void setHasBind(boolean r1) {
        this.m = r1;
    }

    public final void setIVideoRecord(@NotNull t r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    @Override // com.yy.hiyo.videorecord.n
    public void t(@Nullable DefaultWindow r3) {
        if (this.g == null) goto L10;
        if (r3 == null) goto L8;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L8;
        r4.jc(this.g, true);
    L8:
        this.g = null;
        return;
    }

    @Override // com.yy.hiyo.videorecord.n
    public void x(@Nullable DefaultWindow r4) {
        this.h = r4;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.g != null) goto L5;
        com.yy.framework.core.ui.l r1 = new com.yy.framework.core.ui.l(getContext());
        this.g = r1;
        Intrinsics.e(r1);
        com.yy.framework.core.ui.l r2 = this.g;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        com.yy.framework.core.ui.l r3 = this.g;
        Intrinsics.e(r3);
        com.yy.framework.core.ui.l r5 = this.g;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
    L5:
        com.yy.framework.core.ui.l r6 = this.g;
        Intrinsics.e(r6);
        r6.setContent(this, r0);
        if (r4 == null) goto L11;
        e0 r7 = r4.getPanelLayer();
        if (r7 == null) goto L12;
        r7.xc(this.g, true);
        return;
    L12:
        return;
    }
}
