package com.platform.riskcontrol.sdk.core.anti.network;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.m0;
import com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeReqHw;
import com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHw;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class c extends b<AntiGetSdkCodeReqHw, AntiGetSdkCodeRspHw> {
    protected static final String h = "c";

    static {
    }

    public c(@NonNull String r1, @NonNull String r2, @NonNull String r3, @NonNull String r4, @NonNull String r5, @Nullable String r6) {
        super(r1, r2, r3, r4, r5, r6);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    protected String e(boolean r1) {
        return com.platform.riskcontrol.sdk.core.anti.b.a();
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    protected String g(boolean r1) {
        return com.platform.riskcontrol.sdk.core.anti.b.b(r1);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    protected String h() {
        return h;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    public /* bridge */ /* synthetic */ m0 j(long r1, String r3, String r4, String r5) throws UninitializedMessageException, JSONException {
        return m(r1, r3, r4, r5);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    public /* bridge */ /* synthetic */ AntiGetSdkCodeRspHw k(byte[] r1) throws UninitializedMessageException, IOException {
        return n(r1);
    }

    public AntiGetSdkCodeReqHw m(long r2, String r4, String r5, String r6) throws UninitializedMessageException {
        return AntiGetSdkCodeReqHw.newBuilder().setBizName(r4).setUid(r2).setIp(0).setScene(r5).setClientVer(r6).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AntiGetSdkCodeRspHw n(byte[] r2) throws UninitializedMessageException, IOException {
        return ((AntiGetSdkCodeRspHw.Builder) AntiGetSdkCodeRspHw.newBuilder().mergeFrom(r2)).build();
    }
}
