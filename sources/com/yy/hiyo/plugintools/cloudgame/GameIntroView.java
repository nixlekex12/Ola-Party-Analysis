package com.yy.hiyo.plugintools.cloudgame;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.p2;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.plugintools.databinding.d0;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.weight.image.RoundImageView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.ymicro.srv.cloudgaming.GetGiftConfReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GameIntroView extends YYLinearLayout {

    @NotNull
    public static final a f = null;

    @NotNull
    private final String a;

    @NotNull
    private final CloudGameToolPresenter b;

    @NotNull
    private final Function0<Unit> c;

    @NotNull
    private final d0 d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public GameIntroView(@NotNull Context r4, @NotNull String r5, @NotNull CloudGameToolPresenter r6, @NotNull Function0<Unit> r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "mGid");
        Intrinsics.checkNotNullParameter(r6, "mPresenter");
        Intrinsics.checkNotNullParameter(r7, "mHideCallback");
        super(r4);
        this.a = r5;
        this.b = r6;
        this.c = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        d0 r10 = d0.c(r9, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Vie…ameIntroBinding::inflate)");
        this.d = r10;
        initView();
        int r11 = this.b.getChannel().R2().yf().mode;
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("60133304").p("function_id", "Cloud_game_start_show").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        if (r11 != 1) goto L10;
    L15:
        String r13 = "3";
    L16:
        i.O(r12.p("scence", r13).p("roomid", this.b.getChannel().e()).p("game_type", this.a));
        return;
    L10:
        if (r11 != 14) goto L12;
        r13 = "1";
        goto L16
    L12:
        if (r11 == 15) goto L15;
        r13 = "2";
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r14 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r10 = d0.c(r14, this, true);
        goto L7
    }

    private static final void A(GameIntroView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.invoke();
    }

    private static final void B(GameInfo r3, GameIntroView r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r3 != null) goto L7;
        m.d("GameIntroView", "initView game info is null: " + r4.a, new Object[0]);
        return;
    L7:
        if (r4.b.getChannel().R2().yf().mode != 14) goto L9;
        r4.C();
    L10:
        int r6 = r4.b.getChannel().R2().yf().mode;
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("60133304").p("function_id", "Cloud_game_start_click").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        if (r6 == 1) goto L17;
        if (r6 != 14) goto L14;
        String r8 = "1";
    L18:
        i.O(r7.p("scence", r8).p("roomid", r4.b.getChannel().e()).p("game_type", r4.a));
        return;
    L14:
        if (r6 == 15) goto L17;
        r8 = "2";
    L17:
        r8 = "3";
        goto L18
    L9:
        r4.c.invoke();
        ((RoomGameAndActivityListPresenter) r4.b.getPresenter(RoomGameAndActivityListPresenter.class)).If(r3);
        goto L10
    }

    private final void C() {
        this.c.invoke();
        com.yy.base.event.fw.b.l(this, FWEventActionKey.FWAction_On_ClickStartRadioCloudGame, new Object[]{this.a});
    }

    private final void initView() {
        final GameInfo r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.a);
        YYTextView r1 = this.d.m;
        String r2 = null;
        if (r0 == null) goto L5;
        String r3 = r0.getGname();
    L6:
        r1.setText(r3);
        YYTextView r4 = this.d.n;
        if (r0 == null) goto L9;
        String r5 = r0.getGname();
    L10:
        r4.setText(r5);
        RoundImageView r6 = this.d.k;
        if (r0 == null) goto L13;
        r2 = r0.getIconUrl();
    L13:
        g.Q(r6, r2);
        p2 r7 = (p2) UnifyConfig.INSTANCE.getConfigData(BssCode.CLOUD_GAME_INTRO_CONFIG);
        if (r7 == null) goto L42;
        p2.a r8 = r7.a(this.a);
        if (r8 == null) goto L43;
        String r9 = r8.b;
        boolean r10 = true;
        if (r9 != null) goto L20;
    L23:
        boolean r11 = true;
    L24:
        if (r11 == true) goto L26;
        this.d.h.setVisibility(0);
        this.d.i.setText(r8.b);
    L26:
        List<String> r12 = r8.c;
        if (r12 != null) goto L29;
    L32:
        if (r10 == true) goto L37;
        this.d.f.setVisibility(0);
        int r13 = w0.d(20.0f);
        int r14 = w0.i();
        List<String> r15 = r8.c;
        Intrinsics.checkNotNullExpressionValue(r15, "it.images");
        Iterator<T> r16 = r15.iterator();
    L35:
        if (r16.hasNext() == false) goto L37;
        String r17 = (String) r16.next();
        LinearLayout.LayoutParams r18 = new LinearLayout.LayoutParams(r14 - (r13 * 2), -1);
        r18.setMarginStart(r13);
        r18.setMarginEnd(r13);
        YYLinearLayout r19 = this.d.g;
        RoundImageView r20 = new RoundImageView(getContext());
        r20.setBorderRadius(r13 / 2);
        g.Q(r20, r17);
        r19.addView(r20, r18);
    L37:
        YYTextView r21 = this.d.j;
        String r22 = r8.d;
        if (r22 != null) goto L41;
        r22 = "";
    L41:
        r21.setText(r22);
        goto L43
    L29:
        if (r12.isEmpty() == true) goto L32;
        r10 = false;
        goto L32
    L20:
        if (h.C(r9) == true) goto L23;
        r11 = false;
    L43:
        z();
        this.d.b.setOnClickListener(new com.yy.hiyo.plugintools.cloudgame.a(this));
        this.d.l.setOnClickListener(new b(r0, this));
        return;
    L42:
        m.d("GameIntroView", "initView config is null", new Object[0]);
        goto L43
    L9:
        r5 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    public static /* synthetic */ void r(GameInfo r0, GameIntroView r1, View r2) {
        B(r0, r1, r2);
    }

    public static /* synthetic */ void s(GameIntroView r0, View r1) {
        A(r0, r1);
    }

    public static final /* synthetic */ d0 u(GameIntroView r0) {
        return r0.d;
    }

    private final void z() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.ymicro.srv.cloudgaming.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        GetGiftConfReq r2 = new GetGiftConfReq.Builder().gid(this.a).build();
        Intrinsics.checkNotNullExpressionValue(r2, "Builder().gid(mGid).build()");
        ((net.ihago.ymicro.srv.cloudgaming.a) ((l) r1)).b(r2).d(this.b.e()).a().a(new GameIntroView$initGiftList$1(this)).a(GameIntroView$initGiftList$2.INSTANCE);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
