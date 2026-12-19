package com.yy.im.module.room.holder;

import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatEnterTeamUpChannelSendHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final YYTextView channelNameTv;

    @NotNull
    private final YYTextView enterBtn;

    @NotNull
    private final RoundImageView gameAvatar;

    @NotNull
    private final RoundImageView gameBg;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatEnterTeamUpChannelSendHolder$a$a, reason: collision with other inner class name */
        public static final class C2578a extends BaseItemBinder<com.yy.im.model.a, ChatEnterTeamUpChannelSendHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2578a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatEnterTeamUpChannelSendHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_im_enter_team_up_channel_send, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…nnel_send, parent, false)");
                return new ChatEnterTeamUpChannelSendHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatEnterTeamUpChannelSendHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "mvpContext");
            return new C2578a(r2);
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Map<String, ? extends String>> {
        final /* synthetic */ String a;
        final /* synthetic */ ChatEnterTeamUpChannelSendHolder b;

        b(String r1, ChatEnterTeamUpChannelSendHolder r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Map<String, ? extends String> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Map<String, String> r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L6;
            String r4 = this.a;
            ChatEnterTeamUpChannelSendHolder r0 = this.b;
            String r5 = r2.get(r4);
            com.yy.base.imageloader.g.Q(ChatEnterTeamUpChannelSendHolder.access$getGameBg$p(r0), r5 + com.yy.base.utils.x1.s(75));
            return;
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatEnterTeamUpChannelSendHolder(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super(r2, r3);
        View r4 = r2.findViewById(R.id.ownerGameAvatar);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.ownerGameAvatar)");
        this.gameAvatar = (RoundImageView) r4;
        View r5 = r2.findViewById(R.id.iv_game_bg);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.iv_game_bg)");
        this.gameBg = (RoundImageView) r5;
        View r6 = r2.findViewById(R.id.tv_channel_name);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.tv_channel_name)");
        this.channelNameTv = (YYTextView) r6;
        View r7 = r2.findViewById(R.id.tv_enter);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.tv_enter)");
        this.enterBtn = (YYTextView) r7;
        r2.setOnClickListener(new h0());
    }

    private static final void _init_$lambda$0(View r0) {
    }

    public static final /* synthetic */ RoundImageView access$getGameBg$p(ChatEnterTeamUpChannelSendHolder r0) {
        return r0.gameBg;
    }

    public static /* synthetic */ void s(String r0, View r1) {
        setData$lambda$2(r0, r1);
    }

    private static final void setData$lambda$2(String r2, View r3) {
        Intrinsics.e(r2);
        EnterParam r4 = EnterParam.of(r2).Z(154).a0(new EntryInfo(FirstEntType.IM, "2", "2")).V();
        Message r5 = Message.obtain();
        r5.what = com.yy.appbase.a.d.f;
        r5.obj = r4;
        com.yy.framework.core.v.r().v(r5);
    }

    public static /* synthetic */ void t(View r0) {
        _init_$lambda$0(r0);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        ImMessageDBBean r0 = r7.a();
        String r1 = null;
        if (r0 == null) goto L5;
        final String r2 = r0.getRoomeId();
    L6:
        ImMessageDBBean r3 = r7.a();
        if (r3 == null) goto L9;
        String r4 = r3.getGameId();
    L10:
        ImMessageDBBean r8 = r7.a();
        if (r8 == null) goto L13;
        String r9 = r8.getRoomName();
    L14:
        com.yy.base.logger.m.l("ChatEnterTeamUpChannelSendHolder", "gid:" + r4, new Object[0]);
        if (TextUtils.isEmpty(r2) == true) goto L41;
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L21;
        com.yy.hiyo.channel.base.l r6 = (com.yy.hiyo.channel.base.l) r5.U(com.yy.hiyo.channel.base.l.class);
        if (r6 == null) goto L21;
        com.yy.hiyo.channel.base.service.j r10 = r6.tm(r2);
    L23:
        if (TextUtils.isEmpty(r4) == true) goto L37;
        ArrayList r11 = new ArrayList();
        Intrinsics.e(r4);
        r11.add(r4);
        if (r10 == null) goto L29;
        com.yy.hiyo.channel.base.service.c r12 = r10.W2();
        if (r12 == null) goto L29;
        r12.X2(r11, new b(r4, this));
    L29:
        com.yy.hiyo.game.service.i r13 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r13 == null) goto L32;
        GameInfo r14 = r13.getGameInfoByGid(r4);
    L33:
        RoundImageView r15 = this.gameAvatar;
        StringBuilder r16 = new StringBuilder();
        if (r14 == null) goto L36;
        r1 = r14.getIconUrl();
    L36:
        r16.append(r1);
        r16.append(com.yy.base.utils.x1.s(75));
        com.yy.base.imageloader.g.Q(r15, r16.toString());
        goto L37
    L32:
        r14 = null;
    L37:
        if (r9 == null) goto L39;
        this.channelNameTv.setText(r9);
    L39:
        this.enterBtn.setOnClickListener(new g0(r2));
        return;
    L21:
        r10 = null;
        goto L23
    L41:
        return;
    L13:
        r9 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
