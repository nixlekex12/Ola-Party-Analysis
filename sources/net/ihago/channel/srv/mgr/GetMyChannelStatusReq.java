package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMyChannelStatusReq extends AndroidMessage<GetMyChannelStatusReq, Builder> {
    public static final ProtoAdapter<GetMyChannelStatusReq> ADAPTER = null;
    public static final Parcelable.Creator<GetMyChannelStatusReq> CREATOR = null;
    public static final Boolean DEFAULT_CONTAINS_MASTER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean contains_master;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<GetMyChannelStatusReq, Builder> {
        public boolean contains_master;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMyChannelStatusReq build() {
            return new GetMyChannelStatusReq(this.uids, Boolean.valueOf(this.contains_master), super.buildUnknownFields());
        }

        public Builder contains_master(Boolean r1) {
            this.contains_master = r1.booleanValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMyChannelStatusReq> r0 = ProtoAdapter.newMessageAdapter(GetMyChannelStatusReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CONTAINS_MASTER = Boolean.FALSE;
    }

    public GetMyChannelStatusReq(List<Long> r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetMyChannelStatusReq(List<Long> r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.contains_master = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMyChannelStatusReq) == true) goto L8;
        return false;
    L8:
        GetMyChannelStatusReq r6 = (GetMyChannelStatusReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L15;
        if (Internal.equals(this.contains_master, r6.contains_master) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        Boolean r2 = this.contains_master;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uids = Internal.copyOf(this.uids);
        r0.contains_master = this.contains_master.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
