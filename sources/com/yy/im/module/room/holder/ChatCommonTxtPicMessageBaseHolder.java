package com.yy.im.module.room.holder;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public class ChatCommonTxtPicMessageBaseHolder extends ChatBaseHolder implements View.OnClickListener, View.OnLongClickListener {
    private View contentView;
    private boolean isExposure;
    private RecycleImageView ivIcon;
    private YYTextView tvTime;
    private YYTextView tvTxtMsg;

    ChatCommonTxtPicMessageBaseHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.tvTxtMsg = (YYTextView) r1.findViewById(R.id.tv_txt_msg);
        this.tvTime = (YYTextView) r1.findViewById(R.id.tv_time);
        this.ivIcon = (RecycleImageView) r1.findViewById(R.id.iv_icon);
        this.contentView = r1.findViewById(R.id.content);
    }

    private void reportClick() {
        com.yy.im.model.a r0 = getData();
        if (r0 == null) goto L15;
        ImMessageDBBean r1 = r0.a;
        if (r1 == null) goto L18;
        String r2 = com.yy.base.utils.t1.s(r1.getJumpUrl());
        if (TextUtils.isEmpty(r2) == false) goto L10;
        return;
    L10:
        if (r2.contains("test.ihago.net/a/mlbb-ladder/index.html") == false) goto L12;
    L13:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "inside_invite_click"));
        return;
    L12:
        if (r2.contains("www.ihago.net/a/mlbb-ladder/index.html") == true) goto L13;
        return;
    L18:
        return;
    }

    private void reportExposure() {
        com.yy.im.model.a r0 = getData();
        if (r0 == null) goto L19;
        ImMessageDBBean r1 = r0.a;
        if (r1 != null) goto L8;
        return;
    L8:
        if (this.isExposure == false) goto L10;
        return;
    L10:
        String r2 = com.yy.base.utils.t1.s(r1.getJumpUrl());
        if (TextUtils.isEmpty(r2) == false) goto L13;
    L17:
        this.isExposure = true;
        return;
    L13:
        if (r2.contains("test.ihago.net/a/mlbb-ladder/index.html") == false) goto L15;
    L16:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "inside_invite_expose"));
        goto L17
    L15:
        if (r2.contains("www.ihago.net/a/mlbb-ladder/index.html") == false) goto L17;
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
        if (r0 == R.id.iv_icon) goto L12;
        return;
    L12:
        if ((r4.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L14;
        return;
    L14:
        if (getEventCallback() == null) goto L22;
        reportClick();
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

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public void onViewVisible(com.yy.base.memoryrecycle.views.g r1) {
        super.onViewVisible(r1);
        reportExposure();
    }

    public void setData(com.yy.im.model.a r4) {
        if (r4 == getData()) goto L5;
        this.isExposure = false;
        reportExposure();
    L5:
        super.setData(r4);
        setFormatTimeInfo(this.tvTime, r4);
        this.tvTxtMsg.setText(r4.a.getContent());
        com.yy.base.imageloader.g.K(this.ivIcon, r4.a.getImageUrl(), R.drawable.ic_img_loading);
        this.ivIcon.setTag(R.id.chat_message_data, r4);
        this.ivIcon.setOnClickListener(this);
        this.contentView.setTag(R.id.chat_message_data, r4);
        this.contentView.setOnLongClickListener(this);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
