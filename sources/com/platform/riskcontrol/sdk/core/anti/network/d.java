package com.platform.riskcontrol.sdk.core.anti.network;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.m0;
import com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHw;
import com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHw;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class d extends b<AntiVerifySdkResultReqHw, AntiVerifySdkResultRspHw> {
    protected static final String k = "d";
    private byte[] h;
    private byte[] i;
    private int j;

    static {
    }

    public d(@NonNull String r1, @NonNull String r2, @NonNull String r3, @NonNull String r4, @NonNull String r5, @Nullable String r6, byte[] r7, byte[] r8, int r9) {
        super(r1, r2, r3, r4, r5, r6);
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    protected String e(boolean r1) {
        return com.platform.riskcontrol.sdk.core.anti.b.c();
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    protected String g(boolean r1) {
        return com.platform.riskcontrol.sdk.core.anti.b.b(r1);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    protected String h() {
        return k;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    public /* bridge */ /* synthetic */ m0 j(long r1, String r3, String r4, String r5) throws UninitializedMessageException, JSONException {
        return m(r1, r3, r4, r5);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    public /* bridge */ /* synthetic */ AntiVerifySdkResultRspHw k(byte[] r1) throws UninitializedMessageException, IOException {
        return n(r1);
    }

    public AntiVerifySdkResultReqHw m(long r2, String r4, String r5, String r6) throws UninitializedMessageException {
        AntiVerifySdkResultReqHw.Builder r3 = AntiVerifySdkResultReqHw.newBuilder().setBizName(r4).setUid(r2);
        byte[] r7 = this.h;
        if (r7 != null) goto L5;
        r7 = "".getBytes();
    L5:
        AntiVerifySdkResultReqHw.Builder r8 = r3.setResult(ByteString.copyFrom(r7)).setIp(0).setTokenType(this.j);
        byte[] r9 = this.i;
        if (r9 != null) goto L9;
        r9 = "".getBytes();
    L9:
        return r8.setToken(ByteString.copyFrom(r9)).setScene(r5).setClientVer(r6).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AntiVerifySdkResultRspHw n(byte[] r2) throws UninitializedMessageException, IOException {
        return ((AntiVerifySdkResultRspHw.Builder) AntiVerifySdkResultRspHw.newBuilder().mergeFrom(r2)).build();
    }
}
