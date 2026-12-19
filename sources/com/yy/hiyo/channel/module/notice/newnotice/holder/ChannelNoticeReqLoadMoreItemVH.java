package com.yy.hiyo.channel.module.notice.newnotice.holder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.databinding.f0;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelNoticeReqLoadMoreItemVH extends BaseVH<b> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final f0 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.notice.newnotice.holder.ChannelNoticeReqLoadMoreItemVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1424a extends BaseItemBinder<b, ChannelNoticeReqLoadMoreItemVH> {
            final /* synthetic */ Function0<Unit> b;

            C1424a(Function0<Unit> r1) {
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
            protected ChannelNoticeReqLoadMoreItemVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                f0 r8 = f0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new ChannelNoticeReqLoadMoreItemVH(r8, this.b);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = f0.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<b, ChannelNoticeReqLoadMoreItemVH> a(@NotNull Function0<Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "cb");
            return new C1424a(r2);
        }
    }

    public static final class b {
        public b() {
        }
    }

    static {
        f = new a(null);
    }

    public ChannelNoticeReqLoadMoreItemVH(@NotNull f0 r10, @NotNull final Function0<Unit> r11) {
        Intrinsics.checkNotNullParameter(r10, "binding");
        Intrinsics.checkNotNullParameter(r11, "cb");
        YYLinearLayout r0 = r10.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r10;
        k.k(this.itemView, 0, new AnonymousClass1(r11), 1, null);
    }
}
