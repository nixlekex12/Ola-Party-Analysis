package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class LabelTab extends AndroidMessage<LabelTab, Builder> {
    public static final ProtoAdapter<LabelTab> ADAPTER = null;
    public static final Parcelable.Creator<LabelTab> CREATOR = null;
    public static final String DEFAULT_LABEL_ID_1ST = "";
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String label_id_1st;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    public static final class Builder extends Message.Builder<LabelTab, Builder> {
        public String label_id_1st;
        public String name;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LabelTab build() {
            return new LabelTab(this.label_id_1st, this.name, super.buildUnknownFields());
        }

        public Builder label_id_1st(String r1) {
            this.label_id_1st = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LabelTab> r0 = ProtoAdapter.newMessageAdapter(LabelTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public LabelTab(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public LabelTab(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.label_id_1st = r2;
        this.name = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LabelTab) == true) goto L8;
        return false;
    L8:
        LabelTab r6 = (LabelTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.label_id_1st, r6.label_id_1st) == false) goto L15;
        if (Internal.equals(this.name, r6.name) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.label_id_1st;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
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
        r0.label_id_1st = this.label_id_1st;
        r0.name = this.name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
