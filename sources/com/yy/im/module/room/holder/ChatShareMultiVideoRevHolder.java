package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatShareMultiVideoRevHolder extends ChatBaseShareSmallHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final kotlin.j ivAvatar$delegate;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatShareMultiVideoRevHolder$a$a, reason: collision with other inner class name */
        public static final class C2600a extends BaseItemBinder<com.yy.im.model.a, ChatShareMultiVideoRevHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2600a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatShareMultiVideoRevHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_im_item_share_multi_video_left, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…                   false)");
                return new ChatShareMultiVideoRevHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, ChatShareMultiVideoRevHolder> a(@Nullable com.yy.hiyo.mvp.base.h r2) {
            return new C2600a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatShareMultiVideoRevHolder(@NotNull final View r2, @Nullable com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.ivAvatar$delegate = kotlin.k.b(new ChatShareMultiVideoRevHolder$ivAvatar$2(r2));
    }

    private final HeadFrameImageView getIvAvatar() {
        return (HeadFrameImageView) this.ivAvatar$delegate.getValue();
    }

    @Override // com.yy.im.module.room.holder.ChatBaseShareSmallHolder, android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        super.onClick(r3);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_multi_invites_seat_link_click"));
    }

    @Override // com.yy.im.module.room.holder.ChatBaseShareSmallHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseShareSmallHolder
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
        return;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.yy.im.module.room.holder.ChatBaseShareSmallHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
