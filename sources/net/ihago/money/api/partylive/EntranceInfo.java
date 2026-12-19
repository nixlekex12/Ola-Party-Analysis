package net.ihago.money.api.partylive;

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
    public static final Integer DEFAULT_BG_TYPE = null;
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_ICON_MSG = "";
    public static final Boolean DEFAULT_IS_OPEN = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_MSG = "";
    public static final String DEFAULT_ROOM_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer bg_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String icon_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String room_id;

    public static final class Builder extends Message.Builder<EntranceInfo, Builder> {
        public int bg_type;
        public String icon;
        public String icon_msg;
        public boolean is_open;
        public String jump_url;
        public String msg;
        public String room_id;

        public Builder() {
        }

        public Builder bg_type(Integer r1) {
            this.bg_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EntranceInfo build() {
            return new EntranceInfo(Boolean.valueOf(this.is_open), this.room_id, this.jump_url, this.msg, this.icon, this.icon_msg, Integer.valueOf(this.bg_type), super.buildUnknownFields());
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder icon_msg(String r1) {
            this.icon_msg = r1;
            return this;
        }

        public Builder is_open(Boolean r1) {
            this.is_open = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<EntranceInfo> r0 = ProtoAdapter.newMessageAdapter(EntranceInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_OPEN = Boolean.FALSE;
        DEFAULT_BG_TYPE = 0;
    }

    public EntranceInfo(Boolean r10, String r11, String r12, String r13, String r14, String r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public EntranceInfo(Boolean r2, String r3, String r4, String r5, String r6, String r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.is_open = r2;
        this.room_id = r3;
        this.jump_url = r4;
        this.msg = r5;
        this.icon = r6;
        this.icon_msg = r7;
        this.bg_type = r8;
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
        if (Internal.equals(this.is_open, r6.is_open) == false) goto L25;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L25;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L25;
        if (Internal.equals(this.msg, r6.msg) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        if (Internal.equals(this.icon_msg, r6.icon_msg) == false) goto L25;
        if (Internal.equals(this.bg_type, r6.bg_type) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_open;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.room_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.jump_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.msg;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.icon;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.icon_msg;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.bg_type;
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
        r0.is_open = this.is_open.booleanValue();
        r0.room_id = this.room_id;
        r0.jump_url = this.jump_url;
        r0.msg = this.msg;
        r0.icon = this.icon;
        r0.icon_msg = this.icon_msg;
        r0.bg_type = this.bg_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
