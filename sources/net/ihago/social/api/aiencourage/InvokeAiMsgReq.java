package net.ihago.social.api.aiencourage;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InvokeAiMsgReq extends AndroidMessage<InvokeAiMsgReq, Builder> {
    public static final ProtoAdapter<InvokeAiMsgReq> ADAPTER = null;
    public static final Parcelable.Creator<InvokeAiMsgReq> CREATOR = null;
    public static final Long DEFAULT_AI_UID = null;
    public static final Integer DEFAULT_INVOKE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long ai_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Map<Integer, String> extend_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer invoke_type;

    public static final class Builder extends Message.Builder<InvokeAiMsgReq, Builder> {
        public long ai_uid;
        public Map<Integer, String> extend_info;
        public int invoke_type;

        public Builder() {
            this.extend_info = Internal.newMutableMap();
        }

        public Builder ai_uid(Long r3) {
            this.ai_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InvokeAiMsgReq build() {
            return new InvokeAiMsgReq(Long.valueOf(this.ai_uid), Integer.valueOf(this.invoke_type), this.extend_info, super.buildUnknownFields());
        }

        public Builder extend_info(Map<Integer, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.extend_info = r1;
            return this;
        }

        public Builder invoke_type(Integer r1) {
            this.invoke_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InvokeAiMsgReq> r0 = ProtoAdapter.newMessageAdapter(InvokeAiMsgReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AI_UID = 0L;
        DEFAULT_INVOKE_TYPE = 0;
    }

    public InvokeAiMsgReq(Long r2, Integer r3, Map<Integer, String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public InvokeAiMsgReq(Long r2, Integer r3, Map<Integer, String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.ai_uid = r2;
        this.invoke_type = r3;
        this.extend_info = Internal.immutableCopyOf("extend_info", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InvokeAiMsgReq) == true) goto L8;
        return false;
    L8:
        InvokeAiMsgReq r6 = (InvokeAiMsgReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.ai_uid, r6.ai_uid) == false) goto L17;
        if (Internal.equals(this.invoke_type, r6.invoke_type) == false) goto L17;
        if (this.extend_info.equals(r6.extend_info) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.ai_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.invoke_type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.extend_info.hashCode();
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
        r0.ai_uid = this.ai_uid.longValue();
        r0.invoke_type = this.invoke_type.intValue();
        r0.extend_info = Internal.copyOf(this.extend_info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
