package com.yy.hiyo.channel.component.invite.friend.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.component.invite.friend.data.m;
import com.yy.hiyo.channel.databinding.b1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends BaseItemBinder.ViewHolder<m> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final b1 b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.friend.viewholder.c$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1304a extends BaseItemBinder<m, c> {
            C1304a() {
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
            protected c q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                b1 r8 = b1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new c(r8);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = b1.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<m, c> a() {
            return new C1304a();
        }
    }

    static {
        c = new a(null);
    }

    public c(@NotNull b1 r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    public void s(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        YYTextView r0 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.listTitle");
        com.yy.weight.extensions.k.R(r0);
        this.b.b.setText(r3.a());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(m r1) {
        s(r1);
    }
}
