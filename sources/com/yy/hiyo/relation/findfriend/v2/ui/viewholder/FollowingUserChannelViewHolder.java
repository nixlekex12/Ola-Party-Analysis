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
public final class FollowingUserChannelViewHolder extends BaseFindFriendChannelViewHolder<com.yy.hiyo.relation.findfriend.v2.data.a.C2285a> {

    @NotNull
    public static final a i = null;
    private final YYTextView h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.FollowingUserChannelViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2289a extends BaseItemBinder<com.yy.hiyo.relation.findfriend.v2.data.a.C2285a, FollowingUserChannelViewHolder> {
            C2289a() {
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
            protected FollowingUserChannelViewHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_find_friend_channel_friend, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…el_friend, parent, false)");
                return new FollowingUserChannelViewHolder(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.relation.findfriend.v2.data.a.C2285a, FollowingUserChannelViewHolder> a() {
            return new C2289a();
        }
    }

    static {
        i = new a(null);
    }

    public FollowingUserChannelViewHolder(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7);
        YYTextView r0 = (YYTextView) r7.findViewById(R.id.tv_enter);
        this.h = r0;
        k.k(r0, 0, new AnonymousClass1(this), 1, null);
    }

    public void B(@NotNull com.yy.hiyo.relation.findfriend.v2.data.a.C2285a r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.y(r12);
        com.yy.hiyo.relation.findfriend.v2.a r1 = com.yy.hiyo.relation.findfriend.v2.a.a;
        int r2 = getAdapterPosition() + 1;
        long r3 = r12.n();
        boolean r5 = r12.c();
        boolean r6 = r12.a();
        boolean r7 = r12.b();
        boolean r8 = r12.d();
        if (Intrinsics.c(r12.m(), "radio_video") == false) goto L5;
        int r10 = 3;
    L6:
        r1.n(r2, r3, r5, r6, r7, r8, true, r10);
        return;
    L5:
        r10 = 2;
        goto L6
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.ui.viewholder.BaseFindFriendChannelViewHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((com.yy.hiyo.relation.findfriend.v2.data.a.C2285a) r1);
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.ui.viewholder.BaseFindFriendChannelViewHolder
    public /* bridge */ /* synthetic */ void y(com.yy.hiyo.relation.findfriend.v2.data.a r1) {
        B((com.yy.hiyo.relation.findfriend.v2.data.a.C2285a) r1);
    }
}
