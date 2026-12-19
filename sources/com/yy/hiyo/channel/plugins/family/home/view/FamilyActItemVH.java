package com.yy.hiyo.channel.plugins.family.home.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyActItemVH extends BaseVH<com.yy.hiyo.cactivity.base.bean.a> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.databinding.c d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.family.home.view.FamilyActItemVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1573a extends BaseItemBinder<com.yy.hiyo.cactivity.base.bean.a, FamilyActItemVH> {
            final /* synthetic */ Function0<Boolean> b;

            C1573a(Function0<Boolean> r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                q((FamilyActItemVH) r1, (com.yy.hiyo.cactivity.base.bean.a) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.cactivity.base.bean.a r2) {
                q((FamilyActItemVH) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            protected void q(@NotNull FamilyActItemVH r3, @NotNull com.yy.hiyo.cactivity.base.bean.a r4) {
                Intrinsics.checkNotNullParameter(r3, "holder");
                Intrinsics.checkNotNullParameter(r4, "item");
                super.l(r3, r4);
                if (this.b.invoke().booleanValue() == false) goto L9;
                YYConstraintLayout r5 = FamilyActItemVH.x(r3).b();
                Intrinsics.checkNotNullExpressionValue(r5, "holder.binding.root");
                ViewGroup.LayoutParams r6 = r5.getLayoutParams();
                if (r6 == null) goto L8;
                r6.width = a1.f().m() - CommonExtensionsKt.d(30).intValue();
                r5.setLayoutParams(r6);
                return;
            L8:
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }

            @NotNull
            protected FamilyActItemVH r(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.plugins.family.databinding.c r8 = com.yy.hiyo.channel.plugins.family.databinding.c.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…yActItemBinding::inflate)");
                return new FamilyActItemVH(r8);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.yy.hiyo.channel.plugins.family.databinding.c.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.cactivity.base.bean.a, ?> a(@NotNull Function0<Boolean> r2) {
            Intrinsics.checkNotNullParameter(r2, "justOne");
            return new C1573a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public FamilyActItemVH(@NotNull com.yy.hiyo.channel.plugins.family.databinding.c r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        YYTextView r5 = r4.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvNum");
        com.yy.weight.extensions.k.H(r5);
    }

    public static /* synthetic */ void w(com.yy.hiyo.cactivity.base.bean.a r0, View r1) {
        z(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.family.databinding.c x(FamilyActItemVH r0) {
        return r0.d;
    }

    private static final void z(com.yy.hiyo.cactivity.base.bean.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$actItem");
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG().b(r1.a(), ActItemSource.Family.getValue());
        com.yy.hiyo.channel.plugins.family.base.g.a.r();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.cactivity.base.bean.a) r1);
    }

    public void y(@NotNull final com.yy.hiyo.cactivity.base.bean.a r5) {
        Intrinsics.checkNotNullParameter(r5, "actItem");
        super.setData(r5);
        com.yy.base.imageloader.g.C(this.d.c, r5.e(), 108, 60);
        this.d.f.setText(r5.n());
        this.d.d.r3(r5.l(), r5.k());
        this.d.d.s3();
        this.d.g.setText(String.valueOf(r5.b()));
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).Q().a(r5.m(), new AnonymousClass1(this, r5));
        this.d.b().setOnClickListener(new b(r5));
    }
}
