package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.module.recommend.databinding.r1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ECategory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class p0 extends BaseVH<com.yy.appbase.recommend.bean.c> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final r1 d;

    @NotNull
    private ArrayList<RecycleImageView> f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.p0$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1523a extends BaseItemBinder<com.yy.appbase.recommend.bean.c, p0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1523a(com.yy.appbase.common.event.c r1) {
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
            protected p0 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                r1 r8 = r1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                p0 r9 = new p0(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = r1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.c, p0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1523a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public p0(@NotNull r1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = new ArrayList(3);
        this.itemView.setOnClickListener(new o0(this));
        YYTextView r1 = r4.j;
        if (r1 == null) goto L5;
        com.yy.weight.extensions.k.H(r1);
    L5:
        this.f.add(r4.c);
        this.f.add(r4.d);
        this.f.add(r4.f);
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(p0 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(p0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.c r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.m(r5), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.appbase.recommend.bean.c) r1);
    }

    public void y(@NotNull com.yy.appbase.recommend.bean.c r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        int r1 = 0;
        if (r9.getChannelAvatar().length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        this.d.g.setImageResource(R.drawable.icon_default_photo);
    L10:
        this.d.i.setText(r9.getName());
        YYTextView r2 = this.d.j;
        if (r9.getCmemberJoined() <= 1000) goto L13;
        StringBuilder r3 = new StringBuilder();
        r3.append((int) (r9.getCmemberJoined() / ((long) 1000)));
        r3.append('k');
        String r4 = r3.toString();
    L14:
        r2.setText(r4);
        YYTextView r5 = this.d.j;
        int r6 = r9.getTabCatId();
        int r7 = ECategory.EChat.getValue();
        int r8 = R.color.color_38d08d;
        if (r6 != r7) goto L18;
    L26:
        r5.setBackgroundResource(r8);
        Iterator<T> r10 = this.f.iterator();
    L28:
        if (r10.hasNext() == false) goto L39;
        Object r11 = r10.next();
        int r12 = r1 + 1;
        if (r1 >= 0) goto L32;
        kotlin.collections.r.v();
    L32:
        RecycleImageView r13 = (RecycleImageView) r11;
        String r14 = (String) kotlin.collections.r.k0(r9.getCmemberAvatars(), r1);
        if (r14 == null) goto L35;
        com.yy.weight.extensions.k.Y(r13);
        com.yy.base.imageloader.g.K(r13, r14, R.drawable.icon_default_photo);
        Unit r15 = Unit.a;
    L36:
        if (r15 != null) goto L38;
        com.yy.weight.extensions.k.E(r13);
    L38:
        r1 = r12;
        goto L28
    L35:
        r15 = null;
        goto L36
    L39:
        return;
    L18:
        if (r6 != ECategory.EPickMe.getValue()) goto L21;
        r8 = R.color.color_ff85a5;
        goto L26
    L21:
        if (r6 != ECategory.EKTV.getValue()) goto L24;
        r8 = R.color.color_42bcff;
        goto L26
    L24:
        if (r6 != ECategory.EGame.getValue()) goto L26;
        r8 = R.color.color_ffb717;
        goto L26
    L13:
        r4 = String.valueOf(r9.getCmemberJoined());
        goto L14
    L9:
        com.yy.base.imageloader.g.K(this.d.g, r9.getChannelAvatar() + x1.s(75), R.drawable.icon_default_photo);
        goto L10
    L5:
        r0 = false;
        goto L7
    }
}
