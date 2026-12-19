package com.joyy.hiyo.setting.security;

import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.appbase.account.LoginTypeData;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class LoginTyeConfigListener {

    @NotNull
    private List<Function1<JLoginTypeInfo, Unit>> a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final j c;

    public LoginTyeConfigListener() {
        this.a = new ArrayList();
        this.b = new com.yy.base.event.kvo.helper.a(this);
        this.c = k.b(LoginTyeConfigListener$data$2.INSTANCE);
    }

    private final JLoginTypeInfo a() {
        return (JLoginTypeInfo) this.c.getValue();
    }

    public final void b(@NotNull Function1<? super JLoginTypeInfo, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        List<LoginTypeData> r0 = a().totalTypeList;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L11;
        r4.invoke(a());
        return;
    L11:
        List<Function1<JLoginTypeInfo, Unit>> r2 = this.a;
        monitor-enter(r2);
        this.a.add(r4);     // Catch: Throwable -> L17
        monitor-exit(r2);
        this.b.d(a());
        m.l("AccountSecurity.LoginTyeConfigListener", "requestConfig " + a(), new Object[0]);
        return;
    L17:
        th = move-exception;
        throw th;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    @KvoMethodAnnotation(name = "totalTypeList", sourceClass = JLoginTypeInfo.class, thread = 1)
    public final void onLoginTypeChanged(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        e r6 = r5.t();
        Intrinsics.checkNotNullExpressionValue(r6, "intent.source<JLoginTypeInfo>()");
        JLoginTypeInfo r7 = (JLoginTypeInfo) r6;
        boolean r2 = false;
        m.l("AccountSecurity.LoginTyeConfigListener", "onLoginTypeChanged: " + r7, new Object[0]);
        List<LoginTypeData> r0 = r7.totalTypeList;
        if (r0 != null) goto L5;
    L6:
        r2 = true;
    L7:
        if (r2 == true) goto L19;
        List<Function1<JLoginTypeInfo, Unit>> r1 = this.a;
        monitor-enter(r1);
        List r3 = r.U0(this.a);     // Catch: Throwable -> L16
        this.a.clear();     // Catch: Throwable -> L16
        monitor-exit(r1);
        Iterator r4 = r3.iterator();
    L14:
        if (r4.hasNext() == false) goto L23;
        ((Function1) r4.next()).invoke(r7);
        goto L14
    L23:
        return;
    L16:
        th = move-exception;
        throw th;
    L19:
        return;
    L5:
        if (r0.isEmpty() == false) goto L7;
        goto L6
    }
}
