package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatCreateTeamUpChannelTipHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String gid;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatCreateTeamUpChannelTipHolder$a$a, reason: collision with other inner class name */
        public static final class C2575a extends BaseItemBinder<com.yy.im.model.a, ChatCreateTeamUpChannelTipHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2575a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatCreateTeamUpChannelTipHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_im_create_team_up_channel_tip, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…annel_tip, parent, false)");
                return new ChatCreateTeamUpChannelTipHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatCreateTeamUpChannelTipHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "mvpContext");
            return new C2575a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatCreateTeamUpChannelTipHolder(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super(r2, r3);
        this.gid = "";
        r2.setOnClickListener(new z(this));
    }

    private static final void _init_$lambda$0(ChatCreateTeamUpChannelTipHolder r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.im.module.room.refactor.a r2 = r0.getEventCallback();
        if (r2 == null) goto L6;
        r2.p(r0.gid);
        return;
    }

    public static /* synthetic */ void s(ChatCreateTeamUpChannelTipHolder r0, View r1) {
        _init_$lambda$0(r0, r1);
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        String r3 = r2.a.getGameId();
        if (r3 == null) goto L6;
        this.gid = r3;
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }
}
