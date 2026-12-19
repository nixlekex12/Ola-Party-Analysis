package net.ihago.channel.srv.follow;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChannelFollowInfo extends AndroidMessage<ChannelFollowInfo, Builder> {
    public static final ProtoAdapter<ChannelFollowInfo> ADAPTER = null;
    public static final Parcelable.Creator<ChannelFollowInfo> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_FTIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String cid;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 1)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long ftime;

    public static final class Builder extends Message.Builder<ChannelFollowInfo, Builder> {
        public String cid;
        public CInfo cinfo;
        public long ftime;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelFollowInfo build() {
            return new ChannelFollowInfo(this.cid, Long.valueOf(this.ftime), this.cinfo, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder ftime(Long r3) {
            this.ftime = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelFollowInfo> r0 = ProtoAdapter.newMessageAdapter(ChannelFollowInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FTIME = 0L;
    }

    public ChannelFollowInfo(String r2, Long r3, CInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ChannelFollowInfo(String r2, Long r3, CInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.cid = r2;
        this.ftime = r3;
        this.cinfo = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelFollowInfo) == true) goto L8;
        return false;
    L8:
        ChannelFollowInfo r6 = (ChannelFollowInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L17;
        if (Internal.equals(this.ftime, r6.ftime) == false) goto L17;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.ftime;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CInfo r9 = this.cinfo;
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
        r0.cid = this.cid;
        r0.ftime = this.ftime.longValue();
        r0.cinfo = this.cinfo;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
