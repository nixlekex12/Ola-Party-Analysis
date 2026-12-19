package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatGameInviteSendHolder extends AbstractChatGameInviteHolder {

    @NotNull
    public static final a Companion = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatGameInviteSendHolder$a$a, reason: collision with other inner class name */
        public static final class C2585a extends BaseItemBinder<com.yy.im.model.a, ChatGameInviteSendHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2585a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatGameInviteSendHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.im_item_game_invite_send, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…                   false)");
                return new ChatGameInviteSendHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, ChatGameInviteSendHolder> a(@Nullable com.yy.hiyo.mvp.base.h r2) {
            return new C2585a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatGameInviteSendHolder(@NotNull View r2, @Nullable com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        ((YYConstraintLayout) r2.findViewById(R.id.ctyt_game_invite_bg)).setBackgroundResource(com.yy.im.l.a.d());
    }

    @Override // com.yy.im.module.room.holder.AbstractChatGameInviteHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }
}
