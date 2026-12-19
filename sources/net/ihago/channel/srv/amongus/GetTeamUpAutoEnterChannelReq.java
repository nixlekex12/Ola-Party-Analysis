package net.ihago.channel.srv.amongus;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTeamUpAutoEnterChannelReq extends AndroidMessage<GetTeamUpAutoEnterChannelReq, Builder> {
    public static final ProtoAdapter<GetTeamUpAutoEnterChannelReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTeamUpAutoEnterChannelReq> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final Boolean DEFAULT_IGNORE_FILTER = null;
    public static final Boolean DEFAULT_NOT_JOIN_APPLY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean ignore_filter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean not_join_apply;

    public static final class Builder extends Message.Builder<GetTeamUpAutoEnterChannelReq, Builder> {
        public String gid;
        public boolean ignore_filter;
        public boolean not_join_apply;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTeamUpAutoEnterChannelReq build() {
            return new GetTeamUpAutoEnterChannelReq(this.gid, Boolean.valueOf(this.ignore_filter), Boolean.valueOf(this.not_join_apply), super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder ignore_filter(Boolean r1) {
            this.ignore_filter = r1.booleanValue();
            return this;
        }

        public Builder not_join_apply(Boolean r1) {
            this.not_join_apply = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetTeamUpAutoEnterChannelReq> r0 = ProtoAdapter.newMessageAdapter(GetTeamUpAutoEnterChannelReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IGNORE_FILTER = r1;
        DEFAULT_NOT_JOIN_APPLY = r1;
    }

    public GetTeamUpAutoEnterChannelReq(String r2, Boolean r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetTeamUpAutoEnterChannelReq(String r2, Boolean r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.gid = r2;
        this.ignore_filter = r3;
        this.not_join_apply = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTeamUpAutoEnterChannelReq) == true) goto L8;
        return false;
    L8:
        GetTeamUpAutoEnterChannelReq r6 = (GetTeamUpAutoEnterChannelReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L17;
        if (Internal.equals(this.ignore_filter, r6.ignore_filter) == false) goto L17;
        if (Internal.equals(this.not_join_apply, r6.not_join_apply) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.ignore_filter;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.not_join_apply;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gid = this.gid;
        r0.ignore_filter = this.ignore_filter.booleanValue();
        r0.not_join_apply = this.not_join_apply.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
