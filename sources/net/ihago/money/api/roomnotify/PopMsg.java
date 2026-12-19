package net.ihago.money.api.roomnotify;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PopMsg extends AndroidMessage<PopMsg, Builder> {
    public static final ProtoAdapter<PopMsg> ADAPTER = null;
    public static final Parcelable.Creator<PopMsg> CREATOR = null;
    public static final Integer DEFAULT_EXPAND = null;
    public static final Integer DEFAULT_JUMP_TYPE = null;
    public static final String DEFAULT_POP_URL = "";
    public static final String DEFAULT_SOURCE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer expand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer jump_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String pop_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String source;

    public static final class Builder extends Message.Builder<PopMsg, Builder> {
        public int expand;
        public int jump_type;
        public String pop_url;
        public String source;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PopMsg build() {
            return new PopMsg(this.source, this.pop_url, Integer.valueOf(this.jump_type), Integer.valueOf(this.expand), super.buildUnknownFields());
        }

        public Builder expand(Integer r1) {
            this.expand = r1.intValue();
            return this;
        }

        public Builder jump_type(Integer r1) {
            this.jump_type = r1.intValue();
            return this;
        }

        public Builder pop_url(String r1) {
            this.pop_url = r1;
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PopMsg> r0 = ProtoAdapter.newMessageAdapter(PopMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_JUMP_TYPE = 0;
        DEFAULT_EXPAND = 0;
    }

    public PopMsg(String r7, String r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PopMsg(String r2, String r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.source = r2;
        this.pop_url = r3;
        this.jump_type = r4;
        this.expand = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PopMsg) == true) goto L8;
        return false;
    L8:
        PopMsg r6 = (PopMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.source, r6.source) == false) goto L19;
        if (Internal.equals(this.pop_url, r6.pop_url) == false) goto L19;
        if (Internal.equals(this.jump_type, r6.jump_type) == false) goto L19;
        if (Internal.equals(this.expand, r6.expand) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.source;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.pop_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.jump_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.expand;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.source = this.source;
        r0.pop_url = this.pop_url;
        r0.jump_type = this.jump_type.intValue();
        r0.expand = this.expand.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
