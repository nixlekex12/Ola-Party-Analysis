package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatChallengeReceivedMessageHolder extends ChatChallengeMessageBaseHolder {
    private HeadFrameImageView ivAvatar;
    private LinearLayout llContent;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatChallengeReceivedMessageHolder> {
        final /* synthetic */ com.yy.hiyo.mvp.base.h b;

        a(com.yy.hiyo.mvp.base.h r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected ChatChallengeReceivedMessageHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatChallengeReceivedMessageHolder(r4.inflate(R.layout.im_item_challenge_card_received, r5, false), this.b);
        }
    }

    public ChatChallengeReceivedMessageHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.ivAvatar = (HeadFrameImageView) r1.findViewById(R.id.iv_user_avatar);
        LinearLayout r3 = (LinearLayout) r1.findViewById(R.id.content);
        this.llContent = r3;
        r3.setBackgroundResource(com.yy.im.l.a.c());
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatChallengeReceivedMessageHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onOtherHeadFrameTypeUpdate(com.yy.base.event.kvo.b r4) {
        if (this.ivAvatar == null) goto L6;
        int r5 = (int) ((HeadFrameType) r4.t()).headFrameType;
        this.ivAvatar.setHeadFrame(((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).JD(r5));
        return;
    }

    @Override // com.yy.im.module.room.holder.ChatChallengeMessageBaseHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.im.module.room.holder.ChatChallengeMessageBaseHolder
    public void setData(com.yy.im.model.a r3) {
        super.setData(r3);
        UserInfoKS r0 = getUserInfo(r3.a.getUid());
        showAvatar(this.ivAvatar.getCircleImageView(), r0);
        this.ivAvatar.setTag(R.id.chat_message_data, r3);
        this.ivAvatar.setOnClickListener(this);
        HeadFrameType r4 = getOtherHeadFrameType();
        if (r4 == null) goto L6;
        com.yy.base.event.kvo.a.a(r4, this, "onOtherHeadFrameTypeUpdate");
        return;
    }

    @Override // com.yy.im.module.room.holder.ChatChallengeMessageBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
