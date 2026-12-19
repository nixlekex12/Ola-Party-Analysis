package com.yy.hiyo.cactivity.create.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.cactivity.base.bean.Theme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseVH<Theme> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final ThemeItemView d;

    @Nullable
    private Function1<? super Theme, Unit> f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.cactivity.create.view.b$a$a, reason: collision with other inner class name */
        public static final class C1183a extends BaseItemBinder<Theme, b> {
            final /* synthetic */ Function1<Theme, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1183a(Function1<? super Theme, Unit> r1) {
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
            protected b q(@NotNull LayoutInflater r8, @NotNull ViewGroup r9) {
                Intrinsics.checkNotNullParameter(r8, "inflater");
                Intrinsics.checkNotNullParameter(r9, "parent");
                Context r1 = r9.getContext();
                Intrinsics.checkNotNullExpressionValue(r1, "parent.context");
                b r10 = new b(new ThemeItemView(r1, null, 0, 6, null));
                b.y(r10, this.b);
                return r10;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<Theme, b> a(@NotNull Function1<? super Theme, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "clickListener");
            return new C1183a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public b(@NotNull ThemeItemView r3) {
        Intrinsics.checkNotNullParameter(r3, "themeItemView");
        super(r3, null, 2, null);
        this.d = r3;
        r3.setOnClickListener(new com.yy.hiyo.cactivity.create.view.a(this));
    }

    public static /* synthetic */ void w(b r0, View r1) {
        x(r0, r1);
    }

    private static final void x(b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function1<? super Theme, Unit> r3 = r1.f;
        if (r3 == null) goto L6;
        Theme r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.invoke(r4);
        return;
    }

    public static final /* synthetic */ void y(b r0, Function1 r1) {
        r0.f = r1;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((Theme) r1);
    }

    public void z(@NotNull Theme r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.d.setData(r2);
    }
}
