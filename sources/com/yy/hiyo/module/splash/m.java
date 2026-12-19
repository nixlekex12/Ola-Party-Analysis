package com.yy.hiyo.module.splash;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.video.base.player.PlayState;
import com.yy.hiyo.video.base.player.VideoPlayerParam;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.splash.SplashRankInfo;
import net.ihago.base.srv.splash.SplashRankUserInfo;
import net.ihago.base.srv.splash.UserSplashConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class m extends YYFrameLayout {

    @NotNull
    private static final a k = null;

    @NotNull
    private final UserSplashConfig a;

    @NotNull
    private b b;

    @NotNull
    private final com.yy.hiyo.main.databinding.d c;
    private int d;
    private boolean f;
    private boolean g;

    @NotNull
    private final c h;

    @Nullable
    private com.yy.hiyo.video.base.player.b i;

    @NotNull
    private final Runnable j;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void Bg();

        void Qi();

        void ea(@NotNull UserSplashConfig r1);
    }

    public static final class c implements Runnable {
        final /* synthetic */ m a;

        c(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("SplashPage", "skipTimer mCurCount " + m.uc(this.a), new Object[0]);
            if (m.wc(this.a) == false) goto L6;
            return;
        L6:
            if (m.uc(this.a) >= 0) goto L9;
            m.qc(this.a).d.setVisibility(8);
            this.a.getSkipSplashListener().Bg();
            return;
        L9:
            Integer r0 = m.xc(this.a).can_skip;
            if (r0 != null) goto L13;
        L19:
            m r1 = this.a;
            m.Ac(r1, m.uc(r1) - 1);
            u.X(this, 1000);
            return;
        L13:
            if (r0.intValue() != 1) goto L19;
            if (m.uc(this.a) <= 0) goto L17;
            m.qc(this.a).d.setText(p1.p(x0.k(R.string.skip) + "(%d)", new Object[]{Integer.valueOf(m.uc(this.a))}));
        L18:
            m.qc(this.a).d.setVisibility(0);
            goto L19
        L17:
            m.qc(this.a).d.setText(R.string.skip);
            goto L18
        }
    }

    static {
        k = new a(null);
    }

    public m(@NotNull Context r4, @NotNull UserSplashConfig r5, @NotNull b r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "mSplashData");
        Intrinsics.checkNotNullParameter(r6, "skipSplashListener");
        super(r4);
        this.a = r5;
        this.b = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.main.databinding.d r9 = com.yy.hiyo.main.databinding.d.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, WindowSpBinding::inflate)");
        this.c = r9;
        this.h = new c(this);
        this.j = new i(this);
        com.yy.base.logger.m.l("SplashPage", "init screen width: " + w0.i() + ", height: " + w0.f(), new Object[0]);
        setId(R.id.splash_window);
        r9.b.setOnClickListener(new j(this));
        r9.d.setOnClickListener(new k(this));
        Oc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.main.databinding.d.c(r10, this, true);
        goto L7
    }

    public static final /* synthetic */ void Ac(m r0, int r1) {
        r0.d = r1;
    }

    private final void Bc() {
        Sc();
        com.yy.base.logger.m.l("SplashPage", "setUpSkipBtn count: " + this.a.duration + ", canSkip: " + this.a.can_skip, new Object[0]);
        this.d = this.a.duration.intValue() / 1000;
        Integer r0 = this.a.resource_type;
        if (r0 != null) goto L6;
    L8:
        this.j.run();
    L9:
        Integer r1 = this.a.can_skip;
        if (r1 != null) goto L13;
        return;
    L13:
        if (r1.intValue() != 1) goto L16;
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("function_id", "startup_jump_show").p("startup_id", this.a.theme_id).p("startup_sub_id", this.a.splash_id).p("gid", this.a.game_id).p("type_id", "" + this.a.business_type).p("jump_target", "" + this.a.redirect_type).p("action_url", "" + this.a.action_url).p("stard_time", "" + this.a.start_time).p("end_time", "" + this.a.end_time);
        StringBuilder r3 = new StringBuilder();
        r3.append("");
        long r4 = this.a.end_time.longValue();
        Long r5 = this.a.start_time;
        Intrinsics.checkNotNullExpressionValue(r5, "mSplashData.start_time");
        r3.append((r4 - r5.longValue()) / ((long) 60000));
        com.yy.yylite.commonbase.hiido.i.O(r2.p("show_time", r3.toString()));
        return;
    L16:
        return;
    L6:
        if (4 != r0.intValue()) goto L8;
        u.X(this.j, 5000);
        goto L9
    }

    private final void Cc(String r5) {
        RecycleImageView r0 = new RecycleImageView(getContext());
        r0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.c.b.addView(r0, new FrameLayout.LayoutParams(-1, -1));
        com.yy.base.imageloader.g.s0(r0, r5).g(true).d(true).m();
    }

    private final void Ec(UserSplashConfig r8, String r9) {
        com.yy.base.logger.m.l("SplashPage", "initImageSplash color: " + r8.side_color, new Object[0]);     // Catch: Exception -> L25
        String r2 = r8.side_color;     // Catch: Exception -> L25
        if (r2 != null) goto L6;
    L9:
        boolean r3 = true;
    L10:
        if (r3 == true) goto L12;
        this.c.b.setBackgroundColor(Color.parseColor(r8.side_color));     // Catch: Exception -> L25
    L13:
        SplashRankInfo r4 = r8.rank_info;     // Catch: Exception -> L25
        if (r4 != null) goto L16;
    L15:
        Fc(r9);     // Catch: Exception -> L25
        return;
    L16:
        List<SplashRankUserInfo> r5 = r4.users;     // Catch: Exception -> L25
        if (r5 == null) goto L15;
        if (r5.size() < 3) goto L15;
        long r6 = System.currentTimeMillis() / ((long) 1000);     // Catch: Exception -> L25
        Long r7 = r8.rank_info.effective_end;     // Catch: Exception -> L25
        Intrinsics.checkNotNullExpressionValue(r7, "splashData.rank_info.effective_end");     // Catch: Exception -> L25
        if (r6 >= r7.longValue()) goto L15;
        Ic(r8, r9);     // Catch: Exception -> L25
        return;
    L12:
        this.c.b.setBackgroundColor(-1);     // Catch: Exception -> L25
        goto L13
    L6:
        if (kotlin.text.h.C(r2) == true) goto L9;
        r3 = false;
    L25:
        e = move-exception;
        com.yy.base.logger.m.d("SplashPage", "initImageSplash error: " + Log.getStackTraceString(e), new Object[0]);
    }

    private final void Fc(String r6) {
        YYView r0 = new YYView(getContext());
        Bitmap r7 = BitmapFactory.decodeFile(r6);
        r0.setBackground(new BitmapDrawable(getResources(), r7));
        int r1 = (int) ((w0.i() / r7.getWidth()) * r7.getHeight());
        com.yy.base.logger.m.l("SplashPage", "initNormalImageSplash width: " + r7.getWidth() + ", height: " + r7.getHeight() + ", imageLayoutHeight: " + r1, new Object[0]);
        this.c.b.addView(r0, new FrameLayout.LayoutParams(-1, r1, 17));
    }

    private final void Ic(UserSplashConfig r6, String r7) {
        Bitmap r8 = BitmapFactory.decodeFile(r7);
        float r0 = (w0.i() / r8.getWidth()) * r8.getHeight();
        com.yy.base.logger.m.l("SplashPage", "initRankSplash width: " + r8.getWidth() + ", height: " + r8.getHeight() + ", imageLayoutHeight: " + r0, new Object[0]);
        YYFrameLayout r1 = this.c.b;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        Intrinsics.checkNotNullExpressionValue(r8, "bitmap");
        r1.addView(new n(r3, r6, r8, r0), new FrameLayout.LayoutParams(-1, (int) r0, 17));
    }

    private final void Jc(String r5) {
        YYSvgaImageView r0 = new YYSvgaImageView(getContext());
        r0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.c.b.addView(r0, new FrameLayout.LayoutParams(-1, -1));
        com.yy.framework.core.ui.svga.i.m(r0, r5, true);
    }

    private final void Kc(final UserSplashConfig r10, final String r11) {
        final long r4 = System.currentTimeMillis();
        ServiceManagerProxy.c().d(com.yy.hiyo.video.base.a.class, new l(this, r11, r10, r4));
    }

    private static final void Mc(m r8, String r9, UserSplashConfig r10, long r11, com.yy.hiyo.video.base.a r13) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$path");
        Intrinsics.checkNotNullParameter(r10, "$data");
        r8.Sc();
        com.yy.base.logger.m.l("SplashPage", "initVideoSplash observe service " + r8.g, new Object[0]);
        if (r8.g == false) goto L5;
        return;
    L5:
        com.yy.hiyo.video.base.player.b r2 = r13.Nr(new VideoPlayerParam(r9, VideoPlayerParam.c.a.a()));
        r8.i = r2;
        if (r2 == null) goto L8;
        YYFrameLayout r3 = r8.c.b;
        Intrinsics.checkNotNullExpressionValue(r3, "mBinding.wsContainer");
        com.yy.hiyo.video.base.player.f r4 = new com.yy.hiyo.video.base.player.f();
        r4.l(true);
        Unit r12 = Unit.a;
        com.yy.hiyo.video.base.player.b.a.a(r2, r3, r4, null, 4, null);
    L8:
        r8.j.run();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("function_id", "load_startup_video").p("startup_id", r10.splash_id).p(CrashHianalyticsData.TIME, String.valueOf(System.currentTimeMillis() - r11)));
    }

    private static final void Nc(m r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        u.Y(r1.h);
        u.W(r1.h);
    }

    private final void Oc() {
        String r0 = ResPersistUtils.f(ResPersistUtils.Dir.SPLASH, this.a.resource_url);
        boolean r2 = false;
        com.yy.base.logger.m.l("SplashPage", "showSplash id=" + this.a.splash_id + ", type=" + this.a.resource_type + ", path=" + r0, new Object[0]);
        if (r0 != null) goto L5;
    L6:
        r2 = true;
    L7:
        if (r2 == false) goto L10;
    L8:
        this.b.Bg();
        return;
    L10:
        Integer r3 = this.a.resource_type;
        if (r3 != null) goto L14;
    L16:
        if (r3 == null) goto L22;
        if (r3.intValue() != 1) goto L22;
        UserSplashConfig r1 = this.a;
        Intrinsics.checkNotNullExpressionValue(r0, "path");
        Ec(r1, r0);
    L33:
        Bc();
        return;
    L22:
        if (r3 == null) goto L28;
        if (r3.intValue() != 2) goto L28;
        Intrinsics.checkNotNullExpressionValue(r0, "path");
        Cc(r0);
    L28:
        if (r3 == null) goto L8;
        if (r3.intValue() != 4) goto L8;
        UserSplashConfig r4 = this.a;
        Intrinsics.checkNotNullExpressionValue(r0, "path");
        Kc(r4, r0);
        goto L33
    L14:
        if (r3.intValue() != 3) goto L16;
        Intrinsics.checkNotNullExpressionValue(r0, "path");
        Jc(r0);
        goto L33
    L5:
        if (kotlin.text.h.C(r0) == false) goto L7;
        goto L6
    }

    private final void Sc() {
        u.Y(this.h);
        u.Y(this.j);
    }

    public static /* synthetic */ void gc(m r0) {
        Nc(r0);
    }

    public static /* synthetic */ void hc(m r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void jc(m r0, String r1, UserSplashConfig r2, long r3, com.yy.hiyo.video.base.a r5) {
        Mc(r0, r1, r2, r3, r5);
    }

    public static /* synthetic */ void lc(m r0, View r1) {
        pc(r0, r1);
    }

    private static final void mc(m r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.f == false) goto L5;
        return;
    L5:
        r0.f = true;
        r0.b.ea(r0.a);
    }

    private static final void pc(m r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.f == false) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("function_id", "startup_jump_click").p("startup_id", r5.a.theme_id).p("startup_sub_id", r5.a.splash_id).p("gid", r5.a.game_id).p("type_id", "" + r5.a.business_type).p("jump_target", "" + r5.a.redirect_type).p("action_url", "" + r5.a.action_url).p("stard_time", "" + r5.a.start_time).p("end_time", "" + r5.a.end_time);
        StringBuilder r0 = new StringBuilder();
        r0.append("");
        long r1 = r5.a.end_time.longValue();
        Long r3 = r5.a.start_time;
        Intrinsics.checkNotNullExpressionValue(r3, "mSplashData.start_time");
        r0.append((r1 - r3.longValue()) / ((long) 60000));
        com.yy.yylite.commonbase.hiido.i.O(r7.p("show_time", r0.toString()));
        r5.b.Qi();
        r5.c.d.setVisibility(8);
    }

    public static final /* synthetic */ com.yy.hiyo.main.databinding.d qc(m r0) {
        return r0.c;
    }

    public static final /* synthetic */ int uc(m r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean wc(m r0) {
        return r0.g;
    }

    public static final /* synthetic */ UserSplashConfig xc(m r0) {
        return r0.a;
    }

    @NotNull
    public final View getOffsetView() {
        YYTextView r0 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r0, "mBinding.wsSkip");
        return r0;
    }

    @NotNull
    public final b getSkipSplashListener() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g = true;
        com.yy.base.logger.m.l("SplashPage", "onDetachedFromWindow", new Object[0]);
        Sc();
        com.yy.hiyo.video.base.player.b r1 = this.i;
        if (r1 == null) goto L8;
        com.yy.base.logger.m.l("SplashPage", "onDetachedFromWindow " + r1.getState(), new Object[0]);
        if (r1.getState() != PlayState.PLAYING) goto L7;
        com.yy.base.logger.m.l("SplashPage", "onDetachedFromWindow stop video player", new Object[0]);
        r1.a();
    L7:
        r1.destroy();
    L8:
        this.i = null;
    }

    public final void setSkipSplashListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
