package com.yy.hiyo.channel.paidlive;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends BaseItemBinder.a<com.yy.hiyo.channel.paidlive.a> {

    @NotNull
    public static final a d = null;

    @Nullable
    private final b b;

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.n c;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.paidlive.k$a$a, reason: collision with other inner class name */
        public static final class C1538a extends BaseItemBinder<com.yy.hiyo.channel.paidlive.a, k> {
            final /* synthetic */ b b;

            C1538a(b r1) {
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
            protected k q(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
                Intrinsics.checkNotNullParameter(r7, "inflater");
                Intrinsics.checkNotNullParameter(r8, "parent");
                return new k(r8, this.b, null, 4, null);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.paidlive.a, k> a(@Nullable b r2) {
            return new C1538a(r2);
        }
    }

    static {
        d = new a(null);
    }

    public k(@NotNull ViewGroup r2, @Nullable b r3, @NotNull com.yy.hiyo.channel.base.databinding.n r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r4, "binding");
        super(r4.b());
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ k(ViewGroup r1, b r2, com.yy.hiyo.channel.base.databinding.n r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = com.yy.hiyo.channel.base.databinding.n.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void v(k r0, com.yy.hiyo.channel.paidlive.a r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(k r0, com.yy.hiyo.channel.paidlive.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        b r3 = r0.b;
        if (r3 == null) goto L6;
        r3.l(r1);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.channel.paidlive.a) r1);
    }

    public void w(@NotNull final com.yy.hiyo.channel.paidlive.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.c.b.setText(String.valueOf(r3.b()));
        this.c.b.setSelected(r3.c());
        u(new j(this, r3));
    }
}
