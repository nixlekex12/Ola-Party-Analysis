package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class AudioAttributesImplBaseParcelizer {
    public AudioAttributesImplBaseParcelizer() {
    }

    public static AudioAttributesImplBase read(VersionedParcel r3) {
        AudioAttributesImplBase r0 = new AudioAttributesImplBase();
        r0.a = r3.p(r0.a, 1);
        r0.b = r3.p(r0.b, 2);
        r0.c = r3.p(r0.c, 3);
        r0.d = r3.p(r0.d, 4);
        return r0;
    }

    public static void write(AudioAttributesImplBase r2, VersionedParcel r3) {
        r3.x(false, false);
        r3.F(r2.a, 1);
        r3.F(r2.b, 2);
        r3.F(r2.c, 3);
        r3.F(r2.d, 4);
    }
}
