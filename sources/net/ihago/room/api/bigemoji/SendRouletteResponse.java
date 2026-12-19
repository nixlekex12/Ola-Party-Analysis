package net.ihago.room.api.bigemoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendRouletteResponse extends AndroidMessage<SendRouletteResponse, Builder> {
    public static final ProtoAdapter<SendRouletteResponse> ADAPTER = null;
    public static final Parcelable.Creator<SendRouletteResponse> CREATOR = null;
    public static final Integer DEFAULT_INDEX = null;
    public static final String DEFAULT_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.bigemoji.RouletteConfig#ADAPTER", tag = 4)
    public final RouletteConfig config;

    @WireField(adapter = "net.ihago.room.api.bigemoji.Error#ADAPTER", tag = 1)
    public final Error err;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String text;

    public static final class Builder extends Message.Builder<SendRouletteResponse, Builder> {
        public RouletteConfig config;
        public Error err;
        public int index;
        public String text;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendRouletteResponse build() {
            return new SendRouletteResponse(this.err, Integer.valueOf(this.index), this.text, this.config, super.buildUnknownFields());
        }

        public Builder config(RouletteConfig r1) {
            this.config = r1;
            return this;
        }

        public Builder err(Error r1) {
            this.err = r1;
            return this;
        }

        public Builder index(Integer r1) {
            this.index = r1.intValue();
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendRouletteResponse> r0 = ProtoAdapter.newMessageAdapter(SendRouletteResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INDEX = 0;
    }

    public SendRouletteResponse(Error r7, Integer r8, String r9, RouletteConfig r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SendRouletteResponse(Error r2, Integer r3, String r4, RouletteConfig r5, ByteString r6) {
        super(ADAPTER, r6);
        this.err = r2;
        this.index = r3;
        this.text = r4;
        this.config = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendRouletteResponse) == true) goto L8;
        return false;
    L8:
        SendRouletteResponse r6 = (SendRouletteResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.err, r6.err) == false) goto L19;
        if (Internal.equals(this.index, r6.index) == false) goto L19;
        if (Internal.equals(this.text, r6.text) == false) goto L19;
        if (Internal.equals(this.config, r6.config) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Error r2 = this.err;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.index;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.text;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        RouletteConfig r12 = this.config;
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
        r0.err = this.err;
        r0.index = this.index.intValue();
        r0.text = this.text;
        r0.config = this.config;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
