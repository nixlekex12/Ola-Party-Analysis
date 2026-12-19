package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.ProtobufEncoder;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
@Encodable
public abstract class ProtoEncoderDoNotUse {
    private static final ProtobufEncoder ENCODER = null;

    static {
        ENCODER = ProtobufEncoder.builder().configureWith(AutoProtoEncoderDoNotUseEncoder.CONFIG).build();
    }

    private ProtoEncoderDoNotUse() {
    }

    public static void encode(Object r1, OutputStream r2) throws IOException {
        ENCODER.encode(r1, r2);
    }

    public static byte[] encode(Object r1) {
        return ENCODER.encode(r1);
    }

    public abstract ClientMetrics getClientMetrics();
}
