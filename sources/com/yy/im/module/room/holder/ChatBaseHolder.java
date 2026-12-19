package com.yy.im.module.room.holder;

import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.im.view.ImTimeView;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public abstract class ChatBaseHolder extends l<com.yy.im.model.a> {
    public static final int DEFAULT_PIC_SIZE = 0;
    public static final int MAX_PIC_SIZE = 0;

    @Nullable
    private Object mExtend;

    class a implements View.OnClickListener {
        final /* synthetic */ ChatBaseHolder a;

        a(ChatBaseHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            ChatBaseHolder r3 = this.a;
            r3.onItemClick(r3.getData());
            if (this.a.getEventCallback() == null) goto L6;
            this.a.getEventCallback().t(this.a.getData());
            return;
        }
    }

    static {
        DEFAULT_PIC_SIZE = com.yy.base.utils.w0.d(90.0f);
        MAX_PIC_SIZE = com.yy.base.utils.w0.d(160.0f);
    }

    public ChatBaseHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        r1.setOnClickListener(new a(this));
    }

    ChatBaseHolder(View r1, com.yy.hiyo.mvp.base.h r2, @Nullable Object r3) {
        this(r1, r2);
        this.mExtend = r3;
    }

    public Object getExtend() {
        return this.mExtend;
    }

    protected HeadFrameType getOtherHeadFrameType() {
        if (getEventCallback() != null) goto L5;
        return null;
    L5:
        return getEventCallback().c();
    }

    protected com.yy.appbase.service.c0 getServiceManager() {
        return ServiceManagerProxy.d();
    }

    protected UserInfoKS getUserInfo(long r3) {
        return ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).u3(r3);
    }

    protected void onItemClick(@NonNull com.yy.im.model.a r1) {
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setFormatTimeInfo(TextView r4, com.yy.im.model.a r5) {
        if (getEventCallback() != null) goto L6;
        return;
    L6:
        if (getEventCallback().Q(r5) == false) goto L8;
        r4.setVisibility(0);
        r4.setText(ImTimeView.a.a(r5.a.getSendTime()));
        return;
    L8:
        r4.setVisibility(8);
    }

    public void showAvatar(RecycleImageView r4, UserInfoKS r5) {
        int r0 = R.drawable.icon_avatar_default_female;
        if (r5 != null) goto L6;
        r4.setImageResource(R.drawable.icon_avatar_default_female);
        return;
    L6:
        if (r5.sex != UserInfoKS.MALE) goto L8;
        r0 = R.drawable.icon_avatar_default_male;
    L8:
        int r1 = com.yy.base.utils.w0.d(70.0f);
        com.yy.base.imageloader.g.D(r4, r5.avatar, r1, r1, r0);
    }
}
