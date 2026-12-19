package com.yy.hiyo.relation.findfriend.v2.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.relation.findfriend.v2.data.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SearchFriendViewHolder extends BaseItemBinder.ViewHolder<k> {

    @NotNull
    public static final a b = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.SearchFriendViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2287a extends BaseItemBinder<k, SearchFriendViewHolder> {
            C2287a() {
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
            protected SearchFriendViewHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_find_friend_search_friend, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…ch_friend, parent, false)");
                return new SearchFriendViewHolder(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<k, SearchFriendViewHolder> a() {
            return new C2287a();
        }
    }

    static {
        b = new a(null);
    }

    public SearchFriendViewHolder(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8);
        com.yy.weight.extensions.k.k(r8, 0, AnonymousClass1.INSTANCE, 1, null);
    }
}
