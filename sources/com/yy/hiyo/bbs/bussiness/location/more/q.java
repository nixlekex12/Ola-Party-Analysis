package com.yy.hiyo.bbs.bussiness.location.more;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.i0;
import com.yy.appbase.util.x;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.databinding.a0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.q> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final a0 d;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.location.more.a f;

    @NotNull
    private final String g;

    @Nullable
    private String h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.location.more.q$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1087a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.q, q> {
            final /* synthetic */ com.yy.hiyo.bbs.bussiness.location.more.a b;

            C1087a(com.yy.hiyo.bbs.bussiness.location.more.a r1) {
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
            protected q q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                a0 r8 = a0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new q(r8, this.b);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = a0.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.q, q> a(@NotNull com.yy.hiyo.bbs.bussiness.location.more.a r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C1087a(r2);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {

        @NotNull
        private final String a;
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.q b;
        final /* synthetic */ q c;

        public static final class a implements com.yy.base.imageloader.g.d {
            final /* synthetic */ q a;
            final /* synthetic */ b b;
            final /* synthetic */ z c;

            a(q r1, b r2, z r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(@NotNull Exception r2) {
                Intrinsics.checkNotNullParameter(r2, "e");
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(@Nullable Bitmap r5) {
                if (p1.G(q.x(this.a)) == true) goto L5;
                return;
            L5:
                if (p1.k(q.x(this.a), b.a(this.b)) == false) goto L11;
                this.a.z().i.setVisibility(4);
                this.a.z().h.setVisibility(0);
                SVGADynamicEntity r0 = new SVGADynamicEntity();
                if (r5 == null) goto L12;
                q r1 = this.a;
                z r2 = this.c;
                r0.n(r5, "img_56");
                r1.z().h.x(r2, r0);
                r1.z().h.A();
                return;
            L12:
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

        b(com.yy.hiyo.bbs.bussiness.tag.bean.q r1, q r2) {
            this.b = r1;
            this.c = r2;
            this.a = r1.g();
        }

        public static final /* synthetic */ String a(b r0) {
            return r0.a;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r4) {
            String r0 = q.y(this.c);
            StringBuilder r1 = new StringBuilder();
            r1.append("loadSvga failed, ");
            if (r4 == null) goto L6;
            String r5 = r4.getMessage();
            if (r5 == null) goto L6;
        L7:
            r1.append(r5);
            com.yy.base.logger.m.d(r0, r1.toString(), new Object[0]);
            return;
        L6:
            r5 = "";
            goto L7
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r5) {
            if (r5 == null) goto L4;
            com.yy.base.imageloader.g.H(this.c.z().b().getContext(), this.b.g() + x1.j(w0.d(60.0f)), new a(this.c, this, r5));
            return;
        L4:
            com.yy.base.logger.m.d(q.y(this.c), "loadSvga success, but svgaVideoEntity null", new Object[0]);
        }
    }

    static {
        i = new a(null);
    }

    public q(@NotNull a0 r4, @NotNull com.yy.hiyo.bbs.bussiness.location.more.a r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        Intrinsics.checkNotNullParameter(r5, "callback");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = r5;
        this.g = "LocationMoreVH";
    }

    private static final void B(com.yy.hiyo.bbs.bussiness.tag.bean.q r2, q r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "$data");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        boolean r5 = r2.i();
        com.yy.hiyo.bbs.bussiness.location.more.a r6 = r3.f;
        long r0 = r2.m();
        if (r5 == false) goto L5;
        r6.gs(r0, r2.d(), r2.g());
        return;
    L5:
        r6.Al(r0);
    }

    public static /* synthetic */ void w(com.yy.hiyo.bbs.bussiness.tag.bean.q r0, q r1, View r2) {
        B(r0, r1, r2);
    }

    public static final /* synthetic */ String x(q r0) {
        return r0.h;
    }

    public static final /* synthetic */ String y(q r0) {
        return r0.g;
    }

    public void A(@NotNull final com.yy.hiyo.bbs.bussiness.tag.bean.q r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        this.h = r10.g();
        com.yy.base.imageloader.g.R(this.d.i, r10.g() + x1.s(75), R.drawable.icon_avatar_default_male);
        this.d.j.setText(x.b(r10.h(), 15));
        if (r10.f() == false) goto L5;
        YYTextView r0 = this.d.g;
        String r1 = r10.e();
    L6:
        r0.setText(r1);
        if (r10.b() != null) goto L9;
    L22:
        this.d.b.setVisibility(8);
    L24:
        if (TextUtils.isEmpty(r10.l()) == false) goto L26;
        YYTextView r2 = this.d.l;
        String r3 = x0.k(R.string.profile_no_sign);
    L27:
        r2.setText(r3);
        if (r10.k() != 0) goto L32;
        this.d.k.setBackgroundResource(R.drawable.shape_location_sex_female);
        YYTextView r4 = this.d.k;
        int r5 = R.drawable.female;
    L30:
        r4.setCompoundDrawablesWithIntrinsicBounds(x0.e(r5), null, null, null);
    L34:
        YYTextView r6 = this.d.m;
        i0 r7 = i0.a;
        r6.setText(r7.a(r10.c()));
        this.d.m.setCompoundDrawablesWithIntrinsicBounds(x0.e(r7.b(r10.c())), null, null, null);
        this.d.k.setText(String.valueOf(com.yy.base.utils.m.e(r10.a())));
        this.d.n.setVisibility(0);
        if (r10.i() == false) goto L37;
        this.d.i.setVisibility(0);
        this.d.h.setVisibility(8);
        this.d.n.setBackgroundResource(R.drawable.icon_online_chatroom);
        DyResLoader r8 = DyResLoader.a;
        Context r9 = this.d.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "binding.root.context");
        com.yy.hiyo.dyres.inner.d r11 = com.yy.hiyo.channel.base.h.a;
        Intrinsics.checkNotNullExpressionValue(r11, "avatar_in_channel_wave");
        r8.j(r9, r11, new b(r10, this));
    L41:
        this.d.b().setOnClickListener(new p(r10, this));
        return;
    L37:
        this.d.i.setVisibility(0);
        this.d.h.setVisibility(8);
        this.d.h.I();
        if (r10.j() == false) goto L40;
        this.d.n.setBackgroundResource(R.drawable.icon_bbs_online);
        goto L41
    L40:
        this.d.n.setVisibility(8);
        goto L41
    L32:
        if (r10.k() != 1) goto L34;
        this.d.k.setBackgroundResource(R.drawable.shape_location_male);
        r4 = this.d.k;
        r5 = R.drawable.male;
        goto L30
    L26:
        r2 = this.d.l;
        r3 = r10.l();
        goto L27
    L9:
        if (r10.b().size() == 0) goto L22;
        this.d.b.setVisibility(0);
        if (r10.b().size() != 1) goto L17;
        this.d.c.setVisibility(0);
        this.d.d.setVisibility(8);
        this.d.f.setVisibility(8);
        RoundConerImageView r12 = this.d.c;
        StringBuilder r13 = new StringBuilder();
        String r14 = r10.b().get(0);
    L14:
        r13.append(r14);
        r13.append(x1.s(75));
        String r15 = r13.toString();
    L15:
        com.yy.base.imageloader.g.R(r12, r15, R.drawable.icon_default_photo);
        goto L24
    L17:
        if (r10.b().size() != 2) goto L20;
        this.d.c.setVisibility(0);
        this.d.d.setVisibility(0);
        this.d.f.setVisibility(8);
        com.yy.base.imageloader.g.R(this.d.c, r10.b().get(0) + x1.s(75), R.drawable.icon_default_photo);
        r12 = this.d.d;
        r15 = r10.b().get(1) + x1.s(75);
        goto L15
    L20:
        if (r10.b().size() < 3) goto L24;
        this.d.c.setVisibility(0);
        this.d.d.setVisibility(0);
        this.d.f.setVisibility(0);
        com.yy.base.imageloader.g.R(this.d.c, r10.b().get(0) + x1.s(75), R.drawable.icon_default_photo);
        com.yy.base.imageloader.g.R(this.d.d, r10.b().get(1) + x1.s(75), R.drawable.icon_default_photo);
        r12 = this.d.f;
        r13 = new StringBuilder();
        r14 = r10.b().get(2);
        goto L14
    L5:
        r0 = this.d.g;
        r1 = x0.k(R.string.short_tips_no_permission);
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        if (getData().i() == true) goto L5;
        return;
    L5:
        if (this.d.h.m() == true) goto L9;
        this.d.h.A();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((com.yy.hiyo.bbs.bussiness.tag.bean.q) r1);
    }

    @NotNull
    public final a0 z() {
        return this.d;
    }
}
