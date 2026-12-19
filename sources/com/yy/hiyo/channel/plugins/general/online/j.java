package com.yy.hiyo.channel.plugins.general.online;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends BaseVH<h> {

    @NotNull
    public static final a d = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.general.online.j$a$a, reason: collision with other inner class name */
        public static final class C1580a extends BaseItemBinder<h, j> {
            final /* synthetic */ Function0<Unit> b;

            C1580a(Function0<Unit> r1) {
                this.b = r1;
            }

            public static /* synthetic */ void q(Function0 r0, View r1) {
                s(r0, r1);
            }

            private static final void s(Function0 r0, View r1) {
                Intrinsics.checkNotNullParameter(r0, "$itemClickListener");
                r0.invoke();
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            @NotNull
            protected j r(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                YYFrameLayout r7 = new YYFrameLayout(r6.getContext());
                r7.setLayoutParams(new ViewGroup.LayoutParams(CommonExtensionsKt.d(74).intValue(), CommonExtensionsKt.d(76).intValue()));
                YYImageView r0 = new YYImageView(r6.getContext());
                r0.setImageResource(R.drawable.ico_more_online);
                r0.setLayoutParams(new ViewGroup.LayoutParams(CommonExtensionsKt.d(50).intValue(), CommonExtensionsKt.d(50).intValue()));
                final Function0<Unit> r8 = this.b;
                r0.setOnClickListener(new i(r8));
                FrameLayout.LayoutParams r9 = new FrameLayout.LayoutParams(CommonExtensionsKt.d(50).intValue(), CommonExtensionsKt.d(50).intValue());
                r9.gravity = 17;
                Unit r1 = Unit.a;
                r7.addView(r0, r9);
                return new j(r7);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<h, j> a(@NotNull Function0<Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "itemClickListener");
            return new C1580a(r2);
        }
    }

    static {
        d = new a(null);
    }

    public j(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.N3();
    }
}
