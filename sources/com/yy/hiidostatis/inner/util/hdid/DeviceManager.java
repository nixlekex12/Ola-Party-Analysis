package com.yy.hiidostatis.inner.util.hdid;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ExceptionCode;
import java.io.File;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final enum DeviceManager extends Enum<DeviceManager> {
    private static final /* synthetic */ DeviceManager[] $VALUES = null;
    private static final Object LOCK = null;
    public static final DeviceManager instance = null;
    private d mDi;

    static {
        DeviceManager r0 = new DeviceManager("instance", 0);
        instance = r0;
        $VALUES = new DeviceManager[]{r0};
        LOCK = DeviceManager.class;
    }

    private DeviceManager(String r1, int r2) {
        super(r1, r2);
    }

    private d createNewDevice(Context r7) {
        String r1 = "";
        d r2 = new d();
        r2.b = com.yy.hiidostatis.inner.util.a.l(r7);
        String r3 = com.yy.hiidostatis.inner.util.a.p();
        r2.e = com.yy.hiidostatis.inner.util.a.b(r7);
        r2.g = System.currentTimeMillis();
        boolean r8 = isValidArid(r2.e);     // Catch: Throwable -> L21
        boolean r4 = isValidMac(r3);     // Catch: Throwable -> L21
        if (r8 == true) goto L9;
        if (r4 == true) goto L9;
        r2.d = "0";     // Catch: Throwable -> L21
        r2.a = getUniqueId();     // Catch: Throwable -> L21
        return r2;
    L9:
        StringBuilder r5 = new StringBuilder();     // Catch: Throwable -> L21
        if (r4 == false) goto L12;
        int r6 = 2;
    L13:
        r5.append((r8 ? 1 : 0) | r6);     // Catch: Throwable -> L21
        r5.append("");     // Catch: Throwable -> L21
        r2.d = r5.toString();     // Catch: Throwable -> L21
        String r9 = r2.e;     // Catch: Throwable -> L21
        if (r9 != null) goto L16;
        r9 = "";
    L16:
        if (r3 == null) goto L19;
        r1 = r3;
    L19:
        r2.a = com.yy.hiidostatis.inner.util.cipher.c.h(r9 + "_" + r1);     // Catch: Throwable -> L21
        return r2;
    L12:
        r6 = 0;
    L21:
        r2.d = "0";
        r2.a = getUniqueId();
        return r2;
    }

    private String d2s(d r4) {
        return String.format("%s,%s,%s,%s", new Object[]{r4.a, "-", "-", key(r4.a + "--")});
    }

    private d getInner(Context r3) {
        String r4 = com.yy.hiidostatis.inner.util.d.a(getInnerPath(r3));     // Catch: Throwable -> L6
        if (r4 == null) goto L12;
        return s2d(com.yy.hiidostatis.inner.util.cipher.c.d(r4, "!qazxsw@#edcvfr$"));
    L12:
        return null;
    L6:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "getInner exception = %s", new Object[]{th});
        return null;
    }

    private String getInnerPath(Context r3) {
        StringBuffer r0 = new StringBuffer();
        r0.append(r3.getFilesDir().getAbsolutePath());     // Catch: Throwable -> L6
        r0.append(File.separator);
        r0.append("hdid.bck");
        String r4 = r0.toString();
        r0.setLength(0);
        return r4;
    L6:
        return "";
    }

    private String getUniqueId() {
        return com.yy.hiidostatis.inner.util.cipher.c.h(UUID.randomUUID().toString() + System.currentTimeMillis() + System.nanoTime() + new Random().nextInt(ExceptionCode.CRASH_EXCEPTION));
    L5:
        return UUID.randomUUID().toString().replace("-", "");
    }

    private d initDevice(Context r3) {
        d r0 = getInner(r3);
        if (r0 == null) goto L6;
        r0.h = 1;
        return r0;
    L6:
        d r1 = createNewDevice(r3);
        r1.h = 0;
        saveInner(r3, r1);
        com.yy.hiidostatis.inner.util.log.c.b(this, "others,createNewDevice,saveInner", new Object[0]);
        return r1;
    }

    private boolean isValidArid(String r1) {
        return !TextUtils.isEmpty(r1);
    }

    private boolean isValidMac(String r1) {
        return com.yy.hiidostatis.inner.util.a.S(r1);
    }

    private String key(String r2) {
        return com.yy.hiidostatis.inner.util.cipher.c.h(r2 + "!qazxsw@#edcvfr$");
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
        return "";
    }

    private d s2d(String r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        String[] r1 = r7.split(",", -1);
        if (r1.length >= 4) goto L8;
        return null;
    L8:
        if (key(r1[0] + r1[1] + r1[2]).equals(r1[3]) == false) goto L10;
        d r8 = new d();
        r8.a = r1[0];
        r8.b = null;
        r8.c = null;
        return r8;
    L10:
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "verify fail. %s", new Object[]{r7 + ""});
        return null;
    }

    private void saveInner(Context r2, d r3) {
        com.yy.hiidostatis.inner.util.d.b(getInnerPath(r2), com.yy.hiidostatis.inner.util.cipher.c.f(d2s(r3), "!qazxsw@#edcvfr$"));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "saveInner exception = %s", new Object[]{th});
    }

    public static DeviceManager valueOf(String r1) {
        return (DeviceManager) Enum.valueOf(DeviceManager.class, r1);
    }

    public static DeviceManager[] values() {
        return (DeviceManager[]) $VALUES.clone();
    }

    public d getDevice(Context r3) {
        d r0 = this.mDi;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Object r1 = LOCK;
        monitor-enter(r1);
        d r2 = this.mDi;     // Catch: Throwable -> L14
        if (r2 == null) goto L11;
        monitor-exit(r1);     // Catch: Throwable -> L14
        return r2;
    L11:
        d r4 = initDevice(r3);     // Catch: Throwable -> L14
        this.mDi = r4;     // Catch: Throwable -> L14
        monitor-exit(r1);     // Catch: Throwable -> L14
        return r4;
    L14:
        th = move-exception;
        throw th;
    }

    void syncAll(Context r2, d r3) {
        if (getInner(r2) != null) goto L6;
        saveInner(r2, r3);
        com.yy.hiidostatis.inner.util.log.c.b(this, "syncAll", new Object[0]);
        return;
    }
}
