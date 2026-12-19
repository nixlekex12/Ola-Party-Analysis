package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class COSEAlgorithmIdentifier implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<COSEAlgorithmIdentifier> CREATOR = null;

    @NonNull
    private final Algorithm zza;

    public static class UnsupportedAlgorithmIdentifierException extends Exception {
        public UnsupportedAlgorithmIdentifierException(int r3) {
            super("Algorithm with COSE value " + r3 + " not supported");
        }
    }

    static {
        CREATOR = new zzp();
    }

    COSEAlgorithmIdentifier(@NonNull Algorithm r1) {
        this.zza = (Algorithm) Preconditions.checkNotNull(r1);
    }

    @NonNull
    public static COSEAlgorithmIdentifier fromCoseValue(int r7) throws UnsupportedAlgorithmIdentifierException {
        if (r7 != RSAAlgorithm.LEGACY_RS1.getAlgoValue()) goto L5;
        Algorithm r8 = RSAAlgorithm.RS1;
    L17:
        return new COSEAlgorithmIdentifier(r8);
    L5:
        RSAAlgorithm[] r1 = RSAAlgorithm.values();
        int r2 = r1.length;
        int r3 = 0;
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L11;
        RSAAlgorithm r5 = r1[r4];
        if (r5.getAlgoValue() == r7) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        r8 = r5;
        goto L17
    L11:
        EC2Algorithm[] r6 = EC2Algorithm.values();
        int r9 = r6.length;
    L12:
        if (r3 >= r9) goto L20;
        EC2Algorithm r10 = r6[r3];
        if (r10.getAlgoValue() == r7) goto L15;
        r3 = r3 + 1;
        goto L12
    L15:
        r8 = r10;
        goto L17
    L20:
        throw new UnsupportedAlgorithmIdentifierException(r7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@NonNull Object r3) {
        if ((r3 instanceof COSEAlgorithmIdentifier) == true) goto L6;
        return false;
    L6:
        if (this.zza.getAlgoValue() != ((COSEAlgorithmIdentifier) r3).zza.getAlgoValue()) goto L9;
        return true;
    L9:
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza});
    }

    public int toCoseValue() {
        return this.zza.getAlgoValue();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r1, int r2) {
        r1.writeInt(this.zza.getAlgoValue());
    }
}
