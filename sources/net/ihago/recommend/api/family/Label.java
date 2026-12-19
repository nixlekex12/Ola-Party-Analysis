package net.ihago.recommend.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Label extends AndroidMessage<Label, Builder> {
    public static final ProtoAdapter<Label> ADAPTER = null;
    public static final Parcelable.Creator<Label> CREATOR = null;
    public static final Integer DEFAULT_LABEL_ID = null;
    public static final String DEFAULT_LABEL_NAME = "";
    public static final String DEFAULT_LABEL_PIC = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer label_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String label_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String label_pic;

    public static final class Builder extends Message.Builder<Label, Builder> {
        public int label_id;
        public String label_name;
        public String label_pic;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Label build() {
            return new Label(Integer.valueOf(this.label_id), this.label_pic, this.label_name, super.buildUnknownFields());
        }

        public Builder label_id(Integer r1) {
            this.label_id = r1.intValue();
            return this;
        }

        public Builder label_name(String r1) {
            this.label_name = r1;
            return this;
        }

        public Builder label_pic(String r1) {
            this.label_pic = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Label> r0 = ProtoAdapter.newMessageAdapter(Label.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LABEL_ID = 0;
    }

    public Label(Integer r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public Label(Integer r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.label_id = r2;
        this.label_pic = r3;
        this.label_name = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Label) == true) goto L8;
        return false;
    L8:
        Label r6 = (Label) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.label_id, r6.label_id) == false) goto L17;
        if (Internal.equals(this.label_pic, r6.label_pic) == false) goto L17;
        if (Internal.equals(this.label_name, r6.label_name) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.label_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.label_pic;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.label_name;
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
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.label_id = this.label_id.intValue();
        r0.label_pic = this.label_pic;
        r0.label_name = this.label_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
