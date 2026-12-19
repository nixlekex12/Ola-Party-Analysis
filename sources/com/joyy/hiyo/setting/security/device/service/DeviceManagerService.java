package com.joyy.hiyo.setting.security.device.service;

import android.os.Build;
import com.yy.appbase.unifyconfig.config.k7;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.security.setting.AccountDevice;
import com.yy.hiyo.login.security.setting.AccountDevices;
import com.yy.hiyo.login.security.setting.Device;
import com.yy.hiyo.proto.r;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class DeviceManagerService implements com.yy.hiyo.login.security.setting.e {

    @NotNull
    private final Map<Long, AccountDevices> a;

    @NotNull
    private final b b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object[] r0 = new Object[0];
            if (com.yy.appbase.account.b.n() > 0) goto L5;
            com.yy.base.logger.m.l("AccountSecurity.DeviceManagerService", "logoutMainDevice 已退出，不执行检查token", r0);
            return;
        L5:
            com.yy.base.logger.m.w("AccountSecurity.DeviceManagerService", "logoutMainDevice 主动 刷新检查 token 是否有效", r0);
            AccountInfo r1 = com.yy.hiyo.login.account.m.q().n();
            r.o().O(r1.uuid, r1.token, true);
        }
    }

    public DeviceManagerService() {
        this.a = new LinkedHashMap();
        this.b = new b();
    }

    public static final /* synthetic */ b b(DeviceManagerService r0) {
        return r0.b;
    }

    public static final /* synthetic */ void c(DeviceManagerService r0) {
        r0.f();
    }

    public static final /* synthetic */ void d(DeviceManagerService r0) {
        r0.h();
    }

    private final void f() {
        com.yy.base.logger.m.l("AccountSecurity.DeviceManagerService", "logoutMainDevice", new Object[0]);
        long r0 = ((long) (k7.b.e() * 2)) * 1000;
        u.X(new a(), r0);
    }

    private final void h() {
        Iterator<T> r0 = e().getDeviceList().iterator();
    L3:
        Object r2 = null;
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((Device) r1).isMain() == false) goto L3;
    L9:
        Device r3 = (Device) r1;
        if (r3 == null) goto L12;
        r3.setMain(false);
    L12:
        Iterator<T> r4 = e().getDeviceList().iterator();
    L14:
        if (r4.hasNext() == false) goto L18;
        Object r5 = r4.next();
        if (Intrinsics.c(((Device) r5).getId(), DeviceManagerServiceKt.a()) == false) goto L14;
        r2 = r5;
    L18:
        Device r6 = (Device) r2;
        if (r6 != null) goto L21;
        String r7 = DeviceManagerServiceKt.a();
        StringBuilder r8 = new StringBuilder();
        String r9 = Build.MANUFACTURER;
        r8.append(r9);
        r8.append(' ');
        String r10 = Build.MODEL;
        r8.append(r10);
        r6 = new Device(r7, r8.toString(), System.currentTimeMillis() / ((long) 1000), r9 + ' ' + r10);
    L21:
        r6.setMain(true);
        e().setMainDevice(r6);
        if (e().getDeviceList().contains(r6) == true) goto L31;
        AccountDevices r11 = e();
        List<Device> r12 = kotlin.collections.r.X0(e().getDeviceList());
        r12.add(0, r6);
        r11.setDeviceList(r12);
        return;
    L31:
        return;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return e();
    }

    @Override // com.yy.hiyo.login.security.setting.e
    public void UJ() {
        this.b.g().a().a(new DeviceManagerService$requestDevices$1(this)).a(DeviceManagerService$requestDevices$2.INSTANCE);
    }

    @Override // com.yy.hiyo.login.security.setting.e
    public void cI(@NotNull final Function1<? super List<AccountDevice>, Unit> r3, @NotNull final Function1<? super Integer, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "onSuccess");
        Intrinsics.checkNotNullParameter(r4, "onError");
        this.b.h().a().a(new DeviceManagerService$requestLoginHistory$1(this, r3)).a(new DeviceManagerService$requestLoginHistory$2(r4));
    }

    @Override // com.yy.hiyo.login.security.setting.e
    public void cp(final boolean r2, @NotNull final Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.joyy.hiyo.setting.security.internal.a.a(2, new DeviceManagerService$enableTrustDevice$1(r2, this, r3));
    }

    @NotNull
    public AccountDevices e() {
        Map<Long, AccountDevices> r0 = this.a;
        Long r1 = Long.valueOf(com.yy.appbase.account.b.n());
        AccountDevices r2 = r0.get(r1);
        if (r2 != null) goto L6;
        r2 = new AccountDevices(com.yy.appbase.account.b.n());
        r0.put(r1, r2);
    L6:
        return r2;
    }

    @Override // com.yy.hiyo.login.security.setting.e
    public void hd(@NotNull final Function1<? super List<AccountDevice>, Unit> r3, @NotNull final Function1<? super Integer, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "onSuccess");
        Intrinsics.checkNotNullParameter(r4, "onError");
        this.b.j().a().a(new DeviceManagerService$requestTrustDevices$1(this, r3)).a(new DeviceManagerService$requestTrustDevices$2(r4));
    }

    @Override // com.yy.hiyo.login.security.setting.e
    public void qx(@NotNull final List<String> r2, @NotNull final Function2<? super Boolean, ? super List<String>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "device");
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.joyy.hiyo.setting.security.internal.a.a(4, new DeviceManagerService$addTrustDevice$1(r2, this, r3));
    }

    @Override // com.yy.hiyo.login.security.setting.e
    public void tw(@NotNull final String r2, @NotNull final Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "device");
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.joyy.hiyo.setting.security.internal.a.a(5, new DeviceManagerService$removeTrustDevice$1(this, r2, r3));
    }
}
