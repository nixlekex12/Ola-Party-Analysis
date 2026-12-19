package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SendAiImReq extends AndroidMessage<SendAiImReq, Builder> {
    public static final ProtoAdapter<SendAiImReq> ADAPTER = null;
    public static final Parcelable.Creator<SendAiImReq> CREATOR = null;
    public static final Long DEFAULT_AI_UID = null;
    public static final String DEFAULT_GAME_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long ai_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    public static final class Builder extends Message.Builder<SendAiImReq, Builder> {
        public long ai_uid;
        public String game_id;

        public Builder() {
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
        public SendAiImReq build() {
            return new SendAiImReq(this.game_id, Long.valueOf(this.ai_uid), super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendAiImReq> r0 = ProtoAdapter.newMessageAdapter(SendAiImReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AI_UID = 0L;
    }

    public SendAiImReq(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SendAiImReq(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.game_id = r2;
        this.ai_uid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendAiImReq) == true) goto L8;
        return false;
    L8:
        SendAiImReq r6 = (SendAiImReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L15;
        if (Internal.equals(this.ai_uid, r6.ai_uid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.game_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.ai_uid;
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
        r0.game_id = this.game_id;
        r0.ai_uid = this.ai_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
