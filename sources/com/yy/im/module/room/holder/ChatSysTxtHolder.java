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

/* JADX INFO: loaded from: classes9.dex */
public class ChatSysTxtHolder extends ChatBaseHolder {
    private YYTextView tvBtnTips;
    private YYTextView tvContent;
    private YYTextView tvTime;
    private YYTextView tvTitle;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatSysTxtHolder> {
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
        protected ChatSysTxtHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatSysTxtHolder(r4.inflate(R.layout.layout_item_im_sys_txt_jump, r5, false), this.b);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ com.yy.im.model.a a;
        final /* synthetic */ ChatSysTxtHolder b;

        b(ChatSysTxtHolder r1, com.yy.im.model.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            ((com.yy.appbase.service.i0) this.b.getServiceManager().U(com.yy.appbase.service.i0.class)).nO(this.a.a.getJumpUrl());
        }
    }

    public ChatSysTxtHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.tvContent = (YYTextView) r1.findViewById(R.id.tv_content);
        this.tvTime = (YYTextView) r1.findViewById(R.id.tv_time);
        this.tvTitle = (YYTextView) r1.findViewById(R.id.tv_title);
        this.tvBtnTips = (YYTextView) r1.findViewById(R.id.tv_tips);
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatSysTxtHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r3) {
        super.setData(r3);
        setFormatTimeInfo(this.tvTime, r3);
        this.tvBtnTips.setText(r3.a.getOfficeTxtButton());
        this.tvContent.setText(r3.a.getContent());
        this.tvTitle.setText(r3.a.getOfficeTxtTitle());
        this.itemView.setOnClickListener(new b(this, r3));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
