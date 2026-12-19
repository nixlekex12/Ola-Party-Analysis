package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "UvmEntriesCreator")
public class UvmEntries extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<UvmEntries> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(getter = "getUvmEntryList", id = 1)
    private final List zza;

    public static final class Builder {
        private final List zza;

        public Builder() {
            this.zza = new ArrayList();
        }

        @NonNull
        public Builder addAll(@NonNull List<UvmEntry> r3) {
            if ((this.zza.size() + r3.size()) > 3) goto L5;
            boolean r0 = true;
        L6:
            com.google.android.gms.internal.fido.zzam.zzc(r0);
            this.zza.addAll(r3);
            return this;
        L5:
            r0 = false;
            goto L6
        }

        @NonNull
        public Builder addUvmEntry(@Nullable UvmEntry r3) {
            if (this.zza.size() >= 3) goto L7;
            this.zza.add(r3);
            return this;
        L7:
            throw new IllegalStateException();
        }

        @NonNull
        public UvmEntries build() {
            return new UvmEntries(this.zza);
        }
    }

    static {
        CREATOR = new zzaz();
    }

    @SafeParcelable.Constructor
    UvmEntries(@Nullable @SafeParcelable.Param(id = 1) List r1) {
        this.zza = r1;
    }

    public boolean equals(@NonNull Object r5) {
        if ((r5 instanceof UvmEntries) == true) goto L5;
        return false;
    L5:
        UvmEntries r6 = (UvmEntries) r5;
        List r0 = this.zza;
        if (r0 == null) goto L8;
    L11:
        if (r0 == null) goto L20;
        List r3 = r6.zza;
        if (r3 != null) goto L15;
        return false;
    L15:
        if (r0.containsAll(r3) == true) goto L17;
        return false;
    L17:
        if (r6.zza.containsAll(this.zza) == false) goto L23;
    L10:
        return true;
    L23:
        return false;
    L20:
        return false;
    L8:
        if (r6.zza == null) goto L10;
        goto L10
    }

    @Nullable
    public List<UvmEntry> getUvmEntryList() {
        return this.zza;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{new HashSet(this.zza)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 1, getUvmEntryList(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
