package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class ChannelInviteReceiverViewHolder extends AbstractChannelInviteViewHolder implements View.OnClickListener {

    @NotNull
    public static final a Companion = null;
    private final HeadFrameImageView avatarIv;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChannelInviteReceiverViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2569a extends BaseItemBinder<com.yy.im.model.a, ChannelInviteReceiverViewHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2569a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChannelInviteReceiverViewHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_channel_invite_receiver, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(\n      …                        )");
                return new ChannelInviteReceiverViewHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChannelInviteReceiverViewHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "mvpContext");
            return new C2569a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChannelInviteReceiverViewHolder(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super(r2, r3);
        this.avatarIv = (HeadFrameImageView) r2.findViewById(R.id.iv_avatar);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r4) {
        if (r4 == null) goto L4;
        Object r5 = r4.getTag(R.id.chat_message_data);
    L6:
        if ((r5 instanceof com.yy.im.model.a) == false) goto L11;
        com.yy.im.module.room.refactor.a r0 = getEventCallback();
        if (r0 == null) goto L12;
        r0.D(((com.yy.im.model.a) r5).a.getUid(), 8);
        return;
    L12:
        return;
    L11:
        return;
    L4:
        r5 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public final void onOtherHeadFrameTypeChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (this.avatarIv == null) goto L6;
        int r5 = (int) ((HeadFrameType) r4.t()).headFrameType;
        this.avatarIv.setHeadFrame(((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).JD(r5));
        return;
    }

    @Override // com.yy.im.module.room.holder.AbstractChannelInviteViewHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.im.module.room.holder.AbstractChannelInviteViewHolder
    public void setData(@NotNull com.yy.im.model.a r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        if (r6.a.getUid() != 10) goto L5;
    L8:
        this.avatarIv.getCircleImageView().setImageResource(R.drawable.icon_public_msg_avatar);
    L9:
        this.avatarIv.setTag(R.id.chat_message_data, r6);
        this.avatarIv.setOnClickListener(this);
        if (getOtherHeadFrameType() == null) goto L13;
        com.yy.base.event.kvo.a.a(getOtherHeadFrameType(), this, "onOtherHeadFrameTypeChanged");
        return;
    L13:
        return;
    L5:
        if (r6.a.getUid() == 14) goto L8;
        showAvatar(this.avatarIv.getCircleImageView(), getUserInfo(r6.a.getUid()));
        goto L9
    }

    @Override // com.yy.im.module.room.holder.AbstractChannelInviteViewHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
