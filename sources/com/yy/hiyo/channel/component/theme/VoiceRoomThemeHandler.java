package com.yy.hiyo.channel.component.theme;

import android.text.TextUtils;
import android.widget.FrameLayout;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.na;
import com.yy.appbase.unifyconfig.config.oa;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.component.theme.handler.VideoThemeHandler;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.SourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class VoiceRoomThemeHandler {

    @NotNull
    private final FrameLayout a;

    @Nullable
    private com.yy.hiyo.channel.component.theme.handler.b b;
    private boolean c;

    @Nullable
    private VideoThemeHandler d;

    @Nullable
    private ThemeItemBean e;

    @Nullable
    private com.yy.hiyo.channel.base.bean.theme.a f;
    private int g;

    public VoiceRoomThemeHandler(@NotNull FrameLayout r3) {
        Intrinsics.checkNotNullParameter(r3, "bgContainer");
        this.a = r3;
        this.b = new com.yy.hiyo.channel.component.theme.handler.b(r3);
        int r4 = 3;
        this.g = 3;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.ROOM_THEME_CONFIG);
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0 instanceof na) == false) goto L12;
        oa r1 = ((na) r0).b();
        if (r1 == null) goto L9;
        r4 = r1.b();
    L9:
        this.g = r4;
        return;
    }

    public static final /* synthetic */ FrameLayout a(VoiceRoomThemeHandler r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.theme.handler.b b(VoiceRoomThemeHandler r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean c(VoiceRoomThemeHandler r0, com.yy.hiyo.channel.component.theme.handler.a r1) {
        return r0.f(r1);
    }

    public static final /* synthetic */ boolean d(VoiceRoomThemeHandler r0) {
        return r0.c;
    }

    private final VideoThemeHandler e() {
        if (this.d != null) goto L5;
        VideoThemeHandler r0 = new VideoThemeHandler(this.a);
        r0.B(80);
        this.d = r0;
        Intrinsics.e(r0);
        r0.D(new VoiceRoomThemeHandler$getVideoThemeHandler$2(this));
    L5:
        VideoThemeHandler r1 = this.d;
        Intrinsics.e(r1);
        return r1;
    }

    private final boolean f(com.yy.hiyo.channel.component.theme.handler.a r3) {
        com.yy.hiyo.channel.base.bean.theme.a r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        if (p1.k(r0.b(), r3.b()) == false) goto L6;
    L12:
        return true;
    L6:
        ThemeItemBean r1 = this.e;
        if (r1 == null) goto L13;
        Intrinsics.e(r1);
        if (p1.k(r1.getVideoUrl(), r3.b()) == true) goto L12;
        ThemeItemBean r2 = this.e;
        Intrinsics.e(r2);
        if (p1.k(r2.getNewVideoUrl(), r3.b()) == true) goto L12;
    L13:
        return false;
    }

    private final boolean g(com.yy.hiyo.channel.base.bean.theme.a r5) {
        if (Intrinsics.c(r5, this.f) == false) goto L5;
        return true;
    L5:
        com.yy.hiyo.channel.base.bean.theme.a r0 = this.f;
        if (r0 != null) goto L8;
        return false;
    L8:
        if (r0.a() == r5.a()) goto L10;
        return false;
    L10:
        if (Intrinsics.c(r0.c(), r5.c()) == true) goto L12;
        return false;
    L12:
        if (p1.k(r0.b(), r5.b()) == true) goto L14;
        return false;
    L14:
        if (r0.e() != r5.e()) goto L21;
        return true;
    L21:
        return false;
    }

    public void h() {
        this.c = true;
        com.yy.hiyo.channel.component.theme.handler.b r0 = this.b;
        if (r0 == null) goto L5;
        r0.z();
    L5:
        this.b = null;
        VideoThemeHandler r1 = this.d;
        if (r1 == null) goto L8;
        r1.w();
    L8:
        this.d = null;
    }

    public void i(boolean r2) {
        VideoThemeHandler r0 = this.d;
        if (r0 == null) goto L5;
        r0.x(r2);
    L5:
        com.yy.hiyo.channel.component.theme.handler.b r1 = this.b;
        if (r1 == null) goto L9;
        r1.A(r2);
        return;
    }

    public void j() {
        VideoThemeHandler r0 = this.d;
        if (r0 == null) goto L5;
        r0.y();
    L5:
        com.yy.hiyo.channel.component.theme.handler.b r1 = this.b;
        if (r1 == null) goto L9;
        r1.B();
        return;
    }

    public final void k() {
        ThemeItemBean r0 = this.e;
        this.f = null;
        this.e = null;
        if (r0 == null) goto L6;
        m(r0);
        return;
    }

    public void l(@Nullable com.yy.hiyo.channel.base.bean.theme.a r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (g(r4) == true) goto L24;
        this.f = r4;
        if (TextUtils.isEmpty(r4.b()) == true) goto L13;
        VideoThemeHandler r0 = e();
        String r1 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r1, "theme.bgUrl");
        if (r0.v(r1) == false) goto L13;
        VideoThemeHandler r2 = this.d;
        if (r2 == null) goto L21;
        r2.E(r4);
        return;
    L21:
        return;
    L13:
        VideoThemeHandler r3 = this.d;
        if (r3 == null) goto L16;
        r3.I();
    L16:
        com.yy.hiyo.channel.component.theme.handler.b r5 = this.b;
        if (r5 == null) goto L23;
        r5.D(r4);
        return;
    L23:
        return;
    }

    public void m(@Nullable ThemeItemBean r4) {
        if (r4 != null) goto L4;
    L32:
        m.l("VoiceRoomThemeHandler", "setTheme return theme:" + r4, new Object[0]);
        return;
    L4:
        if (Intrinsics.c(r4, this.e) == true) goto L32;
        com.yy.hiyo.channel.base.bean.theme.a r0 = this.f;
        if (r0 == null) goto L13;
        Intrinsics.e(r0);
        if (r0.f() == true) goto L13;
        this.e = r4;
        return;
    L13:
        if (r4.getDynamicType() == SourceType.DynamicTypeMp4.getValue()) goto L15;
    L24:
        VideoThemeHandler r1 = this.d;
        if (r1 == null) goto L27;
        r1.I();
    L27:
        com.yy.hiyo.channel.component.theme.handler.b r2 = this.b;
        if (r2 == null) goto L30;
        r2.E(r4);
    L30:
        this.e = r4;
        ThemeAvatarViewKt.i(this, this.a, r4.background);
        return;
    L15:
        if (g.a() < this.g) goto L24;
        VideoThemeHandler r3 = e();
        String r5 = r4.getVideoUrl();
        Intrinsics.checkNotNullExpressionValue(r5, "theme.videoUrl");
        if (r3.v(r5) == false) goto L24;
        com.yy.hiyo.channel.component.theme.handler.b r6 = this.b;
        if (r6 == null) goto L21;
        r6.C(r4);
    L21:
        VideoThemeHandler r7 = this.d;
        if (r7 == null) goto L30;
        r7.F(r4);
        goto L30
    }
}
