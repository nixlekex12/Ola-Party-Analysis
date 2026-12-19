package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "StringToIntConverterCreator")
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.FieldConverter<String, Integer> {

    @NonNull
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;
    private final HashMap zab;
    private final SparseArray zac;

    static {
        CREATOR = new zad();
    }

    @KeepForSdk
    public StringToIntConverter() {
        this.zaa = 1;
        this.zab = new HashMap();
        this.zac = new SparseArray();
    }

    @SafeParcelable.Constructor
    StringToIntConverter(@SafeParcelable.Param(id = 1) int r4, @SafeParcelable.Param(id = 2) ArrayList r5) {
        this.zaa = r4;
        this.zab = new HashMap();
        this.zac = new SparseArray();
        int r6 = r5.size();
        int r0 = 0;
    L3:
        if (r0 >= r6) goto L5;
        zac r1 = (zac) r5.get(r0);
        add(r1.zab, r1.zac);
        r0 = r0 + 1;
        goto L3
    }

    @NonNull
    @CanIgnoreReturnValue
    @KeepForSdk
    public StringToIntConverter add(@NonNull String r3, int r4) {
        this.zab.put(r3, Integer.valueOf(r4));
        this.zac.put(r4, r3);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r6, int r7) {
        int r8 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeInt(r6, 1, this.zaa);
        ArrayList r0 = new ArrayList();
        Iterator r1 = this.zab.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = (String) r1.next();
        r0.add(new zac(r2, ((Integer) this.zab.get(r2)).intValue()));
        goto L4
    L6:
        SafeParcelWriter.writeTypedList(r6, 2, r0, false);
        SafeParcelWriter.finishObjectHeader(r6, r8);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    public final int zaa() {
        return 7;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    public final int zab() {
        return 0;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    @Nullable
    public final /* bridge */ /* synthetic */ Object zac(@NonNull Object r2) {
        HashMap r0 = this.zab;
        Integer r3 = (Integer) r0.get((String) r2);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return (Integer) this.zab.get("gms_unknown");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    @NonNull
    public final /* bridge */ /* synthetic */ Object zad(@NonNull Object r3) {
        String r4 = (String) this.zac.get(((Integer) r3).intValue());
        if (r4 == null) goto L5;
    L7:
        return r4;
    L5:
        if (this.zab.containsKey("gms_unknown") == false) goto L7;
        return "gms_unknown";
    }
}
