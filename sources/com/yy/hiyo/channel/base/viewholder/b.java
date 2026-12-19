package com.yy.hiyo.channel.base.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.p;
import com.yy.hiyo.channel.base.z;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseVH<z> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.g d;

    @Nullable
    private p f;

    @Nullable
    private Function1<? super z, Unit> g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.base.viewholder.b$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1224a extends BaseItemBinder<z, b> {
            final /* synthetic */ p b;
            final /* synthetic */ Function1<z, Unit> c;

            /* JADX WARN: Multi-variable type inference failed */
            C1224a(p r1, Function1<? super z, Unit> r2) {
                this.b = r1;
                this.c = r2;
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
            protected b q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.base.databinding.g r8 = com.yy.hiyo.channel.base.databinding.g.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                b r9 = new b(r8);
                p r10 = this.b;
                Function1<z, Unit> r0 = this.c;
                b.z(r9, r10);
                b.y(r9, r0);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r11 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
                r8 = com.yy.hiyo.channel.base.databinding.g.c(r11, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BaseItemBinder b(a r0, p r1, Function1 r2, int r3, Object r4) {
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            return r0.a(r1, r2);
        }

        @NotNull
        public final BaseItemBinder<z, b> a(@Nullable p r2, @Nullable Function1<? super z, Unit> r3) {
            return new C1224a(r2, r3);
        }
    }

    static {
        h = new a(null);
    }

    public b(@NotNull com.yy.hiyo.channel.base.databinding.g r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new com.yy.hiyo.channel.base.viewholder.a(this));
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(b r0, View r1) {
        x(r0, r1);
    }

    private static final void x(b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        p r3 = r1.f;
        if (r3 == null) goto L6;
        z r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
        return;
    }

    public static final /* synthetic */ void y(b r0, Function1 r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void z(b r0, p r1) {
        r0.f = r1;
    }

    public void A(@NotNull z r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        if (r7.e().mPluginData == null) goto L12;
        ChannelPluginData r0 = r7.e().mPluginData;
        if (r0 == null) goto L7;
        String r1 = r0.getPluginId();
    L9:
        if (Intrinsics.c(r1, "base") == true) goto L12;
        this.d.b.setVisibility(0);
        this.d.c.setVisibility(4);
        com.yy.base.imageloader.g.K(this.d.b, r7.a + x1.s(75), R.drawable.ico_default_channel_cover);
    L13:
        this.d.g.setText(r7.name);
        String r2 = r7.cvid;
        Intrinsics.checkNotNullExpressionValue(r2, "it.cvid");
        if (r2.length() <= 0) goto L16;
        boolean r3 = true;
    L18:
        if (r3 == false) goto L20;
        this.d.d.setText(x0.l(R.string.title_channel_id_pre, new Object[]{r7.cvid}));
    L22:
        if (r7.e().version != 0) goto L24;
        this.d.i.setVisibility(0);
    L26:
        if (r7.e().isFamily() == false) goto L28;
        this.d.h.setVisibility(0);
    L29:
        String r4 = r7.f();
        if (r4 == null) goto L32;
        this.d.k.setVisibility(0);
        this.d.k.setText(r4);
    L33:
        this.d.j.setCarouselFlag(r7.carouselType);
        Function1<? super z, Unit> r5 = this.g;
        if (r5 == null) goto L37;
        r5.invoke(r7);
        return;
    L37:
        return;
    L32:
        this.d.k.getVisibility();
        goto L33
    L28:
        this.d.h.setVisibility(8);
        goto L29
    L24:
        this.d.i.setVisibility(8);
        goto L26
    L20:
        this.d.d.setVisibility(8);
        goto L22
    L16:
        r3 = false;
        goto L18
    L7:
        r1 = null;
    L12:
        this.d.b.setVisibility(4);
        this.d.c.setVisibility(0);
        com.yy.hiyo.channel.base.utils.a r6 = com.yy.hiyo.channel.base.utils.a.a;
        int r8 = r7.e().version;
        String r9 = r7.e().channelAvatar;
        String r10 = r7.a;
        Intrinsics.checkNotNullExpressionValue(r10, "it.avatar");
        r6.c(r8, r9, r10, this.d.c);
        goto L13
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((z) r1);
    }
}
