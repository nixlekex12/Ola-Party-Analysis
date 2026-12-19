package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameFieldValue extends AndroidMessage<GameFieldValue, Builder> {
    public static final ProtoAdapter<GameFieldValue> ADAPTER = null;
    public static final Parcelable.Creator<GameFieldValue> CREATOR = null;
    public static final String DEFAULT_FIELD = "";
    public static final String DEFAULT_FIELD_TEXT = "";
    public static final String DEFAULT_VALUE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String field;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String field_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> value_texts;

    public static final class Builder extends Message.Builder<GameFieldValue, Builder> {
        public String field;
        public String field_text;
        public String value;
        public List<String> value_texts;

        public Builder() {
            this.value_texts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameFieldValue build() {
            return new GameFieldValue(this.field, this.value, this.field_text, this.value_texts, super.buildUnknownFields());
        }

        public Builder field(String r1) {
            this.field = r1;
            return this;
        }

        public Builder field_text(String r1) {
            this.field_text = r1;
            return this;
        }

        public Builder value(String r1) {
            this.value = r1;
            return this;
        }

        public Builder value_texts(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.value_texts = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameFieldValue> r0 = ProtoAdapter.newMessageAdapter(GameFieldValue.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameFieldValue(String r7, String r8, String r9, List<String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GameFieldValue(String r2, String r3, String r4, List<String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.field = r2;
        this.value = r3;
        this.field_text = r4;
        this.value_texts = Internal.immutableCopyOf("value_texts", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameFieldValue) == true) goto L8;
        return false;
    L8:
        GameFieldValue r6 = (GameFieldValue) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.field, r6.field) == false) goto L19;
        if (Internal.equals(this.value, r6.value) == false) goto L19;
        if (Internal.equals(this.field_text, r6.field_text) == false) goto L19;
        if (this.value_texts.equals(r6.value_texts) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.field;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.value;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.field_text;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.value_texts.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.field = this.field;
        r0.value = this.value;
        r0.field_text = this.field_text;
        r0.value_texts = Internal.copyOf(this.value_texts);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
