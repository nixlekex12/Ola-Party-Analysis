package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PullNoticeChannelListReq extends AndroidMessage<PullNoticeChannelListReq, Builder> {
    public static final ProtoAdapter<PullNoticeChannelListReq> ADAPTER = null;
    public static final Parcelable.Creator<PullNoticeChannelListReq> CREATOR = null;
    public static final String DEFAULT_AB_VAL = "";
    public static final Integer DEFAULT_LIMIT = null;
    public static final Boolean DEFAULT_NEED_FRIENDS = null;
    public static final Boolean DEFAULT_PULL_NOT_ONSHOW = null;
    public static final Integer DEFAULT_SOURCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String ab_val;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean need_friends;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean pull_not_onshow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 17)
    public final Integer source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<PullNoticeChannelListReq, Builder> {
        public String ab_val;
        public int limit;
        public boolean need_friends;
        public boolean pull_not_onshow;
        public int source;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        public Builder ab_val(String r1) {
            this.ab_val = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullNoticeChannelListReq build() {
            return new PullNoticeChannelListReq(this.uids, Integer.valueOf(this.limit), Boolean.valueOf(this.need_friends), Boolean.valueOf(this.pull_not_onshow), this.ab_val, Integer.valueOf(this.source), super.buildUnknownFields());
        }

        public Builder limit(Integer r1) {
            this.limit = r1.intValue();
            return this;
        }

        public Builder need_friends(Boolean r1) {
            this.need_friends = r1.booleanValue();
            return this;
        }

        public Builder pull_not_onshow(Boolean r1) {
            this.pull_not_onshow = r1.booleanValue();
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullNoticeChannelListReq> r0 = ProtoAdapter.newMessageAdapter(PullNoticeChannelListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_NEED_FRIENDS = r1;
        DEFAULT_PULL_NOT_ONSHOW = r1;
        DEFAULT_SOURCE = 0;
    }

    public PullNoticeChannelListReq(List<Long> r9, Integer r10, Boolean r11, Boolean r12, String r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public PullNoticeChannelListReq(List<Long> r2, Integer r3, Boolean r4, Boolean r5, String r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.limit = r3;
        this.need_friends = r4;
        this.pull_not_onshow = r5;
        this.ab_val = r6;
        this.source = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullNoticeChannelListReq) == true) goto L8;
        return false;
    L8:
        PullNoticeChannelListReq r6 = (PullNoticeChannelListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L23;
        if (Internal.equals(this.limit, r6.limit) == false) goto L23;
        if (Internal.equals(this.need_friends, r6.need_friends) == false) goto L23;
        if (Internal.equals(this.pull_not_onshow, r6.pull_not_onshow) == false) goto L23;
        if (Internal.equals(this.ab_val, r6.ab_val) == false) goto L23;
        if (Internal.equals(this.source, r6.source) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        Integer r2 = this.limit;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.need_friends;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.pull_not_onshow;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.ab_val;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.source;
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
        r0.limit = this.limit.intValue();
        r0.need_friends = this.need_friends.booleanValue();
        r0.pull_not_onshow = this.pull_not_onshow.booleanValue();
        r0.ab_val = this.ab_val;
        r0.source = this.source.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
