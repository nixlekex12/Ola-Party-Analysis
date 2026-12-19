package com.yy.yylite.commonbase.crash;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yy.base.g;
import com.yy.base.taskexecutor.j;
import com.yy.yylite.commonbase.hiido.l;
import com.yy.yylite.crash.CrashSdkHelper;
import com.yy.yylite.crash.b;
import com.yy.yylite.crash.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final enum CrashSdk extends Enum<CrashSdk> {
    private static final /* synthetic */ CrashSdk[] $VALUES = null;
    public static final CrashSdk INSTANCE = null;

    class a implements CrashSdkHelper.f {
        final /* synthetic */ com.yy.yylite.commonbase.crash.a a;
        final /* synthetic */ CrashSdk b;

        a(CrashSdk r1, com.yy.yylite.commonbase.crash.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.yylite.crash.CrashSdkHelper.f
        public void a(String r2, boolean r3, String r4) {
            com.yy.yylite.commonbase.crash.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3, r4);
            return;
        }

        @Override // com.yy.yylite.crash.CrashSdkHelper.f
        public void b(String r2) {
            com.yy.yylite.commonbase.crash.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }
    }

    static {
        CrashSdk r0 = new CrashSdk("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new CrashSdk[]{r0};
    }

    private CrashSdk(String r1, int r2) {
        super(r1, r2);
    }

    private void initCrashSdk(boolean r10, long r11, String r13, int r14, @Nullable j r15) {
        CrashSdkHelper.INSTANCE.initCrashSdk(g.b, "HagoParty-android", r11, r10, r13, r14, r15);
    }

    public static CrashSdk valueOf(String r1) {
        return (CrashSdk) Enum.valueOf(CrashSdk.class, r1);
    }

    public static CrashSdk[] values() {
        return (CrashSdk[]) $VALUES.clone();
    }

    public void addExtend(String r2, String r3) {
        CrashSdkHelper.INSTANCE.addExtend(r2, r3);
    }

    public void crashHandlerProcessInit(@Nullable Context r1, @Nullable String r2, @Nullable String r3) {
        b.b(r1, r2, r3);
    }

    @NotNull
    public String getExtend(String r2, String r3) {
        return CrashSdkHelper.INSTANCE.getExtend(r2, r3);
    }

    @NotNull
    public String getNyyData(@Nullable String r1, @Nullable String r2, @Nullable String r3, int r4) {
        return h.h(r1, r2, r3, r4);
    }

    public void init(boolean r1, long r2, String r4, int r5, @Nullable j r6) {
        initCrashSdk(r1, r2, r4, r5, r6);
    }

    public void onKickOff() {
        CrashSdkHelper.INSTANCE.setUid(0, l.a());
    }

    public void onLogin(long r3) {
        CrashSdkHelper.INSTANCE.setUid(r3, l.a());
    }

    public void onLogout() {
        CrashSdkHelper.INSTANCE.setUid(0, l.a());
    }

    public void onUpdateAccount(long r3) {
        CrashSdkHelper.INSTANCE.setUid(r3, l.a());
    }

    public void reportCustomer(@NonNull String r2, int r3, boolean r4) {
        CrashSdkHelper.INSTANCE.reportCustomerLog(r4, r2, r3);
    }

    public void setAnrUrl(@NotNull String r1) {
        CrashSdkHelper.ANR_URL = r1;
    }

    public void setCrashCallBack(com.yy.yylite.commonbase.crash.a r3) {
        CrashSdkHelper.INSTANCE.setCrashCallBack(new a(this, r3));
    }

    public void setCrashUrl(@NotNull String r1) {
        CrashSdkHelper.CRASH_URL = r1;
    }

    public void setDauUrl(@NotNull String r1) {
    }

    public void setFeedbackUrl(@NotNull String r1) {
        CrashSdkHelper.FEEDBACK_URL = r1;
    }

    public void testJavaCrash() {
        CrashSdkHelper.INSTANCE.testJavaCrash();
    }

    public void testNativeCrash() {
        CrashSdkHelper.INSTANCE.testNativeCrash();
    }

    public void updateAnrCheckTimeThreshold(int r2) {
        CrashSdkHelper.INSTANCE.updateAnrCheckTimeThreshold(r2);
    }
}
