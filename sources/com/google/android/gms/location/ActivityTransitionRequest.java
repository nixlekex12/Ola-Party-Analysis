package com.google.android.gms.location;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ActivityTransitionRequestCreator")
@SafeParcelable.Reserved({1000})
public class ActivityTransitionRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionRequest> CREATOR = null;

    @NonNull
    public static final Comparator<ActivityTransition> IS_SAME_TRANSITION = null;

    @SafeParcelable.Field(getter = "getActivityTransitions", id = 1)
    private final List zza;

    @Nullable
    @SafeParcelable.Field(getter = "getTag", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getClients", id = 3)
    private final List zzc;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getContextAttributionTag", id = 4)
    private String zzd;

    static {
        CREATOR = new zzr();
        IS_SAME_TRANSITION = new zzq();
    }

    public ActivityTransitionRequest(@NonNull List<ActivityTransition> r2) {
        this(r2, null, null, null);
    }

    @SafeParcelable.Constructor
    public ActivityTransitionRequest(@NonNull @SafeParcelable.Param(id = 1) List r8, @Nullable @SafeParcelable.Param(id = 2) String r9, @Nullable @SafeParcelable.Param(id = 3) List r10, @Nullable @SafeParcelable.Param(id = 4) String r11) {
        Preconditions.checkNotNull(r8, "transitions can't be null");
        if (r8.size() <= 0) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkArgument(r0, "transitions can't be empty.");
        Preconditions.checkNotNull(r8);
        TreeSet r1 = new TreeSet(IS_SAME_TRANSITION);
        Iterator r3 = r8.iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        ActivityTransition r4 = (ActivityTransition) r3.next();
        Preconditions.checkArgument(r1.add(r4), String.format("Found duplicated transition: %s.", new Object[]{r4}));
        goto L8
    L10:
        this.zza = Collections.unmodifiableList(r8);
        this.zzb = r9;
        if (r10 != null) goto L13;
        List r12 = Collections.emptyList();
    L14:
        this.zzc = r12;
        this.zzd = r11;
        return;
    L13:
        r12 = Collections.unmodifiableList(r10);
        goto L14
    L5:
        r0 = false;
        goto L6
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L19;
        ActivityTransitionRequest r6 = (ActivityTransitionRequest) r5;
        if (Objects.equal(this.zza, r6.zza) == false) goto L19;
        if (Objects.equal(this.zzb, r6.zzb) == false) goto L19;
        if (Objects.equal(this.zzd, r6.zzd) == false) goto L19;
        if (Objects.equal(this.zzc, r6.zzc) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.zza.hashCode() * 31;
        String r1 = this.zzb;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        List r5 = this.zzc;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        String r8 = this.zzd;
        if (r8 == null) goto L14;
        r2 = r8.hashCode();
    L14:
        return r7 + r2;
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    public void serializeToIntentExtra(@NonNull Intent r2) {
        Preconditions.checkNotNull(r2);
        SafeParcelableSerializer.serializeToIntentExtra(this, r2, "com.google.android.location.internal.EXTRA_ACTIVITY_TRANSITION_REQUEST");
    }

    @NonNull
    public String toString() {
        String r0 = String.valueOf(this.zza);
        String r1 = this.zzb;
        String r2 = String.valueOf(this.zzc);
        String r3 = this.zzd;
        int r4 = r0.length();
        int r5 = String.valueOf(r1).length();
        int r6 = r2.length();
        int r7 = ((r4 + 79) + r5) + r6;
        StringBuilder r8 = new StringBuilder(r7 + String.valueOf(r3).length());
        r8.append("ActivityTransitionRequest [mTransitions=");
        r8.append(r0);
        r8.append(", mTag='");
        r8.append(r1);
        r8.append("', mClients=");
        r8.append(r2);
        r8.append(", mAttributionTag=");
        r8.append(r3);
        r8.append(']');
        return r8.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        Preconditions.checkNotNull(r4);
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 1, this.zza, false);
        SafeParcelWriter.writeString(r4, 2, this.zzb, false);
        SafeParcelWriter.writeTypedList(r4, 3, this.zzc, false);
        SafeParcelWriter.writeString(r4, 4, this.zzd, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @NonNull
    public final ActivityTransitionRequest zza(@Nullable String r1) {
        this.zzd = r1;
        return this;
    }
}
