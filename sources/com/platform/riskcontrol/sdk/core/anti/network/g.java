package com.platform.riskcontrol.sdk.core.anti.network;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.m0;
import com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequest;
import com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwResponse;
import com.yy.appbase.kvo.UserInfoKS;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class g extends b<AntiGetPcidProxyHwRequest, AntiGetPcidProxyHwResponse> {
    protected static final String i = "g";
    private byte[] h;

    static {
    }

    public g(@NonNull String r1, @NonNull String r2, @NonNull String r3, @NonNull String r4, @NonNull String r5, @Nullable String r6, byte[] r7) {
        super(r1, r2, r3, r4, r5, r6);
        this.h = r7;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    protected String e(boolean r1) {
        return com.platform.riskcontrol.sdk.core.anti.b.g();
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    protected String g(boolean r1) {
        return com.platform.riskcontrol.sdk.core.anti.b.h(r1);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    protected String h() {
        return i;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    public /* bridge */ /* synthetic */ m0 j(long r1, String r3, String r4, String r5) throws UninitializedMessageException, JSONException {
        return m(r1, r3, r4, r5);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.b
    public /* bridge */ /* synthetic */ AntiGetPcidProxyHwResponse k(byte[] r1) throws UninitializedMessageException, IOException {
        return n(r1);
    }

    public AntiGetPcidProxyHwRequest m(long r4, String r6, String r7, String r8) throws UninitializedMessageException, JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("sdkver", "1.7.3.6-intl");
        r0.put("fin", Build.FINGERPRINT);
        r0.put(UserInfoKS.kvo_scene, r7);
        String r9 = r0.toString();
        AntiGetPcidProxyHwRequest.Builder r5 = AntiGetPcidProxyHwRequest.newBuilder().setBizName(r6).setUid(r4);
        byte[] r10 = this.h;
        if (r10 != null) goto L6;
        r10 = "".getBytes();
    L6:
        return r5.setSdkData(ByteString.copyFrom(r10)).setIp(0).setScene(r9).setClientVer(r8).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AntiGetPcidProxyHwResponse n(byte[] r2) throws UninitializedMessageException, IOException {
        return ((AntiGetPcidProxyHwResponse.Builder) AntiGetPcidProxyHwResponse.newBuilder().mergeFrom(r2)).build();
    }
}
