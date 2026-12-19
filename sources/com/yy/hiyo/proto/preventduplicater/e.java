package com.yy.hiyo.proto.preventduplicater;

import androidx.annotation.Nullable;
import com.squareup.wire.AndroidMessage;

/* JADX INFO: loaded from: classes9.dex */
public interface e {
    <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void a(String r1, REQ r2, com.yy.hiyo.proto.rpc.a<REQ, RES> r3, @Nullable com.yy.hiyo.proto.callback.d<RES> r4, boolean r5);
}
