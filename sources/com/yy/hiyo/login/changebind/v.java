package com.yy.hiyo.login.changebind;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.uaasadmin.QueryAccountClaimResp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class v implements x {

    @Nullable
    private WeakReference<ChangeBindMainWindow> a;

    @SourceDebugExtension
    public static final class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ v b;
        final /* synthetic */ ChangeBindMainWindow c;

        public a(View r1, v r2, ChangeBindMainWindow r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            this.a.removeOnAttachStateChangeListener(this);
            v.c(this.b, new WeakReference(this.c));
            ChangeBindMainWindow r4 = this.c;
            if (ViewCompat.a0(r4) == true) goto L5;
            v.c(this.b, null);
            return;
        L5:
            r4.addOnAttachStateChangeListener(new b(r4, this.b));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }
    }

    @SourceDebugExtension
    public static final class b implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ v b;

        public b(View r1, v r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            this.a.removeOnAttachStateChangeListener(this);
            v.c(this.b, null);
        }
    }

    public v() {
    }

    public static /* synthetic */ void b(Function1 r0, String r1) {
        d(r0, r1);
    }

    public static final /* synthetic */ void c(v r0, WeakReference r1) {
        r0.a = r1;
    }

    private static final void d(Function1 r3, String r4) {
        Intrinsics.checkNotNullParameter(r3, "$next");
        com.yy.base.logger.m.l("ChangeBindUiService", "choose image " + r4, new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r4, "originPath");
        r3.invoke(r4);
    }

    @Override // com.yy.hiyo.login.changebind.x
    public void Gi() {
        com.yy.appbase.service.o0.c(this, new ChangeBindPhoneOthersWindow(true), false, 2, null);
    }

    @Override // com.yy.hiyo.login.changebind.x
    public void LE() {
        WeakReference<ChangeBindMainWindow> r0 = this.a;
        if (r0 == null) goto L5;
        ChangeBindMainWindow r1 = r0.get();
    L6:
        if (r1 != null) goto L15;
        ChangeBindMainWindow r2 = new ChangeBindMainWindow();
        com.yy.appbase.service.o0.c(this, r2, false, 2, null);
        if (ViewCompat.a0(r2) == false) goto L14;
        c(this, new WeakReference(r2));
        if (ViewCompat.a0(r2) == true) goto L12;
        c(this, null);
        return;
    L12:
        View.OnAttachStateChangeListener r3 = new b(r2, this);
    L13:
        r2.addOnAttachStateChangeListener(r3);
        return;
    L14:
        r3 = new a(r2, this, r2);
        goto L13
    L15:
        WeakReference<ChangeBindMainWindow> r4 = this.a;
        Intrinsics.e(r4);
        ChangeBindMainWindow r5 = r4.get();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.login.changebind.ChangeBindMainWindow");
        getEnv().k2().n(r5, true);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.login.changebind.x
    public void SL(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "serviceCode");
        com.yy.appbase.service.o0.c(this, new ChangeBindSuccessWindow(r4), false, 2, null);
    }

    @Override // com.yy.hiyo.login.changebind.x
    public void b0() {
        com.yy.appbase.service.o0.c(this, new ChangeBindSearchWindow(), false, 2, null);
    }

    @Override // com.yy.hiyo.login.changebind.x
    public void b7(@NotNull ChangedBindAccount.PayPlatform r4) {
        Intrinsics.checkNotNullParameter(r4, "platform");
        com.yy.appbase.service.o0.c(this, new ChangeBindOrderDemoWindow(r4), false, 2, null);
    }

    @Override // com.yy.appbase.service.n0
    @NotNull
    public com.yy.framework.core.m getEnv() {
        return x.a.a(this);
    }

    @Override // com.yy.hiyo.login.changebind.x
    public void nJ(@NotNull String r2, @NotNull String r3, @NotNull QueryAccountClaimResp r4) {
        Intrinsics.checkNotNullParameter(r2, "workId");
        Intrinsics.checkNotNullParameter(r3, "phone");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.appbase.service.o0.c(this, new ChangeBindStatusWindow(r2, r3, r4), false, 2, null);
    }

    @Override // com.yy.hiyo.login.changebind.x
    public void pk(@NotNull final Function1<? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "next");
        AlbumConfig r0 = AlbumConfig.getDefault();
        r0.maxCount = 1;
        r0.type = 7;
        r0.mMediaMode = 4;
        r0.styleType = 0;
        Map<String, Object> r1 = r0.toolMap;
        Intrinsics.checkNotNullExpressionValue(r1, "toolMap");
        r1.put("TOOL_RECORD_EXIT_CHANNEL", Boolean.FALSE);
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).iJ("FTImSelectImage", 6, r0, new u(r5));
    }

    @Override // com.yy.hiyo.login.changebind.x
    public void uM() {
        com.yy.appbase.service.o0.c(this, new ChangeBindPhoneOthersWindow(false), false, 2, null);
    }
}
