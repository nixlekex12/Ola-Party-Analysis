package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatHelpCenterHolder extends ChatBaseHolder {
    private HeadFrameImageView ivAvatar;
    private com.yy.im.model.a mItemData;
    private YYTextView tvHelpCenter;
    private YYTextView tvMsg;
    private YYTextView tvTime;

    class a implements View.OnClickListener {
        final /* synthetic */ ChatHelpCenterHolder a;

        a(ChatHelpCenterHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (this.a.getEventCallback() == null) goto L6;
            this.a.getEventCallback().o(r3, ChatHelpCenterHolder.access$000(this.a));
            return;
        }
    }

    class b extends BaseItemBinder<com.yy.im.model.a, ChatHelpCenterHolder> {
        final /* synthetic */ com.yy.hiyo.mvp.base.h b;

        b(com.yy.hiyo.mvp.base.h r1) {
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
        protected ChatHelpCenterHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatHelpCenterHolder(r4.inflate(R.layout.layout_item_im_help_center, r5, false), this.b);
        }
    }

    public ChatHelpCenterHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        initView();
    }

    static /* synthetic */ com.yy.im.model.a access$000(ChatHelpCenterHolder r0) {
        return r0.mItemData;
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatHelpCenterHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new b(r1);
    }

    private void initView() {
        this.tvTime = (YYTextView) this.itemView.findViewById(R.id.tv_time);
        this.ivAvatar = (HeadFrameImageView) this.itemView.findViewById(R.id.iv_user_avatar);
        this.tvMsg = (YYTextView) this.itemView.findViewById(R.id.tv_txt_msg);
        this.tvHelpCenter = (YYTextView) this.itemView.findViewById(R.id.tv_help_center);
        this.itemView.findViewById(R.id.content).setBackgroundResource(com.yy.im.l.a.c());
        this.tvHelpCenter.setOnClickListener(new a(this));
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r3) {
        super.setData(r3);
        setFormatTimeInfo(this.tvTime, r3);
        this.mItemData = r3;
        this.ivAvatar.getCircleImageView().setImageResource(R.drawable.icon_public_msg_avatar);
        this.tvMsg.setText(r3.a.getContent());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
