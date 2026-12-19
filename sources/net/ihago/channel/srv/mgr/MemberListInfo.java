package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.ChannelMember;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.online.srv.online.OnlineStatus;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MemberListInfo extends AndroidMessage<MemberListInfo, Builder> {
    public static final ProtoAdapter<MemberListInfo> ADAPTER = null;
    public static final Parcelable.Creator<MemberListInfo> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_VER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "biz.ChannelMember#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ChannelMember> members;

    @WireField(adapter = "net.ihago.online.srv.online.OnlineStatus#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<OnlineStatus> party_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long ver;

    public static final class Builder extends Message.Builder<MemberListInfo, Builder> {
        public String cid;
        public List<ChannelMember> members;
        public List<OnlineStatus> party_status;
        public long ver;

        public Builder() {
            this.members = Internal.newMutableList();
            this.party_status = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MemberListInfo build() {
            return new MemberListInfo(this.cid, this.members, this.party_status, Long.valueOf(this.ver), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder members(List<ChannelMember> r1) {
            Internal.checkElementsNotNull(r1);
            this.members = r1;
            return this;
        }

        public Builder party_status(List<OnlineStatus> r1) {
            Internal.checkElementsNotNull(r1);
            this.party_status = r1;
            return this;
        }

        public Builder ver(Long r3) {
            this.ver = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MemberListInfo> r0 = ProtoAdapter.newMessageAdapter(MemberListInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VER = 0L;
    }

    public MemberListInfo(String r7, List<ChannelMember> r8, List<OnlineStatus> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public MemberListInfo(String r2, List<ChannelMember> r3, List<OnlineStatus> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cid = r2;
        this.members = Internal.immutableCopyOf("members", r3);
        this.party_status = Internal.immutableCopyOf("party_status", r4);
        this.ver = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MemberListInfo) == true) goto L8;
        return false;
    L8:
        MemberListInfo r6 = (MemberListInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (this.members.equals(r6.members) == false) goto L19;
        if (this.party_status.equals(r6.party_status) == false) goto L19;
        if (Internal.equals(this.ver, r6.ver) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.members.hashCode()) * 37) + this.party_status.hashCode()) * 37;
        Long r6 = this.ver;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.members = Internal.copyOf(this.members);
        r0.party_status = Internal.copyOf(this.party_status);
        r0.ver = this.ver.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
