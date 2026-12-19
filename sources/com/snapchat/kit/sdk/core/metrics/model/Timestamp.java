package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class Timestamp extends Message<Timestamp, Builder> {
    public static final ProtoAdapter<Timestamp> ADAPTER = null;
    public static final Integer DEFAULT_NANOS = null;
    public static final Long DEFAULT_SECONDS = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer nanos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long seconds;

    public static final class Builder extends Message.Builder<Timestamp, Builder> {
        public Integer nanos;
        public Long seconds;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public Timestamp build() {
            return new Timestamp(this.seconds, this.nanos, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder nanos(Integer r1) {
            this.nanos = r1;
            return this;
        }

        public Builder seconds(Long r1) {
            this.seconds = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_Timestamp extends ProtoAdapter<Timestamp> {
        public ProtoAdapter_Timestamp() {
            super(FieldEncoding.LENGTH_DELIMITED, Timestamp.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Timestamp decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L12;
            if (r3 != 1) goto L8;
            r0.seconds(ProtoAdapter.INT64.decode(r7));
            goto L3
        L8:
            if (r3 != 2) goto L9;
            r0.nanos(ProtoAdapter.INT32.decode(r7));
            goto L3
        L9:
            FieldEncoding r4 = r7.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r7));
            goto L3
        L12:
            r7.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ Timestamp decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, Timestamp r5) throws IOException {
            ProtoAdapter.INT64.encodeWithTag(r4, 1, r5.seconds);
            ProtoAdapter.INT32.encodeWithTag(r4, 2, r5.nanos);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, Timestamp r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(Timestamp r5) {
            return (ProtoAdapter.INT64.encodedSizeWithTag(1, r5.seconds) + ProtoAdapter.INT32.encodedSizeWithTag(2, r5.nanos)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(Timestamp r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public Timestamp redact2(Timestamp r1) {
            Builder r2 = r1.newBuilder();
            r2.clearUnknownFields();
            return r2.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ Timestamp redact(Timestamp r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_Timestamp();
        DEFAULT_SECONDS = 0L;
        DEFAULT_NANOS = 0;
    }

    public Timestamp(Long r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public Timestamp(Long r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.seconds = r2;
        this.nanos = r3;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Timestamp) == true) goto L8;
        return false;
    L8:
        Timestamp r6 = (Timestamp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.seconds, r6.seconds) == false) goto L15;
        if (Internal.equals(this.nanos, r6.nanos) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.seconds;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.nanos;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.seconds = this.seconds;
        r0.nanos = this.nanos;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        if (this.seconds == null) goto L6;
        r0.append(", seconds=");
        r0.append(this.seconds);
    L6:
        if (this.nanos == null) goto L8;
        r0.append(", nanos=");
        r0.append(this.nanos);
    L8:
        StringBuilder r1 = r0.replace(0, 2, "Timestamp{");
        r1.append('}');
        return r1.toString();
    }
}
