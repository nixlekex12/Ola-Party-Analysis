package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatGiftWallRecvHolder extends ChatBaseGiftWallHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final kotlin.j ivAvatar$delegate;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatGiftWallRecvHolder$a$a, reason: collision with other inner class name */
        public static final class C2588a extends BaseItemBinder<com.yy.im.model.a, ChatGiftWallRecvHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2588a(com.yy.hiyo.mvp.base.h r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected ChatGiftWallRecvHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_im_item_gift_wall_left, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…                   false)");
                return new ChatGiftWallRecvHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatGiftWallRecvHolder> a(@Nullable com.yy.hiyo.mvp.base.h r2) {
            return new C2588a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatGiftWallRecvHolder(@NotNull final View r2, @Nullable com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.ivAvatar$delegate = kotlin.k.b(new ChatGiftWallRecvHolder$ivAvatar$2(r2));
    }

    private final HeadFrameImageView getIvAvatar() {
        return (HeadFrameImageView) this.ivAvatar$delegate.getValue();
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public final void onOtherHeadFrameTypeUpdate(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (getIvAvatar() == null) goto L6;
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.kvo.HeadFrameType");
        int r6 = (int) ((HeadFrameType) r5).headFrameType;
        getIvAvatar().setHeadFrame(((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).JD(r6));
        return;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseGiftWallHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseGiftWallHolder
    public void setData(@NotNull com.yy.im.model.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        ImMessageDBBean r0 = r3.a;
        if (r0 == null) goto L5;
        long r1 = r0.getUid();
    L6:
        UserInfoKS r2 = getUserInfo(r1);
        showAvatar(getIvAvatar().getCircleImageView(), r2);
        getIvAvatar().setTag(R.id.chat_message_data, r3);
        HeadFrameType r4 = getOtherHeadFrameType();
        if (r4 == null) goto L10;
        com.yy.base.event.kvo.a.a(r4, this, "onOtherHeadFrameTypeUpdate");
        return;
    L10:
        return;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.yy.im.module.room.holder.ChatBaseGiftWallHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
