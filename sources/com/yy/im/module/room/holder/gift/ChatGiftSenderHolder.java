package com.yy.im.module.room.holder.gift;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.f;
import com.yy.base.memoryrecycle.views.g;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatGiftSenderHolder extends ChatGiftBaseHolder {

    @NotNull
    public static final a Companion = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.gift.ChatGiftSenderHolder$a$a, reason: collision with other inner class name */
        public static final class C2616a extends BaseItemBinder<com.yy.im.model.a, ChatGiftSenderHolder> {
            final /* synthetic */ h b;

            C2616a(h r1) {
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
            protected ChatGiftSenderHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_im_item_gift_right, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(\n      …                        )");
                return new ChatGiftSenderHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatGiftSenderHolder> a(@Nullable h r2) {
            return new C2616a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatGiftSenderHolder(@NotNull View r2, @Nullable h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
    }

    @Override // com.yy.im.module.room.holder.gift.ChatGiftBaseHolder
    public int getGiftMsg() {
        return R.string.im_send_gift;
    }

    @Override // com.yy.im.module.room.holder.gift.ChatGiftBaseHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(g r1, Animation r2) {
        f.a(this, r1, r2);
    }

    @Override // com.yy.im.module.room.holder.gift.ChatGiftBaseHolder
    public void setData(@NotNull com.yy.im.model.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        ImMessageDBBean r0 = r2.a;
        if (r0 == null) goto L5;
        int r1 = r0.getReserveInt3();
    L6:
        if (r1 > 0) goto L11;
        com.yy.im.module.room.refactor.a r3 = getEventCallback();
        if (r3 == null) goto L12;
        r3.J(r2);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.yy.im.module.room.holder.gift.ChatGiftBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
