package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "ChannelIdValueCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public class ChannelIdValue extends AbstractSafeParcelable {

    @NonNull
    public static final ChannelIdValue ABSENT = null;

    @NonNull
    public static final Parcelable.Creator<ChannelIdValue> CREATOR = null;

    @NonNull
    public static final ChannelIdValue UNAVAILABLE = null;

    @NonNull
    public static final ChannelIdValue UNUSED = null;

    @SafeParcelable.Field(getter = "getTypeAsInt", id = 2, type = "int")
    private final ChannelIdValueType zza;

    @SafeParcelable.Field(getter = "getStringValue", id = 3)
    private final String zzb;

    @SafeParcelable.Field(getter = "getObjectValueAsString", id = 4)
    private final String zzc;

    public static final enum ChannelIdValueType extends Enum<ChannelIdValueType> implements Parcelable {

        @NonNull
        public static final ChannelIdValueType ABSENT = null;

        @NonNull
        public static final Parcelable.Creator<ChannelIdValueType> CREATOR = null;

        @NonNull
        public static final ChannelIdValueType OBJECT = null;

        @NonNull
        public static final ChannelIdValueType STRING = null;
        private static final /* synthetic */ ChannelIdValueType[] zza = null;
        private final int zzb;

        static {
            ChannelIdValueType r0 = new ChannelIdValueType("ABSENT", 0, 0);
            ABSENT = r0;
            ChannelIdValueType r1 = new ChannelIdValueType("STRING", 1, 1);
            STRING = r1;
            ChannelIdValueType r3 = new ChannelIdValueType("OBJECT", 2, 2);
            OBJECT = r3;
            zza = new ChannelIdValueType[]{r0, r1, r3};
            CREATOR = new zza();
        }

        private ChannelIdValueType(String r1, int r2, int r3) {
            super(r1, r2);
            this.zzb = r3;
        }

        @NonNull
        public static ChannelIdValueType valueOf(@NonNull String r1) {
            return (ChannelIdValueType) Enum.valueOf(ChannelIdValueType.class, r1);
        }

        @NonNull
        public static ChannelIdValueType[] values() {
            return (ChannelIdValueType[]) zza.clone();
        }

        static /* bridge */ /* synthetic */ int zza(ChannelIdValueType r0) {
            return r0.zzb;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel r1, int r2) {
            r1.writeInt(this.zzb);
        }
    }

    public static class UnsupportedChannelIdValueTypeException extends Exception {
        public UnsupportedChannelIdValueTypeException(int r3) {
            super(String.format("ChannelIdValueType %s not supported", new Object[]{Integer.valueOf(r3)}));
        }
    }

    static {
        CREATOR = new zzb();
        ABSENT = new ChannelIdValue();
        UNAVAILABLE = new ChannelIdValue("unavailable");
        UNUSED = new ChannelIdValue("unused");
    }

    private ChannelIdValue() {
        this.zza = ChannelIdValueType.ABSENT;
    }

    @SafeParcelable.Constructor
    ChannelIdValue(@SafeParcelable.Param(id = 2) int r1, @SafeParcelable.Param(id = 3) String r2, @SafeParcelable.Param(id = 4) String r3) {
        this.zza = toChannelIdValueType(r1);     // Catch: UnsupportedChannelIdValueTypeException -> L6
        this.zzb = r2;
        this.zzc = r3;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    private ChannelIdValue(String r1) {
        this.zzb = (String) Preconditions.checkNotNull(r1);
        this.zza = ChannelIdValueType.STRING;
        this.zzc = null;
    }

    public ChannelIdValue(@NonNull JSONObject r1) {
        this.zzc = (String) Preconditions.checkNotNull(r1.toString());
        this.zza = ChannelIdValueType.OBJECT;
        this.zzb = null;
    }

    @NonNull
    public static ChannelIdValueType toChannelIdValueType(int r5) throws UnsupportedChannelIdValueTypeException {
        ChannelIdValueType[] r0 = ChannelIdValueType.values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        ChannelIdValueType r3 = r0[r2];
        if (r5 == ChannelIdValueType.zza(r3)) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        throw new UnsupportedChannelIdValueTypeException(r5);
    }

    public boolean equals(@NonNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelIdValue) == true) goto L8;
        return false;
    L8:
        ChannelIdValue r6 = (ChannelIdValue) r5;
        if (this.zza.equals(r6.zza) == true) goto L11;
        return false;
    L11:
        int r1 = this.zza.ordinal();
        if (r1 == 0) goto L21;
        if (r1 != 1) goto L15;
        String r0 = this.zzb;
        String r7 = r6.zzb;
    L19:
        return r0.equals(r7);
    L15:
        if (r1 == 2) goto L17;
        return false;
    L17:
        r0 = this.zzc;
        r7 = r6.zzc;
        goto L19
    L21:
        return true;
    }

    @NonNull
    public JSONObject getObjectValue() {
        if (this.zzc != null) goto L11;
        return null;
    L11:
        return new JSONObject(this.zzc);
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public String getObjectValueAsString() {
        return this.zzc;
    }

    @NonNull
    public String getStringValue() {
        return this.zzb;
    }

    @NonNull
    public ChannelIdValueType getType() {
        return this.zza;
    }

    public int getTypeAsInt() {
        return ChannelIdValueType.zza(this.zza);
    }

    public int hashCode() {
        int r0 = this.zza.hashCode() + 31;
        int r1 = this.zza.ordinal();
        if (r1 != 1) goto L5;
        int r2 = r0 * 31;
        String r3 = this.zzb;
    L9:
        return r2 + r3.hashCode();
    L5:
        if (r1 == 2) goto L7;
        return r0;
    L7:
        r2 = r0 * 31;
        r3 = this.zzc;
        goto L9
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 2, getTypeAsInt());
        SafeParcelWriter.writeString(r4, 3, getStringValue(), false);
        SafeParcelWriter.writeString(r4, 4, getObjectValueAsString(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
