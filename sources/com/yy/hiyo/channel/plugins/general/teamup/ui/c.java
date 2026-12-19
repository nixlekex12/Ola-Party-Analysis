package com.yy.hiyo.channel.plugins.general.teamup.ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.appbase.unifyconfig.config.cc;
import com.yy.appbase.unifyconfig.config.sb;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.FinishTeamUpCardMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a p = null;

    @Nullable
    private final com.yy.hiyo.channel.base.service.j a;

    @NotNull
    private final FinishTeamUpCardMsg b;

    @Nullable
    private Dialog c;

    @Nullable
    private View d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private RecycleImageView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private YYTextView j;

    @Nullable
    private ImageListView k;

    @NotNull
    private final r l;
    private long m;

    @Nullable
    private RoundImageView n;

    @NotNull
    private final Runnable o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        p = new a(null);
    }

    public c(@Nullable com.yy.hiyo.channel.base.service.j r2, @NotNull FinishTeamUpCardMsg r3) {
        Intrinsics.checkNotNullParameter(r3, "bean");
        this.a = r2;
        this.b = r3;
        this.l = new r(true, null);
        this.o = new com.yy.hiyo.channel.plugins.general.teamup.ui.a(this);
    }

    public static /* synthetic */ void a(c r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(c r0) {
        l(r0);
    }

    private final void c() {
        if (TextUtils.isEmpty(this.b.getCid()) == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("FinishTeamUpDialog", "openRoom cid:" + this.b.getCid(), new Object[0]);
        EnterParam r0 = EnterParam.of(this.b.getCid()).Z(192).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "18", null, 4, null)).V();
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        r1.obj = r0;
        v.r().v(r1);
    }

    private final void d() {
        YYTextView r0 = this.f;
        if (r0 == null) goto L6;
        r0.setText(x0.l(R.string.sub_title_make_team_up_ready, new Object[]{Integer.valueOf(this.b.getSeatList().size()), Integer.valueOf(sb.b.b(this.b.getGid()))}));
    L6:
        YYTextView r1 = this.g;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new b(this));
    L9:
        com.yy.base.imageloader.g.Q(this.h, cc.b.a(this.b.getGid()));
        YYTextView r2 = this.i;
        if (r2 == null) goto L13;
        r2.setText(this.b.getTeamTitle());
    L13:
        YYTextView r3 = this.j;
        if (r3 == null) goto L18;
        r3.setText(this.b.getTeamMatchInfo());
    L18:
        if (sb.b.b(this.b.getGid()) > 5) goto L22;
        ImageListView r4 = this.k;
        if (r4 == null) goto L25;
        r4.j(false, 12.0f);
    L25:
        ImageListView r5 = this.k;
        String r6 = null;
        if (r5 == null) goto L33;
        Dialog r7 = this.c;
        if (r7 == null) goto L31;
        Context r8 = r7.getContext();
    L32:
        r5.setLayoutManager(new LinearLayoutManager(r8, 0, false));
        goto L33
    L31:
        r8 = null;
    L33:
        ImageListView r9 = this.k;
        if (r9 == null) goto L37;
        r9.setAdapter(this.l);
    L37:
        ImageListView r10 = this.k;
        if (r10 == null) goto L42;
        r r11 = this.l;
        if (r11 == null) goto L42;
        r11.v(r10, this.b.getSeatList(), this.b.getGid());
    L42:
        c0 r12 = ServiceManagerProxy.d();
        if (r12 == null) goto L47;
        com.yy.hiyo.game.service.i r13 = (com.yy.hiyo.game.service.i) r12.U(com.yy.hiyo.game.service.i.class);
        if (r13 == null) goto L47;
        GameInfo r14 = r13.getGameInfoByIdWithType(this.b.getGid(), GameInfoSource.IN_VOICE_ROOM);
    L48:
        RoundImageView r15 = this.n;
        if (r14 == null) goto L51;
        r6 = r14.getIconUrl();
    L51:
        com.yy.base.imageloader.g.Q(r15, r6);
        return;
    L47:
        r14 = null;
        goto L48
    L22:
        ImageListView r16 = this.k;
        if (r16 == null) goto L25;
        r16.j(true, 8.0f);
        goto L25
    }

    private static final void e(c r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.c();
        com.yy.hiyo.channel.cbase.channelhiido.a r4 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        com.yy.hiyo.channel.base.service.j r0 = r2.a;
        if (r0 == null) goto L5;
        String r1 = r0.e();
    L6:
        r4.U(r1, r2.b.getGid(), String.valueOf(r2.b.getSeatList().size()));
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void f() {
        this.m = SystemClock.elapsedRealtime() + 3000;
        com.yy.base.logger.m.l("FinishTeamUpDialog", "start time down", new Object[0]);
        k();
    }

    private final void g() {
        com.yy.base.logger.m.l("FinishTeamUpDialog", "initView", new Object[0]);
        View r0 = this.d;
        ImageListView r1 = null;
        if (r0 == null) goto L5;
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.tvSubTitle);
    L6:
        this.f = r2;
        View r3 = this.d;
        if (r3 == null) goto L9;
        YYTextView r4 = (YYTextView) r3.findViewById(R.id.tvJoinBtn);
    L10:
        this.g = r4;
        View r5 = this.d;
        if (r5 == null) goto L13;
        RecycleImageView r6 = (RecycleImageView) r5.findViewById(R.id.ivGameLabel);
    L14:
        this.h = r6;
        View r7 = this.d;
        if (r7 == null) goto L17;
        YYTextView r8 = (YYTextView) r7.findViewById(R.id.tvTeamUpCardTitle);
    L18:
        this.i = r8;
        View r9 = this.d;
        if (r9 == null) goto L21;
        YYTextView r10 = (YYTextView) r9.findViewById(R.id.tvMatchInfo);
    L22:
        this.j = r10;
        View r11 = this.d;
        if (r11 == null) goto L25;
        r1 = (ImageListView) r11.findViewById(R.id.cardListRv);
    L25:
        this.k = r1;
        return;
    L21:
        r10 = null;
        goto L22
    L17:
        r8 = null;
        goto L18
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private final void h(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L9;
        r1.gravity = 17;
        Window r4 = r3.getWindow();
        Intrinsics.e(r4);
        r4.setAttributes(r1);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void i(long r5) {
        YYTextView r0 = this.g;
        if (r0 == null) goto L7;
        r0.setText(x0.l(R.string.make_team_up_success_enter_room, new Object[]{Long.valueOf(r5)}));
        return;
    }

    private final void k() {
        long r0 = this.m - SystemClock.elapsedRealtime();
        if (r0 <= 500) goto L6;
        u.X(this.o, 500);
        i((r0 / ((long) 1000)) + 1);
        return;
    L6:
        if (r0 <= 0) goto L8;
        u.X(this.o, r0);
        i(0);
        return;
    L8:
        com.yy.base.logger.m.l("FinishTeamUpDialog", "time down end", new Object[0]);
        i(0);
        Dialog r1 = this.c;
        if (r1 == null) goto L11;
        r1.dismiss();
    L11:
        c();
    }

    private static final void l(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.k();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.d1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        this.c = r4;
        if (r4 == null) goto L6;
        r4.setCancelable(false);
        View r0 = LayoutInflater.from(r4.getContext()).inflate(R.layout.layout_finish_teamup_card_dialog, null);
        this.d = r0;
        Intrinsics.e(r0);
        r4.setContentView(r0);
        g();
        d();
        h(r4);
        return;
    }

    public final void j() {
        f();
        com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        com.yy.hiyo.channel.base.service.j r1 = this.a;
        if (r1 == null) goto L5;
        String r2 = r1.e();
    L6:
        r0.V(r2, this.b.getGid(), String.valueOf(this.b.getSeatList().size()));
        return;
    L5:
        r2 = null;
        goto L6
    }
}
