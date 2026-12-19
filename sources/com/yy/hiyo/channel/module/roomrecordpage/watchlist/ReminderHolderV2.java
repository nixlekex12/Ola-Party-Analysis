package com.yy.hiyo.channel.module.roomrecordpage.watchlist;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.i1;
import com.yy.hiyo.channel.databinding.a5;
import com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.RoomRecordHolderDrawableHelperKt;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.extensions.k;
import com.yy.weight.span.ChainSpan;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.NoticeChannelInfo;
import net.ihago.channel.srv.edge.NoticeChannelRoomInnerUser;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ReminderHolderV2 extends BaseItemBinder.ViewHolder<i1> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final a5 b;

    @NotNull
    private final Function1<Long, Boolean> c;
    private boolean d;

    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.roomrecordpage.watchlist.ReminderHolderV2$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1530a extends BaseItemBinder<i1, ReminderHolderV2> {
            final /* synthetic */ Function1<Long, Boolean> b;
            final /* synthetic */ Function1<i1, Unit> c;
            final /* synthetic */ Function1<Integer, Integer> d;
            final /* synthetic */ Function2<i1, Integer, Unit> f;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.module.roomrecordpage.watchlist.ReminderHolderV2$a$a$a, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class RunnableC1531a implements Runnable {
                final /* synthetic */ i1 a;
                final /* synthetic */ Function1 b;
                final /* synthetic */ ReminderHolderV2 c;

                public RunnableC1531a(i1 r1, Function1 r2, ReminderHolderV2 r3) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    a.a(ReminderHolderV2.f, this.a, this.b, this.c);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C1530a(Function1<? super Long, Boolean> r1, Function1<? super i1, Unit> r2, Function1<? super Integer, Integer> r3, Function2<? super i1, ? super Integer, Unit> r4) {
                this.b = r1;
                this.c = r2;
                this.d = r3;
                this.f = r4;
            }

            public static /* synthetic */ void q(Function1 r0, i1 r1, Function1 r2, ReminderHolderV2 r3, View r4) {
                t(r0, r1, r2, r3, r4);
            }

            public static /* synthetic */ void r(Function2 r0, i1 r1, C1530a r2, ReminderHolderV2 r3, View r4) {
                u(r0, r1, r2, r3, r4);
            }

            private static final void t(Function1 r0, i1 r1, Function1 r2, ReminderHolderV2 r3, View r4) {
                Intrinsics.checkNotNullParameter(r0, "$listener");
                Intrinsics.checkNotNullParameter(r1, "$item");
                Intrinsics.checkNotNullParameter(r2, "$getRowNum");
                Intrinsics.checkNotNullParameter(r3, "$holder");
                r0.invoke(r1);
                if (u.O() == false) goto L5;
                u.S(new RunnableC1531a(r1, r2, r3));
                return;
            L5:
                a.a(ReminderHolderV2.f, r1, r2, r3);
            }

            private static final void u(Function2 r0, i1 r1, C1530a r2, ReminderHolderV2 r3, View r4) {
                Intrinsics.checkNotNullParameter(r0, "$reminderListener");
                Intrinsics.checkNotNullParameter(r1, "$item");
                Intrinsics.checkNotNullParameter(r2, "this$0");
                Intrinsics.checkNotNullParameter(r3, "$holder");
                r0.invoke(r1, Integer.valueOf(r2.c(r3)));
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                s((ReminderHolderV2) r1, (i1) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return v(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, i1 r2) {
                s((ReminderHolderV2) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return v(r1, r2);
            }

            protected void s(@NotNull final ReminderHolderV2 r5, @NotNull final i1 r6) {
                Intrinsics.checkNotNullParameter(r5, "holder");
                Intrinsics.checkNotNullParameter(r6, "item");
                super.l(r5, r6);
                View r0 = r5.itemView;
                final Function1<i1, Unit> r1 = this.c;
                final Function1<Integer, Integer> r2 = this.d;
                r0.setOnClickListener(new e(r1, r6, r2, r5));
                YYTextView r3 = r5.y().p;
                final Function2<i1, Integer, Unit> r4 = this.f;
                r3.setOnClickListener(new f(r4, r6, this, r5));
            }

            @NotNull
            protected ReminderHolderV2 v(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                a5 r8 = a5.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                return new ReminderHolderV2(r8, this.b);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = a5.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(a r0, i1 r1, Function1 r2, ReminderHolderV2 r3) {
            r0.c(r1, r2, r3);
        }

        private final void c(i1 r10, Function1<? super Integer, Integer> r11, ReminderHolderV2 r12) {
            SpannableStringBuilder r0 = new SpannableStringBuilder();
            List<NoticeChannelRoomInnerUser> r1 = r10.a().room_users;
            boolean r2 = false;
            if (r1 == null) goto L11;
            Iterator<T> r3 = r1.iterator();
            int r4 = 0;
            int r5 = 0;
        L6:
            if (r3.hasNext() == false) goto L12;
            NoticeChannelRoomInnerUser r6 = (NoticeChannelRoomInnerUser) r3.next();
            StringBuilder r7 = new StringBuilder();
            r7.append(r6.uid);
            r7.append('#');
            r0.append(r7.toString());
            com.yy.hiyo.relation.base.a r8 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
            Long r9 = r6.uid;
            Intrinsics.checkNotNullExpressionValue(r9, "it.uid");
            if (r8.zE(r9.longValue()).isFriend() == true) goto L9;
            r4 = r4 + 1;
            goto L6
        L9:
            r5 = r5 + 1;
        L12:
            com.yy.yylite.commonbase.hiido.a r13 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_page_item_click");
            String r14 = "1";
            if (Intrinsics.c(r10.a().owner, r10.a().uid) == false) goto L15;
            String r15 = "1";
        L16:
            com.yy.yylite.commonbase.hiido.a r16 = r13.p("role_type", r15).p("other_uid", r0.toString());
            NoticeChannelInfo r17 = r10.a();
            Integer r18 = null;
            if (r17 == null) goto L19;
            String r19 = r17.plugin_id;
        L20:
            com.yy.yylite.commonbase.hiido.a r20 = r16.p("gid", String.valueOf(r19));
            NoticeChannelInfo r21 = r10.a();
            if (r21 == null) goto L23;
            String r22 = r21.channel_id;
        L24:
            com.yy.yylite.commonbase.hiido.a r23 = r20.p("roomid", String.valueOf(r22)).p("follower_num", String.valueOf(r4)).p("token", r10.b());
            NoticeChannelInfo r24 = r10.a();
            if (r24 == null) goto L27;
            boolean r25 = Intrinsics.c(r24.is_video_open, Boolean.TRUE);
        L28:
            if (r25 == false) goto L30;
            String r26 = "1";
        L31:
            com.yy.yylite.commonbase.hiido.a r27 = r23.p("radio_model", r26);
            NoticeChannelInfo r28 = r10.a();
            if (r28 == null) goto L34;
            r18 = r28.player_num;
        L34:
            com.yy.yylite.commonbase.hiido.a r29 = r27.p("room_num", String.valueOf(r18));
            String r110 = r10.b();
            Intrinsics.checkNotNullExpressionValue(r110, "item.token");
            if (r110.length() != 0) goto L37;
            r2 = true;
        L37:
            if (r2 == false) goto L39;
            r14 = "2";
        L39:
            com.yy.yylite.commonbase.hiido.i.O(r29.p("distribute", r14).p("friend_num", String.valueOf(r5)).p("num_id", String.valueOf(r11.invoke(Integer.valueOf(r12.getAbsoluteAdapterPosition())).intValue())));
            return;
        L30:
            r26 = "2";
            goto L31
        L27:
            r25 = false;
            goto L28
        L23:
            r22 = null;
            goto L24
        L19:
            r19 = null;
            goto L20
        L15:
            r15 = "2";
            goto L16
        L11:
            r4 = 0;
            r5 = 0;
            goto L12
        }

        @NotNull
        public final BaseItemBinder<i1, ReminderHolderV2> b(@NotNull Function1<? super i1, Unit> r2, @NotNull Function2<? super i1, ? super Integer, Unit> r3, @NotNull Function1<? super Long, Boolean> r4, @NotNull Function1<? super Integer, Integer> r5) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            Intrinsics.checkNotNullParameter(r3, "reminderListener");
            Intrinsics.checkNotNullParameter(r4, "isReminder");
            Intrinsics.checkNotNullParameter(r5, "getRowNum");
            return new C1530a(r4, r2, r5, r3);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ReminderHolderV2 a;
        final /* synthetic */ com.yy.hiyo.dyres.inner.d b;

        b(ReminderHolderV2 r1, com.yy.hiyo.dyres.inner.d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            if (this.a.y().m != null) goto L5;
            return;
        L5:
            if (Intrinsics.c(this.a.y().m.getTag(), this.b) == true) goto L7;
            return;
        L7:
            YYSvgaImageView r3 = this.a.y().m;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.onlineSvga");
            k.Y(r3);
            this.a.y().m.A();
            ReminderHolderV2.w(this.a, true);
        }
    }

    static {
        f = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReminderHolderV2(@NotNull a5 r3, @NotNull Function1<? super Long, Boolean> r4) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        Intrinsics.checkNotNullParameter(r4, "isReminder");
        super(r3.b());
        this.b = r3;
        this.c = r4;
        YYTextView r5 = r3.r;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvPlugin");
        k.H(r5);
        r3.q.setOnClickListener(new d());
        YYTextView r6 = r3.r;
        FontUtils.FontType r0 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r6, FontUtils.b(r0));
        FontUtils.d(r3.t, FontUtils.b(r0));
        FontUtils.d(r3.s, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        r3.o.setGravity(8388611);
    }

    private static final void A(ReminderHolderV2 r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        NoticeChannelRoomInnerUser r3 = (NoticeChannelRoomInnerUser) r2.get(0);
        if (r3 == null) goto L5;
        String r4 = r3.nick;
    L6:
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        r1.F(r4, 2);
        return;
    L5:
        r4 = null;
        goto L6
    }

    private static final void B(ReminderHolderV2 r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        NoticeChannelRoomInnerUser r0 = (NoticeChannelRoomInnerUser) r2.get(0);
        if (r0 == null) goto L5;
        String r3 = r0.nick;
    L6:
        if (r3 != null) goto L8;
        r3 = "";
    L8:
        r1.F(r3, r2.size());
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void D() {
        this.d = false;
        YYSvgaImageView r0 = this.b.m;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.onlineSvga");
        k.J(r0);
        this.b.m.I();
    }

    private final void F(String r4, int r5) {
        if (r4.length() < 8) goto L6;
        StringBuilder r0 = new StringBuilder();
        String r6 = r4.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
        r0.append(r6);
        r0.append("...");
        ChainSpan.b.c(ChainSpan.h, null, 1, null).append(x0.l(R.string.tips_more_follow_friends_in_room, new Object[]{r0.toString(), Integer.valueOf(r5)})).a(new ReminderHolderV2$setEllipsis$1(this)).build();
        return;
    }

    private final void G(int r3, int r4) {
        if (r4 <= 1) goto L5;
        return;
    L5:
        YYSvgaImageView r5 = this.b.m;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.onlineSvga");
        k.Y(r5);
        com.yy.hiyo.dyres.inner.d r6 = com.yy.appbase.c.i;
        Intrinsics.checkNotNullExpressionValue(r6, "svga_common_in_room");
        this.b.m.setTag(r6);
        DyResLoader.a.k(this.b.m, r6, new b(this, r6));
    }

    private final void H(int r7, String r8) {
        r.z(RoomRecordHolderDrawableHelperKt.u(), new com.yy.hiyo.channel.module.roomrecordpage.watchlist.a());
        Iterator<T> r0 = RoomRecordHolderDrawableHelperKt.u().iterator();
    L4:
        if (r0.hasNext() == false) goto L20;
        Object r1 = r0.next();
        com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e r2 = (com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e) r1;
        boolean r4 = true;
        if (r2.a().length() <= 0) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L13;
        if (Intrinsics.c(r2.a(), r8) == false) goto L13;
    L18:
        if (r4 == false) goto L4;
    L21:
        com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e r5 = (com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e) r1;
        if (r5 != null) goto L24;
        r5 = RoomRecordHolderDrawableHelperKt.j();
    L24:
        YYTextView r9 = this.b.r;
        if (Intrinsics.c(r8, "wangguojizhan_yuyinfang") == false) goto L30;
        GameInfo r10 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid("wangguojizhan_yuyinfang");
        if (r10 == null) goto L30;
        String r11 = r10.getGname();
        if (r11 == null) goto L30;
    L31:
        r9.setText(r11);
        this.b.r.setTextColor(com.yy.base.utils.i.e(r5.e()));
        DyResLoader.a.f(this.b.c, r5.b());
        return;
    L30:
        r11 = p1.b(x0.k(r5.d()));
    L13:
        if (r2.c() > 0) goto L15;
    L17:
        r4 = false;
        goto L18
    L15:
        if (r2.c() != r7) goto L17;
    L8:
        r3 = false;
        goto L9
    L20:
        r1 = null;
        goto L21
    }

    private static final int I(com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e r3, com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e r4) {
        boolean r2 = false;
        if (r3.a().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L13;
        if (r4.a().length() <= 0) goto L10;
        boolean r1 = true;
    L11:
        if (r1 == false) goto L13;
    L22:
        return 0;
    L10:
        r1 = false;
    L13:
        if (r3.a().length() != 0) goto L15;
        boolean r5 = true;
    L16:
        if (r5 == false) goto L24;
        if (r4.a().length() != 0) goto L20;
        boolean r6 = true;
    L21:
        if (r6 == false) goto L24;
    L20:
        r6 = false;
    L24:
        if (r3.a().length() <= 0) goto L26;
        r2 = true;
    L26:
        if (r2 == false) goto L29;
        return -1;
    L29:
        return 1;
    L15:
        r5 = false;
        goto L16
    L5:
        r0 = false;
        goto L6
    }

    private final void J(UserInfoKS r4) {
        Function1<Long, Boolean> r0 = this.c;
        if (r4 == null) goto L5;
        Long r5 = Long.valueOf(r4.uid);
    L7:
        if (r0.invoke(Long.valueOf(CommonExtensionsKt.p(r5))).booleanValue() == false) goto L9;
        YYTextView r6 = this.b.p;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tvNotify");
        k.E(r6);
        YYTextView r7 = this.b.q;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvNotifyComplete");
        k.Y(r7);
        return;
    L9:
        YYTextView r8 = this.b.p;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvNotify");
        k.Y(r8);
        YYTextView r9 = this.b.q;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tvNotifyComplete");
        k.E(r9);
        return;
    L5:
        r5 = null;
        goto L7
    }

    private final void K() {
        NoticeChannelInfo r0 = getData().a();
        Object r2 = null;
        if (r0 == null) goto L14;
        List<NoticeChannelRoomInnerUser> r1 = r0.room_users;
        if (r1 == null) goto L14;
        Iterator<T> r3 = r1.iterator();
    L8:
        if (r3.hasNext() == false) goto L12;
        Object r4 = r3.next();
        com.yy.hiyo.cp.base.a r5 = (com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class);
        Long r6 = ((NoticeChannelRoomInnerUser) r4).uid;
        Intrinsics.checkNotNullExpressionValue(r6, "it.uid");
        if (r5.gg(r6.longValue()) == false) goto L8;
    L13:
        NoticeChannelRoomInnerUser r7 = (NoticeChannelRoomInnerUser) r4;
    L16:
        if (r7 == null) goto L19;
        this.b.n.setBackgroundResource(R.drawable.bg_cp_tag);
        this.b.n.setTextColor(com.yy.base.utils.i.e("#d80074"));
        this.b.n.setText(x0.k(R.string.tips_cp_tag));
        YYTextView r8 = this.b.n;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvFriend");
        k.Y(r8);
        return;
    L19:
        NoticeChannelInfo r9 = getData().a();
        if (r9 == null) goto L30;
        List<NoticeChannelRoomInnerUser> r10 = r9.room_users;
        if (r10 == null) goto L30;
        Iterator<T> r11 = r10.iterator();
    L25:
        if (r11.hasNext() == false) goto L29;
        Object r12 = r11.next();
        com.yy.hiyo.relation.base.a r13 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        Long r14 = ((NoticeChannelRoomInnerUser) r12).uid;
        Intrinsics.checkNotNullExpressionValue(r14, "it.uid");
        if (r13.zE(r14.longValue()).isFriend() == false) goto L25;
        r2 = r12;
    L29:
        r2 = (NoticeChannelRoomInnerUser) r2;
    L30:
        YYTextView r15 = this.b.n;
        if (r2 == null) goto L33;
        r15.setText(x0.k(R.string.friend));
        this.b.n.setTextColor(com.yy.base.utils.i.e("#000000"));
        this.b.n.setBackgroundResource(R.drawable.bg_26ffef16_2);
        YYTextView r16 = this.b.n;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.tvFriend");
        k.Y(r16);
        return;
    L33:
        Intrinsics.checkNotNullExpressionValue(r15, "binding.tvFriend");
        k.E(r15);
        return;
    L12:
        r4 = null;
    L14:
        r7 = null;
        goto L16
    }

    private static final void _init_$lambda$0(View r1) {
        ToastUtils.l(com.yy.base.g.b, R.string.have_reminder_tips);
    }

    public static /* synthetic */ int s(com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e r0, com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.e r1) {
        return I(r0, r1);
    }

    public static /* synthetic */ void t(ReminderHolderV2 r0, List r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void u(View r0) {
        _init_$lambda$0(r0);
    }

    public static /* synthetic */ void v(ReminderHolderV2 r0, List r1) {
        A(r0, r1);
    }

    public static final /* synthetic */ void w(ReminderHolderV2 r0, boolean r1) {
        r0.d = r1;
    }

    private final String x(String r4) {
        StringBuilder r0 = new StringBuilder();
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0.append(r4);
        r0.append(x1.v(w0.d(54.0f), w0.d(54.0f), true));
        return r0.toString();
    }

    private final void z(i1 r12) {
        NoticeChannelInfo r0 = r12.a();
        String r1 = null;
        if (r0 == null) goto L5;
        final List<NoticeChannelRoomInnerUser> r2 = r0.room_users;
    L6:
        String r3 = "";
        if (r2 != null) goto L9;
    L30:
        this.b.d.setVisibility(0);
        this.b.j.setVisibility(8);
        this.b.k.setVisibility(8);
        this.b.g.setVisibility(8);
        this.b.h.setVisibility(8);
        this.b.i.setVisibility(8);
        UserInfoKS r4 = r12.c();
        if (r4 == null) goto L33;
        String r5 = r4.avatar;
    L34:
        x(r5);
        UserInfoKS r6 = r12.c();
        if (r6 == null) goto L37;
        String r7 = r6.avatar;
    L38:
        com.yy.base.imageloader.g.R(this.b.d, x(r7), R.drawable.icon_avatar_default_female);
        YYTextView r8 = this.b.o;
        UserInfoKS r13 = r12.c();
        if (r13 == null) goto L41;
        r1 = r13.nick;
    L41:
        if (r1 == null) goto L44;
        r3 = r1;
    L44:
        r8.setText(r3);
        return;
    L37:
        r7 = null;
        goto L38
    L33:
        r5 = null;
        goto L34
    L9:
        if (r2.size() <= 1) goto L30;
        if (r2.size() != 2) goto L22;
        this.b.d.setVisibility(4);
        this.b.j.setVisibility(0);
        this.b.k.setVisibility(0);
        this.b.g.setVisibility(8);
        this.b.h.setVisibility(8);
        this.b.i.setVisibility(8);
        com.yy.base.imageloader.g.R(this.b.j, x(r2.get(0).avatar), R.drawable.icon_avatar_default_female);
        com.yy.base.imageloader.g.R(this.b.k, x(r2.get(1).avatar), R.drawable.icon_avatar_default_female);
        Object[] r14 = new Object[2];
        NoticeChannelRoomInnerUser r9 = r2.get(0);
        if (r9 == null) goto L16;
        r1 = r9.nick;
    L16:
        if (r1 == null) goto L19;
        r3 = r1;
    L19:
        r14[0] = r3;
        r14[1] = 2;
        this.b.o.setText(x0.l(R.string.tips_more_follow_friends_in_room, r14));
        YYTextView r15 = this.b.o;
        Runnable r10 = new com.yy.hiyo.channel.module.roomrecordpage.watchlist.b(this, r2);
    L20:
        r15.post(r10);
        return;
    L22:
        if (r2.size() < 3) goto L47;
        this.b.d.setVisibility(4);
        this.b.j.setVisibility(8);
        this.b.k.setVisibility(8);
        this.b.g.setVisibility(0);
        this.b.h.setVisibility(0);
        this.b.i.setVisibility(0);
        com.yy.base.imageloader.g.R(this.b.g, x(r2.get(0).avatar), R.drawable.icon_avatar_default_female);
        com.yy.base.imageloader.g.R(this.b.h, x(r2.get(1).avatar), R.drawable.icon_avatar_default_female);
        com.yy.base.imageloader.g.R(this.b.i, x(r2.get(2).avatar), R.drawable.icon_avatar_default_female);
        Object[] r16 = new Object[2];
        NoticeChannelRoomInnerUser r11 = r2.get(0);
        if (r11 == null) goto L26;
        r1 = r11.nick;
    L26:
        if (r1 == null) goto L29;
        r3 = r1;
    L29:
        r16[0] = r3;
        r16[1] = Integer.valueOf(r2.size());
        this.b.o.setText(x0.l(R.string.tips_more_follow_friends_in_room, r16));
        r15 = this.b.o;
        r10 = new c(this, r2);
        goto L20
    L47:
        return;
    L5:
        r2 = null;
        goto L6
    }

    public void C(@Nullable i1 r1, @Nullable List<Object> r2) {
        super.onPartialUpdate(r1, r2);
        if (r1 == null) goto L6;
        J(r1.c());
        return;
    }

    public void E(@NotNull i1 r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        YYTextView r0 = this.b.o;
        UserInfoKS r1 = r7.c();
        Integer r2 = null;
        Long r3 = null;
        if (r1 == null) goto L5;
        String r4 = r1.nick;
    L6:
        String r5 = "";
        if (r4 != null) goto L9;
        r4 = "";
    L9:
        r0.setText(r4);
        YYTextView r6 = this.b.t;
        NoticeChannelInfo r8 = r7.a();
        if (r8 == null) goto L12;
        String r9 = r8.channel_name;
    L13:
        if (r9 != null) goto L15;
        r9 = "";
    L15:
        r6.setText(r9);
        K();
        z(r7);
        YYTextView r10 = this.b.s;
        NoticeChannelInfo r11 = r7.a();
        if (r11 == null) goto L18;
        Integer r12 = r11.player_num;
    L19:
        r10.setText(String.valueOf(CommonExtensionsKt.o(r12)));
        D();
        if (this.b.s.getText().equals("0") == false) goto L25;
        YYTextView r13 = this.b.t;
        StringBuilder r14 = new StringBuilder();
        r14.append(x0.k(R.string.online_text));
        r14.append(' ');
        NoticeChannelInfo r15 = r7.a();
        if (r15 == null) goto L24;
        r3 = r15.offline_at;
    L24:
        r14.append(CommonExtensionsKt.f(r3));
        r13.setText(r14.toString());
        YYTextView r16 = this.b.s;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.tvRoomCount");
        k.E(r16);
        YYTextView r17 = this.b.r;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.tvPlugin");
        k.E(r17);
        YYTextView r18 = this.b.p;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.tvNotify");
        k.Y(r18);
        J(r7.c());
        return;
    L25:
        NoticeChannelInfo r19 = r7.a();
        if (r19 == null) goto L28;
        Integer r20 = r19.plugin_type;
    L29:
        int r21 = CommonExtensionsKt.o(r20);
        NoticeChannelInfo r22 = r7.a();
        if (r22 == null) goto L32;
        String r23 = r22.plugin_id;
    L33:
        if (r23 == null) goto L36;
        r5 = r23;
    L36:
        H(r21, r5);
        YYTextView r24 = this.b.s;
        Intrinsics.checkNotNullExpressionValue(r24, "binding.tvRoomCount");
        k.Y(r24);
        YYTextView r25 = this.b.p;
        Intrinsics.checkNotNullExpressionValue(r25, "binding.tvNotify");
        k.E(r25);
        NoticeChannelInfo r26 = r7.a();
        if (r26 == null) goto L39;
        r2 = r26.plugin_type;
    L39:
        int r27 = CommonExtensionsKt.o(r2);
        NoticeChannelInfo r28 = r7.a();
        if (r28 == null) goto L44;
        List<NoticeChannelRoomInnerUser> r29 = r28.room_users;
        if (r29 == null) goto L44;
        int r30 = r29.size();
    L45:
        G(r27, r30);
        return;
    L44:
        r30 = 0;
        goto L45
    L32:
        r23 = null;
        goto L33
    L28:
        r20 = null;
        goto L29
    L18:
        r12 = null;
        goto L19
    L12:
        r9 = null;
        goto L13
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(i1 r1, List r2) {
        C(r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        StringBuilder r0 = new StringBuilder();
        r0.append("onViewAttach  channel_id ");
        NoticeChannelInfo r1 = getData().a();
        if (r1 == null) goto L5;
        String r2 = r1.channel_id;
    L6:
        r0.append(r2);
        r0.append(' ');
        m.b("channel_id", r0.toString(), new Object[0]);
        if (this.d == false) goto L10;
        this.b.m.A();
        return;
    L10:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.b.m.I();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(i1 r1) {
        E(r1);
    }

    @NotNull
    public final a5 y() {
        return this.b;
    }
}
