package moneycom.yy.hiyo.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class MultiLangPrizeName extends AndroidMessage<MultiLangPrizeName, Builder> {
    public static final ProtoAdapter<MultiLangPrizeName> ADAPTER = null;
    public static final Parcelable.Creator<MultiLangPrizeName> CREATOR = null;
    public static final String DEFAULT_CODE = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_VALUE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String value;

    public static final class Builder extends Message.Builder<MultiLangPrizeName, Builder> {
        public String code;
        public String name;
        public String value;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MultiLangPrizeName build() {
            return new MultiLangPrizeName(this.name, this.code, this.value, super.buildUnknownFields());
        }

        public Builder code(String r1) {
            this.code = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder value(String r1) {
            this.value = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MultiLangPrizeName> r0 = ProtoAdapter.newMessageAdapter(MultiLangPrizeName.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public MultiLangPrizeName(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public MultiLangPrizeName(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.name = r2;
        this.code = r3;
        this.value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MultiLangPrizeName) == true) goto L8;
        return false;
    L8:
        MultiLangPrizeName r6 = (MultiLangPrizeName) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.name, r6.name) == false) goto L17;
        if (Internal.equals(this.code, r6.code) == false) goto L17;
        if (Internal.equals(this.value, r6.value) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.code;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.value;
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
        r0.name = this.name;
        r0.code = this.code;
        r0.value = this.value;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
