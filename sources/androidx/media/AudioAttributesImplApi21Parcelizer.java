package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class AudioAttributesImplApi21Parcelizer {
    public AudioAttributesImplApi21Parcelizer() {
    }

    public static AudioAttributesImplApi21 read(VersionedParcel r3) {
        AudioAttributesImplApi21 r0 = new AudioAttributesImplApi21();
        r0.a = (AudioAttributes) r3.r(r0.a, 1);
        r0.b = r3.p(r0.b, 2);
        return r0;
    }

    public static void write(AudioAttributesImplApi21 r2, VersionedParcel r3) {
        r3.x(false, false);
        r3.H(r2.a, 1);
        r3.F(r2.b, 2);
    }
}
