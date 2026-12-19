package com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.plugins.radio.lunmic.data.c> {

    @NotNull
    public static final a b = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs.p$a$a, reason: collision with other inner class name */
        public static final class C1634a extends BaseItemBinder<com.yy.hiyo.channel.plugins.radio.lunmic.data.c, p> {
            C1634a() {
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
            protected p q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_loop_mic_panel_tab_item_empty, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new p(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.plugins.radio.lunmic.data.c, p> a() {
            return new C1634a();
        }
    }

    static {
        b = new a(null);
    }

    public p(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        super(r2);
    }
}
