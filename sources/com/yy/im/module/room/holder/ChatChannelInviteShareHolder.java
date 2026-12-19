package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatChannelInviteShareHolder extends ChatBaseShareSmallHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final kotlin.j ivAvatar$delegate;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatChannelInviteShareHolder$a$a, reason: collision with other inner class name */
        public static final class C2573a extends BaseItemBinder<com.yy.im.model.a, ChatChannelInviteShareHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2573a(com.yy.hiyo.mvp.base.h r1) {
                this.b = r1;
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
            protected ChatChannelInviteShareHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_im_item_share_invite, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…                   false)");
                return new ChatChannelInviteShareHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, ChatChannelInviteShareHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2573a(r2);
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.d1.a {
        final /* synthetic */ ChatChannelInviteShareHolder a;
        final /* synthetic */ ImMessageDBBean b;

        b(ChatChannelInviteShareHolder r1, ImMessageDBBean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            this.a.enteJumpUrl(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void b(@Nullable String r1, int r2) {
            this.a.enteJumpUrl(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void c(@Nullable String r1, @Nullable String r2) {
            this.a.enteJumpUrl(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void d(@Nullable String r1, long r2) {
            this.a.enteJumpUrl(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void e(@Nullable String r1, @Nullable String r2) {
            this.a.enteJumpUrl(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void f(@Nullable String r1, long r2) {
            this.a.enteJumpUrl(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void g(@Nullable String r1, long r2) {
            this.a.enteJumpUrl(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void h(@Nullable String r1, long r2) {
            this.a.enteJumpUrl(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void i(@Nullable String r1, @Nullable String r2) {
            this.a.enteJumpUrl(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void j(@Nullable String r1, long r2) {
            this.a.enteJumpUrl(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void l(@Nullable String r1, long r2) {
            this.a.enteJumpUrl(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void m(@Nullable String r1, @Nullable ChannelUser r2) {
            this.a.enteJumpUrl(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void n(@Nullable String r1, @Nullable String r2) {
            this.a.enteJumpUrl(this.b);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatChannelInviteShareHolder(@NotNull final View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "baseRecyclerAdapter");
        super(r2, r3);
        this.ivAvatar$delegate = kotlin.k.b(new ChatChannelInviteShareHolder$ivAvatar$2(r2));
    }

    private final HeadFrameImageView getIvAvatar() {
        return (HeadFrameImageView) this.ivAvatar$delegate.getValue();
    }

    @Override // com.yy.im.module.room.holder.ChatBaseShareSmallHolder, android.view.View.OnClickListener
    public void onClick(@Nullable View r5) {
        super.onClick(r5);
        com.yy.im.model.a r6 = getChatMessageData();
        if (r6 == null) goto L22;
        ImMessageDBBean r7 = r6.a;
        if (r7 != null) goto L7;
        return;
    L7:
        if (com.yy.base.utils.r.e(r7.getSetId()) == false) goto L10;
    L8:
        enteJumpUrl(r7);
    L20:
        reportClickEvent(r7);
        return;
    L10:
        if (com.yy.base.utils.r.e(r7.getGameId()) == true) goto L8;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L20;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L20;
        com.yy.hiyo.channel.base.service.j r2 = r1.tm(r7.getGameId());
        if (r2 == null) goto L20;
        com.yy.hiyo.channel.base.service.d1 r3 = r2.t3();
        if (r3 == null) goto L20;
        r3.Hd(r7.getSetId(), true, new b(this, r7));
        goto L20
    }

    @Override // com.yy.im.module.room.holder.ChatBaseShareSmallHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseShareSmallHolder
    public void setData(@NotNull com.yy.im.model.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        ImMessageDBBean r0 = r3.a;
        if (r0 == null) goto L5;
        long r1 = r0.getUid();
    L6:
        UserInfoKS r2 = getUserInfo(r1);
        showAvatar(getIvAvatar().getCircleImageView(), r2);
        getIvAvatar().setTag(R.id.chat_message_data, r3);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.yy.im.module.room.holder.ChatBaseShareSmallHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
