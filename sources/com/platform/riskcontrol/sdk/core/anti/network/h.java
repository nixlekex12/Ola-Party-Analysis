package com.platform.riskcontrol.sdk.core.anti.network;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.m0;
import com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHw;
import com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeRspHw;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class h extends b<PcidGetSdkCodeReqHw, PcidGetSdkCodeRspHw> {
    protected static final String h = "h";

    static {
    }

    public h(@NonNull String r1, @NonNull String r2, @NonNull String r3, @NonNull String r4, @NonNull String r5, @Nullable String r6) {
        super(r1, r2, r3, r4, r5, r6);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    protected String e(boolean r1) {
        return com.platform.riskcontrol.sdk.core.anti.b.e();
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    protected String g(boolean r1) {
        return com.platform.riskcontrol.sdk.core.anti.b.f(r1);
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
    public /* bridge */ /* synthetic */ PcidGetSdkCodeRspHw k(byte[] r1) throws UninitializedMessageException, IOException {
        return n(r1);
    }

    public PcidGetSdkCodeReqHw m(long r2, String r4, String r5, String r6) throws UninitializedMessageException {
        return PcidGetSdkCodeReqHw.newBuilder().setBizName(r4).setUid(r2).setScene(r5).setClientVer(r6).setIp(0).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PcidGetSdkCodeRspHw n(byte[] r2) throws UninitializedMessageException, IOException {
        return ((PcidGetSdkCodeRspHw.Builder) PcidGetSdkCodeRspHw.newBuilder().mergeFrom(r2)).build();
    }
}
