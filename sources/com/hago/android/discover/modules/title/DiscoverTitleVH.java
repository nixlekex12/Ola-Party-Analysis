package com.hago.android.discover.modules.title;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.hago.android.discover.data.DiscoverModuleType;
import com.hago.android.discover.data.l;
import com.hago.android.discover.databinding.p;
import com.hago.android.discover.f;
import com.hago.android.discover.o;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.framework.extension.c;
import com.yy.hiyo.cactivity.base.service.d;
import com.yy.hiyo.cactivity.base.service.g;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DiscoverTitleVH extends BaseItemBinder.ViewHolder<l> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final p b;

    public static final class a {

        /* JADX INFO: renamed from: com.hago.android.discover.modules.title.DiscoverTitleVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0410a extends BaseItemBinder<l, DiscoverTitleVH> {
            C0410a() {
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
            protected DiscoverTitleVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                p r8 = p.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…verTitleBinding::inflate)");
                return new DiscoverTitleVH(r8);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = p.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<l, DiscoverTitleVH> a() {
            return new C0410a();
        }
    }

    static {
        c = new a(null);
    }

    public DiscoverTitleVH(@NotNull p r2) {
        Intrinsics.checkNotNullParameter(r2, "viewBinding");
        super(r2.b());
        this.b = r2;
    }

    public static final /* synthetic */ void s(DiscoverTitleVH r0) {
        r0.u();
    }

    private final void t() {
        v.r().d(f.a.b(), -1, -1, getData().a());
        o.a.o(getData().a().ordinal());
    }

    private final void u() {
        if (getData().a() != DiscoverModuleType.ACTIVITY) goto L5;
        g.a.b(((d) ServiceManagerProxy.getService(d.class)).kk(), null, 1, null);
        com.yy.hiyo.cactivity.base.report.a.f(com.yy.hiyo.cactivity.base.report.a.a, "discover_activity_hall_enter_click", null, null, 4, null);
        return;
    L5:
        t();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(l r1) {
        v(r1);
    }

    public void v(@NotNull l r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        this.b.c.setText(x0.k(r7.c()));
        this.b.b.setText(x0.k(r7.b()));
        k.k(this.b.b, 0, new AnonymousClass1(this), 1, null);
    }
}
