package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzej extends zzfc {
    zzej(FetchPhotoRequest r7, String r8, boolean r9, zzgx r10) {
        super(r7, null, r8, false, r10);
    }

    @Override // com.google.android.libraries.places.internal.zzfc
    protected final String zze() {
        return "photo";
    }

    @Override // com.google.android.libraries.places.internal.zzfc
    public final Map zzf() {
        FetchPhotoRequest r0 = (FetchPhotoRequest) zzb();
        PhotoMetadata r1 = r0.getPhotoMetadata();
        HashMap r2 = new HashMap();
        zzfc.zzg(r2, "maxheight", r0.getMaxHeight(), null);
        zzfc.zzg(r2, "maxwidth", r0.getMaxWidth(), null);
        r2.put("photoreference", r1.zza());
        return r2;
    }
}
