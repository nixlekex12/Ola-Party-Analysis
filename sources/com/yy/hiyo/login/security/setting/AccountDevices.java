package com.yy.hiyo.login.security.setting;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class AccountDevices extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "deviceList")
    @NotNull
    private List<Device> deviceList;

    @KvoFieldAnnotation(name = "isEnableTrustDevice")
    private boolean isEnableTrustDevice;

    @KvoFieldAnnotation(name = "loginHistory")
    @NotNull
    private List<AccountDevice> loginHistory;

    @KvoFieldAnnotation(name = "mainDevice")
    @NotNull
    private Device mainDevice;

    @KvoFieldAnnotation(name = "trustDeviceList")
    @NotNull
    private List<AccountDevice> trustDevices;
    private final long uid;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public AccountDevices(long r9) {
        this.uid = r9;
        this.trustDevices = r.m();
        this.loginHistory = r.m();
        this.deviceList = r.m();
        this.mainDevice = new Device(null, null, 0, null, 15, null);
    }

    @NotNull
    public final List<Device> getDeviceList() {
        return this.deviceList;
    }

    @NotNull
    public final List<AccountDevice> getLoginHistory() {
        return this.loginHistory;
    }

    @NotNull
    public final Device getMainDevice() {
        return this.mainDevice;
    }

    @NotNull
    public final List<AccountDevice> getTrustDevices() {
        return this.trustDevices;
    }

    public final boolean isEnableTrustDevice() {
        return this.isEnableTrustDevice;
    }

    public final void setDeviceList(@NotNull List<Device> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("deviceList", r2);
    }

    public final void setEnableTrustDevice(boolean r2) {
        setValue("isEnableTrustDevice", Boolean.valueOf(r2));
    }

    public final void setLoginHistory(@NotNull List<AccountDevice> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("loginHistory", r2);
    }

    public final void setMainDevice(@NotNull Device r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("mainDevice", r2);
    }

    public final void setTrustDevices(@NotNull List<AccountDevice> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("trustDeviceList", r2);
    }
}
