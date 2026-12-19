package com.google.android.gms.fido.fido2.api.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final enum RSAAlgorithm extends Enum<RSAAlgorithm> implements Algorithm {

    @NonNull
    @Deprecated
    public static final RSAAlgorithm LEGACY_RS1 = null;

    @NonNull
    public static final RSAAlgorithm PS256 = null;

    @NonNull
    public static final RSAAlgorithm PS384 = null;

    @NonNull
    public static final RSAAlgorithm PS512 = null;

    @NonNull
    public static final RSAAlgorithm RS1 = null;

    @NonNull
    public static final RSAAlgorithm RS256 = null;

    @NonNull
    public static final RSAAlgorithm RS384 = null;

    @NonNull
    public static final RSAAlgorithm RS512 = null;
    private static final /* synthetic */ RSAAlgorithm[] zza = null;
    private final int zzb;

    static {
        RSAAlgorithm r0 = new RSAAlgorithm("RS256", 0, -257);
        RS256 = r0;
        RSAAlgorithm r1 = new RSAAlgorithm("RS384", 1, -258);
        RS384 = r1;
        RSAAlgorithm r3 = new RSAAlgorithm("RS512", 2, -259);
        RS512 = r3;
        RSAAlgorithm r5 = new RSAAlgorithm("LEGACY_RS1", 3, -262);
        LEGACY_RS1 = r5;
        RSAAlgorithm r7 = new RSAAlgorithm("PS256", 4, -37);
        PS256 = r7;
        RSAAlgorithm r9 = new RSAAlgorithm("PS384", 5, -38);
        PS384 = r9;
        RSAAlgorithm r11 = new RSAAlgorithm("PS512", 6, -39);
        PS512 = r11;
        RSAAlgorithm r13 = new RSAAlgorithm("RS1", 7, -65535);
        RS1 = r13;
        zza = new RSAAlgorithm[]{r0, r1, r3, r5, r7, r9, r11, r13};
    }

    private RSAAlgorithm(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzb = r3;
    }

    @NonNull
    public static RSAAlgorithm valueOf(@NonNull String r1) {
        return (RSAAlgorithm) Enum.valueOf(RSAAlgorithm.class, r1);
    }

    @NonNull
    public static RSAAlgorithm[] values() {
        return (RSAAlgorithm[]) zza.clone();
    }

    @Override // com.google.android.gms.fido.fido2.api.common.Algorithm
    public int getAlgoValue() {
        return this.zzb;
    }
}
