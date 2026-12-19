package com.yy.hiyo.im.session.mychannel.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.im.session.mychannel.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends BaseItemBinder.ViewHolder<g> {

    @NotNull
    public static final C1960a b = null;

    /* JADX INFO: renamed from: com.yy.hiyo.im.session.mychannel.view.a$a, reason: collision with other inner class name */
    public static final class C1960a {

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.mychannel.view.a$a$a, reason: collision with other inner class name */
        public static final class C1961a extends BaseItemBinder<g, a> {
            C1961a() {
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
            protected a q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_channel_list_divider, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…t_divider, parent, false)");
                return new a(r6);
            }
        }

        private C1960a() {
        }

        public /* synthetic */ C1960a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<g, a> a() {
            return new C1961a();
        }
    }

    static {
        b = new C1960a(null);
    }

    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }
}
