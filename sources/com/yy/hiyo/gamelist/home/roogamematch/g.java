package com.yy.hiyo.gamelist.home.roogamematch;

import android.os.Message;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.la;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.gamelist.home.roogamematch.bean.SexOption;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class g extends d0 {
    private boolean a;

    @NotNull
    private final com.yy.hiyo.gamelist.home.roogamematch.model.b b;

    @NotNull
    private final com.yy.hiyo.gamelist.home.roogamematch.model.c c;

    @Nullable
    private com.yy.hiyo.gamelist.home.roogamematch.e d;

    @Nullable
    private Page f;

    @NotNull
    private final List<Integer> g;

    @NotNull
    private final androidx.lifecycle.t<RoomGameMatchWindow.a> h;

    @NotNull
    private final androidx.lifecycle.t<Boolean> i;

    @NotNull
    private final androidx.lifecycle.t<com.yy.hiyo.gamelist.home.roogamematch.bean.b> j;

    @NotNull
    private final List<com.yy.hiyo.gamelist.home.roogamematch.bean.c> k;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.hiyo.gamelist.home.roogamematch.bean.c>> l;

    @NotNull
    private final androidx.lifecycle.t<Integer> m;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ g a;

        public a(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g.bf(this.a);
        }
    }

    public static final class b implements com.yy.appbase.unifyconfig.e<la> {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        public void a(@Nullable la r3) {
            UnifyConfig.INSTANCE.unregisterListener(BssCode.GROUP_CHAT_CLASSIFICATION, this);
            if (r3 != null) goto L5;
            this.a.ef().n(1);
            return;
        L5:
            this.a.ef().n(Integer.valueOf(r3.a()));
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((la) r1);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.callback.b<com.yy.hiyo.gamelist.home.roogamematch.bean.d> {
        final /* synthetic */ g a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ g a;
            final /* synthetic */ Object[] b;

            public a(g r1, Object[] r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (Intrinsics.c(g.Ye(this.a), this.b[0]) == false) goto L6;
                g.cf(this.a, null);
                this.a.m776if().q(g.Ze(this.a));
                return;
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ g a;
            final /* synthetic */ Object[] b;
            final /* synthetic */ com.yy.hiyo.gamelist.home.roogamematch.bean.d c;

            public b(g r1, Object[] r2, com.yy.hiyo.gamelist.home.roogamematch.bean.d r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean r2 = false;
                if (Intrinsics.c(g.Ye(this.a), this.b[0]) == false) goto L20;
                Page r1 = null;
                g.cf(this.a, null);
                g r0 = this.a;
                com.yy.hiyo.gamelist.home.roogamematch.bean.d r3 = this.c;
                if (r3 == null) goto L7;
                r1 = r3.a();
            L7:
                g.df(r0, r1);
                com.yy.hiyo.gamelist.home.roogamematch.bean.d r4 = this.c;
                if (r4 == null) goto L14;
                List<com.yy.hiyo.gamelist.home.roogamematch.bean.c> r5 = r4.b();
                if (r5 == null) goto L14;
                if (r5.isEmpty() == true) goto L14;
                r2 = true;
            L14:
                g r6 = this.a;
                if (r2 == true) goto L17;
                r6.m776if().q(g.Ze(this.a));
                LiveData r7 = this.a.ff();
                Object r8 = Boolean.FALSE;
            L18:
                r7.q(r8);
                return;
            L17:
                g.Ze(r6).addAll(this.c.b());
                r7 = this.a.m776if();
                r8 = g.Ze(this.a);
                goto L18
            }
        }

        c(g r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.gamelist.home.roogamematch.bean.d r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            g r5 = this.a;
            if (com.yy.base.taskexecutor.u.O() == true) goto L5;
            com.yy.base.taskexecutor.u.W(new a(r5, r4));
            return;
        L5:
            if (Intrinsics.c(g.Ye(r5), r4[0]) == false) goto L9;
            g.cf(r5, null);
            r5.m776if().q(g.Ze(r5));
            return;
        }

        public void a(@Nullable com.yy.hiyo.gamelist.home.roogamematch.bean.d r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            g r0 = this.a;
            if (com.yy.base.taskexecutor.u.O() == false) goto L20;
            boolean r2 = false;
            if (Intrinsics.c(g.Ye(r0), r5[0]) == false) goto L22;
            Page r6 = null;
            g.cf(r0, null);
            if (r4 == null) goto L9;
            r6 = r4.a();
        L9:
            g.df(r0, r6);
            if (r4 == null) goto L16;
            List<com.yy.hiyo.gamelist.home.roogamematch.bean.c> r7 = r4.b();
            if (r7 == null) goto L16;
            if (r7.isEmpty() == true) goto L16;
            r2 = true;
        L16:
            if (r2 == true) goto L18;
            r0.m776if().q(g.Ze(r0));
            LiveData r8 = r0.ff();
            Object r9 = Boolean.FALSE;
        L19:
            r8.q(r9);
            return;
        L18:
            g.Ze(r0).addAll(r4.b());
            r8 = r0.m776if();
            r9 = g.Ze(r0);
            goto L19
        L22:
            return;
        L20:
            com.yy.base.taskexecutor.u.W(new b(r0, r5, r4));
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.callback.b<com.yy.hiyo.gamelist.home.roogamematch.bean.d> {
        final /* synthetic */ g a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ Object[] a;
            final /* synthetic */ g b;

            public a(Object[] r1, g r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a[0] != g.Ye(this.b)) goto L6;
                g.cf(this.b, null);
                g.df(this.b, null);
                g.Ze(this.b).clear();
                this.b.m776if().q(g.Ze(this.b));
                this.b.hf().q(RoomGameMatchWindow.a.c.a);
                return;
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ Object[] a;
            final /* synthetic */ g b;
            final /* synthetic */ com.yy.hiyo.gamelist.home.roogamematch.bean.d c;

            public b(Object[] r1, g r2, com.yy.hiyo.gamelist.home.roogamematch.bean.d r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (Intrinsics.c(this.a[0], g.Ye(this.b)) == false) goto L19;
                Page r1 = null;
                g.cf(this.b, null);
                g r0 = this.b;
                com.yy.hiyo.gamelist.home.roogamematch.bean.d r2 = this.c;
                if (r2 == null) goto L7;
                r1 = r2.a();
            L7:
                g.df(r0, r1);
                g.Ze(this.b).clear();
                List r3 = g.Ze(this.b);
                com.yy.hiyo.gamelist.home.roogamematch.bean.d r4 = this.c;
                if (r4 == null) goto L12;
                List<com.yy.hiyo.gamelist.home.roogamematch.bean.c> r5 = r4.b();
                if (r5 == null) goto L12;
            L13:
                r3.addAll(r5);
                this.b.m776if().q(g.Ze(this.b));
                if (g.Ze(this.b).isEmpty() == false) goto L16;
                this.b.hf().q(RoomGameMatchWindow.a.b.a);
                com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "confirm_result_show");
                String r7 = "2";
            L17:
                com.yy.yylite.commonbase.hiido.i.O(r6.p("resulttype", r7));
                return;
            L16:
                this.b.hf().q(RoomGameMatchWindow.a.C1919a.a);
                this.b.ff().q(Boolean.TRUE);
                r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "confirm_result_show");
                r7 = "1";
            L12:
                r5 = kotlin.collections.r.m();
                goto L13
            }
        }

        d(g r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.gamelist.home.roogamematch.bean.d r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            g r4 = this.a;
            if (com.yy.base.taskexecutor.u.O() == true) goto L5;
            com.yy.base.taskexecutor.u.W(new a(r3, r4));
            return;
        L5:
            if (r3[0] != g.Ye(r4)) goto L9;
            g.cf(r4, null);
            g.df(r4, null);
            g.Ze(r4).clear();
            r4.m776if().q(g.Ze(r4));
            r4.hf().q(RoomGameMatchWindow.a.c.a);
            return;
        }

        public void a(@Nullable com.yy.hiyo.gamelist.home.roogamematch.bean.d r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r7, "ext");
            g r0 = this.a;
            if (com.yy.base.taskexecutor.u.O() == true) goto L5;
            com.yy.base.taskexecutor.u.W(new b(r7, r0, r6));
            return;
        L5:
            if (Intrinsics.c(r7[0], g.Ye(r0)) == false) goto L22;
            Page r8 = null;
            g.cf(r0, null);
            if (r6 == null) goto L9;
            r8 = r6.a();
        L9:
            g.df(r0, r8);
            g.Ze(r0).clear();
            List r9 = g.Ze(r0);
            if (r6 == null) goto L14;
            List<com.yy.hiyo.gamelist.home.roogamematch.bean.c> r10 = r6.b();
            if (r10 == null) goto L14;
        L15:
            r9.addAll(r10);
            r0.m776if().q(g.Ze(r0));
            if (g.Ze(r0).isEmpty() == false) goto L18;
            r0.hf().q(RoomGameMatchWindow.a.b.a);
            com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "confirm_result_show");
            String r1 = "2";
        L19:
            com.yy.yylite.commonbase.hiido.i.O(r11.p("resulttype", r1));
            return;
        L18:
            r0.hf().q(RoomGameMatchWindow.a.C1919a.a);
            r0.ff().q(Boolean.TRUE);
            r11 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "confirm_result_show");
            r1 = "1";
        L14:
            r10 = kotlin.collections.r.m();
            goto L15
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ g a;
        final /* synthetic */ com.yy.hiyo.gamelist.home.roogamematch.bean.b b;

        public e(g r1, com.yy.hiyo.gamelist.home.roogamematch.bean.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g.Xe(this.a).b(this.b);
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ g a;

        public f(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g.af(this.a);
            if (com.yy.base.taskexecutor.u.O() == false) goto L5;
            g.bf(this.a);
            return;
        L5:
            com.yy.base.taskexecutor.u.W(new a(this.a));
        }
    }

    public g() {
        this.b = new com.yy.hiyo.gamelist.home.roogamematch.model.b();
        this.c = new com.yy.hiyo.gamelist.home.roogamematch.model.c();
        this.g = new ArrayList();
        androidx.lifecycle.t<RoomGameMatchWindow.a> r0 = new androidx.lifecycle.t();
        this.h = r0;
        this.i = new androidx.lifecycle.t();
        this.j = new androidx.lifecycle.t();
        this.k = new ArrayList();
        this.l = new androidx.lifecycle.t();
        this.m = new androidx.lifecycle.t();
        r0.q(RoomGameMatchWindow.a.d.a);
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        com.yy.base.taskexecutor.u.S(new f(this));
        return;
    L5:
        af(this);
        if (com.yy.base.taskexecutor.u.O() == false) goto L8;
        bf(this);
        return;
    L8:
        com.yy.base.taskexecutor.u.W(new a(this));
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.roogamematch.model.b Xe(g r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.roogamematch.e Ye(g r0) {
        return r0.d;
    }

    public static final /* synthetic */ List Ze(g r0) {
        return r0.k;
    }

    public static final /* synthetic */ void af(g r0) {
        r0.jf();
    }

    public static final /* synthetic */ void bf(g r0) {
        r0.kf();
    }

    public static final /* synthetic */ void cf(g r0, com.yy.hiyo.gamelist.home.roogamematch.e r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void df(g r0, Page r1) {
        r0.f = r1;
    }

    @WorkerThread
    private final void jf() {
        com.yy.base.logger.m.l("RoomGameMatchVM", "initAsync", new Object[0]);
        this.j.n(new com.yy.hiyo.gamelist.home.roogamematch.bean.b(com.yy.hiyo.gamelist.home.roogamematch.bean.a.C1920a.a, new com.yy.appbase.util.p(15, 40), SexOption.ALL, false));
        UnifyConfig.INSTANCE.getConfigData(BssCode.ROOM_GAME_MATCH_FLOAT_BUTTON_ENABLE_LINE, new b(this));
    }

    @MainThread
    private final void kf() {
        com.yy.base.logger.m.l("RoomGameMatchVM", "initComplete", new Object[0]);
        this.a = true;
        mf(true, false);
    }

    public static /* synthetic */ void nf(g r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = false;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = true;
    L8:
        r0.mf(r1, r2);
    }

    @NotNull
    public final androidx.lifecycle.t<Integer> ef() {
        return this.m;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> ff() {
        return this.i;
    }

    @NotNull
    public final androidx.lifecycle.t<com.yy.hiyo.gamelist.home.roogamematch.bean.b> gf() {
        return this.j;
    }

    @NotNull
    public final androidx.lifecycle.t<RoomGameMatchWindow.a> hf() {
        return this.h;
    }

    @NotNull
    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final androidx.lifecycle.t<List<com.yy.hiyo.gamelist.home.roogamematch.bean.c>> m776if() {
        return this.l;
    }

    public final void lf() {
        if (this.a == true) goto L6;
        return;
    L6:
        if (this.k.isEmpty() == false) goto L9;
        ToastUtils.l(com.yy.base.g.b, R.string.tip_nobody_play_game);
        return;
    L9:
        this.g.clear();
        Iterator<com.yy.hiyo.gamelist.home.roogamematch.bean.c> r0 = this.k.iterator();
        int r1 = 0;
    L11:
        if (r0.hasNext() == false) goto L17;
        int r2 = r1 + 1;
        if (r0.next().h() <= 0) goto L15;
        this.g.add(Integer.valueOf(r1));
    L15:
        r1 = r2;
        goto L11
    L17:
        if (this.g.isEmpty() == false) goto L19;
        int r3 = Random.Default.nextInt(this.k.size());
    L20:
        com.yy.hiyo.gamelist.home.roogamematch.bean.c r4 = this.k.get(r3);
        qf(r4);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "qucik_join_click").p("roomid", r4.b()).p("playeruid", String.valueOf(r4.i())).p("playerplace", String.valueOf(r3 + 1)).p("playergid", r4.g()));
        return;
    L19:
        List<Integer> r5 = this.g;
        r3 = r5.get(Random.Default.nextInt(r5.size())).intValue();
        goto L20
    }

    public final void loadMore() {
        if (this.a == true) goto L5;
        return;
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("load more request state ");
        com.yy.hiyo.gamelist.home.roogamematch.e r1 = this.d;
        RequestState r2 = null;
        if (r1 == null) goto L8;
        RequestState r3 = r1.a();
    L9:
        r0.append(r3);
        com.yy.base.logger.m.l("RoomGameMatchVM", r0.toString(), new Object[0]);
        com.yy.hiyo.gamelist.home.roogamematch.e r4 = this.d;
        if (r4 == null) goto L12;
        RequestState r5 = r4.a();
    L14:
        if (r5 == RequestState.REFRESH) goto L23;
        com.yy.hiyo.gamelist.home.roogamematch.e r6 = this.d;
        if (r6 == null) goto L18;
        r2 = r6.a();
    L18:
        RequestState r7 = RequestState.LOADING_MORE;
        if (r2 == r7) goto L24;
        com.yy.hiyo.gamelist.home.roogamematch.e r8 = new com.yy.hiyo.gamelist.home.roogamematch.e(r7);
        this.d = r8;
        com.yy.hiyo.gamelist.home.roogamematch.model.c r9 = this.c;
        com.yy.hiyo.gamelist.home.roogamematch.bean.b r10 = this.j.f();
        Intrinsics.e(r10);
        r9.c(r10, this.f, false, new c(this), new Object[]{r8});
        com.yy.base.logger.m.l("RoomGameMatchVM", "load more request " + r8, new Object[0]);
        return;
    L24:
        return;
    L23:
        return;
    L12:
        r5 = null;
        goto L14
    L8:
        r3 = null;
        goto L9
    }

    public final void mf(boolean r7, boolean r8) {
        if (this.a == true) goto L5;
        return;
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("refresh request state ");
        com.yy.hiyo.gamelist.home.roogamematch.e r1 = this.d;
        if (r1 == null) goto L8;
        RequestState r2 = r1.a();
    L9:
        r0.append(r2);
        com.yy.base.logger.m.l("RoomGameMatchVM", r0.toString(), new Object[0]);
        com.yy.hiyo.gamelist.home.roogamematch.e r3 = this.d;
        if (r3 == null) goto L12;
        RequestState r4 = r3.a();
    L13:
        RequestState r5 = RequestState.REFRESH;
        if (r4 != r5) goto L16;
        return;
    L16:
        com.yy.hiyo.gamelist.home.roogamematch.e r6 = new com.yy.hiyo.gamelist.home.roogamematch.e(r5);
        this.d = r6;
        this.f = null;
        if (r7 == false) goto L19;
        this.h.q(RoomGameMatchWindow.a.d.a);
    L19:
        com.yy.hiyo.gamelist.home.roogamematch.model.c r9 = this.c;
        com.yy.hiyo.gamelist.home.roogamematch.bean.b r10 = this.j.f();
        Intrinsics.e(r10);
        r9.d(r10, r8, new d(this), new Object[]{r6});
        com.yy.base.logger.m.l("RoomGameMatchVM", "refresh request " + r6, new Object[0]);
        return;
    L12:
        r4 = null;
        goto L13
    L8:
        r2 = null;
        goto L9
    }

    public final void pf(@NotNull com.yy.hiyo.gamelist.home.roogamematch.bean.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        this.j.q(r2);
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        com.yy.base.taskexecutor.u.S(new e(this, r2));
        return;
    L5:
        Xe(this).b(r2);
    }

    public final void qf(@NotNull com.yy.hiyo.gamelist.home.roogamematch.bean.c r5) {
        Intrinsics.checkNotNullParameter(r5, "roomGamePlayerItem");
        String r0 = r5.b();
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        EnterParam r2 = EnterParam.obtain(r0, EnterParam.e.d);
        r2.roomGameMatchUid = r5.i();
        r2.roomGameMatchAvatar = r5.j();
        r2.roomGameMatchNick = r5.k();
        r1.obj = r2;
        com.yy.framework.core.v.r().v(r1);
    }

    public final void rf(@NotNull com.yy.hiyo.gamelist.home.roogamematch.bean.c r4) {
        Intrinsics.checkNotNullParameter(r4, "roomGamePlayerItem");
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r4.i()));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.z()));
        r0.setSource(24);
        com.yy.framework.core.v.r().e(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, r0);
    }
}
