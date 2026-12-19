package com.yy.hiyo.user.profile.base.modulelist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.user.databinding.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends BaseVH<com.yy.hiyo.user.profile.base.modulelist.a> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final f d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.base.modulelist.c$a$a, reason: collision with other inner class name */
        public static final class C2398a extends BaseItemBinder<com.yy.hiyo.user.profile.base.modulelist.a, c> {
            final /* synthetic */ Function1<com.yy.hiyo.user.profile.base.modulelist.a, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C2398a(Function1<? super com.yy.hiyo.user.profile.base.modulelist.a, Unit> r1) {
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
            protected c q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                f r4 = f.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new c(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.user.profile.base.modulelist.a, c> a(@Nullable Function1<? super com.yy.hiyo.user.profile.base.modulelist.a, Unit> r2) {
            return new C2398a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public c(@NotNull f r4, @Nullable final Function1<? super com.yy.hiyo.user.profile.base.modulelist.a, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYFrameLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        r4.b().setOnClickListener(new b(r5, this));
    }

    public static /* synthetic */ void w(Function1 r0, c r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(Function1 r0, c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r0 == null) goto L6;
        com.yy.hiyo.user.profile.base.modulelist.a r3 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        r0.invoke(r3);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.user.profile.base.modulelist.a) r1);
    }

    public void y(@NotNull com.yy.hiyo.user.profile.base.modulelist.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        g.C(this.d.b, r3.a(), 46, 46);
    }
}
