package com.yy.hiyo.login.growth;

import android.media.MediaPlayer;
import android.os.Message;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.l;
import com.yy.base.logger.m;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.login.s0;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LoginBackgroundExperiment extends AbsExperiment implements u<DeepLinkBundle> {

    @NotNull
    public static final a s = null;
    private long l;

    @Nullable
    private com.yy.hiyo.login.growth.b m;

    @Nullable
    private Runnable n;
    private boolean o;

    @Nullable
    private MediaPlayer p;
    private boolean q;
    private boolean r;

    @GrowthExperimentCreator
    public static final class LoginBackgroundExperimentCreator extends com.yy.appbase.growth.d {
        public LoginBackgroundExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new LoginBackgroundExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return com.yy.base.env.a.c();
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return false;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            if (g() == true) goto L5;
        L8:
            return true;
        L5:
            if (com.yy.appbase.account.b.r() == true) goto L8;
            return false;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ LoginBackgroundExperiment a;
        final /* synthetic */ Message b;

        public b(LoginBackgroundExperiment r1, Message r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LoginBackgroundExperiment.T(this.a, this.b);
        }
    }

    static {
        s = new a(null);
    }

    public LoginBackgroundExperiment() {
    }

    public static /* synthetic */ void S() {
        V();
    }

    public static final /* synthetic */ void T(LoginBackgroundExperiment r0, Message r1) {
        r0.X(r1);
    }

    private final void U() {
        if (this.n != null) goto L5;
        this.n = new c();
    L5:
        Runnable r0 = this.n;
        if (r0 == null) goto L9;
        com.yy.base.taskexecutor.u.X(r0, 600000);
        return;
    }

    private static final void V() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "login_time_exceed").p("login_time", "600000"));
    }

    private final long W(Message r5) {
        Runnable r6 = this.n;
        if (r6 == null) goto L6;
        com.yy.base.taskexecutor.u.Y(r6);
    L6:
        return System.currentTimeMillis() - this.l;
    }

    private final void X(Message r4) {
        Object r5 = r4.obj;
        if ((r5 instanceof com.yy.hiyo.login.growth.b) == false) goto L12;
        com.yy.hiyo.login.growth.b r6 = (com.yy.hiyo.login.growth.b) r5;
        this.m = r6;
        if ((r6.a() instanceof ConstraintLayout) == true) goto L8;
        m.w("LoginBackgroundExperiment", "handleInit fail, root is null", new Object[0]);
        return;
    L8:
        this.l = System.currentTimeMillis();
        Runnable r7 = this.n;
        if (r7 == null) goto L11;
        com.yy.base.taskexecutor.u.Y(r7);
    L11:
        this.n = null;
        this.o = false;
        U();
        return;
    L12:
        m.w("LoginBackgroundExperiment", "handleInit fail, data is not LoginBackgroundData", new Object[0]);
    }

    private final void Y() {
        this.o = true;
    }

    private final void a0() {
        MediaPlayer r0 = this.p;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.q == true) goto L10;
        if (r0 == null) goto L11;
        r0.pause();
        return;
    L11:
        return;
    }

    private final void b0() {
        MediaPlayer r0 = this.p;
        if (r0 == null) goto L5;
        r0.stop();
        r0.release();
    L5:
        this.p = null;
    }

    private final void c0() {
        if (this.r == false) goto L12;
        MediaPlayer r0 = this.p;
        boolean r1 = true;
        if (r0 != null) goto L7;
    L9:
        r1 = false;
    L10:
        if (r1 == true) goto L12;
        return;
    L7:
        if (r0.isLooping() != true) goto L9;
    L12:
        MediaPlayer r2 = this.p;
        if (r2 != null) goto L15;
        return;
    L15:
        if (this.q == true) goto L20;
        if (r2 == null) goto L21;
        r2.start();
        return;
    L21:
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        int r0 = r3.what;
        if (r0 != l.B) goto L9;
        Object r4 = r3.obj;
        if ((r4 instanceof Boolean) == false) goto L7;
        this.r = ((Boolean) r4).booleanValue();
    L7:
        c0();
        return;
    L9:
        if (r0 != l.A) goto L15;
        Object r5 = r3.obj;
        if ((r5 instanceof Boolean) == false) goto L13;
        this.r = ((Boolean) r5).booleanValue();
    L13:
        a0();
        return;
    L15:
        if (r0 != s0.m) goto L20;
        b0();
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        int r0 = r4.what;
        if (r0 != l.y) goto L6;
        com.yy.base.taskexecutor.u.X(new b(this, r4), 0);
        return null;
    L6:
        if (r0 == l.z) goto L8;
        return null;
    L8:
        return Long.valueOf(W(r4));
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.framework.core.e.q) goto L6;
        Y();
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
    }

    public void Z(@Nullable DeepLinkBundle r1) {
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(DeepLinkBundle r1) {
        Z(r1);
    }
}
