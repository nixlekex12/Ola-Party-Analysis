package net.ihago.channel.srv.secretcall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SecretCallNotify extends AndroidMessage<SecretCallNotify, Builder> {
    public static final ProtoAdapter<SecretCallNotify> ADAPTER = null;
    public static final Parcelable.Creator<SecretCallNotify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.secretcall.EndCallNotify#ADAPTER", tag = 12)
    public final EndCallNotify end_call_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.channel.srv.secretcall.MakePublicInfoNotify#ADAPTER", tag = 11)
    public final MakePublicInfoNotify make_public_info_notify;

    @WireField(adapter = "net.ihago.channel.srv.secretcall.MatchNotify#ADAPTER", tag = 10)
    public final MatchNotify match_notify;

    @WireField(adapter = "net.ihago.channel.srv.secretcall.OpTalkingTimeoutNotify#ADAPTER", tag = 13)
    public final OpTalkingTimeoutNotify opTalkingTimeOutNotify;

    @WireField(adapter = "net.ihago.channel.srv.secretcall.SecretTalkingInviteNotify#ADAPTER", tag = 14)
    public final SecretTalkingInviteNotify secretTalkingInviteNotify;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<SecretCallNotify, Builder> {
        public EndCallNotify end_call_notify;
        public Header header;
        public MakePublicInfoNotify make_public_info_notify;
        public MatchNotify match_notify;
        public OpTalkingTimeoutNotify opTalkingTimeOutNotify;
        public SecretTalkingInviteNotify secretTalkingInviteNotify;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SecretCallNotify build() {
            return new SecretCallNotify(this.header, Integer.valueOf(this.uri), this.match_notify, this.make_public_info_notify, this.end_call_notify, this.opTalkingTimeOutNotify, this.secretTalkingInviteNotify, super.buildUnknownFields());
        }

        public Builder end_call_notify(EndCallNotify r1) {
            this.end_call_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder make_public_info_notify(MakePublicInfoNotify r1) {
            this.make_public_info_notify = r1;
            return this;
        }

        public Builder match_notify(MatchNotify r1) {
            this.match_notify = r1;
            return this;
        }

        public Builder opTalkingTimeOutNotify(OpTalkingTimeoutNotify r1) {
            this.opTalkingTimeOutNotify = r1;
            return this;
        }

        public Builder secretTalkingInviteNotify(SecretTalkingInviteNotify r1) {
            this.secretTalkingInviteNotify = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SecretCallNotify> r0 = ProtoAdapter.newMessageAdapter(SecretCallNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public SecretCallNotify(Header r10, Integer r11, MatchNotify r12, MakePublicInfoNotify r13, EndCallNotify r14, OpTalkingTimeoutNotify r15, SecretTalkingInviteNotify r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public SecretCallNotify(Header r2, Integer r3, MatchNotify r4, MakePublicInfoNotify r5, EndCallNotify r6, OpTalkingTimeoutNotify r7, SecretTalkingInviteNotify r8, ByteString r9) {
        super(ADAPTER, r9);
        this.header = r2;
        this.uri = r3;
        this.match_notify = r4;
        this.make_public_info_notify = r5;
        this.end_call_notify = r6;
        this.opTalkingTimeOutNotify = r7;
        this.secretTalkingInviteNotify = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SecretCallNotify) == true) goto L8;
        return false;
    L8:
        SecretCallNotify r6 = (SecretCallNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L25;
        if (Internal.equals(this.uri, r6.uri) == false) goto L25;
        if (Internal.equals(this.match_notify, r6.match_notify) == false) goto L25;
        if (Internal.equals(this.make_public_info_notify, r6.make_public_info_notify) == false) goto L25;
        if (Internal.equals(this.end_call_notify, r6.end_call_notify) == false) goto L25;
        if (Internal.equals(this.opTalkingTimeOutNotify, r6.opTalkingTimeOutNotify) == false) goto L25;
        if (Internal.equals(this.secretTalkingInviteNotify, r6.secretTalkingInviteNotify) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        MatchNotify r9 = this.match_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        MakePublicInfoNotify r12 = this.make_public_info_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        EndCallNotify r15 = this.end_call_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        OpTalkingTimeoutNotify r18 = this.opTalkingTimeOutNotify;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        SecretTalkingInviteNotify r21 = this.secretTalkingInviteNotify;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.match_notify = this.match_notify;
        r0.make_public_info_notify = this.make_public_info_notify;
        r0.end_call_notify = this.end_call_notify;
        r0.opTalkingTimeOutNotify = this.opTalkingTimeOutNotify;
        r0.secretTalkingInviteNotify = this.secretTalkingInviteNotify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
