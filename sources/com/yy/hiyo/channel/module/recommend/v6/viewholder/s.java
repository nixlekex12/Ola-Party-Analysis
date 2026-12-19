package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.weight.image.NiceImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class s extends com.yy.hiyo.channel.module.recommend.v2.viewholder.d<com.yy.appbase.recommend.bean.l> {

    @NotNull
    public static final a h = null;
    private static final String i = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.z0 f;

    @NotNull
    private final List<String> g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.s$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1524a extends BaseItemBinder<com.yy.appbase.recommend.bean.l, s> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1524a(com.yy.appbase.common.event.c r1) {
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
            protected s q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.z0 r8 = com.yy.hiyo.channel.module.recommend.databinding.z0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                s r9 = new s(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.z0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.l, s> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1524a(r2);
        }
    }

    static {
        h = new a(null);
        i = x1.s(75);
    }

    public s(@NotNull com.yy.hiyo.channel.module.recommend.databinding.z0 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.f = r3;
        this.g = new ArrayList();
        this.itemView.setOnClickListener(new r(this));
        YYTextView r4 = r3.m;
        if (r4 == null) goto L5;
        com.yy.weight.extensions.k.H(r4);
    L5:
        com.yy.weight.press.d.d(this.itemView, true);
    }

    private final void B(List<String> r7) {
        int r0 = r7.size();
        if (r0 != 1) goto L5;
        NiceImageView r1 = this.f.c;
        StringBuilder r2 = new StringBuilder();
        r2.append(r7.get(0));
        r2.append(i);
    L13:
        String r8 = r2.toString();
    L14:
        com.yy.base.imageloader.g.Q(r1, r8);
        return;
    L5:
        if (r0 != 2) goto L7;
        NiceImageView r3 = this.f.d;
        StringBuilder r4 = new StringBuilder();
        r4.append(r7.get(0));
        String r5 = i;
        r4.append(r5);
        com.yy.base.imageloader.g.Q(r3, r4.toString());
        r1 = this.f.f;
        r8 = r7.get(1) + r5;
        goto L14
    L7:
        if (r0 == 3) goto L9;
        NiceImageView r6 = this.f.h;
        StringBuilder r9 = new StringBuilder();
        r9.append(r7.get(0));
        String r10 = i;
        r9.append(r10);
        com.yy.base.imageloader.g.Q(r6, r9.toString());
        com.yy.base.imageloader.g.Q(this.f.j, r7.get(1) + r10);
        com.yy.base.imageloader.g.Q(this.f.i, r7.get(2) + r10);
        r1 = this.f.g;
        r2 = new StringBuilder();
        String r11 = r7.get(3);
    L10:
        r2.append(r11);
        r2.append(r10);
        goto L13
    L9:
        NiceImageView r12 = this.f.d;
        StringBuilder r13 = new StringBuilder();
        r13.append(r7.get(0));
        r10 = i;
        r13.append(r10);
        com.yy.base.imageloader.g.Q(r12, r13.toString());
        com.yy.base.imageloader.g.Q(this.f.j, r7.get(1) + r10);
        r1 = this.f.g;
        r2 = new StringBuilder();
        r11 = r7.get(2);
        goto L10
    }

    public static /* synthetic */ void x(s r0, View r1) {
        y(r0, r1);
    }

    private static final void y(s r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.l r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    public void A(@NotNull com.yy.appbase.recommend.bean.l r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.f.l.setText(r4.getName());
        this.g.clear();
        this.g.addAll(r4.getGirlsOnSeatAvatar());
        this.g.addAll(r4.getBoysOnSeatAvatar());
        if (this.g.size() == 0) goto L5;
    L7:
        this.f.m.setText(String.valueOf(r4.getPlayerNum()));
        z(this.g.size());
        B(this.g);
        return;
    L5:
        if (TextUtils.isEmpty(r4.getOwnerAvatar()) == true) goto L7;
        this.g.add(r4.getOwnerAvatar());
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((com.yy.appbase.recommend.bean.l) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
    }

    public final void z(int r8) {
        NiceImageView r0 = this.f.c;
        boolean r1 = true;
        int r2 = 8;
        if (r8 != 1) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        NiceImageView r3 = this.f.h;
        if (r8 < 4) goto L9;
        int r5 = 0;
    L10:
        r3.setVisibility(r5);
        NiceImageView r6 = this.f.j;
        if (r8 < 3) goto L13;
        int r7 = 0;
    L14:
        r6.setVisibility(r7);
        NiceImageView r9 = this.f.i;
        if (r8 < 4) goto L17;
        int r10 = 0;
    L18:
        r9.setVisibility(r10);
        NiceImageView r11 = this.f.g;
        if (r8 < 3) goto L21;
        int r12 = 0;
    L22:
        r11.setVisibility(r12);
        NiceImageView r13 = this.f.d;
        if (2 > r8) goto L26;
        if (r8 >= 4) goto L26;
    L27:
        if (r1 == false) goto L29;
        int r14 = 0;
    L30:
        r13.setVisibility(r14);
        NiceImageView r15 = this.f.f;
        if (r8 != 2) goto L33;
        r2 = 0;
    L33:
        r15.setVisibility(r2);
        return;
    L29:
        r14 = 8;
    L26:
        r1 = false;
        goto L27
    L21:
        r12 = 8;
        goto L22
    L17:
        r10 = 8;
        goto L18
    L13:
        r7 = 8;
        goto L14
    L9:
        r5 = 8;
        goto L10
    L5:
        r4 = 8;
        goto L6
    }
}
