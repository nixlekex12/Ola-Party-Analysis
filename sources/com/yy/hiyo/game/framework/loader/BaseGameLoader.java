package com.yy.hiyo.game.framework.loader;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.CallSuper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.IGameDownloadInterface;
import com.yy.hiyo.game.framework.ComDepGameManagerPresenter;
import com.yy.hiyo.game.framework.GameDownloadPresenter;
import com.yy.hiyo.game.framework.report.GameReport;
import com.yy.hiyo.mvp.base.q;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.Random;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public abstract class BaseGameLoader extends com.yy.framework.core.k implements e, com.yy.hiyo.mvp.base.i {

    @NotNull
    public static final a k = null;

    @Nullable
    private GameDownloadPresenter a;

    @Nullable
    private ComDepGameManagerPresenter b;

    @NotNull
    private final t<Integer> c;

    @NotNull
    private final t<Integer> d;
    private int f;

    @Nullable
    private GameInfo g;

    @NotNull
    private volatile String h;

    @NotNull
    private volatile String[] i;

    @NotNull
    private final q j;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface LoadFailCode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface LoaderState {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        @NotNull
        com.yy.hiyo.game.framework.core.base.b a();

        @NotNull
        com.yy.hiyo.game.service.c b();

        void c(int r1);

        @Nullable
        com.yy.hiyo.game.service.bean.j d();

        @NotNull
        GameReport e();

        @Nullable
        Activity getActivity();
    }

    static {
        k = new a(null);
    }

    public BaseGameLoader(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.c = new t();
        this.d = new t();
        this.f = -1;
        this.h = "";
        this.i = new String[0];
        this.j = new q(this);
        E0(Lifecycle.Event.ON_CREATE);
        E0(Lifecycle.Event.ON_START);
        E0(Lifecycle.Event.ON_RESUME);
    }

    private static final void AO(BaseGameLoader r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$path");
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(r2), "game path:%s, fileExist:%b, ver:%s, url:%s", new Object[]{r3, Boolean.valueOf(w1.j0(r3))});
    }

    private final String JO() {
        StringBuilder r0 = new StringBuilder();
        Random r1 = new Random();
    L4:
        if (r0.length() >= 18) goto L6;
        r0.append("ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890".charAt((int) (r1.nextFloat() * 36)));
        goto L4
    L6:
        String r2 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "salt.toString()");
        return r2;
    }

    public static /* synthetic */ void OO(BaseGameLoader r0, int r1, int r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = -1;
    L6:
        r0.NO(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoadFail");
    }

    public static /* synthetic */ void tO(BaseGameLoader r0, String r1) {
        AO(r0, r1);
    }

    @NotNull
    public androidx.lifecycle.n BO() {
        return this;
    }

    @NotNull
    public final t<Integer> CO() {
        return this.d;
    }

    @NotNull
    public t<Integer> DO() {
        return this.c;
    }

    @Override // com.yy.hiyo.mvp.base.i
    public final void E0(@NotNull Lifecycle.Event r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        this.j.h(r2);
    }

    @Nullable
    public ComDepGameManagerPresenter EO() {
        return this.b;
    }

    @Nullable
    public GameDownloadPresenter FO() {
        return this.a;
    }

    @Nullable
    public final GameInfo GO() {
        return this.g;
    }

    @NotNull
    public final String[] HO() {
        return this.i;
    }

    @NotNull
    public final String IO() {
        return JO();
    }

    @NotNull
    public String KO(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        GameInfo r0 = this.g;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        return r4;
    L10:
        Uri r5 = Uri.parse(r4);
        String r2 = r5.getScheme();
        if (r2 != null) goto L13;
        r2 = "";
    L13:
        String r3 = r2 + "://" + r5.getHost();
        if (r5.getPort() > 0) goto L16;
        return r3;
    L16:
        return r3 + ':' + r5.getPort();
    L5:
        if (r0.isUnityGame() != true) goto L7;
        goto L7
    }

    @NotNull
    public final t<Integer> LO() {
        return this.c;
    }

    @CallSuper
    public void MO(@Nullable String r4, @Nullable String r5, @NotNull GameInfo r6) {
        Intrinsics.checkNotNullParameter(r6, "gameInfo");
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "initLoader url: " + r4 + ", roomId: " + r5 + ", gameInfo: " + r6, new Object[0]);
        this.g = r6;
        GameDownloadPresenter r7 = new GameDownloadPresenter(r6);
        r7.d(r6, true);
        SO(r7);
        Context r8 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r8, "mContext");
        ComDepGameManagerPresenter r9 = new ComDepGameManagerPresenter(r6, r8);
        r9.f();
        RO(r9);
    }

    public final void NO(int r2, int r3) {
        if (this.d.f() == null) goto L6;
        this.d.n(Integer.valueOf(r2));
        this.f = r3;
        return;
    }

    public void PO(@NotNull String r1, int r2) {
        e.a.a(this, r1, r2);
    }

    public final void QO(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public void RO(@Nullable ComDepGameManagerPresenter r1) {
        this.b = r1;
    }

    public void SO(@Nullable GameDownloadPresenter r1) {
        this.a = r1;
    }

    public final void TO(@NotNull String[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public void UO(@Nullable IGameDownloadInterface r1) {
        e.a.b(this, r1);
    }

    @Override // androidx.lifecycle.n
    @NotNull
    public Lifecycle getLifecycle() {
        return this.j;
    }

    public void uO(@NotNull String r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "path");
    }

    public void vO() {
        GameDownloadPresenter r0 = FO();
        if (r0 == null) goto L6;
        r0.g();
        return;
    }

    public void wO() {
        E0(Lifecycle.Event.ON_PAUSE);
        E0(Lifecycle.Event.ON_DESTROY);
    }

    @NotNull
    public List<String> xO() {
        GameInfo r0 = this.g;
        if (r0 == null) goto L10;
        GameDownloadPresenter r1 = FO();
        if (r1 == null) goto L7;
        List<String> r2 = r1.j(r0);
    L8:
        if (r2 == null) goto L10;
        return r2;
    L7:
        r2 = null;
    L10:
        return r.m();
    }

    @NotNull
    public final String yO() {
        return this.h;
    }

    @NotNull
    public final String[] zO(@NotNull final String r6) {
        Intrinsics.checkNotNullParameter(r6, "path");
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "game path:%s, fileExist:%b, ver:%s, url:%s", new Object[]{r6, Boolean.valueOf(w1.j0(r6))});
    L7:
        return new String[]{r6};
    L5:
        u.q(new com.yy.hiyo.game.framework.loader.a(this, r6));
        goto L7
    }
}
