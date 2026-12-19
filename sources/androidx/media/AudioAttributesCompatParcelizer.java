package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class AudioAttributesCompatParcelizer {
    public AudioAttributesCompatParcelizer() {
    }

    public static AudioAttributesCompat read(VersionedParcel r3) {
        AudioAttributesCompat r0 = new AudioAttributesCompat();
        r0.a = (AudioAttributesImpl) r3.v(r0.a, 1);
        return r0;
    }

    public static void write(AudioAttributesCompat r1, VersionedParcel r2) {
        r2.x(false, false);
        r2.M(r1.a, 1);
    }
}
