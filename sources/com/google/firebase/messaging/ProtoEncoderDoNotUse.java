package com.google.firebase.messaging;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.ProtobufEncoder;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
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

    public abstract MessagingClientEventExtension getMessagingClientEventExtension();
}
