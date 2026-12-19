package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.channel.module.recommend.multivideo.MultiVideoMatchView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MultiPlayerVideoMatchVH extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.i0> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final MultiVideoMatchView d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.MultiPlayerVideoMatchVH$a$a, reason: collision with other inner class name */
        public static final class C1453a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.i0, MultiPlayerVideoMatchVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1453a(com.yy.appbase.common.event.c r1) {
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
            protected MultiPlayerVideoMatchVH q(@NotNull LayoutInflater r8, @NotNull ViewGroup r9) {
                Intrinsics.checkNotNullParameter(r8, "inflater");
                Intrinsics.checkNotNullParameter(r9, "parent");
                Context r1 = r9.getContext();
                Intrinsics.checkNotNullExpressionValue(r1, "parent.context");
                MultiPlayerVideoMatchVH r10 = new MultiPlayerVideoMatchVH(new MultiVideoMatchView(r1, null, 0, 6, null));
                r10.v(this.b);
                return r10;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.i0, MultiPlayerVideoMatchVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1453a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public MultiPlayerVideoMatchVH(@NotNull MultiVideoMatchView r3) {
        Intrinsics.checkNotNullParameter(r3, "matchView");
        super(r3, null, 2, null);
        this.d = r3;
        r3.setOnGotoMatchClickListener(new AnonymousClass1(this));
    }

    public static final /* synthetic */ com.yy.appbase.common.event.b w(MultiPlayerVideoMatchVH r0) {
        return r0.t();
    }
}
