package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes9.dex */
public class ChatCommonTxtPicReceivedHolder extends ChatCommonTxtPicMessageBaseHolder {
    private HeadFrameImageView ivAvatar;
    private RecycleImageView ivIcon;
    private Runnable mReportRunnable;
    private com.yy.im.model.a msgData;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatCommonTxtPicReceivedHolder> {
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
        protected ChatCommonTxtPicReceivedHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatCommonTxtPicReceivedHolder(r4.inflate(R.layout.im_common_txt_pic_received_item, r5, false), this.b);
        }
    }

    public ChatCommonTxtPicReceivedHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.mReportRunnable = new w(this);
        this.ivAvatar = (HeadFrameImageView) r1.findViewById(R.id.iv_user_avatar);
        this.ivIcon = (RecycleImageView) r1.findViewById(R.id.iv_icon);
        r1.findViewById(R.id.content).setBackgroundResource(com.yy.im.l.a.c());
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatCommonTxtPicReceivedHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    private /* synthetic */ void lambda$new$0() {
        if (this.msgData == null) goto L6;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "recall_im_read").p("id", String.valueOf(this.msgData.a.id)));
        return;
    }

    private /* synthetic */ void lambda$setData$1(View r3) {
        onClick(r3);
        com.yy.im.model.a r4 = this.msgData;
        if (r4 == null) goto L10;
        ImMessageDBBean r5 = r4.a;
        if (r5 != null) goto L7;
        return;
    L7:
        if (r5.getSource() != 99) goto L12;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "recall_im_click").p("id", String.valueOf(this.msgData.a.id)));
        return;
    L12:
        return;
    }

    public static /* synthetic */ void s(ChatCommonTxtPicReceivedHolder r0) {
        r0.lambda$new$0();
    }

    public static /* synthetic */ void t(ChatCommonTxtPicReceivedHolder r0, View r1) {
        r0.lambda$setData$1(r1);
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onOtherHeadFrameTypeUpdate(com.yy.base.event.kvo.b r4) {
        if (this.ivAvatar == null) goto L6;
        int r5 = (int) ((HeadFrameType) r4.t()).headFrameType;
        this.ivAvatar.setHeadFrame(((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).JD(r5));
        return;
    }

    @Override // com.yy.im.module.room.holder.ChatCommonTxtPicMessageBaseHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        com.yy.im.model.a r0 = this.msgData;
        if (r0 == null) goto L11;
        ImMessageDBBean r1 = r0.a;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.getSource() != 99) goto L13;
        com.yy.base.taskexecutor.u.Z(this.mReportRunnable);
        return;
    L13:
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        com.yy.im.model.a r0 = this.msgData;
        if (r0 == null) goto L11;
        ImMessageDBBean r1 = r0.a;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.getSource() != 99) goto L13;
        com.yy.base.taskexecutor.u.X(this.mReportRunnable, 500);
        return;
    L13:
        return;
    }

    @Override // com.yy.im.module.room.holder.ChatCommonTxtPicMessageBaseHolder
    public void setData(com.yy.im.model.a r3) {
        super.setData(r3);
        this.msgData = r3;
        UserInfoKS r0 = getUserInfo(r3.a.getUid());
        showAvatar(this.ivAvatar.getCircleImageView(), r0);
        this.ivAvatar.setTag(R.id.chat_message_data, r3);
        this.ivAvatar.setOnClickListener(this);
        this.ivIcon.setOnClickListener(new v(this));
        HeadFrameType r4 = getOtherHeadFrameType();
        if (r4 == null) goto L6;
        com.yy.base.event.kvo.a.a(r4, this, "onOtherHeadFrameTypeUpdate");
        return;
    }

    @Override // com.yy.im.module.room.holder.ChatCommonTxtPicMessageBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
