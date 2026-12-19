package com.google.android.gms.fido.fido2.api.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final enum EC2Algorithm extends Enum<EC2Algorithm> implements Algorithm {

    @NonNull
    public static final EC2Algorithm ED25519 = null;

    @NonNull
    public static final EC2Algorithm ED256 = null;

    @NonNull
    public static final EC2Algorithm ED512 = null;

    @NonNull
    public static final EC2Algorithm ES256 = null;

    @NonNull
    public static final EC2Algorithm ES384 = null;

    @NonNull
    public static final EC2Algorithm ES512 = null;
    private static final /* synthetic */ EC2Algorithm[] zza = null;
    private final int zzb;

    static {
        EC2Algorithm r0 = new EC2Algorithm("ED256", 0, -260);
        ED256 = r0;
        EC2Algorithm r1 = new EC2Algorithm("ED512", 1, -261);
        ED512 = r1;
        EC2Algorithm r3 = new EC2Algorithm("ED25519", 2, -8);
        ED25519 = r3;
        EC2Algorithm r5 = new EC2Algorithm("ES256", 3, -7);
        ES256 = r5;
        EC2Algorithm r7 = new EC2Algorithm("ES384", 4, -35);
        ES384 = r7;
        EC2Algorithm r9 = new EC2Algorithm("ES512", 5, -36);
        ES512 = r9;
        zza = new EC2Algorithm[]{r0, r1, r3, r5, r7, r9};
    }

    private EC2Algorithm(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzb = r3;
    }

    @NonNull
    public static EC2Algorithm valueOf(@NonNull String r1) {
        return (EC2Algorithm) Enum.valueOf(EC2Algorithm.class, r1);
    }

    @NonNull
    public static EC2Algorithm[] values() {
        return (EC2Algorithm[]) zza.clone();
    }

    @Override // com.google.android.gms.fido.fido2.api.common.Algorithm
    public int getAlgoValue() {
        return this.zzb;
    }
}
