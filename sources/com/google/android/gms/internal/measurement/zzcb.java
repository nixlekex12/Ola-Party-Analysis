package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcb extends zzbn implements zzcc {
    public zzcb() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static zzcc asInterface(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        if ((r0 instanceof zzcc) == false) goto L10;
        return (zzcc) r0;
    L10:
        return new zzca(r2);
    }

    @Override // com.google.android.gms.internal.measurement.zzbn
    protected final boolean zza(int r11, Parcel r12, Parcel r13, int r14) throws RemoteException {
        zzcf r3 = null;
        zzcf r4 = null;
        zzcf r5 = null;
        zzci r6 = null;
        zzci r7 = null;
        zzci r8 = null;
        zzcf r9 = null;
        zzcf r10 = null;
        zzcf r15 = null;
        zzcf r16 = null;
        zzcf r17 = null;
        zzcf r18 = null;
        zzck r19 = null;
        zzcf r20 = null;
        zzcf r21 = null;
        zzcf r22 = null;
        zzcf r23 = null;
        switch(r11) {
            case 1: goto L176;
            case 2: goto L175;
            case 3: goto L166;
            case 4: goto L165;
            case 5: goto L157;
            case 6: goto L149;
            case 7: goto L148;
            case 8: goto L147;
            case 9: goto L146;
            case 10: goto L138;
            case 11: goto L137;
            case 12: goto L136;
            case 13: goto L135;
            case 14: goto L134;
            case 15: goto L133;
            case 16: goto L125;
            case 17: goto L117;
            case 18: goto L109;
            case 19: goto L101;
            case 20: goto L93;
            case 21: goto L85;
            case 22: goto L77;
            case 23: goto L76;
            case 24: goto L75;
            case 25: goto L74;
            case 26: goto L73;
            case 27: goto L72;
            case 28: goto L71;
            case 29: goto L70;
            case 30: goto L69;
            case 31: goto L61;
            case 32: goto L53;
            case 33: goto L52;
            case 34: goto L44;
            case 35: goto L36;
            case 36: goto L28;
            case 37: goto L27;
            case 38: goto L19;
            case 39: goto L18;
            case 40: goto L10;
            case 41: goto L4;
            case 42: goto L9;
            case 43: goto L8;
            case 44: goto L7;
            case 45: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        Bundle r1 = (Bundle) zzbo.zza(r12, Bundle.CREATOR);
        long r2 = r12.readLong();
        zzbo.zzc(r12);
        setConsentThirdParty(r1, r2);
    L177:
        r13.writeNoException();
        return true;
    L7:
        Bundle r24 = (Bundle) zzbo.zza(r12, Bundle.CREATOR);
        long r25 = r12.readLong();
        zzbo.zzc(r12);
        setConsent(r24, r25);
        goto L177
    L8:
        long r26 = r12.readLong();
        zzbo.zzc(r12);
        clearMeasurementEnabled(r26);
        goto L177
    L9:
        Bundle r27 = (Bundle) zzbo.zza(r12, Bundle.CREATOR);
        zzbo.zzc(r12);
        setDefaultEventParameters(r27);
        goto L177
    L10:
        IBinder r28 = r12.readStrongBinder();
        if (r28 == null) goto L17;
        IInterface r29 = r28.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r29 instanceof zzcf) == false) goto L16;
        r4 = (zzcf) r29;
        goto L17
    L16:
        r4 = new zzcd(r28);
    L17:
        zzbo.zzc(r12);
        isDataCollectionEnabled(r4);
        goto L177
    L18:
        boolean r30 = zzbo.zzg(r12);
        zzbo.zzc(r12);
        setDataCollectionEnabled(r30);
        goto L177
    L19:
        IBinder r31 = r12.readStrongBinder();
        if (r31 == null) goto L26;
        IInterface r32 = r31.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r32 instanceof zzcf) == false) goto L25;
        r5 = (zzcf) r32;
        goto L26
    L25:
        r5 = new zzcd(r31);
    L26:
        int r33 = r12.readInt();
        zzbo.zzc(r12);
        getTestFlag(r5, r33);
        goto L177
    L27:
        HashMap r34 = zzbo.zzb(r12);
        zzbo.zzc(r12);
        initForTests(r34);
        goto L177
    L28:
        IBinder r35 = r12.readStrongBinder();
        if (r35 == null) goto L35;
        IInterface r36 = r35.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
        if ((r36 instanceof zzci) == false) goto L34;
        r6 = (zzci) r36;
        goto L35
    L34:
        r6 = new zzcg(r35);
    L35:
        zzbo.zzc(r12);
        unregisterOnMeasurementEventListener(r6);
        goto L177
    L36:
        IBinder r37 = r12.readStrongBinder();
        if (r37 == null) goto L43;
        IInterface r38 = r37.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
        if ((r38 instanceof zzci) == false) goto L42;
        r7 = (zzci) r38;
        goto L43
    L42:
        r7 = new zzcg(r37);
    L43:
        zzbo.zzc(r12);
        registerOnMeasurementEventListener(r7);
        goto L177
    L44:
        IBinder r39 = r12.readStrongBinder();
        if (r39 == null) goto L51;
        IInterface r40 = r39.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
        if ((r40 instanceof zzci) == false) goto L50;
        r8 = (zzci) r40;
        goto L51
    L50:
        r8 = new zzcg(r39);
    L51:
        zzbo.zzc(r12);
        setEventInterceptor(r8);
        goto L177
    L52:
        int r41 = r12.readInt();
        String r42 = r12.readString();
        IObjectWrapper r43 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        IObjectWrapper r44 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        IObjectWrapper r45 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        zzbo.zzc(r12);
        logHealthData(r41, r42, r43, r44, r45);
        goto L177
    L53:
        Bundle r46 = (Bundle) zzbo.zza(r12, Bundle.CREATOR);
        IBinder r47 = r12.readStrongBinder();
        if (r47 == null) goto L60;
        IInterface r48 = r47.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r48 instanceof zzcf) == false) goto L59;
        r9 = (zzcf) r48;
        goto L60
    L59:
        r9 = new zzcd(r47);
    L60:
        long r49 = r12.readLong();
        zzbo.zzc(r12);
        performAction(r46, r9, r49);
        goto L177
    L61:
        IObjectWrapper r50 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        IBinder r51 = r12.readStrongBinder();
        if (r51 == null) goto L68;
        IInterface r52 = r51.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r52 instanceof zzcf) == false) goto L67;
        r10 = (zzcf) r52;
        goto L68
    L67:
        r10 = new zzcd(r51);
    L68:
        long r53 = r12.readLong();
        zzbo.zzc(r12);
        onActivitySaveInstanceState(r50, r10, r53);
        goto L177
    L69:
        IObjectWrapper r54 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        long r55 = r12.readLong();
        zzbo.zzc(r12);
        onActivityResumed(r54, r55);
        goto L177
    L70:
        IObjectWrapper r56 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        long r57 = r12.readLong();
        zzbo.zzc(r12);
        onActivityPaused(r56, r57);
        goto L177
    L71:
        IObjectWrapper r58 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        long r59 = r12.readLong();
        zzbo.zzc(r12);
        onActivityDestroyed(r58, r59);
        goto L177
    L72:
        IObjectWrapper r60 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        Bundle r61 = (Bundle) zzbo.zza(r12, Bundle.CREATOR);
        long r62 = r12.readLong();
        zzbo.zzc(r12);
        onActivityCreated(r60, r61, r62);
        goto L177
    L73:
        IObjectWrapper r63 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        long r64 = r12.readLong();
        zzbo.zzc(r12);
        onActivityStopped(r63, r64);
        goto L177
    L74:
        IObjectWrapper r65 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        long r66 = r12.readLong();
        zzbo.zzc(r12);
        onActivityStarted(r65, r66);
        goto L177
    L75:
        String r67 = r12.readString();
        long r68 = r12.readLong();
        zzbo.zzc(r12);
        endAdUnitExposure(r67, r68);
        goto L177
    L76:
        String r69 = r12.readString();
        long r70 = r12.readLong();
        zzbo.zzc(r12);
        beginAdUnitExposure(r69, r70);
        goto L177
    L77:
        IBinder r71 = r12.readStrongBinder();
        if (r71 == null) goto L84;
        IInterface r72 = r71.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r72 instanceof zzcf) == false) goto L83;
        r15 = (zzcf) r72;
        goto L84
    L83:
        r15 = new zzcd(r71);
    L84:
        zzbo.zzc(r12);
        generateEventId(r15);
        goto L177
    L85:
        IBinder r73 = r12.readStrongBinder();
        if (r73 == null) goto L92;
        IInterface r74 = r73.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r74 instanceof zzcf) == false) goto L91;
        r16 = (zzcf) r74;
        goto L92
    L91:
        r16 = new zzcd(r73);
    L92:
        zzbo.zzc(r12);
        getGmpAppId(r16);
        goto L177
    L93:
        IBinder r75 = r12.readStrongBinder();
        if (r75 == null) goto L100;
        IInterface r76 = r75.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r76 instanceof zzcf) == false) goto L99;
        r17 = (zzcf) r76;
        goto L100
    L99:
        r17 = new zzcd(r75);
    L100:
        zzbo.zzc(r12);
        getAppInstanceId(r17);
        goto L177
    L101:
        IBinder r77 = r12.readStrongBinder();
        if (r77 == null) goto L108;
        IInterface r78 = r77.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r78 instanceof zzcf) == false) goto L107;
        r18 = (zzcf) r78;
        goto L108
    L107:
        r18 = new zzcd(r77);
    L108:
        zzbo.zzc(r12);
        getCachedAppInstanceId(r18);
        goto L177
    L109:
        IBinder r79 = r12.readStrongBinder();
        if (r79 == null) goto L116;
        IInterface r80 = r79.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
        if ((r80 instanceof zzck) == false) goto L115;
        r19 = (zzck) r80;
        goto L116
    L115:
        r19 = new zzcj(r79);
    L116:
        zzbo.zzc(r12);
        setInstanceIdProvider(r19);
        goto L177
    L117:
        IBinder r81 = r12.readStrongBinder();
        if (r81 == null) goto L124;
        IInterface r82 = r81.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r82 instanceof zzcf) == false) goto L123;
        r20 = (zzcf) r82;
        goto L124
    L123:
        r20 = new zzcd(r81);
    L124:
        zzbo.zzc(r12);
        getCurrentScreenClass(r20);
        goto L177
    L125:
        IBinder r83 = r12.readStrongBinder();
        if (r83 == null) goto L132;
        IInterface r84 = r83.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r84 instanceof zzcf) == false) goto L131;
        r21 = (zzcf) r84;
        goto L132
    L131:
        r21 = new zzcd(r83);
    L132:
        zzbo.zzc(r12);
        getCurrentScreenName(r21);
        goto L177
    L133:
        IObjectWrapper r85 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        String r86 = r12.readString();
        String r87 = r12.readString();
        long r88 = r12.readLong();
        zzbo.zzc(r12);
        setCurrentScreen(r85, r86, r87, r88);
        goto L177
    L134:
        long r89 = r12.readLong();
        zzbo.zzc(r12);
        setSessionTimeoutDuration(r89);
        goto L177
    L135:
        long r90 = r12.readLong();
        zzbo.zzc(r12);
        setMinimumSessionDuration(r90);
        goto L177
    L136:
        long r91 = r12.readLong();
        zzbo.zzc(r12);
        resetAnalyticsData(r91);
        goto L177
    L137:
        boolean r92 = zzbo.zzg(r12);
        long r93 = r12.readLong();
        zzbo.zzc(r12);
        setMeasurementEnabled(r92, r93);
        goto L177
    L138:
        String r94 = r12.readString();
        String r95 = r12.readString();
        IBinder r96 = r12.readStrongBinder();
        if (r96 == null) goto L145;
        IInterface r97 = r96.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r97 instanceof zzcf) == false) goto L144;
        r22 = (zzcf) r97;
        goto L145
    L144:
        r22 = new zzcd(r96);
    L145:
        zzbo.zzc(r12);
        getConditionalUserProperties(r94, r95, r22);
        goto L177
    L146:
        String r98 = r12.readString();
        String r99 = r12.readString();
        Bundle r100 = (Bundle) zzbo.zza(r12, Bundle.CREATOR);
        zzbo.zzc(r12);
        clearConditionalUserProperty(r98, r99, r100);
        goto L177
    L147:
        Bundle r101 = (Bundle) zzbo.zza(r12, Bundle.CREATOR);
        long r102 = r12.readLong();
        zzbo.zzc(r12);
        setConditionalUserProperty(r101, r102);
        goto L177
    L148:
        String r103 = r12.readString();
        long r104 = r12.readLong();
        zzbo.zzc(r12);
        setUserId(r103, r104);
        goto L177
    L149:
        String r105 = r12.readString();
        IBinder r106 = r12.readStrongBinder();
        if (r106 == null) goto L156;
        IInterface r107 = r106.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r107 instanceof zzcf) == false) goto L155;
        r23 = (zzcf) r107;
        goto L156
    L155:
        r23 = new zzcd(r106);
    L156:
        zzbo.zzc(r12);
        getMaxUserProperties(r105, r23);
        goto L177
    L157:
        String r108 = r12.readString();
        String r109 = r12.readString();
        boolean r110 = zzbo.zzg(r12);
        IBinder r111 = r12.readStrongBinder();
        if (r111 == null) goto L164;
        IInterface r112 = r111.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r112 instanceof zzcf) == false) goto L163;
        r3 = (zzcf) r112;
        goto L164
    L163:
        r3 = new zzcd(r111);
    L164:
        zzbo.zzc(r12);
        getUserProperties(r108, r109, r110, r3);
        goto L177
    L165:
        String r113 = r12.readString();
        String r114 = r12.readString();
        IObjectWrapper r115 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        boolean r116 = zzbo.zzg(r12);
        long r117 = r12.readLong();
        zzbo.zzc(r12);
        setUserProperty(r113, r114, r115, r116, r117);
        goto L177
    L166:
        String r118 = r12.readString();
        String r119 = r12.readString();
        Bundle r120 = (Bundle) zzbo.zza(r12, Bundle.CREATOR);
        IBinder r121 = r12.readStrongBinder();
        if (r121 != null) goto L169;
        zzcf r122 = null;
    L174:
        long r123 = r12.readLong();
        zzbo.zzc(r12);
        logEventAndBundle(r118, r119, r120, r122, r123);
        goto L177
    L169:
        IInterface r124 = r121.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        if ((r124 instanceof zzcf) == false) goto L172;
        zzcf r125 = (zzcf) r124;
    L173:
        r122 = r125;
        goto L174
    L172:
        r125 = new zzcd(r121);
        goto L173
    L175:
        String r126 = r12.readString();
        String r127 = r12.readString();
        Bundle r128 = (Bundle) zzbo.zza(r12, Bundle.CREATOR);
        boolean r129 = zzbo.zzg(r12);
        boolean r130 = zzbo.zzg(r12);
        long r131 = r12.readLong();
        zzbo.zzc(r12);
        logEvent(r126, r127, r128, r129, r130, r131);
        goto L177
    L176:
        IObjectWrapper r132 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        zzcl r133 = (zzcl) zzbo.zza(r12, zzcl.CREATOR);
        long r134 = r12.readLong();
        zzbo.zzc(r12);
        initialize(r132, r133, r134);
        goto L177
    }
}
