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
public class BigEmojiSendHolder extends BaseEmojiHolder {
    private YYTextView tvTime;

    class a implements View.OnLongClickListener {
        final /* synthetic */ BigEmojiSendHolder a;

        a(BigEmojiSendHolder r1) {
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

    class b extends BaseItemBinder<com.yy.im.model.a, BigEmojiSendHolder> {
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
        protected BigEmojiSendHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new BigEmojiSendHolder(r4.inflate(R.layout.item_send_big_emoji, r5, false), this.b);
        }
    }

    public BigEmojiSendHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.tvTime = (YYTextView) r1.findViewById(R.id.tv_time);
        this.svBigFace.setOnLongClickListener(new a(this));
    }

    public static BaseItemBinder<com.yy.im.model.a, BigEmojiSendHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new b(r1);
    }

    @Override // com.yy.im.module.room.holder.BaseEmojiHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.im.module.room.holder.BaseEmojiHolder
    public void setData(com.yy.im.model.a r2) {
        super.setData(r2);
        setFormatTimeInfo(this.tvTime, r2);
    }

    @Override // com.yy.im.module.room.holder.BaseEmojiHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
