package net.ihago.ymicro.srv.fmgrowup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FmOfficialAttestationTag extends AndroidMessage<FmOfficialAttestationTag, Builder> {
    public static final ProtoAdapter<FmOfficialAttestationTag> ADAPTER = null;
    public static final Parcelable.Creator<FmOfficialAttestationTag> CREATOR = null;
    public static final Integer DEFAULT_ATTESTATION_TYPE = null;
    public static final Boolean DEFAULT_IS_OFFICAL_VALID = null;
    public static final String DEFAULT_TAG_FOR_AVATAR = "";
    public static final String DEFAULT_TAG_ICON = "";
    public static final String DEFAULT_TAG_TAIL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer attestation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_offical_valid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String tag_for_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String tag_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String tag_tail;

    public static final class Builder extends Message.Builder<FmOfficialAttestationTag, Builder> {
        public int attestation_type;
        public boolean is_offical_valid;
        public String tag_for_avatar;
        public String tag_icon;
        public String tag_tail;

        public Builder() {
        }

        public Builder attestation_type(Integer r1) {
            this.attestation_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FmOfficialAttestationTag build() {
            return new FmOfficialAttestationTag(Boolean.valueOf(this.is_offical_valid), Integer.valueOf(this.attestation_type), this.tag_icon, this.tag_for_avatar, this.tag_tail, super.buildUnknownFields());
        }

        public Builder is_offical_valid(Boolean r1) {
            this.is_offical_valid = r1.booleanValue();
            return this;
        }

        public Builder tag_for_avatar(String r1) {
            this.tag_for_avatar = r1;
            return this;
        }

        public Builder tag_icon(String r1) {
            this.tag_icon = r1;
            return this;
        }

        public Builder tag_tail(String r1) {
            this.tag_tail = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FmOfficialAttestationTag> r0 = ProtoAdapter.newMessageAdapter(FmOfficialAttestationTag.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_OFFICAL_VALID = Boolean.FALSE;
        DEFAULT_ATTESTATION_TYPE = 0;
    }

    public FmOfficialAttestationTag(Boolean r8, Integer r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public FmOfficialAttestationTag(Boolean r2, Integer r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.is_offical_valid = r2;
        this.attestation_type = r3;
        this.tag_icon = r4;
        this.tag_for_avatar = r5;
        this.tag_tail = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FmOfficialAttestationTag) == true) goto L8;
        return false;
    L8:
        FmOfficialAttestationTag r6 = (FmOfficialAttestationTag) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.is_offical_valid, r6.is_offical_valid) == false) goto L21;
        if (Internal.equals(this.attestation_type, r6.attestation_type) == false) goto L21;
        if (Internal.equals(this.tag_icon, r6.tag_icon) == false) goto L21;
        if (Internal.equals(this.tag_for_avatar, r6.tag_for_avatar) == false) goto L21;
        if (Internal.equals(this.tag_tail, r6.tag_tail) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_offical_valid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.attestation_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.tag_icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.tag_for_avatar;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.tag_tail;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.is_offical_valid = this.is_offical_valid.booleanValue();
        r0.attestation_type = this.attestation_type.intValue();
        r0.tag_icon = this.tag_icon;
        r0.tag_for_avatar = this.tag_for_avatar;
        r0.tag_tail = this.tag_tail;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
