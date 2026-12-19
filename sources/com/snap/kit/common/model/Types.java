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
public final class Types extends Message<Types, Builder> {
    public static final ProtoAdapter<Types> ADAPTER = null;
    private static final long serialVersionUID = 0;

    public static final class Builder extends Message.Builder<Types, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public Types build() {
            return new Types(super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }
    }

    private static final class ProtoAdapter_Types extends ProtoAdapter<Types> {
        public ProtoAdapter_Types() {
            super(FieldEncoding.LENGTH_DELIMITED, Types.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Types decode(ProtoReader r7) throws IOException {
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
        public /* bridge */ /* synthetic */ Types decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r1, Types r2) throws IOException {
            r1.writeBytes(r2.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, Types r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(Types r1) {
            return r1.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(Types r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public Types redact2(Types r1) {
            Builder r2 = r1.newBuilder();
            r2.clearUnknownFields();
            return r2.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ Types redact(Types r1) {
            return redact2(r1);
        }
    }

    public static final enum Trilean extends Enum<Trilean> implements WireEnum {
        private static final /* synthetic */ Trilean[] $VALUES = null;
        public static final ProtoAdapter<Trilean> ADAPTER = null;
        public static final Trilean FALSE = null;
        public static final Trilean NONE = null;
        public static final Trilean TRUE = null;
        private final int value;

        private static final class ProtoAdapter_Trilean extends EnumAdapter<Trilean> {
            ProtoAdapter_Trilean() {
                super(Trilean.class);
            }

            @Override // com.squareup.wire.EnumAdapter
            protected Trilean fromValue(int r1) {
                return Trilean.fromValue(r1);
            }

            @Override // com.squareup.wire.EnumAdapter
            protected /* bridge */ /* synthetic */ WireEnum fromValue(int r1) {
                return fromValue(r1);
            }
        }

        static {
            Trilean r0 = new Trilean("NONE", 0, 0);
            NONE = r0;
            Trilean r1 = new Trilean("FALSE", 1, 1);
            FALSE = r1;
            Trilean r3 = new Trilean("TRUE", 2, 2);
            TRUE = r3;
            $VALUES = new Trilean[]{r0, r1, r3};
            ADAPTER = new ProtoAdapter_Trilean();
        }

        private Trilean(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static Trilean fromValue(int r1) {
            if (r1 == 0) goto L14;
            if (r1 == 1) goto L12;
            if (r1 == 2) goto L10;
            return null;
        L10:
            return TRUE;
        L12:
            return FALSE;
        L14:
            return NONE;
        }

        public static Trilean valueOf(String r1) {
            return (Trilean) Enum.valueOf(Trilean.class, r1);
        }

        public static Trilean[] values() {
            return (Trilean[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ADAPTER = new ProtoAdapter_Types();
    }

    public Types() {
        this(ByteString.EMPTY);
    }

    public Types(ByteString r2) {
        super(ADAPTER, r2);
    }

    public boolean equals(Object r1) {
        return r1 instanceof Types;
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
        StringBuilder r0 = new StringBuilder().replace(0, 2, "Types{");
        r0.append('}');
        return r0.toString();
    }
}
