package com.google.android.gms.fido.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final enum Transport extends Enum<Transport> implements ReflectedParcelable {

    @NonNull
    public static final Transport BLUETOOTH_CLASSIC = null;

    @NonNull
    public static final Transport BLUETOOTH_LOW_ENERGY = null;

    @NonNull
    public static final Parcelable.Creator<Transport> CREATOR = null;

    @NonNull
    public static final Transport HYBRID = null;

    @NonNull
    public static final Transport INTERNAL = null;

    @NonNull
    public static final Transport NFC = null;

    @NonNull
    public static final Transport USB = null;
    private static final /* synthetic */ Transport[] zza = null;
    private final String zzb;

    public static class UnsupportedTransportException extends Exception {
        public UnsupportedTransportException(@NonNull String r1) {
            super(r1);
        }
    }

    static {
        Transport r0 = new Transport("BLUETOOTH_CLASSIC", 0, "bt");
        BLUETOOTH_CLASSIC = r0;
        Transport r1 = new Transport("BLUETOOTH_LOW_ENERGY", 1, "ble");
        BLUETOOTH_LOW_ENERGY = r1;
        Transport r3 = new Transport("NFC", 2, "nfc");
        NFC = r3;
        Transport r5 = new Transport("USB", 3, "usb");
        USB = r5;
        Transport r7 = new Transport("INTERNAL", 4, "internal");
        INTERNAL = r7;
        Transport r9 = new Transport("HYBRID", 5, "cable");
        HYBRID = r9;
        zza = new Transport[]{r0, r1, r3, r5, r7, r9};
        CREATOR = new zza();
    }

    private Transport(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzb = r3;
    }

    @NonNull
    public static Transport fromString(@NonNull String r6) throws UnsupportedTransportException {
        Transport[] r0 = values();
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        Transport r4 = r0[r3];
        if (r6.equals(r4.zzb) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return r4;
    L9:
        if (r6.equals("hybrid") == false) goto L13;
        return HYBRID;
    L13:
        throw new UnsupportedTransportException(String.format("Transport %s not supported", new Object[]{r6}));
    }

    @NonNull
    public static List<Transport> parseTransports(@NonNull JSONArray r4) throws JSONException {
        if (r4 != null) goto L5;
        return null;
    L5:
        HashSet r0 = new HashSet(r4.length());
        int r1 = 0;
    L7:
        if (r1 >= r4.length()) goto L17;
        String r2 = r4.getString(r1);
        if (r2 == null) goto L15;
        if (r2.isEmpty() == true) goto L15;
        r0.add(fromString(r2));     // Catch: UnsupportedTransportException -> L14
    L14:
        Log.w("Transport", "Ignoring unrecognized transport ".concat(r2));
    L15:
        r1 = r1 + 1;
        goto L7
    L17:
        return new ArrayList(r0);
    }

    @NonNull
    public static Transport valueOf(@NonNull String r1) {
        return (Transport) Enum.valueOf(Transport.class, r1);
    }

    @NonNull
    public static Transport[] values() {
        return (Transport[]) zza.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r1, int r2) {
        r1.writeString(this.zzb);
    }
}
