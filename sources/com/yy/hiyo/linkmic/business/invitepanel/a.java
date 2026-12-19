package com.yy.hiyo.linkmic.business.invitepanel;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends BaseItemBinder.ViewHolder<com.yy.hiyo.linkmic.data.entity.f> {

    @NotNull
    public static final C2018a b = null;

    /* JADX INFO: renamed from: com.yy.hiyo.linkmic.business.invitepanel.a$a, reason: collision with other inner class name */
    public static final class C2018a {

        /* JADX INFO: renamed from: com.yy.hiyo.linkmic.business.invitepanel.a$a$a, reason: collision with other inner class name */
        public static final class C2019a extends BaseItemBinder<com.yy.hiyo.linkmic.data.entity.f, a> {
            final /* synthetic */ b b;
            final /* synthetic */ String c;

            C2019a(b r1, String r2) {
                this.b = r1;
                this.c = r2;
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
            protected a q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_mic_link_empty, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new a(r5, this.b, this.c);
            }
        }

        private C2018a() {
        }

        public /* synthetic */ C2018a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.linkmic.data.entity.f, a> a(@NotNull b r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "clickListener");
            Intrinsics.checkNotNullParameter(r3, "tabType");
            return new C2019a(r2, r3);
        }
    }

    static {
        b = new C2018a(null);
    }

    public a(@NotNull View r2, @NotNull b r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "item");
        Intrinsics.checkNotNullParameter(r3, "listener");
        Intrinsics.checkNotNullParameter(r4, "tabType");
        super(r2);
    }
}
