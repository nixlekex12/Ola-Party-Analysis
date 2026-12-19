package com.tradplus.ads.base.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.tradplus.ads.base.util.oaid.NubiaOaid;
import com.tradplus.ads.base.util.oaid.OaidCallback;
import com.tradplus.ads.base.util.oaid.VivoOaid;
import com.tradplus.ads.common.util.LogUtil;
import com.yy.base.taskexecutor.hook.f;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class OaidUtil {
    private OaidListener mCallback;
    private Context mContext;
    private OpenDeviceIdentifierService mService;
    private ServiceConnection mServiceConnection;

    static final class IdProvider {
        private static Object e;
        private static Class<?> f;
        private static Method g;
        private static Method h;
        private static Method i;
        private static Method j;
        final String a;
        final String b;
        final String c;
        final String d;

        static {
            Class<?> r0 = Class.forName("com.android.id.impl.IdProviderImpl");     // Catch: Throwable -> L4
            f = r0;     // Catch: Throwable -> L4
            e = r0.newInstance();     // Catch: Throwable -> L4
            g = f.getMethod("getUDID", new Class[]{Context.class});     // Catch: Throwable -> L4
            h = f.getMethod("getOAID", new Class[]{Context.class});     // Catch: Throwable -> L4
            i = f.getMethod("getVAID", new Class[]{Context.class});     // Catch: Throwable -> L4
            j = f.getMethod("getAAID", new Class[]{Context.class});     // Catch: Throwable -> L4
            return;
        }

        IdProvider(Context r2) {
            this.a = a(r2, g);
            this.b = a(r2, h);
            this.c = a(r2, i);
            this.d = a(r2, j);
        }

        private static String a(Context r3, Method r4) {
            Object r0 = e;
            if (r0 == null) goto L10;
            if (r4 != null) goto L13;
            return null;
        L13:
            Object r5 = r4.invoke(r0, new Object[]{r3});     // Catch: Throwable -> L12
            if (r5 == null) goto L16;
            return (String) r5;
        L16:
            return null;
        L17:
            return null;
        L10:
            return null;
        }

        static boolean a() {
            if (f != null) goto L5;
        L8:
            return false;
        L5:
            if (e == null) goto L8;
            return true;
        }
    }

    private final class IdentifierServiceConnection implements ServiceConnection {
        final /* synthetic */ OaidUtil this$0;

        private IdentifierServiceConnection(OaidUtil r1) {
            this.this$0 = r1;
        }

        /* synthetic */ IdentifierServiceConnection(OaidUtil r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r3, IBinder r4) {
            LogUtil.ownShow("OaidAidlUtil", "onServiceConnected");
            OaidUtil.access$102(this.this$0, OpenDeviceIdentifierService.Stub.asInterface(r4));
            if (OaidUtil.access$100(this.this$0) != null) goto L25;
            return;
        L25:
        L15:
            e = e;
            LogUtil.ownShow("OaidAidlUtil", "getChannelInfo RemoteException");     // Catch: Throwable -> L8
            if (OaidUtil.access$200(this.this$0) == null) goto L20;
            OaidListener r5 = OaidUtil.access$200(this.this$0);     // Catch: Throwable -> L8
        L19:
            r5.onFail(e.getMessage());     // Catch: Throwable -> L8
        L20:
            OaidUtil.access$300(this.this$0);
            return;
        L10:
            e = e;
            LogUtil.ownShow("OaidAidlUtil", "getChannelInfo Excepition");     // Catch: Throwable -> L8
            if (OaidUtil.access$200(this.this$0) == null) goto L20;
            r5 = OaidUtil.access$200(this.this$0);     // Catch: Throwable -> L8
            goto L19
        L5:
            if (OaidUtil.access$200(this.this$0) == null) goto L20;
            OaidUtil.access$200(this.this$0).onSuccuss(OaidUtil.access$100(this.this$0).getOaid(), OaidUtil.access$100(this.this$0).isOaidTrackLimited());     // Catch: Throwable -> L8 Exception -> L10 RemoteException -> L15
        L8:
            th = move-exception;
            OaidUtil.access$300(this.this$0);
            throw th;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r2) {
            LogUtil.ownShow("OaidAidlUtil", "onServiceDisconnected");
            OaidUtil.access$102(this.this$0, null);
        }
    }

    public OaidUtil(Context r1) {
        this.mContext = r1;
    }

    static /* synthetic */ OpenDeviceIdentifierService access$100(OaidUtil r0) {
        return r0.mService;
    }

    static /* synthetic */ OpenDeviceIdentifierService access$102(OaidUtil r0, OpenDeviceIdentifierService r1) {
        r0.mService = r1;
        return r1;
    }

    static /* synthetic */ OaidListener access$200(OaidUtil r0) {
        return r0.mCallback;
    }

    static /* synthetic */ void access$300(OaidUtil r0) {
        r0.unbindService();
    }

    private boolean bindService() {
        LogUtil.ownShow("OaidAidlUtil", "bindService");
        if (this.mContext != null) goto L6;
        LogUtil.ownShow("OaidAidlUtil", "context is null");
        return false;
    L6:
        this.mServiceConnection = new IdentifierServiceConnection(this, null);
        Intent r1 = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        r1.setPackage("com.huawei.hwid");
        boolean r2 = this.mContext.bindService(r1, this.mServiceConnection, 1);
        LogUtil.ownShow("OaidAidlUtil", "bindService result: " + r2);
        return r2;
    }

    private static void getOaidByBackground(final Context r2, final String r3, final OaidCallback r4) {
        f.h(new f(new AnonymousClass1(r4, r3, r2), "\u200bcom.tradplus.ads.base.util.OaidUtil", "com.tradplus.ads.base.util.OaidUtil#getOaidByBackground"), "\u200bcom.tradplus.ads.base.util.OaidUtil").start();
    }

    public static void initOaidServerAndGetOaid(Context r14, OaidCallback r15) {
        String r1 = initSystemServerOaid(r14);     // Catch: Throwable -> L23
        if (TextUtils.isEmpty(r1) == true) goto L9;
        if (r15 == null) goto L32;
        r15.onSuccuss(r1, false);     // Catch: Throwable -> L22
        return;
    L32:
        return;
    L9:
        String r2 = Build.MANUFACTURER;     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(r2) == true) goto L25;
        String r3 = r2.toUpperCase();     // Catch: Throwable -> L22
        if (Arrays.asList(new String[]{"ASUS", "HUAWEI", "OPPO", "ONEPLUS", "ZTE", "FERRMEOS", "SSUI", "SAMSUNG", "MEIZU", "MOTOLORA", "LENOVO"}).contains(r3) == false) goto L15;
        getOaidByBackground(r14, r3, r15);     // Catch: Throwable -> L22
        goto L25
    L15:
        if ("VIVO".equals(r3) == false) goto L19;
        String r16 = new VivoOaid(r14).getOaid();     // Catch: Throwable -> L22
    L17:
        r1 = r16;
        goto L25
    L19:
        if ("NUBIA".equals(r3) == false) goto L25;
        r16 = new NubiaOaid(r14).getOaid();     // Catch: Throwable -> L22
    L25:
        if (TextUtils.isEmpty(r1) == true) goto L33;
        if (r15 == null) goto L34;
        r15.onSuccuss(r1, false);
        return;
    L34:
        return;
    L33:
        return;
    L23:
        r16 = "";
        goto L17
    }

    private static String initSystemServerOaid(Context r1) {
        return new IdProvider(r1).b;
    L4:
        return "";
    }

    private void unbindService() {
        LogUtil.ownShow("OaidAidlUtil", "unbindService");
        Context r1 = this.mContext;
        if (r1 != null) goto L6;
        LogUtil.ownShow("OaidAidlUtil", "context is null");
        return;
    L6:
        ServiceConnection r0 = this.mServiceConnection;
        if (r0 == null) goto L10;
        r1.unbindService(r0);
        this.mService = null;
        this.mContext = null;
        this.mCallback = null;
        return;
    }

    public void getOaid(OaidListener r2) {
        if (r2 != null) goto L5;
        LogUtil.ownShow("OaidAidlUtil", "callback is null");
        return;
    L5:
        this.mCallback = r2;
        bindService();
    }
}
