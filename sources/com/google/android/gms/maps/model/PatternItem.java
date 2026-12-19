package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "PatternItemCreator")
@SafeParcelable.Reserved({1})
public class PatternItem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PatternItem> CREATOR = null;
    private static final String TAG = null;

    @SafeParcelable.Field(getter = "getType", id = 2)
    private final int type;

    @Nullable
    @SafeParcelable.Field(getter = "getLength", id = 3)
    private final Float zzdv;

    static {
        TAG = PatternItem.class.getSimpleName();
        CREATOR = new zzi();
    }

    @SafeParcelable.Constructor
    public PatternItem(@SafeParcelable.Param(id = 2) int r5, @Nullable @SafeParcelable.Param(id = 3) Float r6) {
        boolean r0 = true;
        if (r5 == 1) goto L9;
        if (r6 != null) goto L6;
    L8:
        r0 = false;
        goto L9
    L6:
        if (r6.floatValue() < 0.0f) goto L8;
    L9:
        String r1 = String.valueOf(r6);
        StringBuilder r3 = new StringBuilder(r1.length() + 45);
        r3.append("Invalid PatternItem: type=");
        r3.append(r5);
        r3.append(" length=");
        r3.append(r1);
        Preconditions.checkArgument(r0, r3.toString());
        this.type = r5;
        this.zzdv = r6;
    }

    @Nullable
    static List<PatternItem> zza(@Nullable List<PatternItem> r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        ArrayList r1 = new ArrayList(r7.size());
        Iterator<PatternItem> r8 = r7.iterator();
    L7:
        if (r8.hasNext() == false) goto L23;
        PatternItem r2 = r8.next();
        if (r2 != null) goto L11;
        r2 = null;
    L22:
        r1.add(r2);
        goto L7
    L11:
        int r3 = r2.type;
        if (r3 != 0) goto L14;
        PatternItem r4 = new Dash(r2.zzdv.floatValue());
    L21:
        r2 = r4;
        goto L22
    L14:
        if (r3 != 1) goto L16;
        r2 = new Dot();
        goto L22
    L16:
        if (r3 == 2) goto L18;
        String r5 = TAG;
        StringBuilder r6 = new StringBuilder(37);
        r6.append("Unknown PatternItem type: ");
        r6.append(r3);
        Log.w(r5, r6.toString());
        goto L22
    L18:
        r4 = new Gap(r2.zzdv.floatValue());
        goto L21
    L23:
        return r1;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PatternItem) == true) goto L8;
        return false;
    L8:
        PatternItem r6 = (PatternItem) r5;
        if (this.type == r6.type) goto L11;
    L13:
        return false;
    L11:
        if (Objects.equal(this.zzdv, r6.zzdv) == false) goto L13;
        return true;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.type), this.zzdv});
    }

    public String toString() {
        int r0 = this.type;
        String r1 = String.valueOf(this.zzdv);
        StringBuilder r3 = new StringBuilder(r1.length() + 39);
        r3.append("[PatternItem: type=");
        r3.append(r0);
        r3.append(" length=");
        r3.append(r1);
        r3.append("]");
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 2, this.type);
        SafeParcelWriter.writeFloatObject(r4, 3, this.zzdv, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
