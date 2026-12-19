package com.duowan.hiyo.virtualscene.gamevirtual.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.virtualscene.base.VirtualSceneModuleData;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout implements com.yy.hiyo.game.loading.a {

    @NotNull
    public static final a o = null;
    private final boolean d;

    @Nullable
    private String f;

    @Nullable
    private String g;
    private long h;

    @Nullable
    private String i;
    private boolean j;

    @NotNull
    private final com.duowan.hiyo.virtualscene.databinding.a k;

    @NotNull
    private final com.duowan.hiyo.virtualscene.gamevirtual.ui.downloadManager.b l;
    private int m;

    @NotNull
    private final Runnable n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.gamevirtual.ui.b$b, reason: collision with other inner class name */
    public static final class C0294b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ b a;

        C0294b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            m.d("GameLoadingPage", "loading game progress bar fail!!!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r3) {
            Intrinsics.checkNotNullParameter(r3, "svgaVideoEntity");
            m.d("GameLoadingPage", "loading game progress bar success", new Object[0]);
            b.s3(this.a).k.A();
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            m.d("GameLoadingPage", "loadingGameSvga fail!!!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r3) {
            Intrinsics.checkNotNullParameter(r3, "svgaVideoEntity");
            m.d("GameLoadingPage", "loadingGameSvga success", new Object[0]);
            b.s3(this.a).i.A();
        }
    }

    static {
        o = new a(null);
    }

    public b(@NotNull Context r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.d = r5;
        this.j = true;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.duowan.hiyo.virtualscene.databinding.a r7 = com.duowan.hiyo.virtualscene.databinding.a.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vir…ngLayoutBinding::inflate)");
        this.k = r7;
        this.l = new com.duowan.hiyo.virtualscene.gamevirtual.ui.downloadManager.b();
        if (this.d == false) goto L10;
        r7.d.setVisibility(8);
        r7.f.setVisibility(8);
        r7.j.setVisibility(8);
        r7.l.setVisibility(8);
        r7.m.setVisibility(8);
        r7.i.setVisibility(8);
        r7.b.setVisibility(8);
        r7.h.setVisibility(8);
        r7.g.setVisibility(0);
        r7.g.setAlpha(1.0f);
        r7.g.setImageResource(R.drawable.bg_solo_show_pure_color);
    L10:
        this.m = 1;
        this.n = new com.duowan.hiyo.virtualscene.gamevirtual.ui.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.duowan.hiyo.virtualscene.databinding.a.c(r8, this, true);
        goto L7
    }

    private final void B3() {
        this.k.k.J(true);
    }

    private final void C3() {
        double r0 = (Math.atan(((double) this.m) / 3.5d) / 3.141592653589793d) * ((double) 2);
        m.l("VirtualSceneGameLoading", "updateProgress:" + r0, new Object[0]);
        int r1 = (int) (r0 * ((double) 100));
        H3(r1);
        this.l.q(r1);
    }

    private final void D3(boolean r4) {
        u.Y(this.n);
        Runnable r0 = this.n;
        if (r4 == false) goto L5;
        long r1 = 0;
    L6:
        u.X(r0, r1);
        return;
    L5:
        r1 = 1000;
        goto L6
    }

    public static /* synthetic */ void r3(b r0) {
        y3(r0);
    }

    public static final /* synthetic */ com.duowan.hiyo.virtualscene.databinding.a s3(b r0) {
        return r0.k;
    }

    private final void t3() {
        if (this.d == false) goto L5;
        return;
    L5:
        GameInfo r0 = ((i) ServiceManagerProxy.getService(i.class)).get3DSceneGameInfoByGid(this.f);
        if (r0 == null) goto L8;
        String r1 = r0.getBgPicUrl();
    L10:
        if (this.l.k() == false) goto L15;
        this.k.h.setVisibility(0);
        this.k.g.setVisibility(0);
        if (TextUtils.isEmpty(r1) == false) goto L14;
        this.k.g.setImageResource(R.drawable.bg_3d_party);
        return;
    L14:
        g.s0(this.k.g, r1).w(true).y(o.i(), o.h()).m();
        return;
    L15:
        this.k.h.setVisibility(0);
        this.k.g.setVisibility(8);
        return;
    L8:
        r1 = null;
        goto L10
    }

    private final void u3() {
        this.k.i.setVisibility(8);
        this.k.i.J(true);
    }

    private final void v3() {
        if (this.d == false) goto L5;
        return;
    L5:
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.k.k;
        d r2 = com.duowan.hiyo.virtualscene.b.b;
        Intrinsics.checkNotNullExpressionValue(r2, "party_3d_download_loading");
        r0.k(r1, r2, new C0294b(this));
    }

    private final void w3() {
        this.k.i.setVisibility(0);
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.k.i;
        d r2 = com.duowan.hiyo.virtualscene.b.c;
        Intrinsics.checkNotNullExpressionValue(r2, "virtual_game_loading");
        r0.k(r1, r2, new c(this));
    }

    private static final void y3(b r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.C3();
        r1.m++;
        r1.D3(false);
    }

    private final void z3() {
        com.duowan.hiyo.virtualscene.gamevirtual.ui.downloadManager.b r0 = this.l;
        String r1 = this.f;
        YYProgressBar r2 = this.k.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.downloadPb");
        YYTextView r3 = this.k.f;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.downloadProcessTip");
        YYTextView r4 = this.k.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.briefTv");
        r0.j(r1, r2, r3, r4);
        if (this.d == false) goto L6;
        return;
    L6:
        if (this.j == true) goto L8;
    L10:
        this.k.d.setVisibility(4);
        this.k.f.setVisibility(8);
        if (com.yy.appbase.abtest.newab.d.k0.matchB() == false) goto L13;
        w3();
        this.k.j.setVisibility(8);
        this.k.l.setVisibility(8);
        this.k.m.setVisibility(8);
        return;
    L13:
        this.k.i.setVisibility(8);
        this.k.j.setVisibility(0);
        this.k.l.setVisibility(0);
        this.k.m.setVisibility(0);
        return;
    L8:
        if (this.l.k() == false) goto L10;
        this.k.d.setVisibility(0);
        this.k.f.setVisibility(0);
        this.k.j.setVisibility(8);
        this.k.l.setVisibility(8);
        this.k.m.setVisibility(8);
        this.k.i.J(true);
        this.k.i.setVisibility(8);
        this.l.b();
        v3();
    }

    public void H3(int r5) {
        this.k.j.setProgress(r5);
        this.k.l.setText(p1.o(x0.k(R.string.party_loading_percent), new Object[]{Integer.valueOf(r5)}));
    }

    @Override // com.yy.hiyo.game.loading.a
    public boolean b3() {
        return this.j;
    }

    @Override // com.yy.hiyo.game.loading.a
    @NotNull
    public RecycleImageView getGameLoadingBackground() {
        RecycleImageView r0 = this.k.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.gameLoadPage");
        return r0;
    }

    @Nullable
    public final String getGid() {
        return this.f;
    }

    public final boolean getMIsShow() {
        return this.j;
    }

    public final long getMStartTime() {
        return this.h;
    }

    @Nullable
    public final String getRoomId() {
        return this.g;
    }

    @Nullable
    public final String getTips() {
        return this.i;
    }

    @Override // com.yy.hiyo.game.loading.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u.Y(this.n);
        this.l.e();
    }

    @Override // com.yy.hiyo.game.loading.a
    public void onHide() {
        B3();
        u3();
        this.l.e();
        com.duowan.hago.virtualscenelist.base.c r0 = (com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class);
        String r1 = this.f;
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        String r3 = r0.dq(r1);
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "loading_page_stay").p("game_id", r3);
        String r5 = this.g;
        if (r5 == null) goto L9;
        r2 = r5;
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r4.p("room_id", r2).p("time_stay", String.valueOf(System.currentTimeMillis() - this.h)));
        this.h = 0;
    }

    @Override // com.yy.hiyo.game.loading.a
    public void onShow() {
        z3();
        boolean r0 = true;
        this.m = 1;
        this.h = System.currentTimeMillis();
        D3(true);
        t3();
        String r1 = this.i;
        if (r1 == null) goto L9;
        if (r1.length() == 0) goto L9;
        r0 = false;
    L9:
        if (r0 == true) goto L11;
        this.k.m.setText(this.i);
        YYTextView r2 = this.k.m;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvLoadTips");
        k.Y(r2);
    L12:
        com.duowan.hago.virtualscenelist.base.c r3 = (com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class);
        String r4 = this.f;
        String r5 = "";
        if (r4 != null) goto L15;
        r4 = "";
    L15:
        String r6 = r3.dq(r4);
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "loading_page_expose").p("game_id", r6);
        String r8 = this.g;
        if (r8 == null) goto L19;
        r5 = r8;
    L19:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("room_id", r5));
        return;
    L11:
        YYTextView r9 = this.k.m;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tvLoadTips");
        k.E(r9);
        goto L12
    }

    public final void setGid(@Nullable String r1) {
        this.f = r1;
    }

    public final void setMIsShow(boolean r1) {
        this.j = r1;
    }

    public final void setMStartTime(long r1) {
        this.h = r1;
    }

    public final void setRoomId(@Nullable String r1) {
        this.g = r1;
    }

    public final void setTips(@Nullable String r2) {
        this.i = r2;
        VirtualSceneModuleData r0 = ((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r0.setParty3dLoadTips(r2);
    }
}
