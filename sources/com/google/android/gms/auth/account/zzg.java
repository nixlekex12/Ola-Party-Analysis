package com.google.android.gms.auth.account;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.PendingResultUtil;

/* JADX INFO: loaded from: classes2.dex */
final class zzg implements PendingResultUtil.ResultConverter {
    zzg(WorkAccountClient r1) {
    }

    @Override // com.google.android.gms.common.internal.PendingResultUtil.ResultConverter
    public final /* synthetic */ Object convert(Result r1) {
        return ((WorkAccountApi.AddAccountResult) r1).getAccount();
    }
}
