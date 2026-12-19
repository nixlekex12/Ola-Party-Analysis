package com.snap.kit.common.model;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireEnum;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class OsType extends Message<OsType, Builder> {
    public static final ProtoAdapter<OsType> ADAPTER = null;
    private static final long serialVersionUID = 0;

    public static final class Builder extends Message.Builder<OsType, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public OsType build() {
            return new OsType(super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }
    }

    public static final enum Enum extends java.lang.Enum<Enum> implements WireEnum {
        private static final /* synthetic */ Enum[] $VALUES = null;
        public static final ProtoAdapter<Enum> ADAPTER = null;
        public static final Enum ANDROID = null;
        public static final Enum IOS = null;
        public static final Enum NONE = null;
        public final String name;
        private final int value;

        private static final class ProtoAdapter_Enum extends EnumAdapter<Enum> {
            ProtoAdapter_Enum() {
                super(Enum.class);
            }

            @Override // com.squareup.wire.EnumAdapter
            protected Enum fromValue(int r1) {
                return Enum.fromValue(r1);
            }

            @Override // com.squareup.wire.EnumAdapter
            protected /* bridge */ /* synthetic */ WireEnum fromValue(int r1) {
                return fromValue(r1);
            }
        }

        static {
            Enum r0 = new Enum("NONE", 0, 0, "None");
            NONE = r0;
            Enum r1 = new Enum("IOS", 1, 1, "iOS");
            IOS = r1;
            Enum r3 = new Enum("ANDROID", 2, 2, "Android");
            ANDROID = r3;
            $VALUES = new Enum[]{r0, r1, r3};
            ADAPTER = new ProtoAdapter_Enum();
        }

        private Enum(String r1, int r2, int r3, String r4) {
            super(r1, r2);
            this.value = r3;
            this.name = r4;
        }

        public static Enum fromValue(int r1) {
            if (r1 == 0) goto L14;
            if (r1 == 1) goto L12;
            if (r1 == 2) goto L10;
            return null;
        L10:
            return ANDROID;
        L12:
            return IOS;
        L14:
            return NONE;
        }

        public static Enum valueOf(String r1) {
            return (Enum) java.lang.Enum.valueOf(Enum.class, r1);
        }

        public static Enum[] values() {
            return (Enum[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    private static final class ProtoAdapter_OsType extends ProtoAdapter<OsType> {
        public ProtoAdapter_OsType() {
            super(FieldEncoding.LENGTH_DELIMITED, OsType.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public OsType decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L6;
            FieldEncoding r4 = r7.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r7));
            goto L3
        L6:
            r7.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ OsType decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r1, OsType r2) throws IOException {
            r1.writeBytes(r2.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, OsType r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(OsType r1) {
            return r1.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(OsType r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public OsType redact2(OsType r1) {
            Builder r2 = r1.newBuilder();
            r2.clearUnknownFields();
            return r2.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ OsType redact(OsType r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_OsType();
    }

    public OsType() {
        this(ByteString.EMPTY);
    }

    public OsType(ByteString r2) {
        super(ADAPTER, r2);
    }

    public boolean equals(Object r1) {
        return r1 instanceof OsType;
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder r0 = new StringBuilder().replace(0, 2, "OsType{");
        r0.append('}');
        return r0.toString();
    }
}
