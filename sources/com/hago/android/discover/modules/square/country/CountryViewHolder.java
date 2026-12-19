package com.hago.android.discover.modules.square.country;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.hago.android.discover.data.DiscoverCountryItem;
import com.hago.android.discover.databinding.e;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class CountryViewHolder extends BaseItemBinder.ViewHolder<DiscoverCountryItem> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final e b;

    public static final class a {

        /* JADX INFO: renamed from: com.hago.android.discover.modules.square.country.CountryViewHolder$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0409a extends BaseItemBinder<DiscoverCountryItem, CountryViewHolder> {
            final /* synthetic */ Function1<DiscoverCountryItem, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C0409a(Function1<? super DiscoverCountryItem, Unit> r1) {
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
            protected CountryViewHolder q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                e r8 = e.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…mCountryBinding::inflate)");
                return new CountryViewHolder(r8, this.b);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = e.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<DiscoverCountryItem, CountryViewHolder> a(@NotNull Function1<? super DiscoverCountryItem, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "onCountrySelected");
            return new C0409a(r2);
        }
    }

    static {
        c = new a(null);
    }

    public CountryViewHolder(@NotNull e r8, @NotNull final Function1<? super DiscoverCountryItem, Unit> r9) {
        Intrinsics.checkNotNullParameter(r8, "viewBinding");
        Intrinsics.checkNotNullParameter(r9, "onCountrySelected");
        super(r8.b());
        this.b = r8;
        k.k(r8.b(), 0, new AnonymousClass1(r9, this), 1, null);
    }

    public void s(@NotNull DiscoverCountryItem r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        g.D(this.b.b, r5.getCountryIcon(), 34, 34, R.drawable.icon_default_photo);
        this.b.c.setText(r5.getCountryName());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(DiscoverCountryItem r1) {
        s(r1);
    }
}
