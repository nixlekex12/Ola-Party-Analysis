package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ParentSimple extends AndroidMessage<ParentSimple, Builder> {
    public static final ProtoAdapter<ParentSimple> ADAPTER = null;
    public static final Parcelable.Creator<ParentSimple> CREATOR = null;
    public static final String DEFAULT_PARENT_ICON = "";
    public static final Integer DEFAULT_PARENT_LABEL = null;
    public static final String DEFAULT_PARENT_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String parent_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer parent_label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String parent_name;

    public static final class Builder extends Message.Builder<ParentSimple, Builder> {
        public String parent_icon;
        public int parent_label;
        public String parent_name;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ParentSimple build() {
            return new ParentSimple(Integer.valueOf(this.parent_label), this.parent_name, this.parent_icon, super.buildUnknownFields());
        }

        public Builder parent_icon(String r1) {
            this.parent_icon = r1;
            return this;
        }

        public Builder parent_label(Integer r1) {
            this.parent_label = r1.intValue();
            return this;
        }

        public Builder parent_name(String r1) {
            this.parent_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ParentSimple> r0 = ProtoAdapter.newMessageAdapter(ParentSimple.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PARENT_LABEL = 0;
    }

    public ParentSimple(Integer r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ParentSimple(Integer r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.parent_label = r2;
        this.parent_name = r3;
        this.parent_icon = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ParentSimple) == true) goto L8;
        return false;
    L8:
        ParentSimple r6 = (ParentSimple) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.parent_label, r6.parent_label) == false) goto L17;
        if (Internal.equals(this.parent_name, r6.parent_name) == false) goto L17;
        if (Internal.equals(this.parent_icon, r6.parent_icon) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.parent_label;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.parent_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.parent_icon;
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
        r0.parent_label = this.parent_label.intValue();
        r0.parent_name = this.parent_name;
        r0.parent_icon = this.parent_icon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
