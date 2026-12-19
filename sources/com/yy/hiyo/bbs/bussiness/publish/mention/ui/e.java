package com.yy.hiyo.bbs.bussiness.publish.mention.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.databinding.c0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends BaseItemBinder.ViewHolder<com.yy.hiyo.bbs.bussiness.publish.mention.data.a> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final c0 b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.publish.mention.ui.e$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1115a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.publish.mention.data.a, e> {
            final /* synthetic */ com.yy.hiyo.bbs.bussiness.publish.mention.a b;

            C1115a(com.yy.hiyo.bbs.bussiness.publish.mention.a r1) {
                this.b = r1;
            }

            public static /* synthetic */ void q(com.yy.hiyo.bbs.bussiness.publish.mention.data.a r0, e r1, com.yy.hiyo.bbs.bussiness.publish.mention.a r2, View r3) {
                s(r0, r1, r2, r3);
            }

            private static final void s(com.yy.hiyo.bbs.bussiness.publish.mention.data.a r0, e r1, com.yy.hiyo.bbs.bussiness.publish.mention.a r2, View r3) {
                Intrinsics.checkNotNullParameter(r0, "$item");
                Intrinsics.checkNotNullParameter(r1, "$holder");
                Integer r4 = r0.a();
                if (r4 != null) goto L6;
            L9:
                if (r2 == null) goto L12;
                r2.C4();
                return;
            L12:
                return;
            L6:
                if (r4.intValue() != 0) goto L9;
                ToastUtils.l(r1.itemView.getContext(), R.string.tips_mention_fans_zero);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((e) r1, (com.yy.hiyo.bbs.bussiness.publish.mention.data.a) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.publish.mention.data.a r2) {
                r((e) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            protected void r(@NotNull final e r5, @NotNull final com.yy.hiyo.bbs.bussiness.publish.mention.data.a r6) {
                Intrinsics.checkNotNullParameter(r5, "holder");
                Intrinsics.checkNotNullParameter(r6, "item");
                super.l(r5, r6);
                r5.s().b.setText(x0.l(R.string.title_mention_fans_count, new Object[]{r6.a()}));
                View r0 = r5.itemView;
                final com.yy.hiyo.bbs.bussiness.publish.mention.a r1 = this.b;
                r0.setOnClickListener(new d(r6, r5, r1));
            }

            @NotNull
            protected e t(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                c0 r8 = c0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new e(r8);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = c0.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.publish.mention.data.a, e> a(@Nullable com.yy.hiyo.bbs.bussiness.publish.mention.a r2) {
            return new C1115a(r2);
        }
    }

    static {
        c = new a(null);
    }

    public e(@NotNull c0 r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    @NotNull
    public final c0 s() {
        return this.b;
    }
}
