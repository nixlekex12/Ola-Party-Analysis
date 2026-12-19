package com.yy.game.gamerecom.ui.exitad;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.AdData;
import com.yy.appbase.unifyconfig.config.f4;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.game.gamerecom.RecomGameController;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.socialplatformbase.data.AdShowConfigData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameAdExitRecommendDialog implements com.yy.framework.core.ui.dialog.frame.f, RecomGameController.b {

    @NotNull
    public static final a o = null;

    @Nullable
    private final com.yy.hiyo.game.service.bean.j a;

    @Nullable
    private final IGameDialogCallback b;

    @NotNull
    private final List<com.yy.game.gamerecom.bean.c> c;

    @NotNull
    private final j d;

    @Nullable
    private final String f;

    @Nullable
    private com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.c> g;

    @Nullable
    private com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.c> h;
    private Context i;
    private int j;
    private int k;

    @Nullable
    private me.drakeet.multitype.f l;

    @Nullable
    private YYTextView m;

    @NotNull
    private final kotlin.j n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ int a;
        final /* synthetic */ GameAdExitRecommendDialog b;
        final /* synthetic */ ViewGroup c;

        b(int r1, GameAdExitRecommendDialog r2, ViewGroup r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void a() {
            com.yy.socialplatformbase.callback.b.i(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        @NotNull
        public Map<String, String> g() {
            return com.yy.hiyo.game.service.bean.b.a(GameAdExitRecommendDialog.j(this.b));
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@NotNull com.yy.socialplatformbase.data.a r3) {
            Intrinsics.checkNotNullParameter(r3, "adEntity");
            m.l("GameAdExitRecommendDialog", "load add success,ad:%s ，adid:%s", new Object[]{r3, Integer.valueOf(this.a)});
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "error");
            String r5 = p1.p("load banner ad fail,code:%d,error:%s,adid:%s, tag", new Object[]{Integer.valueOf(r3), r4, Integer.valueOf(this.a)});
            if (com.yy.base.g.f == false) goto L8;
            Context r6 = GameAdExitRecommendDialog.h(this.b);
            if (r6 != null) goto L7;
            Intrinsics.x("mContext");
            r6 = null;
        L7:
            ToastUtils.q(r6, r5, 0);
        L8:
            this.c.setVisibility(8);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    static {
        o = new a(null);
    }

    public GameAdExitRecommendDialog(@Nullable com.yy.hiyo.game.service.bean.j r2, @Nullable IGameDialogCallback r3, @NotNull List<com.yy.game.gamerecom.bean.c> r4, @NotNull j r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, "recommendGameList");
        Intrinsics.checkNotNullParameter(r5, "clickGameCallback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
        this.j = -1;
        this.k = -1;
        this.n = k.b(new GameAdExitRecommendDialog$timer$2(this));
    }

    public static /* synthetic */ void b(GameAdExitRecommendDialog r0, DialogInterface r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void c(Dialog r0, GameAdExitRecommendDialog r1, View r2) {
        o(r0, r1, r2);
    }

    public static /* synthetic */ void d(GameAdExitRecommendDialog r0, Dialog r1, View r2) {
        p(r0, r1, r2);
    }

    public static /* synthetic */ void e(GameAdExitRecommendDialog r0, Dialog r1, Dialog r2, RecyclerView r3, View r4) {
        q(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ List f(GameAdExitRecommendDialog r0, List r1, Context r2) {
        return r0.s(r1, r2);
    }

    public static final /* synthetic */ String g(GameAdExitRecommendDialog r0) {
        return r0.f;
    }

    public static final /* synthetic */ Context h(GameAdExitRecommendDialog r0) {
        return r0.i;
    }

    public static final /* synthetic */ me.drakeet.multitype.f i(GameAdExitRecommendDialog r0) {
        return r0.l;
    }

    public static final /* synthetic */ com.yy.hiyo.game.service.bean.j j(GameAdExitRecommendDialog r0) {
        return r0.a;
    }

    public static final /* synthetic */ YYTextView k(GameAdExitRecommendDialog r0) {
        return r0.m;
    }

    public static final /* synthetic */ void l(GameAdExitRecommendDialog r0) {
        r0.x();
    }

    private final String m(String r6) {
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        Iterator<T> r1 = this.c.iterator();
    L4:
        if (r1.hasNext() == false) goto L13;
        com.yy.game.gamerecom.bean.c r2 = (com.yy.game.gamerecom.bean.c) r1.next();
        if (r0.length() != 0) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        String r4 = String.valueOf(r2.b());
    L12:
        r0.append(r4);
        goto L4
    L11:
        r4 = ',' + r2.b();
        goto L12
    L8:
        r3 = false;
        goto L9
    L13:
        HashMap r5 = new HashMap(3);
        com.yy.appbase.account.b.v();
        String r7 = SystemUtils.f();
        Intrinsics.checkNotNullExpressionValue(r7, "getLang()");
        r5.put("lang", r7);
        r5.put("os", "android");
        String r8 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "gids.toString()");
        r5.put("gids", r8);
        r5.put("region", String.valueOf(UriProvider.q0()));
        String r9 = t1.b(r6, r5);
        Intrinsics.checkNotNullExpressionValue(r9, "addParams(url, param)");
        return r9;
    }

    private final void n(final Dialog r6) {
        Context r0 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "dialog.context");
        this.i = r0;
        WindowManager.LayoutParams r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mContext");
        r0 = null;
    L5:
        r6.setContentView(View.inflate(r0, t(), null));
        Window r2 = r6.getWindow();
        if (r2 == null) goto L8;
        r1 = r2.getAttributes();
    L8:
        int r3 = -1;
        if (r1 == null) goto L13;
        r1.height = -1;
    L13:
        if (r6.getContext().getResources().getConfiguration().orientation != 2) goto L17;
        if (r1 == null) goto L20;
        r3 = Math.min(a1.f().m(), a1.f().e());
    L19:
        r1.width = r3;
    L20:
        Window r4 = r6.getWindow();
        if (r4 == null) goto L23;
        r4.setGravity(80);
    L23:
        Window r5 = r6.getWindow();
        if (r5 == null) goto L27;
        r5.setAttributes(r1);
    L27:
        r6.findViewById(R.id.ivClose).setOnClickListener(new com.yy.game.gamerecom.ui.exitad.a(r6, this));
        final RecyclerView r7 = (RecyclerView) r6.findViewById(R.id.tvRecommendList);
        YYTextView r8 = (YYTextView) r6.findViewById(R.id.tvQuit);
        this.m = r8;
        if (r8 == null) goto L30;
        r8.setOnClickListener(new com.yy.game.gamerecom.ui.exitad.b(this, r6));
    L30:
        r6.findViewById(R.id.tvChange).setOnClickListener(new c(this, r6, r6, r7));
        String r9 = this.f;
        if (r9 == null) goto L49;
        View r10 = r6.findViewById(R.id.adContainer);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById<ViewGroup>(R.id.adContainer)");
        y(r9, (ViewGroup) r10);
        AdData r11 = f4.c.a(this.f);
        if (r11 == null) goto L35;
        int r12 = r11.getExitWaitTime();
    L36:
        if (r12 <= 0) goto L48;
        YYTextView r13 = this.m;
        if (r13 == null) goto L41;
        r13.setClickable(false);
    L41:
        YYTextView r14 = this.m;
        if (r14 == null) goto L44;
        r14.setBackgroundResource(R.drawable.bg_gray_5_round);
    L44:
        YYTextView r15 = this.m;
        if (r15 == null) goto L47;
        r15.setTextColor(x0.b(R.color.color_999999));
    L47:
        u().g(r12);
        goto L49
    L48:
        x();
        goto L49
    L35:
        r12 = 5;
    L49:
        r6.setOnDismissListener(new d(this));
        r7.setLayoutManager(new GridLayoutManager(r6.getContext(), 3));
        r7.setAdapter(this.l);
        return;
    L17:
        if (r1 != null) goto L19;
        goto L19
    }

    private static final void o(Dialog r0, GameAdExitRecommendDialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        com.yy.game.gamerecom.e.a.a();
        IGameDialogCallback r3 = r1.b;
        if (r3 == null) goto L6;
        r3.onCancel();
        return;
    }

    private static final void p(GameAdExitRecommendDialog r2, Dialog r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$this_with");
        f r5 = f.a;
        String r0 = r2.f;
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        r5.c(r0, com.yy.hiyo.game.service.bean.b.a(r2.a));
        r3.dismiss();
        r2.u().i();
        IGameDialogCallback r6 = r2.b;
        if (r6 == null) goto L8;
        r6.onOk();
    L8:
        z.i().l(y.b(a0.H0, r2.f));
    }

    private static final void q(final GameAdExitRecommendDialog r2, final Dialog r3, final Dialog r4, final RecyclerView r5, View r6) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$this_with");
        Intrinsics.checkNotNullParameter(r4, "$dialog");
        String r7 = r2.f;
        if (r7 == null) goto L5;
        View r0 = r3.findViewById(R.id.adContainer);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById<ViewGroup>(R.id.adContainer)");
        r2.y(r7, (ViewGroup) r0);
    L5:
        j r8 = r2.d;
        String r1 = r2.f;
        if (r1 != null) goto L8;
        r1 = "";
    L8:
        r8.b(r1, new GameAdExitRecommendDialog$createView$1$3$1(r3, r2, r4, r5));
    }

    private static final void r(GameAdExitRecommendDialog r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final List<com.yy.game.gamerecom.bean.a> s(List<? extends com.yy.game.gamerecom.bean.a> r4, Context r5) {
        if (r5.getResources().getConfiguration().orientation != 2) goto L5;
        int r6 = 3;
    L6:
        List r0 = new ArrayList();
        Iterator<T> r7 = r4.iterator();
    L8:
        if (r7.hasNext() == false) goto L13;
        Object r1 = r7.next();
        if ((r1 instanceof com.yy.game.gamerecom.bean.c) == false) goto L8;
        r0.add(r1);
        goto L8
    L13:
        if (r0.size() <= r6) goto L15;
        r0 = r0.subList(0, r6);
    L15:
        f r8 = f.a;
        String r9 = this.f;
        if (r9 != null) goto L18;
        r9 = "";
    L18:
        r8.b(r9, r0);
        return r0;
    L5:
        r6 = 6;
        goto L6
    }

    private final int t() {
        return R.layout.dialog_game_exit_recommend_ad;
    }

    private final com.yy.hiyo.channel.pk.b u() {
        return (com.yy.hiyo.channel.pk.b) this.n.getValue();
    }

    private final void v() {
        com.yy.hiyo.wallet.base.h r0 = (com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class);
        if (r0 == null) goto L6;
        r0.oq(this.j);
        return;
    }

    private final void w() {
        v();
        com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.c> r0 = this.g;
        if (r0 == null) goto L5;
        r0.t();
    L5:
        com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.c> r1 = this.h;
        if (r1 == null) goto L8;
        r1.t();
    L8:
        this.g = null;
        this.h = null;
    }

    private final void x() {
        YYTextView r0 = this.m;
        if (r0 == null) goto L6;
        r0.setText(x0.k(R.string.btn_quit));
    L6:
        YYTextView r1 = this.m;
        if (r1 == null) goto L9;
        r1.setBackgroundResource(R.drawable.bg_ffffff_5_round);
    L9:
        YYTextView r2 = this.m;
        if (r2 == null) goto L13;
        r2.setClickable(true);
    L13:
        YYTextView r3 = this.m;
        if (r3 == null) goto L17;
        r3.setTextColor(x0.b(R.color.color_333333));
        return;
    }

    private final void y(String r4, ViewGroup r5) {
        AdData r6 = f4.c.a(r4);
        Object[] r0 = new Object[1];
        if (r6 != null) goto L5;
        Object r1 = "";
    L6:
        r0[0] = r1;
        m.b("GameAdExitRecommendDialog", "showAd:%s ", r0);
        if (r6 != null) goto L9;
        return;
    L9:
        if ((SystemUtils.b() - this.k) >= r6.getAdRefreshTime()) goto L12;
        return;
    L12:
        if (r6.getBannerId() <= 0) goto L16;
        z(r6.getBannerId(), m(r6.getUrl()), r5);
        return;
    L16:
        return;
    L5:
        r1 = r6;
        goto L6
    }

    private final void z(int r8, String r9, ViewGroup r10) {
        if (r8 == (-1)) goto L10;
        this.j = r8;
        this.k = SystemUtils.b();
        r10.setVisibility(0);
        if (com.yy.base.g.f == false) goto L7;
        r10.setBackgroundColor(x0.b(R.color.red_ff40_40a));
    L7:
        AdShowConfigData r6 = new AdShowConfigData();
        r6.setBannerType(4);
        r6.setUrls(r.e(r9));
        com.yy.hiyo.wallet.base.h r1 = (com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class);
        if (r1 == null) goto L12;
        r1.xc(r8, r10, new b(r8, this, r10), true, r6);
        return;
    L12:
        return;
    L10:
        r10.setVisibility(8);
    }

    @Override // com.yy.game.gamerecom.RecomGameController.b
    public void a(@NotNull List<? extends com.yy.game.gamerecom.bean.a> r3) {
        Intrinsics.checkNotNullParameter(r3, "datas");
        me.drakeet.multitype.f r0 = this.l;
        if (r0 == null) goto L9;
        Context r1 = this.i;
        if (r1 != null) goto L8;
        Intrinsics.x("mContext");
        r1 = null;
    L8:
        r0.y(s(r3, r1));
    L9:
        me.drakeet.multitype.f r4 = this.l;
        if (r4 == null) goto L13;
        r4.notifyDataSetChanged();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.S1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r6) {
        if (r6 == null) goto L5;
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        r0.w(com.yy.game.gamerecom.bean.c.class, GameViewHolder.l.a(this.d, this.f));
        List<com.yy.game.gamerecom.bean.c> r1 = this.c;
        Context r2 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "it.context");
        r0.y(s(r1, r2));
        this.l = r0;
        n(r6);
        return;
    }
}
