package com.yy.im.module.room.holder;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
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
public class ChatPushNoticeHolder extends ChatBaseHolder implements View.OnClickListener, View.OnLongClickListener {
    private YYTextView tvContent;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatPushNoticeHolder> {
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
        protected ChatPushNoticeHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatPushNoticeHolder(r4.inflate(R.layout.layout_item_im_push_notice, r5, false), this.b);
        }
    }

    public ChatPushNoticeHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.tvContent = (YYTextView) r1;
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatPushNoticeHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if ((r3.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L5;
        return;
    L5:
        if (getEventCallback() == null) goto L9;
        getEventCallback().o(r3, (com.yy.im.model.a) r3.getTag(R.id.chat_message_data));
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

    public void setData(com.yy.im.model.a r11) {
        super.setData(r11);
        String r0 = getContext().getString(R.string.push_pemission_click_text);
        String r1 = r11.a.getContent();
        String r2 = " " + r1 + " " + r0;
        SpannableString r3 = new SpannableString(r2);
        int r4 = r2.length() - r0.length();
        int r5 = r2.length();
        Drawable r6 = com.yy.base.utils.x0.e(R.drawable.im_chat_icon);
        r6.setBounds(0, 0, r6.getMinimumWidth(), r6.getMinimumHeight());
        r3.setSpan(new com.yy.weight.d(r6, 2, 0.0f, com.yy.base.utils.w0.d(3.0f)), 0, 1, 33);
        r3.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 1, r1.length() + 1, 33);
        r3.setSpan(new ForegroundColorSpan(Color.parseColor("#42a4ff")), r4, r5, 33);
        r3.setSpan(new UnderlineSpan(), r4, r5, 33);
        this.tvContent.setText(r3);
        this.tvContent.setTag(R.id.chat_message_data, r11);
        this.tvContent.setOnClickListener(this);
        this.tvContent.setOnLongClickListener(this);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
