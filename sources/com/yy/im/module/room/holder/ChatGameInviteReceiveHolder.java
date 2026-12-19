package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChatGameInviteReceiveHolder extends AbstractChatGameInviteHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.e binding;
    private com.yy.im.model.a itemData;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatGameInviteReceiveHolder$a$a, reason: collision with other inner class name */
        public static final class C2584a extends BaseItemBinder<com.yy.im.model.a, ChatGameInviteReceiveHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2584a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatGameInviteReceiveHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.im.databinding.e r5 = com.yy.im.databinding.e.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new ChatGameInviteReceiveHolder(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, ChatGameInviteReceiveHolder> a(@Nullable com.yy.hiyo.mvp.base.h r2) {
            return new C2584a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatGameInviteReceiveHolder(@NotNull com.yy.im.databinding.e r3, @Nullable com.yy.hiyo.mvp.base.h r4) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, r4);
        this.binding = r3;
        r3.j.setOnClickListener(new m0(this));
        r3.i.setBackgroundResource(com.yy.im.l.a.c());
    }

    private static final void _init_$lambda$0(ChatGameInviteReceiveHolder r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Object[] r6 = new Object[1];
        com.yy.im.model.a r0 = r4.itemData;
        com.yy.im.model.a r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("itemData");
        r0 = null;
    L5:
        r6[0] = r0;
        com.yy.base.logger.m.l("ChatGameInviteReceiveHolder", "user avatar click %s", r6);
        com.yy.im.module.room.refactor.a r7 = r4.getEventCallback();
        if (r7 == null) goto L13;
        com.yy.im.model.a r8 = r4.itemData;
        if (r8 != null) goto L10;
        Intrinsics.x("itemData");
    L11:
        r7.D(r1.a.getUid(), 8);
        return;
    L10:
        r1 = r8;
        goto L11
    }

    public static /* synthetic */ void v(ChatGameInviteReceiveHolder r0, View r1) {
        _init_$lambda$0(r0, r1);
    }

    @NotNull
    public final com.yy.im.databinding.e getBinding() {
        return this.binding;
    }

    @Override // com.yy.im.module.room.holder.AbstractChatGameInviteHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.im.module.room.holder.AbstractChatGameInviteHolder
    public void setData(@NotNull com.yy.im.model.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        CircleImageView r0 = this.binding.j.getCircleImageView();
        ImMessageDBBean r5 = r4.a;
        if (r5 == null) goto L5;
        UserInfoKS r6 = getUserInfo(r5.getUid());
    L6:
        showAvatar(r0, r6);
        return;
    L5:
        r6 = null;
        goto L6
    }

    @Override // com.yy.im.module.room.holder.AbstractChatGameInviteHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
