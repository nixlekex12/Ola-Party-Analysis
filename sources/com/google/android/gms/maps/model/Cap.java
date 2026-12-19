package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "CapCreator")
@SafeParcelable.Reserved({1})
public class Cap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Cap> CREATOR = null;
    private static final String TAG = null;

    @Nullable
    @SafeParcelable.Field(getter = "getWrappedBitmapDescriptorImplBinder", id = 3, type = "android.os.IBinder")
    private final BitmapDescriptor bitmapDescriptor;

    @SafeParcelable.Field(getter = "getType", id = 2)
    private final int type;

    @Nullable
    @SafeParcelable.Field(getter = "getBitmapRefWidth", id = 4)
    private final Float zzcn;

    static {
        TAG = Cap.class.getSimpleName();
        CREATOR = new zzb();
    }

    protected Cap(int r2) {
        this(r2, null, null);
    }

    @SafeParcelable.Constructor
    Cap(@SafeParcelable.Param(id = 2) int r2, @Nullable @SafeParcelable.Param(id = 3) IBinder r3, @Nullable @SafeParcelable.Param(id = 4) Float r4) {
        if (r3 != null) goto L4;
        BitmapDescriptor r5 = null;
    L5:
        this(r2, r5, r4);
        return;
    L4:
        r5 = new BitmapDescriptor(IObjectWrapper.Stub.asInterface(r3));
        goto L5
    }

    private Cap(int r6, @Nullable BitmapDescriptor r7, @Nullable Float r8) {
        if (r8 != null) goto L5;
    L7:
        boolean r2 = false;
    L9:
        if (r6 != 3) goto L14;
        if (r7 == null) goto L13;
        if (r2 == true) goto L14;
    L13:
        boolean r3 = false;
    L15:
        Preconditions.checkArgument(r3, String.format("Invalid Cap: type=%s bitmapDescriptor=%s bitmapRefWidth=%s", new Object[]{Integer.valueOf(r6), r7, r8}));
        this.type = r6;
        this.bitmapDescriptor = r7;
        this.zzcn = r8;
        return;
    L14:
        r3 = true;
        goto L15
    L5:
        if (r8.floatValue() <= 0.0f) goto L7;
        r2 = true;
        goto L9
    }

    protected Cap(@NonNull BitmapDescriptor r2, float r3) {
        this(3, r2, Float.valueOf(r3));
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Cap) == true) goto L8;
        return false;
    L8:
        Cap r6 = (Cap) r5;
        if (this.type == r6.type) goto L11;
    L15:
        return false;
    L11:
        if (Objects.equal(this.bitmapDescriptor, r6.bitmapDescriptor) == false) goto L15;
        if (Objects.equal(this.zzcn, r6.zzcn) == false) goto L15;
        return true;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.type), this.bitmapDescriptor, this.zzcn});
    }

    public String toString() {
        int r0 = this.type;
        StringBuilder r1 = new StringBuilder(23);
        r1.append("[Cap: type=");
        r1.append(r0);
        r1.append("]");
        return r1.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 2, this.type);
        BitmapDescriptor r0 = this.bitmapDescriptor;
        if (r0 != null) goto L5;
        IBinder r1 = null;
    L6:
        SafeParcelWriter.writeIBinder(r4, 3, r1, false);
        SafeParcelWriter.writeFloatObject(r4, 4, this.zzcn, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
        return;
    L5:
        r1 = r0.zzb().asBinder();
        goto L6
    }

    final Cap zzh() {
        int r0 = this.type;
        if (r0 == 0) goto L19;
        if (r0 == 1) goto L17;
        if (r0 == 2) goto L15;
        if (r0 == 3) goto L13;
        String r1 = TAG;
        StringBuilder r3 = new StringBuilder(29);
        r3.append("Unknown Cap type: ");
        r3.append(r0);
        Log.w(r1, r3.toString());
        return this;
    L13:
        return new CustomCap(this.bitmapDescriptor, this.zzcn.floatValue());
    L15:
        return new RoundCap();
    L17:
        return new SquareCap();
    L19:
        return new ButtCap();
    }
}
