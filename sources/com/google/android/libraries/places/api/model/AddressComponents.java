package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class AddressComponents implements Parcelable {
    public AddressComponents() {
    }

    @RecentlyNonNull
    public static AddressComponents newInstance(@RecentlyNonNull List<AddressComponent> r1) {
        return new zzag(r1);
    }

    @RecentlyNonNull
    public abstract List<AddressComponent> asList();
}
