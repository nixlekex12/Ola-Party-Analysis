package net.ihago.money.api.aipack;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AIDataChange extends AndroidMessage<AIDataChange, Builder> {
    public static final ProtoAdapter<AIDataChange> ADAPTER = null;
    public static final Parcelable.Creator<AIDataChange> CREATOR = null;
    public static final String DEFAULT_SEQ_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.aipack.AIDetail#ADAPTER", tag = 2)
    public final AIDetail info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String seq_id;

    public static final class Builder extends Message.Builder<AIDataChange, Builder> {
        public AIDetail info;
        public String seq_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AIDataChange build() {
            return new AIDataChange(this.seq_id, this.info, super.buildUnknownFields());
        }

        public Builder info(AIDetail r1) {
            this.info = r1;
            return this;
        }

        public Builder seq_id(String r1) {
            this.seq_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AIDataChange> r0 = ProtoAdapter.newMessageAdapter(AIDataChange.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AIDataChange(String r2, AIDetail r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public AIDataChange(String r2, AIDetail r3, ByteString r4) {
        super(ADAPTER, r4);
        this.seq_id = r2;
        this.info = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AIDataChange) == true) goto L8;
        return false;
    L8:
        AIDataChange r6 = (AIDataChange) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L15;
        if (Internal.equals(this.info, r6.info) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.seq_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        AIDetail r6 = this.info;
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
        r0.seq_id = this.seq_id;
        r0.info = this.info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
