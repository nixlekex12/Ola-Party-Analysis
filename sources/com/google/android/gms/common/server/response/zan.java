package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "FieldMappingDictionaryCreator")
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;
    private final HashMap zab;

    @SafeParcelable.Field(getter = "getRootClassName", id = 3)
    private final String zac;

    static {
        CREATOR = new zao();
    }

    @SafeParcelable.Constructor
    zan(@SafeParcelable.Param(id = 1) int r11, @SafeParcelable.Param(id = 2) ArrayList r12, @SafeParcelable.Param(id = 3) String r13) {
        this.zaa = r11;
        HashMap r14 = new HashMap();
        int r0 = r12.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        zal r3 = (zal) r12.get(r2);
        String r4 = r3.zab;
        HashMap r5 = new HashMap();
        int r6 = ((ArrayList) Preconditions.checkNotNull(r3.zac)).size();
        int r7 = 0;
    L5:
        if (r7 >= r6) goto L7;
        zam r8 = (zam) r3.zac.get(r7);
        r5.put(r8.zab, r8.zac);
        r7 = r7 + 1;
        goto L5
    L7:
        r14.put(r4, r5);
        r2 = r2 + 1;
        goto L3
    L8:
        this.zab = r14;
        this.zac = (String) Preconditions.checkNotNull(r13);
        zad();
    }

    public zan(Class r2) {
        this.zaa = 1;
        this.zab = new HashMap();
        this.zac = (String) Preconditions.checkNotNull(r2.getCanonicalName());
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder();
        Iterator r1 = this.zab.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        String r2 = (String) r1.next();
        r0.append(r2);
        r0.append(":\n");
        Map r3 = (Map) this.zab.get(r2);
        Iterator r4 = r3.keySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L4;
        String r5 = (String) r4.next();
        r0.append("  ");
        r0.append(r5);
        r0.append(": ");
        r0.append(r3.get(r5));
        goto L7
    L10:
        return r0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r8 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeInt(r6, 1, this.zaa);
        ArrayList r0 = new ArrayList();
        Iterator r1 = this.zab.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = (String) r1.next();
        r0.add(new zal(r2, (Map) this.zab.get(r2)));
        goto L4
    L6:
        SafeParcelWriter.writeTypedList(r6, 2, r0, false);
        SafeParcelWriter.writeString(r6, 3, this.zac, false);
        SafeParcelWriter.finishObjectHeader(r6, r8);
    }

    public final String zaa() {
        return this.zac;
    }

    @Nullable
    public final Map zab(String r2) {
        return (Map) this.zab.get(r2);
    }

    public final void zac() {
        Iterator r0 = this.zab.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        String r1 = (String) r0.next();
        Map r2 = (Map) this.zab.get(r1);
        HashMap r3 = new HashMap();
        Iterator r4 = r2.keySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        String r5 = (String) r4.next();
        r3.put(r5, ((FastJsonResponse.Field) r2.get(r5)).zab());
        goto L7
    L9:
        this.zab.put(r1, r3);
        goto L4
    }

    public final void zad() {
        Iterator r0 = this.zab.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        String r1 = (String) r0.next();
        Map r2 = (Map) this.zab.get(r1);
        Iterator r3 = r2.keySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L4;
        ((FastJsonResponse.Field) r2.get((String) r3.next())).zai(this);
        goto L7
    }

    public final void zae(Class r2, Map r3) {
        this.zab.put((String) Preconditions.checkNotNull(r2.getCanonicalName()), r3);
    }

    public final boolean zaf(Class r2) {
        return this.zab.containsKey(Preconditions.checkNotNull(r2.getCanonicalName()));
    }
}
