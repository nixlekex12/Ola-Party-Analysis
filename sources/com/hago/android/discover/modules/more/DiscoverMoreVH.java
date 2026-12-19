package com.hago.android.discover.modules.more;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.hago.android.discover.data.f;
import com.hago.android.discover.databinding.j;
import com.hago.android.discover.o;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.framework.core.v;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DiscoverMoreVH extends BaseItemBinder.ViewHolder<f> {

    @NotNull
    public static final a b = null;

    public static final class a {

        /* JADX INFO: renamed from: com.hago.android.discover.modules.more.DiscoverMoreVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0399a extends BaseItemBinder<f, DiscoverMoreVH> {
            C0399a() {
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
            protected DiscoverMoreVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                j r8 = j.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…overMoreBinding::inflate)");
                return new DiscoverMoreVH(r8);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = j.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<f, DiscoverMoreVH> a() {
            return new C0399a();
        }
    }

    static {
        b = new a(null);
    }

    public DiscoverMoreVH(@NotNull j r8) {
        Intrinsics.checkNotNullParameter(r8, "viewBinding");
        super(r8.b());
        k.k(r8.b(), 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ void s(DiscoverMoreVH r0) {
        r0.t();
    }

    private final void t() {
        v.r().d(com.hago.android.discover.f.a.b(), -1, -1, getData().a());
        o.a.o(getData().a().ordinal());
    }
}
