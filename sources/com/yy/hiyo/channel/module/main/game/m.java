package com.yy.hiyo.channel.module.main.game;

import android.os.Message;
import biz.PluginInfo;
import biz.SourceEntry;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ShowInfo;
import net.ihago.room.api.rrec.GetLudoGameInfoReq;
import net.ihago.room.api.rrec.GetLudoGameInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class m {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetLudoGameInfoRes> {
        final /* synthetic */ EnterParam g;
        final /* synthetic */ m h;
        final /* synthetic */ Runnable i;

        b(EnterParam r1, m r2, Runnable r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super("LudoNewUserGameHelper");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetLudoGameInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            this.i.run();
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetLudoGameInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetLudoGameInfoRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (q(r3) == false) goto L15;
            com.yy.base.logger.m.l("LudoNewUserGameHelper", "checkOldUserRequest newUser:" + r2.is_newbie, new Object[0]);
            Boolean r4 = r2.is_newbie;
            Intrinsics.checkNotNullExpressionValue(r4, "res.is_newbie");
            if (r4.booleanValue() == false) goto L14;
            EnterParam r6 = this.g;
            if (r6 == null) goto L9;
            r6.callbackOnError(1000013, "new user and enter ludo room");
        L9:
            m r7 = this.h;
            EnterParam r8 = this.g;
            if (r8 == null) goto L12;
            EntryInfo r9 = r8.entryInfo;
        L13:
            m.a(r7, r9);
            return;
        L12:
            r9 = null;
            goto L13
        L14:
            d1.u(m.b(this.h), true);
        L15:
            this.i.run();
        }
    }

    static {
        a = new a(null);
    }

    public m() {
    }

    public static final /* synthetic */ void a(m r0, EntryInfo r1) {
        r0.e(r1);
    }

    public static final /* synthetic */ String b(m r0) {
        return r0.h();
    }

    private final void d(EnterParam r4, Runnable r5) {
        com.yy.base.logger.m.l("LudoNewUserGameHelper", "checkOldUserRequest start", new Object[0]);
        GetLudoGameInfoReq r0 = new GetLudoGameInfoReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        r.o().H(r0, new b(r4, this, r5));
    }

    private final void e(EntryInfo r6) {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r0 == null) goto L5;
        String r1 = r0.nick;
    L6:
        com.yy.base.logger.m.l("LudoNewUserGameHelper", "createLudoNewRoom nick:" + r1, new Object[0]);
        String r2 = x0.l(R.string.title_who_s_party_room, new Object[]{r1});
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.title_who_s_party_room, nick)");
        f(r2, r6);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final PluginInfo g() {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        GameInfo r1 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid("ludoyuyinfang");
        r0.put("plugin_launcher", String.valueOf(com.yy.appbase.account.b.n()));
        PluginInfo.Builder r2 = new PluginInfo.Builder().type(Integer.valueOf(com.yy.hiyo.channel.cbase.utils.a.c(r1)));
        if (r1 == null) goto L5;
        String r3 = r1.gid;
    L6:
        if (r3 != null) goto L8;
        r3 = "";
    L8:
        PluginInfo.Builder r4 = r2.pid(r3);
        long r5 = 0;
        if (r1 == null) goto L11;
        long r6 = r1.getRoomTemplate();
    L12:
        PluginInfo.Builder r7 = r4.templ(Long.valueOf(r6));
        if (r1 == null) goto L19;
        String r8 = r1.getModulerVer();
        if (r8 == null) goto L19;
        Long r9 = kotlin.text.h.p(r8);
        if (r9 == null) goto L19;
        r5 = r9.longValue();
    L19:
        PluginInfo r10 = r7.ver(Long.valueOf(r5)).ext(r0.toString()).build();
        Intrinsics.checkNotNullExpressionValue(r10, "Builder()\n            .t…g())\n            .build()");
        return r10;
    L11:
        r6 = 0;
        goto L12
    L5:
        r3 = null;
        goto L6
    }

    private final String h() {
        return "old_ludoyuyinfang_user" + com.yy.appbase.account.b.n();
    }

    public final void c(@Nullable EnterParam r6, @NotNull Runnable r7) {
        Intrinsics.checkNotNullParameter(r7, "enterTask");
        if (r6 == null) goto L17;
        com.yy.hiyo.channel.base.c r0 = r6.gameInfo;
        if (r0 == null) goto L17;
        if (Intrinsics.c("ludoyuyinfang", r0.a) == false) goto L17;
        int r1 = r6.entry;
        boolean r2 = d1.g(h(), false);
        com.yy.base.logger.m.l("LudoNewUserGameHelper", "ludo game entry:%s, oldUser:%s", new Object[]{Integer.valueOf(r1), Boolean.valueOf(r2)});
        if (r1 != SourceEntry.SE_PARTY_GAME.getValue()) goto L11;
    L14:
        if (r2 == true) goto L17;
        d(r6, r7);
        return;
    L11:
        if (r1 == 5) goto L14;
        if (r1 == 12) goto L14;
    L17:
        r7.run();
    }

    public final void f(@NotNull String r5, @Nullable EntryInfo r6) {
        Intrinsics.checkNotNullParameter(r5, "channelName");
        com.yy.base.logger.m.l("LudoNewUserGameHelper", "enterChannel click enter room", new Object[0]);
        PluginInfo r0 = g();
        ShowInfo.Builder r7 = new ShowInfo.Builder().name(r5).enter_mode(1).lock_enter_mode(2).plugin_info(r0);
        r7.show_type(1);
        ShowInfo r8 = r7.build();
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        EnterParam r2 = EnterParam.obtain("", 23);
        r2.showInfo = r8;
        r2.isLudoNewUser = true;
        r2.entryInfo = r6;
        r1.obj = r2;
        v.r().v(r1);
    }
}
