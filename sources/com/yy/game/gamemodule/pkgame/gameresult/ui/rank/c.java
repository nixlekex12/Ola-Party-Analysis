package com.yy.game.gamemodule.pkgame.gameresult.ui.rank;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.game.databinding.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends BaseVH<com.yy.game.gamemodule.pkgame.gameresult.ui.rank.a> {

    @NotNull
    public static final a f = null;

    @Nullable
    private Function0<Unit> d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.rank.c$a$a, reason: collision with other inner class name */
        public static final class C0907a extends BaseItemBinder<com.yy.game.gamemodule.pkgame.gameresult.ui.rank.a, c> {
            final /* synthetic */ Function0<Unit> b;

            C0907a(Function0<Unit> r1) {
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
                w r4 = w.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                c r5 = new c(r4);
                r5.y(this.b);
                return r5;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.game.gamemodule.pkgame.gameresult.ui.rank.a, c> a(@NotNull Function0<Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "clickListener");
            return new C0907a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public c(@NotNull w r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r4 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r4, "binding.root");
        super(r4, null, 2, null);
        this.itemView.setOnClickListener(new b(this));
    }

    public static /* synthetic */ void w(c r0, View r1) {
        x(r0, r1);
    }

    private static final void x(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.d;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.game.gamemodule.pkgame.gameresult.ui.rank.a) r1);
    }

    public final void y(@Nullable Function0<Unit> r1) {
        this.d = r1;
    }

    public void z(@NotNull com.yy.game.gamemodule.pkgame.gameresult.ui.rank.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
    }
}
