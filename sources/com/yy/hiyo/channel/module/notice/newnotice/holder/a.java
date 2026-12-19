package com.yy.hiyo.channel.module.notice.newnotice.holder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.databinding.j0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends BaseVH<b> {

    @NotNull
    public static final C1426a f = null;

    @NotNull
    private final j0 d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.notice.newnotice.holder.a$a, reason: collision with other inner class name */
    public static final class C1426a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.notice.newnotice.holder.a$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1427a extends BaseItemBinder<b, a> {
            C1427a() {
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
            protected a q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                j0 r8 = j0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new a(r8);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = j0.c(r9, r6, false);
                goto L7
            }
        }

        private C1426a() {
        }

        public /* synthetic */ C1426a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<b, a> a() {
            return new C1427a();
        }
    }

    public static final class b {

        @NotNull
        private final String a;
        private final boolean b;

        public b(@NotNull String r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.a = r2;
            this.b = r3;
        }

        public /* synthetic */ b(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 2) == 0) goto L5;
            r2 = true;
        L5:
            this(r1, r2);
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        public final boolean b() {
            return this.b;
        }
    }

    static {
        f = new C1426a(null);
    }

    public a(@NotNull j0 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYLinearLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((b) r1);
    }

    public void w(@NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.d.c.setText(r3.a());
        if (r3.b() == false) goto L5;
        YYView r4 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.topSpace");
        k.Y(r4);
        return;
    L5:
        YYView r5 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.topSpace");
        k.E(r5);
    }
}
