package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatChannelInviteSendHolder extends ChatBaseHolder implements View.OnClickListener {
    private View contentView;
    private YYTextView tvContent;
    private YYTextView tvTime;
    private YYTextView tvTxtMsg;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatChannelInviteSendHolder> {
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
        protected ChatChannelInviteSendHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatChannelInviteSendHolder(r4.inflate(R.layout.layout_item_im_channel_invite_send, r5, false), this.b);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ com.yy.im.model.a a;
        final /* synthetic */ ChatChannelInviteSendHolder b;

        b(ChatChannelInviteSendHolder r1, com.yy.im.model.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r9) {
            if (this.b.getEventCallback() == null) goto L6;
            this.b.getEventCallback().F(this.a.a.getRoomeId(), this.a.a.getRoomPwdToken(), false, this.a.a.getReserve2(), this.a.a.getUid(), this.a.a.getRoomSource());
            return;
        }
    }

    class c implements View.OnLongClickListener {
        final /* synthetic */ com.yy.im.model.a a;
        final /* synthetic */ ChatChannelInviteSendHolder b;

        c(ChatChannelInviteSendHolder r1, com.yy.im.model.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View r3) {
            if (this.b.getEventCallback() == null) goto L7;
            this.b.getEventCallback().G(r3, this.a);
            return false;
        L7:
            return false;
        }
    }

    public ChatChannelInviteSendHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.tvTxtMsg = (YYTextView) r1.findViewById(R.id.tv_txt_msg);
        this.tvContent = (YYTextView) r1.findViewById(R.id.tv_content);
        this.tvTime = (YYTextView) r1.findViewById(R.id.tv_time);
        this.contentView = r1.findViewById(R.id.content);
        r1.findViewById(R.id.llyt_invite_send_bg).setBackgroundResource(com.yy.im.l.a.b());
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatChannelInviteSendHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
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

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r3) {
        super.setData(r3);
        setFormatTimeInfo(this.tvTime, r3);
        this.tvTxtMsg.setText(r3.a.getRoomName());
        this.tvContent.setText(r3.a.getContent());
        this.contentView.setTag(R.id.chat_message_data, r3);
        this.contentView.setOnClickListener(new b(this, r3));
        this.contentView.setOnLongClickListener(new c(this, r3));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
