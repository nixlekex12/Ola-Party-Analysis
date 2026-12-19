package com.yy.hiyo.login.phone.views;

import android.os.CountDownTimer;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c {

    @SourceDebugExtension
    public static final class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ PhoneCodeItem b;

        public a(View r1, PhoneCodeItem r2) {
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
            c.f(this.b);
        }
    }

    public static final class b extends CountDownTimer {
        final /* synthetic */ PhoneCodeItem a;

        b(long r3, PhoneCodeItem r5) {
            this.a = r5;
            super(r3, 1000);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            PhoneCodeItem r0 = this.a;
            String r1 = x0.k(R.string.str_button_get_code);
            Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.str_button_get_code)");
            r0.setButtonContent(r1);
            this.a.setCodeBtnEnable(true);
            c.f(this.a);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r4) {
            String r5 = x0.l(R.string.login_resend, new Object[]{Long.valueOf(r4 / ((long) 1000))});
            PhoneCodeItem r6 = this.a;
            Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.Notification.CONTENT);
            r6.setButtonContent(r5);
        }
    }

    public static /* synthetic */ void a(PhoneCodeItem r0) {
        e(r0);
    }

    public static final boolean b(@NotNull PhoneCodeItem r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r1.getTag(R.id.login_code_tick) instanceof CountDownTimer;
    }

    public static final void c(@NotNull final PhoneCodeItem r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setCodeBtnEnable(false);
        b r0 = new b(r2, r1);
        r0.start();
        r1.setTag(R.id.login_code_tick, r0);
        r1.post(new com.yy.hiyo.login.phone.views.b(r1));
    }

    public static /* synthetic */ void d(PhoneCodeItem r0, long r1, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = 60000;
    L5:
        c(r0, r1);
    }

    private static final void e(PhoneCodeItem r1) {
        Intrinsics.checkNotNullParameter(r1, "$this_startTick");
        if (ViewCompat.a0(r1) == true) goto L5;
        f(r1);
        return;
    L5:
        r1.addOnAttachStateChangeListener(new a(r1, r1));
    }

    public static final void f(@NotNull PhoneCodeItem r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Object r1 = r4.getTag(R.id.login_code_tick);
        if ((r1 instanceof CountDownTimer) == false) goto L5;
        CountDownTimer r2 = (CountDownTimer) r1;
    L6:
        if (r2 == null) goto L8;
        r2.cancel();
    L8:
        r4.setTag(R.id.login_code_tick, null);
        return;
    L5:
        r2 = null;
        goto L6
    }
}
