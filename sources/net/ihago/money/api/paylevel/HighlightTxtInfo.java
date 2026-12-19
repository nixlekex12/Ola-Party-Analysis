package net.ihago.money.api.paylevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class HighlightTxtInfo extends AndroidMessage<HighlightTxtInfo, Builder> {
    public static final ProtoAdapter<HighlightTxtInfo> ADAPTER = null;
    public static final Parcelable.Creator<HighlightTxtInfo> CREATOR = null;
    public static final String DEFAULT_COLOR = "";
    public static final Integer DEFAULT_FONT_SIZE = null;
    public static final String DEFAULT_KEY = "";
    public static final String DEFAULT_VALUE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer font_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String value;

    public static final class Builder extends Message.Builder<HighlightTxtInfo, Builder> {
        public String color;
        public int font_size;
        public String key;
        public String value;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public HighlightTxtInfo build() {
            return new HighlightTxtInfo(this.key, this.color, Integer.valueOf(this.font_size), this.value, super.buildUnknownFields());
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder font_size(Integer r1) {
            this.font_size = r1.intValue();
            return this;
        }

        public Builder key(String r1) {
            this.key = r1;
            return this;
        }

        public Builder value(String r1) {
            this.value = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<HighlightTxtInfo> r0 = ProtoAdapter.newMessageAdapter(HighlightTxtInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FONT_SIZE = 0;
    }

    public HighlightTxtInfo(String r7, String r8, Integer r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public HighlightTxtInfo(String r2, String r3, Integer r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.key = r2;
        this.color = r3;
        this.font_size = r4;
        this.value = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HighlightTxtInfo) == true) goto L8;
        return false;
    L8:
        HighlightTxtInfo r6 = (HighlightTxtInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.key, r6.key) == false) goto L19;
        if (Internal.equals(this.color, r6.color) == false) goto L19;
        if (Internal.equals(this.font_size, r6.font_size) == false) goto L19;
        if (Internal.equals(this.value, r6.value) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.key;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.color;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.font_size;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.value;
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
        r0.key = this.key;
        r0.color = this.color;
        r0.font_size = this.font_size.intValue();
        r0.value = this.value;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
