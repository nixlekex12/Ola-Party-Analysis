package com.yy.im.module.room.holder;

import android.view.View;
import android.view.animation.Animation;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatChallengeMessageBaseHolder extends ChatBaseHolder implements View.OnClickListener, View.OnLongClickListener {
    private View contentView;
    private RecycleImageView ivGameIcon;
    private YYTextView tvGameName;
    private YYTextView tvTime;
    private YYTextView tvTxtMsg;

    public ChatChallengeMessageBaseHolder(View r2, com.yy.hiyo.mvp.base.h r3) {
        super(r2, r3);
        this.tvTxtMsg = (YYTextView) r2.findViewById(R.id.tv_txt_msg);
        this.tvTime = (YYTextView) r2.findViewById(R.id.tv_time);
        this.tvGameName = (YYTextView) r2.findViewById(R.id.tv_game_name);
        this.ivGameIcon = (RecycleImageView) r2.findViewById(R.id.iv_game_icon);
        this.contentView = r2.findViewById(R.id.content);
        r2.findViewById(R.id.content).setBackgroundResource(R.drawable.im_chat_sent_bg_2_new);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r4) {
        int r0 = r4.getId();
        if (r0 != R.id.iv_user_avatar) goto L10;
        if ((r4.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L7;
        return;
    L7:
        if (getEventCallback() == null) goto L18;
        getEventCallback().D(((com.yy.im.model.a) r4.getTag(R.id.chat_message_data)).a.getUid(), 8);
        return;
    L18:
        return;
    L10:
        if (r0 == R.id.iv_game_icon) goto L12;
        return;
    L12:
        if ((r4.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L14;
        return;
    L14:
        if (getEventCallback() == null) goto L22;
        getEventCallback().r(r4, (com.yy.im.model.a) r4.getTag(R.id.chat_message_data));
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

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r4) {
        super.setData(r4);
        setFormatTimeInfo(this.tvTime, r4);
        this.tvTxtMsg.setText(r4.a.getContent());
        this.tvGameName.setText(r4.a.getReserve2());
        com.yy.base.imageloader.g.K(this.ivGameIcon, r4.a.getReserve3(), R.drawable.shape_game_default_cover);
        this.ivGameIcon.setTag(R.id.chat_message_data, r4);
        this.ivGameIcon.setOnClickListener(this);
        this.contentView.setTag(R.id.chat_message_data, r4);
        this.contentView.setOnLongClickListener(this);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
