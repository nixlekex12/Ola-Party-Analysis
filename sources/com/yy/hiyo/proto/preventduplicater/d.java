package com.yy.hiyo.proto.preventduplicater;

import androidx.annotation.Nullable;
import com.squareup.wire.AndroidMessage;

/* JADX INFO: loaded from: classes9.dex */
public interface d {
    <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> boolean a(String r1, REQ r2, com.yy.hiyo.proto.rpc.a<REQ, RES> r3, @Nullable com.yy.hiyo.proto.callback.d<RES> r4, boolean r5);

    <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void b(String r1, REQ r2, com.yy.hiyo.proto.rpc.a<REQ, RES> r3, @Nullable com.yy.hiyo.proto.callback.d<RES> r4, boolean r5, e r6);
}
