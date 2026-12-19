package com.yy.hiyo.proto.callback;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import common.Detail;
import common.DetailTypeURI;
import common.Result;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public abstract class d<T> extends b<T> {
    public d() {
    }

    public static boolean k(Result r3) {
        if (r3 != null) goto L5;
    L14:
        return false;
    L5:
        if (r3.details.isEmpty() == true) goto L14;
        Iterator<Detail> r4 = r3.details.iterator();
    L9:
        if (r4.hasNext() == false) goto L14;
        Detail r1 = r4.next();
        if (DetailTypeURI.DETAIL_TYPE_URI_LOCALIZE_MESSAGE.getValue() != r1.type_uri.intValue()) goto L9;
        return true;
    }

    @Override // com.yy.hiyo.proto.callback.b
    public void e(@Nullable T r1) {
    }

    @Override // com.yy.hiyo.proto.callback.g
    public boolean g0() {
        return true;
    }

    public long j() {
        return c.b();
    }

    public void l(@NonNull T r1, long r2, String r4) {
    }
}
