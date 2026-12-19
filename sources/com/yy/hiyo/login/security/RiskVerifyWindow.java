package com.yy.hiyo.login.security;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.live.party.R;
import com.platform.riskcontrol.sdk.core.k;
import com.yy.appbase.service.EmptyWindow;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.hiyo.login.databinding.u;
import com.yy.hiyo.login.v0;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class RiskVerifyWindow extends EmptyWindow implements com.yy.hiyo.login.security.route.b {

    @NotNull
    private final Function1<String, Unit> b;

    @NotNull
    private final Function2<String, Integer, Unit> c;

    @NotNull
    private final u d;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ RiskVerifyWindow b;
        final /* synthetic */ k c;

        public a(int r1, RiskVerifyWindow r2, k r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a != 0) goto L5;
            EmptyWindow.Ac(this.b, false, 1, null);
            RiskVerifyWindow.Ic(this.b).invoke(this.c.a());
            return;
        L5:
            EmptyWindow.Ac(this.b, false, 1, null);
            RiskVerifyWindow.Fc(this.b).invoke(this.c.b(), Integer.valueOf(this.a));
        }
    }

    public static final class b implements com.platform.riskcontrol.sdk.core.b {
        b() {
        }

        @Override // com.platform.riskcontrol.sdk.core.b
        public void a(@NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r5, "event");
            Intrinsics.checkNotNullParameter(r6, "payload");
            m.l("RiskVerifyWindow", "reportEvent " + r5 + ", " + r6, new Object[0]);
            int r1 = r5.hashCode();
            if (r1 == (-1921566653)) goto L18;
            if (r1 == (-1883726005)) goto L13;
            if (r1 == 1973611914) goto L10;
            return;
        L10:
            if (r5.equals("challenge_reflash_click") == false) goto L34;
            String r7 = "login_challenge_reflash_click";
        L16:
            v0.m(r7, null, 2, null);
            return;
        L34:
            return;
        L13:
            if (r5.equals("challenge_question_click") == false) goto L39;
            r7 = "login_challenge_question_click";
            goto L16
        L39:
            return;
        L18:
            if (r5.equals("challenge_service_result") == false) goto L40;
            JSONObject r8 = new JSONObject(r6);     // Catch: Exception -> L29
            if (Intrinsics.c(r8.get("challenge_result"), Boolean.TRUE) == false) goto L26;
            Map r9 = j0.e(o.a("challenge_result", "1"));     // Catch: Exception -> L29
        L24:
            v0.l("login_challenge_service_result", r9);     // Catch: Exception -> L29
            return;
        L26:
            if (Intrinsics.c(r8.get("challenge_result"), Boolean.FALSE) == false) goto L37;
            r9 = j0.e(o.a("challenge_result", "2"));     // Catch: Exception -> L29
            goto L24
        L37:
            return;
        L29:
            e = move-exception;
            m.e("RiskVerifyWindow", e);
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RiskVerifyWindow(@NotNull String r10, @NotNull Function1<? super String, Unit> r11, @NotNull Function2<? super String, ? super Integer, Unit> r12) {
        Intrinsics.checkNotNullParameter(r10, "verifyJson");
        Intrinsics.checkNotNullParameter(r11, "onSuccess");
        Intrinsics.checkNotNullParameter(r12, "onFail");
        super("RiskVerify", null, null, null, 14, null);
        this.b = r11;
        this.c = r12;
        ViewGroup r13 = getBaseLayer();
        Context r14 = getContext();
        Intrinsics.checkNotNullExpressionValue(r14, "context");
        LayoutInflater r3 = LayoutInflater.from(r14);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r13 == null) goto L6;
        boolean r4 = true;
    L7:
        u r15 = u.c(r3, r13, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r15, "bindingInflate(baseLayer…skVerifyBinding::inflate)");
        this.d = r15;
        r15.c.setLeftTitle(x0.l(R.string.app_risk_verify, new Object[]{x0.k(R.string.hago_app_name)}));
        final Ref$BooleanRef r16 = new Ref$BooleanRef();
        r15.b.f(r10, new com.yy.hiyo.login.security.a(r16, this));
        Jc();
        v0.m("login_challenge_service_show", null, 2, null);
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        c.b.a(r14, e);
        LayoutInflater r17 = LayoutInflater.from(r14);
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");
        if (r13 == null) goto L13;
        boolean r0 = true;
    L14:
        r15 = u.c(r17, r13, r0);
        goto L15
    L13:
        r0 = false;
        goto L14
    }

    public static /* synthetic */ void Cc(Ref$BooleanRef r0, RiskVerifyWindow r1, k r2, int r3) {
        Ec(r0, r1, r2, r3);
    }

    private static final void Ec(Ref$BooleanRef r2, RiskVerifyWindow r3, k r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "$isFinished");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "result");
        if (r2.element == false) goto L5;
        return;
    L5:
        r2.element = true;
        m.l("RiskVerifyWindow", "token " + r4 + ", code " + r5, new Object[0]);
        com.yy.base.taskexecutor.u.X(new a(r5, r3, r4), 0);
    }

    public static final /* synthetic */ Function2 Fc(RiskVerifyWindow r0) {
        return r0.c;
    }

    public static final /* synthetic */ Function1 Ic(RiskVerifyWindow r0) {
        return r0.b;
    }

    private final void Jc() {
        this.d.b.setReportEvent(new b());
    }

    @Override // com.yy.appbase.service.EmptyWindow
    public boolean wc() {
        this.c.invoke("", -1);
        return super.wc();
    }
}
