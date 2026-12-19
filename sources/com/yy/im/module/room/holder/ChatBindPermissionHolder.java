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
public class ChatBindPermissionHolder extends ChatBaseHolder {
    private RecycleImageView ivImage;
    private YYTextView tvBind;
    private YYTextView tvContent;
    private YYTextView tvTime;
    private View view;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatBindPermissionHolder> {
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
        protected ChatBindPermissionHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatBindPermissionHolder(r4.inflate(R.layout.layout_item_im_bind_permission, r5, false), this.b);
        }
    }

    public ChatBindPermissionHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.view = r1;
        this.tvContent = (YYTextView) r1.findViewById(R.id.tv_content);
        this.tvTime = (YYTextView) r1.findViewById(R.id.tv_time);
        this.ivImage = (RecycleImageView) r1.findViewById(R.id.iv_img);
        this.tvBind = (YYTextView) r1.findViewById(R.id.tv_tips);
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatBindPermissionHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    private /* synthetic */ void lambda$setData$0(com.yy.im.model.a r2, View r3) {
        if (getEventCallback() == null) goto L6;
        getEventCallback().o(r3, r2);
        return;
    }

    public static /* synthetic */ void s(ChatBindPermissionHolder r0, com.yy.im.model.a r1, View r2) {
        r0.lambda$setData$0(r1, r2);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(final com.yy.im.model.a r4) {
        super.setData(r4);
        setFormatTimeInfo(this.tvTime, r4);
        com.yy.base.imageloader.g.K(this.ivImage, r4.a.getImageUrl(), R.drawable.icon_img1_default);
        this.tvBind.setText(R.string.btn_im_bind_permission_msg);
        this.tvContent.setText(r4.a.getContent());
        this.view.setOnClickListener(new u(this, r4));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
