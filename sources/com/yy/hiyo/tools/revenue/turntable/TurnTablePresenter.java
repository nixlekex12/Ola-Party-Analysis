package com.yy.hiyo.tools.revenue.turntable;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.bigface.g;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.j;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.room.api.bigemoji.EmojiPush;
import net.ihago.room.api.bigemoji.GetRouletteConfigRequest;
import net.ihago.room.api.bigemoji.GetRouletteConfigResponse;
import net.ihago.room.api.bigemoji.RouletteItem;
import net.ihago.room.api.bigemoji.RouletteNotify;
import net.ihago.room.api.bigemoji.SendRouletteRequest;
import net.ihago.room.api.bigemoji.SendRouletteResponse;

/* JADX INFO: loaded from: classes9.dex */
public class TurnTablePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    private long h;
    private List<com.yy.hiyo.tools.revenue.turntable.b> i;
    private com.yy.hiyo.tools.revenue.turntable.a j;
    private g k;
    private com.yy.hiyo.channel.cbase.context.pagelifecycle.b l;
    private j.a<EmojiPush> m;

    class a extends com.yy.hiyo.proto.callback.d<GetRouletteConfigResponse> {
        final /* synthetic */ TurnTablePresenter d;

        a(TurnTablePresenter r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetRouletteConfigResponse) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.featurelog.d.a("FTVoiceRoomTurnTable", "getConfig error, code:%s, reason:%s", new Object[]{Integer.valueOf(r4), r3});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.a("FTVoiceRoomTurnTable", "getConfig timeout", new Object[0]);
            return false;
        }

        public void m(@Nullable GetRouletteConfigResponse r6) {
            if (r6 != null) goto L7;
            com.yy.base.featurelog.d.a("FTVoiceRoomTurnTable", "getConfig null", new Object[0]);
            return;
        L7:
            if (r6.err.__isDefaultInstance() == true) goto L11;
            com.yy.base.featurelog.d.a("FTVoiceRoomTurnTable", "getConfig fail:%s", new Object[]{r6.err.code});
            return;
        L11:
            if (r6.config.__isDefaultInstance() == true) goto L18;
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "getConfig success:%s", new Object[]{r6.config});
            TurnTablePresenter.jf(this.d, r6.config.template.longValue());
            List<RouletteItem> r7 = r6.config.items;
            if (r7 == null) goto L21;
            TurnTablePresenter.kf(this.d).clear();
            Iterator<RouletteItem> r8 = r7.iterator();
        L16:
            if (r8.hasNext() == false) goto L22;
            RouletteItem r0 = r8.next();
            com.yy.hiyo.tools.revenue.turntable.b r1 = new com.yy.hiyo.tools.revenue.turntable.b();
            r1.c(r0.num.intValue());
            r1.d(r0.type.intValue());
            r1.e(r0.url);
            TurnTablePresenter.kf(this.d).add(r1);
            goto L16
        L22:
            return;
        L21:
            return;
        L18:
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "getConfig null", new Object[0]);
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<SendRouletteResponse> {
        final /* synthetic */ f d;
        final /* synthetic */ TurnTablePresenter f;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.a.d;
                if (r0 == null) goto L6;
                r0.onFailed(-1, "message null");
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.turntable.TurnTablePresenter$b$b, reason: collision with other inner class name */
        class RunnableC2382b implements Runnable {
            final /* synthetic */ b a;

            RunnableC2382b(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.a.d;
                if (r0 == null) goto L6;
                r0.onFailed(-1, "sendRequest fail");
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ b c;

            c(b r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.c.d;
                if (r0 == null) goto L6;
                r0.a(this.a, this.b);
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ b a;

            d(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.a.d;
                if (r0 == null) goto L6;
                r0.onFailed(-1, "");
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ b c;

            e(b r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.c.d;
                if (r0 == null) goto L6;
                r0.onFailed(this.a, this.b);
                return;
            }
        }

        b(TurnTablePresenter r1, f r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((SendRouletteResponse) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.featurelog.d.a("FTVoiceRoomTurnTable", "sendRequest error, code:%s, reason:%s", new Object[]{Integer.valueOf(r6), r5});
            u.W(new e(this, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.a("FTVoiceRoomTurnTable", "sendRequest timeout", new Object[0]);
            u.W(new d(this));
            return false;
        }

        public void m(@Nullable SendRouletteResponse r7) {
            if (r7 != null) goto L8;
            com.yy.base.featurelog.d.a("FTVoiceRoomTurnTable", "sendRequest null", new Object[0]);
            Runnable r8 = new a(this);
        L5:
            u.W(r8);
            return;
        L8:
            if (r7.err.__isDefaultInstance() == true) goto L10;
            com.yy.base.featurelog.d.a("FTVoiceRoomTurnTable", "sendRequest fail:%s", new Object[]{r7.err.code});
            r8 = new RunnableC2382b(this);
            goto L5
        L10:
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "sendRequest success，index:%s, text:%s", new Object[]{r7.index, r7.text});
            u.W(new c(this, r7.index.intValue(), r7.text));
            if (r7.config.__isDefaultInstance() == true) goto L20;
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "sendRequest updateConfig，config:%s", new Object[]{r7.config});
            TurnTablePresenter.jf(this.f, r7.config.template.longValue());
            List<RouletteItem> r9 = r7.config.items;
            if (r9 != null) goto L15;
            return;
        L15:
            if (r9.size() <= 0) goto L23;
            TurnTablePresenter.kf(this.f).clear();
            Iterator<RouletteItem> r10 = r9.iterator();
        L18:
            if (r10.hasNext() == false) goto L24;
            RouletteItem r0 = r10.next();
            com.yy.hiyo.tools.revenue.turntable.b r1 = new com.yy.hiyo.tools.revenue.turntable.b();
            r1.c(r0.num.intValue());
            r1.d(r0.type.intValue());
            r1.e(r0.url);
            TurnTablePresenter.kf(this.f).add(r1);
            goto L18
        L24:
            return;
        L23:
            return;
        }
    }

    class c implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ TurnTablePresenter a;

        c(TurnTablePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void i3() {
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "onDestroy hide", new Object[0]);
            if (TurnTablePresenter.lf(this.a) == null) goto L6;
            TurnTablePresenter.lf(this.a).f();
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onDetach() {
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "onDetach hide", new Object[0]);
            if (TurnTablePresenter.lf(this.a) == null) goto L6;
            TurnTablePresenter.lf(this.a).f();
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onHidden() {
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "onHidden hide", new Object[0]);
            if (TurnTablePresenter.lf(this.a) == null) goto L6;
            TurnTablePresenter.lf(this.a).f();
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onShown() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.h(this);
        }
    }

    class d implements com.yy.hiyo.tools.revenue.turntable.a.d {
        final /* synthetic */ com.yy.hiyo.tools.revenue.turntable.ui.a a;
        final /* synthetic */ TurnTablePresenter b;

        class a implements f {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.tools.revenue.turntable.TurnTablePresenter.f
            public void a(int r2, String r3) {
                com.yy.hiyo.tools.revenue.turntable.ui.a r0 = this.a.a;
                if (r0 != null) goto L6;
                com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "showOwnerTurnTable goClick onSucceed turnTableDialog null", new Object[0]);
                return;
            L6:
                r0.h();
                this.a.a.m(r2, r3);
            }

            @Override // com.yy.hiyo.tools.revenue.turntable.TurnTablePresenter.f
            public void onFailed(int r2, String r3) {
                ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.b.getMvpContext()).getContext(), R.string.check_network_and_retry);
                com.yy.hiyo.tools.revenue.turntable.ui.a r4 = this.a.a;
                if (r4 != null) goto L6;
                com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "showOwnerTurnTable goClick sendRequest onFailed turnTableDialog null", new Object[0]);
                return;
            L6:
                r4.h();
            }
        }

        d(TurnTablePresenter r1, com.yy.hiyo.tools.revenue.turntable.ui.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.a.d
        public void b(String r8) {
            if (TextUtils.isEmpty(r8) == true) goto L5;
        L6:
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "owner turntable onResultShow:%s", new Object[]{r8});
            IPublicScreenModulePresenter r1 = (IPublicScreenModulePresenter) this.b.getPresenter(IPublicScreenModulePresenter.class);
            if (r1 != null) goto L9;
            return;
        L9:
            if (ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class) == null) goto L14;
            String r3 = x0.k(R.string.short_tips_turntable_name);
            SpannableString r4 = new SpannableString(r3 + " " + r8);
            r4.setSpan(new ForegroundColorSpan(x0.b(R.color.color_80ffffff)), 0, r3.length(), 17);
            r1.pf().b8(((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().V(r4));
            return;
        L14:
            return;
        L5:
            if (this.b.isDestroyed() == true) goto L6;
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.a.d
        public void c() {
            TurnTablePresenter r0 = this.b;
            r0.tf(r0.getChannel().e(), new a(this));
            RoomTrack.INSTANCE.reportRouGoButClick(this.b.getChannel().e());
        }
    }

    class e implements j.a<EmojiPush> {
        final /* synthetic */ TurnTablePresenter a;

        class a implements Runnable {
            final /* synthetic */ RouletteNotify a;
            final /* synthetic */ e b;

            a(e r1, RouletteNotify r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                RouletteNotify r0 = this.a;
                if (r0 != null) goto L5;
                return;
            L5:
                com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "receive turntable notify, showMsg:%s, template:%s, index:%s", new Object[]{r0.text, r0.template, r0.index});
                IPublicScreenModulePresenter r1 = (IPublicScreenModulePresenter) this.b.a.getPresenter(IPublicScreenModulePresenter.class);
                if (r1 == null) goto L9;
                String r2 = x0.k(R.string.short_tips_turntable_name);
                SpannableString r3 = new SpannableString(r2 + " " + this.a.text);
                r3.setSpan(new ForegroundColorSpan(x0.b(R.color.color_80ffffff)), 0, r2.length(), 17);
                r1.pf().b8(((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().V(r3));
                return;
            }
        }

        class b implements com.yy.hiyo.tools.revenue.turntable.a.d {
            final /* synthetic */ RouletteNotify a;
            final /* synthetic */ e b;

            b(e r1, RouletteNotify r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.tools.revenue.turntable.a.d
            public void b(String r6) {
                if (TextUtils.isEmpty(r6) == true) goto L9;
                com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "guest turntable onResultShow:%s", new Object[]{r6});
                com.yy.hiyo.channel.cbase.publicscreen.callback.j r7 = ((IPublicScreenModulePresenter) this.b.a.getPresenter(IPublicScreenModulePresenter.class)).pf();
                if (r7 != null) goto L7;
                return;
            L7:
                String r0 = x0.k(R.string.short_tips_turntable_name);
                SpannableString r2 = new SpannableString(r0 + " " + this.a.text);
                r2.setSpan(new ForegroundColorSpan(x0.b(R.color.color_80ffffff)), 0, r0.length(), 17);
                r7.b8(((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().V(r2));
                return;
            }

            @Override // com.yy.hiyo.tools.revenue.turntable.a.d
            public void c() {
            }
        }

        e(TurnTablePresenter r1) {
            this.a = r1;
        }

        public void a(EmojiPush r9) {
            if (r9 != null) goto L7;
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "onHandleNotify notify null", new Object[0]);
            return;
        L7:
            if (r9.header.__isDefaultInstance() == false) goto L11;
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "onHandleNotify header null", new Object[0]);
            return;
        L11:
            if (r9.roulette_notify.__isDefaultInstance() == true) goto L31;
            RouletteNotify r2 = r9.roulette_notify;
            if (r2 != null) goto L16;
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "onHandleNotify rouletteNotify null", new Object[0]);
            return;
        L16:
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "onHandleNotify text:%s, index:%s, roomId:%s, template:%s", new Object[]{r2.text, r2.index, r9.header.roomid, r2.template});
            boolean r10 = !TurnTablePresenter.mf(this.a).t();
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "onHandleNotify roomMiniPresenter null", new Object[0]);
            if (TurnTablePresenter.nf(this.a, com.yy.appbase.account.b.n()) == true) goto L32;
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "receive turntable notify, isMini:%s", new Object[]{Boolean.valueOf(r10)});
            if (r10 == false) goto L22;
            u.X(new a(this, r2), 9000);
            return;
        L22:
            if (TurnTablePresenter.lf(this.a) == null) goto L34;
            List<com.yy.hiyo.tools.revenue.turntable.b> r11 = this.a.qf();
            if (r11 != null) goto L26;
        L29:
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "guest turntable show null", new Object[0]);
            return;
        L26:
            if (r11.size() == 0) goto L29;
            com.yy.hiyo.tools.revenue.turntable.ui.a r0 = new com.yy.hiyo.tools.revenue.turntable.ui.a(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), r11, r2.index.intValue(), false);
            r0.j(r2.text);
            TurnTablePresenter.lf(this.a).h(r2.index.intValue(), r0, new b(this, r2), this.a.getChannel());
            RoomTrack.INSTANCE.reportRouShow(this.a.getChannel().e());
            return;
        L34:
            return;
        L32:
            return;
        }

        @Override // com.yy.hiyo.mvp.base.j.a
        public /* bridge */ /* synthetic */ void h0(EmojiPush r1) {
            a(r1);
        }
    }

    public interface f {
        void a(int r1, String r2);

        void onFailed(int r1, String r2);
    }

    public TurnTablePresenter() {
        this.i = new ArrayList();
        this.l = new c(this);
        this.m = new e(this);
    }

    static /* synthetic */ long jf(TurnTablePresenter r0, long r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ List kf(TurnTablePresenter r0) {
        return r0.i;
    }

    static /* synthetic */ com.yy.hiyo.tools.revenue.turntable.a lf(TurnTablePresenter r0) {
        return r0.j;
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c mf(TurnTablePresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ boolean nf(TurnTablePresenter r0, long r1) {
        return r0.sf(r1);
    }

    private boolean rf(long r3) {
        if (getChannel().t3().H1(r3) != 15) goto L5;
    L8:
        return true;
    L5:
        if (getChannel().t3().H1(r3) == 10) goto L8;
        return false;
    }

    private boolean sf(long r2) {
        if (rf(r2) == true) goto L7;
        if (getChannel().t3().N() == true) goto L7;
    L9:
        return false;
    L7:
        if (getChannel().T2().X1(r2) == false) goto L9;
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r4, boolean r5) {
        super.Fc(r4, r5);
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "onPageAttach", new Object[0]);
        if (r5 == false) goto L6;
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "onPageAttach isReAttach true", new Object[0]);
        return;
    L6:
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5().G4(this.l);
        this.j = com.yy.hiyo.tools.revenue.turntable.a.g(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        if (TextUtils.isEmpty(getChannel().e()) == true) goto L10;
        pf(getChannel().e());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r3) {
        super.mo751if(r3);
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "NotifyDispatcher addHandler", new Object[0]);
        if (getChannel() == null) goto L6;
        g r4 = new g();
        this.k = r4;
        r4.k(getChannel().e());
        this.k.a(this.m);
        r.o().B(this.k);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (this.k == null) goto L6;
        r.o().S(this.k);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public void pf(String r4) {
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "getConfig roomId:%s", new Object[]{r4});
        r.o().N(r4, new GetRouletteConfigRequest.Builder().template(0L).build(), new a(this));
    }

    public List<com.yy.hiyo.tools.revenue.turntable.b> qf() {
        ArrayList r0 = new ArrayList();
        r0.addAll(this.i);
        return r0;
    }

    public void start() {
        com.yy.hiyo.tools.revenue.turntable.a r0 = this.j;
        if (r0 != null) goto L7;
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "start dialogManager null", new Object[0]);
        return;
    L7:
        if (r0.e() == false) goto L16;
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "can go", new Object[0]);
        List<com.yy.hiyo.tools.revenue.turntable.b> r1 = qf();
        if (r1 != null) goto L11;
    L14:
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "owner turntable show null", new Object[0]);
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.check_network_and_retry);
        return;
    L11:
        if (r1.size() == 0) goto L14;
        com.yy.hiyo.tools.revenue.turntable.ui.a r2 = new com.yy.hiyo.tools.revenue.turntable.ui.a(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r1);
        this.j.i(getChannel(), r2, new d(this, r2));
        RoomTrack.INSTANCE.reportRouShow(getChannel().e());
        return;
    L16:
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.tips_turntable_resume_tips);
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "can't go", new Object[0]);
    }

    public void tf(String r4, f r5) {
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "sendRequest template:%s, roomId:%s", new Object[]{Long.valueOf(this.h), r4});
        r.o().N(r4, new SendRouletteRequest.Builder().template(Long.valueOf(this.h)).build(), new b(this, r5));
    }
}
