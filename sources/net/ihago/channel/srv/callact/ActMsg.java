package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ActMsg extends AndroidMessage<ActMsg, Builder> {
    public static final ProtoAdapter<ActMsg> ADAPTER = null;
    public static final Parcelable.Creator<ActMsg> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActBookMsg#ADAPTER", tag = 16)
    public final ActBookMsg act_book_msg;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActCancelMsg#ADAPTER", tag = 11)
    public final ActCancelMsg act_cancel_msg;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActCreateMsg#ADAPTER", tag = 10)
    public final ActCreateMsg act_create_msg;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActEndMsg#ADAPTER", tag = 13)
    public final ActEndMsg act_end_msg;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActPrepareMsg#ADAPTER", tag = 14)
    public final ActPrepareMsg act_prepare_msg;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActSensitiveMsg#ADAPTER", tag = 15)
    public final ActSensitiveMsg act_sensitive_msg;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActStartMsg#ADAPTER", tag = 12)
    public final ActStartMsg act_start_msg;

    @WireField(adapter = "net.ihago.channel.srv.callact.AwardSettleMsg#ADAPTER", tag = 18)
    public final AwardSettleMsg award_settle_msg;

    @WireField(adapter = "net.ihago.channel.srv.callact.FeedbackMsg#ADAPTER", tag = 17)
    public final FeedbackMsg feedback_msg;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<ActMsg, Builder> {
        public ActBookMsg act_book_msg;
        public ActCancelMsg act_cancel_msg;
        public ActCreateMsg act_create_msg;
        public ActEndMsg act_end_msg;
        public ActPrepareMsg act_prepare_msg;
        public ActSensitiveMsg act_sensitive_msg;
        public ActStartMsg act_start_msg;
        public AwardSettleMsg award_settle_msg;
        public FeedbackMsg feedback_msg;
        public Header header;
        public int uri;

        public Builder() {
        }

        public Builder act_book_msg(ActBookMsg r1) {
            this.act_book_msg = r1;
            return this;
        }

        public Builder act_cancel_msg(ActCancelMsg r1) {
            this.act_cancel_msg = r1;
            return this;
        }

        public Builder act_create_msg(ActCreateMsg r1) {
            this.act_create_msg = r1;
            return this;
        }

        public Builder act_end_msg(ActEndMsg r1) {
            this.act_end_msg = r1;
            return this;
        }

        public Builder act_prepare_msg(ActPrepareMsg r1) {
            this.act_prepare_msg = r1;
            return this;
        }

        public Builder act_sensitive_msg(ActSensitiveMsg r1) {
            this.act_sensitive_msg = r1;
            return this;
        }

        public Builder act_start_msg(ActStartMsg r1) {
            this.act_start_msg = r1;
            return this;
        }

        public Builder award_settle_msg(AwardSettleMsg r1) {
            this.award_settle_msg = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActMsg build() {
            return new ActMsg(this.header, Integer.valueOf(this.uri), this.act_create_msg, this.act_cancel_msg, this.act_start_msg, this.act_end_msg, this.act_prepare_msg, this.act_sensitive_msg, this.act_book_msg, this.feedback_msg, this.award_settle_msg, super.buildUnknownFields());
        }

        public Builder feedback_msg(FeedbackMsg r1) {
            this.feedback_msg = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ActMsg> r0 = ProtoAdapter.newMessageAdapter(ActMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public ActMsg(Header r14, Integer r15, ActCreateMsg r16, ActCancelMsg r17, ActStartMsg r18, ActEndMsg r19, ActPrepareMsg r20, ActSensitiveMsg r21, ActBookMsg r22, FeedbackMsg r23, AwardSettleMsg r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public ActMsg(Header r2, Integer r3, ActCreateMsg r4, ActCancelMsg r5, ActStartMsg r6, ActEndMsg r7, ActPrepareMsg r8, ActSensitiveMsg r9, ActBookMsg r10, FeedbackMsg r11, AwardSettleMsg r12, ByteString r13) {
        super(ADAPTER, r13);
        this.header = r2;
        this.uri = r3;
        this.act_create_msg = r4;
        this.act_cancel_msg = r5;
        this.act_start_msg = r6;
        this.act_end_msg = r7;
        this.act_prepare_msg = r8;
        this.act_sensitive_msg = r9;
        this.act_book_msg = r10;
        this.feedback_msg = r11;
        this.award_settle_msg = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActMsg) == true) goto L8;
        return false;
    L8:
        ActMsg r6 = (ActMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L33;
        if (Internal.equals(this.uri, r6.uri) == false) goto L33;
        if (Internal.equals(this.act_create_msg, r6.act_create_msg) == false) goto L33;
        if (Internal.equals(this.act_cancel_msg, r6.act_cancel_msg) == false) goto L33;
        if (Internal.equals(this.act_start_msg, r6.act_start_msg) == false) goto L33;
        if (Internal.equals(this.act_end_msg, r6.act_end_msg) == false) goto L33;
        if (Internal.equals(this.act_prepare_msg, r6.act_prepare_msg) == false) goto L33;
        if (Internal.equals(this.act_sensitive_msg, r6.act_sensitive_msg) == false) goto L33;
        if (Internal.equals(this.act_book_msg, r6.act_book_msg) == false) goto L33;
        if (Internal.equals(this.feedback_msg, r6.feedback_msg) == false) goto L33;
        if (Internal.equals(this.award_settle_msg, r6.award_settle_msg) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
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
        ActCreateMsg r9 = this.act_create_msg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ActCancelMsg r12 = this.act_cancel_msg;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ActStartMsg r15 = this.act_start_msg;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ActEndMsg r18 = this.act_end_msg;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        ActPrepareMsg r21 = this.act_prepare_msg;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        ActSensitiveMsg r24 = this.act_sensitive_msg;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        ActBookMsg r27 = this.act_book_msg;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        FeedbackMsg r30 = this.feedback_msg;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        AwardSettleMsg r33 = this.award_settle_msg;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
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
    L49:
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
        r0.act_create_msg = this.act_create_msg;
        r0.act_cancel_msg = this.act_cancel_msg;
        r0.act_start_msg = this.act_start_msg;
        r0.act_end_msg = this.act_end_msg;
        r0.act_prepare_msg = this.act_prepare_msg;
        r0.act_sensitive_msg = this.act_sensitive_msg;
        r0.act_book_msg = this.act_book_msg;
        r0.feedback_msg = this.feedback_msg;
        r0.award_settle_msg = this.award_settle_msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
