package com.yy.hiyo.channel.component.theme.handler;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.dres.ResDownloadUtils;
import com.yy.appbase.unifyconfig.config.kd;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.video.base.player.g;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class VideoThemeHandler {

    @NotNull
    private final FrameLayout a;

    @NotNull
    private ArrayMap<String, Integer> b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @Nullable
    private g e;
    private final boolean f;

    @NotNull
    private com.yy.hiyo.channel.component.theme.handler.a g;

    @NotNull
    private String h;
    private boolean i;

    @Nullable
    private Function1<? super com.yy.hiyo.channel.component.theme.handler.a, Unit> j;
    private boolean k;

    @Nullable
    private String l;
    private boolean m;
    private int n;

    @Nullable
    private g o;
    private int p;

    public static final class a extends g {
        final /* synthetic */ VideoThemeHandler a;

        a(VideoThemeHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void f(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            super.f(r2, r3, r4);
            g r0 = this.a.p();
            if (r0 == null) goto L6;
            r0.f(r2, r3, r4);
            return;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void h(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "player");
            g r0 = this.a.p();
            if (r0 == null) goto L6;
            r0.h(r2, r3, r4, r5);
        L6:
            if (VideoThemeHandler.k(this.a) == false) goto L8;
            return;
        L8:
            if (TextUtils.isEmpty(VideoThemeHandler.d(this.a).b()) == false) goto L10;
            return;
        L10:
            if (VideoThemeHandler.i(this.a) == false) goto L12;
        L16:
            FrameLayout r6 = VideoThemeHandler.b(this.a);
            int r7 = x0.b(R.color.transparent);
        L17:
            r6.setBackgroundColor(r7);
            Function1 r8 = VideoThemeHandler.e(this.a);
            if (r8 == null) goto L23;
            r8.invoke(VideoThemeHandler.d(this.a));
            return;
        L23:
            return;
        L12:
            if (VideoThemeHandler.h(this.a) == false) goto L16;
            if (TextUtils.isEmpty(VideoThemeHandler.g(this.a)) == true) goto L16;
            r6 = VideoThemeHandler.b(this.a);
            r7 = i.e(VideoThemeHandler.g(this.a));
            goto L17
        }
    }

    public static final class b implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ String a;
        final /* synthetic */ Function1<com.yy.hiyo.channel.component.theme.handler.a, Unit> b;
        final /* synthetic */ VideoThemeHandler c;

        /* JADX WARN: Multi-variable type inference failed */
        b(String r1, Function1<? super com.yy.hiyo.channel.component.theme.handler.a, Unit> r2, VideoThemeHandler r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.d("ChannelVideoBgPresenter", "fetchFile onFail errCode: %d, msg: %s", new Object[]{Integer.valueOf(r2), r3});
            VideoThemeHandler.l(this.c, this.a, this.b);
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (TextUtils.isEmpty(r2) == true) goto L5;
            String r0 = this.a;
            Intrinsics.e(r2);
            com.yy.hiyo.channel.component.theme.handler.a r4 = new com.yy.hiyo.channel.component.theme.handler.a(r0, r2);
            this.b.invoke(r4);
            return;
        L5:
            m.d("ChannelVideoBgPresenter", "fetchFile onSuccess but data is empty", new Object[0]);
            VideoThemeHandler.l(this.c, this.a, this.b);
        }
    }

    public VideoThemeHandler(@NotNull FrameLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "bgContainer");
        this.a = r2;
        this.b = new ArrayMap();
        this.c = k.b(VideoThemeHandler$cacheDir$2.INSTANCE);
        this.d = k.b(new VideoThemeHandler$download$2(this));
        this.f = Intrinsics.c(r2.getTag(R.id.tag_use_festival_bg_view), Boolean.TRUE);
        this.g = new com.yy.hiyo.channel.component.theme.handler.a("", "");
        this.h = "";
        this.n = -1;
        this.p = a1.f().m();
        this.k = kd.b.a();
        this.e = new a(this);
    }

    private static final void A(VideoThemeHandler r1, String r2, Function1 r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$url");
        Intrinsics.checkNotNullParameter(r3, "$callback");
        if (r1.i == false) goto L5;
        return;
    L5:
        if (p1.k(r2, r1.g.b()) == false) goto L9;
        r1.m(r2, r3);
        return;
    }

    public static /* synthetic */ void a(VideoThemeHandler r0, String r1, Function1 r2) {
        A(r0, r1, r2);
    }

    public static final /* synthetic */ FrameLayout b(VideoThemeHandler r0) {
        return r0.a;
    }

    public static final /* synthetic */ String c(VideoThemeHandler r0) {
        return r0.n();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.theme.handler.a d(VideoThemeHandler r0) {
        return r0.g;
    }

    public static final /* synthetic */ Function1 e(VideoThemeHandler r0) {
        return r0.j;
    }

    public static final /* synthetic */ g f(VideoThemeHandler r0) {
        return r0.e;
    }

    public static final /* synthetic */ String g(VideoThemeHandler r0) {
        return r0.l;
    }

    public static final /* synthetic */ boolean h(VideoThemeHandler r0) {
        return r0.k;
    }

    public static final /* synthetic */ boolean i(VideoThemeHandler r0) {
        return r0.m;
    }

    public static final /* synthetic */ c j(VideoThemeHandler r0, boolean r1) {
        return r0.r(r1);
    }

    public static final /* synthetic */ boolean k(VideoThemeHandler r0) {
        return r0.i;
    }

    public static final /* synthetic */ void l(VideoThemeHandler r0, String r1, Function1 r2) {
        r0.z(r1, r2);
    }

    private final void m(String r3, Function1<? super com.yy.hiyo.channel.component.theme.handler.a, Unit> r4) {
        o().v(r3, new b(r3, r4, this));
    }

    private final String n() {
        return (String) this.c.getValue();
    }

    private final ResDownloadUtils o() {
        return (ResDownloadUtils) this.d.getValue();
    }

    private final String[] q() {
        return new String[]{".mp4", ".mkv", ".webm", ".avi", ".3gp", ".mov", ".m4v", ".3gpp"};
    }

    private final c r(boolean r4) {
        c r0 = (c) this.a.findViewById(R.id.channelBgVideoView);
        if (r0 != null) goto L7;
        if (r4 == false) goto L8;
        Context r5 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "bgContainer.context");
        c r1 = new c(r5, this.f);
        r1.setId(R.id.channelBgVideoView);
        r1.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.a.addView(r1);
        return r1;
    L8:
        return r0;
    L7:
        return r0;
    }

    static /* synthetic */ c s(VideoThemeHandler r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        return r0.r(r1);
    }

    private final void t(boolean r4) {
        com.yy.hiyo.channel.component.theme.handler.a r0 = this.g;
        r0.d("");
        r0.c("");
        c r1 = s(this, false, 1, null);
        if (r1 == null) goto L17;
        if (r4 == false) goto L16;
        r1.r3();
        if (r1.getParent() == null) goto L17;
        if ((r1.getParent() instanceof ViewGroup) == false) goto L17;
        ViewParent r5 = r1.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r5).removeView(r1);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L17;
        throw e;
    L16:
        r1.v3();
    L17:
        this.b.clear();
    }

    static /* synthetic */ void u(VideoThemeHandler r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.t(r1);
    }

    private final void z(final String r4, final Function1<? super com.yy.hiyo.channel.component.theme.handler.a, Unit> r5) {
        if (this.i == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return;
    L7:
        if (p1.k(r4, this.g.b()) == true) goto L10;
        return;
    L10:
        if (this.b.containsKey(r4) == false) goto L15;
        Integer r0 = this.b.get(r4);
        Intrinsics.e(r0);
        if (r0.intValue() <= 2) goto L15;
        return;
    L15:
        if (this.b.containsKey(r4) == false) goto L17;
        Integer r1 = this.b.get(r4);
        Intrinsics.e(r1);
        this.b.put(r4, Integer.valueOf(r1.intValue() + 1));
    L18:
        m.l("ChannelVideoBgPresenter", "retryDownloadResource， url: " + r4 + ", " + this.b.get(r4), new Object[0]);
        u.X(new d(this, r4, r5), 5000);
        return;
    L17:
        this.b.put(r4, 1);
        goto L18
    }

    public final void B(int r1) {
        this.n = r1;
    }

    public final void C(@Nullable g r1) {
        this.o = r1;
    }

    public final void D(@NotNull Function1<? super com.yy.hiyo.channel.component.theme.handler.a, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.j = r2;
    }

    public void E(@Nullable com.yy.hiyo.channel.base.bean.theme.a r6) {
        if (r6 != null) goto L5;
        m.d("ChannelVideoBgPresenter", "setTempTheme is not supportVideoUrl!", new Object[0]);
        return;
    L5:
        this.m = true;
        FrameLayout.LayoutParams r1 = null;
        this.l = null;
        H(r6.b());
        c r7 = r(true);
        if (r7 == null) goto L17;
        ViewGroup.LayoutParams r0 = r7.getLayoutParams();
        if ((r0 instanceof FrameLayout.LayoutParams) == false) goto L10;
        r1 = (FrameLayout.LayoutParams) r0;
    L10:
        if (r1 != null) goto L12;
        return;
    L12:
        if (this.f == false) goto L14;
        int r2 = a1.f().m();
        r1.width = r2;
        r1.height = (int) (r2 * 2.3055556f);
        int r3 = 48;
    L15:
        r1.gravity = r3;
        r7.setLayoutParams(r0);
        return;
    L14:
        r1.width = -1;
        r1.height = -1;
        r3 = 17;
        goto L15
    }

    public void F(@Nullable ThemeItemBean r8) {
        boolean r0 = false;
        if (r8 != null) goto L6;
        m.d("ChannelVideoBgPresenter", "setTheme is not supportVideoUrl!", new Object[0]);
        return;
    L6:
        FrameLayout.LayoutParams r1 = null;
        this.l = null;
        this.m = false;
        String r2 = r8.getNewVideoUrl();
        Intrinsics.checkNotNullExpressionValue(r2, "theme.newVideoUrl");
        if (r2.length() <= 0) goto L9;
        boolean r3 = true;
    L10:
        float r5 = 1.7786666f;
        String r6 = r8.getNewVideoUrl();
        Intrinsics.checkNotNullExpressionValue(r6, "theme.newVideoUrl");
        if (r6.length() <= 0) goto L13;
        r0 = true;
    L13:
        if (r0 == false) goto L15;
        H(r8.getNewVideoUrl());
        r5 = 2.3333333f;
    L16:
        c r4 = r(true);
        if (r4 != null) goto L19;
        return;
    L19:
        if (this.k == true) goto L21;
    L22:
        if (r3 == false) goto L32;
    L23:
        this.l = r8.getTitleColor();
        int r9 = this.p;
        float r7 = r5 * r9;
        ViewGroup.LayoutParams r10 = r4.getLayoutParams();
        if ((r10 instanceof FrameLayout.LayoutParams) == false) goto L26;
        r1 = (FrameLayout.LayoutParams) r10;
    L26:
        if (r1 == null) goto L43;
        r1.width = r9;
        r1.height = (int) r7;
        int r11 = this.n;
        if (r11 > 0) goto L31;
        r11 = 80;
    L31:
        r1.gravity = r11;
        r4.setLayoutParams(r10);
        return;
    L43:
        return;
    L32:
        ViewGroup.LayoutParams r12 = r4.getLayoutParams();
        if ((r12 instanceof FrameLayout.LayoutParams) == false) goto L35;
        r1 = (FrameLayout.LayoutParams) r12;
    L35:
        if (r1 == null) goto L45;
        r1.width = -1;
        r1.height = -1;
        int r13 = this.n;
        if (r13 > 0) goto L40;
        r13 = 17;
    L40:
        r1.gravity = r13;
        r4.setLayoutParams(r12);
        return;
    L45:
        return;
    L21:
        if (TextUtils.isEmpty(r8.getTitleColor()) == false) goto L23;
    L15:
        H(r8.getVideoUrl());
        goto L16
    L9:
        r3 = false;
        goto L10
    }

    public final void G(int r1) {
        this.p = r1;
    }

    public final void H(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (p1.k(r3, this.g.b()) == true) goto L14;
        Intrinsics.e(r3);
        if (v(r3) == true) goto L11;
        I();
        m.d("ChannelVideoBgPresenter", "startVideoBg is not supportVideoUrl!", new Object[0]);
        return;
    L11:
        this.g.d(r3);
        m(r3, new VideoThemeHandler$startVideoBg$1$1(this));
        return;
    }

    public final void I() {
        u(this, false, 1, null);
        this.h = "";
    }

    @Nullable
    public final g p() {
        return this.o;
    }

    public final boolean v(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.URL);
        String[] r0 = q();
        int r1 = r0.length;
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L18;
        String r5 = r0[r3];
        if (h.x(r9, r5, true) == false) goto L8;
    L11:
        boolean r6 = true;
    L12:
        if (r6 == true) goto L13;
        r3 = r3 + 1;
        goto L4
    L13:
        return true;
    L8:
        if (h.U(r9, r5, false, 2, null) == true) goto L11;
        r6 = false;
        goto L12
    L18:
        return false;
    }

    public void w() {
        this.i = true;
        c r0 = s(this, false, 1, null);
        if (r0 == null) goto L15;
        r0.r3();
        if (r0.getParent() == null) goto L15;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    L15:
        this.b.clear();
        this.h = "";
        this.j = null;
        this.e = null;
    }

    public void x(boolean r1) {
        if (r1 == true) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(this.h) == true) goto L8;
        H(this.h);
        this.h = "";
        return;
    }

    public void y() {
        this.h = this.g.b();
        t(false);
    }
}
