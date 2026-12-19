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

/* JADX INFO: loaded from: classes9.dex */
public class BigEmojiReceiveHolder extends BaseEmojiHolder {
    private HeadFrameImageView ivAvatar;
    private YYTextView tvTime;

    class a implements View.OnClickListener {
        final /* synthetic */ BigEmojiReceiveHolder a;

        a(BigEmojiReceiveHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            if ((r5.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L5;
            return;
        L5:
            if (this.a.getEventCallback() == null) goto L9;
            this.a.getEventCallback().D(((com.yy.im.model.a) r5.getTag(R.id.chat_message_data)).a.getUid(), 8);
            return;
        }
    }

    class b implements View.OnLongClickListener {
        final /* synthetic */ BigEmojiReceiveHolder a;

        b(BigEmojiReceiveHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View r3) {
            if ((r3.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L5;
            return false;
        L5:
            if (this.a.getEventCallback() == null) goto L11;
            this.a.getEventCallback().m((com.yy.im.model.a) r3.getTag(R.id.chat_message_data), r3);
            return true;
        L11:
            return true;
        }
    }

    class c extends BaseItemBinder<com.yy.im.model.a, BigEmojiReceiveHolder> {
        final /* synthetic */ com.yy.hiyo.mvp.base.h b;

        c(com.yy.hiyo.mvp.base.h r1) {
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
        protected BigEmojiReceiveHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new BigEmojiReceiveHolder(r4.inflate(R.layout.item_receive_big_emoji, r5, false), this.b);
        }
    }

    public BigEmojiReceiveHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.tvTime = (YYTextView) r1.findViewById(R.id.tv_time);
        HeadFrameImageView r3 = (HeadFrameImageView) r1.findViewById(R.id.iv_user_avatar);
        this.ivAvatar = r3;
        r3.setOnClickListener(new a(this));
        this.svBigFace.setOnLongClickListener(new b(this));
    }

    public static BaseItemBinder<com.yy.im.model.a, BigEmojiReceiveHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new c(r1);
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onOtherHeadFrameTypeUpdate(com.yy.base.event.kvo.b r4) {
        if (this.ivAvatar == null) goto L6;
        int r5 = (int) ((HeadFrameType) r4.t()).headFrameType;
        this.ivAvatar.setHeadFrame(((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).JD(r5));
        return;
    }

    @Override // com.yy.im.module.room.holder.BaseEmojiHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.im.module.room.holder.BaseEmojiHolder
    public void setData(com.yy.im.model.a r6) {
        super.setData(r6);
        if (r6.a.getUid() != 10) goto L5;
    L8:
        this.ivAvatar.getCircleImageView().setImageResource(R.drawable.icon_public_msg_avatar);
    L9:
        HeadFrameType r0 = getOtherHeadFrameType();
        if (r0 == null) goto L12;
        com.yy.base.event.kvo.a.a(r0, this, "onOtherHeadFrameTypeUpdate");
    L12:
        setFormatTimeInfo(this.tvTime, r6);
        this.ivAvatar.setTag(R.id.chat_message_data, r6);
        return;
    L5:
        if (r6.a.getUid() == 14) goto L8;
        showAvatar(this.ivAvatar.getCircleImageView(), getUserInfo(r6.a.getUid()));
        goto L9
    }

    @Override // com.yy.im.module.room.holder.BaseEmojiHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
