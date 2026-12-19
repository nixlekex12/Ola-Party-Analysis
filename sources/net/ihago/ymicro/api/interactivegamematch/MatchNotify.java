package net.ihago.ymicro.api.interactivegamematch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchNotify extends AndroidMessage<MatchNotify, Builder> {
    public static final ProtoAdapter<MatchNotify> ADAPTER = null;
    public static final Parcelable.Creator<MatchNotify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.api.interactivegamematch.AcceptNotify#ADAPTER", tag = 12)
    public final AcceptNotify accept;

    @WireField(adapter = "net.ihago.ymicro.api.interactivegamematch.CancelInviteNotify#ADAPTER", tag = 11)
    public final CancelInviteNotify cancel;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.ymicro.api.interactivegamematch.InviteNotify#ADAPTER", tag = 10)
    public final InviteNotify invite;

    @WireField(adapter = "net.ihago.ymicro.api.interactivegamematch.RandomMatchNotify#ADAPTER", tag = 14)
    public final RandomMatchNotify random_match;

    @WireField(adapter = "net.ihago.ymicro.api.interactivegamematch.RejectNotify#ADAPTER", tag = 13)
    public final RejectNotify reject;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> uris;

    public static final class Builder extends Message.Builder<MatchNotify, Builder> {
        public AcceptNotify accept;
        public CancelInviteNotify cancel;
        public Header header;
        public InviteNotify invite;
        public RandomMatchNotify random_match;
        public RejectNotify reject;
        public int uri;
        public List<Integer> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        public Builder accept(AcceptNotify r1) {
            this.accept = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchNotify build() {
            return new MatchNotify(this.header, Integer.valueOf(this.uri), this.uris, this.invite, this.cancel, this.accept, this.reject, this.random_match, super.buildUnknownFields());
        }

        public Builder cancel(CancelInviteNotify r1) {
            this.cancel = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder invite(InviteNotify r1) {
            this.invite = r1;
            return this;
        }

        public Builder random_match(RandomMatchNotify r1) {
            this.random_match = r1;
            return this;
        }

        public Builder reject(RejectNotify r1) {
            this.reject = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MatchNotify> r0 = ProtoAdapter.newMessageAdapter(MatchNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public MatchNotify(Header r11, Integer r12, List<Integer> r13, InviteNotify r14, CancelInviteNotify r15, AcceptNotify r16, RejectNotify r17, RandomMatchNotify r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public MatchNotify(Header r2, Integer r3, List<Integer> r4, InviteNotify r5, CancelInviteNotify r6, AcceptNotify r7, RejectNotify r8, RandomMatchNotify r9, ByteString r10) {
        super(ADAPTER, r10);
        this.header = r2;
        this.uri = r3;
        this.uris = Internal.immutableCopyOf("uris", r4);
        this.invite = r5;
        this.cancel = r6;
        this.accept = r7;
        this.reject = r8;
        this.random_match = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchNotify) == true) goto L8;
        return false;
    L8:
        MatchNotify r6 = (MatchNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L27;
        if (Internal.equals(this.uri, r6.uri) == false) goto L27;
        if (this.uris.equals(r6.uris) == false) goto L27;
        if (Internal.equals(this.invite, r6.invite) == false) goto L27;
        if (Internal.equals(this.cancel, r6.cancel) == false) goto L27;
        if (Internal.equals(this.accept, r6.accept) == false) goto L27;
        if (Internal.equals(this.reject, r6.reject) == false) goto L27;
        if (Internal.equals(this.random_match, r6.random_match) == false) goto L27;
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
        int r8 = (((r5 + r7) * 37) + this.uris.hashCode()) * 37;
        InviteNotify r9 = this.invite;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        CancelInviteNotify r12 = this.cancel;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        AcceptNotify r15 = this.accept;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        RejectNotify r18 = this.reject;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        RandomMatchNotify r21 = this.random_match;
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
        r0.uris = Internal.copyOf(this.uris);
        r0.invite = this.invite;
        r0.cancel = this.cancel;
        r0.accept = this.accept;
        r0.reject = this.reject;
        r0.random_match = this.random_match;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
