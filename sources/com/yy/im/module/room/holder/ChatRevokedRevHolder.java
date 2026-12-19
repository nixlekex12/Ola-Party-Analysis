package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatRevokedRevHolder extends ChatBaseHolder implements View.OnClickListener {
    private HeadFrameImageView ivAvatar;
    private YYTextView tvTime;
    private YYTextView tvTxtMsg;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatRevokedRevHolder> {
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
        protected ChatRevokedRevHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatRevokedRevHolder(r4.inflate(R.layout.layout_item_im_chat_received_revoked, r5, false), this.b);
        }
    }

    public ChatRevokedRevHolder(View r2, com.yy.hiyo.mvp.base.h r3) {
        super(r2, r3);
        this.ivAvatar = (HeadFrameImageView) r2.findViewById(R.id.iv_user_avatar);
        YYTextView r4 = (YYTextView) r2.findViewById(R.id.tv_txt_msg);
        this.tvTxtMsg = r4;
        r4.setBackgroundResource(com.yy.im.l.a.c());
        this.tvTime = (YYTextView) r2.findViewById(R.id.tv_time);
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatRevokedRevHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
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

    public void setData(com.yy.im.model.a r4) {
        super.setData(r4);
        if (com.yy.hiyo.im.u.c(r4.a.getUid()) == false) goto L5;
        this.ivAvatar.getCircleImageView().setImageResource(com.yy.hiyo.im.u.b(r4.a.getUid()));
    L6:
        setFormatTimeInfo(this.tvTime, r4);
        this.ivAvatar.setTag(R.id.chat_message_data, r4);
        this.ivAvatar.setOnClickListener(this);
        this.tvTxtMsg.setVisibility(0);
        if (r4.a.getRevokeType() != 2) goto L9;
        YYTextView r5 = this.tvTxtMsg;
        int r0 = R.string.im_text_reported_revoke;
    L10:
        r5.setText(com.yy.base.utils.x0.k(r0));
        HeadFrameType r6 = getOtherHeadFrameType();
        if (r6 == null) goto L14;
        com.yy.base.event.kvo.a.a(r6, this, "onOtherHeadFrameTypeUpdate");
        return;
    L14:
        return;
    L9:
        r5 = this.tvTxtMsg;
        r0 = R.string.im_revoked_message_rev;
        goto L10
    L5:
        showAvatar(this.ivAvatar.getCircleImageView(), getUserInfo(r4.a.getUid()));
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
