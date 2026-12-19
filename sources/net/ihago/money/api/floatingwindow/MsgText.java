package net.ihago.money.api.floatingwindow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MsgText extends AndroidMessage<MsgText, Builder> {
    public static final ProtoAdapter<MsgText> ADAPTER = null;
    public static final Parcelable.Creator<MsgText> CREATOR = null;
    public static final String DEFAULT_COLOR = "";
    public static final String DEFAULT_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String text;

    public static final class Builder extends Message.Builder<MsgText, Builder> {
        public String color;
        public String text;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MsgText build() {
            return new MsgText(this.text, this.color, super.buildUnknownFields());
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MsgText> r0 = ProtoAdapter.newMessageAdapter(MsgText.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public MsgText(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MsgText(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.text = r2;
        this.color = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MsgText) == true) goto L8;
        return false;
    L8:
        MsgText r6 = (MsgText) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.text, r6.text) == false) goto L15;
        if (Internal.equals(this.color, r6.color) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.text;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.color;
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
        r0.text = this.text;
        r0.color = this.color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
