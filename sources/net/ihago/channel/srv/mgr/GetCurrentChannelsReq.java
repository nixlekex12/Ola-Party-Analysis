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
public final class GetCurrentChannelsReq extends AndroidMessage<GetCurrentChannelsReq, Builder> {
    public static final ProtoAdapter<GetCurrentChannelsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetCurrentChannelsReq> CREATOR = null;
    public static final Boolean DEFAULT_ONLY_MEMBER = null;
    public static final Boolean DEFAULT_ONLY_PUBLIC = null;
    public static final Boolean DEFAULT_ONLY_ROOM = null;
    public static final Boolean DEFAULT_ONLY_UNLOCKED = null;
    public static final Boolean DEFAULT_RET_ONLINE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean only_member;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean only_public;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean only_room;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean only_unlocked;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean ret_online;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<GetCurrentChannelsReq, Builder> {
        public boolean only_member;
        public boolean only_public;
        public boolean only_room;
        public boolean only_unlocked;
        public boolean ret_online;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCurrentChannelsReq build() {
            return new GetCurrentChannelsReq(this.uids, Boolean.valueOf(this.only_public), Boolean.valueOf(this.only_unlocked), Boolean.valueOf(this.only_room), Boolean.valueOf(this.only_member), Boolean.valueOf(this.ret_online), super.buildUnknownFields());
        }

        public Builder only_member(Boolean r1) {
            this.only_member = r1.booleanValue();
            return this;
        }

        public Builder only_public(Boolean r1) {
            this.only_public = r1.booleanValue();
            return this;
        }

        public Builder only_room(Boolean r1) {
            this.only_room = r1.booleanValue();
            return this;
        }

        public Builder only_unlocked(Boolean r1) {
            this.only_unlocked = r1.booleanValue();
            return this;
        }

        public Builder ret_online(Boolean r1) {
            this.ret_online = r1.booleanValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCurrentChannelsReq> r0 = ProtoAdapter.newMessageAdapter(GetCurrentChannelsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ONLY_PUBLIC = r1;
        DEFAULT_ONLY_UNLOCKED = r1;
        DEFAULT_ONLY_ROOM = r1;
        DEFAULT_ONLY_MEMBER = r1;
        DEFAULT_RET_ONLINE = r1;
    }

    public GetCurrentChannelsReq(List<Long> r9, Boolean r10, Boolean r11, Boolean r12, Boolean r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetCurrentChannelsReq(List<Long> r2, Boolean r3, Boolean r4, Boolean r5, Boolean r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.only_public = r3;
        this.only_unlocked = r4;
        this.only_room = r5;
        this.only_member = r6;
        this.ret_online = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCurrentChannelsReq) == true) goto L8;
        return false;
    L8:
        GetCurrentChannelsReq r6 = (GetCurrentChannelsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L23;
        if (Internal.equals(this.only_public, r6.only_public) == false) goto L23;
        if (Internal.equals(this.only_unlocked, r6.only_unlocked) == false) goto L23;
        if (Internal.equals(this.only_room, r6.only_room) == false) goto L23;
        if (Internal.equals(this.only_member, r6.only_member) == false) goto L23;
        if (Internal.equals(this.ret_online, r6.ret_online) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        Boolean r2 = this.only_public;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.only_unlocked;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.only_room;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.only_member;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.ret_online;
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
        r0.uids = Internal.copyOf(this.uids);
        r0.only_public = this.only_public.booleanValue();
        r0.only_unlocked = this.only_unlocked.booleanValue();
        r0.only_room = this.only_room.booleanValue();
        r0.only_member = this.only_member.booleanValue();
        r0.ret_online = this.ret_online.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
