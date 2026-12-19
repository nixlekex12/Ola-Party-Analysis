package com.yy.appbase.http.netquality;

import com.yy.base.metric.StatReporter;
import com.yy.base.utils.d1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class NetworkSettingSwitch {
    private boolean currentState;

    @NotNull
    private final String settingKey;

    @NotNull
    private final NetworkSettingType type;

    public NetworkSettingSwitch(@NotNull NetworkSettingType r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "settingKey");
        this.type = r2;
        this.settingKey = r3;
        this.currentState = getSetting();
    }

    public void changeStatus() {
        boolean r0 = !this.currentState;
        this.currentState = r0;
        d1.u(this.settingKey, r0);
    }

    public final boolean getCurrentState() {
        return this.currentState;
    }

    public final boolean getSetting() {
        return d1.g(this.settingKey, true);
    }

    @NotNull
    public final NetworkSettingType getType() {
        return this.type;
    }

    protected final void stat(int r3, boolean r4) {
        com.yy.base.metric.a r0 = com.yy.base.metric.a.p.e();
        r0.w("hagoperf");
        r0.B("network_setting");
        r0.y(Integer.valueOf(r3));
        if (r4 == false) goto L5;
        int r5 = 0;
    L6:
        r0.A(Integer.valueOf(r5));
        StatReporter.i(r0);
        return;
    L5:
        r5 = 1;
        goto L6
    }
}
