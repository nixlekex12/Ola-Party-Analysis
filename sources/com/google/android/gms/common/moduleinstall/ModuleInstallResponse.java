package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "ModuleInstallResponseCreator")
public class ModuleInstallResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallResponse> CREATOR = null;

    @SafeParcelable.Field(getter = "getSessionId", id = 1)
    private final int zaa;

    @SafeParcelable.Field(defaultValue = "false", getter = "getShouldUnregisterListener", id = 2)
    private final boolean zab;

    static {
        CREATOR = new zad();
    }

    @KeepForSdk
    public ModuleInstallResponse(int r2) {
        this(r2, false);
    }

    @SafeParcelable.Constructor
    public ModuleInstallResponse(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) boolean r2) {
        this.zaa = r1;
        this.zab = r2;
    }

    public boolean areModulesAlreadyInstalled() {
        if (this.zaa != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public int getSessionId() {
        return this.zaa;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 1, getSessionId());
        SafeParcelWriter.writeBoolean(r3, 2, this.zab);
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }

    public final boolean zaa() {
        return this.zab;
    }
}
