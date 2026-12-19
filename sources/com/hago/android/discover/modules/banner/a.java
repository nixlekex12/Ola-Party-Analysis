package com.hago.android.discover.modules.banner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.hago.android.discover.data.DiscoverBannerBlockData;
import com.hago.android.discover.databinding.f;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends BaseItemBinder.ViewHolder<DiscoverBannerBlockData> {

    @NotNull
    public static final C0391a f = null;

    @NotNull
    private final f b;

    @Nullable
    private b c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    /* JADX INFO: renamed from: com.hago.android.discover.modules.banner.a$a, reason: collision with other inner class name */
    public static final class C0391a {

        /* JADX INFO: renamed from: com.hago.android.discover.modules.banner.a$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0392a extends BaseItemBinder<DiscoverBannerBlockData, a> {
            C0392a() {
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
                f r8 = f.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…nerBlockBinding::inflate)");
                return new a(r8);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = f.c(r9, r6, false);
                goto L7
            }
        }

        private C0391a() {
        }

        public /* synthetic */ C0391a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<DiscoverBannerBlockData, a> a() {
            return new C0392a();
        }
    }

    static {
        f = new C0391a(null);
    }

    public a(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "viewBinding");
        super(r2.b());
        this.b = r2;
        this.d = new com.yy.base.event.kvo.helper.a(this);
    }

    @KvoMethodAnnotation(name = "discover_banner", sourceClass = DiscoverBannerBlockData.class)
    public final void onBannerChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        com.yy.base.event.kvo.list.a r5 = (com.yy.base.event.kvo.list.a) r4.o();
        if (r5 != null) goto L5;
    L8:
        boolean r0 = true;
    L10:
        if (r0 == true) goto L12;
        YYFrameLayout r1 = this.b.b();
        Intrinsics.checkNotNullExpressionValue(r1, "viewBinding.root");
        k.Y(r1);
        if (this.c != null) goto L18;
        Context r2 = this.b.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "viewBinding.root.context");
        this.c = new b(r2);
        this.b.b().addView(this.c);
    L18:
        b r3 = this.c;
        if (r3 == null) goto L23;
        r3.setData(r5);
        return;
    L23:
        return;
    L12:
        if (this.c == null) goto L14;
        this.b.b().removeAllViews();
    L14:
        YYFrameLayout r6 = this.b.b();
        Intrinsics.checkNotNullExpressionValue(r6, "viewBinding.root");
        k.E(r6);
        return;
    L5:
        if (r5.isEmpty() == true) goto L8;
        r0 = false;
        goto L10
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        this.d.d(getData());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.d.a();
    }
}
