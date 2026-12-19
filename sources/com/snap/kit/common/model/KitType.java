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
public final class KitType extends Message<KitType, Builder> {
    public static final ProtoAdapter<KitType> ADAPTER = null;
    private static final long serialVersionUID = 0;

    public static final class Builder extends Message.Builder<KitType, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public KitType build() {
            return new KitType(super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }
    }

    public static final enum Enum extends java.lang.Enum<Enum> implements WireEnum {
        private static final /* synthetic */ Enum[] $VALUES = null;
        public static final ProtoAdapter<Enum> ADAPTER = null;
        public static final Enum BITMOJI_KIT = null;
        public static final Enum CREATIVE_KIT = null;
        public static final Enum LOGIN_KIT = null;
        public static final Enum NONE = null;
        public static final Enum STORY_KIT = null;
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
            Enum r0 = new Enum("NONE", 0, 0);
            NONE = r0;
            Enum r1 = new Enum("LOGIN_KIT", 1, 1);
            LOGIN_KIT = r1;
            Enum r3 = new Enum("BITMOJI_KIT", 2, 2);
            BITMOJI_KIT = r3;
            Enum r5 = new Enum("CREATIVE_KIT", 3, 3);
            CREATIVE_KIT = r5;
            Enum r7 = new Enum("STORY_KIT", 4, 4);
            STORY_KIT = r7;
            $VALUES = new Enum[]{r0, r1, r3, r5, r7};
            ADAPTER = new ProtoAdapter_Enum();
        }

        private Enum(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static Enum fromValue(int r1) {
            if (r1 == 0) goto L22;
            if (r1 == 1) goto L20;
            if (r1 == 2) goto L18;
            if (r1 == 3) goto L16;
            if (r1 == 4) goto L14;
            return null;
        L14:
            return STORY_KIT;
        L16:
            return CREATIVE_KIT;
        L18:
            return BITMOJI_KIT;
        L20:
            return LOGIN_KIT;
        L22:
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

    private static final class ProtoAdapter_KitType extends ProtoAdapter<KitType> {
        public ProtoAdapter_KitType() {
            super(FieldEncoding.LENGTH_DELIMITED, KitType.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public KitType decode(ProtoReader r7) throws IOException {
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
        public /* bridge */ /* synthetic */ KitType decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r1, KitType r2) throws IOException {
            r1.writeBytes(r2.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, KitType r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(KitType r1) {
            return r1.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(KitType r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public KitType redact2(KitType r1) {
            Builder r2 = r1.newBuilder();
            r2.clearUnknownFields();
            return r2.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ KitType redact(KitType r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_KitType();
    }

    public KitType() {
        this(ByteString.EMPTY);
    }

    public KitType(ByteString r2) {
        super(ADAPTER, r2);
    }

    public boolean equals(Object r1) {
        return r1 instanceof KitType;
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
        StringBuilder r0 = new StringBuilder().replace(0, 2, "KitType{");
        r0.append('}');
        return r0.toString();
    }
}
