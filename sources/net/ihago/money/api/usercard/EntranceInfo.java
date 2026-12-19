package net.ihago.money.api.usercard;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EntranceInfo extends AndroidMessage<EntranceInfo, Builder> {
    public static final ProtoAdapter<EntranceInfo> ADAPTER = null;
    public static final Parcelable.Creator<EntranceInfo> CREATOR = null;
    public static final Integer DEFAULT_CARD_TYPE = null;
    public static final String DEFAULT_DESC = "";
    public static final String DEFAULT_GUEST_JUMP_URL = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_LEFT_ICON_URL = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_RIGHT_ICON_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer card_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 101)
    public final String guest_jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String left_icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String right_icon_url;

    public static final class Builder extends Message.Builder<EntranceInfo, Builder> {
        public int card_type;
        public String desc;
        public String guest_jump_url;
        public String jump_url;
        public String left_icon_url;
        public String name;
        public String right_icon_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EntranceInfo build() {
            return new EntranceInfo(Integer.valueOf(this.card_type), this.name, this.left_icon_url, this.right_icon_url, this.desc, this.jump_url, this.guest_jump_url, super.buildUnknownFields());
        }

        public Builder card_type(Integer r1) {
            this.card_type = r1.intValue();
            return this;
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder guest_jump_url(String r1) {
            this.guest_jump_url = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder left_icon_url(String r1) {
            this.left_icon_url = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder right_icon_url(String r1) {
            this.right_icon_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<EntranceInfo> r0 = ProtoAdapter.newMessageAdapter(EntranceInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CARD_TYPE = 0;
    }

    public EntranceInfo(Integer r10, String r11, String r12, String r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public EntranceInfo(Integer r2, String r3, String r4, String r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.card_type = r2;
        this.name = r3;
        this.left_icon_url = r4;
        this.right_icon_url = r5;
        this.desc = r6;
        this.jump_url = r7;
        this.guest_jump_url = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EntranceInfo) == true) goto L8;
        return false;
    L8:
        EntranceInfo r6 = (EntranceInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.card_type, r6.card_type) == false) goto L25;
        if (Internal.equals(this.name, r6.name) == false) goto L25;
        if (Internal.equals(this.left_icon_url, r6.left_icon_url) == false) goto L25;
        if (Internal.equals(this.right_icon_url, r6.right_icon_url) == false) goto L25;
        if (Internal.equals(this.desc, r6.desc) == false) goto L25;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L25;
        if (Internal.equals(this.guest_jump_url, r6.guest_jump_url) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.card_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.left_icon_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.right_icon_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.desc;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.jump_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.guest_jump_url;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.card_type = this.card_type.intValue();
        r0.name = this.name;
        r0.left_icon_url = this.left_icon_url;
        r0.right_icon_url = this.right_icon_url;
        r0.desc = this.desc;
        r0.jump_url = this.jump_url;
        r0.guest_jump_url = this.guest_jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
