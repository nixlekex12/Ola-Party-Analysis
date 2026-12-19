package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.maps.zzaf;
import com.google.android.gms.internal.maps.zzag;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "TileOverlayOptionsCreator")
@SafeParcelable.Reserved({1})
public final class TileOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = null;

    @SafeParcelable.Field(getter = "getZIndex", id = 4)
    private float zzcs;

    @SafeParcelable.Field(getter = "isVisible", id = 3)
    private boolean zzct;

    @SafeParcelable.Field(getter = "getTransparency", id = 6)
    private float zzda;

    @SafeParcelable.Field(getter = "getTileProviderDelegate", id = 2, type = "android.os.IBinder")
    private zzaf zzei;
    private TileProvider zzej;

    @SafeParcelable.Field(defaultValue = "true", getter = "getFadeIn", id = 5)
    private boolean zzek;

    static {
        CREATOR = new zzu();
    }

    public TileOverlayOptions() {
        this.zzct = true;
        this.zzek = true;
    }

    @SafeParcelable.Constructor
    TileOverlayOptions(@SafeParcelable.Param(id = 2) IBinder r2, @SafeParcelable.Param(id = 3) boolean r3, @SafeParcelable.Param(id = 4) float r4, @SafeParcelable.Param(id = 5) boolean r5, @SafeParcelable.Param(id = 6) float r6) {
        this.zzct = true;
        this.zzek = true;
        zzaf r7 = zzag.zzk(r2);
        this.zzei = r7;
        if (r7 != null) goto L5;
        zzs r8 = null;
    L6:
        this.zzej = r8;
        this.zzct = r3;
        this.zzcs = r4;
        this.zzek = r5;
        this.zzda = r6;
        return;
    L5:
        r8 = new zzs(this);
        goto L6
    }

    static /* synthetic */ zzaf zza(TileOverlayOptions r0) {
        return r0.zzei;
    }

    public final TileOverlayOptions fadeIn(boolean r1) {
        this.zzek = r1;
        return this;
    }

    public final boolean getFadeIn() {
        return this.zzek;
    }

    public final TileProvider getTileProvider() {
        return this.zzej;
    }

    public final float getTransparency() {
        return this.zzda;
    }

    public final float getZIndex() {
        return this.zzcs;
    }

    public final boolean isVisible() {
        return this.zzct;
    }

    public final TileOverlayOptions tileProvider(TileProvider r2) {
        this.zzej = r2;
        if (r2 != null) goto L5;
        zzt r3 = null;
    L6:
        this.zzei = r3;
        return this;
    L5:
        r3 = new zzt(this, r2);
        goto L6
    }

    public final TileOverlayOptions transparency(float r3) {
        if (r3 >= 0.0f) goto L5;
    L7:
        boolean r0 = false;
    L8:
        Preconditions.checkArgument(r0, "Transparency must be in the range [0..1]");
        this.zzda = r3;
        return this;
    L5:
        if (r3 > 1.0f) goto L7;
        r0 = true;
        goto L8
    }

    public final TileOverlayOptions visible(boolean r1) {
        this.zzct = r1;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeIBinder(r4, 2, this.zzei.asBinder(), false);
        SafeParcelWriter.writeBoolean(r4, 3, isVisible());
        SafeParcelWriter.writeFloat(r4, 4, getZIndex());
        SafeParcelWriter.writeBoolean(r4, 5, getFadeIn());
        SafeParcelWriter.writeFloat(r4, 6, getTransparency());
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    public final TileOverlayOptions zIndex(float r1) {
        this.zzcs = r1;
        return this;
    }
}
