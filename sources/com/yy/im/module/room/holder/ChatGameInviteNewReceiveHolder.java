package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class ChatGameInviteNewReceiveHolder extends AbstractChatGameInviteNewHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.d binding;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatGameInviteNewReceiveHolder$a$a, reason: collision with other inner class name */
        public static final class C2581a extends BaseItemBinder<com.yy.im.model.a, ChatGameInviteNewReceiveHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2581a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatGameInviteNewReceiveHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.im.databinding.d r5 = com.yy.im.databinding.d.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent…                   false)");
                return new ChatGameInviteNewReceiveHolder(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, ChatGameInviteNewReceiveHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2581a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatGameInviteNewReceiveHolder(@NotNull com.yy.im.databinding.d r3, @NotNull com.yy.hiyo.mvp.base.h r4) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        Intrinsics.checkNotNullParameter(r4, "adapter");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, r4);
        this.binding = r3;
    }

    private static final void setData$lambda$2$lambda$1$lambda$0(ChatGameInviteNewReceiveHolder r1, ImMessageDBBean r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$it");
        com.yy.im.module.room.refactor.a r4 = r1.getEventCallback();
        if (r4 == null) goto L6;
        r4.D(r2.getUid(), 8);
        return;
    }

    public static /* synthetic */ void v(ChatGameInviteNewReceiveHolder r0, ImMessageDBBean r1, View r2) {
        setData$lambda$2$lambda$1$lambda$0(r0, r1, r2);
    }

    @NotNull
    public final com.yy.im.databinding.d getBinding() {
        return this.binding;
    }

    @Override // com.yy.im.module.room.holder.AbstractChatGameInviteNewHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.im.module.room.holder.AbstractChatGameInviteNewHolder
    public void setData(@NotNull com.yy.im.model.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        final ImMessageDBBean r5 = r4.a;
        if (r5 == null) goto L6;
        this.binding.b.setOnClickListener(new j0(this, r5));
        showAvatar(this.binding.b.getCircleImageView(), getUserInfo(r5.getUid()));
        return;
    }

    @Override // com.yy.im.module.room.holder.AbstractChatGameInviteNewHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
