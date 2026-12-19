package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class UnfollowUserChannelViewHolder extends BaseFindFriendChannelViewHolder<com.yy.hiyo.relation.findfriend.v2.data.a.b> {

    @NotNull
    public static final a j = null;
    private final YYTextView h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.UnfollowUserChannelViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2298a extends BaseItemBinder<com.yy.hiyo.relation.findfriend.v2.data.a.b, UnfollowUserChannelViewHolder> {
            C2298a() {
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
            protected UnfollowUserChannelViewHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_find_friend_unfollow_user_channel, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(\n      …lse\n                    )");
                return new UnfollowUserChannelViewHolder(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.relation.findfriend.v2.data.a.b, UnfollowUserChannelViewHolder> a() {
            return new C2298a();
        }
    }

    static {
        j = new a(null);
    }

    public UnfollowUserChannelViewHolder(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7);
        YYTextView r0 = (YYTextView) r7.findViewById(R.id.tv_follow);
        this.h = r0;
        this.i = new com.yy.base.event.kvo.helper.a(this);
        k.k(r0, 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ void B(UnfollowUserChannelViewHolder r0) {
        r0.C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void C() {
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L15;
        RelationInfo r2 = r1.zE(((com.yy.hiyo.relation.findfriend.v2.data.a.b) getData()).n());
        if (r2 != null) goto L8;
        return;
    L8:
        if (r2.isFollow() == false) goto L10;
        x();
        return;
    L10:
        com.yy.hiyo.relation.base.a r3 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r3 == null) goto L13;
        com.yy.hiyo.relation.base.a.C2277a.b(r3, r2.getUid(), EPath.PATH_FROM_PLAY_WITH_FRIENDS.getValue(), null, null, 12, null);
    L13:
        com.yy.hiyo.relation.findfriend.v2.a.a.f(((com.yy.hiyo.relation.findfriend.v2.data.a.b) getData()).n());
        return;
    }

    public void D(@NotNull com.yy.hiyo.relation.findfriend.v2.data.a.b r13) {
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.DATA);
        super.y(r13);
        com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r0 == null) goto L13;
        RelationInfo r1 = r0.zE(r13.n());
        if (r1 == null) goto L14;
        this.i.d(r1);
        com.yy.hiyo.relation.findfriend.v2.a r2 = com.yy.hiyo.relation.findfriend.v2.a.a;
        int r3 = getAdapterPosition() + 1;
        long r4 = r13.n();
        boolean r6 = r13.c();
        boolean r7 = r13.a();
        boolean r8 = r13.b();
        boolean r9 = r13.d();
        boolean r10 = r1.isFollow();
        if (Intrinsics.c(r13.m(), "radio_video") == false) goto L10;
        int r11 = 3;
    L11:
        r2.n(r3, r4, r6, r7, r8, r9, r10, r11);
        return;
    L10:
        r11 = 2;
        goto L11
    L14:
        return;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void onFollowStatusChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<RelationInfo>()");
        YYTextView r0 = this.h;
        if (((RelationInfo) r3).isFollow() == false) goto L5;
        int r4 = R.string.btn_find_friend_enter;
    L6:
        r0.setText(x0.k(r4));
        return;
    L5:
        r4 = R.string.string_follow;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.i.a();
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.ui.viewholder.BaseFindFriendChannelViewHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.hiyo.relation.findfriend.v2.data.a.b) r1);
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.ui.viewholder.BaseFindFriendChannelViewHolder
    public /* bridge */ /* synthetic */ void y(com.yy.hiyo.relation.findfriend.v2.data.a r1) {
        D((com.yy.hiyo.relation.findfriend.v2.data.a.b) r1);
    }
}
