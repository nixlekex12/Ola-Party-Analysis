package com.yy.hiyo.channel.plugins.chat.theme.services;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.component.music.MusicHelper;
import com.yy.hiyo.channel.service.themeroom.ChatThemeRoomData;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.themeroom.ActiveCoThemeTaskReq;
import net.ihago.channel.srv.themeroom.ActiveCoThemeTaskRes;
import net.ihago.channel.srv.themeroom.CloseThemeReq;
import net.ihago.channel.srv.themeroom.CloseThemeRes;
import net.ihago.channel.srv.themeroom.CoThemeInfo;
import net.ihago.channel.srv.themeroom.GetRoomConfigReq;
import net.ihago.channel.srv.themeroom.GetRoomConfigRes;
import net.ihago.channel.srv.themeroom.GetRoomInfoReq;
import net.ihago.channel.srv.themeroom.GetRoomInfoRes;
import net.ihago.channel.srv.themeroom.GetThemeCntsReq;
import net.ihago.channel.srv.themeroom.GetThemeCntsRes;
import net.ihago.channel.srv.themeroom.GetThemeConfigReq;
import net.ihago.channel.srv.themeroom.GetThemeConfigRes;
import net.ihago.channel.srv.themeroom.MicType;
import net.ihago.channel.srv.themeroom.OpenThemeReq;
import net.ihago.channel.srv.themeroom.OpenThemeRes;
import net.ihago.channel.srv.themeroom.ThemeCntInfo;
import net.ihago.channel.srv.themeroom.ThemeInfo;
import net.ihago.channel.srv.themeroom.ThemeLevel;
import net.ihago.channel.srv.themeroom.ThemeOpenTask;
import net.ihago.channel.srv.themeroom.ThemeProgress;
import net.ihago.channel.srv.themeroom.ThemeType;
import net.ihago.channel.srv.themeroom.UpdateThemeOwnerReq;
import net.ihago.channel.srv.themeroom.UpdateThemeOwnerRes;
import net.ihago.channel.srv.themeroom.UpgradeData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c extends com.yy.hiyo.channel.service.themeroom.e {

    @Nullable
    private Boolean d;

    @Nullable
    private ChatThemeRoomData f;

    @Nullable
    private com.yy.hiyo.channel.plugins.chat.theme.services.a g;

    @NotNull
    private final com.yy.hiyo.channel.service.themeroom.b h;

    @NotNull
    private final List<Function1<Boolean, Unit>> i;
    private boolean j;
    private boolean k;

    public static final class a extends k<CloseThemeRes> {
        a() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CloseThemeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("ChatThemeRoomService", "closeThemeRoom onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CloseThemeRes) r1, r2, r4);
        }

        public void x(@NotNull CloseThemeRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L5;
            m.l("ChatThemeRoomService", "closeThemeRoom", new Object[0]);
            return;
        L5:
            m.d("ChatThemeRoomService", "closeThemeRoom onError code: %d, reason: %s", new Object[]{Long.valueOf(r4), r6});
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftItemInfo>> {
        final /* synthetic */ com.yy.appbase.callback.b<List<GiftItemInfo>> a;

        b(com.yy.appbase.callback.b<List<GiftItemInfo>> r1) {
            this.a = r1;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r3) {
            this.a.O1(r3, new Object[0]);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r3, @Nullable String r4) {
            this.a.W8(r3, r4, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.chat.theme.services.c$c, reason: collision with other inner class name */
    public static final class C1571c extends k<GetRoomConfigRes> {
        final /* synthetic */ c g;
        final /* synthetic */ Function1<Boolean, Unit> h;

        /* JADX WARN: Multi-variable type inference failed */
        C1571c(c r1, Function1<? super Boolean, Unit> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRoomConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.h.invoke(Boolean.FALSE);
            m.d("ChatThemeRoomService", "hasPermission onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRoomConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetRoomConfigRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L5;
            c.Ej(this.g, r2.has_theme_privilege);
            Function1<Boolean, Unit> r4 = this.h;
            Boolean r6 = r2.has_theme_privilege;
            Intrinsics.checkNotNullExpressionValue(r6, "res.has_theme_privilege");
            r4.invoke(r6);
            return;
        L5:
            this.h.invoke(Boolean.FALSE);
            m.d("ChatThemeRoomService", "hasPermission onError code: %d, reason: %s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    public static final class d extends k<ActiveCoThemeTaskRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super Integer, ? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ActiveCoThemeTaskRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            Function2<Integer, String, Unit> r0 = this.g;
            if (r0 == null) goto L5;
            r0.invoke(Integer.valueOf(r4), r3);
        L5:
            m.d("ChatThemeRoomService", "openThemeActTask onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ActiveCoThemeTaskRes) r1, r2, r4);
        }

        public void x(@NotNull ActiveCoThemeTaskRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            if (r.u(r6) == false) goto L5;
            m.l("ChatThemeRoomService", "openThemeActTask", new Object[0]);
        L6:
            Function2<Integer, String, Unit> r9 = this.g;
            if (r9 == null) goto L10;
            r9.invoke(Integer.valueOf((int) r6), r5.result.errmsg);
            return;
        L10:
            return;
        L5:
            m.d("ChatThemeRoomService", "openThemeActTask onError code: %d, reason: %s", new Object[]{Long.valueOf(r6), r8});
            goto L6
        }
    }

    public static final class e extends k<OpenThemeRes> {
        final /* synthetic */ c g;
        final /* synthetic */ int h;
        final /* synthetic */ Function2<Integer, String, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        e(c r1, int r2, Function2<? super Integer, ? super String, Unit> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((OpenThemeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            Function2<Integer, String, Unit> r0 = this.i;
            if (r0 == null) goto L5;
            r0.invoke(Integer.valueOf(r4), r3);
        L5:
            m.d("ChatThemeRoomService", "openThemeRoom onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((OpenThemeRes) r1, r2, r4);
        }

        public void x(@NotNull OpenThemeRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            if (r.u(r6) == false) goto L10;
            m.l("ChatThemeRoomService", "openThemeRoom", new Object[0]);
            if (c.zj(this.g).h().indexOfKey(this.h) < 0) goto L11;
            long r0 = c.zj(this.g).h().get(this.h).longValue() - 1;
            if (r0 >= 0) goto L9;
            r0 = 0;
        L9:
            c.zj(this.g).h().put(this.h, Long.valueOf(r0));
            this.g.rj();
        L11:
            Function2<Integer, String, Unit> r9 = this.i;
            if (r9 == null) goto L15;
            r9.invoke(Integer.valueOf((int) r6), r5.result.errmsg);
            return;
        L15:
            return;
        L10:
            m.d("ChatThemeRoomService", "openThemeRoom onError code: %d, reason: %s", new Object[]{Long.valueOf(r6), r8});
            goto L11
        }
    }

    public static final class f implements com.yy.hiyo.channel.plugins.chat.theme.services.d {
        final /* synthetic */ c a;

        f(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.chat.theme.services.d
        public void a(@NotNull String r2, @NotNull ThemeOpenTask r3) {
            Intrinsics.checkNotNullParameter(r2, "cid");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            this.a.Th().setChatThemeActData(r3);
        }

        @Override // com.yy.hiyo.channel.plugins.chat.theme.services.d
        public void b(@NotNull String r5, @NotNull ThemeOpenTask r6) {
            Intrinsics.checkNotNullParameter(r5, "cid");
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            ChatThemeRoomData r0 = this.a.Th();
            r0.setOpenActNotify(new com.yy.hiyo.channel.service.themeroom.h(r5, r6, System.currentTimeMillis()));
            r0.setChatThemeActData(r6);
        }

        @Override // com.yy.hiyo.channel.plugins.chat.theme.services.d
        public void c(@NotNull String r4, int r5, int r6) {
            Intrinsics.checkNotNullParameter(r4, "cid");
            ChatThemeRoomData r7 = this.a.Th();
            r7.setChatThemeActData(null);
            r7.setOpenActNotify(null);
            r7.setCloseActNotify(new com.yy.hiyo.channel.service.themeroom.c(r4, r5, System.currentTimeMillis()));
        }

        @Override // com.yy.hiyo.channel.plugins.chat.theme.services.d
        public void d(@NotNull String r2, @NotNull UpgradeData r3) {
            Intrinsics.checkNotNullParameter(r2, "cid");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            this.a.Th().setChatThemeData(r3);
        }

        @Override // com.yy.hiyo.channel.plugins.chat.theme.services.d
        public void e(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            if (c.xj(this.a).t3().j1(com.yy.appbase.account.b.n()) == true) goto L5;
            return;
        L5:
            if (this.a.Th().isOpenedThemeRoom() == false) goto L9;
            int r4 = this.a.Th().getChangeOwnerNotify() + 1;
            this.a.Th().setChangeOwnerNotify(r4);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.chat.theme.services.d
        public void f(@NotNull String r4, int r5, int r6) {
            Intrinsics.checkNotNullParameter(r4, "cid");
            if (c.xj(this.a).t3().j1(com.yy.appbase.account.b.n()) == false) goto L5;
            this.a.Th().setInterruptThemeNotify(new com.yy.hiyo.channel.service.themeroom.f(r5, r6, System.currentTimeMillis()));
            return;
        L5:
            m.l("ChatThemeRoomService", "onHandleApplyOpenNewTheme ignore!", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.plugins.chat.theme.services.d
        public void g(@NotNull String r10, @NotNull UpgradeData r11, long r12) {
            Intrinsics.checkNotNullParameter(r10, "cid");
            Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
            com.yy.hiyo.channel.service.themeroom.b r0 = c.zj(this.a);
            Integer r1 = r11.theme_id;
            Intrinsics.checkNotNullExpressionValue(r1, "data.theme_id");
            ThemeInfo r2 = r0.k(r1.intValue());
            if (r2 != null) goto L5;
            String r3 = "";
        L12:
            int r4 = r11.cur_lv.intValue() - 1;
            Integer r5 = r11.cur_lv;
            Intrinsics.checkNotNullExpressionValue(r5, "data.cur_lv");
            com.yy.hiyo.channel.service.themeroom.j r6 = new com.yy.hiyo.channel.service.themeroom.j(r10, r4, r5.intValue(), r12, r3);
            ChatThemeRoomData r13 = this.a.Th();
            r13.setNearByEnd(false);
            r13.setUpgradeNotify(r6);
            r13.setChatThemeData(r11);
            return;
        L5:
            if (com.yy.base.g.a() <= 1) goto L7;
        L9:
            r3 = r2.upgrade_url;
        L10:
            Intrinsics.checkNotNullExpressionValue(r3, "{\n                      …                        }");
            goto L12
        L7:
            if (TextUtils.isEmpty(r2.low_upgrade_url) == true) goto L9;
            r3 = r2.low_upgrade_url;
            goto L10
        }

        @Override // com.yy.hiyo.channel.plugins.chat.theme.services.d
        public void h(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "cid");
            ChatThemeRoomData r0 = this.a.Th();
            c r1 = this.a;
            r0.setNearByEnd(false);
            r0.setChatThemeData(null);
            r0.setOpenNotify(null);
            r0.setUpgradeNotify(null);
            r0.setChangeOwnerNotify(0);
            r0.setCloseNotify(new com.yy.hiyo.channel.service.themeroom.d(r6, r1.fi(), System.currentTimeMillis()));
        }

        @Override // com.yy.hiyo.channel.plugins.chat.theme.services.d
        public void i(@NotNull String r9, @NotNull UpgradeData r10) {
            Intrinsics.checkNotNullParameter(r9, "cid");
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
            ChatThemeRoomData r0 = this.a.Th();
            r0.setNearByEnd(false);
            r0.setChatThemeData(r10);
            r0.setChatThemeActData(null);
            Integer r1 = r10.theme_id;
            Intrinsics.checkNotNullExpressionValue(r1, "data.theme_id");
            if (r1.intValue() <= 0) goto L6;
            r0.setOpenNotify(new com.yy.hiyo.channel.service.themeroom.i(r9, r10, false, System.currentTimeMillis()));
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.chat.theme.services.d
        public void j(@NotNull String r2, @NotNull UpgradeData r3) {
            Intrinsics.checkNotNullParameter(r2, "cid");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            UpgradeData r4 = this.a.Th().getChatThemeData();
            if (r4 == null) goto L5;
            Integer r5 = r4.theme_id;
        L7:
            if (Intrinsics.c(r5, r3.theme_id) == true) goto L9;
            return;
        L9:
            ChatThemeRoomData r6 = this.a.Th();
            r6.setNearByEnd(true);
            r6.setChatThemeData(r3);
            return;
        L5:
            r5 = null;
            goto L7
        }
    }

    public static final class g extends k<GetRoomInfoRes> {
        final /* synthetic */ c g;
        final /* synthetic */ n<UpgradeData, Boolean, ThemeOpenTask, Unit> h;

        /* JADX WARN: Multi-variable type inference failed */
        g(c r1, n<? super UpgradeData, ? super Boolean, ? super ThemeOpenTask, Unit> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRoomInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            n<UpgradeData, Boolean, ThemeOpenTask, Unit> r0 = this.h;
            if (r0 == null) goto L5;
            r0.invoke(null, Boolean.FALSE, null);
        L5:
            m.d("ChatThemeRoomService", "reqRoomInfo onError code: %d, reason: %s", new Object[]{Integer.valueOf(r5), r4});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRoomInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetRoomInfoRes r11, long r12, @Nullable String r14) {
            Intrinsics.checkNotNullParameter(r11, "res");
            super.w(r11, r12, r14);
            boolean r1 = true;
            Integer r2 = null;
            if (r.u(r12) == false) goto L40;
            ChatThemeRoomData r13 = this.g.Th();
            c r15 = this.g;
            n<UpgradeData, Boolean, ThemeOpenTask, Unit> r16 = this.h;
            ChatThemeRoomData r0 = r15.Th();
            Boolean r4 = r11.is_in_notify_time;
            Intrinsics.checkNotNullExpressionValue(r4, "res.is_in_notify_time");
            r0.setNearByEnd(r4.booleanValue());
            UpgradeData r3 = r15.Th().getChatThemeData();
            if (r3 == null) goto L7;
            Integer r5 = r3.theme_id;
        L8:
            if (r5 != null) goto L10;
            int r6 = 0;
        L12:
            if (r6 == 0) goto L19;
            Integer r7 = r11.upgrade_data.theme_id;
            if (r7 == null) goto L19;
            if (r7.intValue() != 0) goto L19;
            String r8 = c.xj(r15).e();
            Intrinsics.checkNotNullExpressionValue(r8, "channel.channelId");
            r13.setCloseNotify(new com.yy.hiyo.channel.service.themeroom.d(r8, r6, System.currentTimeMillis()));
        L19:
            ThemeOpenTask r9 = r15.Th().getChatThemeActData();
            if (r9 == null) goto L22;
            r2 = r9.theme_id;
        L22:
            if (r2 != null) goto L24;
            int r10 = 0;
        L25:
            if (r10 == 0) goto L37;
            ThemeOpenTask r17 = r11.theme_open_task;
            if (r17 == null) goto L34;
            Integer r18 = r17.theme_id;
            if (r18 == null) goto L34;
            if (r18.intValue() != 0) goto L34;
        L35:
            if (r1 == false) goto L37;
            String r19 = c.xj(r15).e();
            Intrinsics.checkNotNullExpressionValue(r19, "channel.channelId");
            r13.setCloseActNotify(new com.yy.hiyo.channel.service.themeroom.c(r19, r10, System.currentTimeMillis()));
        L34:
            r1 = false;
        L37:
            r13.setChatThemeActData(r11.theme_open_task);
            r13.setChatThemeData(r11.upgrade_data);
            if (r16 == null) goto L44;
            UpgradeData r110 = r11.upgrade_data;
            Boolean r111 = r11.is_in_notify_time;
            Intrinsics.checkNotNullExpressionValue(r111, "res.is_in_notify_time");
            r16.invoke(r110, r111, r11.theme_open_task);
            return;
        L44:
            return;
        L24:
            Intrinsics.checkNotNullExpressionValue(r2, "data().chatThemeActData?.theme_id ?: 0");
            r10 = r2.intValue();
            goto L25
        L10:
            Intrinsics.checkNotNullExpressionValue(r5, "data().chatThemeData?.theme_id ?: 0");
            r6 = r5.intValue();
            goto L12
        L7:
            r5 = null;
            goto L8
        L40:
            m.d("ChatThemeRoomService", "reqRoomInfo onError code: %d, reason: %s", new Object[]{Long.valueOf(r12), r14});
            n<UpgradeData, Boolean, ThemeOpenTask, Unit> r112 = this.h;
            if (r112 == null) goto L46;
            r112.invoke(null, Boolean.FALSE, null);
            return;
        }
    }

    @SourceDebugExtension
    public static final class h extends k<GetThemeConfigRes> {
        final /* synthetic */ c g;
        final /* synthetic */ boolean h;

        h(c r1, boolean r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetThemeConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            List r0 = c.Aj(this.g);
            c r1 = this.g;
            Iterator r2 = r0.iterator();
        L4:
            if (r2.hasNext() == false) goto L6;
            ((Function1) r2.next()).invoke(Boolean.valueOf(c.zj(r1).t()));
            goto L4
        L6:
            c.Aj(this.g).clear();
            c.Hj(this.g, false);
            m.d("ChatThemeRoomService", "reqThemeConfig onError code: %d, reason: %s", new Object[]{Integer.valueOf(r6), r5});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetThemeConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetThemeConfigRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            if (r.u(r6) == false) goto L9;
            com.yy.hiyo.channel.service.themeroom.b r9 = c.zj(this.g);
            List<ThemeInfo> r0 = r5.theme_infos;
            Intrinsics.checkNotNullExpressionValue(r0, "res.theme_infos");
            r9.d(r0);
            com.yy.hiyo.channel.service.themeroom.b r10 = c.zj(this.g);
            List<CoThemeInfo> r1 = r5.co_theme_infos;
            Intrinsics.checkNotNullExpressionValue(r1, "res.co_theme_infos");
            r10.b(r1);
            com.yy.hiyo.channel.service.themeroom.b r11 = c.zj(this.g);
            List<ThemeLevel> r2 = r5.theme_levels;
            Intrinsics.checkNotNullExpressionValue(r2, "res.theme_levels");
            r11.c(r2);
            com.yy.hiyo.channel.service.themeroom.b r12 = c.zj(this.g);
            List<ThemeProgress> r3 = r5.theme_progresses;
            Intrinsics.checkNotNullExpressionValue(r3, "res.theme_progresses");
            r12.e(r3);
            c.zj(this.g).u(r5.co_theme_entrance_conf);
            if (this.h == false) goto L10;
            com.yy.hiyo.channel.service.themeroom.b r13 = c.zj(this.g);
            List<ThemeCntInfo> r4 = r5.theme_cnt_infos;
            Intrinsics.checkNotNullExpressionValue(r4, "res.theme_cnt_infos");
            r13.a(r4);
            com.yy.hiyo.channel.service.themeroom.b r14 = c.zj(this.g);
            Long r7 = r5.cnt_add_last_time;
            Intrinsics.checkNotNullExpressionValue(r7, "res.cnt_add_last_time");
            r14.v(r7.longValue());
            if (TextUtils.isEmpty(com.yy.hiyo.channel.cbase.e.b.getString("key_bottom_chat_theme_room_red_dot_text", "")) == false) goto L10;
            this.g.rj();
        L10:
            List r15 = c.Aj(this.g);
            c r16 = this.g;
            Iterator r17 = r15.iterator();
        L12:
            if (r17.hasNext() == false) goto L18;
            Function1 r18 = (Function1) r17.next();
            if (r.u(r6) == false) goto L16;
            Boolean r19 = Boolean.TRUE;
        L17:
            r18.invoke(r19);
            goto L12
        L16:
            r19 = Boolean.valueOf(c.zj(r16).t());
            goto L17
        L18:
            c.Aj(this.g).clear();
            c.Hj(this.g, false);
            return;
        L9:
            m.d("ChatThemeRoomService", "reqThemeConfig onError code: %d, reason: %s", new Object[]{Long.valueOf(r6), r8});
            goto L10
        }
    }

    public static final class i extends k<GetThemeCntsRes> {
        final /* synthetic */ c g;
        final /* synthetic */ Function1<Boolean, Unit> h;

        /* JADX WARN: Multi-variable type inference failed */
        i(c r1, Function1<? super Boolean, Unit> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetThemeCntsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            Function1<Boolean, Unit> r0 = this.h;
            if (r0 == null) goto L5;
            r0.invoke(Boolean.FALSE);
        L5:
            m.d("ChatThemeRoomService", "reqThemeCount onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetThemeCntsRes) r1, r2, r4);
        }

        public void x(@NotNull GetThemeCntsRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L7;
            com.yy.hiyo.channel.service.themeroom.b r4 = c.zj(this.g);
            List<ThemeCntInfo> r6 = r2.theme_cnt_infos;
            Intrinsics.checkNotNullExpressionValue(r6, "res.theme_cnt_infos");
            r4.a(r6);
            com.yy.hiyo.channel.service.themeroom.b r7 = c.zj(this.g);
            Long r8 = r2.cnt_add_last_time;
            Intrinsics.checkNotNullExpressionValue(r8, "res.cnt_add_last_time");
            r7.v(r8.longValue());
            Function1<Boolean, Unit> r9 = this.h;
            if (r9 == null) goto L12;
            r9.invoke(Boolean.TRUE);
            return;
        L12:
            return;
        L7:
            Function1<Boolean, Unit> r10 = this.h;
            if (r10 == null) goto L10;
            r10.invoke(Boolean.FALSE);
        L10:
            m.d("ChatThemeRoomService", "reqThemeCount onError code: %d, reason: %s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    public static final class j extends k<UpdateThemeOwnerRes> {
        final /* synthetic */ Function2<Boolean, Integer, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        j(Function2<? super Boolean, ? super Integer, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((UpdateThemeOwnerRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            this.g.invoke(Boolean.FALSE, Integer.valueOf(r5));
            m.d("ChatThemeRoomService", "reqUpdateThemeOwner onError code: %d, reason: %s", new Object[]{Integer.valueOf(r5), r4});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((UpdateThemeOwnerRes) r1, r2, r4);
        }

        public void x(@NotNull UpdateThemeOwnerRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L5;
            this.g.invoke(Boolean.TRUE, Integer.valueOf((int) r4));
            return;
        L5:
            this.g.invoke(Boolean.FALSE, Integer.valueOf((int) r4));
            m.d("ChatThemeRoomService", "reqUpdateThemeOwner onError code: %d, reason: %s", new Object[]{Long.valueOf(r4), r6});
        }
    }

    public c(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.h = new com.yy.hiyo.channel.service.themeroom.b();
        this.i = new ArrayList();
        this.k = true;
    }

    public static final /* synthetic */ List Aj(c r0) {
        return r0.i;
    }

    public static final /* synthetic */ void Ej(c r0, Boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void Hj(c r0, boolean r1) {
        r0.j = r1;
    }

    private final void Oj(int r5, int r6) {
        if (Zh().t() == true) goto L6;
        m.d("ChatThemeRoomService", "openThemeRoomActPanel error return!", new Object[0]);
        return;
    L6:
        Th().setOpenActPanelNotify(new com.yy.hiyo.channel.service.themeroom.g(r5, r6, System.currentTimeMillis()));
    }

    private static final void Sj(c r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Oj(r2, r3);
    }

    private final <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void Tj(REQ r3, com.yy.hiyo.proto.callback.d<RES> r4) {
        r.o().N(this.a.e(), r3, r4);
    }

    public static /* synthetic */ void wj(c r0, int r1, int r2) {
        Sj(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j xj(c r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.service.themeroom.b zj(c r0) {
        return r0.h;
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public boolean Bi() {
        UpgradeData r0 = Th().getChatThemeData();
        if (r0 == null) goto L10;
        Long r1 = r0.owner;
        long r3 = com.yy.appbase.account.b.n();
        if (r1 == null) goto L10;
        if (r1.longValue() != r3) goto L10;
        boolean r2 = true;
    L11:
        if (r2 == false) goto L37;
        ChannelDetailInfo r4 = this.a.x().a1();
        if (r4 == null) goto L19;
        ChannelDynamicInfo r5 = r4.dynamicInfo;
        if (r5 == null) goto L19;
        if (r5.mBgmPlaying != true) goto L19;
        boolean r6 = true;
    L20:
        if (r6 == false) goto L37;
        ChannelDetailInfo r7 = this.a.x().a1();
        if (r7 == null) goto L28;
        ChannelDynamicInfo r8 = r7.dynamicInfo;
        if (r8 == null) goto L28;
        if (r8.mCurrentPlayBgUid != com.yy.appbase.account.b.n()) goto L28;
        boolean r9 = true;
    L29:
        if (r9 == false) goto L37;
        if (MusicHelper.f() == null) goto L37;
        if (MusicHelper.c() != 1) goto L37;
        if (TextUtils.isEmpty(MusicHelper.f().getChatThemeTag()) == true) goto L37;
        return true;
    L28:
        r9 = false;
    L19:
        r6 = false;
    L37:
        return false;
    L10:
        r2 = false;
        goto L11
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public boolean Fi() {
        return Th().isOpenedThemeRoom();
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public boolean Hi() {
        UpgradeData r0 = Th().getChatThemeData();
        if (r0 == null) goto L15;
        Integer r2 = r0.theme_id;
        Intrinsics.checkNotNullExpressionValue(r2, "theme_id");
        if (r2.intValue() <= 0) goto L16;
        com.yy.hiyo.channel.service.themeroom.b r3 = this.h;
        Integer r4 = r0.theme_id;
        Intrinsics.checkNotNullExpressionValue(r4, "theme_id");
        int r5 = r4.intValue();
        Integer r1 = r0.cur_lv;
        Intrinsics.checkNotNullExpressionValue(r1, "cur_lv");
        ThemeLevel r6 = r3.m(r5, r1.intValue());
        if (r6 == null) goto L17;
        Integer r7 = r6.mic_type;
        int r8 = MicType.MIC_TYPE_LEFT_RIGHT.getValue();
        if (r7 != null) goto L12;
        return false;
    L12:
        if (r7.intValue() != r8) goto L18;
        return true;
    L18:
        return false;
    L17:
        return false;
    L16:
        return false;
    L15:
        return false;
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void Mi(int r2, int r3, @Nullable Function2<? super Integer, ? super String, Unit> r4) {
        Tj(new ActiveCoThemeTaskReq.Builder().theme_id(Integer.valueOf(r2)).req_type(Integer.valueOf(r3)).build(), new d(r4));
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void Nh(int r2) {
        Tj(new CloseThemeReq.Builder().theme_id(Integer.valueOf(r2)).build(), new a());
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void Pi(int r3, @Nullable Function2<? super Integer, ? super String, Unit> r4) {
        Tj(new OpenThemeReq.Builder().theme_id(Integer.valueOf(r3)).build(), new e(this, r3, r4));
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void Ri(final int r4, final int r5) {
        if (Zh().t() == true) goto L6;
        u.V(3000, new com.yy.hiyo.channel.plugins.chat.theme.services.b(this, r4, r5));
        m.d("ChatThemeRoomService", "openThemeRoomActPanel error, hasConfig = null", new Object[0]);
        return;
    L6:
        Oj(r4, r5);
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    @NotNull
    public ChatThemeRoomData Th() {
        if (this.f != null) goto L5;
        this.f = new ChatThemeRoomData();
    L5:
        ChatThemeRoomData r0 = this.f;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void Ui(@Nullable n<? super UpgradeData, ? super Boolean, ? super ThemeOpenTask, Unit> r3) {
        Tj(new GetRoomInfoReq.Builder().build(), new g(this, r3));
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    @NotNull
    public String Wh() {
        String r0 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.channelId");
        return r0;
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void Yi(boolean r2, @Nullable Function1<? super Boolean, Unit> r3) {
        if (r3 == null) goto L5;
        this.i.add(r3);
    L5:
        if (this.j == false) goto L7;
        return;
    L7:
        this.j = true;
        Tj(new GetThemeConfigReq.Builder().ret_theme_cnts(Boolean.valueOf(r2)).build(), new h(this, r2));
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    @NotNull
    public com.yy.hiyo.channel.service.themeroom.b Zh() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public int bi() {
        ChatThemeRoomData r0 = this.f;
        if (r0 == null) goto L7;
        ThemeOpenTask r1 = r0.getChatThemeActData();
        if (r1 == null) goto L7;
        Integer r2 = r1.theme_id;
    L8:
        if (r2 != null) goto L11;
        return 0;
    L11:
        return r2.intValue();
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    @NotNull
    public com.yy.hiyo.channel.service.themeroom.a ci() {
        List<Integer> r0 = this.h.l();
        ArrayList r1 = new ArrayList();
        int r2 = this.h.h().size();
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L6;
        Long r4 = this.h.h().valueAt(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "mConfig.myThemeCountList.valueAt(i)");
        r1.add(r4);
        r3 = r3 + 1;
        goto L3
    L6:
        return new com.yy.hiyo.channel.service.themeroom.a(r0, r1, this.h.s());
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void cj(@Nullable Function1<? super Boolean, Unit> r3) {
        List<Integer> r0 = Zh().l();
        if (r0.isEmpty() == false) goto L7;
        if (r3 == null) goto L9;
        r3.invoke(Boolean.FALSE);
        return;
    L9:
        return;
    L7:
        Tj(new GetThemeCntsReq.Builder().theme_ids(r0).build(), new i(this, r3));
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public int fi() {
        ChatThemeRoomData r0 = this.f;
        if (r0 == null) goto L7;
        UpgradeData r1 = r0.getChatThemeData();
        if (r1 == null) goto L7;
        Integer r2 = r1.theme_id;
    L8:
        if (r2 != null) goto L11;
        return 0;
    L11:
        return r2.intValue();
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    @Nullable
    public ThemeLevel gi() {
        UpgradeData r0 = Th().getChatThemeData();
        if (r0 == null) goto L8;
        Integer r1 = r0.theme_id;
        Intrinsics.checkNotNullExpressionValue(r1, "theme_id");
        if (r1.intValue() <= 0) goto L10;
        com.yy.hiyo.channel.service.themeroom.b r2 = this.h;
        Integer r3 = r0.theme_id;
        Intrinsics.checkNotNullExpressionValue(r3, "theme_id");
        int r4 = r3.intValue();
        Integer r5 = r0.cur_lv;
        Intrinsics.checkNotNullExpressionValue(r5, "cur_lv");
        return r2.m(r4, r5.intValue());
    L10:
        return null;
    L8:
        return null;
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    @Nullable
    public ThemeInfo hi(int r2) {
        if (r2 != 0) goto L5;
        r2 = fi();
    L5:
        return this.h.k(r2);
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void ij(long r3, @NotNull Function2<? super Boolean, ? super Integer, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        Tj(new UpdateThemeOwnerReq.Builder().cid(this.a.e()).new_owner(Long.valueOf(r3)).build(), new j(r5));
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void m() {
        if (this.g != null) goto L5;
        this.g = new com.yy.hiyo.channel.plugins.chat.theme.services.a(new f(this));
    L5:
        r.o().B(this.g);
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void mj() {
        this.k = false;
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void oi(int r6, @NotNull com.yy.appbase.callback.b<List<GiftItemInfo>> r7) {
        Intrinsics.checkNotNullParameter(r7, "callback");
        if (r6 != 0) goto L5;
        r6 = fi();
    L5:
        if (r6 <= 0) goto L13;
        ThemeInfo r8 = this.h.k(r6);
        if (r8 == null) goto L16;
        com.yy.hiyo.wallet.base.k r0 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
        int r1 = GiftChannel.VOICE_ROOM_USED_CHANNEL.getChannel();
        List<Long> r9 = r8.gift_ids;
        Intrinsics.checkNotNullExpressionValue(r9, "it.gift_ids");
        ArrayList r2 = new ArrayList(kotlin.collections.r.w(r9, 10));
        Iterator<T> r10 = r9.iterator();
    L10:
        if (r10.hasNext() == false) goto L12;
        r2.add(Integer.valueOf((int) ((Long) r10.next()).longValue()));
        goto L10
    L12:
        r0.On(r1, r2, new b(r7));
        return;
    L16:
        return;
    L13:
        r7.O1(kotlin.collections.r.m(), new Object[0]);
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void resetData() {
        this.k = true;
        this.f = null;
        this.d = null;
        com.yy.hiyo.channel.plugins.chat.theme.services.a r1 = this.g;
        if (r1 == null) goto L5;
        r.o().S(r1);
        this.g = null;
    L5:
        this.h.f();
        this.i.clear();
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void rj() {
        com.yy.hiyo.channel.cbase.e.b.putString("key_bottom_chat_theme_room_red_dot_text", new com.google.gson.e().u(ci()));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.d("ChatThemeRoomService", "updateRedDotCache: %s", new Object[]{e.toString()});
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public int si(int r2) {
        ThemeInfo r3 = this.h.k(r2);
        if (r3 == null) goto L5;
        Integer r4 = r3.theme_type;
    L6:
        if (r4 != null) goto L9;
        return ThemeType.ThemeType_None.getValue();
    L9:
        return r4.intValue();
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public void ui(@NotNull Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        Boolean r0 = this.d;
        if (r0 == null) goto L6;
        r3.invoke(Boolean.valueOf(com.yy.appbase.extension.a.a(r0)));
        return;
    L6:
        Tj(new GetRoomConfigReq.Builder().build(), new C1571c(this, r3));
    }

    @Override // com.yy.hiyo.channel.service.themeroom.e
    public boolean vi() {
        return this.k;
    }
}
