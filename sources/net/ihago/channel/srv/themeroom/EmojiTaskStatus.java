package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EmojiTaskStatus extends AndroidMessage<EmojiTaskStatus, Builder> {
    public static final ProtoAdapter<EmojiTaskStatus> ADAPTER = null;
    public static final Parcelable.Creator<EmojiTaskStatus> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_IS_FINISHED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_finished;

    public static final class Builder extends Message.Builder<EmojiTaskStatus, Builder> {
        public String cid;
        public boolean is_finished;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EmojiTaskStatus build() {
            return new EmojiTaskStatus(this.cid, Boolean.valueOf(this.is_finished), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder is_finished(Boolean r1) {
            this.is_finished = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<EmojiTaskStatus> r0 = ProtoAdapter.newMessageAdapter(EmojiTaskStatus.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_FINISHED = Boolean.FALSE;
    }

    public EmojiTaskStatus(String r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public EmojiTaskStatus(String r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r2;
        this.is_finished = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EmojiTaskStatus) == true) goto L8;
        return false;
    L8:
        EmojiTaskStatus r6 = (EmojiTaskStatus) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        if (Internal.equals(this.is_finished, r6.is_finished) == false) goto L15;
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
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_finished;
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
        r0.is_finished = this.is_finished.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
