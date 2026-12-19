package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserJoinedReq extends AndroidMessage<GetUserJoinedReq, Builder> {
    public static final ProtoAdapter<GetUserJoinedReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserJoinedReq> CREATOR = null;
    public static final Boolean DEFAULT_RETURN_COMMON_CHANNELS = null;
    public static final Boolean DEFAULT_RETURN_ROLES = null;
    public static final Integer DEFAULT_SORT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean return_common_channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean return_roles;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 1)
    public final CInfo selector;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer sort_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetUserJoinedReq, Builder> {
        public boolean return_common_channels;
        public boolean return_roles;
        public CInfo selector;
        public int sort_type;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserJoinedReq build() {
            return new GetUserJoinedReq(this.selector, Long.valueOf(this.uid), Boolean.valueOf(this.return_roles), Boolean.valueOf(this.return_common_channels), Integer.valueOf(this.sort_type), super.buildUnknownFields());
        }

        public Builder return_common_channels(Boolean r1) {
            this.return_common_channels = r1.booleanValue();
            return this;
        }

        public Builder return_roles(Boolean r1) {
            this.return_roles = r1.booleanValue();
            return this;
        }

        public Builder selector(CInfo r1) {
            this.selector = r1;
            return this;
        }

        public Builder sort_type(Integer r1) {
            this.sort_type = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserJoinedReq> r0 = ProtoAdapter.newMessageAdapter(GetUserJoinedReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_RETURN_ROLES = r1;
        DEFAULT_RETURN_COMMON_CHANNELS = r1;
        DEFAULT_SORT_TYPE = 0;
    }

    public GetUserJoinedReq(CInfo r8, Long r9, Boolean r10, Boolean r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetUserJoinedReq(CInfo r2, Long r3, Boolean r4, Boolean r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.selector = r2;
        this.uid = r3;
        this.return_roles = r4;
        this.return_common_channels = r5;
        this.sort_type = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserJoinedReq) == true) goto L8;
        return false;
    L8:
        GetUserJoinedReq r6 = (GetUserJoinedReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.selector, r6.selector) == false) goto L21;
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.return_roles, r6.return_roles) == false) goto L21;
        if (Internal.equals(this.return_common_channels, r6.return_common_channels) == false) goto L21;
        if (Internal.equals(this.sort_type, r6.sort_type) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        CInfo r2 = this.selector;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.return_roles;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.return_common_channels;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.sort_type;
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
        r0.selector = this.selector;
        r0.uid = this.uid.longValue();
        r0.return_roles = this.return_roles.booleanValue();
        r0.return_common_channels = this.return_common_channels.booleanValue();
        r0.sort_type = this.sort_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
