package com.yy.hiyo.bbs.bussiness.tag.vh;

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
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c1 extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.i> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.w1 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.c1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1149a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.i, c1> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1149a(com.yy.appbase.common.event.c r1) {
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
            protected c1 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.w1 r8 = com.yy.hiyo.bbs.databinding.w1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                c1 r9 = new c1(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.w1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.i, c1> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1149a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public c1(@NotNull com.yy.hiyo.bbs.databinding.w1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new b1(this));
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(c1 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(c1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.bbs.bussiness.tag.bean.i r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.bbs.bussiness.tag.event.h(r5), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.appbase.common.event.b r0 = t();
        if (r0 == null) goto L6;
        com.yy.hiyo.bbs.bussiness.tag.bean.i r2 = getData();
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r0, new com.yy.hiyo.bbs.bussiness.tag.event.i(r2), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.bbs.bussiness.tag.bean.i) r1);
    }

    public void y(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.i r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        this.d.g.setText(r10.getName());
        int r1 = 0;
        if (r10.getChannelAvatar().length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        StringBuilder r2 = new StringBuilder();
        String r4 = r10.getOwnerAvatar();
    L10:
        r2.append(r4);
        r2.append(com.yy.base.utils.x1.s(75));
        com.yy.base.imageloader.g.R(this.d.f, r2.toString(), R.drawable.icon_default_photo);
        if (r10.getChannelOnlineCount() <= 1000) goto L15;
        YYTextView r3 = this.d.i;
        StringBuilder r5 = new StringBuilder();
        r5.append((int) (r10.getChannelOnlineCount() / ((long) 1000)));
        r5.append('k');
        String r6 = r5.toString();
    L13:
        r3.setText(r6);
        Iterator<T> r11 = r10.getAvatarList().iterator();
    L20:
        if (r11.hasNext() == false) goto L35;
        Object r7 = r11.next();
        int r8 = r1 + 1;
        if (r1 >= 0) goto L24;
        kotlin.collections.r.v();
    L24:
        String r9 = ((String) r7) + com.yy.base.utils.x1.s(75);
        if (r1 == 0) goto L32;
        if (r1 != 1) goto L28;
        CircleImageView r12 = this.d.c;
    L33:
        com.yy.base.imageloader.g.K(r12, r9, R.drawable.icon_avatar_default_female);
    L34:
        r1 = r8;
        goto L20
    L28:
        if (r1 != 2) goto L34;
        r12 = this.d.d;
        goto L33
    L32:
        r12 = this.d.b;
        goto L33
    L35:
        return;
    L15:
        if (r10.getChannelOnlineCount() != 0) goto L17;
        this.d.h.setVisibility(8);
    L17:
        r3 = this.d.i;
        r6 = String.valueOf(r10.getChannelOnlineCount());
        goto L13
    L9:
        r2 = new StringBuilder();
        r4 = r10.getChannelAvatar();
        goto L10
    L5:
        r0 = false;
        goto L7
    }
}
