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
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import com.yy.im.module.room.refactor.viewmodel.ImBottomVM;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes9.dex */
public class VoiceChatSendHolder extends ChatBaseHolder {
    private FrameLayout container;
    private YYImageView ivError;
    private View loadingView;
    private com.yy.hiyo.im.view.c mIMPostView;
    private YYPlaceHolderView mPostHolder;
    private com.yy.hiyo.voice.base.offlinevoice.g mVoiceChatView;
    private com.yy.im.model.a msgData;
    private YYTextView tvTime;

    class a implements View.OnLongClickListener {
        final /* synthetic */ VoiceChatSendHolder a;

        a(VoiceChatSendHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View r3) {
            if (VoiceChatSendHolder.access$000(this.a) != null) goto L5;
            return false;
        L5:
            if (this.a.getEventCallback() == null) goto L10;
            this.a.getEventCallback().m(VoiceChatSendHolder.access$000(this.a), r3);
            return false;
        L10:
            return false;
        }
    }

    class b extends BaseItemBinder<com.yy.im.model.a, VoiceChatSendHolder> {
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
        protected VoiceChatSendHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new VoiceChatSendHolder(r4.inflate(R.layout.layout_im_voice_chat_send, r5, false), this.b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceChatSendHolder(View r2, com.yy.hiyo.mvp.base.h r3) {
        super(r2, r3);
        this.container = (FrameLayout) r2.findViewById(R.id.voice_container);
        this.tvTime = (YYTextView) r2.findViewById(R.id.tv_time);
        this.ivError = (YYImageView) r2.findViewById(R.id.iv_error);
        this.loadingView = r2.findViewById(R.id.loading_view);
        this.mPostHolder = (YYPlaceHolderView) r2.findViewById(R.id.postHolder);
        if ((r2 instanceof ViewGroup) == false) goto L9;
        View r4 = ((ImBottomVM) r3.getViewModel(ImBottomVM.class)).nf(true);
        this.container.addView(r4);
        if ((r4 instanceof com.yy.hiyo.voice.base.offlinevoice.g) == false) goto L7;
        this.mVoiceChatView = (com.yy.hiyo.voice.base.offlinevoice.g) r4;
    L7:
        r4.setOnLongClickListener(new a(this));
        return;
    }

    static /* synthetic */ com.yy.im.model.a access$000(VoiceChatSendHolder r0) {
        return r0.msgData;
    }

    public static BaseItemBinder<com.yy.im.model.a, VoiceChatSendHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new b(r1);
    }

    private void initPostView(ImMessageDBBean r4) {
        com.yy.hiyo.im.view.c r0 = this.mIMPostView;
        if (r0 != null) goto L5;
        com.yy.hiyo.im.view.c r1 = new com.yy.hiyo.im.view.c(getContext(), true);
        this.mIMPostView = r1;
        this.mPostHolder.c(r1);
    L6:
        this.mIMPostView.setOnPostEventListener(new g2(this));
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

    private /* synthetic */ void lambda$initPostView$0(String r2) {
        if (getEventCallback() == null) goto L6;
        getEventCallback().i(r2);
        return;
    }

    public static /* synthetic */ void s(VoiceChatSendHolder r0, String r1) {
        r0.lambda$initPostView$0(r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r7) {
        super.setData(r7);
        this.msgData = r7;
        if (r7.a.getStatus() != 1) goto L6;
        this.ivError.setVisibility(0);
        this.loadingView.setVisibility(8);
    L11:
        if (TextUtils.isEmpty(r7.a.getReserve1()) == false) goto L13;
    L17:
        setFormatTimeInfo(this.tvTime, r7);
        if (com.yy.base.utils.r.e(r7.a.getPostId()) == true) goto L20;
        initPostView(r7.a);
        return;
    L20:
        com.yy.hiyo.im.view.c r8 = this.mIMPostView;
        if (r8 == null) goto L25;
        r8.setVisibility(8);
        return;
    L25:
        return;
    L13:
        if ((r7.a.getExtObj() instanceof VoiceChatInfo) == false) goto L15;
        VoiceChatInfo r0 = (VoiceChatInfo) r7.a.getExtObj();
    L16:
        r0.setMyself(true);
        this.mVoiceChatView.X2(r0);
        goto L17
    L15:
        r0 = new VoiceChatInfo(r7.a.getContent(), com.yy.base.utils.p1.P(r7.a.getReserve1()));
        goto L16
    L6:
        if (r7.a.getStatus() != 2) goto L8;
        this.loadingView.setVisibility(0);
    L9:
        this.ivError.setVisibility(8);
        goto L11
    L8:
        this.loadingView.setVisibility(8);
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
