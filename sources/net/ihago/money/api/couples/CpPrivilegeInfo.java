package net.ihago.money.api.couples;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CpPrivilegeInfo extends AndroidMessage<CpPrivilegeInfo, Builder> {
    public static final ProtoAdapter<CpPrivilegeInfo> ADAPTER = null;
    public static final Parcelable.Creator<CpPrivilegeInfo> CREATOR = null;
    public static final Long DEFAULT_GIFT_ID = null;
    public static final String DEFAULT_GUIDE_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo cp_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long gift_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String guide_text;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo other_cp_info;

    public static final class Builder extends Message.Builder<CpPrivilegeInfo, Builder> {
        public UserInfo cp_info;
        public long gift_id;
        public String guide_text;
        public UserInfo other_cp_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CpPrivilegeInfo build() {
            return new CpPrivilegeInfo(this.cp_info, this.other_cp_info, Long.valueOf(this.gift_id), this.guide_text, super.buildUnknownFields());
        }

        public Builder cp_info(UserInfo r1) {
            this.cp_info = r1;
            return this;
        }

        public Builder gift_id(Long r3) {
            this.gift_id = r3.longValue();
            return this;
        }

        public Builder guide_text(String r1) {
            this.guide_text = r1;
            return this;
        }

        public Builder other_cp_info(UserInfo r1) {
            this.other_cp_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CpPrivilegeInfo> r0 = ProtoAdapter.newMessageAdapter(CpPrivilegeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_ID = 0L;
    }

    public CpPrivilegeInfo(UserInfo r7, UserInfo r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public CpPrivilegeInfo(UserInfo r2, UserInfo r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cp_info = r2;
        this.other_cp_info = r3;
        this.gift_id = r4;
        this.guide_text = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CpPrivilegeInfo) == true) goto L8;
        return false;
    L8:
        CpPrivilegeInfo r6 = (CpPrivilegeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cp_info, r6.cp_info) == false) goto L19;
        if (Internal.equals(this.other_cp_info, r6.other_cp_info) == false) goto L19;
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L19;
        if (Internal.equals(this.guide_text, r6.guide_text) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.cp_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.other_cp_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.gift_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.guide_text;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cp_info = this.cp_info;
        r0.other_cp_info = this.other_cp_info;
        r0.gift_id = this.gift_id.longValue();
        r0.guide_text = this.guide_text;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
