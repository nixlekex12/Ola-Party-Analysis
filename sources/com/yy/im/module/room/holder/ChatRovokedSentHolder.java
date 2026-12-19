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
public class ChatRovokedSentHolder extends ChatBaseHolder {
    private YYTextView tvTime;
    private YYTextView tvTxtMsg;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatRovokedSentHolder> {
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
        protected ChatRovokedSentHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatRovokedSentHolder(r4.inflate(R.layout.layout_item_im_chat_sent_revoked, r5, false), this.b);
        }
    }

    public ChatRovokedSentHolder(View r2, com.yy.hiyo.mvp.base.h r3) {
        super(r2, r3);
        YYTextView r4 = (YYTextView) r2.findViewById(R.id.tv_txt_msg);
        this.tvTxtMsg = r4;
        r4.setBackgroundResource(com.yy.im.l.a.d());
        this.tvTime = (YYTextView) r2.findViewById(R.id.tv_time);
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatRovokedSentHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r2) {
        super.setData(r2);
        setFormatTimeInfo(this.tvTime, r2);
        if (r2.a.getRevokeType() != 2) goto L5;
        YYTextView r3 = this.tvTxtMsg;
        int r0 = R.string.im_text_reported_revoke;
    L6:
        r3.setText(com.yy.base.utils.x0.k(r0));
        this.tvTxtMsg.setVisibility(0);
        return;
    L5:
        r3 = this.tvTxtMsg;
        r0 = R.string.im_revoked_message_sent;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
