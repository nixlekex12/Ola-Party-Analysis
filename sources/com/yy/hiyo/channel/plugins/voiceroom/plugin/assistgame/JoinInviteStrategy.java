package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame;

import android.os.Bundle;
import com.yy.appbase.unifyconfig.config.b0;
import com.yy.base.logger.m;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.JoinInviteMsg;
import com.yy.hiyo.mvp.base.h;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class JoinInviteStrategy {

    @NotNull
    public static final a e = null;

    @NotNull
    private final e0 a;

    @NotNull
    private final h b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements d1.f {
        final /* synthetic */ com.yy.appbase.common.e<Boolean> a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;

        public static final class a implements l.e {
            final /* synthetic */ com.yy.appbase.common.e<Boolean> a;
            final /* synthetic */ com.yy.hiyo.channel.base.service.j b;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.JoinInviteStrategy$b$a$a, reason: collision with other inner class name */
            public static final class C1661a implements d1.i {
                final /* synthetic */ MyChannelControlConfig a;
                final /* synthetic */ com.yy.appbase.common.e<Boolean> b;

                C1661a(MyChannelControlConfig r1, com.yy.appbase.common.e<Boolean> r2) {
                    this.a = r1;
                    this.b = r2;
                }

                @Override // com.yy.hiyo.channel.base.service.d1.i
                public void a(@Nullable com.yy.hiyo.channel.base.service.j r1, int r2, @Nullable String r3, @Nullable Exception r4) {
                    m.d("JoinInviteStrategy", "getRoleList error, errorCode=" + r2 + ", errorTips=" + r3, new Object[0]);
                    this.b.onResult(Boolean.FALSE);
                }

                @Override // com.yy.hiyo.channel.base.service.d1.i
                public void b(@Nullable com.yy.hiyo.channel.base.service.j r4, long r5, @Nullable List<ChannelUser> r7) {
                    boolean r8 = false;
                    m.l("JoinInviteStrategy", "getRoleList, total=" + r5, new Object[0]);
                    Long r6 = this.a.roleLimit.get(5);
                    if (r6 != null) goto L5;
                    r6 = 0L;
                L5:
                    long r0 = r6.longValue();
                    com.yy.appbase.common.e<Boolean> r9 = this.b;
                    if (r5 >= r0) goto L8;
                    r8 = true;
                L8:
                    r9.onResult(Boolean.valueOf(r8));
                }
            }

            a(com.yy.appbase.common.e<Boolean> r1, com.yy.hiyo.channel.base.service.j r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.l.e
            public void a(int r1, @Nullable String r2, @Nullable Exception r3) {
                this.a.onResult(Boolean.FALSE);
            }

            @Override // com.yy.hiyo.channel.base.l.e
            public void b(@Nullable MyChannelControlConfig r7) {
                if (r7 != null) goto L5;
                m.d("JoinInviteStrategy", "getControlConfig null", new Object[0]);
                this.a.onResult(Boolean.FALSE);
                return;
            L5:
                this.b.t3().vb(5, 1, 0, new C1661a(r7, this.a));
            }
        }

        b(com.yy.appbase.common.e<Boolean> r1, com.yy.hiyo.channel.base.service.j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            m.d("JoinInviteStrategy", "getMyRole error, errorCode=" + r2 + ", errorTips=" + r3, new Object[0]);
            this.a.onResult(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r3, int r4) {
            m.l("JoinInviteStrategy", "getMyRole, roleType=" + r4, new Object[0]);
            if (r4 == 1) goto L6;
            this.a.onResult(Boolean.FALSE);
            return;
        L6:
            this.b.y3().SJ(new a(this.a, this.b));
        }
    }

    public static final class c implements com.yy.appbase.common.e<Boolean> {
        final /* synthetic */ JoinInviteStrategy a;
        final /* synthetic */ long b;
        final /* synthetic */ int c;

        c(JoinInviteStrategy r1, long r2, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        public void a(@Nullable Boolean r4) {
            m.l("JoinInviteStrategy", "checkJoinInviteValid result=" + r4, new Object[0]);
            if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L6;
            JoinInviteStrategy.b(this.a);
            com.yy.hiyo.channel.cbase.e r5 = com.yy.hiyo.channel.cbase.e.b;
            r5.putLong("last_assist_game_win_time", this.b);
            r5.putInt("today_assist_game_join_invite_count", this.c + 1);
            return;
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(Boolean r1) {
            a(r1);
        }
    }

    static {
        e = new a(null);
    }

    public JoinInviteStrategy(@NotNull e0 r2, @NotNull h r3) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        this.a = r2;
        this.b = r3;
        this.c = k.b(new JoinInviteStrategy$sessionData$2(this));
        this.d = k.b(JoinInviteStrategy$configData$2.INSTANCE);
    }

    public static final /* synthetic */ e0 a(JoinInviteStrategy r0) {
        return r0.a;
    }

    public static final /* synthetic */ void b(JoinInviteStrategy r0) {
        r0.g();
    }

    private final void c(com.yy.appbase.common.e<Boolean> r4) {
        com.yy.hiyo.channel.base.service.j r0 = this.a.q();
        r0.t3().wd(new b(r4, r0));
    }

    private final b0.b e() {
        return (b0.b) this.d.getValue();
    }

    private final Bundle f() {
        return (Bundle) this.c.getValue();
    }

    private final void g() {
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r0 = ((IPublicScreenModulePresenter) this.b.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r0 == null) goto L5;
        JoinInviteMsg r1 = new JoinInviteMsg(this.a.getOwnerUid());
        r1.setAtMeMsg(true);
        r0.b8(r1);
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.o2();
    }

    public final void d(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "gid");
        int r1 = 0;
        if (e().b().contains(r8) == true) goto L6;
        m.l("JoinInviteStrategy", "checkOnAssistWin gid=" + r8 + " not in config", new Object[0]);
        return;
    L6:
        int r9 = f().getInt("assist_game_win_count", 0) + 1;
        f().putInt("assist_game_win_count", r9);
        long r2 = System.currentTimeMillis();
        com.yy.hiyo.channel.cbase.e r0 = com.yy.hiyo.channel.cbase.e.b;
        if (s1.r(r2, r0.getLong("last_assist_game_win_time", 0)) == false) goto L10;
        r1 = r0.getInt("today_assist_game_join_invite_count", 0);
    L10:
        if (r9 >= e().c()) goto L12;
        return;
    L12:
        if (r1 >= e().a()) goto L17;
        c(new c(this, r2, r1));
        return;
    }
}
