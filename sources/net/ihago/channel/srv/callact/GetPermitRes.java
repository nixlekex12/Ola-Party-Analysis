package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPermitRes extends AndroidMessage<GetPermitRes, Builder> {
    public static final ProtoAdapter<GetPermitRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPermitRes> CREATOR = null;
    public static final Boolean DEFAULT_CAN_CREATE = null;
    public static final Boolean DEFAULT_CAN_SET_AWARD = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_SHOW_ENTRY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean can_create;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean can_set_award;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String cid;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean show_entry;

    public static final class Builder extends Message.Builder<GetPermitRes, Builder> {
        public boolean can_create;
        public boolean can_set_award;
        public String cid;
        public Result result;
        public boolean show_entry;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPermitRes build() {
            return new GetPermitRes(this.result, Boolean.valueOf(this.show_entry), Boolean.valueOf(this.can_create), this.cid, Boolean.valueOf(this.can_set_award), super.buildUnknownFields());
        }

        public Builder can_create(Boolean r1) {
            this.can_create = r1.booleanValue();
            return this;
        }

        public Builder can_set_award(Boolean r1) {
            this.can_set_award = r1.booleanValue();
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show_entry(Boolean r1) {
            this.show_entry = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetPermitRes> r0 = ProtoAdapter.newMessageAdapter(GetPermitRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_SHOW_ENTRY = r1;
        DEFAULT_CAN_CREATE = r1;
        DEFAULT_CAN_SET_AWARD = r1;
    }

    public GetPermitRes(Result r8, Boolean r9, Boolean r10, String r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetPermitRes(Result r2, Boolean r3, Boolean r4, String r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.show_entry = r3;
        this.can_create = r4;
        this.cid = r5;
        this.can_set_award = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPermitRes) == true) goto L8;
        return false;
    L8:
        GetPermitRes r6 = (GetPermitRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.show_entry, r6.show_entry) == false) goto L21;
        if (Internal.equals(this.can_create, r6.can_create) == false) goto L21;
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.can_set_award, r6.can_set_award) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.show_entry;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.can_create;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.can_set_award;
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
        r0.result = this.result;
        r0.show_entry = this.show_entry.booleanValue();
        r0.can_create = this.can_create.booleanValue();
        r0.cid = this.cid;
        r0.can_set_award = this.can_set_award.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
