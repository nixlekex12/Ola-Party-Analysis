package net.ihago.channel.srv.csearch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ExtInfo extends AndroidMessage<ExtInfo, Builder> {
    public static final ProtoAdapter<ExtInfo> ADAPTER = null;
    public static final Parcelable.Creator<ExtInfo> CREATOR = null;
    public static final Integer DEFAULT_MODULE_CAT_ID = null;
    public static final String DEFAULT_MODULE_ICON = "";
    public static final Long DEFAULT_MODULE_ID = null;
    public static final String DEFAULT_MODULE_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer module_cat_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String module_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long module_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String module_name;

    public static final class Builder extends Message.Builder<ExtInfo, Builder> {
        public int module_cat_id;
        public String module_icon;
        public long module_id;
        public String module_name;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ExtInfo build() {
            return new ExtInfo(Long.valueOf(this.module_id), this.module_icon, this.module_name, Integer.valueOf(this.module_cat_id), super.buildUnknownFields());
        }

        public Builder module_cat_id(Integer r1) {
            this.module_cat_id = r1.intValue();
            return this;
        }

        public Builder module_icon(String r1) {
            this.module_icon = r1;
            return this;
        }

        public Builder module_id(Long r3) {
            this.module_id = r3.longValue();
            return this;
        }

        public Builder module_name(String r1) {
            this.module_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ExtInfo> r0 = ProtoAdapter.newMessageAdapter(ExtInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MODULE_ID = 0L;
        DEFAULT_MODULE_CAT_ID = 0;
    }

    public ExtInfo(Long r7, String r8, String r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ExtInfo(Long r2, String r3, String r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.module_id = r2;
        this.module_icon = r3;
        this.module_name = r4;
        this.module_cat_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ExtInfo) == true) goto L8;
        return false;
    L8:
        ExtInfo r6 = (ExtInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.module_id, r6.module_id) == false) goto L19;
        if (Internal.equals(this.module_icon, r6.module_icon) == false) goto L19;
        if (Internal.equals(this.module_name, r6.module_name) == false) goto L19;
        if (Internal.equals(this.module_cat_id, r6.module_cat_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.module_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.module_icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.module_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.module_cat_id;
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
        r0.module_id = this.module_id.longValue();
        r0.module_icon = this.module_icon;
        r0.module_name = this.module_name;
        r0.module_cat_id = this.module_cat_id.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
