package net.ihago.money.api.floatingmsg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReplaceElement extends AndroidMessage<ReplaceElement, Builder> {
    public static final ProtoAdapter<ReplaceElement> ADAPTER = null;
    public static final Parcelable.Creator<ReplaceElement> CREATOR = null;
    public static final String DEFAULT_COLOR = "";
    public static final String DEFAULT_KEY = "";
    public static final Integer DEFAULT_LENGTH = null;
    public static final Integer DEFAULT_TYPE = null;
    public static final String DEFAULT_VALUE = "";
    public static final Integer DEFAULT_WIDTH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer length;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer width;

    public static final class Builder extends Message.Builder<ReplaceElement, Builder> {
        public String color;
        public String key;
        public int length;
        public int type;
        public String value;
        public int width;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReplaceElement build() {
            return new ReplaceElement(Integer.valueOf(this.type), this.key, this.value, this.color, Integer.valueOf(this.length), Integer.valueOf(this.width), super.buildUnknownFields());
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder key(String r1) {
            this.key = r1;
            return this;
        }

        public Builder length(Integer r1) {
            this.length = r1.intValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder value(String r1) {
            this.value = r1;
            return this;
        }

        public Builder width(Integer r1) {
            this.width = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ReplaceElement> r0 = ProtoAdapter.newMessageAdapter(ReplaceElement.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_LENGTH = 0;
        DEFAULT_WIDTH = 0;
    }

    public ReplaceElement(Integer r9, String r10, String r11, String r12, Integer r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ReplaceElement(Integer r2, String r3, String r4, String r5, Integer r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.type = r2;
        this.key = r3;
        this.value = r4;
        this.color = r5;
        this.length = r6;
        this.width = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReplaceElement) == true) goto L8;
        return false;
    L8:
        ReplaceElement r6 = (ReplaceElement) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(this.key, r6.key) == false) goto L23;
        if (Internal.equals(this.value, r6.value) == false) goto L23;
        if (Internal.equals(this.color, r6.color) == false) goto L23;
        if (Internal.equals(this.length, r6.length) == false) goto L23;
        if (Internal.equals(this.width, r6.width) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.key;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.value;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.color;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.length;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.width;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type.intValue();
        r0.key = this.key;
        r0.value = this.value;
        r0.color = this.color;
        r0.length = this.length.intValue();
        r0.width = this.width.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
