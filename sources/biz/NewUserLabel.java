package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class NewUserLabel extends AndroidMessage<NewUserLabel, Builder> {
    public static final ProtoAdapter<NewUserLabel> ADAPTER = null;
    public static final Parcelable.Creator<NewUserLabel> CREATOR = null;
    public static final String DEFAULT_LABEL_URL = "";
    public static final String DEFAULT_TEXT_COLOR = "";
    public static final Integer DEFAULT_USER_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> label_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String label_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer user_type;

    public static final class Builder extends Message.Builder<NewUserLabel, Builder> {
        public Map<String, String> label_content;
        public String label_url;
        public String text_color;
        public int user_type;

        public Builder() {
            this.label_content = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public NewUserLabel build() {
            return new NewUserLabel(Integer.valueOf(this.user_type), this.label_url, this.label_content, this.text_color, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder label_content(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.label_content = r1;
            return this;
        }

        public Builder label_url(String r1) {
            this.label_url = r1;
            return this;
        }

        public Builder text_color(String r1) {
            this.text_color = r1;
            return this;
        }

        public Builder user_type(Integer r1) {
            this.user_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NewUserLabel> r0 = ProtoAdapter.newMessageAdapter(NewUserLabel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_USER_TYPE = 0;
    }

    public NewUserLabel(Integer r7, String r8, Map<String, String> r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public NewUserLabel(Integer r2, String r3, Map<String, String> r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.user_type = r2;
        this.label_url = r3;
        this.label_content = Internal.immutableCopyOf("label_content", r4);
        this.text_color = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NewUserLabel) == true) goto L8;
        return false;
    L8:
        NewUserLabel r6 = (NewUserLabel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.user_type, r6.user_type) == false) goto L19;
        if (Internal.equals(this.label_url, r6.label_url) == false) goto L19;
        if (this.label_content.equals(r6.label_content) == false) goto L19;
        if (Internal.equals(this.text_color, r6.text_color) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.user_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.label_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.label_content.hashCode()) * 37;
        String r9 = this.text_color;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.user_type = this.user_type.intValue();
        r0.label_url = this.label_url;
        r0.label_content = Internal.copyOf(this.label_content);
        r0.text_color = this.text_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
