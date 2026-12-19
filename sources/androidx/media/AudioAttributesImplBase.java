package androidx.media;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {
    int a;
    int b;
    int c;
    int d;

    AudioAttributesImplBase() {
        this.d = -1;
    }

    public int a() {
        return this.b;
    }

    public int b() {
        int r0 = this.c;
        int r1 = c();
        if (r1 != 6) goto L6;
        r0 = r0 | 4;
    L9:
        return r0 & 273;
    L6:
        if (r1 != 7) goto L9;
        r0 = r0 | 1;
        goto L9
    }

    public int c() {
        int r0 = this.d;
        if (r0 == (-1)) goto L6;
        return r0;
    L6:
        return AudioAttributesCompat.a(false, this.c, this.a);
    }

    public int d() {
        return this.a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof AudioAttributesImplBase) == true) goto L5;
        return false;
    L5:
        AudioAttributesImplBase r5 = (AudioAttributesImplBase) r4;
        if (this.b == r5.a()) goto L8;
        return false;
    L8:
        if (this.c == r5.b()) goto L10;
        return false;
    L10:
        if (this.a == r5.d()) goto L12;
        return false;
    L12:
        if (this.d != r5.d) goto L18;
        return true;
    L18:
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.a), Integer.valueOf(this.d)});
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("AudioAttributesCompat:");
        if (this.d == (-1)) goto L5;
        r0.append(" stream=");
        r0.append(this.d);
        r0.append(" derived");
    L5:
        r0.append(" usage=");
        r0.append(AudioAttributesCompat.b(this.a));
        r0.append(" content=");
        r0.append(this.b);
        r0.append(" flags=0x");
        r0.append(Integer.toHexString(this.c).toUpperCase());
        return r0.toString();
    }
}
