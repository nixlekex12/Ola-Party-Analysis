package com.joyy.hiyo.setting.security.device.service;

import com.yy.hiyo.login.security.setting.Device;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
final class DeviceManagerService$deleteDevice$1 extends Lambda implements Function1<l, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $callback;
    final /* synthetic */ Device $device;
    final /* synthetic */ DeviceManagerService this$0;

    /* JADX WARN: Multi-variable type inference failed */
    DeviceManagerService$deleteDevice$1(DeviceManagerService r1, Function1<? super Boolean, Unit> r2, Device r3) {
        this.this$0 = r1;
        this.$callback = r2;
        this.$device = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(l r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull l r10) {
        Intrinsics.checkNotNullParameter(r10, "it");
        List<Device> r11 = this.this$0.e().getDeviceList();
        Device r0 = this.$device;
        ArrayList r1 = new ArrayList();
        Iterator<T> r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L8;
        Object r2 = r12.next();
        if ((!Intrinsics.c(((Device) r2).getId(), r0.getId())) == false) goto L4;
        r1.add(r2);
        goto L4
    L8:
        this.this$0.e().setDeviceList(r1);
        this.$callback.invoke(Boolean.TRUE);
        if (Intrinsics.c(this.$device.getId(), this.this$0.e().getMainDevice().getId()) == false) goto L17;
        this.this$0.e().setMainDevice(new Device(null, null, 0, null, 15, null));
        return;
    }
}
