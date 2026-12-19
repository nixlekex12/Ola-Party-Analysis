package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatFavorMessageHolder extends ChatBaseHolder implements View.OnClickListener, View.OnLongClickListener {
    private View contentView;
    private HeadFrameImageView ivAvatar;
    private ImageView ivFavor;
    private YYTextView tvTime;
    private YYTextView tvTxtMsg;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatFavorMessageHolder> {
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
        protected ChatFavorMessageHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatFavorMessageHolder(r4.inflate(R.layout.layout_item_im_chat_favor, r5, false), this.b);
        }
    }

    public ChatFavorMessageHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.ivAvatar = (HeadFrameImageView) r1.findViewById(R.id.iv_user_avatar);
        this.tvTxtMsg = (YYTextView) r1.findViewById(R.id.tv_txt_msg);
        this.tvTime = (YYTextView) r1.findViewById(R.id.tv_time);
        this.ivFavor = (ImageView) r1.findViewById(R.id.iv_favor);
        View r3 = r1.findViewById(R.id.content);
        this.contentView = r3;
        r3.setBackgroundResource(com.yy.im.l.a.c());
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatFavorMessageHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r5) {
        if ((r5.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L5;
        return;
    L5:
        if (getEventCallback() == null) goto L9;
        getEventCallback().D(((com.yy.im.model.a) r5.getTag(R.id.chat_message_data)).a.getUid(), 8);
        return;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View r3) {
        if ((r3.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L5;
        return false;
    L5:
        if (getEventCallback() == null) goto L11;
        getEventCallback().m((com.yy.im.model.a) r3.getTag(R.id.chat_message_data), r3);
        return true;
    L11:
        return true;
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onOtherHeadFrameTypeUpdate(com.yy.base.event.kvo.b r4) {
        if (this.ivAvatar == null) goto L6;
        int r5 = (int) ((HeadFrameType) r4.t()).headFrameType;
        this.ivAvatar.setHeadFrame(((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).JD(r5));
        return;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r5) {
        super.setData(r5);
        UserInfoKS r0 = getUserInfo(r5.a.getUid());
        showAvatar(this.ivAvatar.getCircleImageView(), r0);
        setFormatTimeInfo(this.tvTime, r5);
        ImMessageDBBean r1 = r5.a;
        this.ivAvatar.setTag(R.id.chat_message_data, r5);
        this.ivAvatar.setOnClickListener(this);
        if (r1.getMsgType() != 13) goto L7;
        this.tvTxtMsg.setText(R.string.team_game_flavor_msg);
        ImageView r2 = this.ivFavor;
        int r3 = R.drawable.result_im_like;
    L5:
        r2.setBackgroundResource(r3);
    L9:
        this.contentView.setTag(R.id.chat_message_data, r5);
        this.contentView.setOnLongClickListener(this);
        HeadFrameType r6 = getOtherHeadFrameType();
        if (r6 == null) goto L13;
        com.yy.base.event.kvo.a.a(r6, this, "onOtherHeadFrameTypeUpdate");
        return;
    L13:
        return;
    L7:
        if (r1.getMsgType() != 5) goto L9;
        this.tvTxtMsg.setText(R.string.like_profile_msg);
        r2 = this.ivFavor;
        r3 = R.drawable.ic_favor;
        goto L5
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
