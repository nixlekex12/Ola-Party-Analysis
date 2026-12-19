package com.yy.im.module.room.holder;

import android.text.method.LinkMovementMethod;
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
public class ChatFriendGuideHolder extends ChatBaseHolder {
    private YYTextView mTvContent;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatFriendGuideHolder> {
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
        protected ChatFriendGuideHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatFriendGuideHolder(r4.inflate(R.layout.item_friend_guide, r5, false), this.b);
        }
    }

    public ChatFriendGuideHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.mTvContent = (YYTextView) r1.findViewById(R.id.tv_msg_content);
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatFriendGuideHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r3) {
        super.setData(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.a == null) goto L9;
        this.mTvContent.setMovementMethod(LinkMovementMethod.getInstance());
        this.mTvContent.setText(r3.a.getSpannableString());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
