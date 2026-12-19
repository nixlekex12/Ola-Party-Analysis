package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatVoiceRoomInviteReceiveHolder extends ChatBaseHolder implements View.OnClickListener {
    private View contentView;
    private YYTextView distanceTv;
    private HeadFrameImageView ivAvatar;
    private YYTextView tvContent;
    private YYTextView tvTime;
    private YYTextView tvTxtMsg;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatVoiceRoomInviteReceiveHolder> {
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
        protected ChatVoiceRoomInviteReceiveHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatVoiceRoomInviteReceiveHolder(r4.inflate(R.layout.layout_item_im_voice_room_invite_receive, r5, false), this.b);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ com.yy.im.model.a a;
        final /* synthetic */ ChatVoiceRoomInviteReceiveHolder b;

        b(ChatVoiceRoomInviteReceiveHolder r1, com.yy.im.model.a r2) {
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
        final /* synthetic */ ChatVoiceRoomInviteReceiveHolder b;

        c(ChatVoiceRoomInviteReceiveHolder r1, com.yy.im.model.a r2) {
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

    public ChatVoiceRoomInviteReceiveHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.ivAvatar = (HeadFrameImageView) r1.findViewById(R.id.iv_user_avatar);
        this.tvTxtMsg = (YYTextView) r1.findViewById(R.id.tv_txt_msg);
        this.tvContent = (YYTextView) r1.findViewById(R.id.tv_content);
        this.tvTime = (YYTextView) r1.findViewById(R.id.tv_time);
        this.contentView = r1.findViewById(R.id.content);
        this.distanceTv = (YYTextView) r1.findViewById(R.id.tv_distance);
        r1.findViewById(R.id.llyt_voice_item_bg).setBackgroundResource(com.yy.im.l.a.c());
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatVoiceRoomInviteReceiveHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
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

    public void setData(com.yy.im.model.a r15) {
        super.setData(r15);
        if (r15.a.getUid() != 10) goto L5;
    L8:
        this.ivAvatar.getCircleImageView().setImageResource(R.drawable.icon_public_msg_avatar);
    L9:
        setFormatTimeInfo(this.tvTime, r15);
        this.ivAvatar.setTag(R.id.chat_message_data, r15);
        this.ivAvatar.setOnClickListener(this);
        this.tvTxtMsg.setText(r15.a.getRoomName());
        if (com.yy.base.utils.p1.E(r15.a.getContent()) == true) goto L12;
        this.tvContent.setText(r15.a.getContent());
    L12:
        this.contentView.setTag(R.id.chat_message_data, r15);
        this.contentView.setOnClickListener(new b(this, r15));
        this.contentView.setOnLongClickListener(new c(this, r15));
        HeadFrameType r0 = getOtherHeadFrameType();
        if (r0 == null) goto L16;
        com.yy.base.event.kvo.a.a(r0, this, "onOtherHeadFrameTypeUpdate");
    L16:
        if (r15.a.isSameCity() == false) goto L45;
        this.distanceTv.setVisibility(0);
        if (com.yy.appbase.permission.helper.e.v((FragmentActivity) getContext()) == false) goto L44;
        String r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).locationTude;
        String r16 = r15.a.getSameCityLatLng();
        String[] r5 = null;
        if (com.yy.base.utils.r.e(r1) == true) goto L22;
        String[] r2 = r1.split("_");
    L24:
        if (com.yy.base.utils.r.e(r16) == true) goto L26;
        r5 = r16.split("_");
    L26:
        if (r2 == null) goto L44;
        if (r2.length != 2) goto L44;
        if (r5 == null) goto L44;
        if (r5.length != 2) goto L44;
        double r3 = com.yy.location.f.b(Double.valueOf(r2[1]).doubleValue(), Double.valueOf(r2[0]).doubleValue(), Double.valueOf(r5[1]).doubleValue(), Double.valueOf(r5[0]).doubleValue());     // Catch: NumberFormatException -> L47
        if (r3 >= 0.1d) goto L36;
        this.distanceTv.setText("<100m");     // Catch: NumberFormatException -> L47
        return;
    L36:
        if (r3 >= 1.0d) goto L40;
        double r4 = Math.round(r3 * 1000.0d) / 1000.0d;     // Catch: NumberFormatException -> L47
        YYTextView r6 = this.distanceTv;     // Catch: NumberFormatException -> L47
        String r17 = String.format("%sm", new Object[]{Integer.valueOf((int) (r4 * 1000.0d))});     // Catch: NumberFormatException -> L47
    L38:
        r6.setText(r17);     // Catch: NumberFormatException -> L47
        return;
    L40:
        if (r3 >= 20.0d) goto L42;
        r6 = this.distanceTv;     // Catch: NumberFormatException -> L47
        r17 = String.format("%skm", new Object[]{Long.valueOf(Math.round(r3))});     // Catch: NumberFormatException -> L47
        goto L38
    L42:
        this.distanceTv.setText(R.string.tips_samecity_im);     // Catch: NumberFormatException -> L47
        return;
    L22:
        r2 = null;
    L44:
        this.distanceTv.setText(R.string.tips_samecity_im);
        return;
    L45:
        this.distanceTv.setVisibility(8);
        return;
    L5:
        if (r15.a.getUid() == 14) goto L8;
        showAvatar(this.ivAvatar.getCircleImageView(), getUserInfo(r15.a.getUid()));
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
