package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMembersReq extends AndroidMessage<GetMembersReq, Builder> {
    public static final ProtoAdapter<GetMembersReq> ADAPTER = null;
    public static final Parcelable.Creator<GetMembersReq> CREATOR = null;
    public static final String DEFAULT_FID = "";
    public static final Boolean DEFAULT_NO_ACTIVE = null;
    public static final Integer DEFAULT_SCORE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean no_active;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer score_type;

    public static final class Builder extends Message.Builder<GetMembersReq, Builder> {
        public String fid;
        public boolean no_active;
        public Page page;
        public int score_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMembersReq build() {
            return new GetMembersReq(this.fid, Integer.valueOf(this.score_type), Boolean.valueOf(this.no_active), this.page, super.buildUnknownFields());
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder no_active(Boolean r1) {
            this.no_active = r1.booleanValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder score_type(Integer r1) {
            this.score_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetMembersReq> r0 = ProtoAdapter.newMessageAdapter(GetMembersReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SCORE_TYPE = 0;
        DEFAULT_NO_ACTIVE = Boolean.FALSE;
    }

    public GetMembersReq(String r7, Integer r8, Boolean r9, Page r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetMembersReq(String r2, Integer r3, Boolean r4, Page r5, ByteString r6) {
        super(ADAPTER, r6);
        this.fid = r2;
        this.score_type = r3;
        this.no_active = r4;
        this.page = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMembersReq) == true) goto L8;
        return false;
    L8:
        GetMembersReq r6 = (GetMembersReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.fid, r6.fid) == false) goto L19;
        if (Internal.equals(this.score_type, r6.score_type) == false) goto L19;
        if (Internal.equals(this.no_active, r6.no_active) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.fid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.score_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.no_active;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Page r12 = this.page;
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
        r0.fid = this.fid;
        r0.score_type = this.score_type.intValue();
        r0.no_active = this.no_active.booleanValue();
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
