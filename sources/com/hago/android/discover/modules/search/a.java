package com.hago.android.discover.modules.search;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.hago.android.discover.data.j;
import com.hago.android.discover.databinding.o;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.framework.extension.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends BaseItemBinder.ViewHolder<j> {

    @NotNull
    public static final C0407a b = null;

    /* JADX INFO: renamed from: com.hago.android.discover.modules.search.a$a, reason: collision with other inner class name */
    public static final class C0407a {

        /* JADX INFO: renamed from: com.hago.android.discover.modules.search.a$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0408a extends BaseItemBinder<j, a> {
            C0408a() {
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
                o r8 = o.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…erSearchBinding::inflate)");
                return new a(r8);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = o.c(r9, r6, false);
                goto L7
            }
        }

        private C0407a() {
        }

        public /* synthetic */ C0407a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<j, a> a() {
            return new C0408a();
        }
    }

    static {
        b = new C0407a(null);
    }

    public a(@NotNull o r2) {
        Intrinsics.checkNotNullParameter(r2, "viewBinding");
        super(r2.b());
    }
}
