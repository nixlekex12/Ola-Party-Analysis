package com.joyy.hiyo.setting.security.ui;

import android.os.Message;
import com.yy.appbase.extensions.CommonExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class y {
    private boolean a;

    @Nullable
    private final com.yy.socialplatformbase.data.e b;

    public static final class a implements com.yy.socialplatformbase.callback.n {
        final /* synthetic */ y a;
        final /* synthetic */ Function1<String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(y r1, Function1<? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.socialplatformbase.callback.n
        public void a(@Nullable String r4) {
            com.yy.base.logger.m.l("AccountSecurity.SmsCodeReceiver", "onSmsObtained " + r4 + ", isPause: " + y.a(this.a), new Object[0]);
            if (y.a(this.a) == false) goto L5;
            return;
        L5:
            if (CommonExtensionsKt.k(r4) == false) goto L12;
            Function1<String, Unit> r0 = this.b;
            if (r4 != null) goto L9;
            r4 = "";
        L9:
            r0.invoke(r4);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.n
        public void onStartSuccess() {
            com.yy.base.logger.m.l("AccountSecurity.SmsCodeReceiver", "onStartSuccess", new Object[0]);
        }
    }

    public y() {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(6);
        Message r1 = Message.obtain();
        r1.what = com.yy.socialplatformbase.b.e;
        Object r2 = r0.k(r1);
        if ((r2 instanceof com.yy.socialplatformbase.data.e) == false) goto L5;
        com.yy.socialplatformbase.data.e r3 = (com.yy.socialplatformbase.data.e) r2;
    L6:
        this.b = r3;
        return;
    L5:
        r3 = null;
        goto L6
    }

    public static final /* synthetic */ boolean a(y r0) {
        return r0.a;
    }

    public final void b() {
        com.yy.base.logger.m.l("AccountSecurity.SmsCodeReceiver", "pause", new Object[0]);
        this.a = true;
    }

    public final void c() {
        com.yy.base.logger.m.l("AccountSecurity.SmsCodeReceiver", "resume", new Object[0]);
        this.a = false;
    }

    public final void d(@NotNull Function1<? super String, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "onReceive");
        com.yy.base.logger.m.l("AccountSecurity.SmsCodeReceiver", "start", new Object[0]);
        com.yy.socialplatformbase.data.e r0 = this.b;
        if (r0 == null) goto L6;
        r0.a(new a(this, r4));
        return;
    }

    public final void e() {
        com.yy.base.logger.m.l("AccountSecurity.SmsCodeReceiver", "stop", new Object[0]);
        com.yy.socialplatformbase.data.e r0 = this.b;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }
}
