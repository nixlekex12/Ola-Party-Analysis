package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzaru implements Comparator {
    zzaru() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object r1, Object r2) {
        return ((byte[]) r1).length - ((byte[]) r2).length;
    }
}
