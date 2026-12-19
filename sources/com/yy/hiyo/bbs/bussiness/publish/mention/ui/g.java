package com.yy.hiyo.bbs.bussiness.publish.mention.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.x;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.databinding.d0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends BaseItemBinder.ViewHolder<com.yy.hiyo.bbs.bussiness.publish.mention.data.b> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final d0 b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.publish.mention.ui.g$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1116a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.publish.mention.data.b, g> {
            final /* synthetic */ com.yy.hiyo.bbs.bussiness.publish.mention.a b;

            C1116a(com.yy.hiyo.bbs.bussiness.publish.mention.a r1) {
                this.b = r1;
            }

            public static /* synthetic */ void q(com.yy.hiyo.bbs.bussiness.publish.mention.a r0, com.yy.hiyo.bbs.bussiness.publish.mention.data.b r1, View r2) {
                s(r0, r1, r2);
            }

            private static final void s(com.yy.hiyo.bbs.bussiness.publish.mention.a r2, com.yy.hiyo.bbs.bussiness.publish.mention.data.b r3, View r4) {
                Intrinsics.checkNotNullParameter(r3, "$item");
                if (r2 == null) goto L6;
                r2.ig(r3.d(), r3.b());
                return;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((g) r1, (com.yy.hiyo.bbs.bussiness.publish.mention.data.b) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.publish.mention.data.b r2) {
                r((g) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            protected void r(@NotNull g r4, @NotNull final com.yy.hiyo.bbs.bussiness.publish.mention.data.b r5) {
                Intrinsics.checkNotNullParameter(r4, "holder");
                Intrinsics.checkNotNullParameter(r5, "item");
                super.l(r4, r5);
                com.yy.base.imageloader.g.R(r4.s().b, r5.a() + x1.s(75), R.drawable.icon_avatar_default_male);
                r4.s().d.setText(x.b(r5.b(), 35));
                YYTextView r0 = r4.s().c;
                if (r5.c() == false) goto L5;
                int r1 = 0;
            L6:
                r0.setVisibility(r1);
                View r6 = r4.itemView;
                final com.yy.hiyo.bbs.bussiness.publish.mention.a r2 = this.b;
                r6.setOnClickListener(new f(r2, r5));
                return;
            L5:
                r1 = 8;
                goto L6
            }

            @NotNull
            protected g t(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                d0 r8 = d0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new g(r8);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = d0.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.publish.mention.data.b, g> a(@Nullable com.yy.hiyo.bbs.bussiness.publish.mention.a r2) {
            return new C1116a(r2);
        }
    }

    static {
        c = new a(null);
    }

    public g(@NotNull d0 r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    @NotNull
    public final d0 s() {
        return this.b;
    }
}
