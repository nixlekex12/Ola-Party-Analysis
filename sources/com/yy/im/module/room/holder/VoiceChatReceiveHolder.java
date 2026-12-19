package com.yy.im.module.room.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import com.yy.im.module.room.refactor.viewmodel.ImBottomVM;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes9.dex */
public class VoiceChatReceiveHolder extends ChatBaseHolder {
    private FrameLayout container;
    private HeadFrameImageView ivAvatar;
    private com.yy.hiyo.im.view.c mIMPostView;
    private YYPlaceHolderView mPostHolder;
    private com.yy.hiyo.voice.base.offlinevoice.g mVoiceChatView;
    private com.yy.im.model.a msgData;
    private YYTextView tvTime;

    class a implements View.OnClickListener {
        final /* synthetic */ VoiceChatReceiveHolder a;

        a(VoiceChatReceiveHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            if ((r5.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L5;
            return;
        L5:
            if (this.a.getEventCallback() == null) goto L9;
            this.a.getEventCallback().D(((com.yy.im.model.a) r5.getTag(R.id.chat_message_data)).a.getUid(), 8);
            return;
        }
    }

    class b extends BaseItemBinder<com.yy.im.model.a, VoiceChatReceiveHolder> {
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
        protected VoiceChatReceiveHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new VoiceChatReceiveHolder(r4.inflate(R.layout.layout_im_voice_chat_recieve, r5, false), this.b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceChatReceiveHolder(View r2, com.yy.hiyo.mvp.base.h r3) {
        super(r2, r3);
        this.container = (FrameLayout) r2.findViewById(R.id.voice_container);
        this.tvTime = (YYTextView) r2.findViewById(R.id.tv_time);
        this.ivAvatar = (HeadFrameImageView) r2.findViewById(R.id.iv_user_avatar);
        this.mPostHolder = (YYPlaceHolderView) r2.findViewById(R.id.postHolder);
        if ((r2 instanceof ViewGroup) == false) goto L8;
        View r4 = ((ImBottomVM) r3.getViewModel(ImBottomVM.class)).nf(false);
        this.container.addView(r4);
        if ((r4 instanceof com.yy.hiyo.voice.base.offlinevoice.g) == false) goto L7;
        this.mVoiceChatView = (com.yy.hiyo.voice.base.offlinevoice.g) r4;
    L7:
        r4.setOnLongClickListener(new e2(this));
    L8:
        this.ivAvatar.setOnClickListener(new a(this));
    }

    public static BaseItemBinder<com.yy.im.model.a, VoiceChatReceiveHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new b(r1);
    }

    private void initPostView(ImMessageDBBean r4) {
        com.yy.hiyo.im.view.c r0 = this.mIMPostView;
        if (r0 != null) goto L5;
        com.yy.hiyo.im.view.c r1 = new com.yy.hiyo.im.view.c(getContext(), false);
        this.mIMPostView = r1;
        this.mPostHolder.c(r1);
    L6:
        this.mIMPostView.setOnPostEventListener(new f2(this));
        com.yy.hiyo.im.h r2 = new com.yy.hiyo.im.h();
        r2.n(r4.getPostId());
        r2.o(r4.getPostType());
        r2.p(Long.valueOf(r4.getPostTime()));
        r2.i(r4.getPostContent());
        r2.k(r4.getPostImage());
        this.mIMPostView.setData(r2);
        return;
    L5:
        r0.setVisibility(0);
        goto L6
    }

    private /* synthetic */ void lambda$initPostView$1(String r2) {
        if (getEventCallback() == null) goto L6;
        getEventCallback().i(r2);
        return;
    }

    private /* synthetic */ boolean lambda$new$0(View r3) {
        if (this.msgData != null) goto L5;
        return false;
    L5:
        if (getEventCallback() == null) goto L10;
        getEventCallback().m(this.msgData, r3);
        return true;
    L10:
        return false;
    }

    public static /* synthetic */ void s(VoiceChatReceiveHolder r0, String r1) {
        r0.lambda$initPostView$1(r1);
    }

    public static /* synthetic */ boolean t(VoiceChatReceiveHolder r0, View r1) {
        return r0.lambda$new$0(r1);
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

    public void setData(com.yy.im.model.a r6) {
        super.setData(r6);
        this.msgData = r6;
        if (TextUtils.isEmpty(r6.a.getReserve1()) == true) goto L10;
        if ((r6.a.getExtObj() instanceof VoiceChatInfo) == false) goto L7;
        VoiceChatInfo r0 = (VoiceChatInfo) r6.a.getExtObj();
    L8:
        r0.setMyself(false);
        this.mVoiceChatView.X2(r0);
        goto L10
    L7:
        r0 = new VoiceChatInfo(r6.a.getContent(), com.yy.base.utils.p1.P(r6.a.getReserve1()));
    L10:
        if (r6.a.getUid() != 10) goto L12;
    L15:
        this.ivAvatar.getCircleImageView().setImageResource(R.drawable.icon_public_msg_avatar);
    L16:
        setFormatTimeInfo(this.tvTime, r6);
        HeadFrameType r1 = getOtherHeadFrameType();
        if (r1 == null) goto L19;
        com.yy.base.event.kvo.a.a(r1, this, "onOtherHeadFrameTypeUpdate");
    L19:
        this.ivAvatar.setTag(R.id.chat_message_data, r6);
        if (com.yy.base.utils.r.e(r6.a.getPostId()) == true) goto L22;
        initPostView(r6.a);
        return;
    L22:
        com.yy.hiyo.im.view.c r7 = this.mIMPostView;
        if (r7 == null) goto L27;
        r7.setVisibility(8);
        return;
    L27:
        return;
    L12:
        if (r6.a.getUid() == 14) goto L15;
        showAvatar(this.ivAvatar.getCircleImageView(), getUserInfo(r6.a.getUid()));
        goto L16
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
