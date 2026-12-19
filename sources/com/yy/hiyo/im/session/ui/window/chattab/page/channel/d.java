package com.yy.hiyo.im.session.ui.window.chattab.page.channel;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.l0;
import com.yy.appbase.unifyconfig.config.m0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.k1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.im.session.base.data.RedPoint;
import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.hiyo.im.session.ui.window.chattab.tab.ChannelTab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d implements e {

    @NotNull
    private final ChannelTab a;

    @NotNull
    private final ChannelInfoComponent2Data b;

    public static final class a extends androidx.databinding.j.a {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // androidx.databinding.j.a
        public void a(@Nullable androidx.databinding.j r2, int r3) {
            boolean r4 = true;
            if (r3 != 27) goto L6;
        L9:
            if (r4 == false) goto L12;
            d.e(this.a);
            return;
        L12:
            return;
        L6:
            if (r3 == 48) goto L9;
            r4 = false;
            goto L9
        }
    }

    public static final class b implements d1.i {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void a(@Nullable com.yy.hiyo.channel.base.service.j r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l("ChannelInfoComponent2Se", "request member error " + r2 + ' ' + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r1, long r2, @Nullable List<ChannelUser> r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            d.d(this.a, r4);
        }
    }

    public static final class c implements com.yy.appbase.service.callback.t {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.l("ChannelInfoComponent2Se", "request member info failed " + r4 + ' ' + r3, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            this.a.getData().setChannelMember(r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.im.session.ui.window.chattab.page.channel.d$d, reason: collision with other inner class name */
    public /* synthetic */ class C1969d {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ChannelEntranceSession.MsgStyle.values().length];
            r0[ChannelEntranceSession.MsgStyle.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[ChannelEntranceSession.MsgStyle.AT_ME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[ChannelEntranceSession.MsgStyle.ACTIVITY.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[ChannelEntranceSession.MsgStyle.ANNOUNCEMENT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[ChannelEntranceSession.MsgStyle.CHANNEL_STATE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public d(@NotNull ChannelTab r4) {
        Intrinsics.checkNotNullParameter(r4, "channelTab");
        this.a = r4;
        this.b = new ChannelInfoComponent2Data();
        new com.yy.base.event.kvo.helper.a(this).d(r4.getRedPoint());
        ChannelInfoComponent2Data r0 = getData();
        String r1 = r4.getChannelItem().name;
        Intrinsics.checkNotNullExpressionValue(r1, "channelTab.channelItem.name");
        r0.setChannelName(r1);
        ChannelInfoComponent2Data r2 = getData();
        String r3 = r4.getChannelItem().channelAvatar;
        Intrinsics.checkNotNullExpressionValue(r3, "channelTab.channelItem.channelAvatar");
        r2.setChannelCover(r3);
        h();
        ChannelEntranceSession r5 = r4.getChannelSession();
        if (r5 == null) goto L5;
        r5.addOnPropertyChangedCallback(new a(this));
    L5:
        ServiceManagerProxy.c().d(com.yy.hiyo.channel.base.l.class, new com.yy.hiyo.im.session.ui.window.chattab.page.channel.c(this));
    }

    public static /* synthetic */ void b(d r0, com.yy.hiyo.channel.base.l r1) {
        c(r0, r1);
    }

    private static final void c(d r1, com.yy.hiyo.channel.base.l r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        f(r2, r1);
    }

    public static final /* synthetic */ void d(d r0, List r1) {
        g(r0, r1);
    }

    public static final /* synthetic */ void e(d r0) {
        r0.h();
    }

    private static final void f(com.yy.hiyo.channel.base.l r4, d r5) {
        com.yy.hiyo.channel.base.service.j r6 = r4.tm(r5.a.getChannelItem().cid);
        List<ChannelUser> r0 = r6.t3().D3(9, 0);
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        r6.t3().Ha(9, 0, new b(r5));
        return;
    L11:
        Intrinsics.checkNotNullExpressionValue(r0, "memberCache");
        g(r5, r0);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r3 = false;
        goto L9
    }

    private static final void g(d r4, List<? extends ChannelUser> r5) {
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r5, 10));
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r1.add(Long.valueOf(((ChannelUser) r6.next()).uid));
        goto L4
    L6:
        r0.O6(r1, new c(r4));
    }

    private final void h() {
        ChannelEntranceSession r0 = this.a.getChannelSession();
        CharSequence r1 = null;
        if (r0 == null) goto L5;
        ChannelEntranceSession.MsgStyle r2 = r0.K0();
    L6:
        if (r2 != null) goto L8;
        return;
    L8:
        int r3 = C1969d.a[r2.ordinal()];
        CharSequence r4 = "";
        if (r3 == 1) goto L80;
        String r5 = "#999999";
        if (r3 != 2) goto L13;
        ChannelInfoComponent2Data r6 = getData();
        k1.b[] r7 = new k1.b[1];
        String r8 = "[@" + x0.k(R.string.im_channel_at_you_tip) + ']';
        if (getData().getDoNotDisturb() == true) goto L75;
        r5 = "#FF4A6D";
    L75:
        r7[0] = new k1.c(r8, com.yy.base.utils.i.e(r5));
        SpannableStringBuilder r9 = k1.a(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "getSpannableString(\n    …      )\n                )");
        r6.setMsgTag(r9);
        ChannelInfoComponent2Data r10 = getData();
        ChannelEntranceSession r11 = this.a.getChannelSession();
        if (r11 == null) goto L78;
        r1 = r11.X;
    L78:
        if (r1 == null) goto L84;
    L61:
        r4 = r1;
    L84:
        r10.setMsgContent(r4);
        return;
    L13:
        if (r3 != 3) goto L15;
        ChannelInfoComponent2Data r12 = getData();
        k1.b[] r13 = new k1.b[1];
        String r14 = '[' + x0.k(R.string.im_channel_activity_tips) + ']';
        if (getData().getDoNotDisturb() == false) goto L65;
        int r15 = com.yy.base.utils.i.e("#999999");
    L66:
        r13[0] = new k1.c(r14, r15);
        SpannableStringBuilder r16 = k1.a(r13);
        Intrinsics.checkNotNullExpressionValue(r16, "getSpannableString(\n    …      )\n                )");
        r12.setMsgTag(r16);
        r10 = getData();
        ChannelEntranceSession r17 = this.a.getChannelSession();
        if (r17 == null) goto L69;
        r1 = r17.Z;
    L69:
        if (r1 != null) goto L61;
    L65:
        r15 = com.yy.base.utils.i.e("#FFC102");
        goto L66
    L15:
        if (r3 != 4) goto L17;
        ChannelInfoComponent2Data r18 = getData();
        SpannableStringBuilder r19 = k1.a(new k1.b[]{new k1.c(x0.k(R.string.im_entrance_session_prefix), com.yy.base.utils.i.e("#FFC102"))});
        Intrinsics.checkNotNullExpressionValue(r19, "getSpannableString(\n    …      )\n                )");
        r18.setMsgTag(r19);
        r10 = getData();
        ChannelEntranceSession r20 = this.a.getChannelSession();
        if (r20 == null) goto L59;
        r1 = r20.c0;
    L59:
        if (r1 != null) goto L61;
    L17:
        if (r3 != 5) goto L87;
        ChannelEntranceSession r21 = this.a.getChannelSession();
        if (r21 == null) goto L22;
        String r22 = r21.L0();
    L23:
        if (r22 != null) goto L25;
    L28:
        boolean r23 = true;
    L29:
        if (r23 == true) goto L47;
        com.yy.appbase.unifyconfig.config.a r24 = UnifyConfig.INSTANCE.getConfigData(BssCode.BASE_ROOM_STATUS_CONFIG);
        if ((r24 instanceof l0) == false) goto L33;
        l0 r25 = (l0) r24;
    L34:
        if (r25 == null) goto L47;
        m0 r26 = r25.a().a().get(r22);
        if (r26 == null) goto L47;
        int r27 = r26.b();
        if (r27 == 1) goto L45;
        if (r27 == 2) goto L43;
        if (r27 != 3) goto L45;
        int r28 = R.drawable.im_ico_party_entrance;
    L44:
        Drawable r29 = x0.e(r28);
    L46:
        ChannelInfoComponent2Data r30 = getData();
        SpannableStringBuilder r31 = k1.a(new k1.b[]{new k1.c("[", x0.b(R.color.color_00C96A)), new k1.c(r29), new k1.c(r26.a() + ']', x0.b(R.color.color_00C96A))});
        Intrinsics.checkNotNullExpressionValue(r31, "getSpannableString(\n    …                        )");
        r30.setMsgTag(r31);
        goto L47
    L43:
        r28 = R.drawable.im_game_span_ic;
    L45:
        r29 = x0.e(R.drawable.im_chat_span_ic);
        goto L46
    L33:
        r25 = null;
    L47:
        ChannelEntranceSession r32 = this.a.getChannelSession();
        if (r32 == null) goto L50;
        r1 = r32.B();
    L50:
        if (r1 == null) goto L54;
        r4 = r1;
    L54:
        if (Intrinsics.c(getData().getMsgContent(), r4) == true) goto L86;
        r10 = getData();
        goto L84
    L86:
        return;
    L25:
        if (r22.length() == 0) goto L28;
        r23 = false;
        goto L29
    L22:
        r22 = null;
        goto L23
    L87:
        return;
    L80:
        getData().setMsgTag("");
        r10 = getData();
        ChannelEntranceSession r33 = this.a.getChannelSession();
        if (r33 == null) goto L83;
        r1 = r33.B();
    L83:
        if (r1 != null) goto L61;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.im.session.ui.window.chattab.page.channel.e
    public void a() {
        ChannelInfoComponent2Data r0 = getData();
        String r1 = this.a.getChannelItem().name;
        Intrinsics.checkNotNullExpressionValue(r1, "channelTab.channelItem.name");
        r0.setChannelName(r1);
    }

    @KvoMethodAnnotation(name = "kvo_red_point_type", sourceClass = RedPoint.class)
    public final void doNotDisturb(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        RedPoint.Type r3 = (RedPoint.Type) r2.o();
        if (r3 != null) goto L6;
        r3 = RedPoint.Type.COUNT;
    L6:
        if (r3 != RedPoint.Type.RED_POINT) goto L8;
        boolean r4 = true;
    L10:
        if (r4 == getData().getDoNotDisturb()) goto L13;
        getData().setDoNotDisturb(r4);
        h();
        return;
    L13:
        return;
    L8:
        r4 = false;
        goto L10
    }

    @Override // com.yy.hiyo.im.session.ui.window.chattab.page.channel.e
    @NotNull
    public ChannelInfoComponent2Data getData() {
        return this.b;
    }

    @KvoMethodAnnotation(name = "kvo_red_point_count", sourceClass = RedPoint.class)
    public final void redPointChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        ChannelInfoComponent2Data r0 = getData();
        Integer r3 = (Integer) r2.o();
        if (r3 != null) goto L5;
        int r4 = 0;
    L6:
        r0.setUnreadNumber(r4);
        return;
    L5:
        r4 = r3.intValue();
        goto L6
    }
}
