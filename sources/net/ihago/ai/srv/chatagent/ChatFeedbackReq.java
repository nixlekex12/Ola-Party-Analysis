package net.ihago.ai.srv.chatagent;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ChatFeedbackReq extends AndroidMessage<ChatFeedbackReq, Builder> {
    public static final ProtoAdapter<ChatFeedbackReq> ADAPTER = null;
    public static final Parcelable.Creator<ChatFeedbackReq> CREATOR = null;
    public static final String DEFAULT_APPRAISE = "";
    public static final Long DEFAULT_BOT_UID = null;
    public static final Boolean DEFAULT_LIKE = null;
    public static final String DEFAULT_MSG_UUID = "";
    public static final Long DEFAULT_SELF_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String appraise;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long bot_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean like;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String msg_uuid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long self_uid;

    public static final class Builder extends Message.Builder<ChatFeedbackReq, Builder> {
        public String appraise;
        public long bot_uid;
        public boolean like;
        public String msg_uuid;
        public long self_uid;

        public Builder() {
        }

        public Builder appraise(String r1) {
            this.appraise = r1;
            return this;
        }

        public Builder bot_uid(Long r3) {
            this.bot_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChatFeedbackReq build() {
            return new ChatFeedbackReq(Long.valueOf(this.self_uid), Long.valueOf(this.bot_uid), this.msg_uuid, Boolean.valueOf(this.like), this.appraise, super.buildUnknownFields());
        }

        public Builder like(Boolean r1) {
            this.like = r1.booleanValue();
            return this;
        }

        public Builder msg_uuid(String r1) {
            this.msg_uuid = r1;
            return this;
        }

        public Builder self_uid(Long r3) {
            this.self_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChatFeedbackReq> r0 = ProtoAdapter.newMessageAdapter(ChatFeedbackReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SELF_UID = 0L;
        DEFAULT_BOT_UID = 0L;
        DEFAULT_LIKE = Boolean.FALSE;
    }

    public ChatFeedbackReq(Long r8, Long r9, String r10, Boolean r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ChatFeedbackReq(Long r2, Long r3, String r4, Boolean r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.self_uid = r2;
        this.bot_uid = r3;
        this.msg_uuid = r4;
        this.like = r5;
        this.appraise = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChatFeedbackReq) == true) goto L8;
        return false;
    L8:
        ChatFeedbackReq r6 = (ChatFeedbackReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.self_uid, r6.self_uid) == false) goto L21;
        if (Internal.equals(this.bot_uid, r6.bot_uid) == false) goto L21;
        if (Internal.equals(this.msg_uuid, r6.msg_uuid) == false) goto L21;
        if (Internal.equals(this.like, r6.like) == false) goto L21;
        if (Internal.equals(this.appraise, r6.appraise) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.self_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.bot_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.msg_uuid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.like;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.appraise;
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
        r0.self_uid = this.self_uid.longValue();
        r0.bot_uid = this.bot_uid.longValue();
        r0.msg_uuid = this.msg_uuid;
        r0.like = this.like.booleanValue();
        r0.appraise = this.appraise;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
