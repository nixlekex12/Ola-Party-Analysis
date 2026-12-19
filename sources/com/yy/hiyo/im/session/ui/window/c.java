package com.yy.hiyo.im.session.ui.window;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.RoomRecordHolderDrawableHelperKt;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.im.session.databinding.l0;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c extends BaseItemBinder.ViewHolder<com.yy.hiyo.im.session.viewmodel.a> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final l0 b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.ui.window.c$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1966a extends BaseItemBinder<com.yy.hiyo.im.session.viewmodel.a, c> {
            final /* synthetic */ Function1<com.yy.hiyo.im.session.viewmodel.a, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1966a(Function1<? super com.yy.hiyo.im.session.viewmodel.a, Unit> r1) {
                this.b = r1;
            }

            public static /* synthetic */ void q(Function1 r0, com.yy.hiyo.im.session.viewmodel.a r1, View r2) {
                s(r0, r1, r2);
            }

            private static final void s(Function1 r0, com.yy.hiyo.im.session.viewmodel.a r1, View r2) {
                Intrinsics.checkNotNullParameter(r0, "$listener");
                Intrinsics.checkNotNullParameter(r1, "$item");
                r0.invoke(r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((c) r1, (com.yy.hiyo.im.session.viewmodel.a) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.im.session.viewmodel.a r2) {
                r((c) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            protected void r(@NotNull c r3, @NotNull final com.yy.hiyo.im.session.viewmodel.a r4) {
                Intrinsics.checkNotNullParameter(r3, "holder");
                Intrinsics.checkNotNullParameter(r4, "item");
                super.l(r3, r4);
                View r5 = r3.itemView;
                final Function1<com.yy.hiyo.im.session.viewmodel.a, Unit> r0 = this.b;
                r5.setOnClickListener(new com.yy.hiyo.im.session.ui.window.b(r0, r4));
            }

            @NotNull
            protected c t(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                l0 r8 = l0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                return new c(r8);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = l0.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.im.session.viewmodel.a, c> a(@NotNull Function1<? super com.yy.hiyo.im.session.viewmodel.a, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C1966a(r2);
        }
    }

    public static final class b implements y.c {
        final /* synthetic */ com.yy.hiyo.im.session.viewmodel.a a;
        final /* synthetic */ c b;

        b(com.yy.hiyo.im.session.viewmodel.a r1, c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r3, @Nullable ChannelDetailInfo r4) {
            if (r4 == null) goto L5;
            com.yy.hiyo.im.session.viewmodel.a r5 = this.a;
            c r0 = this.b;
            String r6 = r4.baseInfo.name;
            Intrinsics.checkNotNullExpressionValue(r6, "it.baseInfo.name");
            r5.p(r6);
            r0.t().l.setText(r5.h());
            return;
        }
    }

    static {
        c = new a(null);
    }

    public c(@NotNull l0 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        super(r4.b());
        this.b = r4;
        YYTextView r0 = r4.j;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvPlugin");
        com.yy.weight.extensions.k.H(r0);
        YYTextView r1 = r4.j;
        FontUtils.FontType r2 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r1, FontUtils.b(r2));
        FontUtils.d(r4.l, FontUtils.b(r2));
        FontUtils.d(r4.k, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        r4.i.setGravity(8388611);
    }

    public static /* synthetic */ int s(com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e r0, com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e r1) {
        return w(r0, r1);
    }

    private final void v(int r7, String r8) {
        r.z(RoomRecordHolderDrawableHelperKt.u(), new com.yy.hiyo.im.session.ui.window.a());
        Iterator<T> r0 = RoomRecordHolderDrawableHelperKt.u().iterator();
    L4:
        if (r0.hasNext() == false) goto L20;
        Object r1 = r0.next();
        com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e r2 = (com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e) r1;
        boolean r4 = true;
        if (r2.a().length() <= 0) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L13;
        if (Intrinsics.c(r2.a(), r8) == false) goto L13;
    L18:
        if (r4 == false) goto L4;
    L21:
        com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e r5 = (com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e) r1;
        if (r5 != null) goto L24;
        r5 = RoomRecordHolderDrawableHelperKt.j();
    L24:
        this.b.j.setText(p1.b(x0.k(r5.d())));
        this.b.j.setTextColor(com.yy.base.utils.i.e(r5.e()));
        DyResLoader.a.f(this.b.c, r5.b());
        return;
    L13:
        if (r2.c() > 0) goto L15;
    L17:
        r4 = false;
        goto L18
    L15:
        if (r2.c() != r7) goto L17;
    L8:
        r3 = false;
        goto L9
    L20:
        r1 = null;
        goto L21
    }

    private static final int w(com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e r3, com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e r4) {
        boolean r2 = false;
        if (r3.a().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L13;
        if (r4.a().length() <= 0) goto L10;
        boolean r1 = true;
    L11:
        if (r1 == false) goto L13;
    L22:
        return 0;
    L10:
        r1 = false;
    L13:
        if (r3.a().length() != 0) goto L15;
        boolean r5 = true;
    L16:
        if (r5 == false) goto L24;
        if (r4.a().length() != 0) goto L20;
        boolean r6 = true;
    L21:
        if (r6 == false) goto L24;
    L20:
        r6 = false;
    L24:
        if (r3.a().length() <= 0) goto L26;
        r2 = true;
    L26:
        if (r2 == false) goto L29;
        return -1;
    L29:
        return 1;
    L15:
        r5 = false;
        goto L16
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        this.b.h.I();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.b.h;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.appbase.c.i;
        Intrinsics.checkNotNullExpressionValue(r2, "svga_common_in_room");
        r0.m(r1, r2, true);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.im.session.viewmodel.a r1) {
        u(r1);
    }

    @NotNull
    public final l0 t() {
        return this.b;
    }

    public void u(@NotNull com.yy.hiyo.im.session.viewmodel.a r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.b.i.setText(r6.d());
        this.b.l.setText(r6.h());
        String r0 = r6.a();
        com.yy.base.imageloader.g.D(this.b.d, r0, CommonExtensionsKt.d(54).intValue(), CommonExtensionsKt.d(54).intValue(), R.drawable.icon_avatar_default_female);
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.b.h;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.appbase.c.i;
        Intrinsics.checkNotNullExpressionValue(r3, "svga_common_in_room");
        boolean r4 = true;
        r1.m(r2, r3, true);
        if (r6.h().length() == 0) goto L6;
        r4 = false;
    L6:
        if (r4 == false) goto L8;
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r6.b()).x().zb(new b(r6, this));
    L8:
        this.b.k.setText(String.valueOf(r6.e()));
        this.b.l.setText(r6.h());
        if (r6.g() <= 0) goto L12;
        v(r6.g(), r6.f());
        return;
    }
}
