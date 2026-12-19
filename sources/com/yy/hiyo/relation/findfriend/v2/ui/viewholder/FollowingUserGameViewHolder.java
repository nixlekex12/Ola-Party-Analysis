package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class FollowingUserGameViewHolder extends BaseFindFriendGameViewHolder<com.yy.hiyo.relation.findfriend.v2.data.b.a> {

    @NotNull
    public static final a g = null;
    private final YYTextView f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.FollowingUserGameViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2290a extends BaseItemBinder<com.yy.hiyo.relation.findfriend.v2.data.b.a, FollowingUserGameViewHolder> {
            C2290a() {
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
            protected FollowingUserGameViewHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_find_friend_following_user_game, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(\n      …lse\n                    )");
                return new FollowingUserGameViewHolder(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.relation.findfriend.v2.data.b.a, FollowingUserGameViewHolder> a() {
            return new C2290a();
        }
    }

    static {
        g = new a(null);
    }

    public FollowingUserGameViewHolder(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7);
        YYTextView r0 = (YYTextView) r7.findViewById(R.id.tv_play);
        this.f = r0;
        k.k(r0, 0, new AnonymousClass1(this), 1, null);
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.ui.viewholder.BaseFindFriendGameViewHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.relation.findfriend.v2.data.b.a) r1);
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.ui.viewholder.BaseFindFriendGameViewHolder
    public /* bridge */ /* synthetic */ void v(com.yy.hiyo.relation.findfriend.v2.data.b r1) {
        w((com.yy.hiyo.relation.findfriend.v2.data.b.a) r1);
    }

    public void w(@NotNull com.yy.hiyo.relation.findfriend.v2.data.b.a r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.v(r12);
        com.yy.hiyo.relation.findfriend.v2.a.a.n(getAdapterPosition() + 1, r12.l(), r12.c(), r12.a(), r12.b(), r12.d(), true, 4);
    }
}
