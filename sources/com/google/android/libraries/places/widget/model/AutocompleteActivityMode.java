package com.google.android.libraries.places.widget.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final enum AutocompleteActivityMode extends Enum<AutocompleteActivityMode> implements Parcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<AutocompleteActivityMode> CREATOR = null;

    @RecentlyNonNull
    public static final AutocompleteActivityMode FULLSCREEN = null;

    @RecentlyNonNull
    public static final AutocompleteActivityMode OVERLAY = null;
    private static final /* synthetic */ AutocompleteActivityMode[] zza = null;

    static {
        AutocompleteActivityMode r0 = new AutocompleteActivityMode("FULLSCREEN", 0);
        FULLSCREEN = r0;
        AutocompleteActivityMode r1 = new AutocompleteActivityMode("OVERLAY", 1);
        OVERLAY = r1;
        zza = new AutocompleteActivityMode[]{r0, r1};
        CREATOR = new zza();
    }

    private AutocompleteActivityMode(String r1, int r2) {
        super(r1, r2);
    }

    @RecentlyNonNull
    public static AutocompleteActivityMode valueOf(@RecentlyNonNull String r1) {
        return (AutocompleteActivityMode) Enum.valueOf(AutocompleteActivityMode.class, r1);
    }

    @RecentlyNonNull
    public static AutocompleteActivityMode[] values() {
        return (AutocompleteActivityMode[]) zza.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel r1, int r2) {
        r1.writeString(name());
    }
}
