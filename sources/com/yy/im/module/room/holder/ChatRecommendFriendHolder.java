package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatRecommendFriendHolder extends ChatBaseHolder {
    private RecycleImageView avatarIv;
    private YYTextView chatTv;
    private YYTextView contentTv;
    private YYTextView nameTv;
    private YYTextView timeTv;
    private YYTextView tipsTv;
    private RecycleImageView typeIv;
    private View view;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatRecommendFriendHolder> {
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
        protected ChatRecommendFriendHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatRecommendFriendHolder(r4.inflate(R.layout.layout_item_im_recommend_friend, r5, false), this.b);
        }
    }

    public ChatRecommendFriendHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.view = r1;
        this.nameTv = (YYTextView) r1.findViewById(R.id.tv_name);
        this.tipsTv = (YYTextView) r1.findViewById(R.id.tv_tips);
        this.contentTv = (YYTextView) r1.findViewById(R.id.tv_content);
        this.timeTv = (YYTextView) r1.findViewById(R.id.tv_time);
        this.chatTv = (YYTextView) r1.findViewById(R.id.tv_chat);
        this.avatarIv = (RecycleImageView) r1.findViewById(R.id.iv_avatar);
        this.typeIv = (RecycleImageView) r1.findViewById(R.id.iv_type);
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatRecommendFriendHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    private /* synthetic */ void lambda$setData$0(com.yy.im.model.a r2, View r3) {
        if (getEventCallback() == null) goto L6;
        getEventCallback().o(r3, r2);
        return;
    }

    public static /* synthetic */ void s(ChatRecommendFriendHolder r0, com.yy.im.model.a r1, View r2) {
        r0.lambda$setData$0(r1, r2);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(final com.yy.im.model.a r6) {
        super.setData(r6);
        setFormatTimeInfo(this.timeTv, r6);
        com.yy.base.imageloader.g.K(this.avatarIv, r6.a.getToUserHeader() + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_male);
        this.nameTv.setText(r6.a.getToUserName());
        this.contentTv.setText(r6.a.getContent());
        if (r6.a.getBindType() != 0) goto L7;
        this.tipsTv.setText(com.yy.base.utils.x0.l(R.string.tips_im_suggest_friend_fb, new Object[]{r6.a.getExtra()}));
        RecycleImageView r0 = this.typeIv;
        int r1 = R.drawable.icon_recommend_fb;
    L5:
        r0.setImageResource(r1);
    L12:
        this.view.setOnClickListener(new p1(this, r6));
        return;
    L7:
        if (r6.a.getBindType() != 1) goto L10;
        this.tipsTv.setText(com.yy.base.utils.x0.l(R.string.tips_im_suggest_friend_contact, new Object[]{r6.a.getExtra()}));
        r0 = this.typeIv;
        r1 = R.drawable.icon_recommend_contact;
        goto L5
    L10:
        if (r6.a.getBindType() != 2) goto L12;
        this.tipsTv.setText(com.yy.base.utils.x0.l(R.string.tips_im_suggest_friend_zalo, new Object[]{r6.a.getExtra()}));
        r0 = this.typeIv;
        r1 = R.drawable.icon_zalo_little;
        goto L5
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
